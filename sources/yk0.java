// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public yk0(kl0 kl0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(kl0Var);
                break;
            default:
                this.b = new WeakReference(kl0Var);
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
                    ((zk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((kl0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((kl0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public yk0(zk0 zk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(zk0Var);
    }
}
