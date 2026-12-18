// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public vk0(hl0 hl0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(hl0Var);
                break;
            default:
                this.b = new WeakReference(hl0Var);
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
                    ((wk0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((hl0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((hl0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public vk0(wk0 wk0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(wk0Var);
    }
}
