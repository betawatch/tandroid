// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ytb extends l4b {
    public float a0;
    public float b0;
    public float c0;
    public final float[] d0;
    final Path e0;
    public final RectF f0;
    public final RectF g0;
    public final RectF h0;
    public final RectF i0;
    public final RectF j0;
    public final SparseArray k0;
    public final /* synthetic */ e l0;
    public final /* synthetic */ kub m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytb(kub kubVar, Context context, e eVar) {
        super(context, null);
        this.m0 = kubVar;
        this.l0 = eVar;
        this.d0 = new float[8];
        this.e0 = new Path();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new SparseArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v6 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        ul8 ul8Var;
        float f3;
        float f4;
        int i2;
        float f5;
        RectF rectF;
        float[] fArr;
        float f6;
        float f7;
        RectF rectF2;
        RectF rectF3;
        float f8;
        float f9;
        float f10;
        float f11;
        job jobVar;
        float f12;
        Paint paint;
        View view;
        job jobVar2;
        fub fubVar;
        eub eubVar;
        xl8 currentPeerView;
        el8 el8Var;
        job jobVar3;
        byte b;
        xl8 x;
        gi9 gi9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        kub kubVar = this.m0;
        RectF rectF4 = kubVar.X;
        hub hubVar = kubVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(lq2.o(-16777216, (int) ((((1.0f - kubVar.Z) * 0.5f) + 0.5f) * kubVar.Y * 255.0f)));
        int i3 = 0;
        if (kubVar.b) {
            boolean z3 = (1.0f - kubVar.Z) * kubVar.Y == 1.0f;
            if (kubVar.N0 != z3) {
                kubVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        xl8 currentPeerView2 = kubVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            ul8 ul8Var2 = currentPeerView2.S0;
            if (kubVar.Y0) {
                ul8Var2.a.getImageReceiver().u0(kubVar.Y == 1.0f, true);
            } else {
                ul8Var2.a.getImageReceiver().u0(true, false);
            }
            if (kubVar.k1) {
                kubVar.k1 = false;
                View view2 = ul8Var2.a;
                gd0 gd0Var = ul8Var2.a;
                f2 = 255.0f;
                z2 = true;
                float f15 = 0.0f;
                float f16 = 0.0f;
                while (view2 != this) {
                    int i4 = i3;
                    if (view2.getParent() == this) {
                        f15 += view2.getLeft();
                        f16 += view2.getTop();
                        f13 = f14;
                    } else {
                        f13 = f14;
                        if (view2.getParent() != kubVar.r0) {
                            f15 += view2.getX();
                            f16 += view2.getY();
                        }
                    }
                    view2 = (View) view2.getParent();
                    i3 = i4;
                    f14 = f13;
                }
                f = f14;
                i = i3;
                rectF6.set(f15, f16, gd0Var.getMeasuredWidth() + f15, gd0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), kubVar.w.getMeasuredWidth(), kubVar.w.getMeasuredHeight());
                kubVar.w.getMatrix().mapRect(rectF6);
                kubVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            ul8Var = ul8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            ul8Var = null;
        }
        kubVar.g1.setAlpha(f - kubVar.Z);
        if (kubVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(kubVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        kubVar.r0.setHorizontalProgressToDismiss((kubVar.b0 / kubVar.w.getMeasuredWidth()) * kubVar.Y);
        if (kubVar.R != 0.0f || kubVar.S != 0.0f) {
            float f18 = kubVar.Y;
            if (f18 != 1.0f) {
                if (kubVar.K0 && kubVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(le9.e(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    kubVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    kubVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!kubVar.K0 || hubVar == null || hubVar.c == null) {
                    rectF = rectF6;
                } else {
                    ztb ztbVar = kubVar.w;
                    rectF = rectF6;
                    ztbVar.setAlpha(ztbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                ztb ztbVar2 = kubVar.w;
                float left = (kubVar.R - ztbVar2.getLeft()) - (kubVar.w.getMeasuredWidth() / 2.0f);
                float f19 = kubVar.Y;
                ztbVar2.setTranslationX((kubVar.b0 * f19) + ((1.0f - f19) * left));
                ztb ztbVar3 = kubVar.w;
                float top = (kubVar.S - ztbVar3.getTop()) - (kubVar.w.getMeasuredHeight() / 2.0f);
                float f20 = kubVar.Y;
                ztbVar3.setTranslationY((kubVar.a0 * f20) + ((1.0f - f20) * top));
                float U1 = cm.U1(kubVar.V / kubVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                kubVar.w.setScaleX(U1);
                kubVar.w.setScaleY(U1);
                this.e0.rewind();
                float f21 = kubVar.R;
                float f22 = kubVar.V / 2.0f;
                float f23 = kubVar.S;
                float f24 = kubVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = kubVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && kubVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + kubVar.f0, getMeasuredWidth(), getMeasuredHeight() + kubVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (kubVar.K0 && kubVar.Y0) {
                    rectF7.inset(cm.M(12.0f), cm.M(12.0f));
                }
                float U12 = cm.U1(rectF7.centerX(), rectF8.centerX(), kubVar.Y);
                float U13 = cm.U1(rectF7.centerY(), rectF8.centerY(), kubVar.Y);
                float U14 = cm.U1(rectF7.height(), rectF8.height(), f5);
                float U15 = cm.U1(rectF7.width(), rectF8.width(), f5);
                if (kubVar.K0 && kubVar.Y0) {
                    rectF7.inset(-cm.M(12.0f), -cm.M(12.0f));
                }
                RectF rectF9 = cm.P;
                float f26 = U15 / 2.0f;
                float f27 = U14 / 2.0f;
                rectF9.set(U12 - f26, U13 - f27, U12 + f26, U13 + f27);
                boolean z5 = kubVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float U16 = cm.U1(kubVar.V / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = U16;
                    fArr[6] = U16;
                    fArr[5] = U16;
                    fArr[4] = U16;
                    fArr[3] = U16;
                    fArr[i2] = U16;
                    fArr[z] = U16;
                    fArr[i] = U16;
                } else {
                    fArr = fArr2;
                    int[] iArr = kubVar.Z0;
                    if (iArr == null) {
                        f6 = 0.0f;
                        fArr[7] = 0.0f;
                        fArr[6] = 0.0f;
                        fArr[5] = 0.0f;
                        fArr[4] = 0.0f;
                        fArr[3] = 0.0f;
                        fArr[i2] = 0.0f;
                        fArr[z] = 0.0f;
                        fArr[0] = 0.0f;
                        this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = kubVar.T;
                        if (f7 != f6 && kubVar.U != f6) {
                            canvas2.clipRect(f6, cm.U1(f6, f7, (float) Math.pow(1.0f - kubVar.Y, 0.4000000059604645d)), getMeasuredWidth(), cm.U1(getMeasuredHeight(), kubVar.U, 1.0f - kubVar.Y));
                        }
                        if (hubVar == null && (jobVar3 = hubVar.m) != null && jobVar3.w && kubVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (hubVar != null || hubVar.c == null || (currentPeerView = kubVar.r0.getCurrentPeerView()) == null || (el8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = hubVar.c.U0;
                            f9 = f6;
                            rectF8.set(el8Var.getX() + currentPeerView.getX() + kubVar.b0 + kubVar.w.getLeft(), el8Var.getY() + currentPeerView.getY() + kubVar.a0 + kubVar.w.getTop(), ((kubVar.b0 + kubVar.w.getRight()) - (kubVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - el8Var.getRight()), ((kubVar.a0 + kubVar.w.getBottom()) - (kubVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - el8Var.getBottom()));
                            cm.Y1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = hubVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.j0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            hubVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            hubVar.c.u0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            eub eubVar2 = hubVar.f;
                            if (eubVar2 != null) {
                                eubVar2.f(f32, canvas2, rectF10, kubVar.I);
                            }
                            hubVar.c.g(canvas2);
                            fub fubVar2 = hubVar.e;
                            if (fubVar2 != null) {
                                fubVar2.o(canvas2, rectF10, f32);
                            }
                            hubVar.c.u0(z6, false);
                            hubVar.c.h0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (ul8Var != null) {
                            gd0 gd0Var2 = ul8Var.a;
                            float f33 = kubVar.b0;
                            float f34 = kubVar.a0;
                            if (kubVar.K0 && kubVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = gd0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != kubVar.r0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, gd0Var2.getMeasuredWidth() + f33, gd0Var2.getMeasuredHeight() + f34);
                            }
                            cm.Y1(kubVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (hubVar != null && (eubVar = hubVar.f) != null) {
                                eubVar.f(1.0f - f8, canvas2, rectF10, kubVar.I);
                            }
                            if (kubVar.Y0) {
                                boolean z7 = (hubVar == null || hubVar.l == null) ? false : true;
                                if (z7 && kubVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (hubVar != null && (jobVar2 = hubVar.m) != null && jobVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - cm.M(4.0f), rectF10.top - cm.M(4.0f), rectF10.right + cm.M(4.0f), rectF10.bottom + cm.M(4.0f), v18.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    gd0Var2.getImageReceiver().j0(rectF10);
                                    gd0Var2.getImageReceiver().p0((int) cm.U1(rectF10.width() / 2.0f, ((hubVar == null || hubVar.b == null) ? null : Integer.valueOf((int) (hubVar.b.a1[0] * ((!hubVar.n || (view = hubVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) hubVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - kubVar.Y));
                                    gd0Var2.getImageReceiver().u0(true, false);
                                    float f35 = z7 ? kubVar.Y : 1.0f;
                                    if (hubVar == null || hubVar.k >= 1.0f || (paint = hubVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, hubVar.j);
                                        f10 = f8;
                                        f11 = cm.U1(hubVar.k, f35, f10);
                                    }
                                    gd0Var2.getImageReceiver().setAlpha(f11);
                                    ul8Var.a(kubVar.Y, canvas2, rectF10, !kub.D1);
                                    gd0Var2.getImageReceiver().g(canvas2);
                                    gd0Var2.getImageReceiver().setAlpha(f35);
                                    gd0Var2.getImageReceiver().u0(false, false);
                                    if (hubVar != null && (jobVar = hubVar.m) != null && jobVar.w) {
                                        RectF rectF11 = cm.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        mob.k(1.0f - kubVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (kubVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = hubVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), hubVar.l.w());
                                            ImageReceiver imageReceiver3 = hubVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.j0(rectF10);
                                            hubVar.l.p0((int) (rectF10.width() / 2.0f));
                                            hubVar.l.u0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - kubVar.Y) * f2), 31);
                                            hubVar.l.g(canvas2);
                                            canvas2.restore();
                                            hubVar.l.u0(z8, false);
                                            hubVar.l.j0(rectF12);
                                            hubVar.l.p0(i6);
                                        }
                                        if (hubVar != null && (fubVar = hubVar.e) != null) {
                                            fubVar.o(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (kubVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = hubVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), hubVar.l.w());
                                    ImageReceiver imageReceiver32 = hubVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.j0(rectF10);
                                    hubVar.l.p0((int) (rectF10.width() / 2.0f));
                                    hubVar.l.u0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - kubVar.Y) * f2), 31);
                                    hubVar.l.g(canvas2);
                                    canvas2.restore();
                                    hubVar.l.u0(z82, false);
                                    hubVar.l.j0(rectF122);
                                    hubVar.l.p0(i62);
                                }
                                if (hubVar != null) {
                                    fubVar.o(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (kubVar.Q != null) {
                            float i7 = Utilities.i(kubVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = cm.P;
                                float f36 = kubVar.R;
                                float f37 = kubVar.S;
                                rectF13.set(f36, f37, kubVar.V + f36, kubVar.W + f37);
                                rectF13.inset(-cm.M(16.0f), -cm.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(kubVar.O, kubVar.P);
                                ((yk3) kubVar.Q).G(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (kub.D1) {
                            ArrayList arrayList = kubVar.B0;
                            kubVar.W();
                            kubVar.Y = 0.0f;
                            kubVar.Q(true);
                            kubVar.d = false;
                            kub.A1 = true;
                            kubVar.f0 = kubVar.a0;
                            if (hubVar.d != null && (x = kubVar.x()) != null && (gi9Var = x.S0.d) != null) {
                                gi9 gi9Var2 = hubVar.d;
                                gi9Var.c = gi9Var2.c;
                                gi9Var.f = gi9Var2.f;
                                gi9Var.b = gi9Var2.b;
                                gi9Var.a = System.currentTimeMillis();
                                gi9Var.c();
                            }
                            kubVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            kubVar.J = ofFloat;
                            ofFloat.addUpdateListener(new rtb(kubVar, (byte) 1));
                            kubVar.M0.d();
                            ztb ztbVar4 = kubVar.w;
                            if (ztbVar4 != null) {
                                wt5.c = true;
                                b = 2;
                                ztbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            kubVar.J.addListener(new ttb(kubVar, b));
                            kubVar.J.setStartDelay(40L);
                            kubVar.J.setDuration(250L);
                            kubVar.J.setInterpolator(i83.f);
                            kubVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            kub.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float X1 = cm.X1(f18, iArr[i], i9);
                    fArr[z] = X1;
                    fArr[i9] = X1;
                    float X12 = cm.X1(f18, kubVar.Z0[z], i9);
                    fArr[3] = X12;
                    fArr[i2] = X12;
                    float X13 = cm.X1(f18, kubVar.Z0[i2], i9);
                    fArr[5] = X13;
                    fArr[4] = X13;
                    float X14 = cm.X1(f18, kubVar.Z0[3], i9);
                    fArr[7] = X14;
                    fArr[6] = X14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = kubVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, cm.U1(f6, f7, (float) Math.pow(1.0f - kubVar.Y, 0.4000000059604645d)), getMeasuredWidth(), cm.U1(getMeasuredHeight(), kubVar.U, 1.0f - kubVar.Y));
                }
                if (hubVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (hubVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (ul8Var != null) {
                }
                if (kubVar.Q != null) {
                }
                canvas2.restore();
                if (kub.D1) {
                }
            }
        }
        kubVar.w.setAlpha(kubVar.Y);
        float f38 = (f3 * 0.15f) + (kubVar.Y * 0.1f) + 0.75f;
        kubVar.w.setScaleX(f38);
        kubVar.w.setScaleY(f38);
        kubVar.w.setTranslationY(kubVar.a0);
        kubVar.w.setTranslationX(kubVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (kub.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        kub kubVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            kubVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        kubVar.p();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0308  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        aub aubVar;
        int i;
        hk9 hk9Var;
        kub kubVar = this.m0;
        float[] fArr = kubVar.s0;
        xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            il8 il8Var = currentPeerView.o0;
            if (il8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!il8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (kubVar.s1 && currentPeerView != null && (hk9Var = currentPeerView.V2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.V2.getReactionsWindow() != null && currentPeerView.V2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.V2.getReactionsWindow().c.getTranslationY());
                currentPeerView.V2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = cm.Q;
            hk9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            hk9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            kubVar.n0 = false;
            cm.r(kubVar.e1);
            float f3 = kubVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                kubVar.K = ofFloat;
                ofFloat.addUpdateListener(new vtb(this, b));
                kubVar.K.addListener(new wtb(this, b));
                kubVar.K.setDuration(250L);
                kubVar.K.setInterpolator(i83.f);
                kubVar.K.start();
            }
            if (kubVar.Z >= 0.3f) {
                kubVar.o(true);
            }
            kubVar.O(false);
            kubVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            kubVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                vrb vrbVar = currentPeerView.g0;
                el8 el8Var = currentPeerView.G0;
                pr5 pr5Var = currentPeerView.j0;
                if (pr5Var != null && pr5Var.c0 && vrbVar != null && !pr5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (el8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (el8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(vrbVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                pr5 pr5Var2 = currentPeerView.k0;
                if (pr5Var2 != null && pr5Var2.c0 && b6Var != null && !pr5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (el8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (el8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            kubVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (kubVar.y || kubVar.K0 || kubVar.L0) ? false : true;
        float f4 = kubVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !kubVar.n0 && kubVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (aubVar = kubVar.r0).M0) == 0 && aubVar.O0 == 0.0f && floatValue < 0.0f) || (i == aubVar.getAdapter().b() - 1 && aubVar.O0 == 0.0f && floatValue > 0.0f))) || kubVar.b0 != 0.0f) {
                float f5 = kubVar.b0;
                if (f5 == 0.0f) {
                    kubVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && kubVar.c0 > 0.0f) || (floatValue > 0.0f && kubVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                kubVar.b0 = f5 - floatValue;
                kubVar.V();
                float f6 = kubVar.b0;
                if ((f6 > 0.0f && kubVar.c0 < 0.0f) || (f6 < 0.0f && kubVar.c0 > 0.0f)) {
                    kubVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && kubVar.i0 == 0.0f && !kubVar.n0 && !kubVar.O0 && !kubVar.L0 && kubVar.r0.J0 != 1) {
                    cm.s1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    xl8 currentPeerView2 = kubVar.r0.getCurrentPeerView();
                    currentPeerView2.B2.b(motionEvent, currentPeerView2.G0, null, null, 0);
                    motionEvent.offsetLocation(fArr[0], fArr[1]);
                }
                if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                    sparseArray.clear();
                } else {
                    for (int i2 = 0; i2 < motionEvent.getPointerCount(); i2++) {
                        sparseArray.put(motionEvent.getPointerId(i2), Float.valueOf(motionEvent.getX(i2)));
                    }
                }
                if (!z2) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (kubVar.i0 != 0.0f && !kubVar.j1 && kubVar.t0 < cm.M(20.0f)) {
                            kubVar.k(kubVar.x.f > 0.5f);
                        }
                        xl8 x2 = kubVar.x();
                        if (x2 != null) {
                            x2.o0.z0 = false;
                        }
                    }
                    if (z && !kubVar.e0) {
                        kubVar.i();
                    }
                    if (!dispatchTouchEvent && (!kub.A1 || !kubVar.u0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            cm.s1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            xl8 currentPeerView22 = kubVar.r0.getCurrentPeerView();
            currentPeerView22.B2.b(motionEvent, currentPeerView22.G0, null, null, 0);
            motionEvent.offsetLocation(fArr[0], fArr[1]);
        }
        if (motionEvent.getAction() != 1) {
        }
        sparseArray.clear();
        if (!z2) {
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.m0.C0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kub kubVar = this.m0;
        if (kubVar.b && !kubVar.c) {
            e eVar = this.l0;
            cm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new xtb(this));
        v18.f(kubVar.h).b(kubVar, v18.C5);
        v18.f(kubVar.h).b(kubVar, v18.A5);
        v18.f(kubVar.h).b(kubVar, v18.f1);
        v18.f(kubVar.h).b(kubVar, v18.e1);
        v18.f(kubVar.h).b(kubVar, v18.B5);
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        kub kubVar = this.m0;
        v18.f(kubVar.h).n(kubVar, v18.C5);
        v18.f(kubVar.h).n(kubVar, v18.A5);
        v18.f(kubVar.h).n(kubVar, v18.f1);
        v18.f(kubVar.h).n(kubVar, v18.e1);
        v18.f(kubVar.h).n(kubVar, v18.B5);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01dd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        mk8 mk8Var;
        jub jubVar;
        xl8 currentPeerView;
        boolean z;
        boolean z2;
        stb stbVar;
        u40 u40Var;
        xl8 currentPeerView2;
        wl8 wl8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        mk8 mk8Var2;
        kub kubVar = this.m0;
        hl8 hl8Var = kubVar.e1;
        byte b = 1;
        if (motionEvent.getAction() == 0 && kubVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            kubVar.k0 = false;
            kubVar.j0 = (kubVar.L0 || kubVar.v(kubVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            kubVar.l0 = (kubVar.L0 || kubVar.v(kubVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            kubVar.O(kubVar.j0 && !kubVar.p1);
            xl8 x2 = kubVar.x();
            if (kubVar.j0 && x2 != null && (mk8Var2 = x2.p0) != null) {
                mk8Var2.setAllowTouches(false);
            }
            if (kubVar.j0 && !kubVar.L0 && kubVar.p1) {
                stb stbVar2 = new stb(this, b);
                kubVar.q1 = stbVar2;
                cm.g3(stbVar2, 150L);
            }
            if (kubVar.j0 && !kubVar.y && !kubVar.L0 && !kubVar.m1) {
                cm.g3(hl8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (kubVar.d1 && kubVar.o0 && !kubVar.i1 && !kubVar.n0 && (u40Var = kubVar.J0) != null && ((jub) u40Var.c) != null && (currentPeerView2 = kubVar.r0.getCurrentPeerView()) != null && (wl8Var = currentPeerView2.s1) != null && wl8Var.b == null && wl8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (storyItem = wl8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (ug7.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    jub jubVar2 = (jub) kubVar.J0.c;
                    f = 1.0f;
                    if (((int) (jubVar2.seek((x3 - this.c0) / cm.M(220.0f), j) * 10.0f)) != ((int) (jubVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x3;
                    if (abs > abs2 && !kubVar.o0 && !kubVar.k0 && abs > cm.e * 2.0f) {
                        kubVar.k0 = true;
                    }
                    if (!kubVar.n0 && !kubVar.o0 && !kubVar.y && kubVar.l0) {
                        if (abs > abs2 && abs > cm.e * 2.0f) {
                            kubVar.n0 = true;
                            currentPeerView = kubVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    kubVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || kubVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || kubVar.x1 != null) ? false : true;
                                    kubVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        kubVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        kubVar.n();
                                    }
                                    kubVar.d0 = 0.0f;
                                    stbVar = kubVar.q1;
                                    if (stbVar != null) {
                                        cm.r(stbVar);
                                        kubVar.q1.run();
                                        kubVar.q1 = null;
                                    }
                                    cm.r(hl8Var);
                                }
                            }
                            z = false;
                            kubVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || kubVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            kubVar.g0 = z2;
                            if (z2) {
                                kubVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            kubVar.d0 = 0.0f;
                            stbVar = kubVar.q1;
                            if (stbVar != null) {
                            }
                            cm.r(hl8Var);
                        }
                        kubVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                kubVar.k0 = true;
            }
            if (!kubVar.n0) {
                if (abs > abs2) {
                    kubVar.n0 = true;
                    currentPeerView = kubVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    kubVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || kubVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    kubVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    kubVar.d0 = 0.0f;
                    stbVar = kubVar.q1;
                    if (stbVar != null) {
                    }
                    cm.r(hl8Var);
                }
                kubVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                cm.r(hl8Var);
                stb stbVar3 = kubVar.q1;
                if (stbVar3 != null) {
                    cm.r(stbVar3);
                    kubVar.q1 = null;
                }
                kubVar.O(false);
                kubVar.k0 = false;
                kubVar.o0 = false;
                u40 u40Var2 = kubVar.J0;
                if (u40Var2 != null && (jubVar = (jub) u40Var2.c) != null) {
                    jubVar.setSeeking(false);
                }
                xl8 x4 = kubVar.x();
                if (x4 != null && (mk8Var = x4.p0) != null) {
                    mk8Var.setAllowTouches(true);
                }
            }
        }
        bla blaVar = kubVar.x;
        boolean z3 = blaVar != null && blaVar.f == f;
        if (!kubVar.n0 && !z3) {
            kubVar.m0.onTouchEvent(motionEvent);
        }
        return kubVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        kub kubVar = this.m0;
        ((FrameLayout.LayoutParams) kubVar.g1.getLayoutParams()).topMargin = cm.m - cm.M(2.0f);
        kubVar.g1.getLayoutParams().height = cm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mk8 mk8Var;
        int action = motionEvent.getAction();
        kub kubVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            kubVar.n0 = false;
            kubVar.O(false);
            if (kubVar.Z >= 1.0f) {
                kubVar.o(true);
            } else if (!kubVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(kubVar.a0, 0.0f);
                kubVar.K = ofFloat;
                ofFloat.addUpdateListener(new vtb(this, b));
                kubVar.K.addListener(new wtb(this, b));
                kubVar.K.setDuration(150L);
                kubVar.K.setInterpolator(i83.f);
                kubVar.K.start();
            }
            xl8 x = kubVar.x();
            if (x != null && (mk8Var = x.p0) != null) {
                mk8Var.setAllowTouches(true);
            }
        }
        if (!kubVar.n0 && !kubVar.y && kubVar.d0 == 0.0f && ((kubVar.i0 == 0.0f || (!kubVar.j0 && !kubVar.k0)) && !kubVar.m1)) {
            return false;
        }
        kubVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
