// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 x54, still in use, count: 1, list:
  (r4v1 x54) from 0x0033: FILLED_NEW_ARRAY (r1v1 x54), (r0v0 x54), (r5v1 x54), (r4v1 x54) A[WRAPPED] (LINE:52) elemType: x54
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
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x54 {
    b(1),
    c(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(3),
    d(2);

    public static final x54[] e;
    public final byte a;

    static {
        x54 x54Var = b;
        x54 x54Var2 = c;
        x54 x54Var3 = d;
        e = new x54[]{x54Var2, x54Var, x54Var3, r4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x54(int i) {
        this.a = i;
    }

    public static x54 valueOf(String str) {
        return (x54) Enum.valueOf(x54.class, str);
    }

    public static x54[] values() {
        return (x54[]) f.clone();
    }
}
