// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w3e implements mc9 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ x3e b;

    public w3e(x3e x3eVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = x3eVar;
        this.a = tL_forumTopic;
    }

    @Override // mc9
    public final void m() {
        a4e a4eVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        a4eVar.h0(tL_forumTopic.id);
        an.i3(new rud(this, tL_forumTopic, (byte) 8), 300L);
    }

    @Override // mc9
    public final void i(q58 q58Var) {
    }
}
