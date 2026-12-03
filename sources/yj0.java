// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
