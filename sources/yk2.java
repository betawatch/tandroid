// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yk2 {
    public static final yk2 a;
    public static final /* synthetic */ yk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    yk2 EF0;

    static {
        yk2 yk2Var = new yk2("UNKNOWN", 0);
        yk2 yk2Var2 = new yk2("ANDROID_FIREBASE", 1);
        a = yk2Var2;
        b = new yk2[]{yk2Var, yk2Var2};
    }

    public static yk2 valueOf(String str) {
        return (yk2) Enum.valueOf(yk2.class, str);
    }

    public static yk2[] values() {
        return (yk2[]) b.clone();
    }
}
