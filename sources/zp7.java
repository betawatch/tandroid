// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zp7 {
    public static final SparseArray a;
    public static final /* synthetic */ zp7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    zp7 EF0;

    static {
        zp7 zp7Var = new zp7("MOBILE", 0);
        zp7 zp7Var2 = new zp7("WIFI", 1);
        zp7 zp7Var3 = new zp7("MOBILE_MMS", 2);
        zp7 zp7Var4 = new zp7("MOBILE_SUPL", 3);
        zp7 zp7Var5 = new zp7("MOBILE_DUN", 4);
        zp7 zp7Var6 = new zp7("MOBILE_HIPRI", 5);
        zp7 zp7Var7 = new zp7("WIMAX", 6);
        zp7 zp7Var8 = new zp7("BLUETOOTH", 7);
        zp7 zp7Var9 = new zp7("DUMMY", 8);
        zp7 zp7Var10 = new zp7("ETHERNET", 9);
        zp7 zp7Var11 = new zp7("MOBILE_FOTA", 10);
        zp7 zp7Var12 = new zp7("MOBILE_IMS", 11);
        zp7 zp7Var13 = new zp7("MOBILE_CBS", 12);
        zp7 zp7Var14 = new zp7("WIFI_P2P", 13);
        zp7 zp7Var15 = new zp7("MOBILE_IA", 14);
        zp7 zp7Var16 = new zp7("MOBILE_EMERGENCY", 15);
        zp7 zp7Var17 = new zp7("PROXY", 16);
        zp7 zp7Var18 = new zp7("VPN", 17);
        zp7 zp7Var19 = new zp7("NONE", 18);
        b = new zp7[]{zp7Var, zp7Var2, zp7Var3, zp7Var4, zp7Var5, zp7Var6, zp7Var7, zp7Var8, zp7Var9, zp7Var10, zp7Var11, zp7Var12, zp7Var13, zp7Var14, zp7Var15, zp7Var16, zp7Var17, zp7Var18, zp7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, zp7Var);
        sparseArray.put(1, zp7Var2);
        sparseArray.put(2, zp7Var3);
        sparseArray.put(3, zp7Var4);
        sparseArray.put(4, zp7Var5);
        sparseArray.put(5, zp7Var6);
        sparseArray.put(6, zp7Var7);
        sparseArray.put(7, zp7Var8);
        sparseArray.put(8, zp7Var9);
        sparseArray.put(9, zp7Var10);
        sparseArray.put(10, zp7Var11);
        sparseArray.put(11, zp7Var12);
        sparseArray.put(12, zp7Var13);
        sparseArray.put(13, zp7Var14);
        sparseArray.put(14, zp7Var15);
        sparseArray.put(15, zp7Var16);
        sparseArray.put(16, zp7Var17);
        sparseArray.put(17, zp7Var18);
        sparseArray.put(-1, zp7Var19);
    }

    public static zp7 valueOf(String str) {
        return (zp7) Enum.valueOf(zp7.class, str);
    }

    public static zp7[] values() {
        return (zp7[]) b.clone();
    }
}
