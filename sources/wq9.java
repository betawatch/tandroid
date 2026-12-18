// default package

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wq9 implements Iterable {
    public final yi6 a;

    public wq9(vq9 vq9Var, Interpolator interpolator, long j) {
        this.a = new yi6(new bb4(this, vq9Var, false, (byte) 26), interpolator, j);
    }

    public final void f(Object obj, boolean z) {
        this.a.m(obj != null ? Collections.singletonList(obj) : null, z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
