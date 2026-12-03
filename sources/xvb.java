// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xvb implements ewb {
    public boolean a;
    public final /* synthetic */ cw1 b;

    public xvb(cw1 cw1Var, boolean z) {
        this.b = cw1Var;
        this.a = z;
    }

    @Override // ewb
    public final void E(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        aw1 aw1Var = this.b.Da;
        aw1Var.q(aw1Var.f, aw1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // ewb
    public final boolean b() {
        return this.a;
    }

    @Override // ewb
    public final boolean p() {
        return true;
    }
}
