// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yf2 {
    public final wf2 a;
    public boolean b;
    public eod c;
    public eod d;
    public p71 e;
    public p71 f;
    public StaticLayout g;
    public StaticLayout h;
    public mj6 i;
    public qj6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ms9 t;
    public boolean u;
    public boolean v;

    public yf2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        pf2 pf2Var;
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new p71(wf2Var);
        }
        if (this.f == null) {
            p71 p71Var = new p71(wf2Var);
            this.f = p71Var;
            p71Var.f = new ef2(wf2Var, b);
        }
        float backgroundDrawableRight = ((wf2Var.getBackgroundDrawableRight() + (dg2Var != null ? dg2Var.i0 : 0.0f)) - an.M(10 + ((!wf2Var.W5.a4() || wf2Var.I6 || wf2Var.M) ? 0 : 6))) - wf2Var.getExtraTextX();
        qh7 qh7Var = wf2Var.N;
        if (qh7Var == null || qh7Var.i) {
            if (wf2Var.W5.a4()) {
                i = wf2Var.getExtraTextX() + an.M(12.0f) + wf2Var.V6;
                if (wf2Var.W5.D == 19) {
                    i -= Math.max(0, (an.M(14.0f) + (Math.max(wf2Var.f8, wf2Var.h8) + i)) - an.q.x);
                }
            } else {
                boolean z = wf2Var.I6;
                int i2 = wf2Var.V6;
                if (z) {
                    M = an.M(12.0f) + i2;
                    extraTextX = wf2Var.getExtraTextX();
                } else {
                    M = an.M(wf2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = wf2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) wf2Var.y3;
        }
        int M2 = ((int) (i + dg2Var.h0)) - an.M(1.33f);
        int i3 = wf2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int T1 = (int) wf2Var.T1(motionEvent);
        int M3 = (int) (an.M(10.0f) + M2 + this.c.c + an.M(4.0f));
        int M4 = an.M(4.33f) + i3;
        RectF rectF = an.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + an.M(4.0f), an.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), wf2Var.T1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !wf2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), wf2Var.T1(motionEvent));
        if (((z2 && !wf2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                mj6 mj6Var = new mj6(wf2Var);
                this.i = mj6Var;
                mj6Var.d = new ef2(wf2Var, (byte) 0);
            }
            int M5 = (an.M(10.0f) + M2) - this.o;
            int M6 = an.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || T1 < M6 || x > M5 + i4 || T1 > this.g.getHeight() + M6) {
                    wf2Var.v3(1);
                } else {
                    try {
                        int i5 = T1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, oce.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof mce) || mce.h) && !an.E1())) {
                                int action = motionEvent.getAction();
                                qj6 qj6Var = this.j;
                                if (action == 0) {
                                    if (qj6Var == null || qj6Var.i != characterStyleArr[0]) {
                                        this.i.l(qj6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        krd krdVar = wf2Var.pc;
                                        float f4 = i5;
                                        float[] fArr = wf2.Ee;
                                        qj6 qj6Var2 = new qj6(characterStyle, krdVar, f3, f4, 0);
                                        this.j = qj6Var2;
                                        ms9 ms9Var = this.t;
                                        if (ms9Var != null) {
                                            qj6Var2.d(ord.q1(0.1f, ms9Var.h()));
                                        }
                                        try {
                                            fj6 b2 = this.j.b();
                                            int[] d2 = wf2.d2(spannable, this.j.i);
                                            b2.d(this.g, d2[0], 0.0f);
                                            this.g.getSelectionPath(d2[0], d2[1], b2);
                                        } catch (Exception e) {
                                            mk4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    wf2Var.invalidate();
                                } else if (qj6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = qj6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        wf2Var.rb.K(wf2Var, characterStyle3, false);
                                        wf2Var.v3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
            }
        }
        boolean z3 = this.n && z2;
        if (motionEvent.getAction() == 0) {
            this.u = contains;
            this.v = z3;
        } else if (motionEvent.getAction() == 2) {
            this.u = contains;
            this.v = z3;
        } else if (motionEvent.getAction() == 1) {
            if (this.u) {
                pf2 pf2Var2 = wf2Var.rb;
                if (pf2Var2 != null) {
                    pf2Var2.n0(wf2Var, (int) ((this.d.c / 2.0f) + an.M(4.0f) + M3), M4);
                }
            } else if (this.v && !dg2Var.c3 && (pf2Var = wf2Var.rb) != null) {
                pf2Var.L0(wf2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            mj6 mj6Var2 = this.i;
            if (mj6Var2 != null) {
                mj6Var2.e(true);
            }
            this.j = null;
        }
        this.e.c(this.u);
        this.f.c(this.v);
        return this.u || this.v || this.j != null;
    }

    public final void b(Canvas canvas) {
        int M;
        int extraTextX;
        int i;
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        nh7 nh7Var = wf2Var.O;
        if (nh7Var == null || nh7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (dg2Var.U2) {
                f = an.V1(1.0f - f, f, dg2Var.N1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((wf2Var.getBackgroundDrawableRight() + (dg2Var != null ? dg2Var.i0 : 0.0f)) - an.M(10 + ((!wf2Var.W5.a4() || wf2Var.I6 || wf2Var.M) ? 0 : 6))) - wf2Var.getExtraTextX();
            qh7 qh7Var = wf2Var.N;
            if (qh7Var != null && !qh7Var.i) {
                i = (int) wf2Var.y3;
            } else if (wf2Var.W5.a4()) {
                i = wf2Var.getExtraTextX() + an.M(12.0f) + wf2Var.V6;
                if (wf2Var.W5.D == 19) {
                    i -= Math.max(0, (an.M(14.0f) + (Math.max(wf2Var.f8, wf2Var.h8) + i)) - an.q.x);
                }
            } else {
                boolean z = wf2Var.I6;
                int i2 = wf2Var.V6;
                if (z) {
                    M = an.M(12.0f) + i2;
                    extraTextX = wf2Var.getExtraTextX();
                } else {
                    M = an.M(wf2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = wf2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + dg2Var.h0)) - an.M(1.33f);
            int i3 = wf2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (dg2Var.a3) {
                i5 = an.Y1(dg2Var.N1, dg2Var.W2, i5);
            }
            if (this.n && wf2Var.getPrimaryMessageObject() != null) {
                boolean z2 = wf2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = dg2Var.c3;
            ms9 ms9Var = this.t;
            if (ms9Var == null) {
                ms9Var = new ms9(wf2Var);
                this.t = ms9Var;
            }
            int n = ms9Var.n(wf2Var.pc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            p71 p71Var = this.f;
            float a = p71Var != null ? p71Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            eod eodVar = this.c;
            if (eodVar != null) {
                eodVar.c(an.M(10.0f), an.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (an.M(10.0f) + this.c.c + an.M(4.0f)), an.M(4.33f), an.M(10.0f) + r1 + this.d.c, an.M(21.66f));
                    p71 p71Var2 = this.e;
                    float a2 = p71Var2 != null ? p71Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, an.M(17.0f), an.M(17.0f), this.t.g);
                    this.d.c(an.M(5.0f) + r1, an.M(12.0f), f2, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas) {
        int M;
        int extraTextX;
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        RectF rectF;
        float f3;
        int i4;
        float f4;
        Canvas canvas2 = canvas;
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        nh7 nh7Var = wf2Var.O;
        if (nh7Var == null || nh7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (dg2Var.U2) {
                f5 = an.V1(1.0f - f5, f5, dg2Var.N1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((wf2Var.getBackgroundDrawableRight() + (dg2Var != null ? dg2Var.i0 : 0.0f)) - an.M(10 + ((!wf2Var.W5.a4() || wf2Var.I6 || wf2Var.M) ? 0 : 6))) - wf2Var.getExtraTextX();
            qh7 qh7Var = wf2Var.N;
            if (qh7Var == null || qh7Var.i) {
                if (wf2Var.W5.a4()) {
                    i = wf2Var.getExtraTextX() + an.M(12.0f) + wf2Var.V6;
                    if (wf2Var.W5.D == 19) {
                        i -= Math.max(0, (an.M(14.0f) + (Math.max(wf2Var.f8, wf2Var.h8) + i)) - an.q.x);
                    }
                } else {
                    boolean z = wf2Var.I6;
                    int i5 = wf2Var.V6;
                    if (z) {
                        M = an.M(12.0f) + i5;
                        extraTextX = wf2Var.getExtraTextX();
                    } else {
                        M = an.M(wf2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = wf2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) wf2Var.y3;
            }
            int M2 = ((int) (i + dg2Var.h0)) - an.M(1.33f);
            int i6 = wf2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (dg2Var.a3) {
                i8 = an.Y1(dg2Var.N1, dg2Var.W2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (wf2Var.getPrimaryMessageObject() != null && wf2Var.getPrimaryMessageObject().k3)) ? 1.0f : 0.0f;
            if (dg2Var.c3) {
                f8 = an.V1(1.0f - f8, f8, dg2Var.N1);
            }
            float f9 = f8;
            ms9 ms9Var = this.t;
            if (ms9Var == null) {
                ms9Var = new ms9(wf2Var);
                this.t = ms9Var;
            }
            int n = ms9Var.n(wf2Var.pc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = an.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            p71 p71Var = this.f;
            float a = p71Var != null ? p71Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, e38.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(an.M(10.0f) - this.o, an.M(22.0f));
                ord.T2.linkColor = i2;
                mj6 mj6Var = this.i;
                if (mj6Var != null && mj6Var.g(canvas2)) {
                    wf2Var.z2();
                }
                if (wf2Var.W5.a4()) {
                    ord.T2.setColor(ord.u0(ord.Qc, wf2Var.pc));
                } else {
                    ord.T2.setColor(ord.u0(ord.Pc, wf2Var.pc));
                }
                int alpha = ord.T2.getAlpha();
                ord.T2.setAlpha((int) (alpha * f6));
                pf2 pf2Var = wf2Var.rb;
                if (pf2Var != null && pf2Var.l2() != null && wf2Var.getDelegate().l2().y(wf2Var.W5)) {
                    rpd l2 = wf2Var.rb.l2();
                    boolean a4 = wf2Var.W5.a4();
                    StaticLayout staticLayout = this.g;
                    Paint paint = l2.p;
                    if (l2.s0) {
                        Paint paint2 = l2.o;
                        if (a4) {
                            int i10 = ord.Gc;
                            paint2.setColor(l2.s(i10));
                            paint.setColor(l2.s(i10));
                        } else {
                            int i11 = ord.fg;
                            paint2.setColor(l2.s(i11));
                            paint.setColor(l2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        l2.g(canvas, staticLayout, l2.u, l2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        ord.T2.setAlpha(i4);
                        rectF.set(an.M(10.0f), an.M(6.33f) + an.M(22.0f) + this.p, i3 - an.M(10.0f), de9.v(6.33f, an.M(22.0f) + this.p, 1));
                        ord.W2.setColor(i2);
                        ord.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, ord.W2);
                        canvas2.save();
                        canvas2.translate(an.M(10.0f) - this.q, an.M(12.66f) + an.M(22.0f) + this.p);
                        ord.W2.setColor(i2);
                        ord.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (wf2Var.S1 == null) {
                            wf2Var.S1 = new t63((byte) 13);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = an.M(an.M(12.66f) + (an.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, qz6.z(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            wf2Var.S1.l(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - an.M(60.0f), f14, i3 - an.M(32.0f), f12);
                            wf2Var.S1.l(canvas2, rectF, 2, f13);
                            rectF.set(i3 - an.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, wf2Var.S1.s(f13, 2));
                            canvas2.restore();
                            canvas2.restore();
                        }
                    }
                }
                f = f9;
                f2 = f6;
                i3 = i7;
                i4 = alpha;
                f4 = f10;
                this.g.draw(canvas2);
                canvas2.restore();
                ord.T2.setAlpha(i4);
                rectF.set(an.M(10.0f), an.M(6.33f) + an.M(22.0f) + this.p, i3 - an.M(10.0f), de9.v(6.33f, an.M(22.0f) + this.p, 1));
                ord.W2.setColor(i2);
                ord.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, ord.W2);
                canvas2.save();
                canvas2.translate(an.M(10.0f) - this.q, an.M(12.66f) + an.M(22.0f) + this.p);
                ord.W2.setColor(i2);
                ord.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (wf2Var.S1 == null) {
                }
                if (this.n) {
                }
            } else {
                i2 = n;
                f = f9;
                f2 = f6;
                i3 = i7;
            }
            if (this.n) {
                if (this.l == null) {
                    Drawable mutate = wf2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
                    this.l = mutate;
                    this.m = i2;
                    mutate.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                }
                if (i2 != this.m) {
                    Drawable drawable = this.l;
                    this.m = i2;
                    drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
                }
                canvas2.save();
                int M4 = an.M(16.0f);
                this.l.setBounds((i3 - M4) - an.M(7.0f), (i9 - M4) - an.M(5.0f), i3 - an.M(7.0f), i9 - an.M(5.0f));
                canvas2.rotate(an.Y1(f, 0, e38.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
