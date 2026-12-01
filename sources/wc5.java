// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wc5 extends ViewGroup implements ek2, jr7, z94 {
    public static final Rect M = new Rect();
    public final kc5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public tc5 J;
    public final m31 K;
    public final RectF L;
    public final qm0 a;
    public final qm0 b;
    public final fk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final te1 h;
    public final ImageReceiver n;
    public vl r;
    public m99 s;
    public final rua w;
    public uc5 x;
    public boolean y;

    public wc5(Context context) {
        super(context);
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 320L, false);
        this.b = new qm0(1, this, q53Var, 320L, false);
        this.c = new fk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        te1 te1Var = new te1();
        this.h = te1Var;
        this.E = new kc5(this, (byte) 1);
        this.K = new m31(this, (byte) 5);
        this.L = new RectF();
        rua ruaVar = new rua(context);
        this.w = ruaVar;
        ruaVar.setDisablePaddingsOffset(true);
        ruaVar.setTextSize(14.0f);
        ruaVar.setTextColor(-1);
        ruaVar.setLinkTextColor(-11683585);
        ruaVar.setHintTextColor(-1);
        addView(ruaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(gl.M(11.0f));
        te1Var.c.setStrokeWidth(gl.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int codePointAt = Character.codePointAt(charSequence, i);
            i += Character.charCount(codePointAt);
            byte directionality = Character.getDirectionality(codePointAt);
            if (directionality == 0) {
                break;
            }
            if (directionality == 1 || directionality == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // ek2
    public final void I(float f, float f2) {
        tc5 tc5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) != 1 || (tc5Var = this.J) == null || (groupCallMessage = this.I) == null) {
            return;
        }
        ((na5) tc5Var).a(groupCallMessage);
    }

    public final int a(float f, float f2) {
        uc5 uc5Var = this.x;
        if (uc5Var == null) {
            return -1;
        }
        RectF rectF = uc5Var.e;
        RectF rectF2 = this.L;
        rectF2.set(rectF);
        rectF2.inset(-gl.M(5.0f), -gl.M(5.0f));
        if (rectF2.contains(f, f2)) {
            return 1;
        }
        return this.x.c.contains(f, f2) ? 0 : -1;
    }

    @Override // ek2
    public final boolean a1(float f, float f2) {
        return a(f, f2) == 1;
    }

    @Override // ek2
    public final boolean b2() {
        return false;
    }

    @Override // ek2
    public final boolean c1(View view, float f, float f2) {
        return false;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uc5 uc5Var = this.x;
        if (uc5Var != null) {
            canvas.drawPath(uc5Var.d, this.e);
            if (Build.VERSION.SDK_INT >= 29 && this.F != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f = 0.0f;
                while (view != this.H) {
                    f += view.getY();
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        return;
                    } else {
                        view = (View) parent;
                    }
                }
                canvas.save();
                canvas.clipPath(this.x.d);
                canvas.translate(0.0f, -f);
                float f2 = this.G;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(this.F);
                canvas.restore();
            }
            Paint paint = this.f;
            if (paint.getAlpha() > 0) {
                canvas.drawPath(this.x.d, paint);
            }
            if (this.a.e > 0.0f) {
                RectF rectF = this.x.c;
                RectF rectF2 = this.L;
                rectF2.set(rectF);
                rectF2.inset(gl.M(1.0f), gl.M(1.0f));
                this.h.a(gl.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            vl vlVar = this.r;
            if (vlVar != null) {
                vlVar.draw(canvas);
            }
        }
    }

    @Override // ek2
    public final boolean f0() {
        return true;
    }

    @Override // ek2
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.I;
    }

    public float getReactionCenterX() {
        uc5 uc5Var = this.x;
        if (uc5Var != null) {
            return uc5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        vl vlVar = this.r;
        if (vlVar != null) {
            vlVar.b(this);
        }
        nr7.e().b(this, nr7.l4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.E);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.n.K();
        vl vlVar = this.r;
        if (vlVar != null) {
            vlVar.o(this);
        }
        nr7.e().n(this, nr7.l4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        uc5 uc5Var = this.x;
        if (uc5Var == null) {
            return;
        }
        int round = Math.round(uc5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        rua ruaVar = this.w;
        ruaVar.layout(round, round2, ruaVar.getMeasuredWidth() + round, ruaVar.getMeasuredHeight() + round2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        uc5 uc5Var = this.x;
        if (uc5Var == null || this.y || uc5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            m99 m99Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - gl.M(44.0f), TLObject.FLAG_31);
            rua ruaVar = this.w;
            ruaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = ruaVar.getMeasuredWidth();
            int M2 = m99Var == null ? gl.M(44.0f) + ((int) Math.ceil(measuredWidth)) : ((int) Math.ceil(measuredWidth)) + gl.M(70.0f);
            int e = sw6.e(8.0f, ruaVar.getMeasuredHeight(), gl.M(28.0f));
            uc5 uc5Var2 = new uc5();
            uc5Var2.a = size;
            uc5Var2.b = e;
            RectF rectF = uc5Var2.c;
            rectF.set(0.0f, 0.0f, M2, e);
            rectF.offset((size - M2) / 2.0f, 0.0f);
            uc5Var2.d.addRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), Path.Direction.CW);
            boolean z = ruaVar.getLayout().getParagraphDirection(0) == -1;
            float M3 = gl.M(22.0f);
            float M4 = gl.M(22.0f);
            RectF rectF2 = uc5Var2.e;
            rectF2.set(0.0f, 0.0f, M3, M4);
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-gl.M(4.0f)) - rectF2.width(), gl.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(gl.M(4.0f), gl.M(3.0f));
            }
            float M5 = gl.M(28.0f);
            float M6 = gl.M(28.0f);
            RectF rectF3 = uc5Var2.f;
            rectF3.set(0.0f, 0.0f, M5, M6);
            if (z) {
                rectF3.offset(rectF.left + gl.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - gl.M(33.0f), 0.0f);
            }
            rectF3.inset(gl.M(1.0f), gl.M(1.0f));
            float M7 = (rectF.top + gl.M(19.0f)) - ruaVar.getLayout().getLineBaseline(0);
            PointF pointF = uc5Var2.g;
            pointF.set(0.0f, M7);
            if (z) {
                pointF.offset((rectF.right - gl.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + gl.M(32.0f), 0.0f);
            }
            this.x = uc5Var2;
            this.d.k0(rectF2);
            this.n.k0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = M;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + gl.M(48.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    public void set(GroupCallMessage groupCallMessage) {
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        kc5 kc5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(kc5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(kc5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject b2 = fg7.s1(bgc.t0).b2(groupCallMessage.fromId);
        String l = bh3.l(b2);
        bc0 bc0Var = new bc0((ysb) null);
        bc0Var.o(b2);
        this.d.U(b2, bc0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new cdc(gl.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        m99 m99Var = groupCallMessage.visibleReaction;
        rua ruaVar = this.w;
        if (m99Var == null) {
            CharSequence j0 = a87.j0(groupCallMessage.message, false, true, ruaVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b3 = b(j0);
            if (b != b3) {
                spannableStringBuilder2.append(b3 ? (char) 8295 : (char) 8294);
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                spannableStringBuilder2.append((char) 8297);
            } else {
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
            }
            spannableStringBuilder2.append((CharSequence) "  ");
            spannableStringBuilder2.append(j0);
            spannableStringBuilder = spannableStringBuilder2;
        } else if (m99Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ov6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(jq5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (m99Var.g != 0) {
            vl vlVar = new vl(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = vlVar;
            vlVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        ruaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(tc5 tc5Var) {
        this.J = tc5Var;
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        te1 te1Var = this.h;
        te1Var.a.setAlpha(round);
        te1Var.c.setAlpha(round);
        invalidate();
    }

    @Override // ek2
    public final void q0() {
    }

    @Override // ek2
    public final void y0() {
    }

    @Override // z94
    public final void D(float f, int i) {
    }

    @Override // ek2
    public final void j(float f, float f2) {
    }

    @Override // ek2
    public final void G1(View view, float f, float f2) {
    }

    @Override // ek2
    public final void i(View view, float f, float f2) {
    }

    @Override // ek2
    public final void r(View view, float f, float f2) {
    }
}
