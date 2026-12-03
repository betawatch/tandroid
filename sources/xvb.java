// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xvb implements ewb {
    public boolean a;
    public final /* synthetic */ bw1 b;

    public xvb(bw1 bw1Var, boolean z) {
        this.b = bw1Var;
        this.a = z;
    }

    @Override // ewb
    public final void E(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        zv1 zv1Var = this.b.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, z, Boolean.valueOf(z2), false);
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
