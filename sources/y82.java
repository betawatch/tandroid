// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                dra draVar = (dra) atomicReference.get();
                if (draVar != null) {
                    g92Var.removeView(draVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = g92Var.w;
                dra draVar2 = (dra) atomicReference2.get();
                if (draVar2 != null) {
                    g92Var.removeView(draVar2);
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
