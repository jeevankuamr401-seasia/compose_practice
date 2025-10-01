package com.example.tweetsDemo.core.network.events

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import com.example.tweetsDemo.core.network.Resource

class SingleRequestEvent<T> : SingleActionEvent<Resource<T>>() {
    interface RequestObserver<T> {
        fun onRequestReceived(resource: Resource<T>)
    }

    fun observe(owner: LifecycleOwner, observer: RequestObserver<T>) {
        super.observe(
            owner,
            Observer { resource ->
                if (resource == null) {
                    return@Observer
                }
                observer.onRequestReceived(resource)
            })
    }
}