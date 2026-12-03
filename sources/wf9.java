// default package

import android.os.Looper;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf9 b;

    public /* synthetic */ wf9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                a97 a97Var = xf9Var.x;
                wf9 wf9Var = xf9Var.s;
                if (wf9Var != null) {
                    xf9Var.cancelRunnable(wf9Var);
                    xf9Var.s = null;
                }
                xf9Var.cancelRunnable(a97Var);
                xf9Var.postRunnable(a97Var);
                break;
            case 1:
                xf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                xf9Var.s = null;
                xf9Var.x.run();
                break;
        }
    }
}
