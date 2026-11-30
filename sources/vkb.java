// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vkb {
    public static final vkb a;
    public static final vkb b;
    public static final vkb c;
    public static final /* synthetic */ vkb[] d;

    static {
        vkb vkbVar = new vkb("LEFT", 0);
        a = vkbVar;
        vkb vkbVar2 = new vkb("CENTER", 1);
        b = vkbVar2;
        vkb vkbVar3 = new vkb("RIGHT", 2);
        c = vkbVar3;
        d = new vkb[]{vkbVar, vkbVar2, vkbVar3};
    }

    public static vkb valueOf(String str) {
        return (vkb) Enum.valueOf(vkb.class, str);
    }

    public static vkb[] values() {
        return (vkb[]) d.clone();
    }
}
