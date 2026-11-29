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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wp0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public qnb h;
    public TL_keyboard.KeyboardInlineButton i;
    public ir0 j;
    public gr0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public uc6 r;
    public hg0 s;
    public Drawable t;
    public wm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public wp0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, wqb wqbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float L = hm.L(Math.min(6.75f, rha.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, L);
        if ((this.g & 9) == 9) {
            float L2 = hm.L(rha.U0);
            fArr[7] = L2;
            fArr[6] = L2;
        }
        if ((this.g & 10) == 10) {
            float L3 = hm.L(rha.U0);
            fArr[5] = L3;
            fArr[4] = L3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, brb.U0("paintChatActionBackground", wqbVar));
        gr0 gr0Var = this.k;
        boolean z4 = true;
        int a = gr0Var != null ? gr0Var.a() : 1;
        if (a != 1) {
            int F = um8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(brb.p1(0.7f, brb.v0(brb.Ul, wqbVar)));
            } else if (F == 2) {
                paint.setColor(brb.p1(0.7f, brb.v0(brb.Wl, wqbVar)));
            } else if (F == 3) {
                paint.setColor(brb.p1(0.7f, brb.v0(brb.Vl, wqbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((wqbVar != null ? wqbVar.g() : brb.b1()) && (a == 1 || (wqbVar != null && wqbVar.a()))) {
            canvas.drawPath(this.n, brb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        uc6 uc6Var = this.r;
        if (z) {
            if (uc6Var == null) {
                uc6 uc6Var2 = new uc6();
                this.r = uc6Var2;
                uc6Var2.j(5.5f);
                uc6 uc6Var3 = this.r;
                uc6Var3.D = true;
                uc6Var3.x.setStrokeWidth(hm.N(1.25f));
            } else if (uc6Var.c() || this.r.d()) {
                uc6 uc6Var4 = this.r;
                uc6Var4.b = -1L;
                uc6Var4.c = -1L;
            }
        } else if (uc6Var != null && !uc6Var.d() && !this.r.c()) {
            this.r.a();
        }
        uc6 uc6Var5 = this.r;
        if (uc6Var5 == null || !(z || uc6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(hm.N(0.625f), hm.N(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int p1 = z3 ? brb.p1(0.125f, brb.v0(brb.Ha, wqbVar)) : brb.v0(brb.ed, wqbVar);
            this.r.g(brb.p1(1.0f, p1), brb.p1(2.5f, p1), brb.p1(3.0f, p1), brb.p1(10.0f, p1));
            this.r.setAlpha(op7.d4);
            this.r.draw(canvas);
        }
        hg0 hg0Var = this.s;
        if (hg0Var != null) {
            hg0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(op7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float L4 = (this.t == null && this.u == null) ? 0 : hm.L(26.0f);
        float z5 = bq1.z(rectF.width() - (this.h.j() + (this.t != null ? hm.L(4.0f) : 0)), L4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (hm.L(24.0f) / 2.0f));
                int i = (int) z5;
                this.t.setBounds(i, centerY, hm.L(24.0f) + i, hm.L(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : op7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - hm.L(15.0f)) - L4);
            this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = brb.Q0("drawableBotLock", wqbVar);
                    jg0.u(Q0, (((int) rectF.right) - hm.L(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + hm.L(3.0f));
                    Q0.draw(canvas);
                }
            } else if (ekb.b(this.i)) {
                Drawable Q02 = brb.Q0("drawableBotWebView", wqbVar);
                jg0.u(Q02, (((int) rectF.right) - hm.L(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + hm.L(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = c86.q(tL_inlineButtonTypeUrl.url) ? brb.Q0("drawableBotWebView", wqbVar) : this.l ? brb.Q0("drawable_botInvite", wqbVar) : brb.Q0("drawableBotLink", wqbVar);
                jg0.u(Q03, (((int) rectF.right) - hm.L(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + hm.L(3.0f));
                Q03.draw(canvas);
            } else if (ekb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || ekb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = brb.Q0("drawableBotInline", wqbVar);
                jg0.u(Q04, (((int) rectF.right) - hm.L(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + hm.L(3.0f));
                Q04.draw(canvas);
            } else if (ekb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                jg0.u(brb.w4, (((int) rectF.right) - hm.L(5.0f)) - brb.w4.getIntrinsicWidth(), rectF.top + hm.L(4.0f));
                brb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (hm.L(20.0f) / 2.0f));
        int i2 = (int) z5;
        this.u.setBounds(i2, centerY2, hm.L(20.0f) + i2, hm.L(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : op7.d4);
        this.u.draw(canvas);
        z5 += L4;
        this.h.p = Math.max(1.0f, (rectF.width() - hm.L(15.0f)) - L4);
        this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) ekb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / hm.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return te4.A(1.0f, this.w, 0.04f, 0.96f);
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
                b10.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
