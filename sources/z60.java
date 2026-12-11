// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z60 implements fy7 {
    public static final z60 a = new z60();
    public static final be4 b = be4.c("pid");
    public static final be4 c = be4.c("processName");
    public static final be4 d = be4.c("reasonCode");
    public static final be4 e = be4.c("importance");
    public static final be4 f = be4.c("pss");
    public static final be4 g = be4.c("rss");
    public static final be4 h = be4.c("timestamp");
    public static final be4 i = be4.c("traceFile");
    public static final be4 j = be4.c("buildIdMappingForArch");

    @Override // v54
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.e(b, ((n90) g13Var).a);
        n90 n90Var = (n90) g13Var;
        gy7Var.a(c, n90Var.b);
        gy7Var.e(d, n90Var.c);
        gy7Var.e(e, n90Var.d);
        gy7Var.g(f, n90Var.e);
        gy7Var.g(g, n90Var.f);
        gy7Var.g(h, n90Var.g);
        gy7Var.a(i, n90Var.h);
        gy7Var.a(j, n90Var.i);
    }
}
