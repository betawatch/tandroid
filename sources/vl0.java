// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
