// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                    dc4Var.i(0, z, false);
                    break;
                } catch (Exception unused) {
                    dc4Var.h(0, false);
                    return;
                }
            case 1:
                String str = dc4Var.P0;
                if (g11.a) {
                    yc4.b("finished downloading file to " + dc4Var.L0 + " time = " + (System.currentTimeMillis() - dc4Var.d1) + " dc = " + dc4Var.T + " size = " + gl.j0(dc4Var.b0, false, false));
                }
                if (z) {
                    int i = dc4Var.b1;
                    if (i == 50331648) {
                        o4b.c(dc4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        o4b.c(dc4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        o4b.c(dc4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            o4b.c(dc4Var.R).g(a.f(), 5, 1);
                        } else {
                            o4b.c(dc4Var.R).g(a.f(), 7, 1);
                        }
                    }
                }
                dc4Var.g0.c(dc4Var, dc4Var.L0);
                break;
            default:
                dc4Var.Q = 0L;
                dc4Var.c(null, true, true);
                dc4Var.y = z;
                if (dc4Var.j0 != 0 && !dc4Var.e && !dc4Var.j && !dc4Var.r0) {
                    dc4Var.r();
                }
                dc4Var.q(-1);
                break;
        }
    }
}
