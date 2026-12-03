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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class vhb extends psa {
    public final SparseArray A0;
    public final /* synthetic */ e B0;
    public final /* synthetic */ hib C0;
    public float q0;
    public float r0;
    public float s0;
    public final float[] t0;
    final Path u0;
    public final RectF v0;
    public final RectF w0;
    public final RectF x0;
    public final RectF y0;
    public final RectF z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vhb(hib hibVar, Context context, e eVar) {
        super(context, null);
        this.C0 = hibVar;
        this.B0 = eVar;
        this.t0 = new float[8];
        this.u0 = new Path();
        this.v0 = new RectF();
        this.w0 = new RectF();
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new RectF();
        this.A0 = new SparseArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x06cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v6 */
    @Override // psa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        lb8 lb8Var;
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
        lcb lcbVar;
        float f12;
        Paint paint;
        View view;
        lcb lcbVar2;
        cib cibVar;
        bib bibVar;
        ob8 currentPeerView;
        ta8 ta8Var;
        lcb lcbVar3;
        byte b;
        ob8 x;
        q79 q79Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        hib hibVar = this.C0;
        RectF rectF4 = hibVar.U;
        eib eibVar = hibVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(mo2.o(-16777216, (int) ((((1.0f - hibVar.W) * 0.5f) + 0.5f) * hibVar.V * 255.0f)));
        int i3 = 0;
        if (hibVar.b) {
            boolean z3 = (1.0f - hibVar.W) * hibVar.V == 1.0f;
            if (hibVar.K0 != z3) {
                hibVar.K0 = z3;
                e eVar = this.B0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        ob8 currentPeerView2 = hibVar.o0.getCurrentPeerView();
        RectF rectF5 = this.z0;
        RectF rectF6 = this.y0;
        if (currentPeerView2 != null) {
            lb8 lb8Var2 = currentPeerView2.i1;
            if (hibVar.V0) {
                lb8Var2.a.getImageReceiver().v0(hibVar.V == 1.0f, true);
            } else {
                lb8Var2.a.getImageReceiver().v0(true, false);
            }
            if (hibVar.h1) {
                hibVar.h1 = false;
                View view2 = lb8Var2.a;
                kc0 kc0Var = lb8Var2.a;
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
                        if (view2.getParent() != hibVar.o0) {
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
                rectF6.set(f15, f16, kc0Var.getMeasuredWidth() + f15, kc0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.W0.getTop() + currentPeerView2.getTop(), hibVar.w.getMeasuredWidth(), hibVar.w.getMeasuredHeight());
                hibVar.w.getMatrix().mapRect(rectF6);
                hibVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            lb8Var = lb8Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            lb8Var = null;
        }
        hibVar.d1.setAlpha(f - hibVar.W);
        if (hibVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(hibVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        hibVar.o0.setHorizontalProgressToDismiss((hibVar.Y / hibVar.w.getMeasuredWidth()) * hibVar.V);
        if (hibVar.O != 0.0f || hibVar.P != 0.0f) {
            float f18 = hibVar.V;
            if (f18 != 1.0f) {
                if (hibVar.H0 && hibVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(x07.z(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    hibVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    hibVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!hibVar.H0 || eibVar == null || eibVar.c == null) {
                    rectF = rectF6;
                } else {
                    whb whbVar = hibVar.w;
                    rectF = rectF6;
                    whbVar.setAlpha(whbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                whb whbVar2 = hibVar.w;
                float left = (hibVar.O - whbVar2.getLeft()) - (hibVar.w.getMeasuredWidth() / 2.0f);
                float f19 = hibVar.V;
                whbVar2.setTranslationX((hibVar.Y * f19) + ((1.0f - f19) * left));
                whb whbVar3 = hibVar.w;
                float top = (hibVar.P - whbVar3.getTop()) - (hibVar.w.getMeasuredHeight() / 2.0f);
                float f20 = hibVar.V;
                whbVar3.setTranslationY((hibVar.X * f20) + ((1.0f - f20) * top));
                float T1 = pl.T1(hibVar.S / hibVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                hibVar.w.setScaleX(T1);
                hibVar.w.setScaleY(T1);
                this.u0.rewind();
                float f21 = hibVar.O;
                float f22 = hibVar.S / 2.0f;
                float f23 = hibVar.P;
                float f24 = hibVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.v0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = hibVar.H0;
                RectF rectF8 = this.w0;
                if (z4 && hibVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.W0.getTop() + hibVar.c0, getMeasuredWidth(), getMeasuredHeight() + hibVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (hibVar.H0 && hibVar.V0) {
                    rectF7.inset(pl.M(12.0f), pl.M(12.0f));
                }
                float T12 = pl.T1(rectF7.centerX(), rectF8.centerX(), hibVar.V);
                float T13 = pl.T1(rectF7.centerY(), rectF8.centerY(), hibVar.V);
                float T14 = pl.T1(rectF7.height(), rectF8.height(), f5);
                float T15 = pl.T1(rectF7.width(), rectF8.width(), f5);
                if (hibVar.H0 && hibVar.V0) {
                    rectF7.inset(-pl.M(12.0f), -pl.M(12.0f));
                }
                RectF rectF9 = pl.P;
                float f26 = T15 / 2.0f;
                float f27 = T14 / 2.0f;
                rectF9.set(T12 - f26, T13 - f27, T12 + f26, T13 + f27);
                boolean z5 = hibVar.V0;
                float[] fArr2 = this.t0;
                if (z5) {
                    float T16 = pl.T1(hibVar.S / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = T16;
                    fArr[6] = T16;
                    fArr[5] = T16;
                    fArr[4] = T16;
                    fArr[3] = T16;
                    fArr[i2] = T16;
                    fArr[z] = T16;
                    fArr[i] = T16;
                } else {
                    fArr = fArr2;
                    int[] iArr = hibVar.W0;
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
                        this.u0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = hibVar.Q;
                        if (f7 != f6 && hibVar.R != f6) {
                            canvas2.clipRect(f6, pl.T1(f6, f7, (float) Math.pow(1.0f - hibVar.V, 0.4000000059604645d)), getMeasuredWidth(), pl.T1(getMeasuredHeight(), hibVar.R, 1.0f - hibVar.V));
                        }
                        if (eibVar == null && (lcbVar3 = eibVar.m) != null && lcbVar3.w && hibVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.u0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.x0;
                        if (eibVar != null || eibVar.c == null || (currentPeerView = hibVar.o0.getCurrentPeerView()) == null || (ta8Var = currentPeerView.W0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = eibVar.c.R0;
                            rectF8.set(ta8Var.getX() + currentPeerView.getX() + hibVar.Y + hibVar.w.getLeft(), ta8Var.getY() + currentPeerView.getY() + hibVar.X + hibVar.w.getTop(), ((hibVar.Y + hibVar.w.getRight()) - (hibVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - ta8Var.getRight()), ((hibVar.X + hibVar.w.getBottom()) - (hibVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - ta8Var.getBottom()));
                            pl.X1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = eibVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            eibVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            eibVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            bib bibVar2 = eibVar.f;
                            if (bibVar2 != null) {
                                bibVar2.h(f32, canvas2, rectF10, hibVar.F);
                            }
                            eibVar.c.h(canvas2, null);
                            cib cibVar2 = eibVar.e;
                            if (cibVar2 != null) {
                                cibVar2.l(canvas2, rectF10, f32);
                            }
                            eibVar.c.v0(z6, false);
                            eibVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (lb8Var == null) {
                            kc0 kc0Var2 = lb8Var.a;
                            float f33 = hibVar.Y;
                            float f34 = hibVar.X;
                            if (hibVar.H0 && hibVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = kc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != hibVar.o0) {
                                        float x2 = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x2;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, kc0Var2.getMeasuredWidth() + f33, kc0Var2.getMeasuredHeight() + f34);
                            }
                            pl.X1(hibVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (eibVar != null && (bibVar = eibVar.f) != null) {
                                bibVar.h(1.0f - f8, canvas2, rectF10, hibVar.F);
                            }
                            if (hibVar.V0) {
                                boolean z7 = (eibVar == null || eibVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (hibVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (hibVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = eibVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), eibVar.l.x());
                                            ImageReceiver imageReceiver3 = eibVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            eibVar.l.q0((int) (rectF10.width() / 2.0f));
                                            eibVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - hibVar.V) * f2), 31);
                                            eibVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            eibVar.l.v0(z8, false);
                                            eibVar.l.k0(rectF11);
                                            eibVar.l.q0(i6);
                                        }
                                        if (eibVar != null && (cibVar = eibVar.e) != null) {
                                            cibVar.l(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (eibVar != null && (lcbVar2 = eibVar.m) != null && lcbVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - pl.M(4.0f), rectF10.top - pl.M(4.0f), rectF10.right + pl.M(4.0f), rectF10.bottom + pl.M(4.0f), es7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                kc0Var2.getImageReceiver().k0(rectF10);
                                kc0Var2.getImageReceiver().q0((int) pl.T1(rectF10.width() / 2.0f, ((eibVar == null || eibVar.b == null) ? null : Integer.valueOf((int) (eibVar.b.X0[0] * ((!eibVar.n || (view = eibVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) eibVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - hibVar.V));
                                kc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? hibVar.V : 1.0f;
                                if (eibVar == null || eibVar.k >= 1.0f || (paint = eibVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, eibVar.j);
                                    f10 = f8;
                                    f11 = pl.T1(eibVar.k, f35, f10);
                                }
                                kc0Var2.getImageReceiver().setAlpha(f11);
                                lb8Var.a(hibVar.V, canvas2, rectF10, !hib.A1);
                                kc0Var2.getImageReceiver().h(canvas2, null);
                                kc0Var2.getImageReceiver().setAlpha(f35);
                                kc0Var2.getImageReceiver().v0(false, false);
                                if (eibVar != null && (lcbVar = eibVar.m) != null && lcbVar.w) {
                                    RectF rectF12 = pl.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    ocb.k(1.0f - hibVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (hibVar.V != f12) {
                                        ImageReceiver imageReceiver22 = eibVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), eibVar.l.x());
                                        ImageReceiver imageReceiver32 = eibVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        eibVar.l.q0((int) (rectF10.width() / 2.0f));
                                        eibVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - hibVar.V) * f2), 31);
                                        eibVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        eibVar.l.v0(z82, false);
                                        eibVar.l.k0(rectF112);
                                        eibVar.l.q0(i62);
                                    }
                                    if (eibVar != null) {
                                        cibVar.l(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (hibVar.V != f12) {
                                }
                                if (eibVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (hibVar.N != null) {
                            float i7 = Utilities.i(hibVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = pl.P;
                                float f36 = hibVar.O;
                                float f37 = hibVar.P;
                                rectF13.set(f36, f37, hibVar.S + f36, hibVar.T + f37);
                                rectF13.inset(-pl.M(16.0f), -pl.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(hibVar.L, hibVar.M);
                                ((nh3) hibVar.N).K(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (hib.A1) {
                            ArrayList arrayList = hibVar.y0;
                            hibVar.W();
                            hibVar.V = f9;
                            hibVar.Q(true);
                            hibVar.d = false;
                            hib.x1 = true;
                            hibVar.c0 = hibVar.X;
                            if (eibVar.d != null && (x = hibVar.x()) != null && (q79Var = x.i1.d) != null) {
                                q79 q79Var2 = eibVar.d;
                                q79Var.c = q79Var2.c;
                                q79Var.f = q79Var2.f;
                                q79Var.b = q79Var2.b;
                                q79Var.a = System.currentTimeMillis();
                                q79Var.c();
                            }
                            hibVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            hibVar.G = ofFloat;
                            ofFloat.addUpdateListener(new phb(hibVar, (byte) 1));
                            hibVar.J0.d();
                            whb whbVar4 = hibVar.w;
                            if (whbVar4 != null) {
                                om5.c = true;
                                b = 2;
                                whbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            hibVar.G.addListener(new qhb(hibVar, b));
                            hibVar.G.setStartDelay(40L);
                            hibVar.G.setDuration(250L);
                            hibVar.G.setInterpolator(k63.f);
                            hibVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            hib.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float W1 = pl.W1(f18, iArr[i], i9);
                    fArr[z] = W1;
                    fArr[i9] = W1;
                    float W12 = pl.W1(f18, hibVar.W0[z], i9);
                    fArr[3] = W12;
                    fArr[i2] = W12;
                    float W13 = pl.W1(f18, hibVar.W0[i2], i9);
                    fArr[5] = W13;
                    fArr[4] = W13;
                    float W14 = pl.W1(f18, hibVar.W0[3], i9);
                    fArr[7] = W14;
                    fArr[6] = W14;
                }
                f6 = 0.0f;
                this.u0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = hibVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, pl.T1(f6, f7, (float) Math.pow(1.0f - hibVar.V, 0.4000000059604645d)), getMeasuredWidth(), pl.T1(getMeasuredHeight(), hibVar.R, 1.0f - hibVar.V));
                }
                if (eibVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.u0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.x0;
                if (eibVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (lb8Var == null) {
                }
                if (hibVar.N != null) {
                }
                canvas2.restore();
                if (hib.A1) {
                }
            }
        }
        hibVar.w.setAlpha(hibVar.V);
        float f38 = (f3 * 0.15f) + (hibVar.V * 0.1f) + 0.75f;
        hibVar.w.setScaleX(f38);
        hibVar.w.setScaleY(f38);
        hibVar.w.setTranslationY(hibVar.X);
        hibVar.w.setTranslationX(hibVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (hib.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        hib hibVar = this.C0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            hibVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        hibVar.p();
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
        xhb xhbVar;
        int i;
        s99 s99Var;
        hib hibVar = this.C0;
        float[] fArr = hibVar.p0;
        ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            xa8 xa8Var = currentPeerView.E0;
            if (xa8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!xa8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (hibVar.p1 && currentPeerView != null && (s99Var = currentPeerView.l3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.l3.getReactionsWindow() != null && currentPeerView.l3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.l3.getReactionsWindow().c.getTranslationY());
                currentPeerView.l3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = pl.Q;
            s99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Y0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            s99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            hibVar.k0 = false;
            pl.r(hibVar.b1);
            float f3 = hibVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                hibVar.H = ofFloat;
                ofFloat.addUpdateListener(new shb(this, b));
                hibVar.H.addListener(new thb(this, b));
                hibVar.H.setDuration(250L);
                hibVar.H.setInterpolator(k63.f);
                hibVar.H.start();
            }
            if (hibVar.W >= 0.3f) {
                hibVar.o(true);
            }
            hibVar.O(false);
            hibVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            hibVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.s0;
                tfb tfbVar = currentPeerView.w0;
                ta8 ta8Var = currentPeerView.W0;
                gk5 gk5Var = currentPeerView.z0;
                if (gk5Var != null && gk5Var.W && tfbVar != null && !gk5Var.D0.contains(motionEvent.getX() - (currentPeerView.z0.getX() + (ta8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.z0.getY() + (ta8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(tfbVar, motionEvent)) {
                    currentPeerView.z0.f(true);
                }
                gk5 gk5Var2 = currentPeerView.A0;
                if (gk5Var2 != null && gk5Var2.W && b6Var != null && !gk5Var2.D0.contains(motionEvent.getX() - (currentPeerView.A0.getX() + (ta8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.A0.getY() + (ta8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(b6Var, motionEvent)) {
                    currentPeerView.A0.f(true);
                }
            }
            hibVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (hibVar.y || hibVar.H0 || hibVar.I0) ? false : true;
        float f4 = hibVar.f0;
        SparseArray sparseArray = this.A0;
        if (f4 == 0.0f && !hibVar.k0 && hibVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (xhbVar = hibVar.o0).J0) == 0 && xhbVar.L0 == 0.0f && floatValue < 0.0f) || (i == xhbVar.getAdapter().b() - 1 && xhbVar.L0 == 0.0f && floatValue > 0.0f))) || hibVar.Y != 0.0f) {
                float f5 = hibVar.Y;
                if (f5 == 0.0f) {
                    hibVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && hibVar.Z > 0.0f) || (floatValue > 0.0f && hibVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                hibVar.Y = f5 - floatValue;
                hibVar.V();
                float f6 = hibVar.Y;
                if ((f6 > 0.0f && hibVar.Z < 0.0f) || (f6 < 0.0f && hibVar.Z > 0.0f)) {
                    hibVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && hibVar.f0 == 0.0f && !hibVar.k0 && !hibVar.L0 && !hibVar.I0 && hibVar.o0.G0 != 1) {
                    pl.r1(currentPeerView.W0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    ob8 currentPeerView2 = hibVar.o0.getCurrentPeerView();
                    currentPeerView2.R2.b(motionEvent, currentPeerView2.W0, null, null, 0);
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
                        if (hibVar.f0 != 0.0f && !hibVar.g1 && hibVar.q0 < pl.M(20.0f)) {
                            hibVar.k(hibVar.x.f > 0.5f);
                        }
                        ob8 x2 = hibVar.x();
                        if (x2 != null) {
                            x2.E0.w0 = false;
                        }
                    }
                    if (z && !hibVar.b0) {
                        hibVar.h();
                    }
                    if (!dispatchTouchEvent && (!hib.x1 || !hibVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            pl.r1(currentPeerView.W0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ob8 currentPeerView22 = hibVar.o0.getCurrentPeerView();
            currentPeerView22.R2.b(motionEvent, currentPeerView22.W0, null, null, 0);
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
        if (view == this.C0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hib hibVar = this.C0;
        if (hibVar.b && !hibVar.c) {
            e eVar = this.B0;
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new uhb(this));
        es7.f(hibVar.h).b(hibVar, es7.A5);
        es7.f(hibVar.h).b(hibVar, es7.y5);
        es7.f(hibVar.h).b(hibVar, es7.d1);
        es7.f(hibVar.h).b(hibVar, es7.c1);
        es7.f(hibVar.h).b(hibVar, es7.z5);
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        hib hibVar = this.C0;
        es7.f(hibVar.h).n(hibVar, es7.A5);
        es7.f(hibVar.h).n(hibVar, es7.y5);
        es7.f(hibVar.h).n(hibVar, es7.d1);
        es7.f(hibVar.h).n(hibVar, es7.c1);
        es7.f(hibVar.h).n(hibVar, es7.z5);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01df  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        ba8 ba8Var;
        gib gibVar;
        ob8 currentPeerView;
        boolean z;
        boolean z2;
        jcb jcbVar;
        a40 a40Var;
        ob8 currentPeerView2;
        nb8 nb8Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        ba8 ba8Var2;
        hib hibVar = this.C0;
        wa8 wa8Var = hibVar.b1;
        if (motionEvent.getAction() == 0 && hibVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.s0 = x;
            this.q0 = x;
            this.r0 = motionEvent.getY();
            hibVar.h0 = false;
            hibVar.g0 = (hibVar.I0 || hibVar.v(hibVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            hibVar.i0 = (hibVar.I0 || hibVar.v(hibVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            hibVar.O(hibVar.g0 && !hibVar.m1);
            ob8 x2 = hibVar.x();
            if (hibVar.g0 && x2 != null && (ba8Var2 = x2.F0) != null) {
                ba8Var2.setAllowTouches(false);
            }
            if (hibVar.g0 && !hibVar.I0 && hibVar.m1) {
                jcb jcbVar2 = new jcb(this, (byte) 13);
                hibVar.n1 = jcbVar2;
                pl.f3(jcbVar2, 150L);
            }
            if (hibVar.g0 && !hibVar.y && !hibVar.I0 && !hibVar.j1) {
                pl.f3(wa8Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.r0 - motionEvent.getY());
            float abs2 = Math.abs(this.q0 - motionEvent.getX());
            if (hibVar.a1 && hibVar.l0 && !hibVar.f1 && !hibVar.k0 && (a40Var = hibVar.G0) != null && ((gib) a40Var.c) != null && (currentPeerView2 = hibVar.o0.getCurrentPeerView()) != null && (nb8Var = currentPeerView2.I1) != null && nb8Var.b == null && nb8Var.e) {
                long j = currentPeerView2.L2;
                if (j <= 0 && (storyItem = nb8Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (u87.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x3 = motionEvent.getX();
                    gib gibVar2 = (gib) hibVar.G0.c;
                    f = 1.0f;
                    if (((int) (gibVar2.seek((x3 - this.s0) / pl.M(220.0f), j) * 10.0f)) != ((int) (gibVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.W0.invalidate();
                    this.s0 = x3;
                    if (abs > abs2 && !hibVar.l0 && !hibVar.h0 && abs > pl.e * 2.0f) {
                        hibVar.h0 = true;
                    }
                    if (!hibVar.k0 && !hibVar.l0 && !hibVar.y && hibVar.i0) {
                        if (abs > abs2 && abs > pl.e * 2.0f) {
                            hibVar.k0 = true;
                            currentPeerView = hibVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.h0();
                                if (!currentPeerView.I1.f && (currentPeerView.w1 || (currentPeerView.x1 && currentPeerView.v3))) {
                                    z = true;
                                    hibVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || hibVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.W2 || currentPeerView.I1.a == null || hibVar.u1 != null) ? false : true;
                                    hibVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        hibVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        hibVar.m();
                                    }
                                    hibVar.a0 = 0.0f;
                                    jcbVar = hibVar.n1;
                                    if (jcbVar != null) {
                                        pl.r(jcbVar);
                                        hibVar.n1.run();
                                        hibVar.n1 = null;
                                    }
                                    pl.r(wa8Var);
                                }
                            }
                            z = false;
                            hibVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || hibVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            hibVar.d0 = z2;
                            if (z2) {
                                hibVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            hibVar.a0 = 0.0f;
                            jcbVar = hibVar.n1;
                            if (jcbVar != null) {
                            }
                            pl.r(wa8Var);
                        }
                        hibVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                hibVar.h0 = true;
            }
            if (!hibVar.k0) {
                if (abs > abs2) {
                    hibVar.k0 = true;
                    currentPeerView = hibVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    hibVar.m0 = (!z || currentPeerView == null || currentPeerView.x1 || currentPeerView.z1 || hibVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    hibVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    hibVar.a0 = 0.0f;
                    jcbVar = hibVar.n1;
                    if (jcbVar != null) {
                    }
                    pl.r(wa8Var);
                }
                hibVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                pl.r(wa8Var);
                jcb jcbVar3 = hibVar.n1;
                if (jcbVar3 != null) {
                    pl.r(jcbVar3);
                    hibVar.n1 = null;
                }
                hibVar.O(false);
                hibVar.h0 = false;
                hibVar.l0 = false;
                a40 a40Var2 = hibVar.G0;
                if (a40Var2 != null && (gibVar = (gib) a40Var2.c) != null) {
                    gibVar.setSeeking(false);
                }
                ob8 x4 = hibVar.x();
                if (x4 != null && (ba8Var = x4.F0) != null) {
                    ba8Var.setAllowTouches(true);
                }
            }
        }
        r9a r9aVar = hibVar.x;
        boolean z3 = r9aVar != null && r9aVar.f == f;
        if (!hibVar.k0 && !z3) {
            hibVar.j0.onTouchEvent(motionEvent);
        }
        return hibVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        hib hibVar = this.C0;
        ((FrameLayout.LayoutParams) hibVar.d1.getLayoutParams()).topMargin = pl.m - pl.M(2.0f);
        hibVar.d1.getLayoutParams().height = pl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ba8 ba8Var;
        int action = motionEvent.getAction();
        hib hibVar = this.C0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            hibVar.k0 = false;
            hibVar.O(false);
            if (hibVar.W >= 1.0f) {
                hibVar.o(true);
            } else if (!hibVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hibVar.X, 0.0f);
                hibVar.H = ofFloat;
                ofFloat.addUpdateListener(new shb(this, b));
                hibVar.H.addListener(new thb(this, b));
                hibVar.H.setDuration(150L);
                hibVar.H.setInterpolator(k63.f);
                hibVar.H.start();
            }
            ob8 x = hibVar.x();
            if (x != null && (ba8Var = x.F0) != null) {
                ba8Var.setAllowTouches(true);
            }
        }
        if (!hibVar.k0 && !hibVar.y && hibVar.a0 == 0.0f && ((hibVar.f0 == 0.0f || (!hibVar.g0 && !hibVar.h0)) && !hibVar.j1)) {
            return false;
        }
        hibVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.C0.g0 = false;
    }
}
