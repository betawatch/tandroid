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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public y2c h;
    public TL_keyboard.KeyboardInlineButton i;
    public hs0 j;
    public fs0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public um6 r;
    public w2a s;
    public Drawable t;
    public rm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public vq0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, f6c f6cVar, xpa xpaVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = cm.M(Math.min(6.75f, hwa.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = cm.M(hwa.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = cm.M(hwa.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        boolean z4 = true;
        canvas.drawPath(this.n, xpaVar.b(1.0f, 1));
        fs0 fs0Var = this.k;
        int a = fs0Var != null ? fs0Var.a() : 1;
        if (a != 1) {
            int F = wz8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(j6c.p1(0.7f, j6c.u0(j6c.Ml, f6cVar)));
            } else if (F == 2) {
                paint.setColor(j6c.p1(0.7f, j6c.u0(j6c.Ol, f6cVar)));
            } else if (F == 3) {
                paint.setColor(j6c.p1(0.7f, j6c.u0(j6c.Nl, f6cVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        canvas.save();
        canvas.clipPath(this.n);
        um6 um6Var = this.r;
        if (z) {
            if (um6Var == null) {
                um6 um6Var2 = new um6();
                this.r = um6Var2;
                um6Var2.k(5.5f);
                um6 um6Var3 = this.r;
                um6Var3.D = true;
                um6Var3.x.setStrokeWidth(cm.O(1.25f));
            } else if (um6Var.c() || this.r.d()) {
                um6 um6Var4 = this.r;
                um6Var4.b = -1L;
                um6Var4.c = -1L;
            }
        } else if (um6Var != null && !um6Var.d() && !this.r.c()) {
            this.r.a();
        }
        um6 um6Var5 = this.r;
        if (um6Var5 == null || !(z || um6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(cm.O(0.625f), cm.O(0.625f));
            this.r.j(fArr);
            this.r.f(rectF2);
            int p1 = z3 ? j6c.p1(0.125f, j6c.u0(j6c.Ba, f6cVar)) : j6c.u0(j6c.Yc, f6cVar);
            this.r.h(j6c.p1(1.0f, p1), j6c.p1(2.5f, p1), j6c.p1(3.0f, p1), j6c.p1(10.0f, p1));
            this.r.setAlpha(v18.d4);
            this.r.draw(canvas);
        }
        w2a w2aVar = this.s;
        if (w2aVar != null) {
            w2aVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(v18.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : cm.M(26.0f);
        float x = fr1.x(rectF.width() - (this.h.j() + (this.t != null ? cm.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (cm.M(24.0f) / 2.0f));
                int i = (int) x;
                this.t.setBounds(i, centerY, cm.M(24.0f) + i, cm.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : v18.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - cm.M(15.0f)) - M4);
            this.h.f(canvas, x, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = j6c.Q0("drawableBotLock", f6cVar);
                    ch0.s(Q0, (((int) rectF.right) - cm.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + cm.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (nzb.b(this.i)) {
                Drawable Q02 = j6c.Q0("drawableBotWebView", f6cVar);
                ch0.s(Q02, (((int) rectF.right) - cm.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + cm.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = bi6.r(tL_inlineButtonTypeUrl.url) ? j6c.Q0("drawableBotWebView", f6cVar) : this.l ? j6c.Q0("drawable_botInvite", f6cVar) : j6c.Q0("drawableBotLink", f6cVar);
                ch0.s(Q03, (((int) rectF.right) - cm.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + cm.M(3.0f));
                Q03.draw(canvas);
            } else if (nzb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nzb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = j6c.Q0("drawableBotInline", f6cVar);
                ch0.s(Q04, (((int) rectF.right) - cm.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + cm.M(3.0f));
                Q04.draw(canvas);
            } else if (nzb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                ch0.s(j6c.q4, (((int) rectF.right) - cm.M(5.0f)) - j6c.q4.getIntrinsicWidth(), rectF.top + cm.M(4.0f));
                j6c.q4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (cm.M(20.0f) / 2.0f));
        int i2 = (int) x;
        this.u.setBounds(i2, centerY2, cm.M(20.0f) + i2, cm.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : v18.d4);
        this.u.draw(canvas);
        x += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - cm.M(15.0f)) - M4);
        this.h.f(canvas, x, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) nzb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / cm.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return nk4.z(1.0f, this.w, 0.04f, 0.96f);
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
                ofFloat.addUpdateListener(new f0(this, (byte) 17));
                this.x.addListener(new g0(this, (byte) 24));
                y40.p(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
