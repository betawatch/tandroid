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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class xfb extends rqa {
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
    public final /* synthetic */ jgb y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xfb(jgb jgbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = jgbVar;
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
    @Override // rqa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        int i;
        q98 q98Var;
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
        mab mabVar;
        float f12;
        Paint paint;
        View view;
        mab mabVar2;
        egb egbVar;
        dgb dgbVar;
        t98 currentPeerView;
        z88 z88Var;
        mab mabVar3;
        byte b;
        t98 w;
        u59 u59Var;
        boolean z2;
        float f13;
        Canvas canvas2 = canvas;
        jgb jgbVar = this.y0;
        RectF rectF4 = jgbVar.U;
        ggb ggbVar = jgbVar.t0;
        float f14 = 1.0f;
        canvas2.drawColor(fn2.o(-16777216, (int) ((((1.0f - jgbVar.W) * 0.5f) + 0.5f) * jgbVar.V * 255.0f)));
        int i3 = 0;
        if (jgbVar.b) {
            boolean z3 = (1.0f - jgbVar.W) * jgbVar.V == 1.0f;
            if (jgbVar.K0 != z3) {
                jgbVar.K0 = z3;
                e eVar = this.x0;
                if (eVar.getLayoutContainer() != null) {
                    eVar.getLayoutContainer().invalidate();
                }
            }
        }
        t98 currentPeerView2 = jgbVar.o0.getCurrentPeerView();
        RectF rectF5 = this.v0;
        RectF rectF6 = this.u0;
        if (currentPeerView2 != null) {
            q98 q98Var2 = currentPeerView2.e1;
            if (jgbVar.V0) {
                q98Var2.a.getImageReceiver().v0(jgbVar.V == 1.0f, true);
            } else {
                q98Var2.a.getImageReceiver().v0(true, false);
            }
            if (jgbVar.h1) {
                jgbVar.h1 = false;
                View view2 = q98Var2.a;
                mb0 mb0Var = q98Var2.a;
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
                        if (view2.getParent() != jgbVar.o0) {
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
                rectF6.set(f15, f16, mb0Var.getMeasuredWidth() + f15, mb0Var.getMeasuredHeight() + f16);
                rectF5.set(0.0f, currentPeerView2.S0.getTop() + currentPeerView2.getTop(), jgbVar.w.getMeasuredWidth(), jgbVar.w.getMeasuredHeight());
                jgbVar.w.getMatrix().mapRect(rectF6);
                jgbVar.w.getMatrix().mapRect(rectF5);
            } else {
                f = 1.0f;
                f2 = 255.0f;
                z2 = true;
                i = 0;
            }
            q98Var = q98Var2;
            z = z2;
        } else {
            f = 1.0f;
            f2 = 255.0f;
            z = 1;
            i = 0;
            q98Var = null;
        }
        jgbVar.d1.setAlpha(f - jgbVar.W);
        if (jgbVar.Y == 0.0f) {
            float f17 = f;
            f3 = f17 - Utilities.i(Math.abs(jgbVar.X / getMeasuredHeight()), f17, 0.0f);
        } else {
            f3 = 1.0f;
        }
        jgbVar.o0.setHorizontalProgressToDismiss((jgbVar.Y / jgbVar.w.getMeasuredWidth()) * jgbVar.V);
        if (jgbVar.O != 0.0f || jgbVar.P != 0.0f) {
            float f18 = jgbVar.V;
            if (f18 != 1.0f) {
                if (jgbVar.H0 && jgbVar.V0) {
                    float i5 = 1.0f - Utilities.i(((1.0f - f18) - 0.8f) / 0.100000024f, 1.0f, 0.0f);
                    f4 = 0.15f;
                    f5 = Utilities.i(uv6.B(1.0f, i5, 0.05f, f18), 1.0f, 0.0f);
                    i2 = 2;
                    jgbVar.w.setAlpha(i5);
                } else {
                    f4 = 0.15f;
                    i2 = 2;
                    jgbVar.w.setAlpha(1.0f);
                    f5 = f18;
                }
                if (!jgbVar.H0 || ggbVar == null || ggbVar.c == null) {
                    rectF = rectF6;
                } else {
                    yfb yfbVar = jgbVar.w;
                    rectF = rectF6;
                    yfbVar.setAlpha(yfbVar.getAlpha() * ((float) Math.pow(f18, 0.20000000298023224d)));
                }
                yfb yfbVar2 = jgbVar.w;
                float left = (jgbVar.O - yfbVar2.getLeft()) - (jgbVar.w.getMeasuredWidth() / 2.0f);
                float f19 = jgbVar.V;
                yfbVar2.setTranslationX((jgbVar.Y * f19) + ((1.0f - f19) * left));
                yfb yfbVar3 = jgbVar.w;
                float top = (jgbVar.P - yfbVar3.getTop()) - (jgbVar.w.getMeasuredHeight() / 2.0f);
                float f20 = jgbVar.V;
                yfbVar3.setTranslationY((jgbVar.X * f20) + ((1.0f - f20) * top));
                float S1 = hl.S1(jgbVar.S / jgbVar.w.getMeasuredWidth(), (f3 * f4) + 0.85f, f5);
                jgbVar.w.setScaleX(S1);
                jgbVar.w.setScaleY(S1);
                this.q0.rewind();
                float f21 = jgbVar.O;
                float f22 = jgbVar.S / 2.0f;
                float f23 = jgbVar.P;
                float f24 = jgbVar.T / 2.0f;
                float f25 = f24 + f23;
                RectF rectF7 = this.r0;
                rectF7.set(f21 - f22, f23 - f24, f22 + f21, f25);
                boolean z4 = jgbVar.H0;
                RectF rectF8 = this.s0;
                if (z4 && jgbVar.V0) {
                    rectF8.set(rectF5);
                } else if (currentPeerView2 != null) {
                    rectF8.set(0.0f, currentPeerView2.S0.getTop() + jgbVar.c0, getMeasuredWidth(), getMeasuredHeight() + jgbVar.c0);
                } else {
                    rectF8.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                if (jgbVar.H0 && jgbVar.V0) {
                    rectF7.inset(hl.M(12.0f), hl.M(12.0f));
                }
                float S12 = hl.S1(rectF7.centerX(), rectF8.centerX(), jgbVar.V);
                float S13 = hl.S1(rectF7.centerY(), rectF8.centerY(), jgbVar.V);
                float S14 = hl.S1(rectF7.height(), rectF8.height(), f5);
                float S15 = hl.S1(rectF7.width(), rectF8.width(), f5);
                if (jgbVar.H0 && jgbVar.V0) {
                    rectF7.inset(-hl.M(12.0f), -hl.M(12.0f));
                }
                RectF rectF9 = hl.P;
                float f26 = S15 / 2.0f;
                float f27 = S14 / 2.0f;
                rectF9.set(S12 - f26, S13 - f27, S12 + f26, S13 + f27);
                boolean z5 = jgbVar.V0;
                float[] fArr2 = this.p0;
                if (z5) {
                    float S16 = hl.S1(jgbVar.S / 2.0f, 0.0f, f5);
                    fArr = fArr2;
                    fArr[7] = S16;
                    fArr[6] = S16;
                    fArr[5] = S16;
                    fArr[4] = S16;
                    fArr[3] = S16;
                    fArr[i2] = S16;
                    fArr[z] = S16;
                    fArr[i] = S16;
                } else {
                    fArr = fArr2;
                    int[] iArr = jgbVar.W0;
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
                        f7 = jgbVar.Q;
                        if (f7 != f6 && jgbVar.R != f6) {
                            canvas2.clipRect(f6, hl.S1(f6, f7, (float) Math.pow(1.0f - jgbVar.V, 0.4000000059604645d)), getMeasuredWidth(), hl.S1(getMeasuredHeight(), jgbVar.R, 1.0f - jgbVar.V));
                        }
                        if (ggbVar == null && (mabVar3 = ggbVar.m) != null && mabVar3.w && jgbVar.V0) {
                            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f18 * f2), 31);
                        } else {
                            canvas2.save();
                        }
                        canvas2.clipPath(this.q0);
                        super.dispatchDraw(canvas);
                        RectF rectF10 = this.t0;
                        if (ggbVar != null || ggbVar.c == null || (currentPeerView = jgbVar.o0.getCurrentPeerView()) == null || (z88Var = currentPeerView.S0) == null) {
                            rectF2 = rectF4;
                            rectF3 = rectF7;
                            f8 = f18;
                        } else {
                            boolean z6 = ggbVar.c.R0;
                            rectF8.set(z88Var.getX() + currentPeerView.getX() + jgbVar.Y + jgbVar.w.getLeft(), z88Var.getY() + currentPeerView.getY() + jgbVar.X + jgbVar.w.getTop(), ((jgbVar.Y + jgbVar.w.getRight()) - (jgbVar.w.getWidth() - currentPeerView.getRight())) - (currentPeerView.getWidth() - z88Var.getRight()), ((jgbVar.X + jgbVar.w.getBottom()) - (jgbVar.w.getHeight() - currentPeerView.getBottom())) - (currentPeerView.getHeight() - z88Var.getBottom()));
                            hl.W1(f18, rectF7, rectF8, rectF10);
                            ImageReceiver imageReceiver = ggbVar.c;
                            float f28 = imageReceiver.L0;
                            float f29 = imageReceiver.M0;
                            float f30 = imageReceiver.N0;
                            float f31 = imageReceiver.O0;
                            imageReceiver.k0(rectF10);
                            rectF2 = rectF4;
                            float f32 = 1.0f - f18;
                            ggbVar.c.setAlpha(f32);
                            rectF3 = rectF7;
                            f8 = f18;
                            ggbVar.c.v0(z, false);
                            int saveCount = canvas2.getSaveCount();
                            dgb dgbVar2 = ggbVar.f;
                            if (dgbVar2 != null) {
                                dgbVar2.h(f32, canvas2, rectF10, jgbVar.F);
                            }
                            ggbVar.c.h(canvas2, null);
                            egb egbVar2 = ggbVar.e;
                            if (egbVar2 != null) {
                                egbVar2.n(canvas2, rectF10, f32);
                            }
                            ggbVar.c.v0(z6, false);
                            ggbVar.c.i0(f28, f29, f30, f31);
                            canvas2.restoreToCount(saveCount);
                        }
                        canvas2.restore();
                        if (q98Var == null) {
                            mb0 mb0Var2 = q98Var.a;
                            float f33 = jgbVar.Y;
                            float f34 = jgbVar.X;
                            if (jgbVar.H0 && jgbVar.V0) {
                                rectF8.set(rectF);
                            } else {
                                for (View view3 = mb0Var2; view3 != this && view3 != null; view3 = (View) view3.getParent()) {
                                    if (view3.getParent() == this) {
                                        f33 += view3.getLeft();
                                        f34 += view3.getTop();
                                    } else if (view3.getParent() != jgbVar.o0) {
                                        float x = view3.getX() + f33;
                                        f34 = view3.getY() + f34;
                                        f33 = x;
                                    }
                                    if (!(view3.getParent() instanceof View)) {
                                        break;
                                    }
                                }
                                rectF8.set(f33, f34, mb0Var2.getMeasuredWidth() + f33, mb0Var2.getMeasuredHeight() + f34);
                            }
                            hl.W1(jgbVar.V, rectF3, rectF8, rectF10);
                            int saveCount2 = canvas2.getSaveCount();
                            if (ggbVar != null && (dgbVar = ggbVar.f) != null) {
                                dgbVar.h(1.0f - f8, canvas2, rectF10, jgbVar.F);
                            }
                            if (jgbVar.V0) {
                                boolean z7 = (ggbVar == null || ggbVar.l == null) ? false : true;
                                if (z7) {
                                    f9 = 0.0f;
                                    if (jgbVar.V == 0.0f) {
                                        f10 = f8;
                                        f12 = 1.0f;
                                        if (jgbVar.V != f12 && z7) {
                                            ImageReceiver imageReceiver2 = ggbVar.l;
                                            RectF rectF11 = rectF2;
                                            rectF11.set(imageReceiver2.L0, imageReceiver2.M0, imageReceiver2.w(), ggbVar.l.x());
                                            ImageReceiver imageReceiver3 = ggbVar.l;
                                            int i6 = imageReceiver3.X0[0];
                                            boolean z8 = imageReceiver3.R0;
                                            imageReceiver3.k0(rectF10);
                                            ggbVar.l.q0((int) (rectF10.width() / 2.0f));
                                            ggbVar.l.v0(true, false);
                                            canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - jgbVar.V) * f2), 31);
                                            ggbVar.l.h(canvas2, null);
                                            canvas2.restore();
                                            ggbVar.l.v0(z8, false);
                                            ggbVar.l.k0(rectF11);
                                            ggbVar.l.q0(i6);
                                        }
                                        if (ggbVar != null && (egbVar = ggbVar.e) != null) {
                                            egbVar.n(canvas2, rectF10, 1.0f - f10);
                                        }
                                    }
                                } else {
                                    f9 = 0.0f;
                                }
                                if (ggbVar != null && (mabVar2 = ggbVar.m) != null && mabVar2.w) {
                                    canvas2.saveLayerAlpha(rectF10.left - hl.M(4.0f), rectF10.top - hl.M(4.0f), rectF10.right + hl.M(4.0f), rectF10.bottom + hl.M(4.0f), lq7.d4, 31);
                                    canvas2 = canvas2;
                                }
                                mb0Var2.getImageReceiver().k0(rectF10);
                                mb0Var2.getImageReceiver().q0((int) hl.S1(rectF10.width() / 2.0f, ((ggbVar == null || ggbVar.b == null) ? null : Integer.valueOf((int) (ggbVar.b.X0[0] * ((!ggbVar.n || (view = ggbVar.a) == null || view.getParent() == null) ? 1.0f : ((ViewGroup) ggbVar.a.getParent()).getScaleY())))) != null ? r4.intValue() : rectF10.width() / 2.0f, 1.0f - jgbVar.V));
                                mb0Var2.getImageReceiver().v0(true, false);
                                float f35 = z7 ? jgbVar.V : 1.0f;
                                if (ggbVar == null || ggbVar.k >= 1.0f || (paint = ggbVar.j) == null) {
                                    f10 = f8;
                                    f11 = f35;
                                } else {
                                    paint.setAlpha((int) ((1.0f - f8) * f2));
                                    canvas2.drawCircle(rectF10.centerX(), rectF10.centerY(), rectF10.width() / 2.0f, ggbVar.j);
                                    f10 = f8;
                                    f11 = hl.S1(ggbVar.k, f35, f10);
                                }
                                mb0Var2.getImageReceiver().setAlpha(f11);
                                q98Var.a(jgbVar.V, canvas2, rectF10, !jgb.A1);
                                mb0Var2.getImageReceiver().h(canvas2, null);
                                mb0Var2.getImageReceiver().setAlpha(f35);
                                mb0Var2.getImageReceiver().v0(false, false);
                                if (ggbVar != null && (mabVar = ggbVar.m) != null && mabVar.w) {
                                    RectF rectF12 = hl.P;
                                    rectF12.set(rectF10);
                                    f12 = 1.0f;
                                    pab.k(1.0f - jgbVar.V, f9, canvas2, rectF12, true);
                                    canvas2.restore();
                                    if (jgbVar.V != f12) {
                                        ImageReceiver imageReceiver22 = ggbVar.l;
                                        RectF rectF112 = rectF2;
                                        rectF112.set(imageReceiver22.L0, imageReceiver22.M0, imageReceiver22.w(), ggbVar.l.x());
                                        ImageReceiver imageReceiver32 = ggbVar.l;
                                        int i62 = imageReceiver32.X0[0];
                                        boolean z82 = imageReceiver32.R0;
                                        imageReceiver32.k0(rectF10);
                                        ggbVar.l.q0((int) (rectF10.width() / 2.0f));
                                        ggbVar.l.v0(true, false);
                                        canvas2.saveLayerAlpha(rectF10, (int) ((1.0f - jgbVar.V) * f2), 31);
                                        ggbVar.l.h(canvas2, null);
                                        canvas2.restore();
                                        ggbVar.l.v0(z82, false);
                                        ggbVar.l.k0(rectF112);
                                        ggbVar.l.q0(i62);
                                    }
                                    if (ggbVar != null) {
                                        egbVar.n(canvas2, rectF10, 1.0f - f10);
                                    }
                                }
                                f12 = 1.0f;
                                if (jgbVar.V != f12) {
                                }
                                if (ggbVar != null) {
                                }
                            } else {
                                f9 = 0.0f;
                            }
                            canvas2.restoreToCount(saveCount2);
                        } else {
                            f9 = 0.0f;
                        }
                        if (jgbVar.N != null) {
                            float i7 = Utilities.i(jgbVar.V / 0.4f, 1.0f, f9);
                            if (i7 != 1.0f) {
                                RectF rectF13 = hl.P;
                                float f36 = jgbVar.O;
                                float f37 = jgbVar.P;
                                rectF13.set(f36, f37, jgbVar.S + f36, jgbVar.T + f37);
                                rectF13.inset(-hl.M(16.0f), -hl.M(16.0f));
                                if (i7 != f9) {
                                    canvas2.saveLayerAlpha(rectF13, (int) ((1.0f - i7) * f2), 31);
                                } else {
                                    canvas2.save();
                                }
                                canvas2.translate(jgbVar.L, jgbVar.M);
                                ((ag3) jgbVar.N).J(canvas2);
                                canvas2.restore();
                            }
                        }
                        canvas2.restore();
                        if (jgb.A1) {
                            ArrayList arrayList = jgbVar.y0;
                            jgbVar.W();
                            jgbVar.V = f9;
                            jgbVar.Q(true);
                            jgbVar.d = false;
                            jgb.x1 = true;
                            jgbVar.c0 = jgbVar.X;
                            if (ggbVar.d != null && (w = jgbVar.w()) != null && (u59Var = w.e1.d) != null) {
                                u59 u59Var2 = ggbVar.d;
                                u59Var.c = u59Var2.c;
                                u59Var.f = u59Var2.f;
                                u59Var.b = u59Var2.b;
                                u59Var.a = System.currentTimeMillis();
                                u59Var.c();
                            }
                            jgbVar.F = true;
                            float[] fArr3 = new float[i2];
                            // fill-array-data instruction
                            fArr3[0] = 0.0f;
                            fArr3[1] = 1.0f;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr3);
                            jgbVar.G = ofFloat;
                            ofFloat.addUpdateListener(new rfb(jgbVar, (byte) 1));
                            jgbVar.J0.d();
                            yfb yfbVar4 = jgbVar.w;
                            if (yfbVar4 != null) {
                                vk5.c = true;
                                b = 2;
                                yfbVar4.setLayerType(2, null);
                            } else {
                                b = 2;
                            }
                            jgbVar.G.addListener(new sfb(jgbVar, b));
                            jgbVar.G.setStartDelay(40L);
                            jgbVar.G.setDuration(250L);
                            jgbVar.G.setInterpolator(v43.f);
                            jgbVar.G.start();
                            if (!arrayList.isEmpty()) {
                                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                    ((Runnable) arrayList.get(i8)).run();
                                }
                                arrayList.clear();
                            }
                            jgb.A1 = false;
                            return;
                        }
                        return;
                    }
                    int i9 = i;
                    float V1 = hl.V1(f18, iArr[i], i9);
                    fArr[z] = V1;
                    fArr[i9] = V1;
                    float V12 = hl.V1(f18, jgbVar.W0[z], i9);
                    fArr[3] = V12;
                    fArr[i2] = V12;
                    float V13 = hl.V1(f18, jgbVar.W0[i2], i9);
                    fArr[5] = V13;
                    fArr[4] = V13;
                    float V14 = hl.V1(f18, jgbVar.W0[3], i9);
                    fArr[7] = V14;
                    fArr[6] = V14;
                }
                f6 = 0.0f;
                this.q0.addRoundRect(rectF9, fArr, Path.Direction.CCW);
                canvas2.save();
                f7 = jgbVar.Q;
                if (f7 != f6) {
                    canvas2.clipRect(f6, hl.S1(f6, f7, (float) Math.pow(1.0f - jgbVar.V, 0.4000000059604645d)), getMeasuredWidth(), hl.S1(getMeasuredHeight(), jgbVar.R, 1.0f - jgbVar.V));
                }
                if (ggbVar == null) {
                }
                canvas2.save();
                canvas2.clipPath(this.q0);
                super.dispatchDraw(canvas);
                RectF rectF102 = this.t0;
                if (ggbVar != null) {
                }
                rectF2 = rectF4;
                rectF3 = rectF7;
                f8 = f18;
                canvas2.restore();
                if (q98Var == null) {
                }
                if (jgbVar.N != null) {
                }
                canvas2.restore();
                if (jgb.A1) {
                }
            }
        }
        jgbVar.w.setAlpha(jgbVar.V);
        float f38 = (f3 * 0.15f) + (jgbVar.V * 0.1f) + 0.75f;
        jgbVar.w.setScaleX(f38);
        jgbVar.w.setScaleY(f38);
        jgbVar.w.setTranslationY(jgbVar.X);
        jgbVar.w.setTranslationX(jgbVar.Y);
        super.dispatchDraw(canvas);
        f9 = 0.0f;
        i2 = 2;
        if (jgb.A1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        jgb jgbVar = this.y0;
        if (keyCode == 24 || keyEvent.getKeyCode() == 25) {
            jgbVar.r(keyEvent);
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        jgbVar.p();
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
        zfb zfbVar;
        int i;
        w79 w79Var;
        jgb jgbVar = this.y0;
        float[] fArr = jgbVar.p0;
        t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            d98 d98Var = currentPeerView.A0;
            if (d98Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!d98Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        byte b = 0;
        if (jgbVar.p1 && currentPeerView != null && (w79Var = currentPeerView.h3) != null) {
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
            Rect rect = hl.Q;
            w79Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            w79Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            jgbVar.k0 = false;
            hl.r(jgbVar.b1);
            float f3 = jgbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                jgbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ufb(this, b));
                jgbVar.H.addListener(new vfb(this, b));
                jgbVar.H.setDuration(250L);
                jgbVar.H.setInterpolator(v43.f);
                jgbVar.H.start();
            }
            if (jgbVar.W >= 0.3f) {
                jgbVar.o(true);
            }
            jgbVar.O(false);
            jgbVar.P(false);
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            jgbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                vdb vdbVar = currentPeerView.s0;
                z88 z88Var = currentPeerView.S0;
                ni5 ni5Var = currentPeerView.v0;
                if (ni5Var != null && ni5Var.W && vdbVar != null && !ni5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (z88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (z88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(vdbVar, motionEvent)) {
                    currentPeerView.v0.f(true);
                }
                ni5 ni5Var2 = currentPeerView.w0;
                if (ni5Var2 != null && ni5Var2.W && b6Var != null && !ni5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (z88Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (z88Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            jgbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        boolean z3 = (jgbVar.y || jgbVar.H0 || jgbVar.I0) ? false : true;
        float f4 = jgbVar.f0;
        SparseArray sparseArray = this.w0;
        if (f4 == 0.0f && !jgbVar.k0 && jgbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z3) {
            float floatValue = ((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0);
            if ((floatValue != 0.0f && (((i = (zfbVar = jgbVar.o0).J0) == 0 && zfbVar.L0 == 0.0f && floatValue < 0.0f) || (i == zfbVar.getAdapter().b() - 1 && zfbVar.L0 == 0.0f && floatValue > 0.0f))) || jgbVar.Y != 0.0f) {
                float f5 = jgbVar.Y;
                if (f5 == 0.0f) {
                    jgbVar.Z = -floatValue;
                }
                if ((floatValue < 0.0f && jgbVar.Z > 0.0f) || (floatValue > 0.0f && jgbVar.Z < 0.0f)) {
                    floatValue *= 0.2f;
                }
                jgbVar.Y = f5 - floatValue;
                jgbVar.V();
                float f6 = jgbVar.Y;
                if ((f6 > 0.0f && jgbVar.Z < 0.0f) || (f6 < 0.0f && jgbVar.Z > 0.0f)) {
                    jgbVar.Y = 0.0f;
                }
                z2 = true;
                if (currentPeerView != null && jgbVar.f0 == 0.0f && !jgbVar.k0 && !jgbVar.L0 && !jgbVar.I0 && jgbVar.o0.G0 != 1) {
                    hl.q1(currentPeerView.S0, this, fArr);
                    motionEvent.offsetLocation(-fArr[0], -fArr[1]);
                    t98 currentPeerView2 = jgbVar.o0.getCurrentPeerView();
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
                        if (jgbVar.f0 != 0.0f && !jgbVar.g1 && jgbVar.q0 < hl.M(20.0f)) {
                            jgbVar.k(jgbVar.x.f > 0.5f);
                        }
                        t98 w = jgbVar.w();
                        if (w != null) {
                            w.A0.w0 = false;
                        }
                    }
                    if (z && !jgbVar.b0) {
                        jgbVar.h();
                    }
                    if (!dispatchTouchEvent && (!jgb.x1 || !jgbVar.r0)) {
                        return false;
                    }
                }
                return true;
            }
        }
        z2 = false;
        if (currentPeerView != null) {
            hl.q1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            t98 currentPeerView22 = jgbVar.o0.getCurrentPeerView();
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

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jgb jgbVar = this.y0;
        if (jgbVar.b && !jgbVar.c) {
            e eVar = this.x0;
            hl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(R.id.bulletin_delegate_tag, new wfb(this));
        lq7.f(jgbVar.h).b(jgbVar, lq7.A5);
        lq7.f(jgbVar.h).b(jgbVar, lq7.y5);
        lq7.f(jgbVar.h).b(jgbVar, lq7.d1);
        lq7.f(jgbVar.h).b(jgbVar, lq7.c1);
        lq7.f(jgbVar.h).b(jgbVar, lq7.z5);
    }

    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        jgb jgbVar = this.y0;
        lq7.f(jgbVar.h).n(jgbVar, lq7.A5);
        lq7.f(jgbVar.h).n(jgbVar, lq7.y5);
        lq7.f(jgbVar.h).n(jgbVar, lq7.d1);
        lq7.f(jgbVar.h).n(jgbVar, lq7.c1);
        lq7.f(jgbVar.h).n(jgbVar, lq7.z5);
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
        h88 h88Var;
        igb igbVar;
        t98 currentPeerView;
        boolean z;
        boolean z2;
        qbb qbbVar;
        c30 c30Var;
        t98 currentPeerView2;
        s98 s98Var;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        h88 h88Var2;
        jgb jgbVar = this.y0;
        c98 c98Var = jgbVar.b1;
        if (motionEvent.getAction() == 0 && jgbVar.V == 1.0f) {
            float x = motionEvent.getX();
            this.o0 = x;
            this.m0 = x;
            this.n0 = motionEvent.getY();
            jgbVar.h0 = false;
            jgbVar.g0 = (jgbVar.I0 || jgbVar.v(jgbVar.s, motionEvent.getX(), motionEvent.getY(), false)) ? false : true;
            jgbVar.i0 = (jgbVar.I0 || jgbVar.v(jgbVar.s, motionEvent.getX(), motionEvent.getY(), true)) ? false : true;
            jgbVar.O(jgbVar.g0 && !jgbVar.m1);
            t98 w = jgbVar.w();
            if (jgbVar.g0 && w != null && (h88Var2 = w.B0) != null) {
                h88Var2.setAllowTouches(false);
            }
            if (jgbVar.g0 && !jgbVar.I0 && jgbVar.m1) {
                qbb qbbVar2 = new qbb(this, (byte) 10);
                jgbVar.n1 = qbbVar2;
                hl.e3(qbbVar2, 150L);
            }
            if (jgbVar.g0 && !jgbVar.y && !jgbVar.I0 && !jgbVar.j1) {
                hl.e3(c98Var, 400L);
            }
            f = 1.0f;
        } else if (motionEvent.getAction() == 2) {
            float abs = Math.abs(this.n0 - motionEvent.getY());
            float abs2 = Math.abs(this.m0 - motionEvent.getX());
            if (jgbVar.a1 && jgbVar.l0 && !jgbVar.f1 && !jgbVar.k0 && (c30Var = jgbVar.G0) != null && ((igb) c30Var.c) != null && (currentPeerView2 = jgbVar.o0.getCurrentPeerView()) != null && (s98Var = currentPeerView2.E1) != null && s98Var.b == null && s98Var.e) {
                long j = currentPeerView2.H2;
                if (j <= 0 && (storyItem = s98Var.a) != null && (messageMedia = storyItem.media) != null && (document = messageMedia.document) != null) {
                    j = (long) (a77.H0(document) * 1000.0d);
                }
                if (j > 0) {
                    float x2 = motionEvent.getX();
                    igb igbVar2 = (igb) jgbVar.G0.c;
                    f = 1.0f;
                    if (((int) (igbVar2.seek((x2 - this.o0) / hl.M(220.0f), j) * 10.0f)) != ((int) (igbVar2.currentSeek * 10.0f))) {
                        try {
                            currentPeerView2.performHapticFeedback(9, 1);
                        } catch (Exception unused) {
                        }
                    }
                    currentPeerView2.S0.invalidate();
                    this.o0 = x2;
                    if (abs > abs2 && !jgbVar.l0 && !jgbVar.h0 && abs > hl.e * 2.0f) {
                        jgbVar.h0 = true;
                    }
                    if (!jgbVar.k0 && !jgbVar.l0 && !jgbVar.y && jgbVar.i0) {
                        if (abs > abs2 && abs > hl.e * 2.0f) {
                            jgbVar.k0 = true;
                            currentPeerView = jgbVar.o0.getCurrentPeerView();
                            if (currentPeerView != null) {
                                currentPeerView.f0();
                                if (!currentPeerView.E1.f && (currentPeerView.s1 || (currentPeerView.t1 && currentPeerView.r3))) {
                                    z = true;
                                    jgbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || jgbVar.u1 != null) ? false : true;
                                    z2 = (z || currentPeerView.S2 || currentPeerView.E1.a == null || jgbVar.u1 != null) ? false : true;
                                    jgbVar.d0 = z2;
                                    if (z2 && this.f != 0) {
                                        jgbVar.d0 = false;
                                        z2 = false;
                                    }
                                    if (z2) {
                                        jgbVar.m();
                                    }
                                    jgbVar.a0 = 0.0f;
                                    qbbVar = jgbVar.n1;
                                    if (qbbVar != null) {
                                        hl.r(qbbVar);
                                        jgbVar.n1.run();
                                        jgbVar.n1 = null;
                                    }
                                    hl.r(c98Var);
                                }
                            }
                            z = false;
                            jgbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || jgbVar.u1 != null) ? false : true;
                            if (z) {
                            }
                            jgbVar.d0 = z2;
                            if (z2) {
                                jgbVar.d0 = false;
                                z2 = false;
                            }
                            if (z2) {
                            }
                            jgbVar.a0 = 0.0f;
                            qbbVar = jgbVar.n1;
                            if (qbbVar != null) {
                            }
                            hl.r(c98Var);
                        }
                        jgbVar.C();
                    }
                }
            }
            f = 1.0f;
            if (abs > abs2) {
                jgbVar.h0 = true;
            }
            if (!jgbVar.k0) {
                if (abs > abs2) {
                    jgbVar.k0 = true;
                    currentPeerView = jgbVar.o0.getCurrentPeerView();
                    if (currentPeerView != null) {
                    }
                    z = false;
                    jgbVar.m0 = (!z || currentPeerView == null || currentPeerView.t1 || currentPeerView.v1 || jgbVar.u1 != null) ? false : true;
                    if (z) {
                    }
                    jgbVar.d0 = z2;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    jgbVar.a0 = 0.0f;
                    qbbVar = jgbVar.n1;
                    if (qbbVar != null) {
                    }
                    hl.r(c98Var);
                }
                jgbVar.C();
            }
        } else {
            f = 1.0f;
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                hl.r(c98Var);
                qbb qbbVar3 = jgbVar.n1;
                if (qbbVar3 != null) {
                    hl.r(qbbVar3);
                    jgbVar.n1 = null;
                }
                jgbVar.O(false);
                jgbVar.h0 = false;
                jgbVar.l0 = false;
                c30 c30Var2 = jgbVar.G0;
                if (c30Var2 != null && (igbVar = (igb) c30Var2.c) != null) {
                    igbVar.setSeeking(false);
                }
                t98 w2 = jgbVar.w();
                if (w2 != null && (h88Var = w2.B0) != null) {
                    h88Var.setAllowTouches(true);
                }
            }
        }
        y7a y7aVar = jgbVar.x;
        boolean z3 = y7aVar != null && y7aVar.f == f;
        if (!jgbVar.k0 && !z3) {
            jgbVar.j0.onTouchEvent(motionEvent);
        }
        return jgbVar.k0 || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        jgb jgbVar = this.y0;
        ((FrameLayout.LayoutParams) jgbVar.d1.getLayoutParams()).topMargin = hl.m - hl.M(2.0f);
        jgbVar.d1.getLayoutParams().height = hl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        h88 h88Var;
        int action = motionEvent.getAction();
        jgb jgbVar = this.y0;
        byte b = 1;
        if (action == 1 || motionEvent.getAction() == 3) {
            jgbVar.k0 = false;
            jgbVar.O(false);
            if (jgbVar.W >= 1.0f) {
                jgbVar.o(true);
            } else if (!jgbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(jgbVar.X, 0.0f);
                jgbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ufb(this, b));
                jgbVar.H.addListener(new vfb(this, b));
                jgbVar.H.setDuration(150L);
                jgbVar.H.setInterpolator(v43.f);
                jgbVar.H.start();
            }
            t98 w = jgbVar.w();
            if (w != null && (h88Var = w.B0) != null) {
                h88Var.setAllowTouches(true);
            }
        }
        if (!jgbVar.k0 && !jgbVar.y && jgbVar.a0 == 0.0f && ((jgbVar.f0 == 0.0f || (!jgbVar.g0 && !jgbVar.h0)) && !jgbVar.j1)) {
            return false;
        }
        jgbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
