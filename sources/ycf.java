// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class ycf {
    public static d4a a;
    public static d4a b;
    public static d4a c;

    public static d4a a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && l21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            d4a d4aVar = new d4a();
            a = d4aVar;
            boolean z = (i & 1) != 0;
            d4aVar.b = z;
            d4aVar.a = z;
            d4aVar.c = 104857600L;
            d4aVar.e("user", sharedPreferences);
            d4a d4aVar2 = new d4a();
            b = d4aVar2;
            d4a d4aVar3 = a;
            boolean z2 = (i & 2) != 0;
            d4aVar3.b = z2;
            d4aVar2.a = z2;
            d4aVar2.c = 104857600L;
            d4aVar2.e("groups", sharedPreferences);
            d4a d4aVar4 = new d4a();
            c = d4aVar4;
            boolean z3 = (i & 4) != 0;
            d4aVar4.b = z3;
            d4aVar4.a = z3;
            d4aVar4.c = 104857600L;
            d4aVar4.e("channels", sharedPreferences);
        } else {
            a = d4a.d("user", sharedPreferences);
            b = d4a.d("groups", sharedPreferences);
            c = d4a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            b4a b4aVar = new b4a();
            b4aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            b4aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            b4aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            b4aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = b4aVar.d;
            if (j != 0) {
                longSparseArray.put(j, b4aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (fc7.V4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, fg4 fg4Var, fc7 fc7Var, int i2) {
        d4a d4aVar;
        boolean z;
        if (i == 1) {
            d4aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    d4aVar = b;
                }
            }
            d4aVar = c;
        }
        d4aVar.getClass();
        b4a b4aVar = (b4a) znc.h(i2).l(d4aVar.d).get(fg4Var.a);
        if (fc7Var != null) {
            if (!fc7Var.Y3() && !fc7Var.u4()) {
            }
        }
        if (fg4Var.c != 3) {
            z = false;
            long W1 = fc7Var == null ? fc7Var.W1() : fg4Var.d;
            boolean z2 = d4aVar.b;
            boolean z3 = d4aVar.a;
            long j = d4aVar.c;
            if (b4aVar != null) {
                z2 = b4aVar.b;
                z3 = b4aVar.a;
                j = b4aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && W1 >= j));
        }
        z = true;
        if (fc7Var == null) {
        }
        boolean z22 = d4aVar.b;
        boolean z32 = d4aVar.a;
        long j2 = d4aVar.c;
        if (b4aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            b4a b4aVar = (b4a) longSparseArray.valueAt(i);
            edit.putLong(xr1.q(i, "_dialog_id"), b4aVar.d);
            edit.putBoolean(i + "_photo", b4aVar.a);
            edit.putBoolean(i + "_video", b4aVar.b);
            edit.putLong(i + "_limitVideo", b4aVar.c);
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
