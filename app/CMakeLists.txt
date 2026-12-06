cmake_minimum_required(VERSION 3.22.1)
project(vncbridge)

# TODO: 先手动下载 libvncclient 源码放到 cpp/libvncclient/
# git clone --depth=1 https://github.com/LibVNC/libvncserver cpp/libvncclient

add_library(
    vncbridge SHARED
    src/main/cpp/vnc_bridge.c
    # 后续加上:
    # src/main/cpp/libvncclient/libvncclient/*.c
)

target_link_libraries(vncbridge PRIVATE log)
