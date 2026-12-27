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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zze {
    public final s42 a;
    public final ViewGroup b;
    public final View c;
    public final gxe d;
    public final bwe e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final xze h;
    public final gxe i;
    public final pze j = new pze();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public a5e p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final wze u;

    /* JADX WARN: Type inference failed for: r1v3, types: [wze] */
    public zze(ViewGroup viewGroup, View view, gxe gxeVar, bwe bweVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s42 s42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        final byte b = 0;
        this.u = new Runnable(this) { // from class: wze
            public final /* synthetic */ zze b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a5e a5eVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b2 = b;
                zze zzeVar = this.b;
                switch (b2) {
                    case 0:
                        gxe gxeVar2 = zzeVar.d;
                        ViewGroup viewGroup2 = zzeVar.b;
                        AnimatorSet animatorSet2 = zzeVar.m;
                        gxe gxeVar3 = zzeVar.i;
                        RectF rectF = zzeVar.o;
                        RectF rectF2 = zzeVar.n;
                        if (!zzeVar.s && !zzeVar.r) {
                            zzeVar.e();
                            zzeVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            bwe bweVar2 = zzeVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = zzeVar.f;
                            qce qceVar = bweVar2.C0[0];
                            a5e a5eVar2 = null;
                            if (qceVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qceVar.getChildCount()) {
                                        View childAt = qceVar.getChildAt(i);
                                        if ((childAt instanceof a5e) && (wallettransaction2 = (a5eVar = (a5e) childAt).c0) != null && y4e.j(wallettransaction2, wallettransaction3)) {
                                            a5eVar2 = a5eVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (a5eVar2 != null && a5eVar2.getWidth() > 0) {
                                a5e a5eVar3 = zzeVar.p;
                                if (a5eVar3 != a5eVar2) {
                                    if (a5eVar3 != null) {
                                        a5eVar3.f(false);
                                    }
                                    zzeVar.p = a5eVar2;
                                    a5eVar2.f(true);
                                }
                                gxe pendingDiamond = zzeVar.p.getPendingDiamond();
                                if (zzeVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !zzeVar.p.isLayoutRequested()) {
                                    rectF.set(zzeVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        zzeVar.r = true;
                                        gxeVar3.c(gxeVar2);
                                        gxeVar3.setAlpha(1.0f);
                                        gxeVar2.setAlpha(0.0f);
                                        zzeVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - zzeVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                zzeVar.h.postOnAnimation(zzeVar.u);
                                break;
                            } else {
                                zzeVar.r = true;
                                gxeVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        zzeVar.q = true;
                        break;
                }
            }
        };
        this.a = s42Var;
        this.b = viewGroup;
        this.c = view;
        this.d = gxeVar;
        this.l = gxeVar.getAlpha();
        this.e = bweVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(gxeVar, viewGroup);
        this.n = a;
        xze xzeVar = new xze(this, viewGroup.getContext());
        this.h = xzeVar;
        xzeVar.setClipChildren(false);
        xzeVar.setClipToPadding(false);
        final byte b2 = 1;
        xzeVar.setClickable(true);
        gxe gxeVar2 = new gxe(60, viewGroup.getContext(), true);
        this.i = gxeVar2;
        gxeVar2.setContinuousRotation(540.0f);
        gxeVar2.c(gxeVar);
        gxeVar2.setAlpha(0.0f);
        xzeVar.addView(gxeVar2, hyg.e(60, 60, 51));
        viewGroup.addView(xzeVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        gxeVar2.l(new Runnable(this) { // from class: wze
            public final /* synthetic */ zze b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a5e a5eVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b22 = b2;
                zze zzeVar = this.b;
                switch (b22) {
                    case 0:
                        gxe gxeVar22 = zzeVar.d;
                        ViewGroup viewGroup2 = zzeVar.b;
                        AnimatorSet animatorSet2 = zzeVar.m;
                        gxe gxeVar3 = zzeVar.i;
                        RectF rectF = zzeVar.o;
                        RectF rectF2 = zzeVar.n;
                        if (!zzeVar.s && !zzeVar.r) {
                            zzeVar.e();
                            zzeVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            bwe bweVar2 = zzeVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = zzeVar.f;
                            qce qceVar = bweVar2.C0[0];
                            a5e a5eVar2 = null;
                            if (qceVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < qceVar.getChildCount()) {
                                        View childAt = qceVar.getChildAt(i);
                                        if ((childAt instanceof a5e) && (wallettransaction2 = (a5eVar = (a5e) childAt).c0) != null && y4e.j(wallettransaction2, wallettransaction3)) {
                                            a5eVar2 = a5eVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (a5eVar2 != null && a5eVar2.getWidth() > 0) {
                                a5e a5eVar3 = zzeVar.p;
                                if (a5eVar3 != a5eVar2) {
                                    if (a5eVar3 != null) {
                                        a5eVar3.f(false);
                                    }
                                    zzeVar.p = a5eVar2;
                                    a5eVar2.f(true);
                                }
                                gxe pendingDiamond = zzeVar.p.getPendingDiamond();
                                if (zzeVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !zzeVar.p.isLayoutRequested()) {
                                    rectF.set(zzeVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        zzeVar.r = true;
                                        gxeVar3.c(gxeVar22);
                                        gxeVar3.setAlpha(1.0f);
                                        gxeVar22.setAlpha(0.0f);
                                        zzeVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - zzeVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                zzeVar.h.postOnAnimation(zzeVar.u);
                                break;
                            } else {
                                zzeVar.r = true;
                                gxeVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        zzeVar.q = true;
                        break;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new rxe(this, (byte) 5));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new yze(this, s42Var, gxeVar));
        bweVar.h1();
        bweVar.q1(false);
        za zaVar = bweVar.a;
        if (zaVar != null) {
            zaVar.I0();
            bweVar.a.i3.g1(0, 0);
            qce qceVar = bweVar.C0[0];
            if (qceVar != null) {
                kce kceVar = qceVar.j3;
                qceVar.I0();
                kceVar.O(false);
                for (int i = 0; i < kceVar.H.size(); i++) {
                    zae G = kceVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = y4e.b;
                            if ((wallettransaction2 instanceof x4e ? ((x4e) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                qceVar.i3.g1(i, 0);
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
        this.s = true;
        wze wzeVar = this.u;
        xze xzeVar = this.h;
        xzeVar.removeCallbacks(wzeVar);
        gxe gxeVar = this.i;
        gxeVar.l(null);
        a5e a5eVar = this.p;
        if (a5eVar != null && (wallettransaction = a5eVar.c0) != null && y4e.j(wallettransaction, this.f)) {
            gxe pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(gxeVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - an.M(150.0f))) * 2.0f) / 0.6f) / an.p;
                a5e a5eVar2 = this.p;
                a5eVar2.d();
                a8b a8bVar = new a8b(new lt4(0.0f));
                a5eVar2.P = a8bVar;
                b8b b8bVar = new b8b(0.0f);
                b8bVar.a(0.65f);
                b8bVar.b(200.0f);
                a8bVar.m = b8bVar;
                a5eVar2.P.f(0.001f);
                a5eVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                a5eVar2.P.b(new y30(a5eVar2, (byte) 18));
                a5eVar2.P.h();
            }
        }
        gxeVar.setPaused(true);
        xzeVar.removeView(gxeVar);
        xzeVar.setClickable(false);
        this.d.setAlpha(this.l);
        s42 s42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s42Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            s42Var.V0(1.0f);
            if (this.j.d()) {
                bwe bweVar = this.e;
                if (bweVar.getParentLayout() != null) {
                    ViewGroup view = bweVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        viewGroup.getLocationOnScreen(new int[2]);
                        view.getLocationOnScreen(new int[2]);
                        viewGroup.removeView(xzeVar);
                        xzeVar.setTranslationX(r6[0] - r4[0]);
                        xzeVar.setTranslationY(r6[1] - r4[1]);
                        view.addView(xzeVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        an.i3(new pse(this, viewGroup, (byte) 22), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = an.M(60.0f);
        xze xzeVar = this.h;
        float f4 = M / 2.0f;
        gxe gxeVar = this.i;
        gxeVar.setTranslationX((f - xzeVar.getLeft()) - f4);
        gxeVar.setTranslationY((f2 - xzeVar.getTop()) - f4);
        float f5 = f3 / M;
        gxeVar.setScaleX(f5);
        gxeVar.setScaleY(f5);
    }

    public final RectF d(gxe gxeVar) {
        s42 s42Var = this.a;
        ViewGroup viewGroup = this.b;
        if (s42Var == null) {
            return a(gxeVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) gxeVar.getRootView();
        RectF a = a(gxeVar, viewGroup2);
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
        s42 s42Var = this.a;
        gxe gxeVar = this.d;
        if (s42Var == null) {
            f(gxeVar, this.c, viewGroup, rectF);
        } else if (gxeVar.isAttachedToWindow() && gxeVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(gxeVar, viewGroup));
            rectF.offset(0.0f, -s42Var.H1);
        }
    }
}
