// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x10 b;

    public /* synthetic */ w10(x10 x10Var, byte b) {
        this.a = b;
        this.b = x10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x10 x10Var = this.b;
        switch (b) {
            case 0:
                int i = x10Var.w + 1;
                x10Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        gl.e3(this, 2000L);
                        break;
                    }
                } else {
                    s20 s20Var = x10Var.I;
                    s20Var.w2 = -1;
                    s20Var.x2 = MediaController.z().v0.b0;
                    x10Var.x = System.currentTimeMillis();
                    gl.e3(this, 2000L);
                    gl.d3(x10Var.F);
                    break;
                }
                break;
            default:
                s20 s20Var2 = x10Var.I;
                okc okcVar = MediaController.z().j0;
                long U = okcVar == null ? 0L : okcVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = s20Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - x10Var.x;
                    x10Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - x10Var.y;
                    int i2 = x10Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    s20Var2.x2 = f2;
                    a87 a87Var = MediaController.z().v0;
                    if (a87Var != null && a87Var.I3()) {
                        s20Var2.R0(a87Var, false);
                    }
                    if (s20Var2.w2 == -1 && x10Var.w > 0) {
                        if (j2 > 200 || s20Var2.x2 == 0.0f) {
                            x10Var.y = currentTimeMillis;
                            if (s20Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                okc okcVar2 = MediaController.z().j0;
                                if (okcVar2 != null) {
                                    okcVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f2);
                            }
                        }
                        if (x10Var.w > 0 && s20Var2.x2 > 0.0f) {
                            gl.e3(x10Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    x10Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
