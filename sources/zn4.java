// default package

import android.graphics.Point;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ zn4(co4 co4Var, int i, int i2, byte b) {
        this.a = b;
        this.b = co4Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                co4 co4Var = this.b;
                int i2 = this.c;
                int i3 = this.d;
                if (co4Var.a0 != i2 || co4Var.b0 != i3) {
                    co4Var.a0 = i2;
                    co4Var.b0 = i3;
                    int o = pwa.o();
                    int i4 = 1920;
                    if (o != 1) {
                        if (o != 2) {
                            i4 = 720;
                        } else {
                            Point point = an.q;
                            i4 = Math.min(1920, Math.max(point.x, point.y));
                        }
                    }
                    if (pwa.o() == 0 && ((i = co4Var.a0) > 1280 || co4Var.b0 > 1280)) {
                        co4Var.a0 = i / 2;
                        co4Var.b0 /= 2;
                    }
                    int i5 = co4Var.a0;
                    if (i5 > i4 || co4Var.b0 > i4) {
                        int i6 = co4Var.b0;
                        if (i5 > i6) {
                            co4Var.b0 = (int) (i6 / (i4 / i5));
                            co4Var.a0 = i4;
                        } else {
                            co4Var.a0 = (int) (i5 / (i4 / i6));
                            co4Var.b0 = i4;
                        }
                    }
                    co4Var.d0 = false;
                    co4Var.d();
                    co4Var.h0.run();
                    break;
                }
                break;
            case 1:
                co4 co4Var2 = this.b;
                int i7 = this.c;
                int i8 = this.d;
                co4Var2.n = i7;
                co4Var2.r = i8;
                break;
            default:
                co4 co4Var3 = this.b;
                int i9 = this.c;
                int i10 = this.d;
                uo0 uo0Var = co4Var3.M;
                uo0Var.l = i9;
                uo0Var.m = i10;
                break;
        }
    }
}
