// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class zw4 implements bx4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ ax4 b;

    public zw4(WeakReference weakReference, ax4 ax4Var) {
        this.a = weakReference;
        this.b = ax4Var;
    }

    @Override // bx4
    public final void a(yw4 yw4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            cx4.a().c(this);
        } else {
            this.b.b(obj, yw4Var, iArr);
        }
    }
}
