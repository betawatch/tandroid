// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xjb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public xjb(Handler handler) {
        this.a = handler;
    }

    public static wjb d() {
        wjb wjbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            wjbVar = arrayList.isEmpty() ? new wjb() : (wjb) arrayList.remove(arrayList.size() - 1);
        }
        return wjbVar;
    }

    public final wjb a(int i) {
        wjb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final wjb b(int i, int i2, int i3) {
        wjb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final wjb c(int i, Object obj) {
        wjb d = d();
        d.a = this.a.obtainMessage(i, obj);
        return d;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        kze.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
