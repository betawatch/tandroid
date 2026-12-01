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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w89 extends FrameLayout {
    public int E;
    public boolean F;
    public w4b G;
    public final t89 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final t89 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ y89 Q;
    public final v89 a;
    public final v89 b;
    public final v89 c;
    public final ImageReceiver d;
    public m99 e;
    public sp8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w89(y89 y89Var, Context context) {
        super(context);
        this.Q = y89Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new t89(this, b2);
        this.J = 1.0f;
        this.L = new t89(this, b);
        this.P = true;
        v89 v89Var = new v89(this, context, b2);
        this.a = v89Var;
        v89 v89Var2 = new v89(this, context, b);
        this.b = v89Var2;
        v89Var.getImageReceiver().M(0);
        v89Var.getImageReceiver().v0 = false;
        v89 v89Var3 = new v89(this, context, (byte) 2);
        this.c = v89Var3;
        addView(v89Var, uxe.e(34, 34, 17));
        addView(v89Var3, uxe.e(34, 34, 17));
        addView(v89Var2, uxe.e(34, 34, 17));
        if (y89Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        v89Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        v89Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        v89Var2.a.M(0);
        ImageReceiver imageReceiver = v89Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        v89Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        v89 v89Var = this.b;
        vl vlVar = v89Var.e;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : v89Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        y89 y89Var = this.Q;
        if (y89Var.y0 != null || this.O || !y89Var.H0) {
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
            ofFloat.addUpdateListener(new w79(this, (byte) 4));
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
        y89 y89Var = this.Q;
        v89 v89Var = this.b;
        if (z) {
            gl.r(this.H);
            v89 v89Var2 = this.a;
            if (v89Var2.getImageReceiver().y() != null && !v89Var2.getImageReceiver().y().t()) {
                v89Var2.getImageReceiver().y().stop();
                if (y89Var.k0) {
                    v89Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    v89Var2.getImageReceiver().y().I(v89Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            v89Var.setVisibility(4);
            v89Var2.setVisibility(0);
            this.w = false;
            v89Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            v89Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            v89Var.animate().cancel();
            if (y89Var.O0) {
                v89Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                v89Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                v89Var.setScaleY(0.0f);
                v89Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, m99 m99Var) {
        y89 y89Var = this.Q;
        ysb ysbVar = y89Var.l0;
        byte b = y89Var.N0;
        f(m99Var, false);
        m99 m99Var2 = this.e;
        if (m99Var2 != null && m99Var2.equals(m99Var)) {
            this.E = i;
            e(m99Var);
            return;
        }
        boolean p = bgc.h(y89Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && m99Var.d && !p);
        this.I = z;
        v89 v89Var = this.b;
        if (z && this.f == null) {
            sp8 sp8Var = new sp8(1, null, getContext());
            this.f = sp8Var;
            sp8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(v89Var.getImageReceiver());
            addView(this.f, uxe.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        sp8 sp8Var2 = this.f;
        if (sp8Var2 != null) {
            sp8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = m99Var;
        this.r = m99Var.a || (m99Var.f != null && ((y89Var.n() || y89Var.H0) && mb6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        m99 m99Var3 = this.e;
        boolean z2 = m99Var3.a;
        v89 v89Var2 = this.c;
        v89 v89Var3 = this.a;
        if (z2 || m99Var3.f != null) {
            e(m99Var);
            v89Var2.setAnimatedEmojiDrawable(null);
            if (v89Var3.getImageReceiver().y() != null) {
                v89Var3.getImageReceiver().y().I(0, false, false);
            }
            sp8 sp8Var3 = this.f;
            if (sp8Var3 != null) {
                sp8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            v89Var2.getImageReceiver().f();
            v89Var.getImageReceiver().f();
            vl vlVar = new vl(4, y89Var.K, this.e.g);
            vl vlVar2 = new vl(3, y89Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                vlVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                vlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = ctb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                aub.x(this, vlVar, i2, ysbVar, mode2);
                aub.x(this, vlVar2, i2, ysbVar, mode2);
            }
            v89Var2.setAnimatedEmojiDrawable(vlVar);
            v89Var.setAnimatedEmojiDrawable(vlVar2);
            sp8 sp8Var4 = this.f;
            if (sp8Var4 != null) {
                sp8Var4.setAnimatedEmojiDrawable(vlVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            v89Var3.setVisibility(0);
            v89Var.setVisibility(8);
        } else {
            v89Var3.setVisibility(8);
            v89Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = v89Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = v89Var.getLayoutParams();
        int M = gl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = v89Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = v89Var3.getLayoutParams();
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
            m99 m99Var = this.e;
            y89 y89Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (m99Var == null || !m99Var.a) ? y89Var.I0 : y89Var.J0);
        }
        vl vlVar = this.b.e;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            if (this.E == 0) {
                mlVar.r0(gl.M(6.0f), 0, 0, gl.M(6.0f));
            } else {
                mlVar.q0(this.x ? gl.M(6.0f) : 0);
            }
        }
        m99 m99Var2 = this.e;
        if (m99Var2 != null && m99Var2.a && this.G != null && mb6.e(8200) && mb6.e(131072)) {
            RectF rectF = gl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            r69 y = this.a.getImageReceiver().y();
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
    public final void e(m99 m99Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        v89 v89Var;
        ilb ilbVar;
        ?? r14;
        TLRPC.Document document;
        y89 y89Var = this.Q;
        byte b = y89Var.N0;
        v89 v89Var2 = this.a;
        v89 v89Var3 = this.b;
        if (m99Var != null && m99Var.a) {
            v89Var2.getImageReceiver().g0(new r69(R.raw.star_reaction, gl.M(30.0f), gl.M(30.0f)));
            v89Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new w4b(1, vja.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && m99Var != null && m99Var.f != null) {
            v89Var2.getImageReceiver().g0(zw3.g(m99Var.f));
            v89Var3.getImageReceiver().g0(zw3.g(m99Var.f));
            return;
        }
        m99 m99Var2 = this.e;
        if (m99Var2.b) {
            fg7 s1 = fg7.s1(y89Var.K);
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
            v89Var3.getImageReceiver().Z(jq5.b(document), "60_60_firstframe", null, null, this.r ? null : sq3.f(document, ctb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (m99Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) ov6.d0(y89Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                ilb f = sq3.f(tL_availableReaction2.activate_animation, ctb.m6, 0.2f, null);
                if (!mb6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    v89Var = v89Var2;
                    boolean z = false;
                    ilbVar = f;
                    if (vja.o() <= 0 || b == 4) {
                        v89Var3.getImageReceiver().Z(jq5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : ilbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        v89Var.getImageReceiver().Z(jq5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, ilbVar, 0L, "tgs", m99Var, 0);
                        v89Var3.getImageReceiver().Z(jq5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : ilbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    ilbVar = f;
                    v89Var = v89Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    v89Var2.getImageReceiver().Z(jq5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, ilbVar, 0L, "tgs", m99Var, 0);
                    v89Var3.getImageReceiver().Z(jq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : ilbVar, 0L, "tgs", this.e, 0);
                }
                if (v89Var.getImageReceiver().y() != null) {
                    v89Var.getImageReceiver().y().I(r14, r14, true);
                }
                this.c.getImageReceiver().Z(jq5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, ilbVar, 0L, "tgs", m99Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                ov6.d0(y89Var.K);
                ov6.o1(imageReceiver, jq5.b(tL_availableReaction.around_animation), i99.a());
            }
            sp8 sp8Var = this.f;
            if (sp8Var != null) {
                sp8Var.setImageReceiver(v89Var3.getImageReceiver());
            }
        }
    }

    public final void f(m99 m99Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(m99Var);
        this.x = contains;
        if (contains != z2) {
            v89 v89Var = this.b;
            v89 v89Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = v89Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                q53 q53Var = q53.h;
                duration.setInterpolator(q53Var).start();
                v89Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(q53Var).start();
            } else {
                v89Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                v89Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                v89Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                v89Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        m99 m99Var = this.e;
        if (m99Var != null) {
            String str = m99Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(ve6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        x89 x89Var;
        if (this.P) {
            y89 y89Var = this.Q;
            if (y89Var.R == null) {
                int action = motionEvent.getAction();
                t89 t89Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = y89Var.N0) != 3 && b != 4 && b != 5 && ((x89Var = y89Var.h0) == null || x89Var.k())) {
                        gl.e3(t89Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((y89Var.m0 == null || y89Var.o0 > 0.8f) && y89Var.h0 != null)) {
                    y89Var.s0 = true;
                    if (System.currentTimeMillis() - y89Var.t0 > 300) {
                        y89Var.t0 = System.currentTimeMillis();
                        y89Var.h0.j(this, this.e, y89Var.o0 > 0.8f, false);
                    }
                }
                if (!y89Var.s0 && y89Var.m0 != null) {
                    y89Var.p0 = 0.0f;
                    float f = y89Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    y89Var.R = ofFloat;
                    ofFloat.addUpdateListener(new n89(y89Var, f));
                    y89Var.R.addListener(new x08(y89Var, b2));
                    y89Var.R.setDuration(150L);
                    y89Var.R.setInterpolator(q53.f);
                    y89Var.R.start();
                }
                gl.r(t89Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
