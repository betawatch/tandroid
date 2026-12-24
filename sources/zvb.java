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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class zvb extends i6b {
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
    public final /* synthetic */ lwb m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvb(lwb lwbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = lwbVar;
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
        gn8 gn8Var;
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
        hqb hqbVar;
        float f12;
        Paint paint;
        View view;
        hqb hqbVar2;
        gwb gwbVar;
        fwb fwbVar;
        jn8 currentPeerView;
        qm8 qm8Var;
        hqb hqbVar3;
        byte b;
        jn8 w;
        ak9 ak9Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        lwb lwbVar = this.m0;
        RectF rectF4 = lwbVar.X;
        iwb iwbVar = lwbVar.w0;
        float f14 = 1.0f;
        canvas2.drawColor(or2.p(-16777216, (int) ((((1.0f - lwbVar.Z) * 0.5f) + 0.5f) * lwbVar.Y * 255.0f)));
        int i3 = 0;
        if (lwbVar.b) {
            boolean z3 = (1.0f - lwbVar.Z) * lwbVar.Y == 1.0f;
            if (lwbVar.N0 != z3) {
                lwbVar.N0 = z3;
                e eVar = this.l0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        jn8 currentPeerView2 = lwbVar.r0.getCurrentPeerView();
        RectF rectF5 = this.j0;
        RectF rectF6 = this.i0;
        if (currentPeerView2 != null) {
            gn8 gn8Var2 = currentPeerView2.S0;
            if (lwbVar.Y0) {
                gn8Var2.a.getImageReceiver().u0(lwbVar.Y == 1.0f, true);
            } else {
                gn8Var2.a.getImageReceiver().u0(true, false);
            }
            if (lwbVar.k1) {
                lwbVar.k1 = false;
                View view2 = gn8Var2.a;
                ge0 ge0Var = gn8Var2.a;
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
                        if (view2.getParent() != lwbVar.r0) {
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
                rectF6.set(f15, f16, ge0Var.getMeasuredWidth() + f15, ge0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.G0.getTop() + currentPeerView2.getTop(), lwbVar.w.getMeasuredWidth(), lwbVar.w.getMeasuredHeight());
                lwbVar.w.getMatrix().mapRect(rectF6);
                lwbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            gn8Var = gn8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            gn8Var = null;
        }
        lwbVar.g1.setAlpha(f - lwbVar.Z);
        if (lwbVar.b0 == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(lwbVar.a0 / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        lwbVar.r0.setHorizontalProgressToDismiss((lwbVar.b0 / lwbVar.w.getMeasuredWidth()) * lwbVar.Y);
        if (lwbVar.R != 0.0f || lwbVar.S != 0.0f) {
            float f18 = lwbVar.Y;
            if (f18 != 1.0f) {
                if (lwbVar.K0 && lwbVar.Y0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(dg9.d(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    lwbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    lwbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!lwbVar.K0 || iwbVar == null || iwbVar.c == null) {
                    rectF = rectF6;
                } else {
                    awb awbVar = lwbVar.w;
                    rectF = rectF6;
                    awbVar.setAlpha(awbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                awb awbVar2 = lwbVar.w;
                float left = (lwbVar.R - awbVar2.getLeft()) - (lwbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = lwbVar.Y;
                awbVar2.setTranslationX((lwbVar.b0 * f19) + ((1.0f - f19) * left));
                awb awbVar3 = lwbVar.w;
                float top = (lwbVar.S - awbVar3.getTop()) - (lwbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = lwbVar.Y;
                awbVar3.setTranslationY((lwbVar.a0 * f20) + ((1.0f - f20) * top));
                float V1 = cn.V1(lwbVar.V / lwbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                lwbVar.w.setScaleX(V1);
                lwbVar.w.setScaleY(V1);
                this.e0.rewind();
                float f21 = lwbVar.R;
                float f22 = lwbVar.V / 2.0f;
                float f23 = lwbVar.S;
                float f24 = lwbVar.W / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.f0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = lwbVar.K0;
                RectF rectF8 = this.g0;
                if (z4 && lwbVar.Y0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.G0.getTop() + lwbVar.f0, getMeasuredWidth(), getMeasuredHeight() + lwbVar.f0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (lwbVar.K0 && lwbVar.Y0) {
                    rectF7.inset(cn.M(12.0f), cn.M(12.0f));
                }
                float V12 = cn.V1(rectF7.centerX(), rectF8.centerX(), lwbVar.Y);
                float V13 = cn.V1(rectF7.centerY(), rectF8.centerY(), lwbVar.Y);
                float V14 = cn.V1(rectF7.height(), rectF8.height(), f5);
                float V15 = cn.V1(rectF7.width(), rectF8.width(), f5);
                if (lwbVar.K0 && lwbVar.Y0) {
                    rectF7.inset(-cn.M(12.0f), -cn.M(12.0f));
                }
                RectF rectF9 = cn.P;
                float f26 = V15 / 2.0f;
                float f27 = V14 / 2.0f;
                rectF9.set(V12 - f26, V13 - f27, V12 + f26, V13 + f27);
                boolean z5 = lwbVar.Y0;
                float[] fArr2 = this.d0;
                if (z5) {
                    float V16 = cn.V1(lwbVar.V / 2.0f, 0.0f, f5);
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
                    int[] iArr = lwbVar.Z0;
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
                        f7 = lwbVar.T;
                        if (f7 != f6 && lwbVar.U != f6) {
                            canvas2.clipRect(f6, cn.V1(f6, f7, (float) Math.pow(1.0f - lwbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), cn.V1(getMeasuredHeight(), lwbVar.U, 1.0f - lwbVar.Y));
                        }
                        if (iwbVar == null && (hqbVar3 = iwbVar.m) != null && hqbVar3.w && lwbVar.Y0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.e0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.h0;
                        if (iwbVar != null || iwbVar.c == null || (currentPeerView = lwbVar.r0.getCurrentPeerView()) == null || (qm8Var = currentPeerView.G0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                            f9 = f6;
                        } else {
                            boolean z6 = iwbVar.c.U0;
                            f9 = f6;
                            rectF8.set(qm8Var.getX() + currentPeerView.getX() + lwbVar.b0 + lwbVar.w.getLeft(), qm8Var.getY() + currentPeerView.getY() + lwbVar.a0 + lwbVar.w.getTop(), ((lwbVar.b0 + lwbVar.w.getRight()) - (lwbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - qm8Var.getRight()), ((lwbVar.a0 + lwbVar.w.getBottom()) - (lwbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - qm8Var.getBottom()));
                            cn.Z1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = iwbVar.c;
                            float f28 = imageReceiver.O0;
                            float f29 = imageReceiver.P0;
                            float f30 = imageReceiver.Q0;
                            float f31 = imageReceiver.R0;
                            imageReceiver.j0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            iwbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            iwbVar.c.u0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            fwb fwbVar2 = iwbVar.f;
                            if (fwbVar2 != null) {
                                fwbVar2.k(f32, canvas2, rectF10, lwbVar.I);
                            }
                            iwbVar.c.g(canvas2);
                            gwb gwbVar2 = iwbVar.e;
                            if (gwbVar2 != null) {
                                gwbVar2.k(canvas2, rectF10, f32);
                            }
                            iwbVar.c.u0(z6, false);
                            iwbVar.c.h0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (gn8Var != null) {
                            ge0 ge0Var2 = gn8Var.a;
                            float f33 = lwbVar.b0;
                            float f34 = lwbVar.a0;
                            if (lwbVar.K0 && lwbVar.Y0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = ge0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != lwbVar.r0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, ge0Var2.getMeasuredWidth() + f33, ge0Var2.getMeasuredHeight() + f34);
                            }
                            cn.Z1(lwbVar.Y, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (iwbVar != null && (fwbVar = iwbVar.f) != null) {
                                fwbVar.k(1.0f - f8, canvas2, rectF10, lwbVar.I);
                            }
                            if (lwbVar.Y0) {
                                boolean z7 = (iwbVar == null || iwbVar.l == null) ? false : true;
                                if (z7 && lwbVar.Y == f9) {
                                    f10 = f8;
                                } else {
                                    if (iwbVar != null && (hqbVar2 = iwbVar.m) != null && hqbVar2.w) {
                                        canvas2.saveLayerAlpha(rectF10.left - cn.M(4.0f), rectF10.top - cn.M(4.0f), rectF10.right + cn.M(4.0f), rectF10.bottom + cn.M(4.0f), j38.d4, 31);
                                        canvas2 = canvas2;
                                    }
                                    ge0Var2.getImageReceiver().j0(rectF10);
                                    ge0Var2.getImageReceiver().p0((int) cn.V1(rectF10.width() / 2.0f, ((iwbVar == null || iwbVar.b == null) ? null : Integer.valueOf((int) (iwbVar.b.a1[0] * ((!iwbVar.n || (view = iwbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) iwbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - lwbVar.Y));
                                    ge0Var2.getImageReceiver().u0(true, false);
                                    float f35 = z7 ? lwbVar.Y : 1.0f;
                                    if (iwbVar == null || iwbVar.k >= 1.0f || (paint = iwbVar.j) == null) {
                                        f10 = f8;
                                        f11 = f35;
                                    } else {
                                        paint.setAlpha((int) ((1.0f - f8) * f2));
                                        canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, iwbVar.j);
                                        f10 = f8;
                                        f11 = cn.V1(iwbVar.k, f35, f10);
                                    }
                                    ge0Var2.getImageReceiver().setAlpha(f11);
                                    gn8Var.a(lwbVar.Y, canvas2, rectF10, !lwb.D1);
                                    ge0Var2.getImageReceiver().g(canvas2);
                                    ge0Var2.getImageReceiver().setAlpha(f35);
                                    ge0Var2.getImageReceiver().u0(false, false);
                                    if (iwbVar != null && (hqbVar = iwbVar.m) != null && hqbVar.w) {
                                        RectF rectF11 = cn.P;
                                        rectF11.set(rectF10);
                                        f12 = 1.0f;
                                        kqb.k(1.0f - lwbVar.Y, f9, canvas2, rectF11, true);
                                        canvas2.restore();
                                        if (lwbVar.Y != f12 && z7) {
                                            ImageReceiver imageReceiver2 = iwbVar.l;
                                            RectF rectF12 = rectF2;
                                            rectF12.set(imageReceiver2.O0, imageReceiver2.P0, imageReceiver2.v(), iwbVar.l.w());
                                            ImageReceiver imageReceiver3 = iwbVar.l;
                                            int i6 = imageReceiver3.a1[0];
                                            boolean z8 = imageReceiver3.U0;
                                            imageReceiver3.j0(rectF10);
                                            iwbVar.l.p0((int) (rectF10.width() / 2.0f));
                                            iwbVar.l.u0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - lwbVar.Y) * f2), 31);
                                            iwbVar.l.g(canvas2);
                                            canvas2.restore();
                                            iwbVar.l.u0(z8, false);
                                            iwbVar.l.j0(rectF12);
                                            iwbVar.l.p0(i6);
                                        }
                                        if (iwbVar != null && (gwbVar = iwbVar.e) != null) {
                                            gwbVar.k(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                }
                                f12 = 1.0f;
                                if (lwbVar.Y != f12) {
                                    ImageReceiver imageReceiver22 = iwbVar.l;
                                    RectF rectF122 = rectF2;
                                    rectF122.set(imageReceiver22.O0, imageReceiver22.P0, imageReceiver22.v(), iwbVar.l.w());
                                    ImageReceiver imageReceiver32 = iwbVar.l;
                                    int i62 = imageReceiver32.a1[0];
                                    boolean z82 = imageReceiver32.U0;
                                    imageReceiver32.j0(rectF10);
                                    iwbVar.l.p0((int) (rectF10.width() / 2.0f));
                                    iwbVar.l.u0(true, false);
                                    canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - lwbVar.Y) * f2), 31);
                                    iwbVar.l.g(canvas2);
                                    canvas2.restore();
                                    iwbVar.l.u0(z82, false);
                                    iwbVar.l.j0(rectF122);
                                    iwbVar.l.p0(i62);
                                }
                                if (iwbVar != null) {
                                    gwbVar.k(canvas2, rectF10, 1.0f - f10);
                                }
                            }
                            canvas2.restoreToCount(saveCount2);
                        }
                        if (lwbVar.Q != null) {
                            float i7 = Utilities.i(lwbVar.Y / 0.4f, 1.0f, 0.0f);
                            if (i7 != 1.0f) {
                                RectF rectF13 = cn.P;
                                float f36 = lwbVar.R;
                                float f37 = lwbVar.S;
                                rectF13.set(f36, f37, lwbVar.V + f36, lwbVar.W + f37);
                                rectF13.inset(-cn.M(16.0f), -cn.M(16.0f));
                                if (i7 != 0.0f) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(lwbVar.O, lwbVar.P);
                                ((cm3) lwbVar.Q).E(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (lwb.D1) {
                            ArrayList arrayList = lwbVar.B0;
                            lwbVar.W();
                            lwbVar.Y = 0.0f;
                            lwbVar.Q(true);
                            lwbVar.d = false;
                            lwb.A1 = true;
                            lwbVar.f0 = lwbVar.a0;
                            if (iwbVar.d != null && (w = lwbVar.w()) != null && (ak9Var = w.S0.d) != null) {
                                ak9 ak9Var2 = iwbVar.d;
                                ak9Var.c = ak9Var2.c;
                                ak9Var.f = ak9Var2.f;
                                ak9Var.b = ak9Var2.b;
                                ak9Var.a = System.currentTimeMillis();
                                ak9Var.c();
                            }
                            lwbVar.I = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            lwbVar.J = ofFloat;
                            ofFloat.addUpdateListener(new tvb(lwbVar, (byte) 1));
                            lwbVar.M0.d();
                            awb awbVar4 = lwbVar.w;
                            if (awbVar4 != null) {
                                dv5.c = true;
                                b = 2;
                                awbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            lwbVar.J.addListener(new uvb(lwbVar, b));
                            lwbVar.J.setStartDelay(40L);
                            lwbVar.J.setDuration(250L);
                            lwbVar.J.setInterpolator(m93.f);
                            lwbVar.J.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            lwb.D1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float Y1 = cn.Y1(f18, iArr[i], i9);
                    fArr[z] = Y1;
                    fArr[i9] = Y1;
                    float Y12 = cn.Y1(f18, lwbVar.Z0[z], i9);
                    fArr[3] = Y12;
                    fArr[i2] = Y12;
                    float Y13 = cn.Y1(f18, lwbVar.Z0[i2], i9);
                    fArr[5] = Y13;
                    fArr[4] = Y13;
                    float Y14 = cn.Y1(f18, lwbVar.Z0[3], i9);
                    fArr[7] = Y14;
                    fArr[6] = Y14;
                }
                f6 = 0.0f;
                this.e0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = lwbVar.T;
                if (f7 != f6) {
                    canvas2.clipRect(f6, cn.V1(f6, f7, (float) Math.pow(1.0f - lwbVar.Y, 0.4000000059604645d)), getMeasuredWidth(), cn.V1(getMeasuredHeight(), lwbVar.U, 1.0f - lwbVar.Y));
                }
                if (iwbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.e0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.h0;
                if (iwbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                f9 = f6;
                canvas2.restore();
                if (gn8Var != null) {
                }
                if (lwbVar.Q != null) {
                }
                canvas2.restore();
                if (lwb.D1) {
                }
            }
        }
        lwbVar.w.setAlpha(lwbVar.Y);
        float f38 = (f3 * 0.15f) + (lwbVar.Y * 0.1f) + 0.75f;
        lwbVar.w.setScaleX(f38);
        lwbVar.w.setScaleY(f38);
        lwbVar.w.setTranslationY(lwbVar.a0);
        lwbVar.w.setTranslationX(lwbVar.b0);
        super.dispatchDraw(canvas);
        i2 = 2;
        if (lwb.D1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        lwb lwbVar = this.m0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            lwbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        lwbVar.p();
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
        bwb bwbVar;
        int i;
        bm9 bm9Var;
        lwb lwbVar = this.m0;
        float[] fArr = lwbVar.s0;
        jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            um8 um8Var = currentPeerView.o0;
            if (um8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!um8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (lwbVar.s1 && currentPeerView != null && (bm9Var = currentPeerView.V2) != null) {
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
            Rect rect = cn.Q;
            bm9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            bm9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            lwbVar.n0 = false;
            cn.r(lwbVar.e1);
            float f3 = lwbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                lwbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wvb(this, b));
                lwbVar.K.addListener(new xvb(this, b));
                lwbVar.K.setDuration(250L);
                lwbVar.K.setInterpolator(m93.f);
                lwbVar.K.start();
            }
            if (lwbVar.Z >= 0.3f) {
                lwbVar.o(true);
            }
            lwbVar.O(false);
            lwbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            lwbVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                xtb xtbVar = currentPeerView.g0;
                qm8 qm8Var = currentPeerView.G0;
                ws5 ws5Var = currentPeerView.j0;
                if (ws5Var != null && ws5Var.c0 && xtbVar != null && !ws5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (qm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (qm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(xtbVar, motionEvent)) {
                    currentPeerView.j0.f(true);
                }
                ws5 ws5Var2 = currentPeerView.k0;
                if (ws5Var2 != null && ws5Var2.c0 && b6Var != null && !ws5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (qm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (qm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            lwbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (lwbVar.y || lwbVar.K0 || lwbVar.L0) ? false : true;
        float f4 = lwbVar.i0;
        SparseArray sparseArray = this.k0;
        if (f4 == 0.0f && !lwbVar.n0 && lwbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (bwbVar = lwbVar.r0).M0) == 0 && bwbVar.O0 == 0.0f && floatValue < 0.0f) || (i == bwbVar.getAdapter().b() - 1 && bwbVar.O0 == 0.0f && floatValue > 0.0f))) || lwbVar.b0 != 0.0f) {
                float f5 = lwbVar.b0;
                if (f5 == 0.0f) {
                    lwbVar.c0 = -floatValue;
                }
                if ((floatValue < 0.0f && lwbVar.c0 > 0.0f) || (floatValue > 0.0f && lwbVar.c0 < 0.0f)) {
                    floatValue *= 0.2f;
                }
                lwbVar.b0 = f5 - floatValue;
                lwbVar.V();
                float f6 = lwbVar.b0;
                if ((f6 > 0.0f && lwbVar.c0 < 0.0f) || (f6 < 0.0f && lwbVar.c0 > 0.0f)) {
                    lwbVar.b0 = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && lwbVar.i0 == 0.0f && !lwbVar.n0 && !lwbVar.O0 && !lwbVar.L0 && lwbVar.r0.J0 != 1) {
                    cn.t1(currentPeerView.G0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    jn8 currentPeerView2 = lwbVar.r0.getCurrentPeerView();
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
                        if (lwbVar.i0 != 0.0f && !lwbVar.j1 && lwbVar.t0 < cn.M(20.0f)) {
                            lwbVar.k(lwbVar.x.f > 0.5f);
                        }
                        jn8 w = lwbVar.w();
                        if (w != null) {
                            w.o0.z0 = false;
                        }
                    }
                    if (z && !lwbVar.e0) {
                        lwbVar.i();
                    }
                    if (!dispatchTouchEvent && (!lwb.A1 || !lwbVar.u0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            cn.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            jn8 currentPeerView22 = lwbVar.r0.getCurrentPeerView();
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

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lwb lwbVar = this.m0;
        if (lwbVar.b && !lwbVar.c) {
            e eVar = this.l0;
            cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new yvb(this));
        j38.f(lwbVar.h).b(lwbVar, j38.G5);
        j38.f(lwbVar.h).b(lwbVar, j38.E5);
        j38.f(lwbVar.h).b(lwbVar, j38.f1);
        j38.f(lwbVar.h).b(lwbVar, j38.e1);
        j38.f(lwbVar.h).b(lwbVar, j38.F5);
    }

    @Override // i6b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        lwb lwbVar = this.m0;
        j38.f(lwbVar.h).n(lwbVar, j38.G5);
        j38.f(lwbVar.h).n(lwbVar, j38.E5);
        j38.f(lwbVar.h).n(lwbVar, j38.f1);
        j38.f(lwbVar.h).n(lwbVar, j38.e1);
        j38.f(lwbVar.h).n(lwbVar, j38.F5);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01de  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        yl8 yl8Var;
        kwb kwbVar;
        jn8 currentPeerView;
        boolean z;
        boolean z2;
        vub vubVar;
        u50 u50Var;
        jn8 currentPeerView2;
        in8 in8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        yl8 yl8Var2;
        lwb lwbVar = this.m0;
        tm8 tm8Var = lwbVar.e1;
        if (motionEvent.getAction() == 0 && lwbVar.Y == 1.0f) {
            float x = motionEvent.getX();
            this.c0 = x;
            this.a0 = x;
            this.b0 = motionEvent.getY();
            lwbVar.k0 = false;
            lwbVar.j0 = (lwbVar.L0 || lwbVar.v(lwbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            lwbVar.l0 = (lwbVar.L0 || lwbVar.v(lwbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            lwbVar.O(lwbVar.j0 && !lwbVar.p1);
            jn8 w = lwbVar.w();
            if (lwbVar.j0 && w != null && (yl8Var2 = w.p0) != null) {
                yl8Var2.setAllowTouches(false);
            }
            if (lwbVar.j0 && !lwbVar.L0 && lwbVar.p1) {
                vub vubVar2 = new vub(this, (byte) 4);
                lwbVar.q1 = vubVar2;
                cn.h3(vubVar2, 150L);
            }
            if (lwbVar.j0 && !lwbVar.y && !lwbVar.L0 && !lwbVar.m1) {
                cn.h3(tm8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.b0 - motionEvent.getY());
            float abs2 = Math.abs(this.a0 - motionEvent.getX());
            if (lwbVar.d1 && lwbVar.o0 && !lwbVar.i1 && !lwbVar.n0 && (u50Var = lwbVar.J0) != null && ((kwb) u50Var.c) != null && (currentPeerView2 = lwbVar.r0.getCurrentPeerView()) != null && (in8Var = currentPeerView2.s1) != null && in8Var.b == null && in8Var.e) {
                long j = currentPeerView2.v2;
                if (j <= 0 && (storyItem = in8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (fi7.K0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    kwb kwbVar2 = (kwb) lwbVar.J0.c;
                    f = 1.0f;
                    if (((int) (kwbVar2.seek((x2 - this.c0) / cn.M(220.0f), j) * 10.0f)) != ((int) (kwbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.G0.invalidate();
                    this.c0 = x2;
                    if (abs > abs2 && !lwbVar.o0 && !lwbVar.k0 && abs > cn.e * 2.0f) {
                        lwbVar.k0 = true;
                    }
                    if (!lwbVar.n0 && !lwbVar.o0 && !lwbVar.y && lwbVar.l0) {
                        if (abs > abs2 && abs > cn.e * 2.0f) {
                            lwbVar.n0 = true;
                            currentPeerView = lwbVar.r0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.Z();
                                if (!currentPeerView.s1.f && (currentPeerView.g1 || (currentPeerView.h1 && currentPeerView.f3))) {
                                    z = true;
                                    lwbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || lwbVar.x1 != null) ? false : true;
                                    z2 = (z || currentPeerView.G2 || currentPeerView.s1.a == null || lwbVar.x1 != null) ? false : true;
                                    lwbVar.g0 = z2;
                                    if (z2 && this.f != 0) {
                                        lwbVar.g0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        lwbVar.n();
                                    }
                                    lwbVar.d0 = 0.0f;
                                    vubVar = lwbVar.q1;
                                    if (vubVar != null) {
                                        cn.r(vubVar);
                                        lwbVar.q1.run();
                                        lwbVar.q1 = null;
                                    }
                                    cn.r(tm8Var);
                                }
                            }
                            z = false;
                            lwbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || lwbVar.x1 != null) ? false : true;
                            if (z) {
                            }
                            lwbVar.g0 = z2;
                            if (z2) {
                                lwbVar.g0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            lwbVar.d0 = 0.0f;
                            vubVar = lwbVar.q1;
                            if (vubVar != null) {
                            }
                            cn.r(tm8Var);
                        }
                        lwbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                lwbVar.k0 = true;
            }
            if (!lwbVar.n0) {
                if (abs > abs2) {
                    lwbVar.n0 = true;
                    currentPeerView = lwbVar.r0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    lwbVar.p0 = (!z || currentPeerView == null || currentPeerView.h1 || currentPeerView.j1 || lwbVar.x1 != null) ? false : true;
                    if (z) {
                    }
                    lwbVar.g0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    lwbVar.d0 = 0.0f;
                    vubVar = lwbVar.q1;
                    if (vubVar != null) {
                    }
                    cn.r(tm8Var);
                }
                lwbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                cn.r(tm8Var);
                vub vubVar3 = lwbVar.q1;
                if (vubVar3 != null) {
                    cn.r(vubVar3);
                    lwbVar.q1 = null;
                }
                lwbVar.O(false);
                lwbVar.k0 = false;
                lwbVar.o0 = false;
                u50 u50Var2 = lwbVar.J0;
                if (u50Var2 != null && (kwbVar = (kwb) u50Var2.c) != null) {
                    kwbVar.setSeeking(false);
                }
                jn8 w2 = lwbVar.w();
                if (w2 != null && (yl8Var = w2.p0) != null) {
                    yl8Var.setAllowTouches(true);
                }
            }
        }
        tma tmaVar = lwbVar.x;
        boolean z3 = tmaVar != null && tmaVar.f == f;
        if (!lwbVar.n0 && !z3) {
            lwbVar.m0.onTouchEvent(motionEvent);
        }
        return lwbVar.n0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lwb lwbVar = this.m0;
        ((FrameLayout.LayoutParams) lwbVar.g1.getLayoutParams()).topMargin = cn.m - cn.M(2.0f);
        lwbVar.g1.getLayoutParams().height = cn.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yl8 yl8Var;
        int action = motionEvent.getAction();
        lwb lwbVar = this.m0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            lwbVar.n0 = false;
            lwbVar.O(false);
            if (lwbVar.Z >= 1.0f) {
                lwbVar.o(true);
            } else if (!lwbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(lwbVar.a0, 0.0f);
                lwbVar.K = ofFloat;
                ofFloat.addUpdateListener(new wvb(this, b));
                lwbVar.K.addListener(new xvb(this, b));
                lwbVar.K.setDuration(150L);
                lwbVar.K.setInterpolator(m93.f);
                lwbVar.K.start();
            }
            jn8 w = lwbVar.w();
            if (w != null && (yl8Var = w.p0) != null) {
                yl8Var.setAllowTouches(true);
            }
        }
        if (!lwbVar.n0 && !lwbVar.y && lwbVar.d0 == 0.0f && ((lwbVar.i0 == 0.0f || (!lwbVar.j0 && !lwbVar.k0)) && !lwbVar.m1)) {
            return false;
        }
        lwbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
