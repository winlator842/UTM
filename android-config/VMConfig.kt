package com.winlator842.utm.config

data class VMConfig(
    val name: String = "New VM",
    val architecture: ArchType = ArchType.AARCH64,
    val memoryMB: Int = 2048,
    val cpus: Int = 4,
    val drives: List<VMDrive> = emptyList(),
    val network: VMNetwork = VMNetwork(),
    val display: VMDisplay = VMDisplay()
)

enum class ArchType { AARCH64, X86_64, ARMV7 }

data class VMDrive(
    val interfaceType: DriveInterface = DriveInterface.VIRTIO_BLK,
    val imagePath: String = "",
    val sizeBytes: Long = 0L,
    val readOnly: Boolean = false,
    val format: ImageFormat = ImageFormat.QCOW2
)

enum class DriveInterface { VIRTIO_BLK, IDE }
enum class ImageFormat { QCOW2, RAW, ISO }

data class VMNetwork(
    val mode: NetworkMode = NetworkMode.SHARED,
    val address: String = "",
    val portForwards: List<PortForward> = emptyList()
)

enum class NetworkMode { SHARED, BRIDGED, HOST_ONLY }

data class PortForward(
    val hostPort: Int = 0,
    val guestPort: Int = 0
)

data class VMDisplay(
    val width: Int = 1024,
    val height: Int = 768,
    val scaling: DisplayScale = DisplayScale.SCALED_TO_FIT
)

enum class DisplayScale { SCALED_TO_FIT, NONE }
