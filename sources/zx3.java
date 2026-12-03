// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zx3 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz3 b;

    public /* synthetic */ zx3(dz3 dz3Var, byte b) {
        this.a = b;
        this.b = dz3Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        dz3 dz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                cy0 cy0Var = dz3Var.c;
                boolean z = dz3Var.q1;
                boolean z2 = dz3Var.d;
                if (z != z2) {
                    dz3Var.q1 = z2;
                    cy0Var.clearAnimation();
                    float f = 0.0f;
                    if (dz3Var.d) {
                        int i = pl.q.y;
                        int i2 = dz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - dz3Var.t1, (-i2) / 3.0f));
                    }
                    cy0Var.animate().translationY(f).setDuration(250L).setInterpolator(hb.w).start();
                    break;
                }
                break;
            case 1:
                js1 js1Var = dz3Var.l1;
                if (!js1Var.q() && js1Var.getCurrentPosition() != num.intValue()) {
                    js1Var.D(num.intValue());
                    cz3 cz3Var = dz3Var.m1;
                    cz3Var.G = num.intValue();
                    cz3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = dz3.y1;
                dz3Var.C0(intValue);
                break;
        }
    }
}
