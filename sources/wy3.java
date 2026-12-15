// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wy3 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a04 b;

    public /* synthetic */ wy3(a04 a04Var, byte b) {
        this.a = b;
        this.b = a04Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        a04 a04Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                my0 my0Var = a04Var.c;
                boolean z = a04Var.q1;
                boolean z2 = a04Var.d;
                if (z != z2) {
                    a04Var.q1 = z2;
                    my0Var.clearAnimation();
                    float f = 0.0f;
                    if (a04Var.d) {
                        int i = bm.q.y;
                        int i2 = a04Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - a04Var.t1, (-i2) / 3.0f));
                    }
                    my0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 1:
                rs1 rs1Var = a04Var.l1;
                if (!rs1Var.r() && rs1Var.getCurrentPosition() != num.intValue()) {
                    rs1Var.E(num.intValue());
                    zz3 zz3Var = a04Var.m1;
                    zz3Var.G = num.intValue();
                    zz3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = a04.y1;
                a04Var.C0(intValue);
                break;
        }
    }
}
