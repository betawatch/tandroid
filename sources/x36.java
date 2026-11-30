// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x36 implements wd2 {
    public final /* synthetic */ gk3 a;
    public final /* synthetic */ int b;

    public x36(gk3 gk3Var, int i) {
        this.a = gk3Var;
        this.b = i;
    }

    @Override // wd2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        lq7.f(this.b).k(lq7.s, new Object[0]);
    }

    @Override // wd2
    public final void a(TLRPC.User user) {
    }
}
