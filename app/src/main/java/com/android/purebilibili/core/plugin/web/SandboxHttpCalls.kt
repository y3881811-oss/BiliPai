package com.android.purebilibili.core.plugin.web

import okhttp3.Call
import okhttp3.Response

/** Tracks synchronous JavaScript-bridge requests for one sandbox invocation. */
internal class SandboxHttpCalls {
    private val active = mutableSetOf<Call>()
    private var closed = false

    fun <T> execute(call: Call, read: (Response) -> T): T {
        synchronized(active) {
            check(!closed) { "Sandbox execution has ended" }
            active.add(call)
        }
        return try {
            call.execute().use(read)
        } finally {
            synchronized(active) { active.remove(call) }
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    suspend fun <T> executeSuspend(call: Call, read: suspend (Response) -> T): T {
        synchronized(active) {
            check(!closed) { "Sandbox execution has ended" }
            active.add(call)
        }
        return try {
            call.execute().use { response -> read(response) }
        } finally {
            synchronized(active) { active.remove(call) }
        }
    }

<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    fun cancel() {
        val calls = synchronized(active) {
            closed = true
            active.toList().also { active.clear() }
        }
        calls.forEach(Call::cancel)
    }
}
