package tech.mhuang.pacebox.netty.server;

/**
 * netty 服务端接口
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface MyNettyServer {

    void bind();
    void bind(int port);
}
