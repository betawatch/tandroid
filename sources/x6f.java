// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class x6f {
    public static void a(ui9 ui9Var, ewb ewbVar) {
        ui9Var.p(jwb.w0(jwb.Di, ewbVar), ewbVar != null ? ewbVar.b() : jwb.I.o());
    }

    public static int b(wl0 wl0Var) {
        if (wl0Var == null) {
            return 0;
        }
        return c(wl0Var) + (Math.max(0, wl0Var.c) > 0 ? am.M(kq1.j(r4, 1, 24, 28)) : 0);
    }

    public static int c(wl0 wl0Var) {
        if ((wl0Var == null ? 0 : wl0Var.k.size()) <= 0) {
            return 0;
        }
        return am.M(((r1 - 1) << 4) + 12);
    }

    public static int d(wl0 wl0Var) {
        if ((wl0Var == null ? 0 : wl0Var.k.size()) <= 0) {
            return 0;
        }
        return am.M(((r1 - 1) << 4) + 8);
    }
}
