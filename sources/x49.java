// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class x49 {
    public static final x49 a;
    public static final /* synthetic */ x49[] b;

    static {
        x49 x49Var = new x49("DEFAULT", 0);
        a = x49Var;
        b = new x49[]{x49Var, new x49("SIGNED", 1), new x49("FIXED", 2)};
    }

    public static x49 valueOf(String str) {
        return (x49) Enum.valueOf(x49.class, str);
    }

    public static x49[] values() {
        return (x49[]) b.clone();
    }
}
