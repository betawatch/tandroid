// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vk {
    public static final vk a;
    public static final vk b;
    public static final /* synthetic */ vk[] c;

    static {
        vk vkVar = new vk("STARS", 0);
        a = vkVar;
        vk vkVar2 = new vk("TON", 1);
        b = vkVar2;
        c = new vk[]{vkVar, vkVar2};
    }

    public static vk valueOf(String str) {
        return (vk) Enum.valueOf(vk.class, str);
    }

    public static vk[] values() {
        return (vk[]) c.clone();
    }
}
