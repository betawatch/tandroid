// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g92 b;

    public /* synthetic */ y82(g92 g92Var, byte b) {
        this.a = b;
        this.b = g92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g92 g92Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = g92Var.n;
                era eraVar = (era) atomicReference.get();
                if (eraVar != null) {
                    g92Var.removeView(eraVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = g92Var.w;
                era eraVar2 = (era) atomicReference2.get();
                if (eraVar2 != null) {
                    g92Var.removeView(eraVar2);
                    atomicReference2.set(null);
                    if (!g92Var.b) {
                        g92Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                g92Var.k0 = false;
                g92Var.i0.c(false);
                if (g92Var.a()) {
                    g92Var.f();
                    break;
                }
                break;
        }
    }
}
