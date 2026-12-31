// default package

import android.os.Looper;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ af9 b;

    public /* synthetic */ ze9(af9 af9Var, byte b) {
        this.a = b;
        this.b = af9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        af9 af9Var = this.b;
        switch (b) {
            case 0:
                js6 js6Var = af9Var.x;
                ze9 ze9Var = af9Var.s;
                if (ze9Var != null) {
                    af9Var.cancelRunnable(ze9Var);
                    af9Var.s = null;
                }
                af9Var.cancelRunnable(js6Var);
                af9Var.postRunnable(js6Var);
                break;
            case 1:
                af9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                af9Var.s = null;
                af9Var.x.run();
                break;
        }
    }
}
