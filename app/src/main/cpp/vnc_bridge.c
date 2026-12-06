#include <jni.h>
#include <string.h>
#include <stdlib.h>

// TODO: 编译时取消注释
// #include <rfb/rfbclient.h>

static JNIEnv *g_env = NULL;
// static rfbClient *g_client = NULL;

JNIEXPORT jboolean JNICALL
Java_com_winlator842_utm_vnc_VncBridge_nativeConnect(
    JNIEnv *env, jobject thiz, jstring host, jint port, jstring password)
{
    g_env = env;
    const char *host_str = (*env)->GetStringUTFChars(env, host, NULL);

    // TODO: 实际使用 libvncclient
    // g_client = rfbGetClient(8, 3, 4); // bits_per_sample, samples_per_pixel, bytes_per_pixel
    // rfbClientSetPassword(g_client, password ? (*env)->GetStringUTFChars(env, password, NULL) : "");
    // int argc = 0;
    // char ​**​argv = NULL;
    // sprintf(port_str, "590%d", port);
    // if (!rfbInitClient(g_client, &argc, &argv)) {
    //     ... cleanup ...
    //     return JNI_FALSE;
    // }
    // if (rfbConnectToServer(g_client, host_str, port)) { ... }

    (*env)->ReleaseStringUTFChars(env, host, host_str);
    return JNI_TRUE; // stub: 先返回成功占位
}

JNIEXPORT void JNICALL
Java_com_winlator842_utm_vnc_VncBridge_nativeDisconnect(JNIEnv *env, jobject thiz)
{
    // if (g_client) { rfbCleanupClient(g_client); g_client = NULL; }
}

JNIEXPORT jbyteArray JNICALL
Java_com_winlator842_utm_vnc_VncBridge_nativeGetFrame(JNIEnv *env, jobject thiz)
{
    // TODO: 从 libvncclient framebuffer 拷贝 RGB565 帧
    // int size = g_client->width * g_client->height * 2;
    // jbyteArray buf = (*env)->NewByteArray(env, size);
    // ... copy framebuffer to buf ...
    return NULL; // stub
}

JNIEXPORT void JNICALL
Java_com_winlator842_utm_vnc_VncBridge_nativeSendMouse(
    JNIEnv *env, jobject thiz, jint x, jint y, jint buttonMask, jboolean press)
{
    // if (g_client) { SendPointerEvent(g_client, x, y, buttonMask); }
}

JNIEXPORT void JNICALL
Java_com_winlator842_utm_vnc_VncBridge_nativeSendKey(
    JNIEnv *env, jobject thiz, jint keyCode, jboolean press)
{
    // if (g_client) { SendKeyEvent(g_client, keyCode, press); }
}
