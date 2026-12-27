// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yf2 {
    public final vf2 a;
    public GradientDrawable b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public StaticLayout h;
    public StaticLayout i;
    public int j;
    public float k;
    public int l;
    public int m;
    public int n;
    public int o = 45;
    public LinearGradient p;
    public lu7 q;
    public int r;
    public un6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public o71 w;
    public f3a x;

    public yf2(vf2 vf2Var) {
        this.a = vf2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0a7e  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0ce9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0e43  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0e81  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0f1d  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0fe1  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0f87  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0fd3  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x1039  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x126c  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x130b  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x1310  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x1370  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x1459  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x1475  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x139c  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x130d  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0cda  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x0aa0  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x063d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, float f) {
        float f2;
        int M;
        int extraTextX;
        int i;
        int M2;
        int Y1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        nr9 nr9Var;
        byte b;
        boolean z;
        float f4;
        int i5;
        int i6;
        float f5;
        boolean z2;
        RectF rectF;
        int i7;
        byte b2;
        int i8;
        float f6;
        boolean z3;
        int i9;
        float f7;
        int i10;
        float f8;
        int i11;
        int i12;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        int i13;
        ImageReceiver imageReceiver;
        int i14;
        float f14;
        ImageReceiver imageReceiver2;
        cg2 cg2Var;
        int i15;
        RectF rectF2;
        int i16;
        jf2 jf2Var;
        float f15;
        float f16;
        byte b3;
        float f17;
        float f18;
        float f19;
        float f20;
        RectF rectF3;
        float f21;
        Drawable drawable;
        Drawable mutate;
        float f22;
        boolean z4;
        un6 un6Var;
        float f23;
        byte b4;
        int M4;
        Drawable g2;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        gz gzVar;
        hh7 hh7Var;
        nr9 nr9Var2;
        float f25;
        ImageReceiver imageReceiver3;
        int i18;
        float f26;
        int i19;
        float f27;
        float f28;
        float f29;
        float f30;
        int i20;
        float f31;
        byte b6;
        gz gzVar2;
        float f32;
        float f33;
        float f34;
        float f35;
        float f36;
        int i21;
        Canvas canvas2 = canvas;
        vf2 vf2Var = this.a;
        RadialProgress2 radialProgress2 = vf2Var.T0;
        ImageReceiver imageReceiver4 = vf2Var.Y0;
        RectF rectF4 = vf2Var.P2;
        RectF rectF5 = vf2Var.i4;
        cg2 cg2Var2 = vf2Var.Hb;
        jf2 jf2Var2 = vf2Var.X0;
        if (vf2Var.W5.C4() || vf2Var.W5.S4() || vf2Var.U1 || vf2Var.W1 || vf2Var.X1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((vf2Var.getBackgroundDrawableRight() + (cg2Var2 != null ? cg2Var2.i0 : 0.0f)) - an.M(10 + ((!vf2Var.W5.a4() || vf2Var.I6 || vf2Var.M) ? 0 : 6))) - vf2Var.getExtraTextX();
            if (vf2Var.W1) {
                Y1 = an.M(14.0f) + vf2Var.tb;
                M2 = vf2Var.s0 - an.M(10.0f);
            } else {
                if (vf2Var.X1) {
                    Y1 = vf2Var.tb + an.M(14.0f);
                    i2 = vf2Var.s0;
                    M3 = an.M(1.0f);
                } else {
                    if (!vf2Var.W5.C4()) {
                        if (vf2Var.W5.a4()) {
                            i = vf2Var.getExtraTextX() + an.M(12.0f) + vf2Var.V6;
                            f2 = 1.0f;
                            if (vf2Var.W5.D == 19) {
                                i -= Math.max(0, (an.M(14.0f) + (Math.max(vf2Var.f8, vf2Var.h8) + i)) - an.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = vf2Var.I6;
                            int i22 = vf2Var.V6;
                            if (z6) {
                                M = an.M(12.0f) + i22;
                                extraTextX = vf2Var.getExtraTextX();
                            } else {
                                M = an.M(vf2Var.M ? 12.0f : 18.0f) + i22;
                                extraTextX = vf2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + cg2Var2.h0)) - an.M(1.33f);
                        int i23 = vf2Var.t0;
                        Y1 = cg2Var2.u2 ? an.Y1(cg2Var2.N1, cg2Var2.t2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = vf2Var.Z1;
                        if (cg2Var2 == null && cg2Var2.L1) {
                            i4 = M2;
                            i24 = an.Y1(cg2Var2.N1, cg2Var2.K1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        nr9Var = vf2Var.w8;
                        if (nr9Var == null) {
                            nr9Var = new nr9(vf2Var);
                            vf2Var.w8 = nr9Var;
                        }
                        fqd.S2.setColor(nr9Var.a(vf2Var.W5, vf2Var.Ia, vf2Var.Ja, vf2Var.pc, 3));
                        nr9 nr9Var3 = vf2Var.w8;
                        byte b7 = vf2Var.B2;
                        nr9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (vf2Var.W5.C4() || vf2Var.A1) ? false : true;
                        boolean z8 = !(!z7 || !vf2Var.x2 || (b = vf2Var.B2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = vf2Var.B2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!vf2Var.x2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || vf2Var.A1 || b == 26);
                        of2 of2Var = vf2Var.rb;
                        z = of2Var == null && of2Var.j1(vf2Var, 2);
                        if (!vf2Var.X1 || vf2Var.W5.H3() || vf2Var.W5.S4()) {
                            f4 = f;
                            i5 = i3;
                            i6 = Y1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            b2 = 1;
                            i8 = 0;
                            f6 = 10.0f;
                            z3 = false;
                        } else {
                            if (this.w == null) {
                                f32 = 2.0f;
                                this.w = new o71(vf2Var, 2.0f, 2.0f);
                            } else {
                                f32 = 2.0f;
                            }
                            canvas2.save();
                            float f37 = f32;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f37) + f3, ((i25 + (vf2Var.x2 ? an.M(42.0f) : 0)) / f37) + Y1);
                            RectF rectF6 = an.P;
                            rectF6.set(f3, Y1 - an.M(6.0f), i4 + i3, Y1 + i25 + (vf2Var.x2 ? an.M(42.0f) : 0));
                            vf2Var.w8.o(z);
                            float floor = (float) Math.floor(pwa.U0 / (vf2Var.W5.C4() ? f37 : 3.0f));
                            nr9 nr9Var4 = vf2Var.w8;
                            if (z8) {
                                boolean z10 = cg2Var2.v1;
                                boolean z11 = vf2Var.A1;
                                if (z10) {
                                    f35 = cg2Var2.N1;
                                    if (!z11) {
                                        f35 = f2 - f35;
                                    }
                                } else {
                                    f35 = z11 ? f2 : 0.0f;
                                }
                                float f38 = f2 - f35;
                                f33 = floor;
                                float M5 = an.M(18.0f) + jf2Var2.R0;
                                StaticLayout staticLayout = vf2Var.j2;
                                if (staticLayout != null) {
                                    f36 = f38;
                                    i21 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
                                } else {
                                    f36 = f38;
                                    i21 = 0;
                                }
                                f34 = (M5 + i21) * f36;
                            } else {
                                f33 = floor;
                                f34 = 0.0f;
                            }
                            nr9Var4.j(f34);
                            i6 = Y1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f39 = f33;
                            f6 = 10.0f;
                            nr9Var4.c(f39, f33, f33, f, canvas, rectF6);
                            int i26 = vf2Var.w8.x;
                            f3a f3aVar = this.x;
                            if (f3aVar == null) {
                                vf2Var.qb = i26;
                                f3a W = fqd.W(i26, 0, 0);
                                this.x = W;
                                W.setCallback(vf2Var);
                                fqd.E1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(vf2Var);
                            } else if (vf2Var.qb != i26) {
                                vf2Var.qb = i26;
                                fqd.G1(f3aVar, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            vf2Var.w8.f(canvas, rectF6, f);
                            b2 = 1;
                            vf2Var.w8.g(f39, f39, f39, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (vf2Var.R1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - an.M(17.0f);
                            if (vf2Var.A1) {
                                jf2Var2.O0 = ((i7 + i5) - jf2Var2.Q0) - an.M(6.0f);
                                jf2Var2.P0 = 0.0f;
                                i9 = i6;
                            } else {
                                jf2Var2.O0 = (vf2Var.X1 ? -an.M(6.3f) : an.M(f6)) + i7;
                                i9 = i6;
                                jf2Var2.P0 = i9;
                            }
                            if (cg2Var2 == null || !cg2Var2.v1) {
                                f31 = 2.0f;
                                if (!vf2Var.A1 && (b6 = vf2Var.P1) != 7 && b6 != b2) {
                                    jf2Var2.k0(M6);
                                }
                            } else {
                                if (!vf2Var.A1 && vf2Var.P1 != b2) {
                                    jf2Var2.k0((int) an.V1(cg2Var2.r1, M6, cg2Var2.N1));
                                }
                                jf2Var2.O0 = an.V1(cg2Var2.t1, jf2Var2.q(), cg2Var2.N1) - (jf2Var2.Q0 / 2.0f);
                                f31 = 2.0f;
                                jf2Var2.P0 = an.V1(cg2Var2.u1, jf2Var2.r(), cg2Var2.N1) - (jf2Var2.R0 / 2.0f);
                            }
                            if (!vf2Var.A1 && vf2Var.B1) {
                                int M7 = an.M(48.0f);
                                float f40 = M7;
                                float f41 = f31;
                                int x = (int) wr1.x(jf2Var2.Q0, f40, f41, jf2Var2.O0);
                                vf2Var.Q3 = x;
                                int x2 = (int) wr1.x(jf2Var2.R0, f40, f41, jf2Var2.P0);
                                vf2Var.R3 = x2;
                                radialProgress2.o(x, x2, x + M7, x2 + M7);
                            }
                            if (vf2Var.Xb && MediaController.x().H(vf2Var.W5) && (gzVar2 = MediaController.x().P0) != null && gzVar2.d && canvas2.isHardwareAccelerated()) {
                                vf2Var.Jb = true;
                                vf2Var.aa = true;
                            } else {
                                of2 of2Var2 = vf2Var.rb;
                                if (of2Var2 == null || of2Var2.J1() == null || !vf2Var.rb.J1().g(vf2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        jf2Var2.setAlpha(f4);
                                        if (vf2Var.r()) {
                                            vf2Var.Jb = jf2Var2.g(canvas2);
                                        } else {
                                            vf2Var.Jb = true;
                                        }
                                        if (vf2Var.W5.C2()) {
                                            imageReceiver4.setAlpha(f4);
                                            vf2Var.O0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        jf2Var2.setAlpha(1.0f);
                                    } else {
                                        if (vf2Var.r()) {
                                            vf2Var.Jb = jf2Var2.g(canvas2);
                                        } else {
                                            vf2Var.Jb = true;
                                        }
                                        if (vf2Var.W5.C2()) {
                                            vf2Var.O0(canvas2);
                                        }
                                    }
                                    i10 = (int) (jf2Var2.R0 + an.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (jf2Var2.R0 + an.M(6.0f) + i9);
                        }
                        if (vf2Var.j2 == null) {
                            if (vf2Var.k2 != null) {
                                i10 += an.M(f7);
                            }
                            int M8 = i10 - an.M(f7);
                            int alpha = fqd.S2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                fqd.S2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(vf2Var.g2) > f8) {
                                f30 = ((i5 - an.M(vf2Var.X1 ? 0.0f : 20.0f)) - vf2Var.i2) - vf2Var.g2;
                            } else {
                                f30 = 0.0f;
                            }
                            float f42 = f5;
                            float M9 = f30 + (vf2Var.X1 ? i8 : an.M(f6)) + f42;
                            i11 = M8;
                            canvas2.translate(M9, i10 - an.M(f8));
                            vf2Var.j2.draw(canvas2);
                            canvas2.restore();
                            if (vf2Var.k2 != null) {
                                float M10 = M9 + vf2Var.h2 + an.M(12.0f);
                                vf2Var.n2 = M10;
                                vf2Var.o2 = i10;
                                i20 = i10;
                                f5 = f42;
                                rectF5.set(M10 - an.M(6.0f), vf2Var.o2 - an.M(2.0f), vf2Var.n2 + vf2Var.l2 + an.M(6.0f), vf2Var.o2 + vf2Var.m2 + an.M(2.0f));
                                o71 o71Var = vf2Var.q2;
                                if (o71Var == null) {
                                    o71Var = new o71(vf2Var);
                                    vf2Var.q2 = o71Var;
                                }
                                float a2 = o71Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                fqd.G2.setColor(fqd.S2.getColor());
                                int alpha2 = fqd.G2.getAlpha();
                                fqd.G2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), fqd.G2);
                                fqd.G2.setAlpha(alpha2);
                                fqd.W2.setColor(fqd.S2.getColor());
                                fqd.W2.setAlpha(fqd.S2.getAlpha());
                                canvas2.save();
                                canvas2.translate(vf2Var.n2, vf2Var.o2);
                                vf2Var.k2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f42;
                            }
                            i10 = vf2Var.j2.getLineBottom(r2.getLineCount() - 1) + i20;
                            fqd.S2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!vf2Var.W1 || vf2Var.X1) && vf2Var.W5.k6(cg2Var2) != 0) {
                            i9 = dd9.v(4.0f, vf2Var.W5.k6(cg2Var2), i9);
                            i10 = dd9.v(4.0f, vf2Var.W5.k6(cg2Var2), i10);
                        }
                        int i29 = i9;
                        if (vf2Var.R1 && z8) {
                            if (vf2Var.A1) {
                                float f43 = (cg2Var2 == null || !cg2Var2.v1) ? 1.0f : cg2Var2.N1;
                                if (i10 != i29) {
                                    i10 = (int) ((an.M(2.0f) * f43) + i10);
                                }
                                int M11 = i5 - an.M(17.0f);
                                f9 = 4.0f;
                                if (vf2Var.A1 || vf2Var.B2 != 17) {
                                    f25 = f43;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = an.Q;
                                    int M12 = an.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f44 = f6;
                                    i18 = i29;
                                    f10 = f44;
                                    rect.set(M12, i10, dd9.v(f44, i7, M11), ((int) jf2Var2.R0) + i10);
                                    RectF rectF7 = an.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = vf2Var.k4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f43;
                                            i12 = i7;
                                            if (jf2Var2.m() != null) {
                                                int[] b8 = upg.b(jf2Var2.m(), fqd.i1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = vf2Var.k4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f43;
                                            TLRPC.PhotoSize photoSize3 = vf2Var.k4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f43;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = vf2Var.da;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            vf2Var.da = new Path();
                                        }
                                        vf2Var.da.addRoundRect(rectF7, an.M(4.0f), an.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(vf2Var.da);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((vf2Var.G2 - jf2Var2.Q0) - an.M(f10)) - (cg2Var2 == null ? 0.0f : vf2Var.W5.a4() ? cg2Var2.h0 : -cg2Var2.i0)) / 2.0f;
                                }
                                if (vf2Var.D2 != 0) {
                                    float M13 = an.M(f10) + i12;
                                    jf2Var2.O0 = wr1.x(this.r, jf2Var2.Q0, 2.0f, f26 + M13);
                                    float f45 = i10;
                                    jf2Var2.P0 = f45;
                                    rectF5.set(M13, f45, r5 + r10, jf2Var2.w());
                                    fqd.G2.setColor(fr2.p(vf2Var.D2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, an.M(4.0f), an.M(4.0f), fqd.G2);
                                } else {
                                    jf2Var2.O0 = f26 + f5 + an.M(f10);
                                    jf2Var2.P0 = i10;
                                }
                                if (vf2Var.B2 != 17) {
                                    if (cg2Var2 != null && cg2Var2.v1) {
                                        if (!vf2Var.A1 && vf2Var.P1 != 1) {
                                            jf2Var2.k0((int) an.V1(cg2Var2.r1, M11, cg2Var2.N1));
                                        }
                                        jf2Var2.O0 = an.V1(cg2Var2.t1, jf2Var2.q(), cg2Var2.N1) - (jf2Var2.Q0 / 2.0f);
                                        jf2Var2.P0 = an.V1(cg2Var2.u1, jf2Var2.r(), cg2Var2.N1) - (jf2Var2.R0 / 2.0f);
                                    } else if (!vf2Var.A1 && vf2Var.P1 != 1) {
                                        jf2Var2.k0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(jf2Var2.O0, jf2Var2.P0, jf2Var2.v(), jf2Var2.w());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        fqd.G2.setShader(null);
                                        fqd.G2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            fqd.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = pg0.d(pg0.c(an.u1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        fqd.G2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            fqd.G2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        lu7 lu7Var = new lu7(this.j, this.l, this.m, this.n);
                                        this.q = lu7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            jf2Var2.V(lu7Var.h);
                                        }
                                        if (!jf2Var2.C()) {
                                            lu7 lu7Var2 = this.q;
                                            lu7Var2.U = an.M(4.0f);
                                            lu7Var2.i();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    lu7 lu7Var3 = this.q;
                                    if (lu7Var3 != null) {
                                        lu7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (vf2Var.D2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(jf2Var2.O0, jf2Var2.P0, jf2Var2.v(), jf2Var2.w(), fqd.G2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, an.M(4.0f), an.M(4.0f), fqd.G2);
                                    }
                                    fqd.G2.setShader(null);
                                    fqd.G2.setAlpha(q28.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (vf2Var.R1 && vf2Var.x2 && vf2Var.B2 != 9) {
                                    if (vf2Var.B1) {
                                        int M14 = an.M(48.0f);
                                        float f46 = M14;
                                        f11 = 2.0f;
                                        int x3 = (int) wr1.x(jf2Var2.Q0, f46, 2.0f, jf2Var2.O0);
                                        vf2Var.Q3 = x3;
                                        int x4 = (int) wr1.x(jf2Var2.R0, f46, 2.0f, jf2Var2.P0);
                                        vf2Var.R3 = x4;
                                        radialProgress2.o(x3, x4, x3 + M14, M14 + x4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    of2 of2Var3 = vf2Var.rb;
                                    if (of2Var3 != null && of2Var3.J1() != null && vf2Var.rb.J1().g(vf2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        jf2Var2.setAlpha(f4);
                                        if (vf2Var.r()) {
                                            vf2Var.Jb = jf2Var2.g(canvas2);
                                        } else {
                                            vf2Var.Jb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (vf2Var.W5.C2()) {
                                            imageReceiver.setAlpha(f4);
                                            vf2Var.O0(canvas2);
                                            f29 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f29 = 1.0f;
                                        }
                                        jf2Var2.setAlpha(f29);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (vf2Var.r()) {
                                            vf2Var.Jb = jf2Var2.g(canvas2);
                                        } else {
                                            vf2Var.Jb = true;
                                        }
                                        if (vf2Var.W5.C2()) {
                                            vf2Var.O0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (cg2Var2 == null || !cg2Var2.h) {
                                    f13 = 6.0f;
                                    f28 = uwb.f(jf2Var2.R0, an.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    f28 = uwb.f(cg2Var2.q0, an.M(6.0f), f27, i19);
                                }
                                i10 = (int) f28;
                                if (vf2Var.W5.a4()) {
                                    TextPaint textPaint = fqd.S2;
                                    int i30 = fqd.Qc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(fr2.p(vf2Var.f2(i30), i31));
                                    fqd.T2.setColor(fr2.p(vf2Var.f2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = fqd.S2;
                                    int i32 = fqd.Pc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(fr2.p(vf2Var.f2(i32), i33));
                                    fqd.T2.setColor(fr2.p(vf2Var.f2(i32), i33));
                                }
                                if (vf2Var.r2 != null) {
                                    if (i10 != i13) {
                                        i10 += an.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - an.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(an.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - an.M(20.0f)) - this.f) - this.g : 0), (i10 - an.M(3.0f)) + (!cg2Var2.u2 ? (-cg2Var2.k0) + cg2Var2.j0 : f12));
                                    TextPaint paint = vf2Var.r2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    vf2Var.r2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += vf2Var.r2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += an.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - an.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(an.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - an.M(20.0f)) - this.d) - this.e : 0), (i10 - an.M(3.0f)) + (!cg2Var2.u2 ? (-cg2Var2.k0) + cg2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (vf2Var.s2 != null) {
                                    if (i10 != i13) {
                                        i10 += an.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - an.M(1.0f);
                                    }
                                    vf2Var.b2 = i34 - an.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(an.M(f10) + i12 + (Math.abs(vf2Var.f2) > 1 ? ((i14 - an.M(20.0f)) - vf2Var.e2) - vf2Var.f2 : 0), vf2Var.b2 + (!cg2Var2.u2 ? (-cg2Var2.k0) + cg2Var2.j0 : f12));
                                    if (vf2Var.B0 == -10 && vf2Var.A4.g(canvas2)) {
                                        vf2Var.invalidate();
                                    }
                                    vf2Var.q1(canvas2, -2);
                                    of2 of2Var4 = vf2Var.rb;
                                    if (of2Var4 != null && of2Var4.l2() != null && vf2Var.getDelegate().l2().y(vf2Var.W5)) {
                                        vf2Var.rb.l2().X(vf2Var.W5.a4(), vf2Var.s2, canvas2);
                                    }
                                    TextPaint paint3 = vf2Var.s2.getPaint();
                                    if (z3 && (hh7Var = vf2Var.W5) != null && !hh7Var.a4() && (nr9Var2 = vf2Var.w8) != null) {
                                        paint3.linkColor = nr9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    vf2Var.s2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = vf2Var.s2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    cg2Var = cg2Var2;
                                    jf2Var = jf2Var2;
                                    ao.drawAnimatedEmojis(canvas2, staticLayout2, vf2Var.bb, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, vf2Var.P1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = vf2Var.f2(vf2Var.W5.a4() ? fqd.Sc : fqd.Rc);
                                    i10 = vf2Var.s2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    cg2Var = cg2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    jf2Var = jf2Var2;
                                }
                                int i35 = i11;
                                if (vf2Var.R1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += an.M(f14);
                                    }
                                    int M15 = i15 - an.M(17.0f);
                                    if (vf2Var.A1) {
                                        jf2Var.O0 = ((i12 + i15) - jf2Var.Q0) - an.M(f13);
                                        jf2Var.P0 = i35;
                                    } else {
                                        jf2Var.O0 = i12 + (vf2Var.X1 ? -an.M(6.3f) : an.M(f10));
                                        jf2Var.P0 = i10;
                                    }
                                    if (cg2Var != null && cg2Var.v1) {
                                        if (!vf2Var.A1 && vf2Var.P1 != 1) {
                                            jf2Var.k0((int) an.V1(cg2Var.r1, M15, cg2Var.N1));
                                        }
                                        jf2Var.O0 = an.V1(cg2Var.t1, jf2Var.q(), cg2Var.N1) - (jf2Var.Q0 / f14);
                                        jf2Var.P0 = an.V1(cg2Var.u1, jf2Var.r(), cg2Var.N1) - (jf2Var.R0 / f14);
                                    } else if (!vf2Var.A1 && (b5 = vf2Var.P1) != 7 && b5 != 1) {
                                        jf2Var.k0(M15);
                                    }
                                    if (vf2Var.A1 || !vf2Var.B1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = an.M(48.0f);
                                        float f47 = M16;
                                        f16 = f14;
                                        int x5 = (int) wr1.x(jf2Var.Q0, f47, f16, jf2Var.O0);
                                        vf2Var.Q3 = x5;
                                        int x6 = (int) wr1.x(jf2Var.R0, f47, f16, jf2Var.P0);
                                        vf2Var.R3 = x6;
                                        radialProgress2.o(x5, x6, x5 + M16, M16 + x6);
                                    }
                                    if (vf2Var.Xb && MediaController.x().H(vf2Var.W5) && (gzVar = MediaController.x().P0) != null && gzVar.d && canvas2.isHardwareAccelerated()) {
                                        vf2Var.Jb = true;
                                        vf2Var.aa = true;
                                    } else {
                                        of2 of2Var5 = vf2Var.rb;
                                        if (of2Var5 == null || of2Var5.J1() == null || !vf2Var.rb.J1().g(vf2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                jf2Var.setAlpha(f15);
                                                if (vf2Var.r()) {
                                                    vf2Var.Jb = jf2Var.g(canvas2);
                                                } else {
                                                    vf2Var.Jb = true;
                                                }
                                                if (vf2Var.W5.C2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    vf2Var.O0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                jf2Var.setAlpha(f24);
                                            } else {
                                                if (vf2Var.r()) {
                                                    vf2Var.Jb = jf2Var.g(canvas2);
                                                } else {
                                                    vf2Var.Jb = true;
                                                }
                                                if (vf2Var.W5.C2()) {
                                                    vf2Var.O0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = vf2Var.P1;
                                if (b3 != 4 || b3 == 2) {
                                    vf2Var.S3 = (int) (jf2Var.O0 + an.M(8.0f));
                                    int M17 = (int) (jf2Var.P0 + an.M(8.0f));
                                    vf2Var.T3 = M17;
                                    RadialProgress2 radialProgress22 = vf2Var.U0;
                                    int i36 = vf2Var.S3;
                                    radialProgress22.o(i36, M17, an.M(24.0f) + i36, an.M(24.0f) + vf2Var.T3);
                                }
                                Paint h2 = vf2Var.h2("paintChatTimeBackground");
                                if (this.h == null && jf2Var.U0) {
                                    int M18 = (int) (((jf2Var.O0 + jf2Var.Q0) - an.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((jf2Var.P0 + jf2Var.R0) - an.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - an.M(f9), M19 - an.M(1.5f), an.M(f9) + this.c + M18, an.M(14.5f) + M19);
                                    int alpha6 = h2.getAlpha();
                                    h2.setAlpha((int) (alpha6 * vf2Var.r4));
                                    fqd.D2.setAlpha((int) (vf2Var.r4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, an.M(f9), an.M(f9), h2);
                                    h2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    fqd.D2.setAlpha(q28.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (vf2Var.t2 != null && ((!(z5 = vf2Var.R1) || jf2Var.U0) && vf2Var.D2 == 0)) {
                                    if (vf2Var.W1 && !vf2Var.X1 && vf2Var.P1 != 8) {
                                        i17 = (int) (((jf2Var.O0 + jf2Var.Q0) - an.M(f17)) - vf2Var.c2);
                                        i10 = (int) ((jf2Var.P0 + jf2Var.R0) - an.M(f19));
                                        rectF3.set(i17 - an.M(f9), i10 - an.M(f20), an.M(f9) + vf2Var.c2 + i17, an.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, an.M(f9), an.M(f9), vf2Var.h2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (jf2Var.O0 + an.M(8.5f));
                                        i10 = (int) (jf2Var.P0 + an.M(f13));
                                        rectF3.set(M20 - an.M(f9), i10 - an.M(f20), an.M(f9) + vf2Var.c2 + M20, an.M(vf2Var.P1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, an.M(f9), an.M(f9), h2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (vf2Var.X1) {
                                        if (vf2Var.R1) {
                                            fqd.F2.setColor(vf2Var.f2(fqd.ud));
                                        } else if (vf2Var.W5.a4()) {
                                            fqd.F2.setColor(vf2Var.f2(fqd.Qc));
                                        } else {
                                            fqd.F2.setColor(vf2Var.f2(fqd.Pc));
                                        }
                                    }
                                    vf2Var.t2.draw(canvas2);
                                    canvas2.restore();
                                }
                                vf2Var.F1(canvas2, vf2Var.w8.h());
                                int i37 = i12;
                                vf2Var.S.b(canvas2, vf2Var.tb, i37, vf2Var.pc);
                                vf2Var.T.b(canvas2, vf2Var.tb, i37, vf2Var.pc);
                                if (vf2Var.x2) {
                                    if (vf2Var.W5.a4()) {
                                        int f210 = vf2Var.f2(fqd.Ib);
                                        if (vf2Var.u8 == null) {
                                            if (vf2Var.B2 == 27) {
                                                g2 = vf2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                vf2Var.u8 = g2;
                                            } else {
                                                g2 = vf2Var.g2("drawableMsgOutInstant");
                                                vf2Var.u8 = g2;
                                            }
                                            vf2Var.t8 = f210;
                                            g2.setColorFilter(new PorterDuffColorFilter(f210, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (vf2Var.t8 != f210) {
                                            Drawable drawable2 = vf2Var.u8;
                                            vf2Var.t8 = f210;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(f210, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = vf2Var.u8;
                                        fqd.G2.setColor(f210);
                                        fqd.W1.setColor(fqd.q1(0.1f, f210));
                                        un6 un6Var2 = this.s;
                                        if (un6Var2 != null) {
                                            un6Var2.h(fqd.q1(0.1f, f210), fqd.q1(0.3f, f210), fqd.q1(0.3f, f210), fqd.q1(1.2f, f210));
                                        }
                                    } else {
                                        int f211 = vf2Var.f2(fqd.vd);
                                        if (vf2Var.w8 != null && !vf2Var.W5.S4()) {
                                            f211 = vf2Var.w8.h();
                                        }
                                        if (vf2Var.u8 == null) {
                                            byte b9 = vf2Var.B2;
                                            if (b9 == 16) {
                                                mutate = vf2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                vf2Var.u8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = vf2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                vf2Var.u8 = mutate;
                                            } else {
                                                mutate = vf2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                vf2Var.u8 = mutate;
                                            }
                                            vf2Var.t8 = f211;
                                            mutate.setColorFilter(new PorterDuffColorFilter(f211, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (vf2Var.t8 != f211) {
                                            Drawable drawable3 = vf2Var.u8;
                                            vf2Var.t8 = f211;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(f211, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = vf2Var.u8;
                                        fqd.G2.setColor(f211);
                                        fqd.W1.setColor(fqd.q1(0.1f, f211));
                                        un6 un6Var3 = this.s;
                                        if (un6Var3 != null) {
                                            un6Var3.h(fqd.q1(0.1f, f211), fqd.q1(0.3f, f211), fqd.q1(0.3f, f211), fqd.q1(1.2f, f211));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = an.M(14.0f) + i13 + i25;
                                        int alpha7 = fqd.G2.getAlpha();
                                        fqd.G2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(an.M(f10) + i37, an.M(f18) + r3, (i37 + i15) - an.M(7.0f), Math.max(1, an.M(0.66f)) + an.M(f18) + r3, fqd.G2);
                                        canvas2 = canvas;
                                        fqd.G2.setAlpha(alpha7);
                                        byte b10 = vf2Var.B2;
                                        float M22 = an.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + vf2Var.v2;
                                        float x7 = wr1.x(i15, M22, f18, f5);
                                        byte b11 = vf2Var.B2;
                                        if (b11 == 0) {
                                            float M23 = an.M(1.0f) + M21;
                                            int M24 = an.M(9.0f);
                                            int M25 = an.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) x7;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = an.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) x7;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = an.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                x7 -= an.M(11.0f);
                                                float M26 = M22 + x7 + an.M(f9);
                                                float M27 = M21 - an.M(2.0f);
                                                int M28 = an.M(18.0f);
                                                int M29 = an.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (vf2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(x7 - vf2Var.w2, M21);
                                                vf2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        x7 += M4;
                                        if (vf2Var.u2 != null) {
                                        }
                                    } else {
                                        float f48 = f5;
                                        int i44 = i13 + i25;
                                        if (vf2Var.W5.S4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = an.M(f10) + i44;
                                        un6 un6Var4 = this.s;
                                        if (un6Var4 != null && !z2 && !un6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        un6 un6Var5 = this.s;
                                        if (un6Var5 == null) {
                                            if (z2) {
                                                un6 un6Var6 = new un6();
                                                this.s = un6Var6;
                                                un6Var6.x.setStrokeWidth(an.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (un6Var5.c() || this.s.d())) {
                                            un6 un6Var7 = this.s;
                                            f22 = 9.0f;
                                            un6Var7.b = -1L;
                                            un6Var7.e();
                                            RectF rectF8 = rectF;
                                            rectF8.set(f48, M30, vf2Var.G2 + i37, an.M(36.0f) + M30);
                                            float a3 = vf2Var.K2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            vf2Var.O2[0] = 0;
                                            vf2Var.B0(0);
                                            vf2Var.M2[0].setBounds(i37, M30, vf2Var.G2 + i37, an.M(36.0f) + M30);
                                            vf2Var.M2[0].draw(canvas2);
                                            un6Var = this.s;
                                            if (un6Var != null || un6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.f(rectF8);
                                                f23 = f13;
                                                this.s.k(f23);
                                                this.s.draw(canvas2);
                                                vf2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, an.M(f23), an.M(f23), fqd.W1);
                                            b4 = vf2Var.B2;
                                            if (b4 != 0) {
                                                int M31 = ((vf2Var.F2 + vf2Var.E2) + i37) - an.M(15.0f);
                                                int M32 = an.M(11.5f) + M30;
                                                int M33 = an.M(f22);
                                                int M34 = an.M(13.0f);
                                                if (drawable4 != null) {
                                                    drawable4.setBounds(M31, M32, M33 + M31, M34 + M32);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            } else if (b4 == 16) {
                                                if (this.u == null) {
                                                    Paint paint4 = new Paint(1);
                                                    this.u = paint4;
                                                    paint4.setStyle(Paint.Style.STROKE);
                                                    this.u.setStrokeCap(Paint.Cap.ROUND);
                                                    this.u.setStrokeJoin(Paint.Join.ROUND);
                                                }
                                                this.u.setColor(fqd.G2.getColor());
                                                this.u.setStrokeWidth(an.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - an.M(11.0f), rectF8.top + an.M(f23));
                                                this.t.lineTo(rectF8.right - an.M(f23), rectF8.top + an.M(f23));
                                                this.t.lineTo(rectF8.right - an.M(f23), rectF8.top + an.M(11.0f));
                                                this.t.moveTo(rectF8.right - an.O(11.66f), rectF8.top + an.M(11.66f));
                                                this.t.lineTo(rectF8.right - an.M(f23), rectF8.top + an.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (vf2Var.u2 != null) {
                                                canvas2.save();
                                                canvas2.translate(vf2Var.E2 + i37, an.M(10.5f) + M30);
                                                vf2Var.u2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f48, M30, vf2Var.G2 + i37, an.M(36.0f) + M30);
                                        float a32 = vf2Var.K2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        vf2Var.O2[0] = 0;
                                        vf2Var.B0(0);
                                        vf2Var.M2[0].setBounds(i37, M30, vf2Var.G2 + i37, an.M(36.0f) + M30);
                                        vf2Var.M2[0].draw(canvas2);
                                        un6Var = this.s;
                                        if (un6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, an.M(f23), an.M(f23), fqd.W1);
                                        b4 = vf2Var.B2;
                                        if (b4 != 0) {
                                        }
                                        if (vf2Var.u2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (cg2Var2 != null && cg2Var2.v1) {
                                i10 = (int) jl4.z(f8, cg2Var2.N1, (i10 != i29 ? an.M(2.0f) : i8) + cg2Var2.s1 + an.M(6.0f), i10);
                            }
                        }
                        i12 = i7;
                        f9 = 4.0f;
                        f10 = f6;
                        f11 = 2.0f;
                        f12 = 0.0f;
                        f13 = 6.0f;
                        i13 = i29;
                        imageReceiver = imageReceiver4;
                        i14 = i5;
                        if (vf2Var.W5.a4()) {
                        }
                        if (vf2Var.r2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (vf2Var.s2 != null) {
                        }
                        int i352 = i11;
                        if (vf2Var.R1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = vf2Var.P1;
                        if (b3 != 4) {
                        }
                        vf2Var.S3 = (int) (jf2Var.O0 + an.M(8.0f));
                        int M172 = (int) (jf2Var.P0 + an.M(8.0f));
                        vf2Var.T3 = M172;
                        RadialProgress2 radialProgress222 = vf2Var.U0;
                        int i362 = vf2Var.S3;
                        radialProgress222.o(i362, M172, an.M(24.0f) + i362, an.M(24.0f) + vf2Var.T3);
                        Paint h22 = vf2Var.h2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (vf2Var.t2 != null) {
                            if (vf2Var.W1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (vf2Var.X1) {
                            }
                            vf2Var.t2.draw(canvas2);
                            canvas2.restore();
                        }
                        vf2Var.F1(canvas2, vf2Var.w8.h());
                        int i372 = i12;
                        vf2Var.S.b(canvas2, vf2Var.tb, i372, vf2Var.pc);
                        vf2Var.T.b(canvas2, vf2Var.tb, i372, vf2Var.pc);
                        if (vf2Var.x2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    Y1 = vf2Var.t0 - an.M(2.0f);
                    i2 = vf2Var.s0;
                    M3 = an.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = vf2Var.Z1;
            if (cg2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            nr9Var = vf2Var.w8;
            if (nr9Var == null) {
            }
            fqd.S2.setColor(nr9Var.a(vf2Var.W5, vf2Var.Ia, vf2Var.Ja, vf2Var.pc, 3));
            nr9 nr9Var32 = vf2Var.w8;
            byte b72 = vf2Var.B2;
            nr9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (vf2Var.W5.C4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            of2 of2Var6 = vf2Var.rb;
            if (of2Var6 == null) {
            }
            if (vf2Var.X1) {
            }
            f4 = f;
            i5 = i3;
            i6 = Y1;
            f5 = f3;
            z2 = z;
            rectF = rectF4;
            i7 = i4;
            b2 = 1;
            i8 = 0;
            f6 = 10.0f;
            z3 = false;
            if (vf2Var.R1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (vf2Var.j2 == null) {
            }
            if (!vf2Var.W1) {
            }
            i9 = dd9.v(4.0f, vf2Var.W5.k6(cg2Var2), i9);
            i10 = dd9.v(4.0f, vf2Var.W5.k6(cg2Var2), i10);
            int i292 = i9;
            if (vf2Var.R1) {
                if (vf2Var.A1) {
                }
            }
            i12 = i7;
            f9 = 4.0f;
            f10 = f6;
            f11 = 2.0f;
            f12 = 0.0f;
            f13 = 6.0f;
            i13 = i292;
            imageReceiver = imageReceiver4;
            i14 = i5;
            if (vf2Var.W5.a4()) {
            }
            if (vf2Var.r2 != null) {
            }
            if (this.i != null) {
            }
            if (vf2Var.s2 != null) {
            }
            int i3522 = i11;
            if (vf2Var.R1) {
            }
            f15 = f;
            f16 = f14;
            b3 = vf2Var.P1;
            if (b3 != 4) {
            }
            vf2Var.S3 = (int) (jf2Var.O0 + an.M(8.0f));
            int M1722 = (int) (jf2Var.P0 + an.M(8.0f));
            vf2Var.T3 = M1722;
            RadialProgress2 radialProgress2222 = vf2Var.U0;
            int i3622 = vf2Var.S3;
            radialProgress2222.o(i3622, M1722, an.M(24.0f) + i3622, an.M(24.0f) + vf2Var.T3);
            Paint h222 = vf2Var.h2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (vf2Var.t2 != null) {
            }
            vf2Var.F1(canvas2, vf2Var.w8.h());
            int i3722 = i12;
            vf2Var.S.b(canvas2, vf2Var.tb, i3722, vf2Var.pc);
            vf2Var.T.b(canvas2, vf2Var.tb, i3722, vf2Var.pc);
            if (vf2Var.x2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
