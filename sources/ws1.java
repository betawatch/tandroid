// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ws1 extends e31 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ vf2 f;
    public final /* synthetic */ qx1 g;

    public /* synthetic */ ws1(qx1 qx1Var, int i, vf2 vf2Var, byte b) {
        this.d = b;
        this.g = qx1Var;
        this.e = i;
        this.f = vf2Var;
    }

    @Override // e31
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

    @Override // e31
    public final void d() {
        byte b = this.d;
        vf2 vf2Var = this.f;
        int i = this.e;
        qx1 qx1Var = this.g;
        switch (b) {
            case 0:
                qx1Var.Gc = i;
                qx1Var.Hc = 6;
                vf2Var.invalidate();
                break;
            case 1:
                qx1Var.Gc = i;
                qx1Var.Hc = 5;
                qx1Var.Jc = null;
                vf2Var.invalidate();
                break;
            default:
                qx1Var.Gc = i;
                qx1Var.Hc = 7;
                vf2Var.invalidate();
                break;
        }
    }
}
