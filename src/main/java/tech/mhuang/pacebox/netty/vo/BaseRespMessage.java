package tech.mhuang.pacebox.netty.vo;


import java.io.Serializable;

/**
 * 通用应答
 *
 * @author mhuang
 * @since 1.0.0
 */
public class BaseRespMessage implements Serializable, BaseCheck {

    private static final long serialVersionUID = 1L;

    private HeaderRespStruct header = new HeaderRespStruct();

    private byte[] body;

    public void setBody(byte[] body) {
        this.body = body;
        this.getHeader().setMsgLength(body.length);
    }

    public byte checkcode() {
        return checkcode(body);
    }

    public void setHeader(HeaderRespStruct header) {
        this.header = header;
    }

    public HeaderRespStruct getHeader() {
        return header;
    }

    public byte[] getBody() {
        return body;
    }
}