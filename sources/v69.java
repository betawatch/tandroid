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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v69 extends FrameLayout {
    public int E;
    public boolean F;
    public s2b G;
    public final s69 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final s69 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ x69 Q;
    public final u69 a;
    public final u69 b;
    public final u69 c;
    public final ImageReceiver d;
    public l79 e;
    public on8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v69(x69 x69Var, Context context) {
        super(context);
        this.Q = x69Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new s69(this, b2);
        this.J = 1.0f;
        this.L = new s69(this, b);
        this.P = true;
        u69 u69Var = new u69(this, context, b2);
        this.a = u69Var;
        u69 u69Var2 = new u69(this, context, b);
        this.b = u69Var2;
        u69Var.getImageReceiver().M(0);
        u69Var.getImageReceiver().v0 = false;
        u69 u69Var3 = new u69(this, context, (byte) 2);
        this.c = u69Var3;
        addView(u69Var, dve.e(34, 34, 17));
        addView(u69Var3, dve.e(34, 34, 17));
        addView(u69Var2, dve.e(34, 34, 17));
        if (x69Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        u69Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        u69Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        u69Var2.a.M(0);
        ImageReceiver imageReceiver = u69Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        u69Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        u69 u69Var = this.b;
        wm wmVar = u69Var.e;
        ImageReceiver imageReceiver = wmVar != null ? wmVar.k : u69Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        x69 x69Var = this.Q;
        if (x69Var.y0 != null || this.O || !x69Var.H0) {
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
        hm.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new o69(this, (byte) 2));
            this.K.setDuration(150L);
            this.K.setInterpolator(r53.h);
            this.K.setStartDelay((long) (i * this.Q.c));
            this.K.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().y() == null || this.a.getImageReceiver().y().t() || this.n) {
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.F = false;
            this.a.getImageReceiver().y().stop();
            this.a.getImageReceiver().y().I(0, false, false);
            this.H.run();
            return;
        }
        this.F = true;
        this.a.getImageReceiver().y().stop();
        this.a.getImageReceiver().y().I(0, false, false);
        hm.d3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        x69 x69Var = this.Q;
        u69 u69Var = this.b;
        if (z) {
            hm.r(this.H);
            u69 u69Var2 = this.a;
            if (u69Var2.getImageReceiver().y() != null && !u69Var2.getImageReceiver().y().t()) {
                u69Var2.getImageReceiver().y().stop();
                if (x69Var.k0) {
                    u69Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    u69Var2.getImageReceiver().y().I(u69Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            u69Var.setVisibility(4);
            u69Var2.setVisibility(0);
            this.w = false;
            u69Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            u69Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            u69Var.animate().cancel();
            if (x69Var.O0) {
                u69Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                u69Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                u69Var.setScaleY(0.0f);
                u69Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, l79 l79Var) {
        x69 x69Var = this.Q;
        wqb wqbVar = x69Var.l0;
        byte b = x69Var.N0;
        f(l79Var, false);
        l79 l79Var2 = this.e;
        if (l79Var2 != null && l79Var2.equals(l79Var)) {
            this.E = i;
            e(l79Var);
            return;
        }
        boolean p = aec.h(x69Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && l79Var.d && !p);
        this.I = z;
        u69 u69Var = this.b;
        if (z && this.f == null) {
            on8 on8Var = new on8(1, null, getContext());
            this.f = on8Var;
            on8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(u69Var.getImageReceiver());
            addView(this.f, dve.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        on8 on8Var2 = this.f;
        if (on8Var2 != null) {
            on8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = l79Var;
        this.r = l79Var.a || (l79Var.f != null && ((x69Var.n() || x69Var.H0) && ga6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        l79 l79Var3 = this.e;
        boolean z2 = l79Var3.a;
        u69 u69Var2 = this.c;
        u69 u69Var3 = this.a;
        if (z2 || l79Var3.f != null) {
            e(l79Var);
            u69Var2.setAnimatedEmojiDrawable(null);
            if (u69Var3.getImageReceiver().y() != null) {
                u69Var3.getImageReceiver().y().I(0, false, false);
            }
            on8 on8Var3 = this.f;
            if (on8Var3 != null) {
                on8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            u69Var2.getImageReceiver().f();
            u69Var.getImageReceiver().f();
            wm wmVar = new wm(4, x69Var.K, this.e.g);
            wm wmVar2 = new wm(3, x69Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                wmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                wmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = brb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                asb.x(this, wmVar, i2, wqbVar, mode2);
                asb.x(this, wmVar2, i2, wqbVar, mode2);
            }
            u69Var2.setAnimatedEmojiDrawable(wmVar);
            u69Var.setAnimatedEmojiDrawable(wmVar2);
            on8 on8Var4 = this.f;
            if (on8Var4 != null) {
                on8Var4.setAnimatedEmojiDrawable(wmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            u69Var3.setVisibility(0);
            u69Var.setVisibility(8);
        } else {
            u69Var3.setVisibility(8);
            u69Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = u69Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = u69Var.getLayoutParams();
        int L = hm.L(34.0f);
        layoutParams2.height = L;
        layoutParams.width = L;
        ViewGroup.LayoutParams layoutParams3 = u69Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = u69Var3.getLayoutParams();
        int L2 = hm.L(34.0f);
        layoutParams4.height = L2;
        layoutParams3.width = L2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        nm nmVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - hm.L(1.0f);
            l79 l79Var = this.e;
            x69 x69Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (l79Var == null || !l79Var.a) ? x69Var.I0 : x69Var.J0);
        }
        wm wmVar = this.b.e;
        if (wmVar != null && (nmVar = wmVar.k) != null) {
            if (this.E == 0) {
                nmVar.r0(hm.L(6.0f), 0, 0, hm.L(6.0f));
            } else {
                nmVar.q0(this.x ? hm.L(6.0f) : 0);
            }
        }
        l79 l79Var2 = this.e;
        if (l79Var2 != null && l79Var2.a && this.G != null && ga6.e(8200) && ga6.e(131072)) {
            RectF rectF = hm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            q49 y = this.a.getImageReceiver().y();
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
    public final void e(l79 l79Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        u69 u69Var;
        gjb gjbVar;
        ?? r14;
        TLRPC.Document document;
        x69 x69Var = this.Q;
        byte b = x69Var.N0;
        u69 u69Var2 = this.a;
        u69 u69Var3 = this.b;
        if (l79Var != null && l79Var.a) {
            u69Var2.getImageReceiver().g0(new q49(R.raw.star_reaction, hm.L(30.0f), hm.L(30.0f)));
            u69Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new s2b(1, rha.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && l79Var != null && l79Var.f != null) {
            u69Var2.getImageReceiver().g0(uw3.g(l79Var.f));
            u69Var3.getImageReceiver().g0(uw3.g(l79Var.f));
            return;
        }
        l79 l79Var2 = this.e;
        if (l79Var2.b) {
            ye7 t1 = ye7.t1(x69Var.K);
            long j = this.e.g;
            if (t1.Y4 != null) {
                for (int i = 0; i < t1.Y4.documents.size(); i++) {
                    if (t1.Y4.documents.get(i).id == j) {
                        document = t1.Y4.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            u69Var3.getImageReceiver().Z(ep5.b(document), "60_60_firstframe", null, null, this.r ? null : sq3.f(document, brb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (l79Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) iu6.d0(x69Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                gjb f = sq3.f(tL_availableReaction2.activate_animation, brb.m6, 0.2f, null);
                if (!ga6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    u69Var = u69Var2;
                    boolean z = false;
                    gjbVar = f;
                    if (rha.o() <= 0 || b == 4) {
                        u69Var3.getImageReceiver().Z(ep5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : gjbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        u69Var.getImageReceiver().Z(ep5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, gjbVar, 0L, "tgs", l79Var, 0);
                        u69Var3.getImageReceiver().Z(ep5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : gjbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    gjbVar = f;
                    u69Var = u69Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    u69Var2.getImageReceiver().Z(ep5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, gjbVar, 0L, "tgs", l79Var, 0);
                    u69Var3.getImageReceiver().Z(ep5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : gjbVar, 0L, "tgs", this.e, 0);
                }
                if (u69Var.getImageReceiver().y() != null) {
                    u69Var.getImageReceiver().y().I(r14, r14, true);
                }
                this.c.getImageReceiver().Z(ep5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, gjbVar, 0L, "tgs", l79Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                iu6.d0(x69Var.K);
                iu6.o1(imageReceiver, ep5.b(tL_availableReaction.around_animation), h79.a());
            }
            on8 on8Var = this.f;
            if (on8Var != null) {
                on8Var.setImageReceiver(u69Var3.getImageReceiver());
            }
        }
    }

    public final void f(l79 l79Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(l79Var);
        this.x = contains;
        if (contains != z2) {
            u69 u69Var = this.b;
            u69 u69Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = u69Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                r53 r53Var = r53.h;
                duration.setInterpolator(r53Var).start();
                u69Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(r53Var).start();
            } else {
                u69Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                u69Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                u69Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                u69Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        l79 l79Var = this.e;
        if (l79Var != null) {
            String str = l79Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(nd6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        w69 w69Var;
        if (this.P) {
            x69 x69Var = this.Q;
            if (x69Var.R == null) {
                int action = motionEvent.getAction();
                s69 s69Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = x69Var.N0) != 3 && b != 4 && b != 5 && ((w69Var = x69Var.h0) == null || w69Var.b())) {
                        hm.d3(s69Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((x69Var.m0 == null || x69Var.o0 > 0.8f) && x69Var.h0 != null)) {
                    x69Var.s0 = true;
                    if (System.currentTimeMillis() - x69Var.t0 > 300) {
                        x69Var.t0 = System.currentTimeMillis();
                        x69Var.h0.a(this, this.e, x69Var.o0 > 0.8f, false);
                    }
                }
                if (!x69Var.s0 && x69Var.m0 != null) {
                    x69Var.p0 = 0.0f;
                    float f = x69Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    x69Var.R = ofFloat;
                    ofFloat.addUpdateListener(new l69(x69Var, f));
                    x69Var.R.addListener(new xy7(x69Var, b2));
                    x69Var.R.setDuration(150L);
                    x69Var.R.setInterpolator(r53.f);
                    x69Var.R.start();
                }
                hm.r(s69Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
