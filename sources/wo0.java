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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wo0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public mob h;
    public TL_keyboard.KeyboardInlineButton i;
    public iq0 j;
    public gq0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public dd6 r;
    public hf0 s;
    public Drawable t;
    public wl u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public wo0(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Canvas canvas, RectF rectF, boolean z, boolean z2, boolean z3, trb trbVar) {
        float b = b();
        canvas.save();
        if (b != 1.0f) {
            canvas.scale(b, b, rectF.centerX(), rectF.centerY());
        }
        float M = hl.M(Math.min(6.75f, qia.U0));
        float[] fArr = this.q;
        Arrays.fill(fArr, M);
        if ((this.g & 9) == 9) {
            float M2 = hl.M(qia.U0);
            fArr[7] = M2;
            fArr[6] = M2;
        }
        if ((this.g & 10) == 10) {
            float M3 = hl.M(qia.U0);
            fArr[5] = M3;
            fArr[4] = M3;
        }
        this.n.rewind();
        this.n.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.n, xrb.U0("paintChatActionBackground", trbVar));
        gq0 gq0Var = this.k;
        boolean z4 = true;
        int a = gq0Var != null ? gq0Var.a() : 1;
        if (a != 1) {
            int F = tn8.F(a);
            Paint paint = this.o;
            if (F == 1) {
                paint.setColor(xrb.p1(0.7f, xrb.v0(xrb.Ul, trbVar)));
            } else if (F == 2) {
                paint.setColor(xrb.p1(0.7f, xrb.v0(xrb.Wl, trbVar)));
            } else if (F == 3) {
                paint.setColor(xrb.p1(0.7f, xrb.v0(xrb.Vl, trbVar)));
            }
            canvas.drawPath(this.n, paint);
        }
        if ((trbVar != null ? trbVar.g() : xrb.b1()) && (a == 1 || (trbVar != null && trbVar.a()))) {
            canvas.drawPath(this.n, xrb.h2);
        }
        canvas.save();
        canvas.clipPath(this.n);
        dd6 dd6Var = this.r;
        if (z) {
            if (dd6Var == null) {
                dd6 dd6Var2 = new dd6();
                this.r = dd6Var2;
                dd6Var2.j(5.5f);
                dd6 dd6Var3 = this.r;
                dd6Var3.D = true;
                dd6Var3.x.setStrokeWidth(hl.O(1.25f));
            } else if (dd6Var.c() || this.r.d()) {
                dd6 dd6Var4 = this.r;
                dd6Var4.b = -1L;
                dd6Var4.c = -1L;
            }
        } else if (dd6Var != null && !dd6Var.d() && !this.r.c()) {
            this.r.a();
        }
        dd6 dd6Var5 = this.r;
        if (dd6Var5 == null || !(z || dd6Var5.d())) {
            z4 = false;
        } else {
            RectF rectF2 = this.p;
            rectF2.set(rectF);
            rectF2.inset(hl.O(0.625f), hl.O(0.625f));
            this.r.i(fArr);
            this.r.e(rectF2);
            int p1 = z3 ? xrb.p1(0.125f, xrb.v0(xrb.Ha, trbVar)) : xrb.v0(xrb.ed, trbVar);
            this.r.g(xrb.p1(1.0f, p1), xrb.p1(2.5f, p1), xrb.p1(3.0f, p1), xrb.p1(10.0f, p1));
            this.r.setAlpha(lq7.d4);
            this.r.draw(canvas);
        }
        hf0 hf0Var = this.s;
        if (hf0Var != null) {
            hf0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            this.s.setAlpha(lq7.d4);
            this.s.draw(canvas);
        }
        canvas.restore();
        canvas.save();
        float M4 = (this.t == null && this.u == null) ? 0 : hl.M(26.0f);
        float z5 = dp1.z(rectF.width() - (this.h.j() + (this.t != null ? hl.M(4.0f) : 0)), M4, 2.0f, rectF.left);
        if (this.u == null) {
            if (this.t != null) {
                int centerY = (int) (rectF.centerY() - (hl.M(24.0f) / 2.0f));
                int i = (int) z5;
                this.t.setBounds(i, centerY, hl.M(24.0f) + i, hl.M(24.0f) + centerY);
                this.t.setAlpha(this.m ? 128 : lq7.d4);
                this.t.draw(canvas);
            }
            this.h.p = Math.max(1.0f, (rectF.width() - hl.M(15.0f)) - M4);
            this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
            canvas.restore();
            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
            if (this.j == null) {
                if (this.m) {
                    Drawable Q0 = xrb.Q0("drawableBotLock", trbVar);
                    jf0.u(Q0, (((int) rectF.right) - hl.M(3.0f)) - Q0.getIntrinsicWidth(), rectF.top + hl.M(3.0f));
                    Q0.draw(canvas);
                }
            } else if (blb.b(this.i)) {
                Drawable Q02 = xrb.Q0("drawableBotWebView", trbVar);
                jf0.u(Q02, (((int) rectF.right) - hl.M(3.0f)) - Q02.getIntrinsicWidth(), rectF.top + hl.M(3.0f));
                Q02.draw(canvas);
            } else if (tL_inlineButtonTypeUrl != null) {
                Drawable Q03 = k86.q(tL_inlineButtonTypeUrl.url) ? xrb.Q0("drawableBotWebView", trbVar) : this.l ? xrb.Q0("drawable_botInvite", trbVar) : xrb.Q0("drawableBotLink", trbVar);
                jf0.u(Q03, (((int) rectF.right) - hl.M(3.0f)) - Q03.getIntrinsicWidth(), rectF.top + hl.M(3.0f));
                Q03.draw(canvas);
            } else if (blb.c(this.i, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || blb.c(this.i, TL_keyboard.TL_buttonTypeRequestPeer.class)) {
                Drawable Q04 = xrb.Q0("drawableBotInline", trbVar);
                jf0.u(Q04, (((int) rectF.right) - hl.M(3.0f)) - Q04.getIntrinsicWidth(), rectF.top + hl.M(3.0f));
                Q04.draw(canvas);
            } else if (blb.c(this.i, TL_keyboard.TL_inlineButtonTypeBuy.class) && z2) {
                jf0.u(xrb.w4, (((int) rectF.right) - hl.M(5.0f)) - xrb.w4.getIntrinsicWidth(), rectF.top + hl.M(4.0f));
                xrb.w4.draw(canvas);
            }
            canvas.restore();
            return z4;
        }
        int centerY2 = (int) (rectF.centerY() - (hl.M(20.0f) / 2.0f));
        int i2 = (int) z5;
        this.u.setBounds(i2, centerY2, hl.M(20.0f) + i2, hl.M(20.0f) + centerY2);
        this.u.setAlpha(this.m ? 128 : lq7.d4);
        this.u.draw(canvas);
        z5 += M4;
        this.h.p = Math.max(1.0f, (rectF.width() - hl.M(15.0f)) - M4);
        this.h.f(canvas, z5, rectF.centerY(), this.m ? 0.5f : 1.0f);
        canvas.restore();
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl2 = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(this.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (this.j == null) {
        }
        canvas.restore();
        return z4;
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / hl.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return se4.A(1.0f, this.w, 0.04f, 0.96f);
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
                ofFloat.addUpdateListener(new g0(this, (byte) 16));
                this.x.addListener(new h0(this, (byte) 22));
                b00.o(2.0f, this.x);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
    }
}
