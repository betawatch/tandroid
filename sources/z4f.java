// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class z4f {
    public static ty9 a;
    public static ty9 b;
    public static ty9 c;

    public static ty9 a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && d21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ty9 ty9Var = new ty9();
            a = ty9Var;
            boolean z = (i & 1) != 0;
            ty9Var.b = z;
            ty9Var.a = z;
            ty9Var.c = 104857600L;
            ty9Var.e("user", sharedPreferences);
            ty9 ty9Var2 = new ty9();
            b = ty9Var2;
            ty9 ty9Var3 = a;
            boolean z2 = (i & 2) != 0;
            ty9Var3.b = z2;
            ty9Var2.a = z2;
            ty9Var2.c = 104857600L;
            ty9Var2.e("groups", sharedPreferences);
            ty9 ty9Var4 = new ty9();
            c = ty9Var4;
            boolean z3 = (i & 4) != 0;
            ty9Var4.b = z3;
            ty9Var4.a = z3;
            ty9Var4.c = 104857600L;
            ty9Var4.e("channels", sharedPreferences);
        } else {
            a = ty9.d("user", sharedPreferences);
            b = ty9.d("groups", sharedPreferences);
            c = ty9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ry9 ry9Var = new ry9();
            ry9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            ry9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            ry9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            ry9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = ry9Var.d;
            if (j != 0) {
                longSparseArray.put(j, ry9Var);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (s87.K4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, ze4 ze4Var, s87 s87Var, int i2) {
        ty9 ty9Var;
        boolean z;
        if (i == 1) {
            ty9Var = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    ty9Var = b;
                }
            }
            ty9Var = c;
        }
        ty9Var.getClass();
        ry9 ry9Var = (ry9) xgc.h(i2).l(ty9Var.d).get(ze4Var.a);
        if (s87Var != null) {
            if (!s87Var.O3() && !s87Var.k4()) {
            }
        }
        if (ze4Var.c != 3) {
            z = false;
            long S1 = s87Var == null ? s87Var.S1() : ze4Var.d;
            boolean z2 = ty9Var.b;
            boolean z3 = ty9Var.a;
            long j = ty9Var.c;
            if (ry9Var != null) {
                z2 = ry9Var.b;
                z3 = ry9Var.a;
                j = ry9Var.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && S1 >= j));
        }
        z = true;
        if (s87Var == null) {
        }
        boolean z22 = ty9Var.b;
        boolean z32 = ty9Var.a;
        long j2 = ty9Var.c;
        if (ry9Var != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            ry9 ry9Var = (ry9) longSparseArray.valueAt(i);
            edit.putLong(cq1.n(i, "_dialog_id"), ry9Var.d);
            edit.putBoolean(i + "_photo", ry9Var.a);
            edit.putBoolean(i + "_video", ry9Var.b);
            edit.putLong(i + "_limitVideo", ry9Var.c);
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
