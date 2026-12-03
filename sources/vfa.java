// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vfa {
    public static final vfa a;
    public static final vfa b;
    public static final /* synthetic */ vfa[] c;

    static {
        vfa vfaVar = new vfa("CRASHLYTICS", 0);
        a = vfaVar;
        vfa vfaVar2 = new vfa("PERFORMANCE", 1);
        b = vfaVar2;
        c = new vfa[]{vfaVar, vfaVar2, new vfa("MATT_SAYS_HI", 2)};
    }

    public static vfa valueOf(String str) {
        return (vfa) Enum.valueOf(vfa.class, str);
    }

    public static vfa[] values() {
        return (vfa[]) c.clone();
    }
}
