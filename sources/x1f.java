// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class x1f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        te6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        af8.d();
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
            rw6.v(sb, "Must be called on ", name2, " thread, but got ", name);
            nic.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        rmb.g(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            te6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            te6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        u5d.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        u5d.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        rmb.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        rmb.c();
    }
}
