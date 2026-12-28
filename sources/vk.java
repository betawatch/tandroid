// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
