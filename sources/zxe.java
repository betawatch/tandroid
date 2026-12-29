// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zxe implements i59 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ aye b;

    public zxe(aye ayeVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = ayeVar;
        this.a = tL_forumTopic;
    }

    @Override // i59
    public final void k() {
        dye dyeVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        dyeVar.h0(tL_forumTopic.id);
        nm.i3(new lne((Object) this, (Object) tL_forumTopic, (byte) 10), 300L);
    }

    @Override // i59
    public final void i(qz7 qz7Var) {
    }
}
