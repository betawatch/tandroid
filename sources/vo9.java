// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class vo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo9 b;

    public /* synthetic */ vo9(yo9 yo9Var, byte b) {
        this.a = b;
        this.b = yo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yo9 yo9Var = this.b;
        switch (b) {
            case 0:
                if (yo9Var.A2 >= 0) {
                    long uptimeMillis = (yo9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && yo9Var.isFocused()) {
                        yo9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = yo9Var.A2;
                        yo9Var.A2 = -1;
                        yo9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!cyb.f1()) {
                    yo9Var.K();
                    break;
                } else {
                    yo9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
