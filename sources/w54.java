// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 w54, still in use, count: 1, list:
  (r4v1 w54) from 0x0033: FILLED_NEW_ARRAY (r1v1 w54), (r0v0 w54), (r5v1 w54), (r4v1 w54) A[WRAPPED] (LINE:52) elemType: w54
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
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w54 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final w54[] e;
    public final byte a;

    static {
        w54 w54Var = b;
        w54 w54Var2 = c;
        w54 w54Var3 = d;
        e = new w54[]{w54Var2, w54Var, w54Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w54(int i) {
        this.a = i;
    }

    public static w54 valueOf(String str) {
        return (w54) Enum.valueOf(w54.class, str);
    }

    public static w54[] values() {
        return (w54[]) f.clone();
    }
}
