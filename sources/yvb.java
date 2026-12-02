// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
