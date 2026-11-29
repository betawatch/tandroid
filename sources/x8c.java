// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x8c implements m7b {
    public final /* synthetic */ e9c a;

    public x8c(e9c e9cVar) {
        this.a = e9cVar;
    }

    @Override // m7b
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // m7b
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // m7b
    public final void e(TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
