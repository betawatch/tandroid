// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xl7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public xl7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = bb7.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
