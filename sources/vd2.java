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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vd2 {
    public final td2 a;
    public boolean b;
    public ysb c;
    public ysb d;
    public e61 e;
    public e61 f;
    public StaticLayout g;
    public StaticLayout h;
    public ec6 i;
    public ic6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ui9 t;
    public boolean u;
    public boolean v;

    public vd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int M;
        int extraTextX;
        int i;
        nd2 nd2Var;
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        byte b = 0;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new e61(td2Var);
        }
        if (this.f == null) {
            e61 e61Var = new e61(td2Var);
            this.f = e61Var;
            e61Var.f = new dd2(td2Var, b);
        }
        float backgroundDrawableRight = ((td2Var.getBackgroundDrawableRight() + (ae2Var != null ? ae2Var.i0 : 0.0f)) - am.M(10 + ((!td2Var.S5.P3() || td2Var.E6 || td2Var.J) ? 0 : 6))) - td2Var.getExtraTextX();
        x97 x97Var = td2Var.K;
        if (x97Var == null || x97Var.i) {
            if (td2Var.S5.P3()) {
                i = td2Var.getExtraTextX() + am.M(12.0f) + td2Var.P6;
                if (td2Var.S5.D == 19) {
                    i -= Math.max(0, (am.M(14.0f) + (Math.max(td2Var.Z7, td2Var.b8) + i)) - am.q.x);
                }
            } else {
                boolean z = td2Var.E6;
                int i2 = td2Var.P6;
                if (z) {
                    M = am.M(12.0f) + i2;
                    extraTextX = td2Var.getExtraTextX();
                } else {
                    M = am.M(td2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = td2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
        } else {
            i = (int) td2Var.u3;
        }
        int M2 = ((int) (i + ae2Var.h0)) - am.M(1.33f);
        int i3 = td2Var.q0;
        float f = M2;
        int i4 = (int) (backgroundDrawableRight - f);
        int x = (int) motionEvent.getX();
        int R1 = (int) td2Var.R1(motionEvent);
        int M3 = (int) (am.M(10.0f) + M2 + this.c.c + am.M(4.0f));
        int M4 = am.M(4.33f) + i3;
        RectF rectF = am.P;
        float f2 = M3;
        rectF.set(f2, M4, this.d.c + f2 + am.M(4.0f), am.M(17.33f) + M4);
        boolean contains = rectF.contains(motionEvent.getX(), td2Var.R1(motionEvent));
        rectF.set(f, i3, M2 + i4, this.r + i3);
        boolean z2 = !contains && !td2Var.Sc && this.j == null && rectF.contains(motionEvent.getX(), td2Var.R1(motionEvent));
        if (((z2 && !td2Var.Sc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                ec6 ec6Var = new ec6(td2Var);
                this.i = ec6Var;
                ec6Var.d = new dd2(td2Var, (byte) 0);
            }
            int M5 = (am.M(10.0f) + M2) - this.o;
            int M6 = am.M(22.0f) + i3;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x < M5 || R1 < M6 || x > M5 + i4 || R1 > this.g.getHeight() + M6) {
                    td2Var.j3(1);
                } else {
                    try {
                        int i5 = R1 - M6;
                        int lineForVertical = this.g.getLineForVertical(i5);
                        float f3 = x - M5;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f3);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f3 && lineLeft + this.g.getLineWidth(lineForVertical) >= f3) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, jgc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof hgc) || hgc.h) && !am.D1())) {
                                int action = motionEvent.getAction();
                                ic6 ic6Var = this.j;
                                if (action == 0) {
                                    if (ic6Var == null || ic6Var.i != characterStyleArr[0]) {
                                        this.i.l(ic6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        ewb ewbVar = td2Var.fc;
                                        float f4 = i5;
                                        float[] fArr = td2.Vd;
                                        ic6 ic6Var2 = new ic6(characterStyle, ewbVar, f3, f4, 0);
                                        this.j = ic6Var2;
                                        ui9 ui9Var = this.t;
                                        if (ui9Var != null) {
                                            ic6Var2.d(jwb.r1(0.1f, ui9Var.h()));
                                        }
                                        try {
                                            xb6 b2 = this.j.b();
                                            int[] b22 = td2.b2(spannable, this.j.i);
                                            b2.d(this.g, b22[0], 0.0f);
                                            this.g.getSelectionPath(b22[0], b22[1], b2);
                                        } catch (Exception e) {
                                            lf4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z2 = false;
                                    }
                                    td2Var.invalidate();
                                } else if (ic6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = ic6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        td2Var.hb.L(td2Var, characterStyle3, false);
                                        td2Var.j3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        lf4.g(e2, true);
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
                nd2 nd2Var2 = td2Var.hb;
                if (nd2Var2 != null) {
                    nd2Var2.m0(td2Var, (int) ((this.d.c / 2.0f) + am.M(4.0f) + M3), M4);
                }
            } else if (this.v && !ae2Var.a3 && (nd2Var = td2Var.hb) != null) {
                nd2Var.K0(td2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            ec6 ec6Var2 = this.i;
            if (ec6Var2 != null) {
                ec6Var2.e(true);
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
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        u97 u97Var = td2Var.L;
        if (u97Var == null || u97Var.h) {
            float f = this.b ? 1.0f : 0.0f;
            if (ae2Var.S2) {
                f = am.U1(1.0f - f, f, ae2Var.L1);
            }
            float f2 = f * 1.0f;
            if (f2 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((td2Var.getBackgroundDrawableRight() + (ae2Var != null ? ae2Var.i0 : 0.0f)) - am.M(10 + ((!td2Var.S5.P3() || td2Var.E6 || td2Var.J) ? 0 : 6))) - td2Var.getExtraTextX();
            x97 x97Var = td2Var.K;
            if (x97Var != null && !x97Var.i) {
                i = (int) td2Var.u3;
            } else if (td2Var.S5.P3()) {
                i = td2Var.getExtraTextX() + am.M(12.0f) + td2Var.P6;
                if (td2Var.S5.D == 19) {
                    i -= Math.max(0, (am.M(14.0f) + (Math.max(td2Var.Z7, td2Var.b8) + i)) - am.q.x);
                }
            } else {
                boolean z = td2Var.E6;
                int i2 = td2Var.P6;
                if (z) {
                    M = am.M(12.0f) + i2;
                    extraTextX = td2Var.getExtraTextX();
                } else {
                    M = am.M(td2Var.J ? 12.0f : 18.0f) + i2;
                    extraTextX = td2Var.getExtraTextX();
                }
                i = M + extraTextX;
            }
            int M2 = ((int) (i + ae2Var.h0)) - am.M(1.33f);
            int i3 = td2Var.q0;
            float f3 = M2;
            int i4 = (int) (backgroundDrawableRight - f3);
            int i5 = this.r;
            if (ae2Var.Y2) {
                i5 = am.X1(ae2Var.L1, ae2Var.U2, i5);
            }
            if (this.n && td2Var.getPrimaryMessageObject() != null) {
                boolean z2 = td2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = ae2Var.a3;
            ui9 ui9Var = this.t;
            if (ui9Var == null) {
                ui9Var = new ui9(td2Var);
                this.t = ui9Var;
            }
            int n = ui9Var.n(td2Var.fc);
            canvas.save();
            canvas.translate(f3, i3);
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, i4, i5);
            e61 e61Var = this.f;
            float a = e61Var != null ? e61Var.a(0.01f) : 1.0f;
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f2, false, false);
            this.t.f(canvas, rectF, f2);
            ysb ysbVar = this.c;
            if (ysbVar != null) {
                ysbVar.c(am.M(10.0f), am.M(12.0f), f2, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (am.M(10.0f) + this.c.c + am.M(4.0f)), am.M(4.33f), am.M(10.0f) + r1 + this.d.c, am.M(21.66f));
                    e61 e61Var2 = this.e;
                    float a2 = e61Var2 != null ? e61Var2.a(0.1f) : 1.0f;
                    canvas.save();
                    canvas.scale(a2, a2, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, am.M(17.0f), am.M(17.0f), this.t.g);
                    this.d.c(am.M(5.0f) + r1, am.M(12.0f), f2, n, canvas);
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
        td2 td2Var = this.a;
        ae2 ae2Var = td2Var.xb;
        u97 u97Var = td2Var.L;
        if (u97Var == null || u97Var.h) {
            float f5 = this.b ? 1.0f : 0.0f;
            if (ae2Var.S2) {
                f5 = am.U1(1.0f - f5, f5, ae2Var.L1);
            }
            float f6 = 1.0f * f5;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = ((td2Var.getBackgroundDrawableRight() + (ae2Var != null ? ae2Var.i0 : 0.0f)) - am.M(10 + ((!td2Var.S5.P3() || td2Var.E6 || td2Var.J) ? 0 : 6))) - td2Var.getExtraTextX();
            x97 x97Var = td2Var.K;
            if (x97Var == null || x97Var.i) {
                if (td2Var.S5.P3()) {
                    i = td2Var.getExtraTextX() + am.M(12.0f) + td2Var.P6;
                    if (td2Var.S5.D == 19) {
                        i -= Math.max(0, (am.M(14.0f) + (Math.max(td2Var.Z7, td2Var.b8) + i)) - am.q.x);
                    }
                } else {
                    boolean z = td2Var.E6;
                    int i5 = td2Var.P6;
                    if (z) {
                        M = am.M(12.0f) + i5;
                        extraTextX = td2Var.getExtraTextX();
                    } else {
                        M = am.M(td2Var.J ? 12.0f : 18.0f) + i5;
                        extraTextX = td2Var.getExtraTextX();
                    }
                    i = M + extraTextX;
                }
            } else {
                i = (int) td2Var.u3;
            }
            int M2 = ((int) (i + ae2Var.h0)) - am.M(1.33f);
            int i6 = td2Var.q0;
            float f7 = M2;
            int i7 = (int) (backgroundDrawableRight - f7);
            int i8 = this.r;
            if (ae2Var.Y2) {
                i8 = am.X1(ae2Var.L1, ae2Var.U2, i8);
            }
            int i9 = i8;
            float f8 = (!this.n || (td2Var.getPrimaryMessageObject() != null && td2Var.getPrimaryMessageObject().c3)) ? 1.0f : 0.0f;
            if (ae2Var.a3) {
                f8 = am.U1(1.0f - f8, f8, ae2Var.L1);
            }
            float f9 = f8;
            ui9 ui9Var = this.t;
            if (ui9Var == null) {
                ui9Var = new ui9(td2Var);
                this.t = ui9Var;
            }
            int n = ui9Var.n(td2Var.fc);
            canvas2.save();
            canvas2.translate(f7, i6);
            RectF rectF2 = am.P;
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
                    canvas2.saveLayerAlpha(0.0f, 0.0f, f10, i9 - 1, ru7.d4, 31);
                } else {
                    i2 = n;
                    rectF = rectF2;
                    f3 = f11;
                }
                canvas2.save();
                canvas2.translate(am.M(10.0f) - this.o, am.M(22.0f));
                jwb.Z2.linkColor = i2;
                ec6 ec6Var = this.i;
                if (ec6Var != null && ec6Var.g(canvas2)) {
                    td2Var.t2();
                }
                if (td2Var.S5.P3()) {
                    jwb.Z2.setColor(jwb.w0(jwb.Wc, td2Var.fc));
                } else {
                    jwb.Z2.setColor(jwb.w0(jwb.Vc, td2Var.fc));
                }
                int alpha = jwb.Z2.getAlpha();
                jwb.Z2.setAlpha((int) (alpha * f6));
                nd2 nd2Var = td2Var.hb;
                if (nd2Var != null && nd2Var.l2() != null && td2Var.getDelegate().l2().y(td2Var.S5)) {
                    mub l2 = td2Var.hb.l2();
                    boolean P3 = td2Var.S5.P3();
                    StaticLayout staticLayout = this.g;
                    Paint paint = l2.p;
                    if (l2.s0) {
                        Paint paint2 = l2.o;
                        if (P3) {
                            int i10 = jwb.Mc;
                            paint2.setColor(l2.s(i10));
                            paint.setColor(l2.s(i10));
                        } else {
                            int i11 = jwb.lg;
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
                        jwb.Z2.setAlpha(i4);
                        rectF.set(am.M(10.0f), am.M(6.33f) + am.M(22.0f) + this.p, i3 - am.M(10.0f), gp9.w(6.33f, am.M(22.0f) + this.p, 1));
                        jwb.c3.setColor(i2);
                        jwb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                        canvas2.drawRect(rectF, jwb.c3);
                        canvas2.save();
                        canvas2.translate(am.M(10.0f) - this.q, am.M(12.66f) + am.M(22.0f) + this.p);
                        jwb.c3.setColor(i2);
                        jwb.c3.setAlpha((int) (r2.getAlpha() * f2));
                        this.h.draw(canvas2);
                        canvas2.restore();
                        if (td2Var.O1 == null) {
                            td2Var.O1 = new wo3((byte) 8);
                        }
                        if (this.n) {
                            canvas2.save();
                            int M3 = am.M(am.M(12.66f) + (am.M(22.0f) + this.p) < i9 ? 20.0f : 24.0f);
                            float f12 = f3;
                            rectF.set(0.0f, xz6.x(6.66f, i9, M3), f4, f12);
                            float f13 = (1.0f - f) * f2;
                            td2Var.O1.r(canvas2, rectF, 3, f13);
                            float f14 = i9 - M3;
                            rectF.set(i3 - am.M(60.0f), f14, i3 - am.M(32.0f), f12);
                            td2Var.O1.r(canvas2, rectF, 2, f13);
                            rectF.set(i3 - am.M(32.0f), f14, f4, f12);
                            canvas2.drawRect(rectF, td2Var.O1.w(f13, 2));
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
                jwb.Z2.setAlpha(i4);
                rectF.set(am.M(10.0f), am.M(6.33f) + am.M(22.0f) + this.p, i3 - am.M(10.0f), gp9.w(6.33f, am.M(22.0f) + this.p, 1));
                jwb.c3.setColor(i2);
                jwb.c3.setAlpha((int) (r2.getAlpha() * 0.5f * f2));
                canvas2.drawRect(rectF, jwb.c3);
                canvas2.save();
                canvas2.translate(am.M(10.0f) - this.q, am.M(12.66f) + am.M(22.0f) + this.p);
                jwb.c3.setColor(i2);
                jwb.c3.setAlpha((int) (r2.getAlpha() * f2));
                this.h.draw(canvas2);
                canvas2.restore();
                if (td2Var.O1 == null) {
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
                    Drawable mutate = td2Var.getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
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
                int M4 = am.M(16.0f);
                this.l.setBounds((i3 - M4) - am.M(7.0f), (i9 - M4) - am.M(5.0f), i3 - am.M(7.0f), i9 - am.M(5.0f));
                canvas2.rotate(am.X1(f, 0, ru7.J2), this.l.getBounds().centerX(), this.l.getBounds().centerY());
                this.l.setAlpha((int) (f2 * 255.0f));
                this.l.draw(canvas2);
                canvas2.restore();
            }
            canvas2.restore();
        }
    }
}
