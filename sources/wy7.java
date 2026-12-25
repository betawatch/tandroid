// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wy7 {
    public static final SparseArray a;
    public static final /* synthetic */ wy7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wy7 EF0;

    static {
        wy7 wy7Var = new wy7("MOBILE", 0);
        wy7 wy7Var2 = new wy7("WIFI", 1);
        wy7 wy7Var3 = new wy7("MOBILE_MMS", 2);
        wy7 wy7Var4 = new wy7("MOBILE_SUPL", 3);
        wy7 wy7Var5 = new wy7("MOBILE_DUN", 4);
        wy7 wy7Var6 = new wy7("MOBILE_HIPRI", 5);
        wy7 wy7Var7 = new wy7("WIMAX", 6);
        wy7 wy7Var8 = new wy7("BLUETOOTH", 7);
        wy7 wy7Var9 = new wy7("DUMMY", 8);
        wy7 wy7Var10 = new wy7("ETHERNET", 9);
        wy7 wy7Var11 = new wy7("MOBILE_FOTA", 10);
        wy7 wy7Var12 = new wy7("MOBILE_IMS", 11);
        wy7 wy7Var13 = new wy7("MOBILE_CBS", 12);
        wy7 wy7Var14 = new wy7("WIFI_P2P", 13);
        wy7 wy7Var15 = new wy7("MOBILE_IA", 14);
        wy7 wy7Var16 = new wy7("MOBILE_EMERGENCY", 15);
        wy7 wy7Var17 = new wy7("PROXY", 16);
        wy7 wy7Var18 = new wy7("VPN", 17);
        wy7 wy7Var19 = new wy7("NONE", 18);
        b = new wy7[]{wy7Var, wy7Var2, wy7Var3, wy7Var4, wy7Var5, wy7Var6, wy7Var7, wy7Var8, wy7Var9, wy7Var10, wy7Var11, wy7Var12, wy7Var13, wy7Var14, wy7Var15, wy7Var16, wy7Var17, wy7Var18, wy7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, wy7Var);
        sparseArray.put(1, wy7Var2);
        sparseArray.put(2, wy7Var3);
        sparseArray.put(3, wy7Var4);
        sparseArray.put(4, wy7Var5);
        sparseArray.put(5, wy7Var6);
        sparseArray.put(6, wy7Var7);
        sparseArray.put(7, wy7Var8);
        sparseArray.put(8, wy7Var9);
        sparseArray.put(9, wy7Var10);
        sparseArray.put(10, wy7Var11);
        sparseArray.put(11, wy7Var12);
        sparseArray.put(12, wy7Var13);
        sparseArray.put(13, wy7Var14);
        sparseArray.put(14, wy7Var15);
        sparseArray.put(15, wy7Var16);
        sparseArray.put(16, wy7Var17);
        sparseArray.put(17, wy7Var18);
        sparseArray.put(-1, wy7Var19);
    }

    public static wy7 valueOf(String str) {
        return (wy7) Enum.valueOf(wy7.class, str);
    }

    public static wy7[] values() {
        return (wy7[]) b.clone();
    }
}
