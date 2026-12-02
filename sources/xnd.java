// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class xnd {
    public static final yd3 a = new yd3("NO_THREAD_ELEMENTS", (byte) 2);
    public static final ao2 b = new ao2(6);
    public static final ao2 c = new ao2(7);
    public static final ao2 d = new ao2(8);

    public static final void a(qy2 qy2Var, Object obj) {
        if (obj != a) {
            if (!(obj instanceof jwb)) {
                qy2Var.fold(null, c).getClass();
                nic.d();
                return;
            }
            my2[] my2VarArr = ((jwb) obj).b;
            int length = my2VarArr.length - 1;
            if (length < 0) {
                return;
            }
            my2 my2Var = my2VarArr[length];
            throw null;
        }
    }

    public static final Object b(qy2 qy2Var) {
        Object fold = qy2Var.fold(0, b);
        fold.getClass();
        return fold;
    }

    public static final Object c(qy2 qy2Var, Object obj) {
        if (obj == null) {
            obj = b(qy2Var);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return qy2Var.fold(new jwb(((Number) obj).intValue(), qy2Var), d);
        }
        nic.d();
        return null;
    }
}
