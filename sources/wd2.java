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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wd2 {
    public final td2 a;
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
    public xm7 q;
    public int r;
    public pg6 s;
    private Path t;
    public Paint u;
    public boolean v;
    public e61 w;
    public pg0 x;

    public wd2(td2 td2Var) {
        this.a = td2Var;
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
    /* JADX WARN: Removed duplicated region for block: B:512:0x130a  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x130f  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x136f  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x1458  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x1474  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x139b  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x130c  */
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
        int X1;
        int i2;
        int M3;
        float f3;
        int i3;
        int i4;
        ui9 ui9Var;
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
        ae2 ae2Var;
        int i15;
        RectF rectF2;
        int i16;
        gm gmVar;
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
        pg6 pg6Var;
        float f23;
        byte b4;
        int M4;
        Drawable d2;
        boolean z5;
        int i17;
        byte b5;
        float f24;
        fy fyVar;
        ca7 ca7Var;
        ui9 ui9Var2;
        float f25;
        ImageReceiver imageReceiver3;
        int i18;
        float f26;
        int i19;
        float f27;
        float v;
        float f28;
        float f29;
        int i20;
        float f30;
        byte b6;
        fy fyVar2;
        float f31;
        float f32;
        float f33;
        float f34;
        float f35;
        int i21;
        Canvas canvas2 = canvas;
        td2 td2Var = this.a;
        RadialProgress2 radialProgress2 = td2Var.P0;
        ImageReceiver imageReceiver4 = td2Var.U0;
        RectF rectF4 = td2Var.L2;
        RectF rectF5 = td2Var.e4;
        ae2 ae2Var2 = td2Var.xb;
        gm gmVar2 = td2Var.T0;
        if (td2Var.S5.r4() || td2Var.S5.G4() || td2Var.Q1 || td2Var.S1 || td2Var.T1) {
            int saveCount = canvas2.getSaveCount();
            float backgroundDrawableRight = ((td2Var.getBackgroundDrawableRight() + (ae2Var2 != null ? ae2Var2.i0 : 0.0f)) - am.M(10 + ((!td2Var.S5.P3() || td2Var.E6 || td2Var.J) ? 0 : 6))) - td2Var.getExtraTextX();
            if (td2Var.S1) {
                X1 = am.M(14.0f) + td2Var.jb;
                M2 = td2Var.o0 - am.M(10.0f);
            } else {
                if (td2Var.T1) {
                    X1 = td2Var.jb + am.M(14.0f);
                    i2 = td2Var.o0;
                    M3 = am.M(1.0f);
                } else {
                    if (!td2Var.S5.r4()) {
                        if (td2Var.S5.P3()) {
                            i = td2Var.getExtraTextX() + am.M(12.0f) + td2Var.P6;
                            f2 = 1.0f;
                            if (td2Var.S5.D == 19) {
                                i -= Math.max(0, (am.M(14.0f) + (Math.max(td2Var.Z7, td2Var.b8) + i)) - am.q.x);
                            }
                        } else {
                            f2 = 1.0f;
                            boolean z6 = td2Var.E6;
                            int i22 = td2Var.P6;
                            if (z6) {
                                M = am.M(12.0f) + i22;
                                extraTextX = td2Var.getExtraTextX();
                            } else {
                                M = am.M(td2Var.J ? 12.0f : 18.0f) + i22;
                                extraTextX = td2Var.getExtraTextX();
                            }
                            i = M + extraTextX;
                        }
                        M2 = ((int) (i + ae2Var2.h0)) - am.M(1.33f);
                        int i23 = td2Var.p0;
                        X1 = ae2Var2.s2 ? am.X1(ae2Var2.L1, ae2Var2.r2, i23) : i23;
                        f3 = M2;
                        i3 = (int) (backgroundDrawableRight - f3);
                        int i24 = td2Var.V1;
                        if (ae2Var2 == null && ae2Var2.J1) {
                            i4 = M2;
                            i24 = am.X1(ae2Var2.L1, ae2Var2.I1, i24);
                        } else {
                            i4 = M2;
                        }
                        int i25 = i24;
                        ui9Var = td2Var.q8;
                        if (ui9Var == null) {
                            ui9Var = new ui9(td2Var);
                            td2Var.q8 = ui9Var;
                        }
                        jwb.Y2.setColor(ui9Var.a(td2Var.S5, td2Var.ya, td2Var.za, td2Var.fc, 3));
                        ui9 ui9Var3 = td2Var.q8;
                        byte b7 = td2Var.x2;
                        ui9Var3.r = (b7 != 23 || b7 == 24 || b7 == 28) ? 0.5f : f2;
                        boolean z7 = (td2Var.S5.r4() || td2Var.w1) ? false : true;
                        boolean z8 = !(!z7 || !td2Var.t2 || (b = td2Var.x2) == 26 || b == 9 || b == 2 || b == 13 || b == 11 || b == 25 || b == 1 || b == 29 || b == 18 || b == 22) || ((b = td2Var.x2) == 6 && this.j != 0);
                        boolean z9 = z7 && (!td2Var.t2 || b == 9 || b == 2 || b == 11 || b == 25 || b == 13 || b == 1 || b == 29 || b == 18 || b == 22 || b == 32 || td2Var.w1 || b == 26);
                        nd2 nd2Var = td2Var.hb;
                        z = nd2Var == null && nd2Var.o1(td2Var, 2);
                        if (!td2Var.T1 || td2Var.S5.w3() || td2Var.S5.G4()) {
                            f4 = f;
                            i5 = i3;
                            i6 = X1;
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
                                f31 = 2.0f;
                                this.w = new e61(td2Var, 2.0f, 2.0f);
                            } else {
                                f31 = 2.0f;
                            }
                            canvas2.save();
                            float f36 = f31;
                            float a = this.w.a(0.01f);
                            canvas2.scale(a, a, (i3 / f36) + f3, ((i25 + (td2Var.t2 ? am.M(42.0f) : 0)) / f36) + X1);
                            RectF rectF6 = am.P;
                            rectF6.set(f3, X1 - am.M(6.0f), i4 + i3, X1 + i25 + (td2Var.t2 ? am.M(42.0f) : 0));
                            td2Var.q8.o(z);
                            float floor = (float) Math.floor(uma.T0 / (td2Var.S5.r4() ? f36 : 3.0f));
                            ui9 ui9Var4 = td2Var.q8;
                            if (z8) {
                                boolean z10 = ae2Var2.t1;
                                boolean z11 = td2Var.w1;
                                if (z10) {
                                    f34 = ae2Var2.L1;
                                    if (!z11) {
                                        f34 = f2 - f34;
                                    }
                                } else {
                                    f34 = z11 ? f2 : 0.0f;
                                }
                                float f37 = f2 - f34;
                                f32 = floor;
                                float M5 = am.M(18.0f) + gmVar2.O0;
                                StaticLayout staticLayout = td2Var.f2;
                                if (staticLayout != null) {
                                    f35 = f37;
                                    i21 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1);
                                } else {
                                    f35 = f37;
                                    i21 = 0;
                                }
                                f33 = (M5 + i21) * f35;
                            } else {
                                f32 = floor;
                                f33 = 0.0f;
                            }
                            ui9Var4.j(f33);
                            i6 = X1;
                            f5 = f3;
                            z2 = z;
                            rectF = rectF4;
                            i7 = i4;
                            i5 = i3;
                            float f38 = f32;
                            f6 = 10.0f;
                            ui9Var4.c(f38, f32, f32, f, canvas, rectF6);
                            int i26 = td2Var.q8.x;
                            pg0 pg0Var = this.x;
                            if (pg0Var == null) {
                                td2Var.gb = i26;
                                pg0 Y = jwb.Y(i26, 0, 0);
                                this.x = Y;
                                Y.setCallback(td2Var);
                                jwb.F1(this.x, 3.0f, 6.0f, 6.0f, 3.0f);
                                this.x.setCallback(td2Var);
                            } else if (td2Var.gb != i26) {
                                td2Var.gb = i26;
                                jwb.H1(pg0Var, i26, true);
                            }
                            i8 = 0;
                            this.x.setBounds((int) rectF6.left, (int) rectF6.top, (int) rectF6.right, (int) rectF6.bottom);
                            this.x.draw(canvas);
                            td2Var.q8.f(canvas, rectF6, f);
                            b2 = 1;
                            td2Var.q8.g(f38, f38, f38, f, canvas, rectF6);
                            f4 = f;
                            canvas2 = canvas;
                            z3 = true;
                        }
                        if (td2Var.N1 || !z7) {
                            i9 = i6;
                            f7 = 1.0f;
                            i10 = i9;
                        } else {
                            int M6 = i5 - am.M(17.0f);
                            if (td2Var.w1) {
                                gmVar2.L0 = ((i7 + i5) - gmVar2.N0) - am.M(6.0f);
                                gmVar2.M0 = 0.0f;
                                i9 = i6;
                            } else {
                                gmVar2.L0 = (td2Var.T1 ? -am.M(6.3f) : am.M(f6)) + i7;
                                i9 = i6;
                                gmVar2.M0 = i9;
                            }
                            if (ae2Var2 == null || !ae2Var2.t1) {
                                f30 = 2.0f;
                                if (!td2Var.w1 && (b6 = td2Var.L1) != 7 && b6 != b2) {
                                    gmVar2.l0(M6);
                                }
                            } else {
                                if (!td2Var.w1 && td2Var.L1 != b2) {
                                    gmVar2.l0((int) am.U1(ae2Var2.p1, M6, ae2Var2.L1));
                                }
                                gmVar2.L0 = am.U1(ae2Var2.r1, gmVar2.r(), ae2Var2.L1) - (gmVar2.N0 / 2.0f);
                                f30 = 2.0f;
                                gmVar2.M0 = am.U1(ae2Var2.s1, gmVar2.s(), ae2Var2.L1) - (gmVar2.O0 / 2.0f);
                            }
                            if (!td2Var.w1 && td2Var.x1) {
                                int M7 = am.M(48.0f);
                                float f39 = M7;
                                float f40 = f30;
                                int y = (int) kq1.y(gmVar2.N0, f39, f40, gmVar2.L0);
                                td2Var.M3 = y;
                                int y2 = (int) kq1.y(gmVar2.O0, f39, f40, gmVar2.M0);
                                td2Var.N3 = y2;
                                radialProgress2.p(y, y2, y + M7, y2 + M7);
                            }
                            if (td2Var.Nb && MediaController.y().I(td2Var.S5) && (fyVar2 = MediaController.y().M0) != null && fyVar2.d && canvas2.isHardwareAccelerated()) {
                                td2Var.zb = true;
                                td2Var.U9 = true;
                            } else {
                                nd2 nd2Var2 = td2Var.hb;
                                if (nd2Var2 == null || nd2Var2.J1() == null || !td2Var.hb.J1().g(td2Var)) {
                                    f7 = 1.0f;
                                    if (f4 != 1.0f) {
                                        gmVar2.setAlpha(f4);
                                        if (td2Var.v()) {
                                            td2Var.zb = gmVar2.g(canvas2);
                                        } else {
                                            td2Var.zb = true;
                                        }
                                        if (td2Var.S5.u2()) {
                                            imageReceiver4.setAlpha(f4);
                                            td2Var.O0(canvas2);
                                            imageReceiver4.setAlpha(1.0f);
                                        }
                                        gmVar2.setAlpha(1.0f);
                                    } else {
                                        if (td2Var.v()) {
                                            td2Var.zb = gmVar2.g(canvas2);
                                        } else {
                                            td2Var.zb = true;
                                        }
                                        if (td2Var.S5.u2()) {
                                            td2Var.O0(canvas2);
                                        }
                                    }
                                    i10 = (int) (gmVar2.O0 + am.M(6.0f) + i9);
                                }
                            }
                            f7 = 1.0f;
                            i10 = (int) (gmVar2.O0 + am.M(6.0f) + i9);
                        }
                        if (td2Var.f2 == null) {
                            if (td2Var.g2 != null) {
                                i10 += am.M(f7);
                            }
                            int M8 = i10 - am.M(f7);
                            int alpha = jwb.Y2.getAlpha();
                            f8 = f7;
                            if (f4 != f7) {
                                jwb.Y2.setAlpha((int) (alpha * f4));
                            }
                            canvas2.save();
                            if (Math.abs(td2Var.c2) > f8) {
                                f29 = ((i5 - am.M(td2Var.T1 ? 0.0f : 20.0f)) - td2Var.e2) - td2Var.c2;
                            } else {
                                f29 = 0.0f;
                            }
                            float f41 = f5;
                            float M9 = f29 + (td2Var.T1 ? i8 : am.M(f6)) + f41;
                            i11 = M8;
                            canvas2.translate(M9, i10 - am.M(f8));
                            td2Var.f2.draw(canvas2);
                            canvas2.restore();
                            if (td2Var.g2 != null) {
                                float M10 = M9 + td2Var.d2 + am.M(12.0f);
                                td2Var.j2 = M10;
                                td2Var.k2 = i10;
                                i20 = i10;
                                f5 = f41;
                                rectF5.set(M10 - am.M(6.0f), td2Var.k2 - am.M(2.0f), td2Var.j2 + td2Var.h2 + am.M(6.0f), td2Var.k2 + td2Var.i2 + am.M(2.0f));
                                e61 e61Var = td2Var.m2;
                                if (e61Var == null) {
                                    e61Var = new e61(td2Var);
                                    td2Var.m2 = e61Var;
                                }
                                float a2 = e61Var.a(0.1f);
                                int i27 = a2 != f8 ? 1 : i8;
                                if (i27 != 0) {
                                    canvas2.save();
                                    canvas2.scale(a2, a2, rectF5.centerX(), rectF5.centerY());
                                }
                                jwb.M2.setColor(jwb.Y2.getColor());
                                int alpha2 = jwb.M2.getAlpha();
                                jwb.M2.setAlpha((int) (alpha * 0.11f));
                                int i28 = i27;
                                canvas2.drawRoundRect(rectF5, rectF5.height(), rectF5.height(), jwb.M2);
                                jwb.M2.setAlpha(alpha2);
                                jwb.c3.setColor(jwb.Y2.getColor());
                                jwb.c3.setAlpha(jwb.Y2.getAlpha());
                                canvas2.save();
                                canvas2.translate(td2Var.j2, td2Var.k2);
                                td2Var.g2.draw(canvas2);
                                canvas2.restore();
                                if (i28 != 0) {
                                    canvas2.restore();
                                }
                            } else {
                                i20 = i10;
                                f5 = f41;
                            }
                            i10 = td2Var.f2.getLineBottom(r2.getLineCount() - 1) + i20;
                            jwb.Y2.setAlpha(alpha);
                        } else {
                            f8 = f7;
                            i11 = i8;
                        }
                        if ((!td2Var.S1 || td2Var.T1) && td2Var.S5.Y5(ae2Var2) != 0) {
                            i9 = gp9.w(4.0f, td2Var.S5.Y5(ae2Var2), i9);
                            i10 = gp9.w(4.0f, td2Var.S5.Y5(ae2Var2), i10);
                        }
                        int i29 = i9;
                        if (td2Var.N1 && z8) {
                            if (td2Var.w1) {
                                float f42 = (ae2Var2 == null || !ae2Var2.t1) ? 1.0f : ae2Var2.L1;
                                if (i10 != i29) {
                                    i10 = (int) ((am.M(2.0f) * f42) + i10);
                                }
                                int M11 = i5 - am.M(17.0f);
                                f9 = 4.0f;
                                if (td2Var.w1 || td2Var.x2 != 17) {
                                    f25 = f42;
                                    i12 = i7;
                                    imageReceiver3 = imageReceiver4;
                                    f10 = f6;
                                    i18 = i29;
                                    f26 = 0.0f;
                                } else {
                                    Rect rect = am.Q;
                                    int M12 = am.M(f6) + i7;
                                    imageReceiver3 = imageReceiver4;
                                    float f43 = f6;
                                    i18 = i29;
                                    f10 = f43;
                                    rect.set(M12, i10, gp9.w(f43, i7, M11), ((int) gmVar2.O0) + i10);
                                    RectF rectF7 = am.P;
                                    rectF7.set(rect);
                                    if (this.b == null) {
                                        TLRPC.PhotoSize photoSize = td2Var.g4;
                                        if (photoSize == null || photoSize.gradientTopColor == 0 || photoSize.gradientBottomColor == 0) {
                                            f25 = f42;
                                            i12 = i7;
                                            if (gmVar2.n() != null) {
                                                int[] b8 = ese.b(gmVar2.n(), jwb.j1());
                                                this.b = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, b8);
                                                TLRPC.PhotoSize photoSize2 = td2Var.g4;
                                                if (photoSize2 != null) {
                                                    photoSize2.gradientTopColor = b8[i8];
                                                    photoSize2.gradientBottomColor = b8[1];
                                                }
                                            }
                                        } else {
                                            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                            f25 = f42;
                                            TLRPC.PhotoSize photoSize3 = td2Var.g4;
                                            i12 = i7;
                                            this.b = new GradientDrawable(orientation, new int[]{photoSize3.gradientTopColor, photoSize3.gradientBottomColor});
                                        }
                                    } else {
                                        f25 = f42;
                                        i12 = i7;
                                    }
                                    if (this.b != null) {
                                        canvas2.save();
                                        Path path = td2Var.X9;
                                        if (path != null) {
                                            path.rewind();
                                        } else {
                                            td2Var.X9 = new Path();
                                        }
                                        td2Var.X9.addRoundRect(rectF7, am.M(4.0f), am.M(4.0f), Path.Direction.CW);
                                        canvas2.clipPath(td2Var.X9);
                                        this.b.setBounds(rect);
                                        this.b.draw(canvas2);
                                        canvas2.restore();
                                    }
                                    f26 = (((td2Var.C2 - gmVar2.N0) - am.M(f10)) - (ae2Var2 == null ? 0.0f : td2Var.S5.P3() ? ae2Var2.h0 : -ae2Var2.i0)) / 2.0f;
                                }
                                if (td2Var.z2 != 0) {
                                    float M13 = am.M(f10) + i12;
                                    gmVar2.L0 = kq1.y(this.r, gmVar2.N0, 2.0f, f26 + M13);
                                    float f44 = i10;
                                    gmVar2.M0 = f44;
                                    rectF5.set(M13, f44, r5 + r10, gmVar2.x());
                                    jwb.M2.setColor(vo2.o(td2Var.z2, (int) (f4 * 255.0f)));
                                    canvas2.drawRoundRect(rectF5, am.M(4.0f), am.M(4.0f), jwb.M2);
                                } else {
                                    gmVar2.L0 = f26 + f5 + am.M(f10);
                                    gmVar2.M0 = i10;
                                }
                                if (td2Var.x2 != 17) {
                                    if (ae2Var2 != null && ae2Var2.t1) {
                                        if (!td2Var.w1 && td2Var.L1 != 1) {
                                            gmVar2.l0((int) am.U1(ae2Var2.p1, M11, ae2Var2.L1));
                                        }
                                        gmVar2.L0 = am.U1(ae2Var2.r1, gmVar2.r(), ae2Var2.L1) - (gmVar2.N0 / 2.0f);
                                        gmVar2.M0 = am.U1(ae2Var2.s1, gmVar2.s(), ae2Var2.L1) - (gmVar2.O0 / 2.0f);
                                    } else if (!td2Var.w1 && td2Var.L1 != 1) {
                                        gmVar2.l0(M11);
                                    }
                                }
                                if (this.j != 0) {
                                    rectF5.set(gmVar2.L0, gmVar2.M0, gmVar2.w(), gmVar2.x());
                                    if (this.l == 0) {
                                        f12 = 0.0f;
                                        jwb.M2.setShader(null);
                                        jwb.M2.setColor(this.j);
                                        if (f4 != 1.0f) {
                                            jwb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.m == 0) {
                                        f12 = 0.0f;
                                        LinearGradient linearGradient = this.p;
                                        if (linearGradient == null) {
                                            Rect d = gf0.d(gf0.c(am.t1(this.o, i8)), (int) rectF5.width(), (int) rectF5.height());
                                            linearGradient = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{this.j, this.l}, (float[]) null, Shader.TileMode.CLAMP);
                                            this.p = linearGradient;
                                        }
                                        jwb.M2.setShader(linearGradient);
                                        if (f4 != 1.0f) {
                                            jwb.M2.setAlpha((int) (f4 * 255.0f));
                                        }
                                    } else if (this.q == null) {
                                        xm7 xm7Var = new xm7(this.j, this.l, this.m, this.n);
                                        this.q = xm7Var;
                                        f12 = 0.0f;
                                        if (this.k < 0.0f) {
                                            gmVar2.W(xm7Var.h);
                                        }
                                        if (!gmVar2.D()) {
                                            xm7 xm7Var2 = this.q;
                                            xm7Var2.U = am.M(4.0f);
                                            xm7Var2.h();
                                        }
                                    } else {
                                        f12 = 0.0f;
                                    }
                                    xm7 xm7Var3 = this.q;
                                    if (xm7Var3 != null) {
                                        xm7Var3.setBounds((int) rectF5.left, (int) rectF5.top, (int) rectF5.right, (int) rectF5.bottom);
                                        this.q.draw(canvas2);
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                    } else if (td2Var.z2 != 0) {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRect(gmVar2.L0, gmVar2.M0, gmVar2.w(), gmVar2.x(), jwb.M2);
                                    } else {
                                        i19 = i10;
                                        i13 = i18;
                                        i14 = i5;
                                        f27 = f25;
                                        canvas2.drawRoundRect(rectF5, am.M(4.0f), am.M(4.0f), jwb.M2);
                                    }
                                    jwb.M2.setShader(null);
                                    jwb.M2.setAlpha(ru7.d4);
                                } else {
                                    i19 = i10;
                                    i13 = i18;
                                    i14 = i5;
                                    f27 = f25;
                                    f12 = 0.0f;
                                }
                                if (td2Var.N1 && td2Var.t2 && td2Var.x2 != 9) {
                                    if (td2Var.x1) {
                                        int M14 = am.M(48.0f);
                                        float f45 = M14;
                                        f11 = 2.0f;
                                        int y3 = (int) kq1.y(gmVar2.N0, f45, 2.0f, gmVar2.L0);
                                        td2Var.M3 = y3;
                                        int y4 = (int) kq1.y(gmVar2.O0, f45, 2.0f, gmVar2.M0);
                                        td2Var.N3 = y4;
                                        radialProgress2.p(y3, y4, y3 + M14, M14 + y4);
                                    } else {
                                        f11 = 2.0f;
                                    }
                                    nd2 nd2Var3 = td2Var.hb;
                                    if (nd2Var3 != null && nd2Var3.J1() != null && td2Var.hb.J1().g(td2Var)) {
                                        imageReceiver = imageReceiver3;
                                    } else if (f4 != 1.0f) {
                                        gmVar2.setAlpha(f4);
                                        if (td2Var.v()) {
                                            td2Var.zb = gmVar2.g(canvas2);
                                        } else {
                                            td2Var.zb = true;
                                        }
                                        imageReceiver = imageReceiver3;
                                        if (td2Var.S5.u2()) {
                                            imageReceiver.setAlpha(f4);
                                            td2Var.O0(canvas2);
                                            f28 = 1.0f;
                                            imageReceiver.setAlpha(1.0f);
                                        } else {
                                            f28 = 1.0f;
                                        }
                                        gmVar2.setAlpha(f28);
                                    } else {
                                        imageReceiver = imageReceiver3;
                                        if (td2Var.v()) {
                                            td2Var.zb = gmVar2.g(canvas2);
                                        } else {
                                            td2Var.zb = true;
                                        }
                                        if (td2Var.S5.u2()) {
                                            td2Var.O0(canvas2);
                                        }
                                    }
                                } else {
                                    imageReceiver = imageReceiver3;
                                    f11 = 2.0f;
                                }
                                if (ae2Var2 == null || !ae2Var2.h) {
                                    f13 = 6.0f;
                                    v = gp9.v(gmVar2.O0, am.M(6.0f), f27, i19);
                                } else {
                                    f13 = 6.0f;
                                    v = gp9.v(ae2Var2.q0, am.M(6.0f), f27, i19);
                                }
                                i10 = (int) v;
                                if (td2Var.S5.P3()) {
                                    TextPaint textPaint = jwb.Y2;
                                    int i30 = jwb.Wc;
                                    f14 = f11;
                                    int i31 = (int) (f4 * 255.0f);
                                    textPaint.setColor(vo2.o(td2Var.c2(i30), i31));
                                    jwb.Z2.setColor(vo2.o(td2Var.c2(i30), i31));
                                } else {
                                    f14 = f11;
                                    TextPaint textPaint2 = jwb.Y2;
                                    int i32 = jwb.Vc;
                                    int i33 = (int) (f4 * 255.0f);
                                    textPaint2.setColor(vo2.o(td2Var.c2(i32), i33));
                                    jwb.Z2.setColor(vo2.o(td2Var.c2(i32), i33));
                                }
                                if (td2Var.n2 != null) {
                                    if (i10 != i13) {
                                        i10 += am.M(f9);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - am.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(am.M(f10) + i12 + (Math.abs(this.g) > 1 ? ((i14 - am.M(20.0f)) - this.f) - this.g : 0), (i10 - am.M(3.0f)) + (!ae2Var2.s2 ? (-ae2Var2.k0) + ae2Var2.j0 : f12));
                                    TextPaint paint = td2Var.n2.getPaint();
                                    int alpha3 = paint.getAlpha();
                                    paint.setAlpha((int) (alpha3 * f4));
                                    td2Var.n2.draw(canvas2);
                                    paint.setAlpha(alpha3);
                                    canvas2.restore();
                                    i10 += td2Var.n2.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (this.i != null) {
                                    if (i10 != i13) {
                                        i10 += am.M(f14);
                                    }
                                    if (i11 == 0) {
                                        i11 = i10 - am.M(1.0f);
                                    }
                                    canvas2.save();
                                    canvas2.translate(am.M(f10) + i12 + (Math.abs(this.e) > 1 ? ((i14 - am.M(20.0f)) - this.d) - this.e : 0), (i10 - am.M(3.0f)) + (!ae2Var2.s2 ? (-ae2Var2.k0) + ae2Var2.j0 : f12));
                                    TextPaint paint2 = this.i.getPaint();
                                    int alpha4 = paint2.getAlpha();
                                    paint2.setAlpha((int) (alpha4 * f4));
                                    this.i.draw(canvas2);
                                    paint2.setAlpha(alpha4);
                                    canvas2.restore();
                                    i10 += this.i.getLineBottom(r4.getLineCount() - 1);
                                }
                                if (td2Var.o2 != null) {
                                    if (i10 != i13) {
                                        i10 += am.M(f14);
                                    }
                                    int i34 = i10;
                                    if (i11 == 0) {
                                        i11 = i34 - am.M(1.0f);
                                    }
                                    td2Var.X1 = i34 - am.M(3.0f);
                                    canvas2.save();
                                    canvas2.translate(am.M(f10) + i12 + (Math.abs(td2Var.b2) > 1 ? ((i14 - am.M(20.0f)) - td2Var.a2) - td2Var.b2 : 0), td2Var.X1 + (!ae2Var2.s2 ? (-ae2Var2.k0) + ae2Var2.j0 : f12));
                                    if (td2Var.x0 == -10 && td2Var.w4.g(canvas2)) {
                                        td2Var.invalidate();
                                    }
                                    td2Var.p1(canvas2, -2);
                                    nd2 nd2Var4 = td2Var.hb;
                                    if (nd2Var4 != null && nd2Var4.l2() != null && td2Var.getDelegate().l2().y(td2Var.S5)) {
                                        td2Var.hb.l2().X(td2Var.S5.P3(), td2Var.o2, canvas2);
                                    }
                                    TextPaint paint3 = td2Var.o2.getPaint();
                                    if (z3 && (ca7Var = td2Var.S5) != null && !ca7Var.P3() && (ui9Var2 = td2Var.q8) != null) {
                                        paint3.linkColor = ui9Var2.h();
                                    }
                                    int alpha5 = paint3.getAlpha();
                                    paint3.setAlpha((int) (alpha5 * f4));
                                    td2Var.o2.draw(canvas2);
                                    paint3.setAlpha(alpha5);
                                    StaticLayout staticLayout2 = td2Var.o2;
                                    imageReceiver2 = imageReceiver;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    ae2Var = ae2Var2;
                                    gmVar = gmVar2;
                                    an.drawAnimatedEmojis(canvas2, staticLayout2, td2Var.Ra, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, td2Var.N1(1, staticLayout2.getPaint().getColor()));
                                    canvas2.restore();
                                    paint3.linkColor = td2Var.c2(td2Var.S5.P3() ? jwb.Yc : jwb.Xc);
                                    i10 = td2Var.o2.getLineBottom(r2.getLineCount() - 1) + i34;
                                } else {
                                    imageReceiver2 = imageReceiver;
                                    ae2Var = ae2Var2;
                                    i15 = i14;
                                    rectF2 = rectF5;
                                    i16 = saveCount;
                                    gmVar = gmVar2;
                                }
                                int i35 = i11;
                                if (td2Var.N1 || !z9) {
                                    f15 = f;
                                    f16 = f14;
                                } else {
                                    if (i10 != i13) {
                                        i10 += am.M(f14);
                                    }
                                    int M15 = i15 - am.M(17.0f);
                                    if (td2Var.w1) {
                                        gmVar.L0 = ((i12 + i15) - gmVar.N0) - am.M(f13);
                                        gmVar.M0 = i35;
                                    } else {
                                        gmVar.L0 = i12 + (td2Var.T1 ? -am.M(6.3f) : am.M(f10));
                                        gmVar.M0 = i10;
                                    }
                                    if (ae2Var != null && ae2Var.t1) {
                                        if (!td2Var.w1 && td2Var.L1 != 1) {
                                            gmVar.l0((int) am.U1(ae2Var.p1, M15, ae2Var.L1));
                                        }
                                        gmVar.L0 = am.U1(ae2Var.r1, gmVar.r(), ae2Var.L1) - (gmVar.N0 / f14);
                                        gmVar.M0 = am.U1(ae2Var.s1, gmVar.s(), ae2Var.L1) - (gmVar.O0 / f14);
                                    } else if (!td2Var.w1 && (b5 = td2Var.L1) != 7 && b5 != 1) {
                                        gmVar.l0(M15);
                                    }
                                    if (td2Var.w1 || !td2Var.x1) {
                                        f16 = f14;
                                    } else {
                                        int M16 = am.M(48.0f);
                                        float f46 = M16;
                                        f16 = f14;
                                        int y5 = (int) kq1.y(gmVar.N0, f46, f16, gmVar.L0);
                                        td2Var.M3 = y5;
                                        int y6 = (int) kq1.y(gmVar.O0, f46, f16, gmVar.M0);
                                        td2Var.N3 = y6;
                                        radialProgress2.p(y5, y6, y5 + M16, M16 + y6);
                                    }
                                    if (td2Var.Nb && MediaController.y().I(td2Var.S5) && (fyVar = MediaController.y().M0) != null && fyVar.d && canvas2.isHardwareAccelerated()) {
                                        td2Var.zb = true;
                                        td2Var.U9 = true;
                                    } else {
                                        nd2 nd2Var5 = td2Var.hb;
                                        if (nd2Var5 == null || nd2Var5.J1() == null || !td2Var.hb.J1().g(td2Var)) {
                                            f15 = f;
                                            if (f != 1.0f) {
                                                gmVar.setAlpha(f15);
                                                if (td2Var.v()) {
                                                    td2Var.zb = gmVar.g(canvas2);
                                                } else {
                                                    td2Var.zb = true;
                                                }
                                                if (td2Var.S5.u2()) {
                                                    ImageReceiver imageReceiver5 = imageReceiver2;
                                                    imageReceiver5.setAlpha(f15);
                                                    td2Var.O0(canvas2);
                                                    f24 = 1.0f;
                                                    imageReceiver5.setAlpha(1.0f);
                                                } else {
                                                    f24 = 1.0f;
                                                }
                                                gmVar.setAlpha(f24);
                                            } else {
                                                if (td2Var.v()) {
                                                    td2Var.zb = gmVar.g(canvas2);
                                                } else {
                                                    td2Var.zb = true;
                                                }
                                                if (td2Var.S5.u2()) {
                                                    td2Var.O0(canvas2);
                                                }
                                            }
                                        }
                                    }
                                    f15 = f;
                                }
                                b3 = td2Var.L1;
                                if (b3 != 4 || b3 == 2) {
                                    td2Var.O3 = (int) (gmVar.L0 + am.M(8.0f));
                                    int M17 = (int) (gmVar.M0 + am.M(8.0f));
                                    td2Var.P3 = M17;
                                    RadialProgress2 radialProgress22 = td2Var.Q0;
                                    int i36 = td2Var.O3;
                                    radialProgress22.p(i36, M17, am.M(24.0f) + i36, am.M(24.0f) + td2Var.P3);
                                }
                                Paint e2 = td2Var.e2("paintChatTimeBackground");
                                if (this.h == null && gmVar.R0) {
                                    int M18 = (int) (((gmVar.L0 + gmVar.N0) - am.M(8.0f)) - this.c);
                                    f17 = 8.0f;
                                    int M19 = (int) ((gmVar.M0 + gmVar.O0) - am.M(19.0f));
                                    f19 = 19.0f;
                                    f21 = 14.5f;
                                    f20 = 1.5f;
                                    f18 = f16;
                                    rectF3 = rectF2;
                                    rectF3.set(M18 - am.M(f9), M19 - am.M(1.5f), am.M(f9) + this.c + M18, am.M(14.5f) + M19);
                                    int alpha6 = e2.getAlpha();
                                    e2.setAlpha((int) (alpha6 * td2Var.n4));
                                    jwb.J2.setAlpha((int) (td2Var.n4 * 255.0f));
                                    canvas2.drawRoundRect(rectF3, am.M(f9), am.M(f9), e2);
                                    e2.setAlpha(alpha6);
                                    canvas2.save();
                                    canvas2.translate(M18, M19);
                                    this.h.draw(canvas2);
                                    canvas2.restore();
                                    jwb.J2.setAlpha(ru7.d4);
                                } else {
                                    f17 = 8.0f;
                                    f18 = f16;
                                    f19 = 19.0f;
                                    f20 = 1.5f;
                                    rectF3 = rectF2;
                                    f21 = 14.5f;
                                }
                                if (td2Var.p2 != null && ((!(z5 = td2Var.N1) || gmVar.R0) && td2Var.z2 == 0)) {
                                    if (td2Var.S1 && !td2Var.T1 && td2Var.L1 != 8) {
                                        i17 = (int) (((gmVar.L0 + gmVar.N0) - am.M(f17)) - td2Var.Y1);
                                        i10 = (int) ((gmVar.M0 + gmVar.O0) - am.M(f19));
                                        rectF3.set(i17 - am.M(f9), i10 - am.M(f20), am.M(f9) + td2Var.Y1 + i17, am.M(f21) + i10);
                                        canvas2.drawRoundRect(rectF3, am.M(f9), am.M(f9), td2Var.e2("paintChatTimeBackground"));
                                    } else if (z5) {
                                        i17 = i12;
                                    } else {
                                        int M20 = (int) (gmVar.L0 + am.M(8.5f));
                                        i10 = (int) (gmVar.M0 + am.M(f13));
                                        rectF3.set(M20 - am.M(f9), i10 - am.M(f20), am.M(f9) + td2Var.Y1 + M20, am.M(td2Var.L1 == 8 ? f21 : 16.5f) + i10);
                                        canvas2.drawRoundRect(rectF3, am.M(f9), am.M(f9), e2);
                                        i17 = M20;
                                    }
                                    canvas2.save();
                                    canvas2.translate(i17, i10);
                                    if (td2Var.T1) {
                                        if (td2Var.N1) {
                                            jwb.L2.setColor(td2Var.c2(jwb.Ad));
                                        } else if (td2Var.S5.P3()) {
                                            jwb.L2.setColor(td2Var.c2(jwb.Wc));
                                        } else {
                                            jwb.L2.setColor(td2Var.c2(jwb.Vc));
                                        }
                                    }
                                    td2Var.p2.draw(canvas2);
                                    canvas2.restore();
                                }
                                td2Var.D1(canvas2, td2Var.q8.h());
                                int i37 = i12;
                                td2Var.O.b(canvas2, td2Var.jb, i37, td2Var.fc);
                                td2Var.P.b(canvas2, td2Var.jb, i37, td2Var.fc);
                                if (td2Var.t2) {
                                    if (td2Var.S5.P3()) {
                                        int c2 = td2Var.c2(jwb.Ob);
                                        if (td2Var.o8 == null) {
                                            if (td2Var.x2 == 27) {
                                                d2 = td2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                td2Var.o8 = d2;
                                            } else {
                                                d2 = td2Var.d2("drawableMsgOutInstant");
                                                td2Var.o8 = d2;
                                            }
                                            td2Var.n8 = c2;
                                            d2.setColorFilter(new PorterDuffColorFilter(c2, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (td2Var.n8 != c2) {
                                            Drawable drawable2 = td2Var.o8;
                                            td2Var.n8 = c2;
                                            drawable2.setColorFilter(new PorterDuffColorFilter(c2, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = td2Var.o8;
                                        jwb.M2.setColor(c2);
                                        jwb.Y1.setColor(jwb.r1(0.1f, c2));
                                        pg6 pg6Var2 = this.s;
                                        if (pg6Var2 != null) {
                                            pg6Var2.g(jwb.r1(0.1f, c2), jwb.r1(0.3f, c2), jwb.r1(0.3f, c2), jwb.r1(1.2f, c2));
                                        }
                                    } else {
                                        int c22 = td2Var.c2(jwb.Bd);
                                        if (td2Var.q8 != null && !td2Var.S5.G4()) {
                                            c22 = td2Var.q8.h();
                                        }
                                        if (td2Var.o8 == null) {
                                            byte b9 = td2Var.x2;
                                            if (b9 == 16) {
                                                mutate = td2Var.getContext().getResources().getDrawable(R.drawable.mini_external_link).mutate();
                                                td2Var.o8 = mutate;
                                            } else if (b9 == 27) {
                                                mutate = td2Var.getContext().getResources().getDrawable(R.drawable.mini_call_join).mutate();
                                                td2Var.o8 = mutate;
                                            } else {
                                                mutate = td2Var.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                                                td2Var.o8 = mutate;
                                            }
                                            td2Var.n8 = c22;
                                            mutate.setColorFilter(new PorterDuffColorFilter(c22, PorterDuff.Mode.SRC_IN));
                                        }
                                        if (td2Var.n8 != c22) {
                                            Drawable drawable3 = td2Var.o8;
                                            td2Var.n8 = c22;
                                            drawable3.setColorFilter(new PorterDuffColorFilter(c22, PorterDuff.Mode.SRC_IN));
                                        }
                                        drawable = td2Var.o8;
                                        jwb.M2.setColor(c22);
                                        jwb.Y1.setColor(jwb.r1(0.1f, c22));
                                        pg6 pg6Var3 = this.s;
                                        if (pg6Var3 != null) {
                                            pg6Var3.g(jwb.r1(0.1f, c22), jwb.r1(0.3f, c22), jwb.r1(0.3f, c22), jwb.r1(1.2f, c22));
                                        }
                                    }
                                    Drawable drawable4 = drawable;
                                    if (z3) {
                                        int M21 = am.M(14.0f) + i13 + i25;
                                        int alpha7 = jwb.M2.getAlpha();
                                        jwb.M2.setAlpha((int) (alpha7 * 0.18f));
                                        canvas.drawRect(am.M(f10) + i37, am.M(f18) + r3, (i37 + i15) - am.M(7.0f), Math.max(1, am.M(0.66f)) + am.M(f18) + r3, jwb.M2);
                                        canvas2 = canvas;
                                        jwb.M2.setAlpha(alpha7);
                                        byte b10 = td2Var.x2;
                                        float M22 = am.M(b10 == 27 ? 20.0f : b10 == 0 ? 15.0f : f12) + td2Var.r2;
                                        float y7 = kq1.y(i15, M22, f18, f5);
                                        byte b11 = td2Var.x2;
                                        if (b11 == 0) {
                                            float M23 = am.M(1.0f) + M21;
                                            int M24 = am.M(9.0f);
                                            int M25 = am.M(13.0f);
                                            if (drawable4 != null) {
                                                int i38 = (int) y7;
                                                int i39 = (int) M23;
                                                drawable4.setBounds(i38, i39, M24 + i38, M25 + i39);
                                            }
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = am.M(15.0f);
                                        } else if (b11 == 27) {
                                            int i40 = (int) y7;
                                            int i41 = M21;
                                            drawable4.setBounds(i40, i41, drawable4.getIntrinsicWidth() + i40, drawable4.getIntrinsicHeight() + i41);
                                            drawable4.setAlpha((int) (f15 * 255.0f));
                                            drawable4.draw(canvas2);
                                            M4 = am.M(20.0f);
                                        } else {
                                            if (b11 == 16) {
                                                y7 -= am.M(11.0f);
                                                float M26 = M22 + y7 + am.M(f9);
                                                float M27 = M21 - am.M(2.0f);
                                                int M28 = am.M(18.0f);
                                                int M29 = am.M(18.0f);
                                                if (drawable4 != null) {
                                                    int i42 = (int) M26;
                                                    int i43 = (int) M27;
                                                    drawable4.setBounds(i42, i43, M28 + i42, M29 + i43);
                                                }
                                                drawable4.setAlpha((int) (f15 * 255.0f));
                                                drawable4.draw(canvas2);
                                            }
                                            if (td2Var.q2 != null) {
                                                canvas2.save();
                                                canvas2.translate(y7 - td2Var.s2, M21);
                                                td2Var.q2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                        }
                                        y7 += M4;
                                        if (td2Var.q2 != null) {
                                        }
                                    } else {
                                        float f47 = f5;
                                        int i44 = i13 + i25;
                                        if (td2Var.S5.G4()) {
                                            f10 = -5.0f;
                                        }
                                        int M30 = am.M(f10) + i44;
                                        pg6 pg6Var4 = this.s;
                                        if (pg6Var4 != null && !z2 && !pg6Var4.c() && !this.s.d()) {
                                            this.s.a();
                                        }
                                        pg6 pg6Var5 = this.s;
                                        if (pg6Var5 == null) {
                                            if (z2) {
                                                pg6 pg6Var6 = new pg6();
                                                this.s = pg6Var6;
                                                pg6Var6.x.setStrokeWidth(am.M(1.25f));
                                                this.s.D = true;
                                            }
                                        } else if (z2 && (pg6Var5.c() || this.s.d())) {
                                            pg6 pg6Var7 = this.s;
                                            f22 = 9.0f;
                                            pg6Var7.b = -1L;
                                            pg6Var7.c = -1L;
                                            RectF rectF8 = rectF;
                                            rectF8.set(f47, M30, td2Var.C2 + i37, am.M(36.0f) + M30);
                                            float a3 = td2Var.G2.a(0.02f);
                                            z4 = a3 == 1.0f;
                                            if (z4) {
                                                canvas2.save();
                                                canvas2.scale(a3, a3, rectF8.centerX(), rectF8.centerY());
                                            }
                                            td2Var.K2[0] = 0;
                                            td2Var.C0(0);
                                            td2Var.I2[0].setBounds(i37, M30, td2Var.C2 + i37, am.M(36.0f) + M30);
                                            td2Var.I2[0].draw(canvas2);
                                            pg6Var = this.s;
                                            if (pg6Var != null || pg6Var.c()) {
                                                f23 = f13;
                                            } else {
                                                this.s.e(rectF8);
                                                f23 = f13;
                                                this.s.j(f23);
                                                this.s.draw(canvas2);
                                                td2Var.invalidate();
                                            }
                                            canvas2.drawRoundRect(rectF8, am.M(f23), am.M(f23), jwb.Y1);
                                            b4 = td2Var.x2;
                                            if (b4 != 0) {
                                                int M31 = ((td2Var.B2 + td2Var.A2) + i37) - am.M(15.0f);
                                                int M32 = am.M(11.5f) + M30;
                                                int M33 = am.M(f22);
                                                int M34 = am.M(13.0f);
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
                                                this.u.setColor(jwb.M2.getColor());
                                                this.u.setStrokeWidth(am.O(1.333f));
                                                Path path2 = this.t;
                                                if (path2 == null) {
                                                    this.t = new Path();
                                                } else {
                                                    path2.rewind();
                                                }
                                                this.t.moveTo(rectF8.right - am.M(11.0f), rectF8.top + am.M(f23));
                                                this.t.lineTo(rectF8.right - am.M(f23), rectF8.top + am.M(f23));
                                                this.t.lineTo(rectF8.right - am.M(f23), rectF8.top + am.M(11.0f));
                                                this.t.moveTo(rectF8.right - am.O(11.66f), rectF8.top + am.M(11.66f));
                                                this.t.lineTo(rectF8.right - am.M(f23), rectF8.top + am.M(f23));
                                                canvas2.drawPath(this.t, this.u);
                                            }
                                            if (td2Var.q2 != null) {
                                                canvas2.save();
                                                canvas2.translate(td2Var.A2 + i37, am.M(10.5f) + M30);
                                                td2Var.q2.draw(canvas2);
                                                canvas2.restore();
                                            }
                                            if (z4) {
                                                canvas2.restore();
                                            }
                                        }
                                        f22 = 9.0f;
                                        RectF rectF82 = rectF;
                                        rectF82.set(f47, M30, td2Var.C2 + i37, am.M(36.0f) + M30);
                                        float a32 = td2Var.G2.a(0.02f);
                                        if (a32 == 1.0f) {
                                        }
                                        if (z4) {
                                        }
                                        td2Var.K2[0] = 0;
                                        td2Var.C0(0);
                                        td2Var.I2[0].setBounds(i37, M30, td2Var.C2 + i37, am.M(36.0f) + M30);
                                        td2Var.I2[0].draw(canvas2);
                                        pg6Var = this.s;
                                        if (pg6Var != null) {
                                        }
                                        f23 = f13;
                                        canvas2.drawRoundRect(rectF82, am.M(f23), am.M(f23), jwb.Y1);
                                        b4 = td2Var.x2;
                                        if (b4 != 0) {
                                        }
                                        if (td2Var.q2 != null) {
                                        }
                                        if (z4) {
                                        }
                                    }
                                }
                                canvas2.restoreToCount(i16);
                            }
                            if (ae2Var2 != null && ae2Var2.t1) {
                                i10 = (int) ah4.A(f8, ae2Var2.L1, (i10 != i29 ? am.M(2.0f) : i8) + ae2Var2.q1 + am.M(6.0f), i10);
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
                        if (td2Var.S5.P3()) {
                        }
                        if (td2Var.n2 != null) {
                        }
                        if (this.i != null) {
                        }
                        if (td2Var.o2 != null) {
                        }
                        int i352 = i11;
                        if (td2Var.N1) {
                        }
                        f15 = f;
                        f16 = f14;
                        b3 = td2Var.L1;
                        if (b3 != 4) {
                        }
                        td2Var.O3 = (int) (gmVar.L0 + am.M(8.0f));
                        int M172 = (int) (gmVar.M0 + am.M(8.0f));
                        td2Var.P3 = M172;
                        RadialProgress2 radialProgress222 = td2Var.Q0;
                        int i362 = td2Var.O3;
                        radialProgress222.p(i362, M172, am.M(24.0f) + i362, am.M(24.0f) + td2Var.P3);
                        Paint e22 = td2Var.e2("paintChatTimeBackground");
                        if (this.h == null) {
                        }
                        f17 = 8.0f;
                        f18 = f16;
                        f19 = 19.0f;
                        f20 = 1.5f;
                        rectF3 = rectF2;
                        f21 = 14.5f;
                        if (td2Var.p2 != null) {
                            if (td2Var.S1) {
                            }
                            if (z5) {
                            }
                            canvas2.save();
                            canvas2.translate(i17, i10);
                            if (td2Var.T1) {
                            }
                            td2Var.p2.draw(canvas2);
                            canvas2.restore();
                        }
                        td2Var.D1(canvas2, td2Var.q8.h());
                        int i372 = i12;
                        td2Var.O.b(canvas2, td2Var.jb, i372, td2Var.fc);
                        td2Var.P.b(canvas2, td2Var.jb, i372, td2Var.fc);
                        if (td2Var.t2) {
                        }
                        canvas2.restoreToCount(i16);
                    }
                    X1 = td2Var.p0 - am.M(2.0f);
                    i2 = td2Var.o0;
                    M3 = am.M(1.0f);
                }
                M2 = M3 + i2;
            }
            f2 = 1.0f;
            f3 = M2;
            i3 = (int) (backgroundDrawableRight - f3);
            int i242 = td2Var.V1;
            if (ae2Var2 == null) {
            }
            i4 = M2;
            int i252 = i242;
            ui9Var = td2Var.q8;
            if (ui9Var == null) {
            }
            jwb.Y2.setColor(ui9Var.a(td2Var.S5, td2Var.ya, td2Var.za, td2Var.fc, 3));
            ui9 ui9Var32 = td2Var.q8;
            byte b72 = td2Var.x2;
            ui9Var32.r = (b72 != 23 || b72 == 24 || b72 == 28) ? 0.5f : f2;
            if (td2Var.S5.r4()) {
            }
            if (!z7) {
            }
            if (z7) {
            }
            nd2 nd2Var6 = td2Var.hb;
            if (nd2Var6 == null) {
            }
            if (td2Var.T1) {
            }
            f4 = f;
            i5 = i3;
            i6 = X1;
            f5 = f3;
            z2 = z;
            rectF = rectF4;
            i7 = i4;
            b2 = 1;
            i8 = 0;
            f6 = 10.0f;
            z3 = false;
            if (td2Var.N1) {
            }
            i9 = i6;
            f7 = 1.0f;
            i10 = i9;
            if (td2Var.f2 == null) {
            }
            if (!td2Var.S1) {
            }
            i9 = gp9.w(4.0f, td2Var.S5.Y5(ae2Var2), i9);
            i10 = gp9.w(4.0f, td2Var.S5.Y5(ae2Var2), i10);
            int i292 = i9;
            if (td2Var.N1) {
                if (td2Var.w1) {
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
            if (td2Var.S5.P3()) {
            }
            if (td2Var.n2 != null) {
            }
            if (this.i != null) {
            }
            if (td2Var.o2 != null) {
            }
            int i3522 = i11;
            if (td2Var.N1) {
            }
            f15 = f;
            f16 = f14;
            b3 = td2Var.L1;
            if (b3 != 4) {
            }
            td2Var.O3 = (int) (gmVar.L0 + am.M(8.0f));
            int M1722 = (int) (gmVar.M0 + am.M(8.0f));
            td2Var.P3 = M1722;
            RadialProgress2 radialProgress2222 = td2Var.Q0;
            int i3622 = td2Var.O3;
            radialProgress2222.p(i3622, M1722, am.M(24.0f) + i3622, am.M(24.0f) + td2Var.P3);
            Paint e222 = td2Var.e2("paintChatTimeBackground");
            if (this.h == null) {
            }
            f17 = 8.0f;
            f18 = f16;
            f19 = 19.0f;
            f20 = 1.5f;
            rectF3 = rectF2;
            f21 = 14.5f;
            if (td2Var.p2 != null) {
            }
            td2Var.D1(canvas2, td2Var.q8.h());
            int i3722 = i12;
            td2Var.O.b(canvas2, td2Var.jb, i3722, td2Var.fc);
            td2Var.P.b(canvas2, td2Var.jb, i3722, td2Var.fc);
            if (td2Var.t2) {
            }
            canvas2.restoreToCount(i16);
        }
    }
}
