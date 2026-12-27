package com.android.purebilibili.core.plugin.web

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.SystemClock
import com.android.purebilibili.core.coroutines.AppScope
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
import java.util.UUID
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.TimeoutCancellationException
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
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
import java.util.UUID
=======
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8

internal object WebSandboxClient {
    private const val BIND_TIMEOUT_MS = 5_000L
    private const val IDLE_UNBIND_DELAY_MS = 15_000L

    private class Reply(val what: Int, val data: Bundle) {
        fun close() = WebSandboxIpcProtocol.closeFiles(data, WebSandboxIpcProtocol.KEY_PAYLOAD)
    }

    // Binding identity, outstanding calls, and the idle timer share one lock.
    private val lock = Any()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
    private val pendingCalls = mutableMapOf<String, Channel<Reply>>()
=======
    private class Pending(val ownerId: String, val replies: Channel<Reply>, val valid: () -> Boolean)
    private val pendingCalls = mutableMapOf<String, Pending>()
    private val failurePolicy = SandboxFailurePolicy()
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
    private class Pending(val ownerId: String, val replies: Channel<Reply>, val valid: () -> Boolean)
    private val pendingCalls = mutableMapOf<String, Pending>()
    private val failurePolicy = SandboxFailurePolicy()
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
    private class Pending(val ownerId: String, val replies: Channel<Reply>, val valid: () -> Boolean)
    private val pendingCalls = mutableMapOf<String, Pending>()
    private val failurePolicy = SandboxFailurePolicy()
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
    private class Pending(val ownerId: String, val replies: Channel<Reply>, val valid: () -> Boolean)
    private val pendingCalls = mutableMapOf<String, Pending>()
    private val failurePolicy = SandboxFailurePolicy()
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
    private class Pending(val ownerId: String, val replies: Channel<Reply>, val valid: () -> Boolean)
    private val pendingCalls = mutableMapOf<String, Pending>()
    private val failurePolicy = SandboxFailurePolicy()
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
    private var binding: Binding? = null
    private var idleUnbindJob: Job? = null
    private var idleUnbindGeneration = 0
    private var releaseWhenIdle = false

    private val replyMessenger = Messenger(object : Handler(Looper.getMainLooper()) {
        override fun handleMessage(msg: Message) {
            val reply = Reply(msg.what, msg.data)
            val runId = reply.data.getString(WebSandboxIpcProtocol.KEY_RUN_ID)
            val calls = synchronized(lock) { runId?.let(pendingCalls::get) }
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            if (calls?.trySend(reply)?.isSuccess != true) reply.close()
        }
    })

=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
            if (calls?.replies?.trySend(reply)?.isSuccess != true) reply.close()
        }
    })

    private class SandboxDisconnected(val pauseAll: Boolean) :
        IllegalStateException(if (pauseAll) "扩展进程反复退出，已暂停全部外部脚本" else "扩展进程已退出，本次调用已中止")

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
    private class Binding(val context: Context) : ServiceConnection {
        val ready = CompletableDeferred<Messenger>()

        override fun onServiceConnected(name: ComponentName, service: IBinder) {
            ready.complete(Messenger(service))
        }

        override fun onServiceDisconnected(name: ComponentName) = disconnect(this)
        override fun onBindingDied(name: ComponentName) = disconnect(this)
        override fun onNullBinding(name: ComponentName) = disconnect(this)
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
    // Never run a session predicate under the binding lock.
    fun cancelExpired() {
        val calls = synchronized(lock) { pendingCalls.values.toList() }
        for (call in calls) {
            if (!call.valid()) call.replies.close(IllegalStateException("扩展会话已失效"))
        }
    }

    fun cancelAll() {
        synchronized(lock) { pendingCalls.values.forEach { it.replies.close(PluginsPaused()) } }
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
    private fun disconnect(connection: Binding) {
        AppScope.ioScope.launch {
            synchronized(lock) {
                if (binding !== connection) return@synchronized
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                val error = IllegalStateException("WebSandboxService disconnected")
                connection.ready.completeExceptionally(error)
                pendingCalls.values.forEach { it.close(error) }
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val soleOwner = pendingCalls.values.mapTo(linkedSetOf()) { it.ownerId }.singleOrNull()
                val pauseAll = if (pendingCalls.isNotEmpty()) {
                    failurePolicy.recordDisconnect(PluginSafety.generation, soleOwner)
                } else {
                    false
                }
                val error = SandboxDisconnected(pauseAll)
                connection.ready.completeExceptionally(error)
                pendingCalls.values.forEach { it.replies.close(error) }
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
                unbind()
            }
        }
    }

    private fun bind(context: Context): Binding {
        binding?.let { return it }
        val connection = Binding(context)
        val intent = Intent(context, WebSandboxService::class.java)
        if (!context.bindService(intent, connection, Context.BIND_AUTO_CREATE)) {
            error("Unable to bind WebSandboxService")
        }
        binding = connection
        return connection
    }

    private fun unbind() {
        idleUnbindJob?.cancel()
        idleUnbindJob = null
        val connection = binding ?: return
        binding = null
        connection.ready.cancel()
        connection.context.unbindService(connection)
    }

    private fun scheduleUnbind() {
        if (pendingCalls.isNotEmpty()) return
        if (releaseWhenIdle || binding?.ready?.isCompleted == false) {
            unbind()
        } else if (binding != null) {
            idleUnbindJob?.cancel()
            val generation = ++idleUnbindGeneration
            idleUnbindJob = AppScope.ioScope.launch {
                delay(IDLE_UNBIND_DELAY_MS)
                synchronized(lock) {
                    if (generation == idleUnbindGeneration && pendingCalls.isEmpty()) unbind()
                }
            }
        }
    }

    fun release() {
        AppScope.ioScope.launch {
            synchronized(lock) {
                if (binding == null) return@synchronized
                releaseWhenIdle = true
                scheduleUnbind()
            }
        }
    }

    suspend fun runBpx(
        context: Context,
        extensionId: String,
        allowedDomains: Set<String>,
        storageDirPath: String,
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
        allowStorage: Boolean,
        slot: String,
        verifyOnly: Boolean = false,
        valid: () -> Boolean = { true },
        onLog: ((String) -> Unit)? = null,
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
        script: String,
        entryFunction: String,
        arg1Json: String,
        arg2Json: String,
        timeoutMs: Long,
        onEmit: ((String) -> Unit)?,
    ): String = execute(
        context = context,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        command = WebSandboxIpcProtocol.MSG_RUN_BPX,
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        ownerId = extensionId,
        command = if (verifyOnly) WebSandboxIpcProtocol.MSG_VERIFY else WebSandboxIpcProtocol.MSG_RUN_BPX,
        onLog = onLog,
        valid = valid,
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
        timeoutMs = timeoutMs,
        text = mapOf(
            WebSandboxIpcProtocol.KEY_SCRIPT to script,
            WebSandboxIpcProtocol.KEY_ARG1 to arg1Json,
            WebSandboxIpcProtocol.KEY_ARG2 to arg2Json,
        ),
        onEmit = onEmit,
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        putString(WebSandboxIpcProtocol.KEY_SLOT, slot)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        putString(WebSandboxIpcProtocol.KEY_SLOT, slot)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        putString(WebSandboxIpcProtocol.KEY_SLOT, slot)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        putString(WebSandboxIpcProtocol.KEY_SLOT, slot)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        putString(WebSandboxIpcProtocol.KEY_SLOT, slot)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        putString(WebSandboxIpcProtocol.KEY_EXTENSION_ID, extensionId)
        putStringArrayList(WebSandboxIpcProtocol.KEY_ALLOWED_DOMAINS, ArrayList(allowedDomains))
        putString(WebSandboxIpcProtocol.KEY_STORAGE_DIR, storageDirPath)
        putString(WebSandboxIpcProtocol.KEY_ENTRY_FUNCTION, entryFunction)
    }

    suspend fun runJsPlugin(
        context: Context,
        pluginId: String,
        storageRootPath: String,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        valid: () -> Boolean = { true },
        allowNetwork: Boolean,
        allowStorage: Boolean,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        valid: () -> Boolean = { true },
        allowNetwork: Boolean,
        allowStorage: Boolean,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        valid: () -> Boolean = { true },
        allowNetwork: Boolean,
        allowStorage: Boolean,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        valid: () -> Boolean = { true },
        allowNetwork: Boolean,
        allowStorage: Boolean,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        valid: () -> Boolean = { true },
        allowNetwork: Boolean,
        allowStorage: Boolean,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        script: String,
        expression: String,
        timeoutMs: Long,
    ): String = execute(
        context = context,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        command = WebSandboxIpcProtocol.MSG_RUN_JS_PLUGIN,
=======
        ownerId = pluginId,
        command = WebSandboxIpcProtocol.MSG_RUN_JS_PLUGIN,
        valid = valid,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        ownerId = pluginId,
        command = WebSandboxIpcProtocol.MSG_RUN_JS_PLUGIN,
        valid = valid,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        ownerId = pluginId,
        command = WebSandboxIpcProtocol.MSG_RUN_JS_PLUGIN,
        valid = valid,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        ownerId = pluginId,
        command = WebSandboxIpcProtocol.MSG_RUN_JS_PLUGIN,
        valid = valid,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        ownerId = pluginId,
        command = WebSandboxIpcProtocol.MSG_RUN_JS_PLUGIN,
        valid = valid,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        timeoutMs = timeoutMs,
        text = mapOf(
            WebSandboxIpcProtocol.KEY_SCRIPT to script,
            WebSandboxIpcProtocol.KEY_EXPRESSION to expression,
        ),
    ) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        putBoolean(WebSandboxIpcProtocol.KEY_NETWORK, allowNetwork)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        putBoolean(WebSandboxIpcProtocol.KEY_NETWORK, allowNetwork)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        putBoolean(WebSandboxIpcProtocol.KEY_NETWORK, allowNetwork)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        putBoolean(WebSandboxIpcProtocol.KEY_NETWORK, allowNetwork)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        putBoolean(WebSandboxIpcProtocol.KEY_NETWORK, allowNetwork)
        putBoolean(WebSandboxIpcProtocol.KEY_STORAGE, allowStorage)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        putString(WebSandboxIpcProtocol.KEY_PLUGIN_ID, pluginId)
        putString(WebSandboxIpcProtocol.KEY_STORAGE_ROOT, storageRootPath)
    }

    private suspend fun execute(
        context: Context,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
        ownerId: String,
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        ownerId: String,
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        ownerId: String,
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        ownerId: String,
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        ownerId: String,
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        command: Int,
        timeoutMs: Long,
        text: Map<String, String>,
        onEmit: ((String) -> Unit)? = null,
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        fill: Bundle.() -> Unit,
    ): String = withContext(Dispatchers.IO) {
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
        onLog: ((String) -> Unit)? = null,
        valid: () -> Boolean = { true },
        fill: Bundle.() -> Unit,
    ): String = withContext(Dispatchers.IO) {
        if (PluginSafety.isPaused(context)) throw PluginsPaused()
        val generation = PluginSafety.generation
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
        val runId = UUID.randomUUID().toString()
        val replies = Channel<Reply>(Channel.UNLIMITED, onUndeliveredElement = Reply::close)
        var remote: Messenger? = null
        var requestSent = false
        var terminalReceived = false
        try {
            val connection = synchronized(lock) {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                if (pendingCalls.isEmpty()) releaseWhenIdle = false
                pendingCalls[runId] = replies
=======
                if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                if (pendingCalls.isEmpty()) releaseWhenIdle = false
                pendingCalls[runId] = Pending(ownerId, replies, valid)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                if (pendingCalls.isEmpty()) releaseWhenIdle = false
                pendingCalls[runId] = Pending(ownerId, replies, valid)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                if (pendingCalls.isEmpty()) releaseWhenIdle = false
                pendingCalls[runId] = Pending(ownerId, replies, valid)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                if (pendingCalls.isEmpty()) releaseWhenIdle = false
                pendingCalls[runId] = Pending(ownerId, replies, valid)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                if (pendingCalls.isEmpty()) releaseWhenIdle = false
                pendingCalls[runId] = Pending(ownerId, replies, valid)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                idleUnbindJob?.cancel()
                idleUnbindJob = null
                bind(context.applicationContext)
            }
            val service = withTimeout(BIND_TIMEOUT_MS) { connection.ready.await() }
            remote = service
            val deadline = SystemClock.elapsedRealtime() + timeoutMs
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
            withTimeout(timeoutMs) {
=======
            withTimeout(timeoutMs + 1_000L) {
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
            withTimeout(timeoutMs + 1_000L) {
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
            withTimeout(timeoutMs + 1_000L) {
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
            withTimeout(timeoutMs + 1_000L) {
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
            withTimeout(timeoutMs + 1_000L) {
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                val request = Bundle()
                try {
                    request.fill()
                    request.putString(WebSandboxIpcProtocol.KEY_RUN_ID, runId)
                    request.putLong(WebSandboxIpcProtocol.KEY_DEADLINE_MS, deadline)
                    request.putBoolean(WebSandboxIpcProtocol.KEY_EMIT, onEmit != null)
                    for ((key, value) in text) {
                        WebSandboxIpcProtocol.putText(context, request, key, value)
                    }
                    ensureActive()
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                    if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                    check(valid()) { "扩展会话已变化" }
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                    if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                    check(valid()) { "扩展会话已变化" }
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                    if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                    check(valid()) { "扩展会话已变化" }
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                    if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                    check(valid()) { "扩展会话已变化" }
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                    if (generation != PluginSafety.generation || PluginSafety.paused.value) throw PluginsPaused()
                    check(valid()) { "扩展会话已变化" }
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                    service.send(Message.obtain(null, command).apply {
                        data = request
                        replyTo = replyMessenger
                    })
                    requestSent = true
                } finally {
                    WebSandboxIpcProtocol.closeFiles(request, *text.keys.toTypedArray())
                }
                for (reply in replies) {
                    try {
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
                        when (reply.what) {
=======
=======
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                        if (generation != PluginSafety.generation) throw PluginsPaused()
                        check(valid()) { "扩展会话已变化" }
                        when (reply.what) {
                            WebSandboxIpcProtocol.MSG_LOG -> onLog?.invoke(
                                WebSandboxIpcProtocol.readText(reply.data, WebSandboxIpcProtocol.KEY_PAYLOAD)
                            )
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
                            WebSandboxIpcProtocol.MSG_EMIT -> {
                                val value = WebSandboxIpcProtocol.readText(reply.data, WebSandboxIpcProtocol.KEY_PAYLOAD)
                                ensureActive()
                                onEmit?.invoke(value)
                            }
                            WebSandboxIpcProtocol.MSG_RESULT -> {
                                terminalReceived = true
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                return@withTimeout WebSandboxIpcProtocol.readText(reply.data, WebSandboxIpcProtocol.KEY_PAYLOAD)
                            }
                            WebSandboxIpcProtocol.MSG_ERROR -> {
                                terminalReceived = true
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
                                failurePolicy.recordHealthyResponse(generation, ownerId)
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
                                error(reply.data.getString(WebSandboxIpcProtocol.KEY_ERROR_MESSAGE).orEmpty())
                            }
                        }
                    } finally {
                        reply.close()
                    }
                }
                error("WebSandboxService disconnected")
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
        } catch (dead: SandboxDisconnected) {
            if (requestSent && dead.pauseAll) {
                withContext(NonCancellable) { PluginSafety.setPaused(context, true) }
            }
            throw dead
        } catch (timeout: TimeoutCancellationException) {
            ensureActive()
            if (requestSent && failurePolicy.recordTimeout(generation, ownerId)) {
                PluginSafety.setPaused(context, true)
            }
            throw IllegalStateException("扩展进程响应超时", timeout)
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
        } finally {
            if (requestSent && !terminalReceived) {
                val cancel = Message.obtain(null, WebSandboxIpcProtocol.MSG_CANCEL).apply {
                    data = Bundle().apply { putString(WebSandboxIpcProtocol.KEY_RUN_ID, runId) }
                }
                try {
                    remote?.send(cancel)
                } catch (_: android.os.RemoteException) {
                    // A dead service has already lost the run.
                }
            }
            synchronized(lock) {
                pendingCalls.remove(runId)
                scheduleUnbind()
            }
            replies.cancel()
        }
    }
}
