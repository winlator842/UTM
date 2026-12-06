package com.winlator842.utm.vnc

/​**​
 * Kotlin 侧 VNC 桥接
 * 实际 C 实现需要 libvncclient + NDK 编译为 .so
 * 这里先写好接口层，后续用 CMakeLists.txt 编译 native 库
 */
class VncBridge {

    companion object {
        init {
            // TODO: 编译完成后取消注释
            // System.loadLibrary("vncbridge")
        }
    }

    fun connect(host: String, port: Int, password: String?): Boolean {
        return nativeConnect(host, port, password)
    }

    fun disconnect() {
        nativeDisconnect()
    }

    /​**​ 返回当前帧的 RGB565 ByteArray（width * height * 2） */
    fun getFrame(): ByteArray? = nativeGetFrame()

    fun sendMouseEvent(x: Int, y: Int, buttonMask: Int, press: Boolean) {
        nativeSendMouse(x, y, buttonMask, press)
    }

    fun sendKeyEvent(keyCode: Int, press: Boolean) {
        nativeSendKey(keyCode, press)
    }

    // ---- native 方法声明 ----
    private external fun nativeConnect(host: String, port: Int, password: String?): Boolean
    private external fun nativeDisconnect()
    private external fun nativeGetFrame(): ByteArray?
    private external fun nativeSendMouse(x: Int, y: Int, buttonMask: Int, press: Boolean)
    private external fun nativeSendKey(keyCode: Int, press: Boolean)
}
