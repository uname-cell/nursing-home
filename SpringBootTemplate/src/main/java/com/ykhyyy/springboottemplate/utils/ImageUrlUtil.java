package com.ykhyyy.springboottemplate.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/**
 * 图片URL工具类
 * 用于获取本机内网IP并拼接图片访问地址，确保局域网内其他设备可以访问
 */
@Slf4j
@Component
public class ImageUrlUtil {

    private static final String SERVER_PORT = "8079";
    private static final String FILE_PATH_PREFIX = "/files/";

    /**
     * 获取本机内网IP地址
     * 优先返回非127.0.0.1的IPv4地址
     *
     * @return 内网IP地址，获取失败返回127.0.0.1
     */
    public static String getLocalIp() {
        try {
            Enumeration<NetworkInterface> allNetInterfaces = NetworkInterface.getNetworkInterfaces();
            while (allNetInterfaces.hasMoreElements()) {
                NetworkInterface netInterface = allNetInterfaces.nextElement();
                // 跳过回环接口和未启用的接口
                if (netInterface.isLoopback() || netInterface.isVirtual() || !netInterface.isUp()) {
                    continue;
                }
                Enumeration<InetAddress> addresses = netInterface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress ip = addresses.nextElement();
                    if (ip instanceof Inet4Address && !ip.isLoopbackAddress()) {
                        String hostAddress = ip.getHostAddress();
                        // 过滤掉虚拟机的IP地址（通常以特定开头）
                        if (!hostAddress.startsWith("172.16.") && !hostAddress.startsWith("172.17.") && !hostAddress.startsWith("172.18.")) {
                            return hostAddress;
                        }
                    }
                }
            }
        } catch (SocketException e) {
            log.warn("获取本机IP失败，使用默认值: {}", e.getMessage());
        }
        return "127.0.0.1";
    }

    /**
     * 拼接完整的图片访问URL
     *
     * @param fileName 文件名
     * @return 完整的图片访问URL，格式：ip:8079/files/xxx.jpg
     */
    public static String buildImageUrl(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }
        // 如果已经是完整URL，直接返回
        if (fileName.startsWith("http://")) {
            return fileName;
        }
        // 如果已经包含 :8079/files/ 格式，直接返回
        if (fileName.contains(":8079" + FILE_PATH_PREFIX)) {
            return fileName;
        }
        // 拼接完整的URL
        return getLocalIp() + ":" + SERVER_PORT + FILE_PATH_PREFIX + fileName;
    }

    /**
     * 拼接完整的图片访问URL（带http前缀）
     *
     * @param fileName 文件名
     * @return 完整的图片访问URL，格式：http://ip:8079/files/xxx.jpg
     */
    public static String buildFullImageUrl(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }
        // 如果已经是完整URL，直接返回
        if (fileName.startsWith("http://")) {
            return fileName;
        }
        return "http://" + getLocalIp() + ":" + SERVER_PORT + FILE_PATH_PREFIX + fileName;
    }

    /**
     * 获取文件访问路径（不含IP，仅含端口和路径）
     * 用于存储到数据库的格式：:8079/files/xxx.jpg
     *
     * @param fileName 文件名
     * @return 文件访问路径
     */
    public static String getFilePath(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return "";
        }
        return ":" + SERVER_PORT + FILE_PATH_PREFIX + fileName;
    }

    /**
     * 从完整URL中提取文件名
     *
     * @param url 完整URL或文件名
     * @return 文件名
     */
    public static String extractFileName(String url) {
        if (url == null || url.isEmpty()) {
            return "";
        }
        // 如果包含 /files/，提取其后的文件名
        int filesIndex = url.lastIndexOf(FILE_PATH_PREFIX);
        if (filesIndex >= 0) {
            return url.substring(filesIndex + FILE_PATH_PREFIX.length());
        }
        // 如果包含 /，提取最后一段
        int lastSlashIndex = url.lastIndexOf('/');
        if (lastSlashIndex >= 0) {
            return url.substring(lastSlashIndex + 1);
        }
        return url;
    }
}
