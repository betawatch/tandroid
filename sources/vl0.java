// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final WeakReference b;

    public vl0(hm0 hm0Var, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new WeakReference(hm0Var);
                break;
            default:
                this.b = new WeakReference(hm0Var);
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
                    ((wl0) weakReference.get()).Y();
                    break;
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((hm0) weakReference.get()).n = false;
                    break;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((hm0) weakReference.get()).o = false;
                    break;
                }
                break;
        }
    }

    public vl0(wl0 wl0Var) {
        this.a = (byte) 0;
        this.b = new WeakReference(wl0Var);
    }
}
