// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 y54, still in use, count: 1, list:
  (r4v1 y54) from 0x0033: FILLED_NEW_ARRAY (r1v1 y54), (r0v0 y54), (r5v1 y54), (r4v1 y54) A[WRAPPED] (LINE:52) elemType: y54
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
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class y54 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final y54[] e;
    public final byte a;

    static {
        y54 y54Var = b;
        y54 y54Var2 = c;
        y54 y54Var3 = d;
        e = new y54[]{y54Var2, y54Var, y54Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y54(int i) {
        this.a = i;
    }

    public static y54 valueOf(String str) {
        return (y54) Enum.valueOf(y54.class, str);
    }

    public static y54[] values() {
        return (y54[]) f.clone();
    }
}
