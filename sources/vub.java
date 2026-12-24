// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vub {
    public static final vub a;
    public static final vub b;
    public static final vub c;
    public static final /* synthetic */ vub[] d;

    static {
        vub vubVar = new vub("LEFT", 0);
        a = vubVar;
        vub vubVar2 = new vub("CENTER", 1);
        b = vubVar2;
        vub vubVar3 = new vub("RIGHT", 2);
        c = vubVar3;
        d = new vub[]{vubVar, vubVar2, vubVar3};
    }

    public static vub valueOf(String str) {
        return (vub) Enum.valueOf(vub.class, str);
    }

    public static vub[] values() {
        return (vub[]) d.clone();
    }
}
