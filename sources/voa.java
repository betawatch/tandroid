// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
