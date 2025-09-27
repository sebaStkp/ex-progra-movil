package com.example.seba.features.dollar.data.repository

//import com.example.seba.features.dollar.datasource.RealTimeRemoteDataSource
import com.example.seba.features.dollar.domain.model.DollarModel
import com.example.seba.features.dollar.domain.repository.IDollarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


//class DollarRepository(val realTimeRemoteDataSource: RealTimeRemoteDataSource): IDollarRepository {
//
//
//    override suspend fun getDollar(): Flow<DollarModel> {
////        return flow {
////            emit(DollarModel("6.87", "12.6"))
////        }
//        return realTimeRemoteDataSource.getDollarUpdates()
//
//    }
//}


class DollarRepository: IDollarRepository {


    override suspend fun getDollar(): Flow<DollarModel> {
        return flow {
            emit(DollarModel("6.96", "12.6"))
        }
    }
}

