// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class yx4 implements ay4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ zx4 b;

    public yx4(WeakReference weakReference, zx4 zx4Var) {
        this.a = weakReference;
        this.b = zx4Var;
    }

    @Override // ay4
    public final void a(xx4 xx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            by4.a().c(this);
        } else {
            this.b.c(obj, xx4Var, iArr);
        }
    }
}
