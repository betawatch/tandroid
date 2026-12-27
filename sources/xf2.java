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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xf2 {
    public final vf2 a;
    public boolean b;
    public vmd c;
    public vmd d;
    public o71 e;
    public o71 f;
    public StaticLayout g;
    public StaticLayout h;
    public kj6 i;
    public oj6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public nr9 t;
    public boolean u;
    public boolean v;

    public xf2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        of2 of2Var;
        vf2 vf2Var = this.a;
        cg2 cg2Var = vf2Var.Hb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new o71(vf2Var);
        }
        if (this.f == null) {
            o71 o71Var = new o71(vf2Var);
            this.f = o71Var;
            o71Var.f = new df2(vf2Var, b);
        }
        float backgroundDrawableRight = ((vf2Var.getBackgroundDrawableRight() + (cg2Var != null ? cg2Var.i0 : 0.0f)) - an.M(10 + ((!vf2Var.W5.a4() || vf2Var.I6 || vf2Var.M) ? 0 : 6))) - vf2Var.getExtraTextX();
        ch7 ch7Var = vf2Var.N;
        if (ch7Var == null || ch7Var.i) {
            if (vf2Var.W5.a4()) {
                i = vf2Var.getExtraTextX() + an.M(12.0f) + vf2Var.V6;
                if (vf2Var.W5.D == 19) {
                    i -= Math.max(0, (an.M(14.0f) + (Math.max(vf2Var.f8, vf2Var.h8) + i)) - an.q.x);
                }
            } else {
                boolean z = vf2Var.I6;
                int i2 = vf2Var.V6;
                if (z) {
                    M = an.M(12.0f) + i2;
                    extraTextX = vf2Var.getExtraTextX();
                } else {
                    M = an.M(vf2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = vf2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) vf2Var.y3;
        }
        int M2 = ((int) (i + cg2Var.h0)) - an.M(1.33f);
        int i3 = vf2Var.u0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int T1 = (int) vf2Var.T1(motionEvent);
        int M3 = (int) (an.M(10.0f) + M2 + this.c.c + an.M(4.0f));
        int M4 = an.M(4.33f) + i3;
        RectF rectF = an.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + an.M(4.0f), an.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), vf2Var.T1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !vf2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), vf2Var.T1(motionEvent));
        if (((z2 && !vf2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                kj6 kj6Var = new kj6(vf2Var);
                this.i = kj6Var;
                kj6Var.d = new df2(vf2Var, (byte) 0);
            }
            int M5 = (an.M(10.0f) + M2) - this.o;
            int M6 = an.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || T1 < M6 || x > M5 + i4 || T1 > this.g.getHeight() + M6) {
                    vf2Var.v3(1);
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
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, cbe.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof abe) || abe.h) && !an.E1())) {
                                int action = motionEvent.getAction();
                                oj6 oj6Var = this.j;
                                if (action == 0) {
                                    if (oj6Var == null || oj6Var.i != characterStyleArr[0]) {
                                        this.i.l(oj6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        bqd bqdVar = vf2Var.pc;
                                        float f4 = i5;
                                        float[] fArr = vf2.Ee;
                                        oj6 oj6Var2 = new oj6(characterStyle, bqdVar, f3, f4, 0);
                                        this.j = oj6Var2;
                                        nr9 nr9Var = this.t;
                                        if (nr9Var != null) {
                                            oj6Var2.d(fqd.q1(0.1f, nr9Var.h()));
                                        }
                                        try {
                                            dj6 b2 = this.j.b();
                                            int[] d2 = vf2.d2(spannable, this.j.i);
                                            b2.d(this.g, d2[0], 0.0f);
                                            this.g.getSelectionPath(d2[0], d2[1], b2);
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    vf2Var.invalidate();
                                } else if (oj6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = oj6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        vf2Var.rb.K(vf2Var, characterStyle3, false);
                                        vf2Var.v3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        lk4.g(e2, true);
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
                of2 of2Var2 = vf2Var.rb;
                if (of2Var2 != null) {
                    of2Var2.m0(vf2Var, (int) ((this.d.c / 2.0f) + an.M(4.0f) + M3), M4);
                }
            } else if (this.v && !cg2Var.c3 && (of2Var = vf2Var.rb) != null) {
                of2Var.K0(vf2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            kj6 kj6Var2 = this.i;
            if (kj6Var2 != null) {
                kj6Var2.e(true);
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
        vf2 vf2Var = this.a;
        cg2 cg2Var = vf2Var.Hb;
        zg7 zg7Var = vf2Var.O;
        if (zg7Var == null || zg7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (cg2Var.U2) {
                f = an.V1(1.0f - f, f, cg2Var.N1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((vf2Var.getBackgroundDrawableRight() + (cg2Var != null ? cg2Var.i0 : 0.0f)) - an.M(10 + ((!vf2Var.W5.a4() || vf2Var.I6 || vf2Var.M) ? 0 : 6))) - vf2Var.getExtraTextX();
            ch7 ch7Var = vf2Var.N;
            if (ch7Var != null && !ch7Var.i) {
                i = (int) vf2Var.y3;
            } else if (vf2Var.W5.a4()) {
                i = vf2Var.getExtraTextX() + an.M(12.0f) + vf2Var.V6;
                if (vf2Var.W5.D == 19) {
                    i -= Math.max(0, (an.M(14.0f) + (Math.max(vf2Var.f8, vf2Var.h8) + i)) - an.q.x);
                }
            } else {
                boolean z = vf2Var.I6;
                int i2 = vf2Var.V6;
                if (z) {
                    M = an.M(12.0f) + i2;
                    extraTextX = vf2Var.getExtraTextX();
                } else {
                    M = an.M(vf2Var.M ? 12.0f : 18.0f) + i2;
                    extraTextX = vf2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + cg2Var.h0)) - an.M(1.33f);
            int i3 = vf2Var.u0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (cg2Var.a3) {
                i5 = an.Y1(cg2Var.N1, cg2Var.W2, i5);
            }
            if (this.n && vf2Var.getPrimaryMessageObject() != null) {
                boolean z2 = vf2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = cg2Var.c3;
            nr9 nr9Var = this.t;
            if (nr9Var == null) {
                nr9Var = new nr9(vf2Var);
                this.t = nr9Var;
            }
            int n = nr9Var.n(vf2Var.pc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            o71 o71Var = this.f;
            float a = o71Var != null ? o71Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            vmd vmdVar = this.c;
            if (vmdVar != null) {
                vmdVar.c(an.M(10.0f), an.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (an.M(10.0f) + this.c.c + an.M(4.0f)), an.M(4.33f), an.M(10.0f) + r1 + this.d.c, an.M(21.66f));
                    o71 o71Var2 = this.e;
                    float a2 = o71Var2 != null ? o71Var2.a(0.1f) : 1.0f;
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
        vf2 vf2Var = this.a;
        cg2 cg2Var = vf2Var.Hb;
        zg7 zg7Var = vf2Var.O;
        if (zg7Var == null || zg7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (cg2Var.U2) {
                f5 = an.V1(1.0f - f5, f5, cg2Var.N1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((vf2Var.getBackgroundDrawableRight() + (cg2Var != null ? cg2Var.i0 : 0.0f)) - an.M(10 + ((!vf2Var.W5.a4() || vf2Var.I6 || vf2Var.M) ? 0 : 6))) - vf2Var.getExtraTextX();
            ch7 ch7Var = vf2Var.N;
            if (ch7Var == null || ch7Var.i) {
                if (vf2Var.W5.a4()) {
                    i = vf2Var.getExtraTextX() + an.M(12.0f) + vf2Var.V6;
                    if (vf2Var.W5.D == 19) {
                        i -= Math.max(0, (an.M(14.0f) + (Math.max(vf2Var.f8, vf2Var.h8) + i)) - an.q.x);
                    }
                } else {
                    boolean z = vf2Var.I6;
                    int i5 = vf2Var.V6;
                    if (z) {
                        M = an.M(12.0f) + i5;
                        extraTextX = vf2Var.getExtraTextX();
                    } else {
                        M = an.M(vf2Var.M ? 12.0f : 18.0f) + i5;
                        extraTextX = vf2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) vf2Var.y3;
            }
            int M2 = ((int) (i + cg2Var.h0)) - an.M(1.33f);
            int i6 = vf2Var.u0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (cg2Var.a3) {
                i8 = an.Y1(cg2Var.N1, cg2Var.W2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (vf2Var.getPrimaryMessageObject() != null && vf2Var.getPrimaryMessageObject().k3)) ? 1.0f : 0.0f;
            if (cg2Var.c3) {
                f8 = an.V1(1.0f - f8, f8, cg2Var.N1);
            }
            float f9 = f8;
            nr9 nr9Var = this.t;
            if (nr9Var == null) {
                nr9Var = new nr9(vf2Var);
                this.t = nr9Var;
            }
            int n = nr9Var.n(vf2Var.pc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = an.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            o71 o71Var = this.f;
            float a = o71Var != null ? o71Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, q28.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(an.M(10.0f) - this.o, an.M(22.0f));
                fqd.T2.linkColor = i2;
                kj6 kj6Var = this.i;
                if (kj6Var != null && kj6Var.g(canvas2)) {
                    vf2Var.z2();
                }
                if (vf2Var.W5.a4()) {
                    fqd.T2.setColor(fqd.u0(fqd.Qc, vf2Var.pc));
                } else {
                    fqd.T2.setColor(fqd.u0(fqd.Pc, vf2Var.pc));
                }
                int alpha = fqd.T2.getAlpha();
                fqd.T2.setAlpha((int) (alpha * f6));
                of2 of2Var = vf2Var.rb;
                if (of2Var != null && of2Var.l2() != null && vf2Var.getDelegate().l2().y(vf2Var.W5)) {
                    iod l2 = vf2Var.rb.l2();
                    boolean a4 = vf2Var.W5.a4();
                    StaticLayout staticLayout = this.g;
                    Paint paint = l2.p;
                    if (l2.s0) {
                        Paint paint2 = l2.o;
                        if (a4) {
                            int i10 = fqd.Gc;
                            paint2.setColor(l2.s(i10));
                            paint.setColor(l2.s(i10));
                        } else {
                            int i11 = fqd.fg;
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
                        fqd.T2.setAlpha(i4);
                        rectF.set(an.M(10.0f), an.M(6.33f) + an.M(22.0f) + this.p, i3 - an.M(10.0f), dd9.v(6.33f, an.M(22.0f) + this.p, 1));
                        fqd.W2.setColor(i2);
                        fqd.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, fqd.W2);
                        canvas2.save();
                        canvas2.translate(an.M(10.0f) - this.q, an.M(12.66f) + an.M(22.0f) + this.p);
                        fqd.W2.setColor(i2);
                        fqd.W2.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (vf2Var.S1 == null) {
                            vf2Var.S1 = new s63((byte) 13);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = an.M(an.M(12.66f) + (an.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, cz6.z(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            vf2Var.S1.l(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - an.M(60.0f), f14, i3 - an.M(32.0f), f12);
                            vf2Var.S1.l(canvas2, rectF, 2, f13);
                            rectF.set(i3 - an.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, vf2Var.S1.s(f13, 2));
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
                fqd.T2.setAlpha(i4);
                rectF.set(an.M(10.0f), an.M(6.33f) + an.M(22.0f) + this.p, i3 - an.M(10.0f), dd9.v(6.33f, an.M(22.0f) + this.p, 1));
                fqd.W2.setColor(i2);
                fqd.W2.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, fqd.W2);
                canvas2.save();
                canvas2.translate(an.M(10.0f) - this.q, an.M(12.66f) + an.M(22.0f) + this.p);
                fqd.W2.setColor(i2);
                fqd.W2.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (vf2Var.S1 == null) {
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
                    Drawable mutate = vf2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                canvas2.rotate(an.Y1(f, 0, q28.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
