// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ywh {
    public static o1a a;
    public static o1a b;
    public static o1a c;

    public static o1a a(int i) {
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
        int i = (sharedPreferences.getBoolean("save_gallery", false) && y21.b) ? 7 : sharedPreferences.getInt("save_gallery_flags", -1);
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            o1a o1aVar = new o1a();
            a = o1aVar;
            boolean z = (i & 1) != 0;
            o1aVar.b = z;
            o1aVar.a = z;
            o1aVar.c = 104857600L;
            o1aVar.e("user", sharedPreferences);
            o1a o1aVar2 = new o1a();
            b = o1aVar2;
            o1a o1aVar3 = a;
            boolean z2 = (i & 2) != 0;
            o1aVar3.b = z2;
            o1aVar2.a = z2;
            o1aVar2.c = 104857600L;
            o1aVar2.e("groups", sharedPreferences);
            o1a o1aVar4 = new o1a();
            c = o1aVar4;
            boolean z3 = (i & 4) != 0;
            o1aVar4.b = z3;
            o1aVar4.a = z3;
            o1aVar4.c = 104857600L;
            o1aVar4.e("channels", sharedPreferences);
        } else {
            a = o1a.d("user", sharedPreferences);
            b = o1a.d("groups", sharedPreferences);
            c = o1a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            m1a m1aVar = new m1a();
            m1aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            m1aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            m1aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            m1aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = m1aVar.d;
            if (j != 0) {
                longSparseArray.put(j, m1aVar);
            }
        }
        return longSparseArray;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (xa7.Y4(r9.k) == false) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(int i, ah4 ah4Var, xa7 xa7Var, int i2) {
        o1a o1aVar;
        boolean z;
        if (i == 1) {
            o1aVar = a;
        } else {
            if (i != 4) {
                if (i == 2) {
                    o1aVar = b;
                }
            }
            o1aVar = c;
        }
        o1aVar.getClass();
        m1a m1aVar = (m1a) b6f.h(i2).l(o1aVar.d).get(ah4Var.a);
        if (xa7Var != null) {
            if (!xa7Var.b4() && !xa7Var.x4()) {
            }
        }
        if (ah4Var.c != 3) {
            z = false;
            long a2 = xa7Var == null ? xa7Var.a2() : ah4Var.d;
            boolean z2 = o1aVar.b;
            boolean z3 = o1aVar.a;
            long j = o1aVar.c;
            if (m1aVar != null) {
                z2 = m1aVar.b;
                z3 = m1aVar.a;
                j = m1aVar.c;
            }
            return z ? z3 : !(!z2 || (j != -1 && a2 >= j));
        }
        z = true;
        if (xa7Var == null) {
        }
        boolean z22 = o1aVar.b;
        boolean z32 = o1aVar.a;
        long j2 = o1aVar.c;
        if (m1aVar != null) {
        }
        if (z) {
        }
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            m1a m1aVar = (m1a) longSparseArray.valueAt(i);
            edit.putLong(mq1.o(i, "_dialog_id"), m1aVar.d);
            edit.putBoolean(i + "_photo", m1aVar.a);
            edit.putBoolean(i + "_video", m1aVar.b);
            edit.putLong(i + "_limitVideo", m1aVar.c);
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
