// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vbc implements kab {
    public final /* synthetic */ bcc a;

    public vbc(bcc bccVar) {
        this.a = bccVar;
    }

    @Override // kab
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // kab
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // kab
    public final void e(TLRPC.Document document, String str, Object obj, p87 p87Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
