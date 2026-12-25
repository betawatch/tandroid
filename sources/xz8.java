// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class xz8 implements rz8 {
    public static final tz8 a;
    public static final /* synthetic */ xz8[] b;

    static {
        tz8 tz8Var = new tz8();
        a = tz8Var;
        b = new xz8[]{tz8Var, new xz8() { // from class: uz8
            @Override // rz8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new xz8() { // from class: vz8
            @Override // rz8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new xz8() { // from class: wz8
            @Override // rz8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static xz8 valueOf(String str) {
        return (xz8) Enum.valueOf(xz8.class, str);
    }

    public static xz8[] values() {
        return (xz8[]) b.clone();
    }
}
