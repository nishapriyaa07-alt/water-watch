package com.example.waterwatch.di

import android.content.Context
import androidx.room.Room
import com.example.waterwatch.BuildConfig
import com.example.waterwatch.core.common.Constants
import com.example.waterwatch.data.local.dao.NotificationDao
import com.example.waterwatch.data.local.dao.SupplyScheduleDao
import com.example.waterwatch.data.local.dao.TankerRequestDao
import com.example.waterwatch.data.local.dao.UserDao
import com.example.waterwatch.data.local.dao.WaterReportDao
import com.example.waterwatch.data.local.database.WaterWatchDatabase
import com.example.waterwatch.data.remote.api.WaterWatchApiService
import com.example.waterwatch.data.repository.AuthRepositoryImpl
import com.example.waterwatch.data.repository.NotificationRepositoryImpl
import com.example.waterwatch.data.repository.UserRepositoryImpl
import com.example.waterwatch.data.repository.WaterReportRepositoryImpl
import com.example.waterwatch.data.repository.WaterSupplyRepositoryImpl
import com.example.waterwatch.domain.repository.AuthRepository
import com.example.waterwatch.domain.repository.NotificationRepository
import com.example.waterwatch.domain.repository.UserRepository
import com.example.waterwatch.domain.repository.WaterReportRepository
import com.example.waterwatch.domain.repository.WaterSupplyRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): WaterWatchDatabase {
        return Room.databaseBuilder(
            context,
            WaterWatchDatabase::class.java,
            Constants.DATABASE_NAME
        ).fallbackToDestructiveMigration(dropAllTables = true).build()
    }

    @Provides
    fun provideUserDao(db: WaterWatchDatabase): UserDao = db.userDao()

    @Provides
    fun provideSupplyScheduleDao(db: WaterWatchDatabase): SupplyScheduleDao = db.supplyScheduleDao()

    @Provides
    fun provideNotificationDao(db: WaterWatchDatabase): NotificationDao = db.notificationDao()

    @Provides
    fun provideWaterReportDao(db: WaterWatchDatabase): WaterReportDao = db.waterReportDao()

    @Provides
    fun provideTankerRequestDao(db: WaterWatchDatabase): TankerRequestDao = db.tankerRequestDao()

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BASIC
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideWaterWatchApiService(okHttpClient: OkHttpClient, json: Json): WaterWatchApiService {
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
            .create(WaterWatchApiService::class.java)
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindWaterSupplyRepository(impl: WaterSupplyRepositoryImpl): WaterSupplyRepository

    @Binds
    @Singleton
    abstract fun bindNotificationRepository(impl: NotificationRepositoryImpl): NotificationRepository

    @Binds
    @Singleton
    abstract fun bindWaterReportRepository(impl: WaterReportRepositoryImpl): WaterReportRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository
}
