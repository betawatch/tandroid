// default package

import android.graphics.Point;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ zh4(ci4 ci4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ci4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                ci4 ci4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (ci4Var.a0 != i2 || ci4Var.b0 != i3) {
                    ci4Var.a0 = i2;
                    ci4Var.b0 = i3;
                    int o = oia.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = pm.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (oia.o() == 0 && ((i = ci4Var.a0) > 1280 || ci4Var.b0 > 1280)) {
                        ci4Var.a0 = i / 2;
                        ci4Var.b0 /= 2;
                    }
                    int i5 = ci4Var.a0;
                    if (i5 > i4 || ci4Var.b0 > i4) {
                        int i6 = ci4Var.b0;
                        if (i5 > i6) {
                            ci4Var.b0 = (int) (i6 / (i4 / i5));
                            ci4Var.a0 = i4;
                        } else {
                            ci4Var.a0 = (int) (i5 / (i4 / i6));
                            ci4Var.b0 = i4;
                        }
                    }
                    ci4Var.d0 = false;
                    ci4Var.d();
                    ci4Var.h0.run();
                    break;
                }
                break;
            case 1:
                ci4 ci4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                ci4Var2.n = i7;
                ci4Var2.r = i8;
                break;
            default:
                ci4 ci4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                sn0 sn0Var = ci4Var3.M;
                sn0Var.l = i9;
                sn0Var.m = i10;
                break;
        }
    }
}
