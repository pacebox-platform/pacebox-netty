package tech.mhuang.pacebox.netty.client;

/**
 * netty客户端接口
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface MyNettyClient {

    void connect();

    void connect(String host, int port);
}
