// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z70 implements vt7 {
    public static final z70 a = new z70();
    public static final ob4 b = ob4.c("baseAddress");
    public static final ob4 c = ob4.c("size");
    public static final ob4 d = ob4.c("name");
    public static final ob4 e = ob4.c("uuid");

    @Override // c34
    public final void a(Object obj, Object obj2) {
        sy2 sy2Var = (sy2) obj;
        wt7 wt7Var = (wt7) obj2;
        wt7Var.g(b, ((ta0) sy2Var).a);
        ta0 ta0Var = (ta0) sy2Var;
        wt7Var.g(c, ta0Var.b);
        wt7Var.a(d, ta0Var.c);
        String str = ta0Var.d;
        wt7Var.a(e, str != null ? str.getBytes(jz2.a) : null);
    }
}
