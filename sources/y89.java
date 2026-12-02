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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class y89 extends FrameLayout {
    public int E;
    public boolean F;
    public x4b G;
    public final u89 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final u89 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ a99 Q;
    public final x89 a;
    public final x89 b;
    public final x89 c;
    public final ImageReceiver d;
    public o99 e;
    public tp8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y89(a99 a99Var, Context context) {
        super(context);
        this.Q = a99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new u89(this, b2);
        this.J = 1.0f;
        this.L = new u89(this, b);
        this.P = true;
        x89 x89Var = new x89(this, context, b2);
        this.a = x89Var;
        x89 x89Var2 = new x89(this, context, b);
        this.b = x89Var2;
        x89Var.getImageReceiver().M(0);
        x89Var.getImageReceiver().v0 = false;
        x89 x89Var3 = new x89(this, context, (byte) 2);
        this.c = x89Var3;
        addView(x89Var, vxe.e(34, 34, 17));
        addView(x89Var3, vxe.e(34, 34, 17));
        addView(x89Var2, vxe.e(34, 34, 17));
        if (a99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        x89Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        x89Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        x89Var2.a.M(0);
        ImageReceiver imageReceiver = x89Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        x89Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        x89 x89Var = this.b;
        vl vlVar = x89Var.e;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : x89Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        a99 a99Var = this.Q;
        if (a99Var.y0 != null || this.O || !a99Var.H0) {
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
        gl.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new x79(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(q53.h);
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
        gl.e3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        a99 a99Var = this.Q;
        x89 x89Var = this.b;
        if (z) {
            gl.r(this.H);
            x89 x89Var2 = this.a;
            if (x89Var2.getImageReceiver().y() != null && !x89Var2.getImageReceiver().y().t()) {
                x89Var2.getImageReceiver().y().stop();
                if (a99Var.k0) {
                    x89Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    x89Var2.getImageReceiver().y().I(x89Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            x89Var.setVisibility(4);
            x89Var2.setVisibility(0);
            this.w = false;
            x89Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            x89Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            x89Var.animate().cancel();
            if (a99Var.O0) {
                x89Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                x89Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                x89Var.setScaleY(0.0f);
                x89Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, o99 o99Var) {
        a99 a99Var = this.Q;
        atb atbVar = a99Var.l0;
        byte b = a99Var.N0;
        f(o99Var, false);
        o99 o99Var2 = this.e;
        if (o99Var2 != null && o99Var2.equals(o99Var)) {
            this.E = i;
            e(o99Var);
            return;
        }
        boolean p = dgc.h(a99Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && o99Var.d && !p);
        this.I = z;
        x89 x89Var = this.b;
        if (z && this.f == null) {
            tp8 tp8Var = new tp8(1, null, getContext());
            this.f = tp8Var;
            tp8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(x89Var.getImageReceiver());
            addView(this.f, vxe.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        tp8 tp8Var2 = this.f;
        if (tp8Var2 != null) {
            tp8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = o99Var;
        this.r = o99Var.a || (o99Var.f != null && ((a99Var.n() || a99Var.H0) && mb6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        o99 o99Var3 = this.e;
        boolean z2 = o99Var3.a;
        x89 x89Var2 = this.c;
        x89 x89Var3 = this.a;
        if (z2 || o99Var3.f != null) {
            e(o99Var);
            x89Var2.setAnimatedEmojiDrawable(null);
            if (x89Var3.getImageReceiver().y() != null) {
                x89Var3.getImageReceiver().y().I(0, false, false);
            }
            tp8 tp8Var3 = this.f;
            if (tp8Var3 != null) {
                tp8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            x89Var2.getImageReceiver().f();
            x89Var.getImageReceiver().f();
            vl vlVar = new vl(4, a99Var.K, this.e.g);
            vl vlVar2 = new vl(3, a99Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                vlVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                vlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = etb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                cub.x(this, vlVar, i2, atbVar, mode2);
                cub.x(this, vlVar2, i2, atbVar, mode2);
            }
            x89Var2.setAnimatedEmojiDrawable(vlVar);
            x89Var.setAnimatedEmojiDrawable(vlVar2);
            tp8 tp8Var4 = this.f;
            if (tp8Var4 != null) {
                tp8Var4.setAnimatedEmojiDrawable(vlVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            x89Var3.setVisibility(0);
            x89Var.setVisibility(8);
        } else {
            x89Var3.setVisibility(8);
            x89Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = x89Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = x89Var.getLayoutParams();
        int M = gl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = x89Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = x89Var3.getLayoutParams();
        int M2 = gl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        ml mlVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - gl.M(1.0f);
            o99 o99Var = this.e;
            a99 a99Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (o99Var == null || !o99Var.a) ? a99Var.I0 : a99Var.J0);
        }
        vl vlVar = this.b.e;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            if (this.E == 0) {
                mlVar.r0(gl.M(6.0f), 0, 0, gl.M(6.0f));
            } else {
                mlVar.q0(this.x ? gl.M(6.0f) : 0);
            }
        }
        o99 o99Var2 = this.e;
        if (o99Var2 != null && o99Var2.a && this.G != null && mb6.e(8200) && mb6.e(131072)) {
            RectF rectF = gl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            t69 y = this.a.getImageReceiver().y();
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
    public final void e(o99 o99Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        x89 x89Var;
        jlb jlbVar;
        ?? r14;
        TLRPC.Document document;
        a99 a99Var = this.Q;
        byte b = a99Var.N0;
        x89 x89Var2 = this.a;
        x89 x89Var3 = this.b;
        if (o99Var != null && o99Var.a) {
            x89Var2.getImageReceiver().g0(new t69(R.raw.star_reaction, gl.M(30.0f), gl.M(30.0f)));
            x89Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new x4b(1, wja.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && o99Var != null && o99Var.f != null) {
            x89Var2.getImageReceiver().g0(yw3.g(o99Var.f));
            x89Var3.getImageReceiver().g0(yw3.g(o99Var.f));
            return;
        }
        o99 o99Var2 = this.e;
        if (o99Var2.b) {
            fg7 s1 = fg7.s1(a99Var.K);
            long j = this.e.g;
            if (s1.X4 != null) {
                for (int i = 0; i < s1.X4.documents.size(); i++) {
                    if (s1.X4.documents.get(i).id == j) {
                        document = s1.X4.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            x89Var3.getImageReceiver().Z(iq5.b(document), "60_60_firstframe", null, null, this.r ? null : rq3.f(document, etb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (o99Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) nv6.d0(a99Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                jlb f = rq3.f(tL_availableReaction2.activate_animation, etb.m6, 0.2f, null);
                if (!mb6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    x89Var = x89Var2;
                    boolean z = false;
                    jlbVar = f;
                    if (wja.o() <= 0 || b == 4) {
                        x89Var3.getImageReceiver().Z(iq5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : jlbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        x89Var.getImageReceiver().Z(iq5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, jlbVar, 0L, "tgs", o99Var, 0);
                        x89Var3.getImageReceiver().Z(iq5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : jlbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    jlbVar = f;
                    x89Var = x89Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    x89Var2.getImageReceiver().Z(iq5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, jlbVar, 0L, "tgs", o99Var, 0);
                    x89Var3.getImageReceiver().Z(iq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : jlbVar, 0L, "tgs", this.e, 0);
                }
                if (x89Var.getImageReceiver().y() != null) {
                    x89Var.getImageReceiver().y().I(r14, r14, true);
                }
                this.c.getImageReceiver().Z(iq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, jlbVar, 0L, "tgs", o99Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                nv6.d0(a99Var.K);
                nv6.o1(imageReceiver, iq5.b(tL_availableReaction.around_animation), k99.a());
            }
            tp8 tp8Var = this.f;
            if (tp8Var != null) {
                tp8Var.setImageReceiver(x89Var3.getImageReceiver());
            }
        }
    }

    public final void f(o99 o99Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(o99Var);
        this.x = contains;
        if (contains != z2) {
            x89 x89Var = this.b;
            x89 x89Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = x89Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                q53 q53Var = q53.h;
                duration.setInterpolator(q53Var).start();
                x89Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(q53Var).start();
            } else {
                x89Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                x89Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                x89Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                x89Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        o99 o99Var = this.e;
        if (o99Var != null) {
            String str = o99Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(ue6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        z89 z89Var;
        if (this.P) {
            a99 a99Var = this.Q;
            if (a99Var.R == null) {
                int action = motionEvent.getAction();
                u89 u89Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = a99Var.N0) != 3 && b != 4 && b != 5 && ((z89Var = a99Var.h0) == null || z89Var.k())) {
                        gl.e3(u89Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((a99Var.m0 == null || a99Var.o0 > 0.8f) && a99Var.h0 != null)) {
                    a99Var.s0 = true;
                    if (System.currentTimeMillis() - a99Var.t0 > 300) {
                        a99Var.t0 = System.currentTimeMillis();
                        a99Var.h0.j(this, this.e, a99Var.o0 > 0.8f, false);
                    }
                }
                if (!a99Var.s0 && a99Var.m0 != null) {
                    a99Var.p0 = 0.0f;
                    float f = a99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    a99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new o89(a99Var, f));
                    a99Var.R.addListener(new y08(a99Var, b2));
                    a99Var.R.setDuration(150L);
                    a99Var.R.setInterpolator(q53.f);
                    a99Var.R.start();
                }
                gl.r(u89Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
