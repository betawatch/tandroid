// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 z54, still in use, count: 1, list:
  (r4v1 z54) from 0x0033: FILLED_NEW_ARRAY (r1v1 z54), (r0v0 z54), (r5v1 z54), (r4v1 z54) A[WRAPPED] (LINE:52) elemType: z54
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
/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class z54 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final z54[] e;
    public final byte a;

    static {
        z54 z54Var = b;
        z54 z54Var2 = c;
        z54 z54Var3 = d;
        e = new z54[]{z54Var2, z54Var, z54Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z54(int i) {
        this.a = i;
    }

    public static z54 valueOf(String str) {
        return (z54) Enum.valueOf(z54.class, str);
    }

    public static z54[] values() {
        return (z54[]) f.clone();
    }
}
