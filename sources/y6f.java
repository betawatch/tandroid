// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class y6f {
    public static m0a a;
    public static m0a b;
    public static m0a c;

    public static m0a a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && j21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            m0a m0aVar = new m0a();
            a = m0aVar;
            boolean z = (i & 1) != 0;
            m0aVar.b = z;
            m0aVar.a = z;
            m0aVar.c = 104857600L;
            m0aVar.e("user", sharedPreferences);
            m0a m0aVar2 = new m0a();
            b = m0aVar2;
            m0a m0aVar3 = a;
            boolean z2 = (i & 2) != 0;
            m0aVar3.b = z2;
            m0aVar2.a = z2;
            m0aVar2.c = 104857600L;
            m0aVar2.e("groups", sharedPreferences);
            m0a m0aVar4 = new m0a();
            c = m0aVar4;
            boolean z3 = (i & 4) != 0;
            m0aVar4.b = z3;
            m0aVar4.a = z3;
            m0aVar4.c = 104857600L;
            m0aVar4.e("channels", sharedPreferences);
        } else {
            a = m0a.d("user", sharedPreferences);
            b = m0a.d("groups", sharedPreferences);
            c = m0a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            k0a k0aVar = new k0a();
            k0aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            k0aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            k0aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            k0aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = k0aVar.d;
            if (j != 0) {
                longSparseArray.put(j, k0aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (k97.L4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, of4 of4Var, k97 k97Var, int i2) {
        m0a m0aVar;
        boolean z;
        if (i == 1) {
            m0aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    m0aVar = b;
                }
            }
            m0aVar = c;
        }
        m0aVar.getClass();
        k0a k0aVar = (k0a) uic.h(i2).l(m0aVar.d).get(of4Var.a);
        if (k97Var != null) {
            if (!k97Var.P3() && !k97Var.l4()) {
            }
        }
        if (of4Var.c != 3) {
            z = false;
            long T1 = k97Var == null ? k97Var.T1() : of4Var.d;
            boolean z2 = m0aVar.b;
            boolean z3 = m0aVar.a;
            long j = m0aVar.c;
            if (k0aVar != null) {
                z2 = k0aVar.b;
                z3 = k0aVar.a;
                j = k0aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && T1 >= j));
        }
        z = true;
        if (k97Var == null) {
        }
        boolean z22 = m0aVar.b;
        boolean z32 = m0aVar.a;
        long j2 = m0aVar.c;
        if (k0aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            k0a k0aVar = (k0a) longSparseArray.valueAt(i);
            edit.putLong(iq1.p(i, "_dialog_id"), k0aVar.d);
            edit.putBoolean(i + "_photo", k0aVar.a);
            edit.putBoolean(i + "_video", k0aVar.b);
            edit.putLong(i + "_limitVideo", k0aVar.c);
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
