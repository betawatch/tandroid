// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ytf {
    public static final ytf a;
    public static final /* synthetic */ ytf[] b;

    static {
        ytf ytfVar = new ytf("DEFAULT", 0);
        a = ytfVar;
        b = new ytf[]{ytfVar, new ytf("SIGNED", 1), new ytf("FIXED", 2)};
    }

    public static ytf[] values() {
        return (ytf[]) b.clone();
    }
}
