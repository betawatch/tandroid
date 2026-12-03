// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public yj0(kk0 kk0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(kk0Var);
                break;
            default:
                this.b = new WeakReference(kk0Var);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        WeakReference weakReference = this.b;
        switch (b) {
            case 0:
                if (weakReference.get() != null) {
                    ((zj0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((kk0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((kk0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public yj0(zj0 zj0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(zj0Var);
    }
}
