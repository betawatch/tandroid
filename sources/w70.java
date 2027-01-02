// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w70 implements vt7 {
    public static final w70 a = new w70();
    public static final ob4 b = ob4.c("arch");
    public static final ob4 c = ob4.c("model");
    public static final ob4 d = ob4.c("cores");
    public static final ob4 e = ob4.c("ram");
    public static final ob4 f = ob4.c("diskSpace");
    public static final ob4 g = ob4.c("simulator");
    public static final ob4 h = ob4.c("state");
    public static final ob4 i = ob4.c("manufacturer");
    public static final ob4 j = ob4.c("modelClass");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        ry2 ry2Var = (ry2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.e(b, ((na0) ry2Var).a);
        na0 na0Var = (na0) ry2Var;
        wt7Var.a(c, na0Var.b);
        wt7Var.e(d, na0Var.c);
        wt7Var.g(e, na0Var.d);
        wt7Var.g(f, na0Var.e);
        wt7Var.d(g, na0Var.f);
        wt7Var.e(h, na0Var.g);
        wt7Var.a(i, na0Var.h);
        wt7Var.a(j, na0Var.i);
    }
}
