// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class w0d {
    public final x22 a;
    public final ViewGroup b;
    public final View c;
    public final fyc d;
    public final ywc e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final u0d h;
    public final fyc i;
    public final m0d j = new m0d();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public j8c p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final t0d u;

    /* JADX WARN: Type inference failed for: r1v3, types: [t0d] */
    public w0d(ViewGroup viewGroup, View view, fyc fycVar, ywc ywcVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, x22 x22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        final byte b = 0;
        this.u = new Runnable(this) { // from class: t0d
            public final /* synthetic */ w0d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                j8c j8cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b2 = b;
                w0d w0dVar = this.b;
                switch (b2) {
                    case 0:
                        fyc fycVar2 = w0dVar.d;
                        ViewGroup viewGroup2 = w0dVar.b;
                        AnimatorSet animatorSet2 = w0dVar.m;
                        fyc fycVar3 = w0dVar.i;
                        RectF rectF = w0dVar.o;
                        RectF rectF2 = w0dVar.n;
                        if (!w0dVar.s && !w0dVar.r) {
                            w0dVar.e();
                            w0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ywc ywcVar2 = w0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = w0dVar.f;
                            qfc qfcVar = ywcVar2.z0[0];
                            j8c j8cVar2 = null;
                            if (qfcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qfcVar.getChildCount()) {
                                        View childAt = qfcVar.getChildAt(i);
                                        if ((childAt instanceof j8c) && (wallettransaction2 = (j8cVar = (j8c) childAt).W) != null && h8c.j(wallettransaction2, wallettransaction3)) {
                                            j8cVar2 = j8cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (j8cVar2 != null && j8cVar2.getWidth() > 0) {
                                j8c j8cVar3 = w0dVar.p;
                                if (j8cVar3 != j8cVar2) {
                                    if (j8cVar3 != null) {
                                        j8cVar3.f(false);
                                    }
                                    w0dVar.p = j8cVar2;
                                    j8cVar2.f(true);
                                }
                                fyc pendingDiamond = w0dVar.p.getPendingDiamond();
                                if (w0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !w0dVar.p.isLayoutRequested()) {
                                    rectF.set(w0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        w0dVar.r = true;
                                        fycVar3.c(fycVar2);
                                        fycVar3.setAlpha(1.0f);
                                        fycVar2.setAlpha(0.0f);
                                        w0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - w0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                w0dVar.h.postOnAnimation(w0dVar.u);
                                break;
                            } else {
                                w0dVar.r = true;
                                fycVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        w0dVar.q = true;
                        break;
                }
            }
        };
        this.a = x22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = fycVar;
        this.l = fycVar.getAlpha();
        this.e = ywcVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(fycVar, viewGroup);
        this.n = a;
        u0d u0dVar = new u0d(this, viewGroup.getContext());
        this.h = u0dVar;
        u0dVar.setClipChildren(false);
        u0dVar.setClipToPadding(false);
        final byte b2 = 1;
        u0dVar.setClickable(true);
        fyc fycVar2 = new fyc(60, viewGroup.getContext(), true);
        this.i = fycVar2;
        fycVar2.setContinuousRotation(540.0f);
        fycVar2.c(fycVar);
        fycVar2.setAlpha(0.0f);
        u0dVar.addView(fycVar2, sye.e(60, 60, 51));
        viewGroup.addView(u0dVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        fycVar2.l(new Runnable(this) { // from class: t0d
            public final /* synthetic */ w0d b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                j8c j8cVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b22 = b2;
                w0d w0dVar = this.b;
                switch (b22) {
                    case 0:
                        fyc fycVar22 = w0dVar.d;
                        ViewGroup viewGroup2 = w0dVar.b;
                        AnimatorSet animatorSet2 = w0dVar.m;
                        fyc fycVar3 = w0dVar.i;
                        RectF rectF = w0dVar.o;
                        RectF rectF2 = w0dVar.n;
                        if (!w0dVar.s && !w0dVar.r) {
                            w0dVar.e();
                            w0dVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ywc ywcVar2 = w0dVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = w0dVar.f;
                            qfc qfcVar = ywcVar2.z0[0];
                            j8c j8cVar2 = null;
                            if (qfcVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qfcVar.getChildCount()) {
                                        View childAt = qfcVar.getChildAt(i);
                                        if ((childAt instanceof j8c) && (wallettransaction2 = (j8cVar = (j8c) childAt).W) != null && h8c.j(wallettransaction2, wallettransaction3)) {
                                            j8cVar2 = j8cVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (j8cVar2 != null && j8cVar2.getWidth() > 0) {
                                j8c j8cVar3 = w0dVar.p;
                                if (j8cVar3 != j8cVar2) {
                                    if (j8cVar3 != null) {
                                        j8cVar3.f(false);
                                    }
                                    w0dVar.p = j8cVar2;
                                    j8cVar2.f(true);
                                }
                                fyc pendingDiamond = w0dVar.p.getPendingDiamond();
                                if (w0dVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !w0dVar.p.isLayoutRequested()) {
                                    rectF.set(w0dVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        w0dVar.r = true;
                                        fycVar3.c(fycVar22);
                                        fycVar3.setAlpha(1.0f);
                                        fycVar22.setAlpha(0.0f);
                                        w0dVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - w0dVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                w0dVar.h.postOnAnimation(w0dVar.u);
                                break;
                            } else {
                                w0dVar.r = true;
                                fycVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        w0dVar.q = true;
                        break;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new t2c(this, (byte) 23));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new v0d(this, x22Var, fycVar));
        ywcVar.W0();
        ywcVar.f1(false);
        wa waVar = ywcVar.a;
        if (waVar != null) {
            waVar.G0();
            ywcVar.a.f3.g1(0, 0);
            qfc qfcVar = ywcVar.z0[0];
            if (qfcVar != null) {
                lfc lfcVar = qfcVar.g3;
                qfcVar.G0();
                lfcVar.O(false);
                for (int i = 0; i < lfcVar.E.size(); i++) {
                    cec G = lfcVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = h8c.b;
                            if ((wallettransaction2 instanceof g8c ? ((g8c) wallettransaction2).a : wallettransaction2) == wallettransaction || c.z0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                qfcVar.f3.g1(i, 0);
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        this.h.post(this.u);
    }

    public static RectF a(View view, ViewGroup viewGroup) {
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        while (view != viewGroup) {
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
            rectF.offset(-view.getScrollX(), -view.getScrollY());
        }
        return rectF;
    }

    public static void f(View view, View view2, ViewGroup viewGroup, RectF rectF) {
        if (!view.isAttachedToWindow() || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        RectF rectF2 = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        while (view != viewGroup) {
            view.getMatrix().mapRect(rectF2);
            if (view == view2) {
                rectF2.offset(0.0f, -view2.getTranslationY());
            }
            rectF2.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            view = (View) parent;
            rectF2.offset(-view.getScrollX(), -view.getScrollY());
        }
        rectF.set(rectF2);
    }

    public final void b() {
        TL_wallet.walletTransaction wallettransaction;
        if (this.s) {
            return;
        }
        byte b = 1;
        this.s = true;
        t0d t0dVar = this.u;
        u0d u0dVar = this.h;
        u0dVar.removeCallbacks(t0dVar);
        fyc fycVar = this.i;
        fycVar.l(null);
        j8c j8cVar = this.p;
        if (j8cVar != null && (wallettransaction = j8cVar.W) != null && h8c.j(wallettransaction, this.f)) {
            fyc pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(fycVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - pl.M(150.0f))) * 2.0f) / 0.6f) / pl.p;
                j8c j8cVar2 = this.p;
                j8cVar2.d();
                nva nvaVar = new nva(new qn4(0.0f));
                j8cVar2.M = nvaVar;
                ova ovaVar = new ova(0.0f);
                ovaVar.a(0.65f);
                ovaVar.b(200.0f);
                nvaVar.m = ovaVar;
                j8cVar2.M.f(0.001f);
                j8cVar2.M.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                j8cVar2.M.b(new g20(j8cVar2, (byte) 18));
                j8cVar2.M.h();
            }
        }
        fycVar.setPaused(true);
        u0dVar.removeView(fycVar);
        u0dVar.setClickable(false);
        this.d.setAlpha(this.l);
        x22 x22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (x22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            x22Var.V0(1.0f);
            if (this.j.d()) {
                ywc ywcVar = this.e;
                if (ywcVar.getParentLayout() != null) {
                    ViewGroup view = ywcVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        viewGroup.getLocationOnScreen(new int[2]);
                        view.getLocationOnScreen(new int[2]);
                        viewGroup.removeView(u0dVar);
                        u0dVar.setTranslationX(r6[0] - r4[0]);
                        u0dVar.setTranslationY(r6[1] - r4[1]);
                        view.addView(u0dVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        pl.f3(new qzc(this, viewGroup, b), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = pl.M(60.0f);
        u0d u0dVar = this.h;
        float f4 = M / 2.0f;
        fyc fycVar = this.i;
        fycVar.setTranslationX((f - u0dVar.getLeft()) - f4);
        fycVar.setTranslationY((f2 - u0dVar.getTop()) - f4);
        float f5 = f3 / M;
        fycVar.setScaleX(f5);
        fycVar.setScaleY(f5);
    }

    public final RectF d(fyc fycVar) {
        x22 x22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (x22Var == null) {
            return a(fycVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) fycVar.getRootView();
        RectF a = a(fycVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void e() {
        RectF rectF = this.n;
        ViewGroup viewGroup = this.b;
        x22 x22Var = this.a;
        fyc fycVar = this.d;
        if (x22Var == null) {
            f(fycVar, this.c, viewGroup, rectF);
        } else if (fycVar.isAttachedToWindow() && fycVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(fycVar, viewGroup));
            rectF.offset(0.0f, -x22Var.E1);
        }
    }
}
