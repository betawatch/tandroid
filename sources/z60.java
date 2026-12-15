// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class z60 implements gz7 {
    public static final z60 a = new z60();
    public static final se4 b = se4.c("arch");
    public static final se4 c = se4.c("libraryName");
    public static final se4 d = se4.c("buildId");

    @Override // m64
    public final void a(Object obj, Object obj2) {
        r13 r13Var = (r13) obj;
        hz7 hz7Var = (hz7) obj2;
        hz7Var.a(b, ((p90) r13Var).a);
        p90 p90Var = (p90) r13Var;
        hz7Var.a(c, p90Var.b);
        hz7Var.a(d, p90Var.c);
    }
}
