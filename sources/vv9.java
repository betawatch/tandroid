// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv9 b;

    public /* synthetic */ vv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                if (yv9Var.D2 >= 0) {
                    long uptimeMillis = (yv9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && yv9Var.isFocused()) {
                        yv9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = yv9Var.D2;
                        yv9Var.D2 = -1;
                        yv9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!j6c.f1()) {
                    yv9Var.K();
                    break;
                } else {
                    yv9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
