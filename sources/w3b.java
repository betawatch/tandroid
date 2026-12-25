// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w3b {
    public static final w3b a;
    public static final w3b b;
    public static final /* synthetic */ w3b[] c;

    static {
        w3b w3bVar = new w3b("ICON", 0);
        a = w3bVar;
        w3b w3bVar2 = new w3b("TEXT", 1);
        b = w3bVar2;
        c = new w3b[]{w3bVar, w3bVar2};
    }

    public static w3b valueOf(String str) {
        return (w3b) Enum.valueOf(w3b.class, str);
    }

    public static w3b[] values() {
        return (w3b[]) c.clone();
    }
}
