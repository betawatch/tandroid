// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class voa {
    public static final voa a;
    public static final voa b;
    public static final /* synthetic */ voa[] c;

    static {
        voa voaVar = new voa("GENERAL", 0);
        a = voaVar;
        voa voaVar2 = new voa("FALLBACK", 1);
        b = voaVar2;
        c = new voa[]{voaVar, voaVar2};
    }

    public static voa valueOf(String str) {
        return (voa) Enum.valueOf(voa.class, str);
    }

    public static voa[] values() {
        return (voa[]) c.clone();
    }
}
