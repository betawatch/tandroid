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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zl5 extends ViewGroup implements jn2, m28, zf4 {
    public static final Rect P = new Rect();
    public final kb5 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public wl5 M;
    public final t51 N;
    public final RectF O;
    public final bp0 a;
    public final bp0 b;
    public final kn2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final ch1 h;
    public final ImageReceiver n;
    public pn r;
    public kl9 s;
    public final y7b w;
    public xl5 x;
    public boolean y;

    public zl5(Context context) {
        super(context);
        c93 c93Var = c93.h;
        this.a = new bp0(0, this, c93Var, 320L, false);
        this.b = new bp0(1, this, c93Var, 320L, false);
        this.c = new kn2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        ch1 ch1Var = new ch1();
        this.h = ch1Var;
        this.H = new kb5(this, (byte) 12);
        this.N = new t51(this, (byte) 6);
        this.O = new RectF();
        y7b y7bVar = new y7b(context);
        this.w = y7bVar;
        y7bVar.setDisablePaddingsOffset(true);
        y7bVar.setTextSize(14.0f);
        y7bVar.setTextColor(-1);
        y7bVar.setLinkTextColor(-11683585);
        y7bVar.setHintTextColor(-1);
        addView(y7bVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.p0(an.M(11.0f));
        ch1Var.c.setStrokeWidth(an.M(1.0f));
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

    @Override // jn2
    public final boolean G(float f, float f2) {
        return a(f, f2) == 1;
    }

    @Override // jn2
    public final boolean I(View view, float f, float f2) {
        return false;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        ch1 ch1Var = this.h;
        ch1Var.a.setAlpha(round);
        ch1Var.c.setAlpha(round);
        invalidate();
    }

    @Override // jn2
    public final boolean Q() {
        return false;
    }

    public final int a(float f, float f2) {
        xl5 xl5Var = this.x;
        if (xl5Var == null) {
            return -1;
        }
        RectF rectF = xl5Var.e;
        RectF rectF2 = this.O;
        rectF2.set(rectF);
        rectF2.inset(-an.M(5.0f), -an.M(5.0f));
        if (rectF2.contains(f, f2)) {
            return 1;
        }
        return this.x.c.contains(f, f2) ? 0 : -1;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xl5 xl5Var = this.x;
        if (xl5Var != null) {
            canvas.drawPath(xl5Var.d, this.e);
            if (Build.VERSION.SDK_INT >= 29 && this.I != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f = 0.0f;
                while (view != this.K) {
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
                float f2 = this.J;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(this.I);
                canvas.restore();
            }
            Paint paint = this.f;
            if (paint.getAlpha() > 0) {
                canvas.drawPath(this.x.d, paint);
            }
            if (this.a.e > 0.0f) {
                RectF rectF = this.x.c;
                RectF rectF2 = this.O;
                rectF2.set(rectF);
                rectF2.inset(an.M(1.0f), an.M(1.0f));
                this.h.a(an.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            pn pnVar = this.r;
            if (pnVar != null) {
                pnVar.draw(canvas);
            }
        }
    }

    @Override // jn2
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.L;
    }

    public float getReactionCenterX() {
        xl5 xl5Var = this.x;
        if (xl5Var != null) {
            return xl5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        pn pnVar = this.r;
        if (pnVar != null) {
            pnVar.b(this);
        }
        q28.e().b(this, q28.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.H);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.n.J();
        pn pnVar = this.r;
        if (pnVar != null) {
            pnVar.o(this);
        }
        q28.e().n(this, q28.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xl5 xl5Var = this.x;
        if (xl5Var == null) {
            return;
        }
        int round = Math.round(xl5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        y7b y7bVar = this.w;
        y7bVar.layout(round, round2, y7bVar.getMeasuredWidth() + round, y7bVar.getMeasuredHeight() + round2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        xl5 xl5Var = this.x;
        if (xl5Var == null || this.y || xl5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            kl9 kl9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - an.M(44.0f), TLObject.FLAG_31);
            y7b y7bVar = this.w;
            y7bVar.measure(makeMeasureSpec, 0);
            float measuredWidth = y7bVar.getMeasuredWidth();
            int M = kl9Var == null ? an.M(44.0f) + ((int) Math.ceil(measuredWidth)) : ((int) Math.ceil(measuredWidth)) + an.M(70.0f);
            int d = cz6.d(8.0f, y7bVar.getMeasuredHeight(), an.M(28.0f));
            xl5 xl5Var2 = new xl5();
            xl5Var2.a = size;
            xl5Var2.b = d;
            RectF rectF = xl5Var2.c;
            rectF.set(0.0f, 0.0f, M, d);
            rectF.offset((size - M) / 2.0f, 0.0f);
            xl5Var2.d.addRoundRect(rectF, an.M(14.0f), an.M(14.0f), Path.Direction.CW);
            boolean z = y7bVar.getLayout().getParagraphDirection(0) == -1;
            float M2 = an.M(22.0f);
            float M3 = an.M(22.0f);
            RectF rectF2 = xl5Var2.e;
            rectF2.set(0.0f, 0.0f, M2, M3);
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-an.M(4.0f)) - rectF2.width(), an.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(an.M(4.0f), an.M(3.0f));
            }
            float M4 = an.M(28.0f);
            float M5 = an.M(28.0f);
            RectF rectF3 = xl5Var2.f;
            rectF3.set(0.0f, 0.0f, M4, M5);
            if (z) {
                rectF3.offset(rectF.left + an.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - an.M(33.0f), 0.0f);
            }
            rectF3.inset(an.M(1.0f), an.M(1.0f));
            float M6 = (rectF.top + an.M(19.0f)) - y7bVar.getLayout().getLineBaseline(0);
            PointF pointF = xl5Var2.g;
            pointF.set(0.0f, M6);
            if (z) {
                pointF.offset((rectF.right - an.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + an.M(32.0f), 0.0f);
            }
            this.x = xl5Var2;
            this.d.j0(rectF2);
            this.n.j0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = P;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + an.M(48.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    @Override // jn2
    public final void p(float f, float f2) {
        wl5 wl5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) != 1 || (wl5Var = this.M) == null || (groupCallMessage = this.L) == null) {
            return;
        }
        ((qj5) wl5Var).a(groupCallMessage);
    }

    @Override // jn2
    public final boolean q() {
        return true;
    }

    public void set(GroupCallMessage groupCallMessage) {
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        kb5 kb5Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(kb5Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(kb5Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject f2 = wp7.w1(aee.w0).f2(groupCallMessage.fromId);
        String l = cm3.l(f2);
        je0 je0Var = new je0((bqd) null);
        je0Var.o(f2);
        this.d.T(f2, je0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.c0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new wae(an.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        kl9 kl9Var = groupCallMessage.visibleReaction;
        y7b y7bVar = this.w;
        if (kl9Var == null) {
            CharSequence k0 = hh7.k0(groupCallMessage.message, false, true, y7bVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b2 = b(k0);
            if (b != b2) {
                spannableStringBuilder2.append(b2 ? (char) 8295 : (char) 8294);
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                spannableStringBuilder2.append((char) 8297);
            } else {
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
            }
            spannableStringBuilder2.append((CharSequence) "  ");
            spannableStringBuilder2.append(k0);
            spannableStringBuilder = spannableStringBuilder2;
        } else if (kl9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.c0(mz5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (kl9Var.g != 0) {
            pn pnVar = new pn(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = pnVar;
            pnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        y7bVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(wl5 wl5Var) {
        this.M = wl5Var;
    }

    @Override // jn2
    public final void u() {
    }

    @Override // jn2
    public final void w() {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }

    @Override // jn2
    public final void g(float f, float f2) {
    }

    @Override // jn2
    public final void K(View view, float f, float f2) {
    }

    @Override // jn2
    public final void c(View view, float f, float f2) {
    }

    @Override // jn2
    public final void h(View view, float f, float f2) {
    }
}
