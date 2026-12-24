// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vr0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public z4c h;
    public TL_keyboard.KeyboardInlineButton i;
    public ht0 j;
    public ft0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public do6 r;
    public l4a s;
    public Drawable t;
    public rn u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public vr0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, h8c h8cVar, ora oraVar) {
        float f;
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = cn.M(Math.min(6.75f, yxa.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if (z3) {
            Arrays.fill(fArr, cn.M(yxa.U0));
        } else if ((this.g & 9) == 9) {
            float M2 = cn.M(yxa.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = cn.M(yxa.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, oraVar.b(1.0f, 1));
        ft0 ft0Var = this.k;
        int a = ft0Var != null ? ft0Var.a() : 1;
        if (a != 1) {
            int F = j19.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(l8c.q1(0.7f, l8c.u0(l8c.Ml, h8cVar)));
            } else if (F == 2) {
                paint.setColor(l8c.q1(0.7f, l8c.u0(l8c.Ol, h8cVar)));
            } else if (F == 3) {
                paint.setColor(l8c.q1(0.7f, l8c.u0(l8c.Nl, h8cVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        do6 do6Var = this.r;
        if (z) {
            if (do6Var == null) {
                do6 do6Var2 = new do6();
                this.r = do6Var2;
                do6Var2.k(5.5f);
                do6 do6Var3 = this.r;
                do6Var3.D = true;
                do6Var3.x.setStrokeWidth(cn.O(1.25f));
            } else if (do6Var.c() || this.r.d()) {
                do6 do6Var4 = this.r;
                do6Var4.b = -1L;
                do6Var4.c = -1L;
            }
        } else if (do6Var != null && !do6Var.d() && !this.r.c()) {
            this.r.a();
        }
        do6 do6Var5 = this.r;
        int i = j38.d4;
        if (do6Var5 == null || !(z || do6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(cn.O(0.625f), cn.O(0.625f));
            this.r.j(fArr);
            this.r.f(rectF2);
            if (z3) {
                int i2 = l8c.Ba;
                l8c.q1(0.125f, l8c.u0(i2, h8cVar));
                int u0 = l8c.u0(i2, h8cVar);
                this.r.h(l8c.q1(0.03f, u0), l8c.q1(0.07f, u0), l8c.q1(0.12f, u0), l8c.q1(0.28f, u0));
            } else {
                int u02 = l8c.u0(l8c.Yc, h8cVar);
                this.r.h(l8c.q1(1.0f, u02), l8c.q1(2.5f, u02), l8c.q1(3.0f, u02), l8c.q1(10.0f, u02));
            }
            this.r.setAlpha(j38.d4);
            this.r.draw(canvas);
        }
        l4a l4aVar = this.s;
        if (l4aVar != null) {
            l4aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(j38.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : cn.M(26.0f);
        float x = ds1.x(rectF.width() - (this.h.j() + (this.t != null ? cn.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            f = 3.0f;
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (cn.M(24.0f) / 2.0f));
                int i3 = (int) x;
                this.t.setBounds(i3, centerY, cn.M(24.0f) + i3, cn.M(24.0f) + centerY);
                Drawable drawable = this.t;
                if (this.m) {
                    i = 128;
                }
                drawable.setAlpha(i);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - cn.M(15.0f)) - M4);
            this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            int M5 = cn.M(f);
            if (z3) {
                M5 = Math.max(M5, Math.round(cn.O(1.5f) + (cn.M(yxa.U0) * 0.29289323f)));
            }
            if (this.j == null) {
                if (this.m) {
                    Drawable S0 = l8c.S0("drawableBotLock", h8cVar);
                    di0.p(S0, (((int) rectF.right) - M5) - S0.getIntrinsicWidth(), rectF.top + M5);
                    S0.draw(canvas);
                }
            } else if (p1c.b(this.i)) {
                Drawable S02 = l8c.S0("drawableBotWebView", h8cVar);
                di0.p(S02, (((int) rectF.right) - M5) - S02.getIntrinsicWidth(), rectF.top + M5);
                S02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable S03 = kj6.r(tL_inlineButtonTypeUrl.url) ? l8c.S0("drawableBotWebView", h8cVar) : this.l ? l8c.S0("drawable_botInvite", h8cVar) : l8c.S0("drawableBotLink", h8cVar);
                di0.p(S03, (((int) rectF.right) - M5) - S03.getIntrinsicWidth(), rectF.top + M5);
                S03.draw(canvas);
            } else if (p1c.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || p1c.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable S04 = l8c.S0("drawableBotInline", h8cVar);
                di0.p(S04, (((int) rectF.right) - M5) - S04.getIntrinsicWidth(), rectF.top + M5);
                S04.draw(canvas);
            } else if (p1c.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                di0.p(l8c.q4, yz6.y(2.0f, (int) rectF.right, M5) - l8c.q4.getIntrinsicWidth(), rectF.top + cn.M(1.0f) + M5);
                l8c.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (cn.M(20.0f) / 2.0f));
        int i4 = (int) x;
        f = 3.0f;
        this.u.setBounds(i4, centerY2, cn.M(20.0f) + i4, cn.M(20.0f) + centerY2);
        rn rnVar = this.u;
        if (this.m) {
            i = 128;
        }
        rnVar.setAlpha(i);
        this.u.draw(canvas);
        x += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - cn.M(15.0f)) - M4);
        this.h.f(canvas, x, rectF.centerY(), !this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        int M52 = cn.M(f);
        if (z3) {
        }
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / cn.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return rl4.z(1.0f, this.w, 0.04f, 0.96f);
    }

    public final void c(boolean z) {
        ValueAnimator valueAnimator;
        if (this.v != z) {
            this.v = z;
            this.a.run();
            if (z && (valueAnimator = this.x) != null) {
                valueAnimator.removeAllListeners();
                this.x.cancel();
            }
            if (z) {
                return;
            }
            float f = this.w;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 18));
                this.x.addListener(new g0(this, (byte) 26));
                y50.p(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
