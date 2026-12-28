// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vy7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ wy7 c;

    public vy7(wy7 wy7Var) {
        this.c = wy7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        wy7 wy7Var = this.c;
        wy7Var.removeCallbacks(this);
        if (wy7Var.s0) {
            wy7Var.s0 = false;
            wy7Var.invalidate(0, wy7Var.r0, wy7Var.getRight(), wy7Var.getBottom());
        }
        wy7Var.t0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        wy7 wy7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                wy7Var.s0 = true;
                wy7Var.invalidate(0, wy7Var.r0, wy7Var.getRight(), wy7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                wy7Var.t0 = true;
                wy7Var.invalidate(0, 0, wy7Var.getRight(), wy7Var.q0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!wy7Var.s0) {
                    wy7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                wy7Var.s0 = !wy7Var.s0;
                wy7Var.invalidate(0, wy7Var.r0, wy7Var.getRight(), wy7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!wy7Var.t0) {
                    wy7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                wy7Var.t0 = !wy7Var.t0;
                wy7Var.invalidate(0, 0, wy7Var.getRight(), wy7Var.q0);
            }
        }
    }
}
