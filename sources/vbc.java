// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
