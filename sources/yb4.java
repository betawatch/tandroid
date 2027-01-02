// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class yb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ yb4(dc4 dc4Var, boolean z, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                try {
                    dc4Var.k(0, z, false);
                    break;
                } catch (Exception unused) {
                    dc4Var.j(0, false);
                    return;
                }
            case 1:
                String str = dc4Var.M0;
                if (i21.a) {
                    xc4.b("finished downloading file to " + dc4Var.I0 + " time = " + (System.currentTimeMillis() - dc4Var.a1) + " dc = " + dc4Var.S + " size = " + pm.j0(dc4Var.a0, false, false));
                }
                if (z) {
                    int i = dc4Var.Y0;
                    if (i == 50331648) {
                        vza.c(dc4Var.Q).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        vza.c(dc4Var.Q).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        vza.c(dc4Var.Q).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            vza.c(dc4Var.Q).g(a.f(), 5, 1);
                        } else {
                            vza.c(dc4Var.Q).g(a.f(), 7, 1);
                        }
                    }
                }
                dc4Var.f0.c(dc4Var, dc4Var.I0);
                break;
            default:
                dc4Var.P = 0L;
                dc4Var.e(null, true, true);
                dc4Var.y = z;
                if (dc4Var.i0 != 0 && !dc4Var.e && !dc4Var.j && !dc4Var.q0) {
                    dc4Var.t();
                }
                dc4Var.s(-1);
                break;
        }
    }
}
