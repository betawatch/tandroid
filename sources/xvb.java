// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xvb extends nwb {
    public final /* synthetic */ bw1 m2;
    public final /* synthetic */ boolean n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xvb(Object obj, bw1 bw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = bw1Var;
        this.n2 = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        zv1 zv1Var = this.m2.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
