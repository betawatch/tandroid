// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yoc implements imb {
    public final /* synthetic */ epc a;

    public yoc(epc epcVar) {
        this.a = epcVar;
    }

    @Override // imb
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // imb
    public final boolean d() {
        return this.a.b.c();
    }

    @Override // imb
    public final void e(TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
