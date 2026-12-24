// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class xmf {
    public static mba a;
    public static mba b;
    public static mba c;

    public static mba a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && g41.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            mba mbaVar = new mba();
            a = mbaVar;
            boolean z = (i & 1) != 0;
            mbaVar.b = z;
            mbaVar.a = z;
            mbaVar.c = 104857600L;
            mbaVar.e("user", sharedPreferences);
            mba mbaVar2 = new mba();
            b = mbaVar2;
            mba mbaVar3 = a;
            boolean z2 = (i & 2) != 0;
            mbaVar3.b = z2;
            mbaVar2.a = z2;
            mbaVar2.c = 104857600L;
            mbaVar2.e("groups", sharedPreferences);
            mba mbaVar4 = new mba();
            c = mbaVar4;
            boolean z3 = (i & 4) != 0;
            mbaVar4.b = z3;
            mbaVar4.a = z3;
            mbaVar4.c = 104857600L;
            mbaVar4.e("channels", sharedPreferences);
        } else {
            a = mba.d("user", sharedPreferences);
            b = mba.d("groups", sharedPreferences);
            c = mba.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            kba kbaVar = new kba();
            kbaVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            kbaVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            kbaVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            kbaVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = kbaVar.d;
            if (j != 0) {
                longSparseArray.put(j, kbaVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (fi7.X4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, al4 al4Var, fi7 fi7Var, int i2) {
        mba mbaVar;
        boolean z;
        if (i == 1) {
            mbaVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    mbaVar = b;
                }
            }
            mbaVar = c;
        }
        mbaVar.getClass();
        kba kbaVar = (kba) hwc.h(i2).l(mbaVar.d).get(al4Var.a);
        if (fi7Var != null) {
            if (!fi7Var.a4() && !fi7Var.w4()) {
            }
        }
        if (al4Var.c != 3) {
            z = false;
            long Z1 = fi7Var == null ? fi7Var.Z1() : al4Var.d;
            boolean z2 = mbaVar.b;
            boolean z3 = mbaVar.a;
            long j = mbaVar.c;
            if (kbaVar != null) {
                z2 = kbaVar.b;
                z3 = kbaVar.a;
                j = kbaVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && Z1 >= j));
        }
        z = true;
        if (fi7Var == null) {
        }
        boolean z22 = mbaVar.b;
        boolean z32 = mbaVar.a;
        long j2 = mbaVar.c;
        if (kbaVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            kba kbaVar = (kba) longSparseArray.valueAt(i);
            edit.putLong(ds1.o(i, "_dialog_id"), kbaVar.d);
            edit.putBoolean(i + "_photo", kbaVar.a);
            edit.putBoolean(i + "_video", kbaVar.b);
            edit.putLong(i + "_limitVideo", kbaVar.c);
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
