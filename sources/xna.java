// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xna {
    public static final xna a;
    public static final xna b;
    public static final /* synthetic */ xna[] c;

    static {
        xna xnaVar = new xna("GLASS", 0);
        a = xnaVar;
        xna xnaVar2 = new xna("ACCENT", 1);
        b = xnaVar2;
        c = new xna[]{xnaVar, xnaVar2};
    }

    public static xna valueOf(String str) {
        return (xna) Enum.valueOf(xna.class, str);
    }

    public static xna[] values() {
        return (xna[]) c.clone();
    }
}
