// default package

import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq9 b;

    public /* synthetic */ xq9(yq9 yq9Var, byte b) {
        this.a = b;
        this.b = yq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yq9 yq9Var = this.b;
        switch (b) {
            case 0:
                mj7 mj7Var = yq9Var.x;
                xq9 xq9Var = yq9Var.s;
                if (xq9Var != null) {
                    yq9Var.cancelRunnable(xq9Var);
                    yq9Var.s = null;
                }
                yq9Var.cancelRunnable(mj7Var);
                yq9Var.postRunnable(mj7Var);
                break;
            case 1:
                yq9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                yq9Var.s = null;
                yq9Var.x.run();
                break;
        }
    }
}
