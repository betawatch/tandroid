// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xs1 extends f31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wf2 f;
    public final /* synthetic */ rx1 g;

    public /* synthetic */ xs1(rx1 rx1Var, int i, wf2 wf2Var, byte b) {
        this.d = b;
        this.g = rx1Var;
        this.e = i;
        this.f = wf2Var;
    }

    @Override // f31
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    an.i3(new bf((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    an.i3(new bf((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    an.i3(new bf((Object) this, this.e, (byte) 20), 240L);
                    break;
                }
                break;
        }
    }

    @Override // f31
    public final void d() {
        byte b = this.d;
        wf2 wf2Var = this.f;
        int i = this.e;
        rx1 rx1Var = this.g;
        switch (b) {
            case 0:
                rx1Var.Gc = i;
                rx1Var.Hc = 6;
                wf2Var.invalidate();
                break;
            case 1:
                rx1Var.Gc = i;
                rx1Var.Hc = 5;
                rx1Var.Jc = null;
                wf2Var.invalidate();
                break;
            default:
                rx1Var.Gc = i;
                rx1Var.Hc = 7;
                wf2Var.invalidate();
                break;
        }
    }
}
