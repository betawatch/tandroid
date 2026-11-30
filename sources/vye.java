// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class vye {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        kr5.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        q09.c();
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
            uv6.u(sb, "Must be called on ", name2, " thread, but got ", name);
            wtb.k(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        wtb.i(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            kr5.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            kr5.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        m6d.h("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        m6d.h(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        wtb.i(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        wtb.g();
    }
}
