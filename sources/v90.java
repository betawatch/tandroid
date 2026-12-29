// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v90 implements s08 {
    public static final v90 a = new v90();
    public static final lf4 b = lf4.c("processName");
    public static final lf4 c = lf4.c("pid");
    public static final lf4 d = lf4.c("importance");
    public static final lf4 e = lf4.c("defaultProcess");

    @Override // s64
    public final void a(Object obj, Object obj2) {
        py8 py8Var = (py8) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, py8Var.a);
        t08Var.e(c, py8Var.b);
        t08Var.e(d, py8Var.c);
        t08Var.d(e, py8Var.d);
    }
}
