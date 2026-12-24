// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ys7 {
    public static final SparseArray a;
    public static final /* synthetic */ ys7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    ys7 EF0;

    static {
        ys7 ys7Var = new ys7("MOBILE", 0);
        ys7 ys7Var2 = new ys7("WIFI", 1);
        ys7 ys7Var3 = new ys7("MOBILE_MMS", 2);
        ys7 ys7Var4 = new ys7("MOBILE_SUPL", 3);
        ys7 ys7Var5 = new ys7("MOBILE_DUN", 4);
        ys7 ys7Var6 = new ys7("MOBILE_HIPRI", 5);
        ys7 ys7Var7 = new ys7("WIMAX", 6);
        ys7 ys7Var8 = new ys7("BLUETOOTH", 7);
        ys7 ys7Var9 = new ys7("DUMMY", 8);
        ys7 ys7Var10 = new ys7("ETHERNET", 9);
        ys7 ys7Var11 = new ys7("MOBILE_FOTA", 10);
        ys7 ys7Var12 = new ys7("MOBILE_IMS", 11);
        ys7 ys7Var13 = new ys7("MOBILE_CBS", 12);
        ys7 ys7Var14 = new ys7("WIFI_P2P", 13);
        ys7 ys7Var15 = new ys7("MOBILE_IA", 14);
        ys7 ys7Var16 = new ys7("MOBILE_EMERGENCY", 15);
        ys7 ys7Var17 = new ys7("PROXY", 16);
        ys7 ys7Var18 = new ys7("VPN", 17);
        ys7 ys7Var19 = new ys7("NONE", 18);
        b = new ys7[]{ys7Var, ys7Var2, ys7Var3, ys7Var4, ys7Var5, ys7Var6, ys7Var7, ys7Var8, ys7Var9, ys7Var10, ys7Var11, ys7Var12, ys7Var13, ys7Var14, ys7Var15, ys7Var16, ys7Var17, ys7Var18, ys7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, ys7Var);
        sparseArray.put(1, ys7Var2);
        sparseArray.put(2, ys7Var3);
        sparseArray.put(3, ys7Var4);
        sparseArray.put(4, ys7Var5);
        sparseArray.put(5, ys7Var6);
        sparseArray.put(6, ys7Var7);
        sparseArray.put(7, ys7Var8);
        sparseArray.put(8, ys7Var9);
        sparseArray.put(9, ys7Var10);
        sparseArray.put(10, ys7Var11);
        sparseArray.put(11, ys7Var12);
        sparseArray.put(12, ys7Var13);
        sparseArray.put(13, ys7Var14);
        sparseArray.put(14, ys7Var15);
        sparseArray.put(15, ys7Var16);
        sparseArray.put(16, ys7Var17);
        sparseArray.put(17, ys7Var18);
        sparseArray.put(-1, ys7Var19);
    }

    public static ys7 valueOf(String str) {
        return (ys7) Enum.valueOf(ys7.class, str);
    }

    public static ys7[] values() {
        return (ys7[]) b.clone();
    }
}
