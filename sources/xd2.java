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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xd2 {
    public final vd2 a;
    public boolean b;
    public dtb c;
    public dtb d;
    public e61 e;
    public e61 f;
    public StaticLayout g;
    public StaticLayout h;
    public fc6 i;
    public jc6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public dj9 t;
    public boolean u;
    public boolean v;

    public xd2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        pd2 pd2Var;
        vd2 vd2Var = this.a;
        ce2 ce2Var = vd2Var.xb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new e61(vd2Var);
        }
        if (this.f == null) {
            e61 e61Var = new e61(vd2Var);
            this.f = e61Var;
            e61Var.f = new fd2(vd2Var, b);
        }
        float backgroundDrawableRight = ((vd2Var.getBackgroundDrawableRight() + (ce2Var != null ? ce2Var.i0 : 0.0f)) - bm.M(10 + ((!vd2Var.S5.P3() || vd2Var.E6 || vd2Var.J) ? 0 : 6))) - vd2Var.getExtraTextX();
        ka7 ka7Var = vd2Var.K;
        if (ka7Var == null || ka7Var.i) {
            if (vd2Var.S5.P3()) {
                i = vd2Var.getExtraTextX() + bm.M(12.0f) + vd2Var.P6;
                if (vd2Var.S5.D == 19) {
                    i -= Math.max(0, (bm.M(14.0f) + (Math.max(vd2Var.Z7, vd2Var.b8) + i)) - bm.q.x);
                }
            } else {
                boolean z = vd2Var.E6;
                int i2 = vd2Var.P6;
                if (z) {
                    M = bm.M(12.0f) + i2;
                    extraTextX = vd2Var.getExtraTextX();
                } else {
                    M = bm.M(vd2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = vd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) vd2Var.u3;
        }
        int M2 = ((int) (i + ce2Var.h0)) - bm.M(1.33f);
        int i3 = vd2Var.q0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int O1 = (int) vd2Var.O1(motionEvent);
        int M3 = (int) (bm.M(10.0f) + M2 + this.c.c + bm.M(4.0f));
        int M4 = bm.M(4.33f) + i3;
        RectF rectF = bm.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + bm.M(4.0f), bm.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), vd2Var.O1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !vd2Var.Pc && this.j == null && rectF.contains(motionEvent.getX(), vd2Var.O1(motionEvent));
        if (((z2 && !vd2Var.Pc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                fc6 fc6Var = new fc6(vd2Var);
                this.i = fc6Var;
                fc6Var.d = new fd2(vd2Var, (byte) 0);
            }
            int M5 = (bm.M(10.0f) + M2) - this.o;
            int M6 = bm.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || O1 < M6 || x > M5 + i4 || O1 > this.g.getHeight() + M6) {
                    vd2Var.f3(1);
                } else {
                    try {
                        int i5 = O1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, vgc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof tgc) || tgc.h) && !bm.D1())) {
                                int action = motionEvent.getAction();
                                jc6 jc6Var = this.j;
                                if (action == 0) {
                                    if (jc6Var == null || jc6Var.i != characterStyleArr[0]) {
                                        this.i.l(jc6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        iwb iwbVar = vd2Var.fc;
                                        float f4 = i5;
                                        float[] fArr = vd2.Kd;
                                        jc6 jc6Var2 = new jc6(characterStyle, iwbVar, f3, f4, 0);
                                        this.j = jc6Var2;
                                        dj9 dj9Var = this.t;
                                        if (dj9Var != null) {
                                            jc6Var2.d(nwb.r1(0.1f, dj9Var.h()));
                                        }
                                        try {
                                            yb6 b2 = this.j.b();
                                            int[] Y1 = vd2.Y1(spannable, this.j.i);
                                            b2.d(this.g, Y1[0], 0.0f);
                                            this.g.getSelectionPath(Y1[0], Y1[1], b2);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    vd2Var.invalidate();
                                } else if (jc6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = jc6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        vd2Var.hb.L(vd2Var, characterStyle3, false);
                                        vd2Var.f3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        mf4.g(e2, true);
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
                pd2 pd2Var2 = vd2Var.hb;
                if (pd2Var2 != null) {
                    pd2Var2.n0(vd2Var, (int) ((this.d.c / 2.0f) + bm.M(4.0f) + M3), M4);
                }
            } else if (this.v && !ce2Var.a3 && (pd2Var = vd2Var.hb) != null) {
                pd2Var.K0(vd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            fc6 fc6Var2 = this.i;
            if (fc6Var2 != null) {
                fc6Var2.e(true);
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
        vd2 vd2Var = this.a;
        ce2 ce2Var = vd2Var.xb;
        ha7 ha7Var = vd2Var.L;
        if (ha7Var == null || ha7Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (ce2Var.S2) {
                f = bm.U1(1.0f - f, f, ce2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((vd2Var.getBackgroundDrawableRight() + (ce2Var != null ? ce2Var.i0 : 0.0f)) - bm.M(10 + ((!vd2Var.S5.P3() || vd2Var.E6 || vd2Var.J) ? 0 : 6))) - vd2Var.getExtraTextX();
            ka7 ka7Var = vd2Var.K;
            if (ka7Var != null && !ka7Var.i) {
                i = (int) vd2Var.u3;
            } else if (vd2Var.S5.P3()) {
                i = vd2Var.getExtraTextX() + bm.M(12.0f) + vd2Var.P6;
                if (vd2Var.S5.D == 19) {
                    i -= Math.max(0, (bm.M(14.0f) + (Math.max(vd2Var.Z7, vd2Var.b8) + i)) - bm.q.x);
                }
            } else {
                boolean z = vd2Var.E6;
                int i2 = vd2Var.P6;
                if (z) {
                    M = bm.M(12.0f) + i2;
                    extraTextX = vd2Var.getExtraTextX();
                } else {
                    M = bm.M(vd2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = vd2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + ce2Var.h0)) - bm.M(1.33f);
            int i3 = vd2Var.q0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (ce2Var.Y2) {
                i5 = bm.X1(ce2Var.L1, ce2Var.U2, i5);
            }
            if (this.n && vd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = vd2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = ce2Var.a3;
            dj9 dj9Var = this.t;
            if (dj9Var == null) {
                dj9Var = new dj9(vd2Var);
                this.t = dj9Var;
            }
            int n = dj9Var.n(vd2Var.fc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            e61 e61Var = this.f;
            float a = e61Var != null ? e61Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            dtb dtbVar = this.c;
            if (dtbVar != null) {
                dtbVar.c(bm.M(10.0f), bm.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (bm.M(10.0f) + this.c.c + bm.M(4.0f)), bm.M(4.33f), bm.M(10.0f) + r1 + this.d.c, bm.M(21.66f));
                    e61 e61Var2 = this.e;
                    float a2 = e61Var2 != null ? e61Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, bm.M(17.0f), bm.M(17.0f), this.t.g);
                    this.d.c(bm.M(5.0f) + r1, bm.M(12.0f), f2, n, canvas);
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
        vd2 vd2Var = this.a;
        ce2 ce2Var = vd2Var.xb;
        ha7 ha7Var = vd2Var.L;
        if (ha7Var == null || ha7Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (ce2Var.S2) {
                f5 = bm.U1(1.0f - f5, f5, ce2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((vd2Var.getBackgroundDrawableRight() + (ce2Var != null ? ce2Var.i0 : 0.0f)) - bm.M(10 + ((!vd2Var.S5.P3() || vd2Var.E6 || vd2Var.J) ? 0 : 6))) - vd2Var.getExtraTextX();
            ka7 ka7Var = vd2Var.K;
            if (ka7Var == null || ka7Var.i) {
                if (vd2Var.S5.P3()) {
                    i = vd2Var.getExtraTextX() + bm.M(12.0f) + vd2Var.P6;
                    if (vd2Var.S5.D == 19) {
                        i -= Math.max(0, (bm.M(14.0f) + (Math.max(vd2Var.Z7, vd2Var.b8) + i)) - bm.q.x);
                    }
                } else {
                    boolean z = vd2Var.E6;
                    int i5 = vd2Var.P6;
                    if (z) {
                        M = bm.M(12.0f) + i5;
                        extraTextX = vd2Var.getExtraTextX();
                    } else {
                        M = bm.M(vd2Var.J ? 12.0f : 18.0f) + i5;
                        extraTextX = vd2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) vd2Var.u3;
            }
            int M2 = ((int) (i + ce2Var.h0)) - bm.M(1.33f);
            int i6 = vd2Var.q0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (ce2Var.Y2) {
                i8 = bm.X1(ce2Var.L1, ce2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (vd2Var.getPrimaryMessageObject() != null && vd2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (ce2Var.a3) {
                f8 = bm.U1(1.0f - f8, f8, ce2Var.L1);
            }
            float f9 = f8;
            dj9 dj9Var = this.t;
            if (dj9Var == null) {
                dj9Var = new dj9(vd2Var);
                this.t = dj9Var;
            }
            int n = dj9Var.n(vd2Var.fc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = bm.P;
            float f10 = i7;
            float f11 = i9;
            rectF2.set(0.0f, 0.0f, f10, f11);
            e61 e61Var = this.f;
            float a = e61Var != null ? e61Var.a(0.01f) : 1.0f;
            canvas2.scale(a, a, rectF2.centerX(), rectF2.centerY());
            if (this.g != null) {
                if (this.n) {
                    f3 = f11;
                    i2 = n;
                    rectF = rectF2;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, dv7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(bm.M(10.0f) - this.o, bm.M(22.0f));
                nwb.Z2.linkColor = i2;
                fc6 fc6Var = this.i;
                if (fc6Var != null && fc6Var.g(canvas2)) {
                    vd2Var.q2();
                }
                if (vd2Var.S5.P3()) {
                    nwb.Z2.setColor(nwb.w0(nwb.Wc, vd2Var.fc));
                } else {
                    nwb.Z2.setColor(nwb.w0(nwb.Vc, vd2Var.fc));
                }
                int alpha = nwb.Z2.getAlpha();
                nwb.Z2.setAlpha((int) (alpha * f6));
                pd2 pd2Var = vd2Var.hb;
                if (pd2Var != null && pd2Var.m2() != null && vd2Var.getDelegate().m2().y(vd2Var.S5)) {
                    qub m2 = vd2Var.hb.m2();
                    boolean P3 = vd2Var.S5.P3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = m2.p;
                    if (m2.s0) {
                        Paint paint2 = m2.o;
                        if (P3) {
                            int i10 = nwb.Mc;
                            paint2.setColor(m2.s(i10));
                            paint.setColor(m2.s(i10));
                        } else {
                            int i11 = nwb.lg;
                            paint2.setColor(m2.s(i11));
                            paint.setColor(m2.s(i11));
                        }
                        f = f9;
                        f2 = f6;
                        f4 = f10;
                        i3 = i7;
                        i4 = alpha;
                        m2.g(canvas, staticLayout, m2.u, m2.v, true, true, 0.0f);
                        canvas2 = canvas;
                        this.g.draw(canvas2);
                        canvas2.restore();
                        nwb.Z2.setAlpha(i4);
                        rectF.set(bm.M(10.0f), bm.M(6.33f) + bm.M(22.0f) + this.p, i3 - bm.M(10.0f), op9.w(6.33f, bm.M(22.0f) + this.p, 1));
                        nwb.c3.setColor(i2);
                        nwb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, nwb.c3);
                        canvas2.save();
                        canvas2.translate(bm.M(10.0f) - this.q, bm.M(12.66f) + bm.M(22.0f) + this.p);
                        nwb.c3.setColor(i2);
                        nwb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (vd2Var.O1 == null) {
                            vd2Var.O1 = new xo3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = bm.M(bm.M(12.66f) + (bm.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, j07.x(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            vd2Var.O1.r(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - bm.M(60.0f), f14, i3 - bm.M(32.0f), f12);
                            vd2Var.O1.r(canvas2, rectF, 2, f13);
                            rectF.set(i3 - bm.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, vd2Var.O1.w(f13, 2));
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
                nwb.Z2.setAlpha(i4);
                rectF.set(bm.M(10.0f), bm.M(6.33f) + bm.M(22.0f) + this.p, i3 - bm.M(10.0f), op9.w(6.33f, bm.M(22.0f) + this.p, 1));
                nwb.c3.setColor(i2);
                nwb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, nwb.c3);
                canvas2.save();
                canvas2.translate(bm.M(10.0f) - this.q, bm.M(12.66f) + bm.M(22.0f) + this.p);
                nwb.c3.setColor(i2);
                nwb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (vd2Var.O1 == null) {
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
                    Drawable mutate = vd2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = bm.M(16.0f);
                this.l.setBounds((i3 - M4) - bm.M(7.0f), (i9 - M4) - bm.M(5.0f), i3 - bm.M(7.0f), i9 - bm.M(5.0f));
                canvas2.rotate(bm.X1(f, 0, dv7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
