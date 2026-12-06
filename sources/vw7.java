// default package

import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vw7 implements Runnable {
    public byte a;
    public byte b;
    public final /* synthetic */ ww7 c;

    public vw7(ww7 ww7Var) {
        this.c = ww7Var;
    }

    public final void a() {
        this.b = (byte) 0;
        this.a = (byte) 0;
        ww7 ww7Var = this.c;
        ww7Var.removeCallbacks(this);
        if (ww7Var.p0) {
            ww7Var.p0 = false;
            ww7Var.invalidate(0, ww7Var.o0, ww7Var.getRight(), ww7Var.getBottom());
        }
        ww7Var.q0 = false;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ww7 ww7Var = this.c;
        if (b == 1) {
            byte b2 = this.a;
            if (b2 == 1) {
                ww7Var.p0 = true;
                ww7Var.invalidate(0, ww7Var.o0, ww7Var.getRight(), ww7Var.getBottom());
                return;
            } else {
                if (b2 != 2) {
                    return;
                }
                ww7Var.q0 = true;
                ww7Var.invalidate(0, 0, ww7Var.getRight(), ww7Var.n0);
                return;
            }
        }
        if (b == 2) {
            byte b3 = this.a;
            if (b3 == 1) {
                if (!ww7Var.p0) {
                    ww7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ww7Var.p0 = !ww7Var.p0;
                ww7Var.invalidate(0, ww7Var.o0, ww7Var.getRight(), ww7Var.getBottom());
                return;
            }
            if (b3 == 2) {
                if (!ww7Var.q0) {
                    ww7Var.postDelayed(this, ViewConfiguration.getPressedStateDuration());
                }
                ww7Var.q0 = !ww7Var.q0;
                ww7Var.invalidate(0, 0, ww7Var.getRight(), ww7Var.n0);
            }
        }
    }
}
