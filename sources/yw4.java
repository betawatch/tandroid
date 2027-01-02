// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n39 b;

    public /* synthetic */ yw4(n39 n39Var, byte b) {
        this.a = b;
        this.b = n39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        n39 n39Var = this.b;
        switch (b) {
            case 0:
                n39Var.D(false);
                break;
            case 1:
                n39Var.getClass();
                try {
                    wl0 wl0Var = n39Var.D0;
                    if (wl0Var != null) {
                        wl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                pm.h3(n39Var.B0);
                break;
            case 2:
                n39Var.T = null;
                n39Var.l();
                break;
            case 3:
                n39Var.b0 = true;
                if ((!n39Var.m0 && n39Var.a0) || (n39Var.U == null && n39Var.V != null)) {
                    n39Var.t();
                }
                n39Var.l();
                break;
            case 4:
                if (!n39Var.n0 && !n39Var.Z && n39Var.f() && n39Var.S == null) {
                    n39Var.z0 = true;
                    if (n39.V0 == null) {
                        n39.k();
                    }
                    wl0.A++;
                    lp3 lp3Var = n39.V0;
                    yw4 yw4Var = new yw4(n39Var, b2);
                    n39Var.S = yw4Var;
                    lp3Var.postRunnable(yw4Var);
                    break;
                }
                break;
            case 5:
                if (n39Var.S != null) {
                    wl0.d();
                    n39Var.S = null;
                }
                n39Var.z0 = false;
                n39Var.l();
                Runnable runnable = n39Var.C0;
                if (runnable != null) {
                    runnable.run();
                    n39Var.C0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = n39Var.e();
                    if (i == 1) {
                        if (n39Var.W != null) {
                            createBitmap = n39Var.W;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(n39Var.b, n39Var.c, n39Var.K ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            n39Var.W = createBitmap;
                            z = false;
                        }
                        int x = n39Var.x(createBitmap, z);
                        if (x == 1) {
                            n39Var.V = createBitmap;
                            n39Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    n39Var.I0 = 0;
                    pm.h3(n39Var.y0);
                } else if (i == 2) {
                    pm.i3(n39Var.x0, n39Var.I0);
                    n39Var.I0 = Math.min((Math.max(n39Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    pm.h3(n39Var.x0);
                }
                CountDownLatch countDownLatch = n39Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                n39Var.h();
                break;
            default:
                n39Var.start();
                break;
        }
    }
}
