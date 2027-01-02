// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x70 implements vt7 {
    public static final x70 a = new x70();
    public static final ob4 b = ob4.c("generator");
    public static final ob4 c = ob4.c("identifier");
    public static final ob4 d = ob4.c("appQualitySessionId");
    public static final ob4 e = ob4.c("startedAt");
    public static final ob4 f = ob4.c("endedAt");
    public static final ob4 g = ob4.c("crashed");
    public static final ob4 h = ob4.c("app");
    public static final ob4 i = ob4.c("user");
    public static final ob4 j = ob4.c("os");
    public static final ob4 k = ob4.c("device");
    public static final ob4 l = ob4.c("events");
    public static final ob4 m = ob4.c("generatorType");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        iz2 iz2Var = (iz2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.a(b, ((ja0) iz2Var).a);
        ja0 ja0Var = (ja0) iz2Var;
        wt7Var.a(c, ja0Var.b.getBytes(jz2.a));
        wt7Var.a(d, ja0Var.c);
        wt7Var.g(e, ja0Var.d);
        wt7Var.a(f, ja0Var.e);
        wt7Var.d(g, ja0Var.f);
        wt7Var.a(h, ja0Var.g);
        wt7Var.a(i, ja0Var.h);
        wt7Var.a(j, ja0Var.i);
        wt7Var.a(k, ja0Var.j);
        wt7Var.a(l, ja0Var.k);
        wt7Var.e(m, ja0Var.l);
    }
}
