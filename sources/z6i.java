// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class z6i {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        qf6.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        h58.d();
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
            dd8.r(sb, "Must be called on ", name2, " thread, but got ", name);
            v8f.i(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        une.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            qf6.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            qf6.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        scg.i("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        scg.i(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        une.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        une.a();
    }
}
