// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wsa {
    public static final wsa a;
    public static final wsa b;
    public static final /* synthetic */ wsa[] c;

    static {
        wsa wsaVar = new wsa("CRASHLYTICS", 0);
        a = wsaVar;
        wsa wsaVar2 = new wsa("PERFORMANCE", 1);
        b = wsaVar2;
        c = new wsa[]{wsaVar, wsaVar2, new wsa("MATT_SAYS_HI", 2)};
    }

    public static wsa valueOf(String str) {
        return (wsa) Enum.valueOf(wsa.class, str);
    }

    public static wsa[] values() {
        return (wsa[]) c.clone();
    }
}
