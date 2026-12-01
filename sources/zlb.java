// default package

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zlb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public zlb(Handler handler) {
        this.a = handler;
    }

    public static ylb d() {
        ylb ylbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            ylbVar = arrayList.isEmpty() ? new ylb() : (ylb) arrayList.remove(arrayList.size() - 1);
        }
        return ylbVar;
    }

    public final ylb a(int i) {
        ylb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final ylb b(int i, int i2, int i3) {
        ylb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final ylb c(int i, Object obj) {
        ylb d = d();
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
        x1f.f(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
