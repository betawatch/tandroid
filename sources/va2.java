// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db2 b;

    public /* synthetic */ va2(db2 db2Var, byte b) {
        this.a = b;
        this.b = db2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db2 db2Var = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = db2Var.n;
                t3b t3bVar = (t3b) atomicReference.get();
                if (t3bVar != null) {
                    db2Var.removeView(t3bVar);
                    atomicReference.set(null);
                    break;
                }
                break;
            case 1:
                AtomicReference atomicReference2 = db2Var.w;
                t3b t3bVar2 = (t3b) atomicReference2.get();
                if (t3bVar2 != null) {
                    db2Var.removeView(t3bVar2);
                    atomicReference2.set(null);
                    if (!db2Var.b) {
                        db2Var.setClipChildren(true);
                        break;
                    }
                }
                break;
            default:
                db2Var.n0 = false;
                db2Var.l0.c(false);
                if (db2Var.a()) {
                    db2Var.f();
                    break;
                }
                break;
        }
    }
}
