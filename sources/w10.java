// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                rkc rkcVar = MediaController.z().j0;
                long U = rkcVar == null ? 0L : rkcVar.U();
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
                    z77 z77Var = MediaController.z().v0;
                    if (z77Var != null && z77Var.I3()) {
                        s20Var2.R0(z77Var, false);
                    }
                    if (s20Var2.w2 == -1 && x10Var.w > 0) {
                        if (j2 > 200 || s20Var2.x2 == 0.0f) {
                            x10Var.y = currentTimeMillis;
                            if (s20Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                rkc rkcVar2 = MediaController.z().j0;
                                if (rkcVar2 != null) {
                                    rkcVar2.f0();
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
