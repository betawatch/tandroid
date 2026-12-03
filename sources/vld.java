// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class vld {
    public static final ju5 a = new ju5("COMPLETING_ALREADY");
    public static final ju5 b = new ju5("COMPLETING_WAITING_CHILDREN");
    public static final ju5 c = new ju5("COMPLETING_RETRY");
    public static final ju5 d = new ju5("TOO_LATE_TO_CANCEL");
    public static final ju5 e = new ju5("SEALED");
    public static final u44 f = new u44(false);
    public static final u44 g = new u44(true);

    public static final Object a(Object obj) {
        dt5 dt5Var = obj instanceof dt5 ? (dt5) obj : null;
        return dt5Var != null ? dt5Var.a : obj;
    }
}
