package com.example.data.repoitoryimpl

import com.example.data.apiservices.NewsServices
import com.example.data.model.toDomain
import com.example.domain.entities.news.Article
import com.example.domain.entities.sources.Source
import com.example.domain.repository.news.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.example.project.db.NewsDatabase
import kotlin.collections.listOf
class NewsRepoImpl(
    private val newsServices: NewsServices,
    private val newsDatabase: NewsDatabase
) : NewsRepository {
    private val queries = newsDatabase.newsDatabaseQueries

    // 1. تمت إزالة suspend لأن Flow يتعامل مع التزامن داخلياً
    override fun getNewsRepository(
        apiKey: String,
        sourceName: String
    ): Flow<List<Article>> = flow {

        // 2. أرسل بيانات الكاش فوراً لسرعة الاستجابة (Offline First)
        val cache = queries.getNewsBySource(sourceName).executeAsList().map { entity ->
            Article(
                title = entity.title,
                url = entity.url,
                description = entity.description ?: "",
                content = entity.content,
                author = entity.author,
                publishedAt = entity.publishedAt,
                urlToImage = entity.urlToImage,
                source = null
            )
        }
        emit(cache) // إرسال الكاش

        try {
            // 3. جلب البيانات من الـ API
            val response = newsServices.getNews(apiKey, sourceName)

            // 4. تحديث قاعدة البيانات
            queries.transaction {
                response.articles?.forEach { articleDto ->
                    queries.insertArticle(
                        url = articleDto.url ?: "",
                        sourceId = sourceName,
                        title = articleDto.title ?: "",
                        description = articleDto.description,
                        urlToImage = articleDto.urlToImage,
                        publishedAt = articleDto.publishedAt,
                        content = articleDto.content,
                        author = articleDto.author
                    )
                }
            }

            // 5. إرسال البيانات الجديدة بعد تحديث القاعدة
            val updatedNews = response.articles?.map { it.toDomain() } ?: listOf()
            emit(updatedNews)

        } catch (e: Exception) {
            // في حالة الخطأ، لا نفعل شيئاً لأننا أرسلنا الكاش بالفعل في الخطوة الأولى
        }
    }
}