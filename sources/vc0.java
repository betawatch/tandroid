// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc0 implements te, ul2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd0 b;

    public /* synthetic */ vc0(kd0 kd0Var, byte b) {
        this.a = b;
        this.b = kd0Var;
    }

    @Override // ul2
    public final void n(int i, int i2, boolean z) {
        kd0 kd0Var = this.b;
        if (i2 == 0) {
            fd0 fd0Var = kd0Var.h0;
            int i3 = fd0Var.c;
            if (i3 != i && (i3 == 0 || i == 0)) {
                fd0 a = fd0Var.a();
                kd0Var.h0 = a;
                kd0Var.a.b(a, true);
                kd0Var.B0();
            }
            kd0Var.h0.c = i;
        } else if (i2 == 1) {
            fd0 fd0Var2 = kd0Var.h0;
            int i4 = fd0Var2.d;
            if (i4 != i && (i4 == 0 || i == 0)) {
                fd0 a2 = fd0Var2.a();
                kd0Var.h0 = a2;
                kd0Var.a.b(a2, true);
                kd0Var.B0();
            }
            kd0Var.h0.d = i;
        } else if (i2 == 2) {
            fd0 fd0Var3 = kd0Var.h0;
            int i5 = fd0Var3.e;
            if (i5 != i && (i5 == 0 || i == 0)) {
                fd0 a3 = fd0Var3.a();
                kd0Var.h0 = a3;
                kd0Var.a.b(a3, true);
                kd0Var.B0();
            }
            kd0Var.h0.e = i;
        } else if (i2 == 3) {
            fd0 fd0Var4 = kd0Var.h0;
            int i6 = fd0Var4.f;
            if (i6 != i && (i6 == 0 || i == 0)) {
                fd0 a4 = fd0Var4.a();
                kd0Var.h0 = a4;
                kd0Var.a.b(a4, true);
                kd0Var.B0();
            }
            kd0Var.h0.f = i;
        }
        jq7.e().k(jq7.A4, new Object[0]);
        kd0Var.a.invalidate();
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        kd0 kd0Var = this.b;
        switch (b) {
            case 0:
                kd0Var.finishFragment();
                break;
            default:
                kd0Var.finishFragment();
                break;
        }
    }

    @Override // ul2
    public final int w(int i) {
        return 0;
    }

    @Override // ul2
    public final void i() {
    }

    @Override // ul2
    public final void g(boolean z) {
    }
}
