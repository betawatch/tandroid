// default package

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wr7 {
    public static final SparseArray a;
    public static final /* synthetic */ wr7[] b;

    /* JADX INFO: Fake field, exist only in values array */
    wr7 EF0;

    static {
        wr7 wr7Var = new wr7("MOBILE", 0);
        wr7 wr7Var2 = new wr7("WIFI", 1);
        wr7 wr7Var3 = new wr7("MOBILE_MMS", 2);
        wr7 wr7Var4 = new wr7("MOBILE_SUPL", 3);
        wr7 wr7Var5 = new wr7("MOBILE_DUN", 4);
        wr7 wr7Var6 = new wr7("MOBILE_HIPRI", 5);
        wr7 wr7Var7 = new wr7("WIMAX", 6);
        wr7 wr7Var8 = new wr7("BLUETOOTH", 7);
        wr7 wr7Var9 = new wr7("DUMMY", 8);
        wr7 wr7Var10 = new wr7("ETHERNET", 9);
        wr7 wr7Var11 = new wr7("MOBILE_FOTA", 10);
        wr7 wr7Var12 = new wr7("MOBILE_IMS", 11);
        wr7 wr7Var13 = new wr7("MOBILE_CBS", 12);
        wr7 wr7Var14 = new wr7("WIFI_P2P", 13);
        wr7 wr7Var15 = new wr7("MOBILE_IA", 14);
        wr7 wr7Var16 = new wr7("MOBILE_EMERGENCY", 15);
        wr7 wr7Var17 = new wr7("PROXY", 16);
        wr7 wr7Var18 = new wr7("VPN", 17);
        wr7 wr7Var19 = new wr7("NONE", 18);
        b = new wr7[]{wr7Var, wr7Var2, wr7Var3, wr7Var4, wr7Var5, wr7Var6, wr7Var7, wr7Var8, wr7Var9, wr7Var10, wr7Var11, wr7Var12, wr7Var13, wr7Var14, wr7Var15, wr7Var16, wr7Var17, wr7Var18, wr7Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, wr7Var);
        sparseArray.put(1, wr7Var2);
        sparseArray.put(2, wr7Var3);
        sparseArray.put(3, wr7Var4);
        sparseArray.put(4, wr7Var5);
        sparseArray.put(5, wr7Var6);
        sparseArray.put(6, wr7Var7);
        sparseArray.put(7, wr7Var8);
        sparseArray.put(8, wr7Var9);
        sparseArray.put(9, wr7Var10);
        sparseArray.put(10, wr7Var11);
        sparseArray.put(11, wr7Var12);
        sparseArray.put(12, wr7Var13);
        sparseArray.put(13, wr7Var14);
        sparseArray.put(14, wr7Var15);
        sparseArray.put(15, wr7Var16);
        sparseArray.put(16, wr7Var17);
        sparseArray.put(17, wr7Var18);
        sparseArray.put(-1, wr7Var19);
    }

    public static wr7 valueOf(String str) {
        return (wr7) Enum.valueOf(wr7.class, str);
    }

    public static wr7[] values() {
        return (wr7[]) b.clone();
    }
}
