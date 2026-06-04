package com.hezy.gm.model.usecase

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

/**
 * Base class for Flow-based UseCases.
 * Referenced from BleMsg's FlowUseCase pattern.
 */
abstract class FlowUseCase<Output> protected constructor(
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {

    internal var parentJob = SupervisorJob()

    protected abstract fun setupFlow(): Flow<Output>

    fun execute(
        scope: CoroutineScope,
        onNext: suspend (value: Output) -> Unit,
        onError: (Throwable) -> Unit = {}
    ) {
        if (parentJob.isCompleted) {
            parentJob = SupervisorJob()
        }
        scope.launch(parentJob) {
            setupFlow()
                .flowOn(dispatcher)
                .onStart { /* optional logging */ }
                .catch { onError(it) }
                .collect { onNext(it) }
        }
    }

    fun chain(): Flow<Output> {
        return setupFlow()
    }

    fun clear() {
        parentJob.cancel()
    }
}
