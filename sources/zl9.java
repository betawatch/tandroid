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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zl9 extends FrameLayout {
    public int H;
    public boolean I;
    public ojb J;
    public final wl9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final wl9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ bm9 T;
    public final yl9 a;
    public final yl9 b;
    public final yl9 c;
    public final ImageReceiver d;
    public pm9 e;
    public e29 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl9(bm9 bm9Var, Context context) {
        super(context);
        this.T = bm9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new wl9(this, b2);
        this.M = 1.0f;
        this.O = new wl9(this, b);
        this.S = true;
        yl9 yl9Var = new yl9(this, context, b2);
        this.a = yl9Var;
        yl9 yl9Var2 = new yl9(this, context, b);
        this.b = yl9Var2;
        yl9Var.getImageReceiver().L(0);
        yl9Var.getImageReceiver().y0 = false;
        yl9 yl9Var3 = new yl9(this, context, (byte) 2);
        this.c = yl9Var3;
        addView(yl9Var, mgf.e(34, 34, 17));
        addView(yl9Var3, mgf.e(34, 34, 17));
        addView(yl9Var2, mgf.e(34, 34, 17));
        if (bm9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        yl9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        yl9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        yl9Var2.a.L(0);
        ImageReceiver imageReceiver = yl9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        yl9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        yl9 yl9Var = this.b;
        rn rnVar = yl9Var.e;
        ImageReceiver imageReceiver = rnVar != null ? rnVar.k : yl9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        bm9 bm9Var = this.T;
        if (bm9Var.B0 != null || this.R || !bm9Var.K0) {
            imageReceiver.x().start();
        } else if (imageReceiver.x().e0 <= 2) {
            imageReceiver.x().stop();
        }
    }

    public final void b(int i) {
        if (!this.T.n0) {
            c();
            this.n = true;
            if (this.r) {
                return;
            }
            this.b.setVisibility(0);
            this.b.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            return;
        }
        cn.r(this.K);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new f99(this, (byte) 13));
            this.N.setDuration(150L);
            this.N.setInterpolator(m93.h);
            this.N.setStartDelay((long) (i * this.T.c));
            this.N.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().x() == null || this.a.getImageReceiver().x().u() || this.n) {
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().m0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.I = false;
            this.a.getImageReceiver().x().stop();
            this.a.getImageReceiver().x().J(0, false, false);
            this.K.run();
            return;
        }
        this.I = true;
        this.a.getImageReceiver().x().stop();
        this.a.getImageReceiver().x().J(0, false, false);
        cn.h3(this.K, i);
    }

    public final void c() {
        boolean z = this.r;
        bm9 bm9Var = this.T;
        yl9 yl9Var = this.b;
        if (z) {
            cn.r(this.K);
            yl9 yl9Var2 = this.a;
            if (yl9Var2.getImageReceiver().x() != null && !yl9Var2.getImageReceiver().x().u()) {
                yl9Var2.getImageReceiver().x().stop();
                if (bm9Var.n0) {
                    yl9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    yl9Var2.getImageReceiver().x().J(yl9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            yl9Var.setVisibility(4);
            yl9Var2.setVisibility(0);
            this.w = false;
            yl9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            yl9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            yl9Var.animate().cancel();
            if (bm9Var.R0) {
                yl9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                yl9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                yl9Var.setScaleY(0.0f);
                yl9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, pm9 pm9Var) {
        bm9 bm9Var = this.T;
        h8c h8cVar = bm9Var.o0;
        byte b = bm9Var.Q0;
        f(pm9Var, false);
        pm9 pm9Var2 = this.e;
        if (pm9Var2 != null && pm9Var2.equals(pm9Var)) {
            this.H = i;
            e(pm9Var);
            return;
        }
        boolean p = hwc.h(bm9Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && pm9Var.d && !p);
        this.L = z;
        yl9 yl9Var = this.b;
        if (z && this.f == null) {
            e29 e29Var = new e29(1, null, getContext());
            this.f = e29Var;
            e29Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(yl9Var.getImageReceiver());
            addView(this.f, mgf.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        e29 e29Var2 = this.f;
        if (e29Var2 != null) {
            e29Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = pm9Var;
        this.r = pm9Var.a || (pm9Var.f != null && ((bm9Var.n() || bm9Var.K0) && ol6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        pm9 pm9Var3 = this.e;
        boolean z2 = pm9Var3.a;
        yl9 yl9Var2 = this.c;
        yl9 yl9Var3 = this.a;
        if (z2 || pm9Var3.f != null) {
            e(pm9Var);
            yl9Var2.setAnimatedEmojiDrawable(null);
            if (yl9Var3.getImageReceiver().x() != null) {
                yl9Var3.getImageReceiver().x().J(0, false, false);
            }
            e29 e29Var3 = this.f;
            if (e29Var3 != null) {
                e29Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            yl9Var2.getImageReceiver().f();
            yl9Var.getImageReceiver().f();
            rn rnVar = new rn(4, bm9Var.N, this.e.g);
            rn rnVar2 = new rn(3, bm9Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                rnVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                rnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = l8c.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                n9c.x(this, rnVar, i2, h8cVar, mode2);
                n9c.x(this, rnVar2, i2, h8cVar, mode2);
            }
            yl9Var2.setAnimatedEmojiDrawable(rnVar);
            yl9Var.setAnimatedEmojiDrawable(rnVar2);
            e29 e29Var4 = this.f;
            if (e29Var4 != null) {
                e29Var4.setAnimatedEmojiDrawable(rnVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            yl9Var3.setVisibility(0);
            yl9Var.setVisibility(8);
        } else {
            yl9Var3.setVisibility(8);
            yl9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = yl9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = yl9Var.getLayoutParams();
        int M = cn.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = yl9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = yl9Var3.getLayoutParams();
        int M2 = cn.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        in inVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - cn.M(1.0f);
            pm9 pm9Var = this.e;
            bm9 bm9Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (pm9Var == null || !pm9Var.a) ? bm9Var.L0 : bm9Var.M0);
        }
        rn rnVar = this.b.e;
        if (rnVar != null && (inVar = rnVar.k) != null) {
            if (this.H == 0) {
                inVar.q0(cn.M(6.0f), 0, 0, cn.M(6.0f));
            } else {
                inVar.p0(this.x ? cn.M(6.0f) : 0);
            }
        }
        pm9 pm9Var2 = this.e;
        if (pm9Var2 != null && pm9Var2.a && this.J != null && ol6.e(8200) && ol6.e(131072)) {
            RectF rectF = cn.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            vj9 x = this.a.getImageReceiver().x();
            this.J.j = (int) (r2.b.size() * ((x == null || (i = x.e0) <= 30) ? 0.0f : Utilities.l((i - 30) / 30.0f)));
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    public final void e(pm9 pm9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        yl9 yl9Var;
        q0c q0cVar;
        ?? r14;
        TLRPC.Document document;
        bm9 bm9Var = this.T;
        byte b = bm9Var.Q0;
        yl9 yl9Var2 = this.a;
        yl9 yl9Var3 = this.b;
        if (pm9Var != null && pm9Var.a) {
            yl9Var2.getImageReceiver().f0(new vj9(R.raw.star_reaction, cn.M(30.0f), cn.M(30.0f)));
            yl9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new ojb(1, yxa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && pm9Var != null && pm9Var.f != null) {
            yl9Var2.getImageReceiver().f0(u24.g(pm9Var.f));
            yl9Var3.getImageReceiver().f0(u24.g(pm9Var.f));
            return;
        }
        pm9 pm9Var2 = this.e;
        if (pm9Var2.b) {
            pq7 v1 = pq7.v1(bm9Var.N);
            long j = this.e.g;
            if (v1.f5 != null) {
                for (int i = 0; i < v1.f5.documents.size(); i++) {
                    if (v1.f5.documents.get(i).id == j) {
                        document = v1.f5.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            yl9Var3.getImageReceiver().Y(xz5.b(document), "60_60_firstframe", null, null, this.r ? null : hw3.f(document, l8c.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (pm9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) x57.e0(bm9Var.N).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                q0c f = hw3.f(tL_availableReaction2.activate_animation, l8c.g6, 0.2f, null);
                if (!ol6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    yl9Var = yl9Var2;
                    boolean z = false;
                    q0cVar = f;
                    if (yxa.o() <= 0 || b == 4) {
                        yl9Var3.getImageReceiver().Y(xz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : q0cVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        yl9Var.getImageReceiver().Y(xz5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, q0cVar, 0L, "tgs", pm9Var, 0);
                        yl9Var3.getImageReceiver().Y(xz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : q0cVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    q0cVar = f;
                    yl9Var = yl9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    yl9Var2.getImageReceiver().Y(xz5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, q0cVar, 0L, "tgs", pm9Var, 0);
                    yl9Var3.getImageReceiver().Y(xz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : q0cVar, 0L, "tgs", this.e, 0);
                }
                if (yl9Var.getImageReceiver().x() != null) {
                    yl9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().Y(xz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, q0cVar, 0L, "tgs", pm9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                x57.e0(bm9Var.N);
                x57.p1(imageReceiver, xz5.b(tL_availableReaction.around_animation), lm9.a());
            }
            e29 e29Var = this.f;
            if (e29Var != null) {
                e29Var.setImageReceiver(yl9Var3.getImageReceiver());
            }
        }
    }

    public final void f(pm9 pm9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(pm9Var);
        this.x = contains;
        if (contains != z2) {
            yl9 yl9Var = this.b;
            yl9 yl9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = yl9Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                m93 m93Var = m93.h;
                duration.setInterpolator(m93Var).start();
                yl9Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(m93Var).start();
            } else {
                yl9Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                yl9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                yl9Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                yl9Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        this.d.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        pm9 pm9Var = this.e;
        if (pm9Var != null) {
            String str = pm9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(xo6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        am9 am9Var;
        if (this.S) {
            bm9 bm9Var = this.T;
            if (bm9Var.U == null) {
                int action = motionEvent.getAction();
                wl9 wl9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = bm9Var.Q0) != 3 && b != 4 && b != 5 && ((am9Var = bm9Var.k0) == null || am9Var.z())) {
                        cn.h3(wl9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((bm9Var.p0 == null || bm9Var.r0 > 0.8f) && bm9Var.k0 != null)) {
                    bm9Var.v0 = true;
                    if (System.currentTimeMillis() - bm9Var.w0 > 300) {
                        bm9Var.w0 = System.currentTimeMillis();
                        bm9Var.k0.y(this, this.e, bm9Var.r0 > 0.8f, false);
                    }
                }
                if (!bm9Var.v0 && bm9Var.p0 != null) {
                    bm9Var.s0 = 0.0f;
                    float f = bm9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bm9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new ql9(bm9Var, f));
                    bm9Var.U.addListener(new kd8(bm9Var, b2));
                    bm9Var.U.setDuration(150L);
                    bm9Var.U.setInterpolator(m93.f);
                    bm9Var.U.start();
                }
                cn.r(wl9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
