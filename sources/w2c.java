// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w2c implements ox8 {
    public final /* synthetic */ TLRPC.TL_forumTopic a;
    public final /* synthetic */ x2c b;

    public w2c(x2c x2cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = x2cVar;
        this.a = tL_forumTopic;
    }

    @Override // ox8
    public final void j() {
        a3c a3cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        a3cVar.Z(tL_forumTopic.id);
        hm.d3(new wbb(this, tL_forumTopic, (byte) 19), 300L);
    }

    @Override // ox8
    public final void e(bs7 bs7Var) {
    }
}
