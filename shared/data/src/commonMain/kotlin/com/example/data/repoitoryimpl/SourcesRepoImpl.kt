package com.example.data.repoitoryimpl

import com.example.data.apiservices.SourcesServices
import com.example.data.model.toDomain
import com.example.domain.entities.sources.Source
import com.example.domain.repository.sources.SourcesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.example.project.db.NewsDatabase

class SourcesRepoImpl(
    private val sourcesServices: SourcesServices,
    newsDatabase: NewsDatabase
) : SourcesRepository {

    private val queries = newsDatabase.newsDatabaseQueries

    override fun getSourcesRepo(apiKey: String, category: String): Flow<List<Source>> = flow {

        // 1. أرسل المصادر المخزنة في الكاش فوراً
        val cachedSources = queries.getSourcesByCategory(category).executeAsList().map { entity ->
            Source(
                id = entity.id,
                name = entity.name,
                category = entity.category,
                country = entity.country,
                description = entity.description,
                language = entity.language,
                url = entity.url
            )
        }
        emit(cachedSources)

        try {
            // 2. جلب المصادر الجديدة من الـ API
            val response = sourcesServices.getSources(apiKey, category)

            // 3. تحديث الكاش في قاعدة البيانات
            queries.transaction {
                response.sources.forEach { sourceDto ->
                    queries.insertSource(
                        id = sourceDto.id ?: "",
                        name = sourceDto.name ?: "",
                        category = category,
                        country = sourceDto.country,
                        description = sourceDto.description,
                        language = sourceDto.language,
                        url = sourceDto.url
                    )
                }
            }

            // 4. إرسال البيانات المحدثة للـ UI بعد الحفظ بنجاح
            val updatedSources = response.sources.map { it.toDomain() }
            emit(updatedSources)

        } catch (e: Exception) {
            // في حالة فشل الإنترنت، لا نحتاج لفعل شيء لأننا أرسلنا الكاش بالفعل في البداية
        }
    }
}