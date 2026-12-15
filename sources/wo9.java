// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class wo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo9 b;

    public /* synthetic */ wo9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                if (zo9Var.A2 >= 0) {
                    long uptimeMillis = (zo9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && zo9Var.isFocused()) {
                        zo9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = zo9Var.A2;
                        zo9Var.A2 = -1;
                        zo9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!eyb.f1()) {
                    zo9Var.K();
                    break;
                } else {
                    zo9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
