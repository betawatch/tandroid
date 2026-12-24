// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zua {
    public static final zua a;
    public static final zua b;
    public static final /* synthetic */ zua[] c;

    static {
        zua zuaVar = new zua("GENERAL", 0);
        a = zuaVar;
        zua zuaVar2 = new zua("FALLBACK", 1);
        b = zuaVar2;
        c = new zua[]{zuaVar, zuaVar2};
    }

    public static zua valueOf(String str) {
        return (zua) Enum.valueOf(zua.class, str);
    }

    public static zua[] values() {
        return (zua[]) c.clone();
    }
}
