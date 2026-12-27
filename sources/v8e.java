// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v8e implements zmb {
    public final /* synthetic */ b9e a;

    public v8e(b9e b9eVar) {
        this.a = b9eVar;
    }

    @Override // zmb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // zmb
    public final boolean d() {
        return this.a.b.c();
    }

    @Override // zmb
    public final void e(TLRPC.Document document, String str, Object obj, dh7 dh7Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
