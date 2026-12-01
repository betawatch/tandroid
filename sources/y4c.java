// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y4c implements qz8 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ z4c b;

    public y4c(z4c z4cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = z4cVar;
        this.a = tL_forumTopic;
    }

    @Override // qz8
    public final void m() {
        c5c c5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        c5cVar.Y(tL_forumTopic.id);
        gl.e3(new sdb(this, tL_forumTopic, (byte) 22), 300L);
    }

    @Override // qz8
    public final void e(cu7 cu7Var) {
    }
}
