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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zlb extends uwa {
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
    public final /* synthetic */ lmb m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlb(lmb lmbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = lmbVar;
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
        qg8 qg8Var;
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
        jgb jgbVar;
        float f12;
        Paint paint;
        View view;
        jgb jgbVar2;
        gmb gmbVar;
        fmb fmbVar;
        tg8 currentPeerView;
        ag8 ag8Var;
        jgb jgbVar3;
        byte b;
        tg8 x;
        nc9 nc9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        lmb lmbVar = this.m0;
        RectF rectF4 = lmbVar.X;
        imb imbVar = lmbVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(so2.p(-16777216, (int) ((((1.0f - lmbVar.Z) * 0.5f) + 0.5f) * lmbVar.Y * 255.0f)));
        int i3 = 0;
        if (lmbVar.b) {
            boolean z3 = (1.0f - lmbVar.Z) * lmbVar.Y == 1.0f;
            if (lmbVar.N0 != z3) {
                lmbVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        tg8 currentPeerView2 = lmbVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            qg8 qg8Var2 = currentPeerView2.S0;
            if (lmbVar.Y0) {
                qg8Var2.a.getImageReceiver().t0(lmbVar.Y == 1.0f, true);
            } else {
                qg8Var2.a.getImageReceiver().t0(true, false);
            }
            if (lmbVar.k1) {
                lmbVar.k1 = false;
                View view2 = qg8Var2.a;
                od0 od0Var = qg8Var2.a;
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
                        if (view2.getParent() != lmbVar.r0) {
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
                rectF6.set(f15, f16, od0Var.getMeasuredWidth() + f15, od0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), lmbVar.w.getMeasuredWidth(), lmbVar.w.getMeasuredHeight());
                lmbVar.w.getMatrix().mapRect(rectF6);
                lmbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            qg8Var = qg8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            qg8Var = null;
        }
        lmbVar.g1.setAlpha(f - lmbVar.Z);
        if (lmbVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(lmbVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        lmbVar.r0.setHorizontalProgressToDismiss((lmbVar.b0 / lmbVar.w.getMeasuredWidth()) * lmbVar.Y);
        if (lmbVar.R != 0.0f || lmbVar.S != 0.0f) {
            float f18 = lmbVar.Y;
            if (f18 != 1.0f) {
                if (lmbVar.K0 && lmbVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(y69.d(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    lmbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    lmbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!lmbVar.K0 || imbVar == null || imbVar.c == null) {
                    rectF = rectF6;
                } else {
                    amb ambVar = lmbVar.w;
                    rectF = rectF6;
                    ambVar.setAlpha(ambVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                amb ambVar2 = lmbVar.w;
                float left = (lmbVar.R - ambVar2.getLeft()) - (lmbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = lmbVar.Y;
                ambVar2.setTranslationX((lmbVar.b0 * f19) + ((1.0f - f19) * left));
                amb ambVar3 = lmbVar.w;
                float top = (lmbVar.S - ambVar3.getTop()) - (lmbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = lmbVar.Y;
                ambVar3.setTranslationY((lmbVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = nm.V1(lmbVar.V / lmbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                lmbVar.w.setScaleX(V1);
                lmbVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = lmbVar.R;
                float f22 = lmbVar.V / 2.0f;
                float f23 = lmbVar.S;
                float f24 = lmbVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = lmbVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && lmbVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + lmbVar.f0, getMeasuredWidth(), getMeasuredHeight() + lmbVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (lmbVar.K0 && lmbVar.Y0) {
                    rectF7.inset(nm.M(12.0f), nm.M(12.0f));
                }
                float V12 = nm.V1(rectF7.centerX(), rectF8.centerX(), lmbVar.Y);
                float V13 = nm.V1(rectF7.centerY(), rectF8.centerY(), lmbVar.Y);
                float V14 = nm.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = nm.V1(rectF7.width(), rectF8.width(), f5);
                if (lmbVar.K0 && lmbVar.Y0) {
                    rectF7.inset(-nm.M(12.0f), -nm.M(12.0f));
                }
                RectF rectF9 = nm.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = lmbVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = nm.V1(lmbVar.V / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = V16;
                    fArr[6] = V16;
                    fArr[5] = V16;
                    fArr[4] = V16;
                    fArr[3] = V16;
                    fArr[i2] = V16;
                    fArr[z] = V16;
                    fArr[i] = V16;
                } else {
                    fArr = fArr2;
                    int[] iArr = lmbVar.Z0;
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
                        f7 = lmbVar.T;
                        if (f7 != f6 && lmbVar.U != f6) {
                            canvas2.clipRect(f6, nm.V1(f6, f7, (float) Math.pow(1.0f - lmbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), nm.V1(getMeasuredHeight(), lmbVar.U, 1.0f - lmbVar.Y));
                        }
                        if (imbVar == null && (jgbVar3 = imbVar.m) != null && jgbVar3.w && lmbVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (imbVar != null || imbVar.c == null || (currentPeerView = lmbVar.r0.getCurrentPeerView()) == null || (ag8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = imbVar.c.U0;
                            f9 = f6;
                            rectF8.set(ag8Var.getX() + currentPeerView.getX() + lmbVar.b0 + lmbVar.w.getLeft(), ag8Var.getY() + currentPeerView.getY() + lmbVar.a0 + lmbVar.w.getTop(), ((lmbVar.b0 + lmbVar.w.getRight()) - (lmbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ag8Var.getRight()), ((lmbVar.a0 + lmbVar.w.getBottom()) - (lmbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ag8Var.getBottom()));
                            nm.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = imbVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.i0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            imbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            imbVar.c.t0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            fmb fmbVar2 = imbVar.f;
                            if (fmbVar2 != null) {
                                fmbVar2.l(f32, canvas2, rectF10, lmbVar.I);
                            }
                            imbVar.c.g(canvas2);
                            gmb gmbVar2 = imbVar.e;
                            if (gmbVar2 != null) {
                                gmbVar2.k(canvas2, rectF10, f32);
                            }
                            imbVar.c.t0(z6, false);
                            imbVar.c.g0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (qg8Var != null) {
                            od0 od0Var2 = qg8Var.a;
                            float f33 = lmbVar.b0;
                            float f34 = lmbVar.a0;
                            if (lmbVar.K0 && lmbVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = od0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != lmbVar.r0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, od0Var2.getMeasuredWidth() + f33, od0Var2.getMeasuredHeight() + f34);
                            }
                            nm.Z1(lmbVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (imbVar != null && (fmbVar = imbVar.f) != null) {
                                fmbVar.l(1.0f - f8, canvas2, rectF10, lmbVar.I);
                            }
                            if (lmbVar.Y0) {
                                boolean z7 = (imbVar == null || imbVar.l == null) ? false : true;
                                if (z7 && lmbVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (imbVar != null && (jgbVar2 = imbVar.m) != null && jgbVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - nm.M(4.0f), rectF10.top - nm.M(4.0f), rectF10.right + nm.M(4.0f), rectF10.bottom + nm.M(4.0f), ex7.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    od0Var2.getImageReceiver().i0(rectF10);
                                    od0Var2.getImageReceiver().o0((int) nm.V1(rectF10.width() / 2.0f, ((imbVar == null || imbVar.b == null) ? null : Integer.valueOf((int) (imbVar.b.a1[0] * ((!imbVar.n || (view = imbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) imbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - lmbVar.Y));
                                    od0Var2.getImageReceiver().t0(true, false);
                                    float f35 = z7 ? lmbVar.Y : 1.0f;
                                    if (imbVar == null || imbVar.k >= 1.0f || (paint = imbVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, imbVar.j);
                                        f10 = f8;
                                        f11 = nm.V1(imbVar.k, f35, f10);
                                    }
                                    od0Var2.getImageReceiver().setAlpha(f11);
                                    qg8Var.a(lmbVar.Y, canvas2, rectF10, !lmb.D1);
                                    od0Var2.getImageReceiver().g(canvas2);
                                    od0Var2.getImageReceiver().setAlpha(f35);
                                    od0Var2.getImageReceiver().t0(false, false);
                                    if (imbVar != null && (jgbVar = imbVar.m) != null && jgbVar.w) {
                                        RectF rectF11 = nm.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        mgb.k(1.0f - lmbVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (lmbVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = imbVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), imbVar.l.w());
                                            ImageReceiver imageReceiver3 = imbVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.i0(rectF10);
                                            imbVar.l.o0((int) (rectF10.width() / 2.0f));
                                            imbVar.l.t0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - lmbVar.Y) * f2), 31);
                                            imbVar.l.g(canvas2);
                                            canvas2.restore();
                                            imbVar.l.t0(z8, false);
                                            imbVar.l.i0(rectF12);
                                            imbVar.l.o0(i6);
                                        }
                                        if (imbVar != null && (gmbVar = imbVar.e) != null) {
                                            gmbVar.k(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (lmbVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = imbVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), imbVar.l.w());
                                    ImageReceiver imageReceiver32 = imbVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.i0(rectF10);
                                    imbVar.l.o0((int) (rectF10.width() / 2.0f));
                                    imbVar.l.t0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - lmbVar.Y) * f2), 31);
                                    imbVar.l.g(canvas2);
                                    canvas2.restore();
                                    imbVar.l.t0(z82, false);
                                    imbVar.l.i0(rectF122);
                                    imbVar.l.o0(i62);
                                }
                                if (imbVar != null) {
                                    gmbVar.k(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (lmbVar.Q != null) {
                            float i7 = Utilities.i(lmbVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = nm.P;
                                float f36 = lmbVar.R;
                                float f37 = lmbVar.S;
                                rectF13.set(f36, f37, lmbVar.V + f36, lmbVar.W + f37);
                                rectF13.inset(-nm.M(16.0f), -nm.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(lmbVar.O, lmbVar.P);
                                ((yi3) lmbVar.Q).E(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (lmb.D1) {
                            ArrayList arrayList = lmbVar.B0;
                            lmbVar.W();
                            lmbVar.Y = 0.0f;
                            lmbVar.Q(true);
                            lmbVar.d = false;
                            lmb.A1 = true;
                            lmbVar.f0 = lmbVar.a0;
                            if (imbVar.d != null && (x = lmbVar.x()) != null && (nc9Var = x.S0.d) != null) {
                                nc9 nc9Var2 = imbVar.d;
                                nc9Var.c = nc9Var2.c;
                                nc9Var.f = nc9Var2.f;
                                nc9Var.b = nc9Var2.b;
                                nc9Var.a = System.currentTimeMillis();
                                nc9Var.c();
                            }
                            lmbVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            lmbVar.J = ofFloat;
                            ofFloat.addUpdateListener(new slb(lmbVar, (byte) 1));
                            lmbVar.M0.d();
                            amb ambVar4 = lmbVar.w;
                            if (ambVar4 != null) {
                                hp5.c = true;
                                b = 2;
                                ambVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            lmbVar.J.addListener(new ulb(lmbVar, b));
                            lmbVar.J.setStartDelay(40L);
                            lmbVar.J.setDuration(250L);
                            lmbVar.J.setInterpolator(i63.f);
                            lmbVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            lmb.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = nm.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = nm.Y1(f18, lmbVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = nm.Y1(f18, lmbVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = nm.Y1(f18, lmbVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = lmbVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, nm.V1(f6, f7, (float) Math.pow(1.0f - lmbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), nm.V1(getMeasuredHeight(), lmbVar.U, 1.0f - lmbVar.Y));
                }
                if (imbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (imbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (qg8Var != null) {
                }
                if (lmbVar.Q != null) {
                }
                canvas2.restore();
                if (lmb.D1) {
                }
            }
        }
        lmbVar.w.setAlpha(lmbVar.Y);
        float f38 = (f3 * 0.15f) + (lmbVar.Y * 0.1f) + 0.75f;
        lmbVar.w.setScaleX(f38);
        lmbVar.w.setScaleY(f38);
        lmbVar.w.setTranslationY(lmbVar.a0);
        lmbVar.w.setTranslationX(lmbVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (lmb.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        lmb lmbVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            lmbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        lmbVar.p();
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
        bmb bmbVar;
        int i;
        ne9 ne9Var;
        lmb lmbVar = this.m0;
        float[] fArr = lmbVar.s0;
        tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            eg8 eg8Var = currentPeerView.o0;
            if (eg8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!eg8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (lmbVar.s1 && currentPeerView != null && (ne9Var = currentPeerView.V2) != null) {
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
            Rect rect = nm.Q;
            ne9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            ne9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            lmbVar.n0 = false;
            nm.r(lmbVar.e1);
            float f3 = lmbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                lmbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wlb(this, b));
                lmbVar.K.addListener(new xlb(this, b));
                lmbVar.K.setDuration(250L);
                lmbVar.K.setInterpolator(i63.f);
                lmbVar.K.start();
            }
            if (lmbVar.Z >= 0.3f) {
                lmbVar.o(true);
            }
            lmbVar.O(false);
            lmbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            lmbVar.e0 = false;
            if (currentPeerView != null) {
                a6 a6Var = currentPeerView.c0;
                yjb yjbVar = currentPeerView.g0;
                ag8 ag8Var = currentPeerView.G0;
                an5 an5Var = currentPeerView.j0;
                if (an5Var != null && an5Var.c0 && yjbVar != null && !an5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (ag8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (ag8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(yjbVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                an5 an5Var2 = currentPeerView.k0;
                if (an5Var2 != null && an5Var2.c0 && a6Var != null && !an5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (ag8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (ag8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(a6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            lmbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (lmbVar.y || lmbVar.K0 || lmbVar.L0) ? false : true;
        float f4 = lmbVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !lmbVar.n0 && lmbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (bmbVar = lmbVar.r0).M0) == 0 && bmbVar.O0 == 0.0f && floatValue < 0.0f) || (i == bmbVar.getAdapter().b() - 1 && bmbVar.O0 == 0.0f && floatValue > 0.0f))) || lmbVar.b0 != 0.0f) {
                float f5 = lmbVar.b0;
                if (f5 == 0.0f) {
                    lmbVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && lmbVar.c0 > 0.0f) || (floatValue > 0.0f && lmbVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                lmbVar.b0 = f5 - floatValue;
                lmbVar.V();
                float f6 = lmbVar.b0;
                if ((f6 > 0.0f && lmbVar.c0 < 0.0f) || (f6 < 0.0f && lmbVar.c0 > 0.0f)) {
                    lmbVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && lmbVar.i0 == 0.0f && !lmbVar.n0 && !lmbVar.O0 && !lmbVar.L0 && lmbVar.r0.J0 != 1) {
                    nm.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    tg8 currentPeerView2 = lmbVar.r0.getCurrentPeerView();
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
                        if (lmbVar.i0 != 0.0f && !lmbVar.j1 && lmbVar.t0 < nm.M(20.0f)) {
                            lmbVar.k(lmbVar.x.f > 0.5f);
                        }
                        tg8 x2 = lmbVar.x();
                        if (x2 != null) {
                            x2.o0.z0 = false;
                        }
                    }
                    if (z && !lmbVar.e0) {
                        lmbVar.j();
                    }
                    if (!dispatchTouchEvent && (!lmb.A1 || !lmbVar.u0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            nm.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            tg8 currentPeerView22 = lmbVar.r0.getCurrentPeerView();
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

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lmb lmbVar = this.m0;
        if (lmbVar.b && !lmbVar.c) {
            e eVar = this.l0;
            nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new ylb(this));
        ex7.f(lmbVar.h).b(lmbVar, ex7.G5);
        ex7.f(lmbVar.h).b(lmbVar, ex7.E5);
        ex7.f(lmbVar.h).b(lmbVar, ex7.f1);
        ex7.f(lmbVar.h).b(lmbVar, ex7.e1);
        ex7.f(lmbVar.h).b(lmbVar, ex7.F5);
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        lmb lmbVar = this.m0;
        ex7.f(lmbVar.h).n(lmbVar, ex7.G5);
        ex7.f(lmbVar.h).n(lmbVar, ex7.E5);
        ex7.f(lmbVar.h).n(lmbVar, ex7.f1);
        ex7.f(lmbVar.h).n(lmbVar, ex7.e1);
        ex7.f(lmbVar.h).n(lmbVar, ex7.F5);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01dd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        if8 if8Var;
        kmb kmbVar;
        tg8 currentPeerView;
        boolean z;
        boolean z2;
        vib vibVar;
        d50 d50Var;
        tg8 currentPeerView2;
        sg8 sg8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        if8 if8Var2;
        lmb lmbVar = this.m0;
        dg8 dg8Var = lmbVar.e1;
        byte b = 9;
        if (motionEvent.getAction() == 0 && lmbVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            lmbVar.k0 = false;
            lmbVar.j0 = (lmbVar.L0 || lmbVar.v(lmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            lmbVar.l0 = (lmbVar.L0 || lmbVar.v(lmbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            lmbVar.O(lmbVar.j0 && !lmbVar.p1);
            tg8 x2 = lmbVar.x();
            if (lmbVar.j0 && x2 != null && (if8Var2 = x2.p0) != null) {
                if8Var2.setAllowTouches(false);
            }
            if (lmbVar.j0 && !lmbVar.L0 && lmbVar.p1) {
                vib vibVar2 = new vib(this, b);
                lmbVar.q1 = vibVar2;
                nm.i3(vibVar2, 150L);
            }
            if (lmbVar.j0 && !lmbVar.y && !lmbVar.L0 && !lmbVar.m1) {
                nm.i3(dg8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (lmbVar.d1 && lmbVar.o0 && !lmbVar.i1 && !lmbVar.n0 && (d50Var = lmbVar.J0) != null && ((kmb) d50Var.c) != null && (currentPeerView2 = lmbVar.r0.getCurrentPeerView()) != null && (sg8Var = currentPeerView2.s1) != null && sg8Var.b == null && sg8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (storyItem = sg8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (dc7.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    kmb kmbVar2 = (kmb) lmbVar.J0.c;
                    f = 1.0f;
                    if (((int) (kmbVar2.seek((x3 - this.c0) / nm.M(220.0f), j) * 10.0f)) != ((int) (kmbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x3;
                    if (abs > abs2 && !lmbVar.o0 && !lmbVar.k0 && abs > nm.e * 2.0f) {
                        lmbVar.k0 = true;
                    }
                    if (!lmbVar.n0 && !lmbVar.o0 && !lmbVar.y && lmbVar.l0) {
                        if (abs > abs2 && abs > nm.e * 2.0f) {
                            lmbVar.n0 = true;
                            currentPeerView = lmbVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    lmbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || lmbVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || lmbVar.x1 != null) ? false : true;
                                    lmbVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        lmbVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        lmbVar.n();
                                    }
                                    lmbVar.d0 = 0.0f;
                                    vibVar = lmbVar.q1;
                                    if (vibVar != null) {
                                        nm.r(vibVar);
                                        lmbVar.q1.run();
                                        lmbVar.q1 = null;
                                    }
                                    nm.r(dg8Var);
                                }
                            }
                            z = false;
                            lmbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || lmbVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            lmbVar.g0 = z2;
                            if (z2) {
                                lmbVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            lmbVar.d0 = 0.0f;
                            vibVar = lmbVar.q1;
                            if (vibVar != null) {
                            }
                            nm.r(dg8Var);
                        }
                        lmbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                lmbVar.k0 = true;
            }
            if (!lmbVar.n0) {
                if (abs > abs2) {
                    lmbVar.n0 = true;
                    currentPeerView = lmbVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    lmbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || lmbVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    lmbVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    lmbVar.d0 = 0.0f;
                    vibVar = lmbVar.q1;
                    if (vibVar != null) {
                    }
                    nm.r(dg8Var);
                }
                lmbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                nm.r(dg8Var);
                vib vibVar3 = lmbVar.q1;
                if (vibVar3 != null) {
                    nm.r(vibVar3);
                    lmbVar.q1 = null;
                }
                lmbVar.O(false);
                lmbVar.k0 = false;
                lmbVar.o0 = false;
                d50 d50Var2 = lmbVar.J0;
                if (d50Var2 != null && (kmbVar = (kmb) d50Var2.c) != null) {
                    kmbVar.setSeeking(false);
                }
                tg8 x4 = lmbVar.x();
                if (x4 != null && (if8Var = x4.p0) != null) {
                    if8Var.setAllowTouches(true);
                }
            }
        }
        dea deaVar = lmbVar.x;
        boolean z3 = deaVar != null && deaVar.f == f;
        if (!lmbVar.n0 && !z3) {
            lmbVar.m0.onTouchEvent(motionEvent);
        }
        return lmbVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lmb lmbVar = this.m0;
        ((FrameLayout.LayoutParams) lmbVar.g1.getLayoutParams()).topMargin = nm.m - nm.M(2.0f);
        lmbVar.g1.getLayoutParams().height = nm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if8 if8Var;
        int action = motionEvent.getAction();
        lmb lmbVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            lmbVar.n0 = false;
            lmbVar.O(false);
            if (lmbVar.Z >= 1.0f) {
                lmbVar.o(true);
            } else if (!lmbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(lmbVar.a0, 0.0f);
                lmbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wlb(this, b));
                lmbVar.K.addListener(new xlb(this, b));
                lmbVar.K.setDuration(150L);
                lmbVar.K.setInterpolator(i63.f);
                lmbVar.K.start();
            }
            tg8 x = lmbVar.x();
            if (x != null && (if8Var = x.p0) != null) {
                if8Var.setAllowTouches(true);
            }
        }
        if (!lmbVar.n0 && !lmbVar.y && lmbVar.d0 == 0.0f && ((lmbVar.i0 == 0.0f || (!lmbVar.j0 && !lmbVar.k0)) && !lmbVar.m1)) {
            return false;
        }
        lmbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
