package tech.mhuang.pacebox.netty.cache;

import lombok.Data;

@Data
class CacheKey {

    private String channelId = "";

    private int msgId;

    public CacheKey() {

    }

    @Override
    public boolean equals(Object obj) {
        boolean checkEqs = Boolean.FALSE;
        if (this == obj) {
            checkEqs = Boolean.TRUE;
        } else if (obj instanceof CacheKey cacheKey) {
            checkEqs = channelId.equals(cacheKey.channelId) &&
                    msgId == cacheKey.msgId;
        }
        return checkEqs;
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + channelId.hashCode();
        result = 31 * result + msgId;
        return result;
    }

    public CacheKey(String channelId, int msgId) {
        this.channelId = channelId;
        this.msgId = msgId;
    }
}
