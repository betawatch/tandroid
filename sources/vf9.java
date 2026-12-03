// default package

import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf9 b;

    public /* synthetic */ vf9(wf9 wf9Var, byte b) {
        this.a = b;
        this.b = wf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf9 wf9Var = this.b;
        switch (b) {
            case 0:
                y87 y87Var = wf9Var.x;
                vf9 vf9Var = wf9Var.s;
                if (vf9Var != null) {
                    wf9Var.cancelRunnable(vf9Var);
                    wf9Var.s = null;
                }
                wf9Var.cancelRunnable(y87Var);
                wf9Var.postRunnable(y87Var);
                break;
            case 1:
                wf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                wf9Var.s = null;
                wf9Var.x.run();
                break;
        }
    }
}
