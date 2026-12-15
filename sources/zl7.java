// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zl7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public zl7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = db7.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
