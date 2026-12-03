// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class xod {
    public static final iu5 a = new iu5("NO_THREAD_ELEMENTS");
    public static final no2 b = new no2(6);
    public static final no2 c = new no2(7);
    public static final no2 d = new no2(8);

    public static final void a(jz2 jz2Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof cxb)) {
                jz2Var.fold(null, c).getClass();
                rkc.c();
                return;
            }
            fz2[] fz2VarArr = ((cxb) obj).b;
            int length = fz2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            fz2 fz2Var = fz2VarArr[length];
            throw null;
        }
    }

    public static final Object b(jz2 jz2Var) {
        Object fold = jz2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(jz2 jz2Var, Object obj) {
        if (obj == null) {
            obj = b(jz2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return jz2Var.fold(new cxb(((Number) obj).intValue(), jz2Var), d);
        }
        rkc.c();
        return null;
    }
}
