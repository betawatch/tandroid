// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
