// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x86 implements uf2 {
    public final /* synthetic */ om3 a;
    public final /* synthetic */ int b;

    public x86(om3 om3Var, int i) {
        this.a = om3Var;
        this.b = i;
    }

    @Override // uf2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        xw7.f(this.b).k(xw7.s, new Object[0]);
    }

    @Override // uf2
    public final void a(TLRPC.User user) {
    }
}
