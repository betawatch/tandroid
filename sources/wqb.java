// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wqb extends arb {
    public int d;

    @Override // arb
    public final int a(jrb jrbVar, crb crbVar, vqb vqbVar, int i, boolean z) {
        return Math.max(0, this.a - vqbVar.a(crbVar, i));
    }

    @Override // arb
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // arb
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // arb
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
