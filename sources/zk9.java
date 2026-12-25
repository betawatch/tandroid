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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zk9 extends FrameLayout {
    public int H;
    public boolean I;
    public pib J;
    public final wk9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final wk9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ bl9 T;
    public final yk9 a;
    public final yk9 b;
    public final yk9 c;
    public final ImageReceiver d;
    public pl9 e;
    public f19 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk9(bl9 bl9Var, Context context) {
        super(context);
        this.T = bl9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new wk9(this, b2);
        this.M = 1.0f;
        this.O = new wk9(this, b);
        this.S = true;
        yk9 yk9Var = new yk9(this, context, b2);
        this.a = yk9Var;
        yk9 yk9Var2 = new yk9(this, context, b);
        this.b = yk9Var2;
        yk9Var.getImageReceiver().L(0);
        yk9Var.getImageReceiver().y0 = false;
        yk9 yk9Var3 = new yk9(this, context, (byte) 2);
        this.c = yk9Var3;
        addView(yk9Var, eff.e(34, 34, 17));
        addView(yk9Var3, eff.e(34, 34, 17));
        addView(yk9Var2, eff.e(34, 34, 17));
        if (bl9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        yk9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        yk9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        yk9Var2.a.L(0);
        ImageReceiver imageReceiver = yk9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        yk9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        yk9 yk9Var = this.b;
        rn rnVar = yk9Var.e;
        ImageReceiver imageReceiver = rnVar != null ? rnVar.k : yk9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        bl9 bl9Var = this.T;
        if (bl9Var.B0 != null || this.R || !bl9Var.K0) {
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
            ofFloat.addUpdateListener(new j69(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(k93.h);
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
        bl9 bl9Var = this.T;
        yk9 yk9Var = this.b;
        if (z) {
            cn.r(this.K);
            yk9 yk9Var2 = this.a;
            if (yk9Var2.getImageReceiver().x() != null && !yk9Var2.getImageReceiver().x().u()) {
                yk9Var2.getImageReceiver().x().stop();
                if (bl9Var.n0) {
                    yk9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    yk9Var2.getImageReceiver().x().J(yk9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            yk9Var.setVisibility(4);
            yk9Var2.setVisibility(0);
            this.w = false;
            yk9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            yk9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            yk9Var.animate().cancel();
            if (bl9Var.R0) {
                yk9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                yk9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                yk9Var.setScaleY(0.0f);
                yk9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, pl9 pl9Var) {
        bl9 bl9Var = this.T;
        z6c z6cVar = bl9Var.o0;
        byte b = bl9Var.Q0;
        f(pl9Var, false);
        pl9 pl9Var2 = this.e;
        if (pl9Var2 != null && pl9Var2.equals(pl9Var)) {
            this.H = i;
            e(pl9Var);
            return;
        }
        boolean p = yuc.h(bl9Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && pl9Var.d && !p);
        this.L = z;
        yk9 yk9Var = this.b;
        if (z && this.f == null) {
            f19 f19Var = new f19(1, null, getContext());
            this.f = f19Var;
            f19Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(yk9Var.getImageReceiver());
            addView(this.f, eff.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        f19 f19Var2 = this.f;
        if (f19Var2 != null) {
            f19Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = pl9Var;
        this.r = pl9Var.a || (pl9Var.f != null && ((bl9Var.n() || bl9Var.K0) && ml6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        pl9 pl9Var3 = this.e;
        boolean z2 = pl9Var3.a;
        yk9 yk9Var2 = this.c;
        yk9 yk9Var3 = this.a;
        if (z2 || pl9Var3.f != null) {
            e(pl9Var);
            yk9Var2.setAnimatedEmojiDrawable(null);
            if (yk9Var3.getImageReceiver().x() != null) {
                yk9Var3.getImageReceiver().x().J(0, false, false);
            }
            f19 f19Var3 = this.f;
            if (f19Var3 != null) {
                f19Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            yk9Var2.getImageReceiver().f();
            yk9Var.getImageReceiver().f();
            rn rnVar = new rn(4, bl9Var.N, this.e.g);
            rn rnVar2 = new rn(3, bl9Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                rnVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                rnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = d7c.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                f8c.x(this, rnVar, i2, z6cVar, mode2);
                f8c.x(this, rnVar2, i2, z6cVar, mode2);
            }
            yk9Var2.setAnimatedEmojiDrawable(rnVar);
            yk9Var.setAnimatedEmojiDrawable(rnVar2);
            f19 f19Var4 = this.f;
            if (f19Var4 != null) {
                f19Var4.setAnimatedEmojiDrawable(rnVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            yk9Var3.setVisibility(0);
            yk9Var.setVisibility(8);
        } else {
            yk9Var3.setVisibility(8);
            yk9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = yk9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = yk9Var.getLayoutParams();
        int M = cn.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = yk9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = yk9Var3.getLayoutParams();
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
            pl9 pl9Var = this.e;
            bl9 bl9Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (pl9Var == null || !pl9Var.a) ? bl9Var.L0 : bl9Var.M0);
        }
        rn rnVar = this.b.e;
        if (rnVar != null && (inVar = rnVar.k) != null) {
            if (this.H == 0) {
                inVar.q0(cn.M(6.0f), 0, 0, cn.M(6.0f));
            } else {
                inVar.p0(this.x ? cn.M(6.0f) : 0);
            }
        }
        pl9 pl9Var2 = this.e;
        if (pl9Var2 != null && pl9Var2.a && this.J != null && ml6.e(8200) && ml6.e(131072)) {
            RectF rectF = cn.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            vi9 x = this.a.getImageReceiver().x();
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
    public final void e(pl9 pl9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        yk9 yk9Var;
        jzb jzbVar;
        ?? r14;
        TLRPC.Document document;
        bl9 bl9Var = this.T;
        byte b = bl9Var.Q0;
        yk9 yk9Var2 = this.a;
        yk9 yk9Var3 = this.b;
        if (pl9Var != null && pl9Var.a) {
            yk9Var2.getImageReceiver().f0(new vi9(R.raw.star_reaction, cn.M(30.0f), cn.M(30.0f)));
            yk9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new pib(1, xwa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && pl9Var != null && pl9Var.f != null) {
            yk9Var2.getImageReceiver().f0(s24.g(pl9Var.f));
            yk9Var3.getImageReceiver().f0(s24.g(pl9Var.f));
            return;
        }
        pl9 pl9Var2 = this.e;
        if (pl9Var2.b) {
            cq7 w1 = cq7.w1(bl9Var.N);
            long j = this.e.g;
            if (w1.f5 != null) {
                for (int i = 0; i < w1.f5.documents.size(); i++) {
                    if (w1.f5.documents.get(i).id == j) {
                        document = w1.f5.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            yk9Var3.getImageReceiver().Y(tz5.b(document), "60_60_firstframe", null, null, this.r ? null : fw3.f(document, d7c.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (pl9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) i57.e0(bl9Var.N).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                jzb f = fw3.f(tL_availableReaction2.activate_animation, d7c.g6, 0.2f, null);
                if (!ml6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    yk9Var = yk9Var2;
                    boolean z = false;
                    jzbVar = f;
                    if (xwa.o() <= 0 || b == 4) {
                        yk9Var3.getImageReceiver().Y(tz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : jzbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        yk9Var.getImageReceiver().Y(tz5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, jzbVar, 0L, "tgs", pl9Var, 0);
                        yk9Var3.getImageReceiver().Y(tz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : jzbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    jzbVar = f;
                    yk9Var = yk9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    yk9Var2.getImageReceiver().Y(tz5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, jzbVar, 0L, "tgs", pl9Var, 0);
                    yk9Var3.getImageReceiver().Y(tz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : jzbVar, 0L, "tgs", this.e, 0);
                }
                if (yk9Var.getImageReceiver().x() != null) {
                    yk9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().Y(tz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, jzbVar, 0L, "tgs", pl9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                i57.e0(bl9Var.N);
                i57.p1(imageReceiver, tz5.b(tL_availableReaction.around_animation), ll9.a());
            }
            f19 f19Var = this.f;
            if (f19Var != null) {
                f19Var.setImageReceiver(yk9Var3.getImageReceiver());
            }
        }
    }

    public final void f(pl9 pl9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(pl9Var);
        this.x = contains;
        if (contains != z2) {
            yk9 yk9Var = this.b;
            yk9 yk9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = yk9Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                k93 k93Var = k93.h;
                duration.setInterpolator(k93Var).start();
                yk9Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(k93Var).start();
            } else {
                yk9Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                yk9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                yk9Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                yk9Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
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
        pl9 pl9Var = this.e;
        if (pl9Var != null) {
            String str = pl9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(uo6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        al9 al9Var;
        if (this.S) {
            bl9 bl9Var = this.T;
            if (bl9Var.U == null) {
                int action = motionEvent.getAction();
                wk9 wk9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = bl9Var.Q0) != 3 && b != 4 && b != 5 && ((al9Var = bl9Var.k0) == null || al9Var.z())) {
                        cn.h3(wk9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((bl9Var.p0 == null || bl9Var.r0 > 0.8f) && bl9Var.k0 != null)) {
                    bl9Var.v0 = true;
                    if (System.currentTimeMillis() - bl9Var.w0 > 300) {
                        bl9Var.w0 = System.currentTimeMillis();
                        bl9Var.k0.y(this, this.e, bl9Var.r0 > 0.8f, false);
                    }
                }
                if (!bl9Var.v0 && bl9Var.p0 != null) {
                    bl9Var.s0 = 0.0f;
                    float f = bl9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bl9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new qk9(bl9Var, f));
                    bl9Var.U.addListener(new kc8(bl9Var, b2));
                    bl9Var.U.setDuration(150L);
                    bl9Var.U.setInterpolator(k93.f);
                    bl9Var.U.start();
                }
                cn.r(wk9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
