// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 y74, still in use, count: 1, list:
  (r4v1 y74) from 0x0033: FILLED_NEW_ARRAY (r1v1 y74), (r0v0 y74), (r5v1 y74), (r4v1 y74) A[WRAPPED] (LINE:52) elemType: y74
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y74 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final y74[] e;
    public final byte a;

    static {
        y74 y74Var = b;
        y74 y74Var2 = c;
        y74 y74Var3 = d;
        e = new y74[]{y74Var2, y74Var, y74Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y74(int i) {
        this.a = i;
    }

    public static y74 valueOf(String str) {
        return (y74) Enum.valueOf(y74.class, str);
    }

    public static y74[] values() {
        return (y74[]) f.clone();
    }
}
