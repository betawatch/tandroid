// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xr9 extends View implements bhe {
    public boolean H;
    public vm9 I;
    public final int a;
    public wie b;
    public xa7 c;
    public ylc d;
    public ft9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public che w;
    public int x;
    public int y;

    public xr9(int i, wie wieVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = wieVar;
        yv7.i(this);
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new kt9((mhe) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yv7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            ft9 ft9Var = this.e;
            ft9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            ft9Var.w.linkColor = aje.u0(ft9Var.D() ? aje.Sc : aje.Rc, ft9Var.D);
            ft9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(0.0f, getHeight() - nm.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            che cheVar = this.w;
            if (cheVar == null || !cheVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                mhe mheVar = (mhe) this.e.n.get(i3);
                canvas.save();
                canvas.translate(mheVar.getX() + i, mheVar.getY() + i2);
                this.w.Y(canvas, this, i3);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ylc ylcVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        if (i3 <= 0 || (ylcVar = this.d) == null) {
            this.e = null;
        } else {
            ft9 ft9Var = this.e;
            if (ft9Var == null || ft9Var.K(ylcVar, i3)) {
                ft9 ft9Var2 = this.e;
                if (ft9Var2 != null) {
                    ft9Var2.f(this);
                }
                ft9 ft9Var3 = new ft9(this.c, i3, (ft9) null);
                this.e = ft9Var3;
                ft9Var3.O = this.s;
                ft9Var3.D = this.b;
                ft9Var3.v = true;
                ft9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        ft9 ft9Var4 = this.e;
        int t = (ft9Var4 != null ? ft9Var4.t() : 0) + this.h + this.r;
        int i4 = this.y;
        if (i4 > 0 && t > i4) {
            t = i4;
        }
        int i5 = this.x;
        if (i5 > 0 && t < i5) {
            t = i5;
        }
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            t = Math.min(t, View.MeasureSpec.getSize(i2));
        } else if (mode == 1073741824) {
            t = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, t);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        if (!this.H) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.w != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                vm9 vm9Var = this.I;
                if (vm9Var == null) {
                    vm9Var = new vm9(this, (byte) 5);
                    this.I = vm9Var;
                }
                removeCallbacks(vm9Var);
                postDelayed(this.I, ViewConfiguration.getLongPressTimeout());
            } else if ((action == 1 || action == 2 || action == 3) && (runnable = this.I) != null) {
                removeCallbacks(runnable);
            }
        }
        if (this.e != null) {
            motionEvent.offsetLocation(-this.f, -this.h);
            boolean L = this.e.L(motionEvent);
            motionEvent.offsetLocation(this.f, this.h);
            if (L) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void set(ylc ylcVar) {
        if (this.d == ylcVar) {
            return;
        }
        this.d = ylcVar;
        xa7 xa7Var = this.c;
        if (xa7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            xa7 xa7Var2 = new xa7(this.a, tL_message, false, false);
            this.c = xa7Var2;
            xa7Var = xa7Var2;
        }
        xa7Var.k.rich_message = ylcVar;
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.f(this);
        }
        this.e = null;
        requestLayout();
        invalidate();
    }

    public void setAllowActions(boolean z) {
        this.H = z;
    }

    public void setMaxHeight(int i) {
        this.y = i;
    }

    public void setMinHeight(int i) {
        this.x = i;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        if (this.f == i && this.h == i2 && this.n == i3 && this.r == i4) {
            return;
        }
        this.f = i;
        this.h = i2;
        this.n = i3;
        this.r = i4;
        requestLayout();
        invalidate();
    }

    public void setResourcesProvider(wie wieVar) {
        this.b = wieVar;
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.D = wieVar;
        }
    }

    public void setTextSelectionHelper(che cheVar) {
        this.w = cheVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        ft9 ft9Var = this.e;
        if (ft9Var != null) {
            ft9Var.O = z;
        }
        invalidate();
    }
}
