// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wna {
    public static final wna a;
    public static final wna b;
    public static final /* synthetic */ wna[] c;

    static {
        wna wnaVar = new wna("ICON", 0);
        a = wnaVar;
        wna wnaVar2 = new wna("TEXT", 1);
        b = wnaVar2;
        c = new wna[]{wnaVar, wnaVar2};
    }

    public static wna valueOf(String str) {
        return (wna) Enum.valueOf(wna.class, str);
    }

    public static wna[] values() {
        return (wna[]) c.clone();
    }
}
