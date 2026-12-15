// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z60 implements iz7 {
    public static final z60 a = new z60();
    public static final se4 b = se4.c("arch");
    public static final se4 c = se4.c("libraryName");
    public static final se4 d = se4.c("buildId");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        r13 r13Var = (r13) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((p90) r13Var).a);
        p90 p90Var = (p90) r13Var;
        jz7Var.a(c, p90Var.b);
        jz7Var.a(d, p90Var.c);
    }
}
