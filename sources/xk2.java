// default package

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xk2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public xk2(wk2 wk2Var) {
        this.d = wk2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        wk2 wk2Var = (wk2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            b(view, x, y);
            if (wk2Var.Q0(x, y)) {
                this.a |= 1;
                this.b = x;
                this.c = y;
                wk2Var.o0();
                if (wk2Var.X1() && view != null) {
                    if (((cc2) this.e) != null) {
                        ka5.h();
                        return false;
                    }
                    this.a |= 2;
                    cc2 cc2Var = new cc2(this, view, (byte) 18);
                    this.e = cc2Var;
                    view.postDelayed(cc2Var, wk2Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.a;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    wk2Var.i(view, x, y);
                    this.a &= -5;
                } else {
                    wk2Var.I(x, y);
                    if ((this.a & 256) == 0 && view != null) {
                        view.playSoundEffect(0);
                    }
                }
                b(view, x, y);
                return true;
            }
        } else if (action != 2) {
            if (action == 3 && (this.a & 1) != 0) {
                b(view, x, y);
                return true;
            }
        } else if ((this.a & 1) != 0) {
            wk2Var.l(x, y);
            if ((this.a & 4) != 0) {
                wk2Var.z1(view, x, y);
                return true;
            }
            if (wk2Var.d0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.a & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        wk2 wk2Var = (wk2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            cc2 cc2Var = (cc2) this.e;
            if (cc2Var == null) {
                ka5.h();
                return;
            } else {
                view.removeCallbacks(cc2Var);
                this.e = null;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            wk2Var.r(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            wk2Var.i(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            wk2Var.w0();
            this.a &= -2;
        }
    }
}
