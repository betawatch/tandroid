// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class xl8 implements rl8 {
    public static final tl8 a;
    public static final /* synthetic */ xl8[] b;

    static {
        tl8 tl8Var = new tl8();
        a = tl8Var;
        b = new xl8[]{tl8Var, new xl8() { // from class: ul8
            @Override // rl8
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new xl8() { // from class: vl8
            @Override // rl8
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new xl8() { // from class: wl8
            @Override // rl8
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static xl8 valueOf(String str) {
        return (xl8) Enum.valueOf(xl8.class, str);
    }

    public static xl8[] values() {
        return (xl8[]) b.clone();
    }
}
