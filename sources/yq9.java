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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yq9 extends View implements stb {
    public boolean E;
    public u79 F;
    public final int a;
    public nvb b;
    public k97 c;
    public TL_iv.RichMessage d;
    public gs9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public ttb w;
    public int x;
    public int y;

    public yq9(int i, nvb nvbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = nvbVar;
        yt7.i(this);
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new ls9((dub) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gs9 gs9Var = this.e;
        if (gs9Var != null) {
            gs9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gs9 gs9Var = this.e;
        if (gs9Var != null) {
            gs9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            gs9 gs9Var = this.e;
            gs9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            gs9Var.w.linkColor = svb.w0(gs9Var.D() ? svb.Yc : svb.Xc, gs9Var.D);
            gs9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = ul.P;
                rectF.set(0.0f, getHeight() - ul.M(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            ttb ttbVar = this.w;
            if (ttbVar == null || !ttbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                dub dubVar = (dub) this.e.n.get(i3);
                canvas.save();
                canvas.translate(dubVar.getX() + i, dubVar.getY() + i2);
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
            gs9 gs9Var = this.e;
            if (gs9Var == null || gs9Var.K(richMessage, i3)) {
                gs9 gs9Var2 = this.e;
                if (gs9Var2 != null) {
                    gs9Var2.f(this);
                }
                gs9 gs9Var3 = new gs9(this.c, i3, (gs9) null);
                this.e = gs9Var3;
                gs9Var3.O = this.s;
                gs9Var3.D = this.b;
                gs9Var3.v = true;
                gs9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        gs9 gs9Var4 = this.e;
        int t = (gs9Var4 != null ? gs9Var4.t() : 0) + this.h + this.r;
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
                u79 u79Var = this.F;
                if (u79Var == null) {
                    u79Var = new u79(this, (byte) 18);
                    this.F = u79Var;
                }
                removeCallbacks(u79Var);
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
        k97 k97Var = this.c;
        if (k97Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            k97 k97Var2 = new k97(this.a, tL_message, false, false);
            this.c = k97Var2;
            k97Var = k97Var2;
        }
        k97Var.k.rich_message = richMessage;
        gs9 gs9Var = this.e;
        if (gs9Var != null) {
            gs9Var.f(this);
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

    public void setResourcesProvider(nvb nvbVar) {
        this.b = nvbVar;
        gs9 gs9Var = this.e;
        if (gs9Var != null) {
            gs9Var.D = nvbVar;
        }
    }

    public void setTextSelectionHelper(ttb ttbVar) {
        this.w = ttbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        gs9 gs9Var = this.e;
        if (gs9Var != null) {
            gs9Var.O = z;
        }
        invalidate();
    }
}
