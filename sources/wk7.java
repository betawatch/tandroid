// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wk7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public wk7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = ca7.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
