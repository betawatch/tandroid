// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vk2 {
    public static final vk2 a;
    public static final /* synthetic */ vk2[] b;

    /* JADX INFO: Fake field, exist only in values array */
    vk2 EF0;

    static {
        vk2 vk2Var = new vk2("UNKNOWN", 0);
        vk2 vk2Var2 = new vk2("ANDROID_FIREBASE", 1);
        a = vk2Var2;
        b = new vk2[]{vk2Var, vk2Var2};
    }

    public static vk2 valueOf(String str) {
        return (vk2) Enum.valueOf(vk2.class, str);
    }

    public static vk2[] values() {
        return (vk2[]) b.clone();
    }
}
