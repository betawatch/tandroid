// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vca {
    public static final vca a;
    public static final vca b;
    public static final /* synthetic */ vca[] c;

    static {
        vca vcaVar = new vca("CRASHLYTICS", 0);
        a = vcaVar;
        vca vcaVar2 = new vca("PERFORMANCE", 1);
        b = vcaVar2;
        c = new vca[]{vcaVar, vcaVar2, new vca("MATT_SAYS_HI", 2)};
    }

    public static vca valueOf(String str) {
        return (vca) Enum.valueOf(vca.class, str);
    }

    public static vca[] values() {
        return (vca[]) c.clone();
    }
}
