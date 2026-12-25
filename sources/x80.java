// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x80 implements k68 {
    public static final x80 a = new x80();
    public static final hj4 b = hj4.c("baseAddress");
    public static final hj4 c = hj4.c("size");
    public static final hj4 d = hj4.c("name");
    public static final hj4 e = hj4.c("uuid");

    @Override // la4
    public final void a(Object obj, Object obj2) {
        h43 h43Var = (h43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.g(b, ((rb0) h43Var).a);
        rb0 rb0Var = (rb0) h43Var;
        l68Var.g(c, rb0Var.b);
        l68Var.a(d, rb0Var.c);
        String str = rb0Var.d;
        l68Var.a(e, str != null ? str.getBytes(y43.a) : null);
    }
}
