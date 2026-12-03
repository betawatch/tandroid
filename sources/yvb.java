// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yvb implements fwb {
    public boolean a;
    public final /* synthetic */ bw1 b;

    public yvb(bw1 bw1Var, boolean z) {
        this.b = bw1Var;
        this.a = z;
    }

    @Override // fwb
    public final void E(boolean z) {
        boolean z2 = !this.a;
        this.a = z2;
        zv1 zv1Var = this.b.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, z, Boolean.valueOf(z2), false);
    }

    @Override // fwb
    public final boolean b() {
        return this.a;
    }

    @Override // fwb
    public final boolean p() {
        return true;
    }
}
