package com.example.yasminstask.domain.model



data class Resource<out T>
constructor(val status: Status ,val data: T? = null, val message: String? = null) {


    fun response(
        onLoading: () -> Unit,
        onSuccess: (data: T?) -> Unit,
        onError: (message: String?) -> Unit,
    ) {
        when (this.status) {
            Status.LOADING -> onLoading.invoke()
            Status.SUCCESS -> onSuccess.invoke(data)
            else -> onError.invoke(message)
        }
    }

    fun onLoading(onLoading: () -> Unit): Resource<T> {
        if (status == Status.LOADING)
            onLoading.invoke()
        return this
    }

    fun onSuccess(onSuccess: (data: T?) -> Unit): Resource<T> {
        if (status == Status.SUCCESS)
            onSuccess.invoke(data)
        return this
    }

    fun onError(onError: (message: String?) -> Unit): Resource<T> {
        if (status == Status.ERROR)
            onError.invoke(message)
        return this
    }


    companion object {
        fun <T> success(data: T?): Resource<T> {
            return Resource(Status.SUCCESS, data = data)
        }

        fun <T> error(msg: String): Resource<T> {
            return Resource(Status.ERROR, message = msg)
        }

        fun <T> loading(): Resource<T> {
            return Resource(Status.LOADING)
        }

        fun <T> init(): Resource<T> {
            return Resource(Status.INIT)
        }

    }

}