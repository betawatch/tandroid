// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yh9 {
    public static final yh9 a;
    public static final yh9 b;
    public static final yh9 c;
    public static final /* synthetic */ yh9[] d;

    static {
        yh9 yh9Var = new yh9("BY_PRICE", 0);
        a = yh9Var;
        yh9 yh9Var2 = new yh9("BY_DATE", 1);
        b = yh9Var2;
        yh9 yh9Var3 = new yh9("BY_NUMBER", 2);
        c = yh9Var3;
        d = new yh9[]{yh9Var, yh9Var2, yh9Var3};
    }

    public static yh9 valueOf(String str) {
        return (yh9) Enum.valueOf(yh9.class, str);
    }

    public static yh9[] values() {
        return (yh9[]) d.clone();
    }
}
