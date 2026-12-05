// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xa9 extends FrameLayout {
    public int E;
    public boolean F;
    public e7b G;
    public final ua9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final ua9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ za9 Q;
    public final wa9 a;
    public final wa9 b;
    public final wa9 c;
    public final ImageReceiver d;
    public nb9 e;
    public rr8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa9(za9 za9Var, Context context) {
        super(context);
        this.Q = za9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new ua9(this, b2);
        this.J = 1.0f;
        this.L = new ua9(this, b);
        this.P = true;
        wa9 wa9Var = new wa9(this, context, b2);
        this.a = wa9Var;
        wa9 wa9Var2 = new wa9(this, context, b);
        this.b = wa9Var2;
        wa9Var.getImageReceiver().M(0);
        wa9Var.getImageReceiver().v0 = false;
        wa9 wa9Var3 = new wa9(this, context, (byte) 2);
        this.c = wa9Var3;
        addView(wa9Var, j0f.e(34, 34, 17));
        addView(wa9Var3, j0f.e(34, 34, 17));
        addView(wa9Var2, j0f.e(34, 34, 17));
        if (za9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        wa9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        wa9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        wa9Var2.a.M(0);
        ImageReceiver imageReceiver = wa9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        wa9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        wa9 wa9Var = this.b;
        em emVar = wa9Var.e;
        ImageReceiver imageReceiver = emVar != null ? emVar.k : wa9Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        za9 za9Var = this.Q;
        if (za9Var.y0 != null || this.O || !za9Var.H0) {
            imageReceiver.y().start();
        } else if (imageReceiver.y().b0 <= 2) {
            imageReceiver.y().stop();
        }
    }

    public final void b(int i) {
        if (!this.Q.k0) {
            c();
            this.n = true;
            if (this.r) {
                return;
            }
            this.b.setVisibility(0);
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        pl.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new e49(this, (byte) 8));
            this.K.setDuration(150L);
            this.K.setInterpolator(j63.h);
            this.K.setStartDelay((long) (i * this.Q.c));
            this.K.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().y() == null || this.a.getImageReceiver().y().u() || this.n) {
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.F = false;
            this.a.getImageReceiver().y().stop();
            this.a.getImageReceiver().y().J(0, false, false);
            this.H.run();
            return;
        }
        this.F = true;
        this.a.getImageReceiver().y().stop();
        this.a.getImageReceiver().y().J(0, false, false);
        pl.f3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        za9 za9Var = this.Q;
        wa9 wa9Var = this.b;
        if (z) {
            pl.r(this.H);
            wa9 wa9Var2 = this.a;
            if (wa9Var2.getImageReceiver().y() != null && !wa9Var2.getImageReceiver().y().u()) {
                wa9Var2.getImageReceiver().y().stop();
                if (za9Var.k0) {
                    wa9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    wa9Var2.getImageReceiver().y().J(wa9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            wa9Var.setVisibility(4);
            wa9Var2.setVisibility(0);
            this.w = false;
            wa9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            wa9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            wa9Var.animate().cancel();
            if (za9Var.O0) {
                wa9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                wa9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                wa9Var.setScaleY(0.0f);
                wa9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, nb9 nb9Var) {
        za9 za9Var = this.Q;
        hvb hvbVar = za9Var.l0;
        byte b = za9Var.N0;
        f(nb9Var, false);
        nb9 nb9Var2 = this.e;
        if (nb9Var2 != null && nb9Var2.equals(nb9Var)) {
            this.E = i;
            e(nb9Var);
            return;
        }
        boolean p = nic.h(za9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && nb9Var.d && !p);
        this.I = z;
        wa9 wa9Var = this.b;
        if (z && this.f == null) {
            rr8 rr8Var = new rr8(1, null, getContext());
            this.f = rr8Var;
            rr8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(wa9Var.getImageReceiver());
            addView(this.f, j0f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        rr8 rr8Var2 = this.f;
        if (rr8Var2 != null) {
            rr8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = nb9Var;
        this.r = nb9Var.a || (nb9Var.f != null && ((za9Var.n() || za9Var.H0) && rc6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        nb9 nb9Var3 = this.e;
        boolean z2 = nb9Var3.a;
        wa9 wa9Var2 = this.c;
        wa9 wa9Var3 = this.a;
        if (z2 || nb9Var3.f != null) {
            e(nb9Var);
            wa9Var2.setAnimatedEmojiDrawable(null);
            if (wa9Var3.getImageReceiver().y() != null) {
                wa9Var3.getImageReceiver().y().J(0, false, false);
            }
            rr8 rr8Var3 = this.f;
            if (rr8Var3 != null) {
                rr8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            wa9Var2.getImageReceiver().f();
            wa9Var.getImageReceiver().f();
            em emVar = new em(4, za9Var.K, this.e.g);
            em emVar2 = new em(3, za9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                emVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                emVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = lvb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                jwb.x(this, emVar, i2, hvbVar, mode2);
                jwb.x(this, emVar2, i2, hvbVar, mode2);
            }
            wa9Var2.setAnimatedEmojiDrawable(emVar);
            wa9Var.setAnimatedEmojiDrawable(emVar2);
            rr8 rr8Var4 = this.f;
            if (rr8Var4 != null) {
                rr8Var4.setAnimatedEmojiDrawable(emVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            wa9Var3.setVisibility(0);
            wa9Var.setVisibility(8);
        } else {
            wa9Var3.setVisibility(8);
            wa9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = wa9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = wa9Var.getLayoutParams();
        int M = pl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = wa9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = wa9Var3.getLayoutParams();
        int M2 = pl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        vl vlVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - pl.M(1.0f);
            nb9 nb9Var = this.e;
            za9 za9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (nb9Var == null || !nb9Var.a) ? za9Var.I0 : za9Var.J0);
        }
        em emVar = this.b.e;
        if (emVar != null && (vlVar = emVar.k) != null) {
            if (this.E == 0) {
                vlVar.r0(pl.M(6.0f), 0, 0, pl.M(6.0f));
            } else {
                vlVar.q0(this.x ? pl.M(6.0f) : 0);
            }
        }
        nb9 nb9Var2 = this.e;
        if (nb9Var2 != null && nb9Var2.a && this.G != null && rc6.e(8200) && rc6.e(131072)) {
            RectF rectF = pl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            u89 y = this.a.getImageReceiver().y();
            this.G.j = (int) (r2.b.size() * ((y == null || (i = y.b0) <= 30) ? 0.0f : Utilities.l((i - 30) / 30.0f)));
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    public final void e(nb9 nb9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        wa9 wa9Var;
        pnb pnbVar;
        ?? r14;
        TLRPC.Document document;
        za9 za9Var = this.Q;
        byte b = za9Var.N0;
        wa9 wa9Var2 = this.a;
        wa9 wa9Var3 = this.b;
        if (nb9Var != null && nb9Var.a) {
            wa9Var2.getImageReceiver().g0(new u89(R.raw.star_reaction, pl.M(30.0f), pl.M(30.0f)));
            wa9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new e7b(1, tla.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && nb9Var != null && nb9Var.f != null) {
            wa9Var2.getImageReceiver().g0(ux3.g(nb9Var.f));
            wa9Var3.getImageReceiver().g0(ux3.g(nb9Var.f));
            return;
        }
        nb9 nb9Var2 = this.e;
        if (nb9Var2.b) {
            kh7 s1 = kh7.s1(za9Var.K);
            long j = this.e.g;
            if (s1.Z4 != null) {
                for (int i = 0; i < s1.Z4.documents.size(); i++) {
                    if (s1.Z4.documents.get(i).id == j) {
                        document = s1.Z4.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            wa9Var3.getImageReceiver().Z(lr5.b(document), "60_60_firstframe", null, null, this.r ? null : nr3.f(document, lvb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (nb9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) sw6.d0(za9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                pnb f = nr3.f(tL_availableReaction2.activate_animation, lvb.m6, 0.2f, null);
                if (!rc6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    wa9Var = wa9Var2;
                    boolean z = false;
                    pnbVar = f;
                    if (tla.o() <= 0 || b == 4) {
                        wa9Var3.getImageReceiver().Z(lr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : pnbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        wa9Var.getImageReceiver().Z(lr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, pnbVar, 0L, "tgs", nb9Var, 0);
                        wa9Var3.getImageReceiver().Z(lr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : pnbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    pnbVar = f;
                    wa9Var = wa9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    wa9Var2.getImageReceiver().Z(lr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, pnbVar, 0L, "tgs", nb9Var, 0);
                    wa9Var3.getImageReceiver().Z(lr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : pnbVar, 0L, "tgs", this.e, 0);
                }
                if (wa9Var.getImageReceiver().y() != null) {
                    wa9Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(lr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, pnbVar, 0L, "tgs", nb9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                sw6.d0(za9Var.K);
                sw6.o1(imageReceiver, lr5.b(tL_availableReaction.around_animation), jb9.a());
            }
            rr8 rr8Var = this.f;
            if (rr8Var != null) {
                rr8Var.setImageReceiver(wa9Var3.getImageReceiver());
            }
        }
    }

    public final void f(nb9 nb9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(nb9Var);
        this.x = contains;
        if (contains != z2) {
            wa9 wa9Var = this.b;
            wa9 wa9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = wa9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                wa9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(j63Var).start();
            } else {
                wa9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                wa9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                wa9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                wa9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        this.d.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        nb9 nb9Var = this.e;
        if (nb9Var != null) {
            String str = nb9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(ag6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        ya9 ya9Var;
        if (this.P) {
            za9 za9Var = this.Q;
            if (za9Var.R == null) {
                int action = motionEvent.getAction();
                ua9 ua9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = za9Var.N0) != 3 && b != 4 && b != 5 && ((ya9Var = za9Var.h0) == null || ya9Var.k())) {
                        pl.f3(ua9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((za9Var.m0 == null || za9Var.o0 > 0.8f) && za9Var.h0 != null)) {
                    za9Var.s0 = true;
                    if (System.currentTimeMillis() - za9Var.t0 > 300) {
                        za9Var.t0 = System.currentTimeMillis();
                        za9Var.h0.j(this, this.e, za9Var.o0 > 0.8f, false);
                    }
                }
                if (!za9Var.s0 && za9Var.m0 != null) {
                    za9Var.p0 = 0.0f;
                    float f = za9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    za9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new oa9(za9Var, f));
                    za9Var.R.addListener(new v28(za9Var, b2));
                    za9Var.R.setDuration(150L);
                    za9Var.R.setInterpolator(j63.f);
                    za9Var.R.start();
                }
                pl.r(ua9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
