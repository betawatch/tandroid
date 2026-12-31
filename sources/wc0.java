// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc0 implements te, qm2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld0 b;

    public /* synthetic */ wc0(ld0 ld0Var, byte b) {
        this.a = b;
        this.b = ld0Var;
    }

    @Override // qm2
    public final int h0(int i) {
        return 0;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        ld0 ld0Var = this.b;
        switch (b) {
            case 0:
                ld0Var.finishFragment();
                break;
            default:
                ld0Var.finishFragment();
                break;
        }
    }

    @Override // qm2
    public final void v(int i, int i2, boolean z) {
        ld0 ld0Var = this.b;
        if (i2 == 0) {
            gd0 gd0Var = ld0Var.h0;
            int i3 = gd0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                gd0 a = gd0Var.a();
                ld0Var.h0 = a;
                ld0Var.a.b(a, true);
                ld0Var.A0();
            }
            ld0Var.h0.c = i;
        } else if (i2 == 1) {
            gd0 gd0Var2 = ld0Var.h0;
            int i4 = gd0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                gd0 a2 = gd0Var2.a();
                ld0Var.h0 = a2;
                ld0Var.a.b(a2, true);
                ld0Var.A0();
            }
            ld0Var.h0.d = i;
        } else if (i2 == 2) {
            gd0 gd0Var3 = ld0Var.h0;
            int i5 = gd0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                gd0 a3 = gd0Var3.a();
                ld0Var.h0 = a3;
                ld0Var.a.b(a3, true);
                ld0Var.A0();
            }
            ld0Var.h0.e = i;
        } else if (i2 == 3) {
            gd0 gd0Var4 = ld0Var.h0;
            int i6 = gd0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                gd0 a4 = gd0Var4.a();
                ld0Var.h0 = a4;
                ld0Var.a.b(a4, true);
                ld0Var.A0();
            }
            ld0Var.h0.f = i;
        }
        ws7.e().k(ws7.A4, new Object[0]);
        ld0Var.a.invalidate();
    }

    @Override // qm2
    public final void g() {
    }

    @Override // qm2
    public final void f(boolean z) {
    }
}
