// default package

import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xr9 b;

    public /* synthetic */ wr9(xr9 xr9Var, byte b) {
        this.a = b;
        this.b = xr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xr9 xr9Var = this.b;
        switch (b) {
            case 0:
                ak7 ak7Var = xr9Var.x;
                wr9 wr9Var = xr9Var.s;
                if (wr9Var != null) {
                    xr9Var.cancelRunnable(wr9Var);
                    xr9Var.s = null;
                }
                xr9Var.cancelRunnable(ak7Var);
                xr9Var.postRunnable(ak7Var);
                break;
            case 1:
                xr9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                xr9Var.s = null;
                xr9Var.x.run();
                break;
        }
    }
}
