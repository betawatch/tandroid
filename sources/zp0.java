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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zp0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public hsb h;
    public TL_keyboard.KeyboardInlineButton i;
    public lr0 j;
    public jr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public lf6 r;
    public kg0 s;
    public Drawable t;
    public jm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public zp0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, nvb nvbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = ul.M(Math.min(6.75f, fma.T0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = ul.M(fma.T0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = ul.M(fma.T0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, svb.V0("paintChatActionBackground", nvbVar));
        jr0 jr0Var = this.k;
        boolean z4 = true;
        int a = jr0Var != null ? jr0Var.a() : 1;
        if (a != 1) {
            int F = er8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(svb.r1(0.7f, svb.w0(svb.Sl, nvbVar)));
            } else if (F == 2) {
                paint.setColor(svb.r1(0.7f, svb.w0(svb.Ul, nvbVar)));
            } else if (F == 3) {
                paint.setColor(svb.r1(0.7f, svb.w0(svb.Tl, nvbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((nvbVar != null ? nvbVar.h() : svb.d1()) && (a == 1 || (nvbVar != null && nvbVar.b()))) {
            canvas.drawPath(this.n, svb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        lf6 lf6Var = this.r;
        if (z) {
            if (lf6Var == null) {
                lf6 lf6Var2 = new lf6();
                this.r = lf6Var2;
                lf6Var2.j(5.5f);
                lf6 lf6Var3 = this.r;
                lf6Var3.D = true;
                lf6Var3.x.setStrokeWidth(ul.O(1.25f));
            } else if (lf6Var.c() || this.r.d()) {
                lf6 lf6Var4 = this.r;
                lf6Var4.b = -1L;
                lf6Var4.c = -1L;
            }
        } else if (lf6Var != null && !lf6Var.d() && !this.r.c()) {
            this.r.a();
        }
        lf6 lf6Var5 = this.r;
        if (lf6Var5 == null || !(z || lf6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(ul.O(0.625f), ul.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int r1 = z3 ? svb.r1(0.125f, svb.w0(svb.Ha, nvbVar)) : svb.w0(svb.ed, nvbVar);
            this.r.g(svb.r1(1.0f, r1), svb.r1(2.5f, r1), svb.r1(3.0f, r1), svb.r1(10.0f, r1));
            this.r.setAlpha(yt7.d4);
            this.r.draw(canvas);
        }
        kg0 kg0Var = this.s;
        if (kg0Var != null) {
            kg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(yt7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : ul.M(26.0f);
        float y = iq1.y(rectF.width() - (this.h.j() + (this.t != null ? ul.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (ul.M(24.0f) / 2.0f));
                int i = (int) y;
                this.t.setBounds(i, centerY, ul.M(24.0f) + i, ul.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : yt7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - ul.M(15.0f)) - M4);
            this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable R0 = svb.R0("drawableBotLock", nvbVar);
                    mg0.u(R0, (((int) rectF.right) - ul.M(3.0f)) - R0.getIntrinsicWidth(), rectF.top + ul.M(3.0f));
                    R0.draw(canvas);
                }
            } else if (vob.b(this.i)) {
                Drawable R02 = svb.R0("drawableBotWebView", nvbVar);
                mg0.u(R02, (((int) rectF.right) - ul.M(3.0f)) - R02.getIntrinsicWidth(), rectF.top + ul.M(3.0f));
                R02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable R03 = sa6.q(tL_inlineButtonTypeUrl.url) ? svb.R0("drawableBotWebView", nvbVar) : this.l ? svb.R0("drawable_botInvite", nvbVar) : svb.R0("drawableBotLink", nvbVar);
                mg0.u(R03, (((int) rectF.right) - ul.M(3.0f)) - R03.getIntrinsicWidth(), rectF.top + ul.M(3.0f));
                R03.draw(canvas);
            } else if (vob.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || vob.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable R04 = svb.R0("drawableBotInline", nvbVar);
                mg0.u(R04, (((int) rectF.right) - ul.M(3.0f)) - R04.getIntrinsicWidth(), rectF.top + ul.M(3.0f));
                R04.draw(canvas);
            } else if (vob.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                mg0.u(svb.w4, (((int) rectF.right) - ul.M(5.0f)) - svb.w4.getIntrinsicWidth(), rectF.top + ul.M(4.0f));
                svb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (ul.M(20.0f) / 2.0f));
        int i2 = (int) y;
        this.u.setBounds(i2, centerY2, ul.M(20.0f) + i2, ul.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : yt7.d4);
        this.u.draw(canvas);
        y += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - ul.M(15.0f)) - M4);
        this.h.f(canvas, y, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) vob.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / ul.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return xg4.A(1.0f, this.w, 0.04f, 0.96f);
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
                ofFloat.addUpdateListener(new g0(this, (byte) 17));
                this.x.addListener(new h0(this, (byte) 24));
                f10.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
