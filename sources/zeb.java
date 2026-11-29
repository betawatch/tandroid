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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class zeb extends rpa {
    public float m0;
    public float n0;
    public float o0;
    public final float[] p0;
    final Path q0;
    public final RectF r0;
    public final RectF s0;
    public final RectF t0;
    public final RectF u0;
    public final RectF v0;
    public final SparseArray w0;
    public final /* synthetic */ e x0;
    public final /* synthetic */ lfb y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zeb(lfb lfbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = lfbVar;
        this.x0 = eVar;
        this.p0 = new float[8];
        this.q0 = new Path();
        this.r0 = new RectF();
        this.s0 = new RectF();
        this.t0 = new RectF();
        this.u0 = new RectF();
        this.v0 = new RectF();
        this.w0 = new SparseArray();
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
    @Override // rpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        u88 u88Var;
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
        n9b n9bVar;
        float f12;
        Paint paint;
        View view;
        n9b n9bVar2;
        gfb gfbVar;
        ffb ffbVar;
        x88 currentPeerView;
        c88 c88Var;
        n9b n9bVar3;
        byte b;
        x88 w;
        v49 v49Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        lfb lfbVar = this.y0;
        RectF rectF4 = lfbVar.U;
        ifb ifbVar = lfbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(co2.p(-16777216, (int) ((((1.0f - lfbVar.W) * 0.5f) + 0.5f) * lfbVar.V * 255.0f)));
        int i3 = 0;
        if (lfbVar.b) {
            boolean z3 = (1.0f - lfbVar.W) * lfbVar.V == 1.0f;
            if (lfbVar.K0 != z3) {
                lfbVar.K0 = z3;
                e eVar = this.x0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        x88 currentPeerView2 = lfbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.v0;
        RectF rectF6 = this.u0;
        if (currentPeerView2 != null) {
            u88 u88Var2 = currentPeerView2.e1;
            if (lfbVar.V0) {
                u88Var2.a.getImageReceiver().v0(lfbVar.V == 1.0f, true);
            } else {
                u88Var2.a.getImageReceiver().v0(true, false);
            }
            if (lfbVar.h1) {
                lfbVar.h1 = false;
                View view2 = u88Var2.a;
                mc0 mc0Var = u88Var2.a;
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
                        if (view2.getParent() != lfbVar.o0) {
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
                rectF6.set(f15, f16, mc0Var.getMeasuredWidth() + f15, mc0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.S0.getTop() + currentPeerView2.getTop(), lfbVar.w.getMeasuredWidth(), lfbVar.w.getMeasuredHeight());
                lfbVar.w.getMatrix().mapRect(rectF6);
                lfbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            u88Var = u88Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            u88Var = null;
        }
        lfbVar.d1.setAlpha(f - lfbVar.W);
        if (lfbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(lfbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        lfbVar.o0.setHorizontalProgressToDismiss((lfbVar.Y / lfbVar.w.getMeasuredWidth()) * lfbVar.V);
        if (lfbVar.O != 0.0f || lfbVar.P != 0.0f) {
            float f18 = lfbVar.V;
            if (f18 != 1.0f) {
                if (lfbVar.H0 && lfbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(ow6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    lfbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    lfbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!lfbVar.H0 || ifbVar == null || ifbVar.c == null) {
                    rectF = rectF6;
                } else {
                    afb afbVar = lfbVar.w;
                    rectF = rectF6;
                    afbVar.setAlpha(afbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                afb afbVar2 = lfbVar.w;
                float left = (lfbVar.O - afbVar2.getLeft()) - (lfbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = lfbVar.V;
                afbVar2.setTranslationX((lfbVar.Y * f19) + ((1.0f - f19) * left));
                afb afbVar3 = lfbVar.w;
                float top = (lfbVar.P - afbVar3.getTop()) - (lfbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = lfbVar.V;
                afbVar3.setTranslationY((lfbVar.X * f20) + ((1.0f - f20) * top));
                float R1 = hm.R1(lfbVar.S / lfbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                lfbVar.w.setScaleX(R1);
                lfbVar.w.setScaleY(R1);
                this.q0.rewind();
                float f21 = lfbVar.O;
                float f22 = lfbVar.S / 2.0f;
                float f23 = lfbVar.P;
                float f24 = lfbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.r0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = lfbVar.H0;
                RectF rectF8 = this.s0;
                if (z4 && lfbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.S0.getTop() + lfbVar.c0, getMeasuredWidth(), getMeasuredHeight() + lfbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (lfbVar.H0 && lfbVar.V0) {
                    rectF7.inset(hm.L(12.0f), hm.L(12.0f));
                }
                float R12 = hm.R1(rectF7.centerX(), rectF8.centerX(), lfbVar.V);
                float R13 = hm.R1(rectF7.centerY(), rectF8.centerY(), lfbVar.V);
                float R14 = hm.R1(rectF7.height(), rectF8.height(), f5);
                float R15 = hm.R1(rectF7.width(), rectF8.width(), f5);
                if (lfbVar.H0 && lfbVar.V0) {
                    rectF7.inset(-hm.L(12.0f), -hm.L(12.0f));
                }
                RectF rectF9 = hm.P;
                float f26 = R15 / 2.0f;
                float f27 = R14 / 2.0f;
                rectF9.set(R12 - f26, R13 - f27, R12 + f26, R13 + f27);
                boolean z5 = lfbVar.V0;
                float[] fArr2 = this.p0;
                if (z5) {
                    float R16 = hm.R1(lfbVar.S / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = R16;
                    fArr[6] = R16;
                    fArr[5] = R16;
                    fArr[4] = R16;
                    fArr[3] = R16;
                    fArr[i2] = R16;
                    fArr[z] = R16;
                    fArr[i] = R16;
                } else {
                    fArr = fArr2;
                    int[] iArr = lfbVar.W0;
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
                        this.q0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                        canvas2.save();
                        f7 = lfbVar.Q;
                        if (f7 != f6 && lfbVar.R != f6) {
                            canvas2.clipRect(f6, hm.R1(f6, f7, (float) Math.pow(1.0f - lfbVar.V, 0.4000000059604645d)), getMeasuredWidth(), hm.R1(getMeasuredHeight(), lfbVar.R, 1.0f - lfbVar.V));
                        }
                        if (ifbVar == null && (n9bVar3 = ifbVar.m) != null && n9bVar3.w && lfbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.q0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.t0;
                        if (ifbVar != null || ifbVar.c == null || (currentPeerView = lfbVar.o0.getCurrentPeerView()) == null || (c88Var = currentPeerView.S0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = ifbVar.c.R0;
                            rectF8.set(c88Var.getX() + currentPeerView.getX() + lfbVar.Y + lfbVar.w.getLeft(), c88Var.getY() + currentPeerView.getY() + lfbVar.X + lfbVar.w.getTop(), ((lfbVar.Y + lfbVar.w.getRight()) - (lfbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - c88Var.getRight()), ((lfbVar.X + lfbVar.w.getBottom()) - (lfbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - c88Var.getBottom()));
                            hm.X1(rectF7, rectF8, f18, rectF10);
                            ImageReceiver imageReceiver = ifbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            ifbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            ifbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            ffb ffbVar2 = ifbVar.f;
                            if (ffbVar2 != null) {
                                ffbVar2.f(f32, canvas2, rectF10, lfbVar.F);
                            }
                            ifbVar.c.h(canvas2, null);
                            gfb gfbVar2 = ifbVar.e;
                            if (gfbVar2 != null) {
                                gfbVar2.j(canvas2, rectF10, f32);
                            }
                            ifbVar.c.v0(z6, false);
                            ifbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (u88Var == null) {
                            mc0 mc0Var2 = u88Var.a;
                            float f33 = lfbVar.Y;
                            float f34 = lfbVar.X;
                            if (lfbVar.H0 && lfbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = mc0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != lfbVar.o0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, mc0Var2.getMeasuredWidth() + f33, mc0Var2.getMeasuredHeight() + f34);
                            }
                            hm.X1(rectF3, rectF8, lfbVar.V, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (ifbVar != null && (ffbVar = ifbVar.f) != null) {
                                ffbVar.f(1.0f - f8, canvas2, rectF10, lfbVar.F);
                            }
                            if (lfbVar.V0) {
                                boolean z7 = (ifbVar == null || ifbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (lfbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (lfbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = ifbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), ifbVar.l.x());
                                            ImageReceiver imageReceiver3 = ifbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            ifbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            ifbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - lfbVar.V) * f2), 31);
                                            ifbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            ifbVar.l.v0(z8, false);
                                            ifbVar.l.k0(rectF11);
                                            ifbVar.l.q0(i6);
                                        }
                                        if (ifbVar != null && (gfbVar = ifbVar.e) != null) {
                                            gfbVar.j(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (ifbVar != null && (n9bVar2 = ifbVar.m) != null && n9bVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - hm.L(4.0f), rectF10.top - hm.L(4.0f), rectF10.right + hm.L(4.0f), rectF10.bottom + hm.L(4.0f), op7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                mc0Var2.getImageReceiver().k0(rectF10);
                                mc0Var2.getImageReceiver().q0((int) hm.R1(rectF10.width() / 2.0f, ((ifbVar == null || ifbVar.b == null) ? null : Integer.valueOf((int) (ifbVar.b.X0[0] * ((!ifbVar.n || (view = ifbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) ifbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - lfbVar.V));
                                mc0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? lfbVar.V : 1.0f;
                                if (ifbVar == null || ifbVar.k >= 1.0f || (paint = ifbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, ifbVar.j);
                                    f10 = f8;
                                    f11 = hm.R1(ifbVar.k, f35, f10);
                                }
                                mc0Var2.getImageReceiver().setAlpha(f11);
                                u88Var.a(lfbVar.V, canvas2, rectF10, !lfb.A1);
                                mc0Var2.getImageReceiver().h(canvas2, null);
                                mc0Var2.getImageReceiver().setAlpha(f35);
                                mc0Var2.getImageReceiver().v0(false, false);
                                if (ifbVar != null && (n9bVar = ifbVar.m) != null && n9bVar.w) {
                                    RectF rectF12 = hm.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    q9b.k(1.0f - lfbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (lfbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = ifbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), ifbVar.l.x());
                                        ImageReceiver imageReceiver32 = ifbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        ifbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        ifbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - lfbVar.V) * f2), 31);
                                        ifbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        ifbVar.l.v0(z82, false);
                                        ifbVar.l.k0(rectF112);
                                        ifbVar.l.q0(i62);
                                    }
                                    if (ifbVar != null) {
                                        gfbVar.j(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (lfbVar.V != f12) {
                                }
                                if (ifbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (lfbVar.N != null) {
                            float i7 = Utilities.i(lfbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = hm.P;
                                float f36 = lfbVar.O;
                                float f37 = lfbVar.P;
                                rectF13.set(f36, f37, lfbVar.S + f36, lfbVar.T + f37);
                                rectF13.inset(-hm.L(16.0f), -hm.L(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(lfbVar.L, lfbVar.M);
                                ((xg3) lfbVar.N).J(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (lfb.A1) {
                            ArrayList arrayList = lfbVar.y0;
                            lfbVar.W();
                            lfbVar.V = f9;
                            lfbVar.Q(true);
                            lfbVar.d = false;
                            lfb.x1 = true;
                            lfbVar.c0 = lfbVar.X;
                            if (ifbVar.d != null && (w = lfbVar.w()) != null && (v49Var = w.e1.d) != null) {
                                v49 v49Var2 = ifbVar.d;
                                v49Var.c = v49Var2.c;
                                v49Var.f = v49Var2.f;
                                v49Var.b = v49Var2.b;
                                v49Var.a = System.currentTimeMillis();
                                v49Var.c();
                            }
                            lfbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            lfbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new teb(lfbVar, (byte) 1));
                            lfbVar.J0.d();
                            afb afbVar4 = lfbVar.w;
                            if (afbVar4 != null) {
                                mk5.c = true;
                                b = 2;
                                afbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            lfbVar.G.addListener(new ueb(lfbVar, b));
                            lfbVar.G.setStartDelay(40L);
                            lfbVar.G.setDuration(250L);
                            lfbVar.G.setInterpolator(r53.f);
                            lfbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            lfb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float U1 = hm.U1(f18, iArr[i], i9);
                    fArr[z] = U1;
                    fArr[i9] = U1;
                    float U12 = hm.U1(f18, lfbVar.W0[z], i9);
                    fArr[3] = U12;
                    fArr[i2] = U12;
                    float U13 = hm.U1(f18, lfbVar.W0[i2], i9);
                    fArr[5] = U13;
                    fArr[4] = U13;
                    float U14 = hm.U1(f18, lfbVar.W0[3], i9);
                    fArr[7] = U14;
                    fArr[6] = U14;
                }
                f6 = 0.0f;
                this.q0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = lfbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, hm.R1(f6, f7, (float) Math.pow(1.0f - lfbVar.V, 0.4000000059604645d)), getMeasuredWidth(), hm.R1(getMeasuredHeight(), lfbVar.R, 1.0f - lfbVar.V));
                }
                if (ifbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.q0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.t0;
                if (ifbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (u88Var == null) {
                }
                if (lfbVar.N != null) {
                }
                canvas2.restore();
                if (lfb.A1) {
                }
            }
        }
        lfbVar.w.setAlpha(lfbVar.V);
        float f38 = (f3 * 0.15f) + (lfbVar.V * 0.1f) + 0.75f;
        lfbVar.w.setScaleX(f38);
        lfbVar.w.setScaleY(f38);
        lfbVar.w.setTranslationY(lfbVar.X);
        lfbVar.w.setTranslationX(lfbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (lfb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        lfb lfbVar = this.y0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            lfbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        lfbVar.p();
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
        bfb bfbVar;
        int i;
        x69 x69Var;
        lfb lfbVar = this.y0;
        float[] fArr = lfbVar.p0;
        x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            h88 h88Var = currentPeerView.A0;
            if (h88Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!h88Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (lfbVar.p1 && currentPeerView != null && (x69Var = currentPeerView.h3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.h3.getReactionsWindow() != null && currentPeerView.h3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.h3.getReactionsWindow().c.getTranslationY());
                currentPeerView.h3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = hm.Q;
            x69Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            x69Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            lfbVar.k0 = false;
            hm.r(lfbVar.b1);
            float f3 = lfbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                lfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new web(this, b));
                lfbVar.H.addListener(new xeb(this, b));
                lfbVar.H.setDuration(250L);
                lfbVar.H.setInterpolator(r53.f);
                lfbVar.H.start();
            }
            if (lfbVar.W >= 0.3f) {
                lfbVar.o(true);
            }
            lfbVar.O(false);
            lfbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            lfbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                xcb xcbVar = currentPeerView.s0;
                c88 c88Var = currentPeerView.S0;
                ei5 ei5Var = currentPeerView.v0;
                if (ei5Var != null && ei5Var.W && xcbVar != null && !ei5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (c88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (c88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(xcbVar, motionEvent)) {
                    currentPeerView.v0.f(true);
                }
                ei5 ei5Var2 = currentPeerView.w0;
                if (ei5Var2 != null && ei5Var2.W && b6Var != null && !ei5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (c88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (c88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            lfbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (lfbVar.y || lfbVar.H0 || lfbVar.I0) ? false : true;
        float f4 = lfbVar.f0;
        SparseArray sparseArray = this.w0;
        if (f4 == 0.0f && !lfbVar.k0 && lfbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (bfbVar = lfbVar.o0).J0) == 0 && bfbVar.L0 == 0.0f && floatValue < 0.0f) || (i == bfbVar.getAdapter().b() - 1 && bfbVar.L0 == 0.0f && floatValue > 0.0f))) || lfbVar.Y != 0.0f) {
                float f5 = lfbVar.Y;
                if (f5 == 0.0f) {
                    lfbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && lfbVar.Z > 0.0f) || (floatValue > 0.0f && lfbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                lfbVar.Y = f5 - floatValue;
                lfbVar.V();
                float f6 = lfbVar.Y;
                if ((f6 > 0.0f && lfbVar.Z < 0.0f) || (f6 < 0.0f && lfbVar.Z > 0.0f)) {
                    lfbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && lfbVar.f0 == 0.0f && !lfbVar.k0 && !lfbVar.L0 && !lfbVar.I0 && lfbVar.o0.G0 != 1) {
                    hm.p1(currentPeerView.S0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    x88 currentPeerView2 = lfbVar.o0.getCurrentPeerView();
                    currentPeerView2.N2.b(motionEvent, currentPeerView2.S0, null, null, 0);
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
                        if (lfbVar.f0 != 0.0f && !lfbVar.g1 && lfbVar.q0 < hm.L(20.0f)) {
                            lfbVar.k(lfbVar.x.f > 0.5f);
                        }
                        x88 w = lfbVar.w();
                        if (w != null) {
                            w.A0.w0 = false;
                        }
                    }
                    if (z && !lfbVar.b0) {
                        lfbVar.h();
                    }
                    if (!dispatchTouchEvent && (!lfb.x1 || !lfbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            hm.p1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            x88 currentPeerView22 = lfbVar.o0.getCurrentPeerView();
            currentPeerView22.N2.b(motionEvent, currentPeerView22.S0, null, null, 0);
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
        if (view == this.y0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lfb lfbVar = this.y0;
        if (lfbVar.b && !lfbVar.c) {
            e eVar = this.x0;
            hm.V2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new yeb(this));
        op7.f(lfbVar.h).b(lfbVar, op7.A5);
        op7.f(lfbVar.h).b(lfbVar, op7.y5);
        op7.f(lfbVar.h).b(lfbVar, op7.d1);
        op7.f(lfbVar.h).b(lfbVar, op7.c1);
        op7.f(lfbVar.h).b(lfbVar, op7.z5);
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        lfb lfbVar = this.y0;
        op7.f(lfbVar.h).n(lfbVar, op7.A5);
        op7.f(lfbVar.h).n(lfbVar, op7.y5);
        op7.f(lfbVar.h).n(lfbVar, op7.d1);
        op7.f(lfbVar.h).n(lfbVar, op7.c1);
        op7.f(lfbVar.h).n(lfbVar, op7.z5);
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
        k78 k78Var;
        kfb kfbVar;
        x88 currentPeerView;
        boolean z;
        boolean z2;
        bab babVar;
        c40 c40Var;
        x88 currentPeerView2;
        w88 w88Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        k78 k78Var2;
        lfb lfbVar = this.y0;
        g88 g88Var = lfbVar.b1;
        if (motionEvent.getAction() == 0 && lfbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.o0 = x;
            this.m0 = x;
            this.n0 = motionEvent.getY();
            lfbVar.h0 = false;
            lfbVar.g0 = (lfbVar.I0 || lfbVar.v(lfbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            lfbVar.i0 = (lfbVar.I0 || lfbVar.v(lfbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            lfbVar.O(lfbVar.g0 && !lfbVar.m1);
            x88 w = lfbVar.w();
            if (lfbVar.g0 && w != null && (k78Var2 = w.B0) != null) {
                k78Var2.setAllowTouches(false);
            }
            if (lfbVar.g0 && !lfbVar.I0 && lfbVar.m1) {
                bab babVar2 = new bab(this, (byte) 11);
                lfbVar.n1 = babVar2;
                hm.d3(babVar2, 150L);
            }
            if (lfbVar.g0 && !lfbVar.y && !lfbVar.I0 && !lfbVar.j1) {
                hm.d3(g88Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.n0 - motionEvent.getY());
            float abs2 = Math.abs(this.m0 - motionEvent.getX());
            if (lfbVar.a1 && lfbVar.l0 && !lfbVar.f1 && !lfbVar.k0 && (c40Var = lfbVar.G0) != null && ((kfb) c40Var.c) != null && (currentPeerView2 = lfbVar.o0.getCurrentPeerView()) != null && (w88Var = currentPeerView2.E1) != null && w88Var.b == null && w88Var.e) {
                long j = currentPeerView2.H2;
                if (j <= 0 && (storyItem = w88Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (s67.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    kfb kfbVar2 = (kfb) lfbVar.G0.c;
                    f = 1.0f;
                    if (((int) (kfbVar2.seek((x2 - this.o0) / hm.L(220.0f), j) * 10.0f)) != ((int) (kfbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.S0.invalidate();
                    this.o0 = x2;
                    if (abs > abs2 && !lfbVar.l0 && !lfbVar.h0 && abs > hm.e * 2.0f) {
                        lfbVar.h0 = true;
                    }
                    if (!lfbVar.k0 && !lfbVar.l0 && !lfbVar.y && lfbVar.i0) {
                        if (abs > abs2 && abs > hm.e * 2.0f) {
                            lfbVar.k0 = true;
                            currentPeerView = lfbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.f0();
                                if (!currentPeerView.E1.f && (currentPeerView.s1 || (currentPeerView.t1 && currentPeerView.r3))) {
                                    z = true;
                                    lfbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || lfbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.S2 || currentPeerView.E1.a == null || lfbVar.u1 != null) ? false : true;
                                    lfbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        lfbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        lfbVar.m();
                                    }
                                    lfbVar.a0 = 0.0f;
                                    babVar = lfbVar.n1;
                                    if (babVar != null) {
                                        hm.r(babVar);
                                        lfbVar.n1.run();
                                        lfbVar.n1 = null;
                                    }
                                    hm.r(g88Var);
                                }
                            }
                            z = false;
                            lfbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || lfbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            lfbVar.d0 = z2;
                            if (z2) {
                                lfbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            lfbVar.a0 = 0.0f;
                            babVar = lfbVar.n1;
                            if (babVar != null) {
                            }
                            hm.r(g88Var);
                        }
                        lfbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                lfbVar.h0 = true;
            }
            if (!lfbVar.k0) {
                if (abs > abs2) {
                    lfbVar.k0 = true;
                    currentPeerView = lfbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    lfbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || lfbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    lfbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    lfbVar.a0 = 0.0f;
                    babVar = lfbVar.n1;
                    if (babVar != null) {
                    }
                    hm.r(g88Var);
                }
                lfbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                hm.r(g88Var);
                bab babVar3 = lfbVar.n1;
                if (babVar3 != null) {
                    hm.r(babVar3);
                    lfbVar.n1 = null;
                }
                lfbVar.O(false);
                lfbVar.h0 = false;
                lfbVar.l0 = false;
                c40 c40Var2 = lfbVar.G0;
                if (c40Var2 != null && (kfbVar = (kfb) c40Var2.c) != null) {
                    kfbVar.setSeeking(false);
                }
                x88 w2 = lfbVar.w();
                if (w2 != null && (k78Var = w2.B0) != null) {
                    k78Var.setAllowTouches(true);
                }
            }
        }
        y6a y6aVar = lfbVar.x;
        boolean z3 = y6aVar != null && y6aVar.f == f;
        if (!lfbVar.k0 && !z3) {
            lfbVar.j0.onTouchEvent(motionEvent);
        }
        return lfbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lfb lfbVar = this.y0;
        ((FrameLayout.LayoutParams) lfbVar.d1.getLayoutParams()).topMargin = hm.m - hm.L(2.0f);
        lfbVar.d1.getLayoutParams().height = hm.L(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k78 k78Var;
        int action = motionEvent.getAction();
        lfb lfbVar = this.y0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            lfbVar.k0 = false;
            lfbVar.O(false);
            if (lfbVar.W >= 1.0f) {
                lfbVar.o(true);
            } else if (!lfbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(lfbVar.X, 0.0f);
                lfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new web(this, b));
                lfbVar.H.addListener(new xeb(this, b));
                lfbVar.H.setDuration(150L);
                lfbVar.H.setInterpolator(r53.f);
                lfbVar.H.start();
            }
            x88 w = lfbVar.w();
            if (w != null && (k78Var = w.B0) != null) {
                k78Var.setAllowTouches(true);
            }
        }
        if (!lfbVar.k0 && !lfbVar.y && lfbVar.a0 == 0.0f && ((lfbVar.f0 == 0.0f || (!lfbVar.g0 && !lfbVar.h0)) && !lfbVar.j1)) {
            return false;
        }
        lfbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
