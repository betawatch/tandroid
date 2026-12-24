// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xe6 implements ai2 {
    public final /* synthetic */ gq3 a;
    public final /* synthetic */ int b;

    public xe6(gq3 gq3Var, int i) {
        this.a = gq3Var;
        this.b = i;
    }

    @Override // ai2
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        j38.f(this.b).k(j38.s, new Object[0]);
    }

    @Override // ai2
    public final void a(TLRPC.User user) {
    }
}
