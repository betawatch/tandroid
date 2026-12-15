// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vs9 extends View implements gwb {
    public boolean E;
    public j49 F;
    public final int a;
    public ayb b;
    public bb7 c;
    public TL_iv.RichMessage d;
    public du9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public hwb w;
    public int x;
    public int y;

    public vs9(int i, ayb aybVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = aybVar;
        sv7.i(this);
    }

    @Override // gwb
    public final void j(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new iu9((rwb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        du9 du9Var = this.e;
        if (du9Var != null) {
            du9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        du9 du9Var = this.e;
        if (du9Var != null) {
            du9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), sv7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            du9 du9Var = this.e;
            du9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            du9Var.w.linkColor = eyb.u0(du9Var.D() ? eyb.Sc : eyb.Rc, du9Var.D);
            du9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(0.0f, getHeight() - bm.M(24.0f), getWidth(), getHeight());
                this.e.z.q(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            hwb hwbVar = this.w;
            if (hwbVar == null || !hwbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                rwb rwbVar = (rwb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(rwbVar.getX() + i, rwbVar.getY() + i2);
                this.w.Y(canvas, this, i3);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        TL_iv.RichMessage richMessage;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        if (i3 <= 0 || (richMessage = this.d) == null) {
            this.e = null;
        } else {
            du9 du9Var = this.e;
            if (du9Var == null || du9Var.K(richMessage, i3)) {
                du9 du9Var2 = this.e;
                if (du9Var2 != null) {
                    du9Var2.f(this);
                }
                du9 du9Var3 = new du9(this.c, i3, (du9) null);
                this.e = du9Var3;
                du9Var3.O = this.s;
                du9Var3.D = this.b;
                du9Var3.v = true;
                du9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        du9 du9Var4 = this.e;
        int t = (du9Var4 != null ? du9Var4.t() : 0) + this.h + this.r;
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
        if (!this.E) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.w != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                j49 j49Var = this.F;
                if (j49Var == null) {
                    j49Var = new j49(this, (byte) 25);
                    this.F = j49Var;
                }
                removeCallbacks(j49Var);
                postDelayed(this.F, ViewConfiguration.getLongPressTimeout());
            } else if ((action == 1 || action == 2 || action == 3) && (runnable = this.F) != null) {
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

    public void set(TL_iv.RichMessage richMessage) {
        if (this.d == richMessage) {
            return;
        }
        this.d = richMessage;
        bb7 bb7Var = this.c;
        if (bb7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            bb7 bb7Var2 = new bb7(this.a, tL_message, false, false);
            this.c = bb7Var2;
            bb7Var = bb7Var2;
        }
        bb7Var.k.rich_message = richMessage;
        du9 du9Var = this.e;
        if (du9Var != null) {
            du9Var.f(this);
        }
        this.e = null;
        requestLayout();
        invalidate();
    }

    public void setAllowActions(boolean z) {
        this.E = z;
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

    public void setResourcesProvider(ayb aybVar) {
        this.b = aybVar;
        du9 du9Var = this.e;
        if (du9Var != null) {
            du9Var.D = aybVar;
        }
    }

    public void setTextSelectionHelper(hwb hwbVar) {
        this.w = hwbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        du9 du9Var = this.e;
        if (du9Var != null) {
            du9Var.O = z;
        }
        invalidate();
    }
}
