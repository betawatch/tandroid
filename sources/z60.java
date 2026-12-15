// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z60 implements fz7 {
    public static final z60 a = new z60();
    public static final re4 b = re4.c("arch");
    public static final re4 c = re4.c("libraryName");
    public static final re4 d = re4.c("buildId");

    @Override // l64
    public final void a(Object obj, Object obj2) {
        r13 r13Var = (r13) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, ((p90) r13Var).a);
        p90 p90Var = (p90) r13Var;
        gz7Var.a(c, p90Var.b);
        gz7Var.a(d, p90Var.c);
    }
}
