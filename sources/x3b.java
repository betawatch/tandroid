// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x3b {
    public static final x3b a;
    public static final x3b b;
    public static final /* synthetic */ x3b[] c;

    static {
        x3b x3bVar = new x3b("GLASS", 0);
        a = x3bVar;
        x3b x3bVar2 = new x3b("ACCENT", 1);
        b = x3bVar2;
        c = new x3b[]{x3bVar, x3bVar2};
    }

    public static x3b valueOf(String str) {
        return (x3b) Enum.valueOf(x3b.class, str);
    }

    public static x3b[] values() {
        return (x3b[]) c.clone();
    }
}
