// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xw1 extends f31 {
    public final /* synthetic */ wf2 d;
    public final /* synthetic */ bx1 e;

    public xw1(bx1 bx1Var, wf2 wf2Var) {
        this.e = bx1Var;
        this.d = wf2Var;
    }

    @Override // f31
    public final void c(boolean z) {
        if (z) {
            return;
        }
        an.i3(new vr1(this.e.a, (byte) 9), 250L);
    }

    @Override // f31
    public final void d() {
        rx1 rx1Var = this.e.a;
        wf2 wf2Var = this.d;
        rx1Var.Gc = wf2Var.getMessageObject().i1();
        rx1Var.Hc = 2;
        rx1Var.Ic = null;
        wf2Var.invalidate();
    }
}
