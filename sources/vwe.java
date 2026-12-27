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
public final class vwe {
    public final ViewGroup a;
    public final View b;
    public final s42 c;
    public final gxe d;
    public final qx1 e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final swe h;
    public final gxe i;
    public final pze j = new pze();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public ik2 p;
    public final twe q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public final long w;
    public final rwe x;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Runnable, rwe] */
    /* JADX WARN: Type inference failed for: r7v0, types: [rwe] */
    public vwe(ViewGroup viewGroup, View view, gxe gxeVar, qx1 qx1Var, TL_wallet.walletTransaction wallettransaction, Runnable runnable, s42 s42Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.w = SystemClock.uptimeMillis();
        final byte b = 0;
        ?? r1 = new Runnable(this) { // from class: rwe
            public final /* synthetic */ vwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                vwe vweVar = this.b;
                switch (b2) {
                    case 0:
                        gxe gxeVar2 = vweVar.d;
                        float f = vweVar.l;
                        ViewGroup viewGroup2 = vweVar.a;
                        twe tweVar = vweVar.q;
                        AnimatorSet animatorSet2 = vweVar.m;
                        gxe gxeVar3 = vweVar.i;
                        RectF rectF = vweVar.o;
                        RectF rectF2 = vweVar.n;
                        if (!vweVar.v && !vweVar.u) {
                            vweVar.e();
                            vweVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ik2 W6 = vweVar.e.W6(vweVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                ik2 ik2Var = vweVar.p;
                                if (ik2Var != W6) {
                                    if (ik2Var != null) {
                                        ik2Var.H0.q(false);
                                    }
                                    vweVar.p = W6;
                                } else {
                                    W6 = ik2Var;
                                }
                                eue eueVar = W6.H0.m;
                                if (vweVar.t && tweVar.n && eueVar != null && eueVar.n && eueVar.getWidth() > 0 && !vweVar.p.isLayoutRequested()) {
                                    rectF.set(vweVar.c(eueVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        vweVar.u = true;
                                        vweVar.p.H0.q(true);
                                        gxeVar3.c(gxeVar2);
                                        gxeVar3.setAlpha(f);
                                        gxeVar2.setAlpha(0.0f);
                                        vweVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    } else {
                                        rectF.setEmpty();
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - vweVar.w <= 700 && !vweVar.s && viewGroup2.isAttachedToWindow()) {
                                vweVar.h.postOnAnimation(vweVar.x);
                                break;
                            } else {
                                vweVar.u = true;
                                gxeVar3.setAlpha(0.0f);
                                tweVar.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        vweVar.d();
                        break;
                    default:
                        vweVar.t = true;
                        break;
                }
            }
        };
        this.x = r1;
        this.c = s42Var;
        this.a = viewGroup;
        this.b = view;
        this.d = gxeVar;
        this.l = gxeVar.getAlpha();
        this.e = qx1Var;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = zze.a(gxeVar, viewGroup);
        this.n = a;
        e();
        swe sweVar = new swe(this, viewGroup.getContext());
        this.h = sweVar;
        sweVar.setClipChildren(false);
        sweVar.setClipToPadding(false);
        final byte b2 = 1;
        sweVar.setClickable(true);
        gxe gxeVar2 = new gxe(60, viewGroup.getContext(), true);
        this.i = gxeVar2;
        gxeVar2.setContinuousRotation(540.0f);
        gxeVar2.c(gxeVar);
        gxeVar2.setAlpha(0.0f);
        sweVar.addView(gxeVar2, hyg.e(60, 60, 51));
        twe tweVar = new twe(this, viewGroup.getContext(), new Runnable(this) { // from class: rwe
            public final /* synthetic */ vwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                vwe vweVar = this.b;
                switch (b22) {
                    case 0:
                        gxe gxeVar22 = vweVar.d;
                        float f = vweVar.l;
                        ViewGroup viewGroup2 = vweVar.a;
                        twe tweVar2 = vweVar.q;
                        AnimatorSet animatorSet2 = vweVar.m;
                        gxe gxeVar3 = vweVar.i;
                        RectF rectF = vweVar.o;
                        RectF rectF2 = vweVar.n;
                        if (!vweVar.v && !vweVar.u) {
                            vweVar.e();
                            vweVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ik2 W6 = vweVar.e.W6(vweVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                ik2 ik2Var = vweVar.p;
                                if (ik2Var != W6) {
                                    if (ik2Var != null) {
                                        ik2Var.H0.q(false);
                                    }
                                    vweVar.p = W6;
                                } else {
                                    W6 = ik2Var;
                                }
                                eue eueVar = W6.H0.m;
                                if (vweVar.t && tweVar2.n && eueVar != null && eueVar.n && eueVar.getWidth() > 0 && !vweVar.p.isLayoutRequested()) {
                                    rectF.set(vweVar.c(eueVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        vweVar.u = true;
                                        vweVar.p.H0.q(true);
                                        gxeVar3.c(gxeVar22);
                                        gxeVar3.setAlpha(f);
                                        gxeVar22.setAlpha(0.0f);
                                        vweVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    } else {
                                        rectF.setEmpty();
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - vweVar.w <= 700 && !vweVar.s && viewGroup2.isAttachedToWindow()) {
                                vweVar.h.postOnAnimation(vweVar.x);
                                break;
                            } else {
                                vweVar.u = true;
                                gxeVar3.setAlpha(0.0f);
                                tweVar2.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        vweVar.d();
                        break;
                    default:
                        vweVar.t = true;
                        break;
                }
            }
        });
        this.q = tweVar;
        tweVar.setAlpha(0.001f);
        tweVar.setPaused(false);
        sweVar.addView(tweVar, hyg.e(60, 60, 51));
        viewGroup.addView(sweVar, new ViewGroup.LayoutParams(-1, -1));
        b(a.centerX(), a.centerY(), a.width());
        final byte b3 = 2;
        gxeVar2.l(new Runnable(this) { // from class: rwe
            public final /* synthetic */ vwe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                vwe vweVar = this.b;
                switch (b22) {
                    case 0:
                        gxe gxeVar22 = vweVar.d;
                        float f = vweVar.l;
                        ViewGroup viewGroup2 = vweVar.a;
                        twe tweVar2 = vweVar.q;
                        AnimatorSet animatorSet2 = vweVar.m;
                        gxe gxeVar3 = vweVar.i;
                        RectF rectF = vweVar.o;
                        RectF rectF2 = vweVar.n;
                        if (!vweVar.v && !vweVar.u) {
                            vweVar.e();
                            vweVar.b(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            ik2 W6 = vweVar.e.W6(vweVar.f);
                            if (W6 != null && W6.getWidth() > 0) {
                                ik2 ik2Var = vweVar.p;
                                if (ik2Var != W6) {
                                    if (ik2Var != null) {
                                        ik2Var.H0.q(false);
                                    }
                                    vweVar.p = W6;
                                } else {
                                    W6 = ik2Var;
                                }
                                eue eueVar = W6.H0.m;
                                if (vweVar.t && tweVar2.n && eueVar != null && eueVar.n && eueVar.getWidth() > 0 && !vweVar.p.isLayoutRequested()) {
                                    rectF.set(vweVar.c(eueVar));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight() && f > 0.01f) {
                                        vweVar.u = true;
                                        vweVar.p.H0.q(true);
                                        gxeVar3.c(gxeVar22);
                                        gxeVar3.setAlpha(f);
                                        gxeVar22.setAlpha(0.0f);
                                        vweVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    } else {
                                        rectF.setEmpty();
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - vweVar.w <= 700 && !vweVar.s && viewGroup2.isAttachedToWindow()) {
                                vweVar.h.postOnAnimation(vweVar.x);
                                break;
                            } else {
                                vweVar.u = true;
                                gxeVar3.setAlpha(0.0f);
                                tweVar2.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    case 1:
                        vweVar.d();
                        break;
                    default:
                        vweVar.t = true;
                        break;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new zqb(this, (byte) 28));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new uwe(this, s42Var, gxeVar));
        sweVar.post(r1);
    }

    public final void a(boolean z) {
        if (this.v) {
            return;
        }
        byte b = 1;
        this.v = true;
        rwe rweVar = this.x;
        swe sweVar = this.h;
        sweVar.removeCallbacks(rweVar);
        gxe gxeVar = this.i;
        gxeVar.l(null);
        ik2 ik2Var = this.p;
        if (ik2Var != null) {
            ik2Var.H0.q(false);
            if (z && this.r >= 1.0f) {
                RectF rectF = this.o;
                if (!rectF.isEmpty() && this.p.isAttachedToWindow() && c.W(this.p.getMessageObject(), this.f)) {
                    float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - an.M(150.0f))) * 2.0f) / 0.6f) / an.p;
                    fue fueVar = this.p.H0;
                    fueVar.t();
                    a8b a8bVar = new a8b(new lt4(0.0f));
                    fueVar.b0 = a8bVar;
                    b8b b8bVar = new b8b(0.0f);
                    b8bVar.a(0.65f);
                    b8bVar.b(200.0f);
                    a8bVar.m = b8bVar;
                    fueVar.b0.f(0.001f);
                    fueVar.b0.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                    fueVar.b0.b(new zte(fueVar, b));
                    fueVar.b0.h();
                }
            }
        }
        twe tweVar = this.q;
        tweVar.setPaused(true);
        sweVar.removeView(tweVar);
        gxeVar.setPaused(true);
        sweVar.removeView(gxeVar);
        sweVar.setClickable(false);
        this.d.setAlpha(this.l);
        s42 s42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (s42Var == null) {
            this.b.setTranslationY(0.0f);
        } else {
            s42Var.V0(1.0f);
            if (z && this.j.d()) {
                qx1 qx1Var = this.e;
                if (qx1Var.getParentLayout() != null) {
                    ViewGroup view = qx1Var.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        viewGroup.getLocationOnScreen(new int[2]);
                        view.getLocationOnScreen(new int[2]);
                        viewGroup.removeView(sweVar);
                        sweVar.setTranslationX(r4[0] - r1[0]);
                        sweVar.setTranslationY(r4[1] - r1[1]);
                        view.addView(sweVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        an.i3(new pse(this, viewGroup, (byte) 14), 650L);
    }

    public final void b(float f, float f2, float f3) {
        float M = an.M(60.0f);
        swe sweVar = this.h;
        float f4 = M / 2.0f;
        gxe gxeVar = this.i;
        gxeVar.setTranslationX((f - sweVar.getLeft()) - f4);
        gxeVar.setTranslationY((f2 - sweVar.getTop()) - f4);
        float f5 = f3 / M;
        gxeVar.setScaleX(f5);
        gxeVar.setScaleY(f5);
        float translationX = gxeVar.getTranslationX();
        twe tweVar = this.q;
        tweVar.setTranslationX(translationX);
        tweVar.setTranslationY(gxeVar.getTranslationY());
        tweVar.setScaleX(f5);
        tweVar.setScaleY(f5);
    }

    public final RectF c(eue eueVar) {
        s42 s42Var = this.c;
        ViewGroup viewGroup = this.a;
        if (s42Var == null) {
            return zze.a(eueVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) eueVar.getRootView();
        RectF a = zze.a(eueVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void d() {
        twe tweVar = this.q;
        if (tweVar == null) {
            return;
        }
        gxe gxeVar = this.i;
        float flightYaw = gxeVar.getFlightYaw();
        float flightPitch = gxeVar.getFlightPitch();
        if (this.p != null) {
            float j = rw2.j(this.r, 0.55f, 0.45f, 1.0f, 0.0f);
            float B = uwb.B(j, 2.0f, 3.0f, j * j);
            flightYaw += ((float) Math.IEEEremainder(this.p.H0.p() - flightYaw, 6.283185307179586d)) * B;
            flightPitch += ((this.p.H0.k.I * 0.14f) - flightPitch) * B;
        }
        tweVar.r = flightYaw;
        tweVar.s = flightPitch;
        tweVar.w = true;
        tweVar.x = true;
    }

    public final void e() {
        gxe gxeVar = this.d;
        if (gxeVar.isAttachedToWindow()) {
            View rootView = gxeVar.getRootView();
            ViewGroup viewGroup = this.a;
            if (rootView == viewGroup.getRootView()) {
                s42 s42Var = this.c;
                RectF rectF = this.n;
                if (s42Var == null) {
                    zze.f(gxeVar, this.b, viewGroup, rectF);
                } else {
                    rectF.set(zze.a(gxeVar, viewGroup));
                    rectF.offset(0.0f, -s42Var.H1);
                }
            }
        }
    }
}
