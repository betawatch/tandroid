// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wue implements q39 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ xue b;

    public wue(xue xueVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = xueVar;
        this.a = tL_forumTopic;
    }

    @Override // q39
    public final void k() {
        ave aveVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        aveVar.h0(tL_forumTopic.id);
        nm.i3(new joe((Object) this, (Object) tL_forumTopic, (byte) 5), 300L);
    }

    @Override // q39
    public final void i(ky7 ky7Var) {
    }
}
