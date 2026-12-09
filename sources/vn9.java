// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class vn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;

    public /* synthetic */ vn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                if (yn9Var.A2 >= 0) {
                    long uptimeMillis = (yn9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && yn9Var.isFocused()) {
                        yn9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = yn9Var.A2;
                        yn9Var.A2 = -1;
                        yn9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!nwb.h1()) {
                    yn9Var.K();
                    break;
                } else {
                    yn9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
