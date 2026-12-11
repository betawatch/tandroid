// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class wx4 implements yx4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ xx4 b;

    public wx4(WeakReference weakReference, xx4 xx4Var) {
        this.a = weakReference;
        this.b = xx4Var;
    }

    @Override // yx4
    public final void a(vx4 vx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            zx4.a().c(this);
        } else {
            this.b.c(obj, vx4Var, iArr);
        }
    }
}
