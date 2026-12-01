// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class w1f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        ue6.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        ze8.d();
    }

    public static void c(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void d(Handler handler) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            String name = myLooper != null ? myLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            sw6.v(sb, "Must be called on ", name2, " thread, but got ", name);
            kic.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        qmb.g(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            ue6.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ue6.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        s5d.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        s5d.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        qmb.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        qmb.c();
    }
}
