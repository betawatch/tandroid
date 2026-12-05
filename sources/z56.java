// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z56 implements df2 {
    public final /* synthetic */ rl3 a;
    public final /* synthetic */ int b;

    public z56(rl3 rl3Var, int i) {
        this.a = rl3Var;
        this.b = i;
    }

    @Override // df2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        rt7.f(this.b).k(rt7.s, new Object[0]);
    }

    @Override // df2
    public final void a(TLRPC.User user) {
    }
}
