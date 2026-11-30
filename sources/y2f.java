// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class y2f {
    public static bx9 a;
    public static bx9 b;
    public static bx9 c;

    public static bx9 a(int i) {
        if (i == 1) {
            return a;
        }
        if (i == 2) {
            return b;
        }
        if (i == 4) {
            return c;
        }
        return null;
    }

    public static void b(SharedPreferences sharedPreferences) {
        int i = (sharedPreferences.getBoolean("save_gallery", false) && g11.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            bx9 bx9Var = new bx9();
            a = bx9Var;
            boolean z = (i & 1) != 0;
            bx9Var.b = z;
            bx9Var.a = z;
            bx9Var.c = 104857600L;
            bx9Var.e("user", sharedPreferences);
            bx9 bx9Var2 = new bx9();
            b = bx9Var2;
            bx9 bx9Var3 = a;
            boolean z2 = (i & 2) != 0;
            bx9Var3.b = z2;
            bx9Var2.a = z2;
            bx9Var2.c = 104857600L;
            bx9Var2.e("groups", sharedPreferences);
            bx9 bx9Var4 = new bx9();
            c = bx9Var4;
            boolean z3 = (i & 4) != 0;
            bx9Var4.b = z3;
            bx9Var4.a = z3;
            bx9Var4.c = 104857600L;
            bx9Var4.e("channels", sharedPreferences);
        } else {
            a = bx9.d("user", sharedPreferences);
            b = bx9.d("groups", sharedPreferences);
            c = bx9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            zw9 zw9Var = new zw9();
            zw9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            zw9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            zw9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            zw9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = zw9Var.d;
            if (j != 0) {
                longSparseArray.put(j, zw9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (a77.K4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, jd4 jd4Var, a77 a77Var, int i2) {
        bx9 bx9Var;
        boolean z;
        if (i == 1) {
            bx9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    bx9Var = b;
                }
            }
            bx9Var = c;
        }
        bx9Var.getClass();
        zw9 zw9Var = (zw9) wec.h(i2).l(bx9Var.d).get(jd4Var.a);
        if (a77Var != null) {
            if (!a77Var.O3() && !a77Var.k4()) {
            }
        }
        if (jd4Var.c != 3) {
            z = false;
            long S1 = a77Var == null ? a77Var.S1() : jd4Var.d;
            boolean z2 = bx9Var.b;
            boolean z3 = bx9Var.a;
            long j = bx9Var.c;
            if (zw9Var != null) {
                z2 = zw9Var.b;
                z3 = zw9Var.a;
                j = zw9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && S1 >= j));
        }
        z = true;
        if (a77Var == null) {
        }
        boolean z22 = bx9Var.b;
        boolean z32 = bx9Var.a;
        long j2 = bx9Var.c;
        if (zw9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            zw9 zw9Var = (zw9) longSparseArray.valueAt(i);
            edit.putLong(dp1.n(i, "_dialog_id"), zw9Var.d);
            edit.putBoolean(i + "_photo", zw9Var.a);
            edit.putBoolean(i + "_video", zw9Var.b);
            edit.putLong(i + "_limitVideo", zw9Var.c);
        }
        edit.apply();
    }

    public static void f(int i) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (i == 1) {
            a.e("user", sharedPreferences);
        } else if (i == 2) {
            b.e("groups", sharedPreferences);
        } else if (i == 4) {
            c.e("channels", sharedPreferences);
        }
    }
}
