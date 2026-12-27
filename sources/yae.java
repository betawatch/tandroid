// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class yae {
    public final int a;

    public yae() {
        int i = zae.K;
        zae.K = i + 1;
        this.a = i;
    }

    public static void h(yae yaeVar) {
        if (zae.M == null) {
            zae.M = new HashMap();
        }
        if (zae.L == null) {
            zae.L = new LongSparseArray();
        }
        Class<?> cls = yaeVar.getClass();
        if (zae.M.containsKey(cls)) {
            return;
        }
        zae.M.put(cls, yaeVar);
        zae.L.put(yaeVar.a, yaeVar);
    }

    public boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.K(zaeVar2);
    }

    public View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        o5 o5Var = new o5(i, bqdVar, context);
        o5Var.setLayoutParams(hyg.c(-2.0f, -1));
        return o5Var;
    }

    public boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.L(zaeVar2);
    }

    public boolean f() {
        return !(this instanceof e0a);
    }

    public boolean g() {
        return this instanceof a52;
    }

    public void a(pn9 pn9Var, View view, zae zaeVar) {
    }

    public void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
    }
}
