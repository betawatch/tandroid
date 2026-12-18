// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zx7 {
    public static final SparseArray a;
    public static final /* synthetic */ zx7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    zx7 EF0;

    static {
        zx7 zx7Var = new zx7("MOBILE", 0);
        zx7 zx7Var2 = new zx7("WIFI", 1);
        zx7 zx7Var3 = new zx7("MOBILE_MMS", 2);
        zx7 zx7Var4 = new zx7("MOBILE_SUPL", 3);
        zx7 zx7Var5 = new zx7("MOBILE_DUN", 4);
        zx7 zx7Var6 = new zx7("MOBILE_HIPRI", 5);
        zx7 zx7Var7 = new zx7("WIMAX", 6);
        zx7 zx7Var8 = new zx7("BLUETOOTH", 7);
        zx7 zx7Var9 = new zx7("DUMMY", 8);
        zx7 zx7Var10 = new zx7("ETHERNET", 9);
        zx7 zx7Var11 = new zx7("MOBILE_FOTA", 10);
        zx7 zx7Var12 = new zx7("MOBILE_IMS", 11);
        zx7 zx7Var13 = new zx7("MOBILE_CBS", 12);
        zx7 zx7Var14 = new zx7("WIFI_P2P", 13);
        zx7 zx7Var15 = new zx7("MOBILE_IA", 14);
        zx7 zx7Var16 = new zx7("MOBILE_EMERGENCY", 15);
        zx7 zx7Var17 = new zx7("PROXY", 16);
        zx7 zx7Var18 = new zx7("VPN", 17);
        zx7 zx7Var19 = new zx7("NONE", 18);
        b = new zx7[]{zx7Var, zx7Var2, zx7Var3, zx7Var4, zx7Var5, zx7Var6, zx7Var7, zx7Var8, zx7Var9, zx7Var10, zx7Var11, zx7Var12, zx7Var13, zx7Var14, zx7Var15, zx7Var16, zx7Var17, zx7Var18, zx7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, zx7Var);
        sparseArray.put(1, zx7Var2);
        sparseArray.put(2, zx7Var3);
        sparseArray.put(3, zx7Var4);
        sparseArray.put(4, zx7Var5);
        sparseArray.put(5, zx7Var6);
        sparseArray.put(6, zx7Var7);
        sparseArray.put(7, zx7Var8);
        sparseArray.put(8, zx7Var9);
        sparseArray.put(9, zx7Var10);
        sparseArray.put(10, zx7Var11);
        sparseArray.put(11, zx7Var12);
        sparseArray.put(12, zx7Var13);
        sparseArray.put(13, zx7Var14);
        sparseArray.put(14, zx7Var15);
        sparseArray.put(15, zx7Var16);
        sparseArray.put(16, zx7Var17);
        sparseArray.put(17, zx7Var18);
        sparseArray.put(-1, zx7Var19);
    }

    public static zx7 valueOf(String str) {
        return (zx7) Enum.valueOf(zx7.class, str);
    }

    public static zx7[] values() {
        return (zx7[]) b.clone();
    }
}
