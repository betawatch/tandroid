// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zcf implements i7b {
    public final /* synthetic */ edf a;

    public zcf(edf edfVar) {
        this.a = edfVar;
    }

    @Override // i7b
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // i7b
    public final void d(TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }

    @Override // i7b
    public final boolean e() {
        return this.a.b.c();
    }
}
