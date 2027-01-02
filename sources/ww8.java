// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ww8 extends ah0 implements fq7, xue {
    public tre A0;
    public Paint B0;
    public final u51 C0;
    public final RectF D0;
    public final cg2 E0;
    public boolean F0;
    public xjf G0;
    public jlb H;
    public qjf H0;
    public eub I;
    public boolean I0;
    public tu2 J;
    public TextPaint J0;
    public long K;
    public TextPaint K0;
    public String L;
    public boolean L0;
    public int M;
    public final u51 M0;
    public TLRPC.FileLocation N;
    public final Paint N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public tre P0;
    public final int Q;
    public boolean Q0;
    public int R;
    public boolean R0;
    public int S;
    public jn8 S0;
    public StaticLayout T;
    public Drawable T0;
    public boolean U;
    public int U0;
    public int V;
    public int W;
    public int a0;
    public vb1 b0;
    public StaticLayout c0;
    public int d0;
    public boolean e;
    public int e0;
    public ra8 f;
    public int f0;
    public boolean g0;
    public CharSequence h;
    public int h0;
    public final int i0;
    public int j0;
    public int k0;
    public StaticLayout l0;
    public boolean[] m0;
    public final ImageReceiver n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public final un q0;
    public final md0 r;
    public boolean r0;
    public CharSequence s;
    public long s0;
    public boolean t0;
    public int u0;
    public StaticLayout v0;
    public final ave w;
    public final cn w0;
    public bwc x;
    public final cn x0;
    public w8d y;
    public final a4b y0;
    public final RectF z0;

    public ww8(Context context, ave aveVar) {
        super(context);
        this.Q = yhf.w0;
        this.i0 = pm.M(19.0f);
        this.q0 = new un(this, 0L, 350L, q33.h);
        this.y0 = new a4b(null, false);
        this.z0 = new RectF();
        this.C0 = new u51(this);
        this.D0 = new RectF();
        this.L0 = true;
        this.M0 = new u51(this);
        this.N0 = new Paint(1);
        this.O0 = new RectF();
        this.U0 = fwe.b;
        this.w = aveVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        imageReceiver.o0(pm.M(23.0f));
        this.r = new md0((ave) null);
        cg2 cg2Var = new cg2(21, aveVar, context);
        this.E0 = cg2Var;
        cg2Var.b(-1, eve.X5, eve.e7);
        cg2Var.setDrawUnchecked(false);
        cg2Var.setDrawBackgroundAsArc(3);
        addView(cg2Var);
        cn cnVar = new cn(pm.M(20.0f), this);
        this.w0 = cnVar;
        cnVar.setCallback(this);
        cn cnVar2 = new cn(pm.M(20.0f), this);
        this.x0 = cnVar2;
        cnVar2.setCallback(this);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.t9));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.T8));
        hashSet.add(Integer.valueOf(eve.R8));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.j6));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            invalidate();
            return;
        }
        if (i == jq7.o3) {
            w8d w8dVar = this.y;
            jrc jrcVar = null;
            jrcVar = null;
            jrcVar = null;
            jrcVar = null;
            int i3 = this.Q;
            if (w8dVar == null) {
                jlb jlbVar = this.H;
                if (jlbVar == null) {
                    tu2 tu2Var = this.J;
                    if (tu2Var == null) {
                        return;
                    }
                    if (this.p0 && tu2Var.m != null) {
                        jrcVar = rd7.w1(i3).R2(this.J.m.id);
                    }
                } else if (jlbVar.send_paid_messages_stars != 0) {
                    lrc lrcVar = new lrc();
                    lrcVar.stars_amount = jlbVar.send_paid_messages_stars;
                    jrcVar = lrcVar;
                }
            } else if (this.p0) {
                jrcVar = rd7.w1(i3).R2(this.y.id);
            }
            boolean z = jrcVar instanceof mrc;
            if (this.r0 == z && this.s0 == pth.j(jrcVar)) {
                return;
            }
            this.r0 = z;
            this.s0 = pth.j(jrcVar);
            invalidate();
        }
    }

    public jlb getChat() {
        return this.H;
    }

    public long getDialogId() {
        return this.K;
    }

    public w8d getUser() {
        return this.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n.H();
        jq7.e().b(this, jq7.r4);
        if (this.p0) {
            jq7.e().b(this, jq7.o3);
        }
        this.x0.a();
        this.w0.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.J();
        jq7.e().n(this, jq7.r4);
        if (this.p0) {
            jq7.e().n(this, jq7.o3);
        }
        this.x0.b();
        this.w0.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        jn8 jn8Var;
        int ceil;
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        boolean z = this.P;
        ave aveVar = this.w;
        if (z) {
            Paint c = (!this.I0 || aveVar == null) ? null : aveVar.c("paintDivider");
            if (c == null) {
                c = eve.h0;
            }
            Paint paint = c;
            if (md6.a0) {
                canvas2 = canvas;
                canvas2.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(pm.C), getMeasuredHeight() - 1, paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(pm.M(pm.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
            }
        } else {
            canvas2 = canvas;
        }
        if (this.U) {
            ah0.q(this.V, this.W, eve.X0);
            eve.X0.draw(canvas2);
        }
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            boolean z2 = md6.a0;
            cn cnVar = this.w0;
            if (z2) {
                ceil = (int) (staticLayout.getLineRight(0) + this.R + pm.M(6.0f));
            } else if (staticLayout.getLineLeft(0) == 0.0f) {
                ceil = (this.R - pm.M(3.0f)) - cnVar.s;
            } else {
                f = 6.0f;
                ceil = (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(3.0f)) - cnVar.s);
                ah0.r(cnVar, ceil, ((this.T.getHeight() - cnVar.s) / 2.0f) + this.S);
                cnVar.draw(canvas2);
                canvas2.save();
                canvas2.translate(this.R, this.S);
                this.T.draw(canvas2);
                canvas2.restore();
                boolean z3 = md6.a0;
                cn cnVar2 = this.x0;
                ah0.r(cnVar2, !z3 ? this.T.getLineLeft(0) == 0.0f ? (this.R - pm.M(3.0f)) - cnVar2.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(3.0f)) - cnVar2.s) : (int) (this.T.getLineRight(0) + this.R + pm.M(f)), ((this.T.getHeight() - cnVar2.s) / 2.0f) + this.S);
                cnVar2.draw(canvas2);
                if (this.o0) {
                    tt9 tt9Var = eve.f1;
                    int M = md6.a0 ? this.T.getLineLeft(0) == 0.0f ? (this.R - pm.M(f)) - tt9Var.getIntrinsicWidth() : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(f)) - tt9Var.getIntrinsicWidth()) : (int) (this.T.getLineRight(0) + this.R + pm.M(f));
                    float f6 = this.S;
                    int height = this.T.getHeight();
                    tt9Var.getClass();
                    ah0.r(tt9Var, M, ((height - pm.M(16.0f)) / 2.0f) + f6);
                    tt9Var.draw(canvas2);
                }
            }
            f = 6.0f;
            ah0.r(cnVar, ceil, ((this.T.getHeight() - cnVar.s) / 2.0f) + this.S);
            cnVar.draw(canvas2);
            canvas2.save();
            canvas2.translate(this.R, this.S);
            this.T.draw(canvas2);
            canvas2.restore();
            boolean z32 = md6.a0;
            cn cnVar22 = this.x0;
            ah0.r(cnVar22, !z32 ? this.T.getLineLeft(0) == 0.0f ? (this.R - pm.M(3.0f)) - cnVar22.s : (int) ((((this.R + this.a0) - Math.ceil(this.T.getLineWidth(0))) - pm.M(3.0f)) - cnVar22.s) : (int) (this.T.getLineRight(0) + this.R + pm.M(f)), ((this.T.getHeight() - cnVar22.s) / 2.0f) + this.S);
            cnVar22.draw(canvas2);
            if (this.o0) {
            }
        } else {
            f = 6.0f;
        }
        if (this.x == null || this.A0 == null || this.B0 == null) {
            f2 = 16.0f;
            f3 = 2.0f;
        } else {
            int u0 = eve.u0(eve.xi, aveVar);
            this.B0.setColor(eve.q1(0.1f, u0));
            int M2 = pm.M(12.66f) + ((int) this.A0.j());
            int M3 = pm.M(17.33f);
            float M4 = md6.a0 ? pm.M(12.0f) : tm6.B(12.0f, getWidth(), M2);
            int i = this.S;
            f2 = 16.0f;
            f3 = 2.0f;
            RectF rectF = this.z0;
            rectF.set(M4, i, r6 + M2, i + M3);
            rectF.inset(-pm.M(f), -pm.M(f));
            canvas2.save();
            float a = this.C0.a(0.1f);
            canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas2.translate(M4, this.S);
            RectF rectF2 = pm.P;
            float f7 = M3;
            rectF2.set(0.0f, 0.0f, M2, f7);
            float f8 = f7 / 2.0f;
            canvas2.drawRoundRect(rectF2, f8, f8, this.B0);
            this.A0.c(pm.M(6.33f), f8, 1.0f, u0, canvas);
            canvas2 = canvas;
            canvas2.restore();
        }
        if (this.v0 != null) {
            canvas2.save();
            canvas2.translate(this.u0 + this.e0, pm.M(this.Q0 ? 35.0f : 33.0f) + this.f0);
            this.v0.draw(canvas2);
            canvas2.restore();
        }
        StaticLayout staticLayout2 = this.l0;
        int i2 = this.i0;
        if (staticLayout2 != null) {
            int M5 = this.j0 - pm.M(5.5f);
            float M6 = pm.M(11.0f) + M5 + this.k0;
            float M7 = pm.M(23.0f) + i2;
            RectF rectF3 = this.D0;
            rectF3.set(M5, i2, M6, M7);
            float f9 = pm.p * 11.5f;
            f4 = 23.0f;
            f5 = 4.0f;
            canvas2.drawRoundRect(rectF3, f9, f9, rd7.w1(this.Q).t2(this.K, 0L, null) ? eve.v0 : eve.t0);
            canvas2.save();
            canvas2.translate(this.j0, pm.M(4.0f) + i2);
            this.l0.draw(canvas2);
            canvas2.restore();
        } else {
            f4 = 23.0f;
            f5 = 4.0f;
        }
        if (this.c0 != null) {
            vb1 vb1Var = this.b0;
            int v0 = eve.v0(null, eve.O8, false);
            int v02 = eve.v0(null, eve.Q8, false);
            vb1Var.g.setColor(v0);
            km9 km9Var = vb1Var.e;
            if (km9Var != null) {
                eve.G1(km9Var, v02, true);
            }
            RectF rectF4 = pm.P;
            rectF4.set(this.d0, i2, this.c0.getWidth() + r4, pm.M(f4) + i2);
            rectF4.inset(-pm.M(f2), -pm.M(f5));
            vb1 vb1Var2 = this.b0;
            vb1Var2.i = false;
            vb1Var2.c = 0;
            vb1Var2.a(rectF4);
            vb1 vb1Var3 = this.b0;
            vb1Var3.n = true;
            vb1Var3.c(canvas2, vb1Var3.g);
            km9 km9Var2 = vb1Var3.e;
            if (km9Var2 != null) {
                km9Var2.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate(this.d0, pm.M(f5) + i2);
            this.c0.draw(canvas2);
            canvas2.restore();
        }
        boolean z4 = this.e;
        ImageReceiver imageReceiver = this.n;
        if (!z4) {
            jlb jlbVar = this.H;
            a4b a4bVar = this.y0;
            if (jlbVar == null || !jlbVar.monoforum) {
                w8d w8dVar = this.y;
                if (w8dVar != null) {
                    c4b.h(w8dVar.id, canvas2, imageReceiver, a4bVar);
                } else if (jlbVar != null) {
                    if (lc2.Y(jlbVar)) {
                        Drawable drawable = eve.P0;
                        RectF rectF5 = a4bVar.F;
                        RectF rectF6 = a4bVar.F;
                        sr3.a(canvas2, drawable, rectF5.centerX(), rectF6.centerY(), rectF6.width());
                    }
                    c4b.h(-this.H.id, canvas2, imageReceiver, a4bVar);
                } else {
                    imageReceiver.i0(a4bVar.F);
                    imageReceiver.g(canvas2);
                }
            } else {
                ra8 ra8Var = this.f;
                if (ra8Var == null) {
                    ra8Var = new ra8();
                    this.f = ra8Var;
                }
                RectF rectF7 = a4bVar.F;
                RectF rectF8 = a4bVar.F;
                ra8Var.a((int) rectF7.centerX(), (int) rectF8.centerY(), (int) (rectF8.width() / f3));
                canvas2.save();
                canvas2.clipPath(this.f);
                imageReceiver.i0(rectF8);
                imageReceiver.g(canvas2);
                canvas2.restore();
            }
        }
        float e = this.q0.e(this.r0);
        if (e > 0.0f) {
            float r = imageReceiver.r() + pm.M(14.0f);
            float q = imageReceiver.q() + pm.M(f2);
            canvas2.save();
            eve.q0.setColor(eve.u0(eve.X5, aveVar));
            canvas2.drawCircle(q, r, pm.M(11.33f) * e, eve.q0);
            jn8 jn8Var2 = this.S0;
            if (jn8Var2 == null) {
                jn8Var = new jn8(eve.uk, eve.vk, -1, -1, this.w);
                this.S0 = jn8Var;
            } else {
                jn8Var = jn8Var2;
            }
            jn8Var.d((int) (q - pm.M(10.0f)), 0.0f, (int) (r - pm.M(10.0f)), (int) (pm.M(10.0f) + q), 0.0f, (int) (pm.M(10.0f) + r));
            canvas2.drawCircle(q, r, pm.M(10.0f) * e, this.S0.f);
            if (this.T0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.T0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.T0.setBounds((int) (q - (((r6.getIntrinsicWidth() / f3) * 0.875f) * e)), (int) (r - (((this.T0.getIntrinsicHeight() / f3) * 0.875f) * e)), (int) (((this.T0.getIntrinsicWidth() / f3) * 0.875f * e) + q), (int) (((this.T0.getIntrinsicHeight() / f3) * 0.875f * e) + r));
            this.T0.setAlpha((int) (e * 255.0f));
            this.T0.draw(canvas2);
            canvas2.restore();
        }
        if (!this.t0 || this.P0 == null) {
            return;
        }
        float M8 = pm.M(28.0f) + this.P0.c;
        float M9 = md6.a0 ? pm.M(15.0f) : (getWidth() - M8) - pm.M(15.0f);
        float M10 = pm.M(28.0f);
        int v03 = eve.v0(null, eve.xi, false);
        Paint paint2 = this.N0;
        paint2.setColor(v03);
        float height2 = (getHeight() + M10) / f3;
        RectF rectF9 = this.O0;
        rectF9.set(M9, (getHeight() - M10) / f3, M8 + M9, height2);
        canvas2.save();
        float a2 = this.M0.a(0.06f);
        canvas2.scale(a2, a2, rectF9.centerX(), rectF9.centerY());
        canvas2.drawRoundRect(rectF9, rectF9.height() / f3, rectF9.height() / f3, paint2);
        this.P0.c(M9 + pm.M(14.0f), getHeight() / f3, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        StaticLayout staticLayout = this.T;
        if (staticLayout != null) {
            sb.append(staticLayout.getText());
        }
        if (this.n0) {
            sb.append(", ");
            sb.append(md6.M0(2131754734, null));
            sb.append("\n");
        }
        if (this.v0 != null) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.v0.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
        cg2 cg2Var = this.E0;
        if (cg2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(cg2Var.a.q);
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.y == null && this.H == null && this.I == null && this.J == null) {
            return;
        }
        cg2 cg2Var = this.E0;
        if (cg2Var != null) {
            int M = md6.a0 ? (i3 - i) - pm.M(42.0f) : pm.M(42.0f);
            int M2 = pm.M(36.0f);
            cg2Var.layout(M, M2, cg2Var.getMeasuredWidth() + M, cg2Var.getMeasuredHeight() + M2);
        }
        if (z) {
            t();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        cg2 cg2Var = this.E0;
        if (cg2Var != null) {
            cg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.Q0 ? pm.M(56.0f) : pm.M(60.0f) + (this.P ? 1 : 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        if (r6.i == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x009f, code lost:
    
        if (r6.i == false) goto L51;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vb1 vb1Var;
        if (this.t0 && this.G0 != null && this.y != null) {
            boolean contains = this.O0.contains(motionEvent.getX(), motionEvent.getY());
            int action = motionEvent.getAction();
            u51 u51Var = this.M0;
            if (action == 0 || motionEvent.getAction() == 2) {
                u51Var.c(contains);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (u51Var.i) {
                        this.G0.a(this.y);
                    }
                    u51Var.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    u51Var.c(false);
                    return true;
                }
            }
            if (!contains) {
            }
            return true;
        }
        if (this.x != null && this.H0 != null) {
            boolean contains2 = this.z0.contains(motionEvent.getX(), motionEvent.getY());
            int action2 = motionEvent.getAction();
            u51 u51Var2 = this.C0;
            if (action2 == 0 || motionEvent.getAction() == 2) {
                u51Var2.c(contains2);
            } else {
                if (motionEvent.getAction() == 1) {
                    if (u51Var2.i) {
                        this.H0.a(this, this.x);
                    }
                    u51Var2.c(false);
                    return true;
                }
                if (motionEvent.getAction() == 3) {
                    u51Var2.c(false);
                    return true;
                }
            }
            if (!contains2) {
            }
            return true;
        }
        if (((this.y == null && this.H == null) || !this.y0.a(this, motionEvent)) && ((vb1Var = this.b0) == null || !vb1Var.b(motionEvent))) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public void setAd(bwc bwcVar) {
        this.x = bwcVar;
    }

    public void setAllowEmojiStatus(boolean z) {
        this.L0 = z;
    }

    public void setOnSponsoredOptionsClick(qjf qjfVar) {
        this.H0 = qjfVar;
    }

    public void setOpenBotButton(boolean z) {
        int i;
        int i2;
        if (this.t0 == z) {
            return;
        }
        tre treVar = this.P0;
        if (treVar == null) {
            treVar = new tre(md6.M0(2131752966, null), 14.0f, pm.o());
            this.P0 = treVar;
        }
        if (z) {
            i = pm.M(30.0f) + ((int) treVar.c);
        } else {
            i = 0;
        }
        if (md6.a0) {
            i2 = i;
            i = 0;
        } else {
            i2 = 0;
        }
        setPadding(i2, 0, i, 0);
        this.t0 = z;
        this.M0.c(false);
    }

    public void setRectangularAvatar(boolean z) {
        this.R0 = z;
    }

    public void setSubLabel(CharSequence charSequence) {
        this.s = charSequence;
        w(0);
    }

    public final void t() {
        jlb O0;
        TextPaint textPaint;
        int measuredWidth;
        CharSequence charSequence;
        x9d x9dVar;
        int i;
        int M;
        this.U = false;
        this.n0 = false;
        this.o0 = false;
        eub eubVar = this.I;
        int i2 = this.Q;
        if (eubVar != null) {
            this.U = true;
            this.K = pth.E(eubVar.id);
            if (md6.a0) {
                this.V = (getMeasuredWidth() - pm.M(pm.C + 2)) - eve.X0.getIntrinsicWidth();
                this.R = pm.M(11.0f);
            } else {
                this.V = pm.M(pm.C);
                this.R = eve.X0.getIntrinsicWidth() + pm.M(r2 + 4);
            }
            this.W = pm.M(22.0f);
            x(false, null, null, false);
        } else {
            jlb jlbVar = this.H;
            if (jlbVar != null) {
                this.K = -jlbVar.id;
                this.n0 = jlbVar.verified;
                if (jlbVar.monoforum && (O0 = rd7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id))) != null) {
                    this.n0 = O0.verified;
                }
                if (md6.a0) {
                    this.R = pm.M(11.0f);
                } else {
                    this.R = pm.M(pm.C);
                }
                x(this.n0, null, this.H, false);
            } else {
                w8d w8dVar = this.y;
                if (w8dVar != null) {
                    this.K = w8dVar.id;
                    if (md6.a0) {
                        this.R = pm.M(11.0f);
                    } else {
                        this.R = pm.M(pm.C);
                    }
                    this.W = pm.M(21.0f);
                    w8d w8dVar2 = this.y;
                    boolean z = w8dVar2 != null && this.I == null && !this.O && rd7.w1(i2).v2(w8dVar2.id);
                    this.o0 = z;
                    this.n0 = !z && this.y.verified;
                    if (!z && !this.O) {
                        rd7.w1(i2);
                    }
                    x(this.n0, this.y, null, false);
                    if (this.o0) {
                        eve.f1.a();
                    }
                } else if (this.J != null) {
                    this.K = 0L;
                    if (md6.a0) {
                        this.R = pm.M(11.0f);
                    } else {
                        this.R = pm.M(pm.C);
                    }
                    if (this.b0 == null) {
                        vb1 vb1Var = new vb1(this);
                        this.b0 = vb1Var;
                        vb1Var.h = new xs8(this, (byte) 6);
                    }
                }
            }
        }
        if (md6.a0) {
            this.u0 = pm.M(11.0f);
        } else {
            this.u0 = pm.M(pm.C);
        }
        if (this.x != null) {
            if (this.A0 == null) {
                SpannableStringBuilder append = new SpannableStringBuilder(md6.M0(2131745364, null)).append((CharSequence) " i");
                jm2 jm2Var = new jm2(R.drawable.ic_ab_other, 0);
                jm2Var.L = 0.55f;
                jm2Var.M = 0.55f;
                jm2Var.K = 0.7f;
                jm2Var.r = -pm.M(2.0f);
                jm2Var.s = 0.0f;
                append.setSpan(jm2Var, append.length() - 1, append.length(), 33);
                this.A0 = new tre(append, 12.0f, null);
            }
            if (this.B0 == null) {
                this.B0 = new Paint(1);
            }
        }
        CharSequence charSequence2 = this.h;
        CharSequence charSequence3 = charSequence2;
        if (charSequence2 == null) {
            charSequence3 = null;
        }
        jlb jlbVar2 = this.H;
        ave aveVar = this.w;
        CharSequence charSequence4 = charSequence3;
        if (jlbVar2 != null) {
            charSequence4 = charSequence3;
            if (jlbVar2.monoforum) {
                jlb O02 = rd7.w1(i2).O0(Long.valueOf(this.H.linked_monoforum_id));
                charSequence4 = charSequence3;
                if (O02 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.V(O02.title));
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) md6.M0(2131747948, null));
                    spannableStringBuilder.setSpan(new eg4(md6.M0(2131747948, null), eve.s6, aveVar), length, spannableStringBuilder.length(), 33);
                    charSequence4 = spannableStringBuilder;
                } else if (charSequence3 == null) {
                    charSequence4 = pm.G2(pm.E2(this.H.title));
                }
            } else if (charSequence3 == null) {
                charSequence4 = pm.G2(pm.E2(jlbVar2.title));
            }
        } else if (charSequence3 == null) {
            w8d w8dVar3 = this.y;
            charSequence4 = charSequence3;
            if (w8dVar3 != null) {
                charSequence4 = pm.G2(pm.E2(hif.r(w8dVar3)));
            }
        }
        CharSequence O2 = pm.O2(charSequence4);
        if (TextUtils.isEmpty(O2)) {
            w8d w8dVar4 = this.y;
            O2 = (w8dVar4 == null || TextUtils.isEmpty(w8dVar4.phone)) ? md6.M0(2131748970, null) : dja.l(new StringBuilder("+"), this.y.phone, x98.g());
        }
        if (this.I0) {
            if (this.J0 == null) {
                TextPaint textPaint2 = new TextPaint(1);
                this.J0 = textPaint2;
                textPaint2.setTypeface(pm.o());
            }
            this.J0.setTextSize(pm.M(this.Q0 ? 15.0f : 16.0f));
            eub eubVar2 = this.I;
            TextPaint textPaint3 = this.J0;
            if (eubVar2 != null) {
                textPaint3.setColor(eve.u0(eve.T8, aveVar));
            } else {
                textPaint3.setColor(eve.u0(eve.R8, aveVar));
            }
            textPaint = this.J0;
        } else {
            textPaint = this.I != null ? eve.B0 : eve.A0;
        }
        TextPaint textPaint4 = textPaint;
        if (md6.a0) {
            measuredWidth = (getMeasuredWidth() - this.R) - pm.M(pm.C);
            this.a0 = measuredWidth;
        } else {
            measuredWidth = (getMeasuredWidth() - this.R) - pm.M(14.0f);
            this.a0 = measuredWidth;
        }
        int i3 = measuredWidth;
        if (this.U) {
            i3 -= eve.X0.getIntrinsicWidth() + pm.M(6.0f);
            this.a0 = i3;
        }
        if (this.x != null) {
            int M2 = pm.M(20.66f) + ((int) this.A0.c);
            i3 = this.a0 - M2;
            this.a0 = i3;
            if (md6.a0) {
                this.R += M2;
            }
        }
        if (this.J != null) {
            int measureText = (int) (eve.I0.measureText(md6.M0(2131748816, null)) + 1.0f);
            this.c0 = new StaticLayout(md6.M0(2131748816, null), eve.I0, measureText, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            if (md6.a0) {
                this.d0 = pm.M(16.0f) + pm.M(19.0f);
                this.R += measureText;
                this.u0 += measureText;
            } else {
                this.d0 = ((getMeasuredWidth() - measureText) - pm.M(19.0f)) - pm.M(16.0f);
            }
            i3 = qm8.C(32.0f, measureText, this.a0);
            this.a0 = i3;
        }
        this.a0 = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingRight = measuredWidth - (getPaddingRight() + getPaddingLeft());
        if (this.g0) {
            int X0 = rd7.w1(i2).X0((krb) rd7.w1(i2).W.f(this.K));
            if (X0 != 0) {
                this.h0 = X0;
                Locale locale = Locale.US;
                String valueOf = String.valueOf(X0);
                this.k0 = Math.max(pm.M(12.0f), (int) Math.ceil(eve.I0.measureText(valueOf)));
                this.l0 = new StaticLayout(valueOf, eve.I0, this.k0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
                int M3 = pm.M(18.0f) + this.k0;
                this.a0 -= M3;
                paddingRight -= M3;
                if (md6.a0) {
                    this.j0 = pm.M(19.0f);
                    this.R += M3;
                    this.u0 += M3;
                } else {
                    this.j0 = (getMeasuredWidth() - this.k0) - pm.M(19.0f);
                }
            } else {
                this.h0 = 0;
                this.l0 = null;
            }
        } else {
            this.h0 = 0;
            this.l0 = null;
        }
        int i4 = paddingRight;
        cn cnVar = this.w0;
        boolean d = cnVar.d();
        int i5 = cnVar.s;
        if (!d) {
            if (md6.a0) {
                this.a0 -= i5;
            } else {
                this.R += i5;
            }
        }
        cn cnVar2 = this.x0;
        if (!cnVar2.d() && !md6.a0) {
            this.a0 -= cnVar2.s;
        }
        if (this.o0) {
            int intrinsicWidth = eve.f1.getIntrinsicWidth() + pm.M(6.0f);
            this.a0 -= intrinsicWidth;
            if (md6.a0) {
                this.R += intrinsicWidth;
            }
        }
        int i6 = this.a0;
        if (i6 < 0) {
            this.a0 = 0;
            i6 = 0;
        }
        float M4 = i6 - pm.M(12.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        CharSequence ellipsize = TextUtils.ellipsize(O2, textPaint4, M4, truncateAt);
        if (ellipsize != null) {
            ellipsize = lw3.m(ellipsize, textPaint4.getFontMetricsInt(), false, null, 0);
        }
        CharSequence charSequence5 = ellipsize;
        int i7 = this.a0;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.T = new StaticLayout(charSequence5, textPaint4, i7, alignment, 1.0f, 0.0f, false);
        TextPaint textPaint5 = eve.N0;
        jlb jlbVar3 = this.H;
        if (jlbVar3 == null || this.s != null) {
            charSequence = this.s;
            if (charSequence == null) {
                w8d w8dVar5 = this.y;
                if (w8dVar5 == null) {
                    charSequence = null;
                } else if (rd7.O2(w8dVar5)) {
                    charSequence = md6.M0(2131743676, null);
                } else {
                    w8d w8dVar6 = this.y;
                    if (w8dVar6.bot) {
                        int i8 = w8dVar6.bot_active_users;
                        charSequence = i8 != 0 ? md6.H(' ', "BotUsersShort", i8) : md6.M0(2131753111, null);
                    } else {
                        long j = w8dVar6.id;
                        if (j == 489000) {
                            charSequence = md6.M0(2131742967, null);
                        } else if (hif.C(j)) {
                            charSequence = md6.M0(2131745084, null);
                        } else {
                            boolean[] zArr = this.m0;
                            if (zArr == null) {
                                zArr = new boolean[1];
                                this.m0 = zArr;
                            }
                            zArr[0] = false;
                            charSequence = md6.d0(i2, this.y, zArr, null);
                            if (this.m0[0]) {
                                textPaint5 = eve.M0;
                            }
                            w8d w8dVar7 = this.y;
                            if (w8dVar7 != null && (w8dVar7.id == yhf.h(i2).e() || ((x9dVar = this.y.status) != null && x9dVar.expires > ConnectionsManager.getInstance(i2).getCurrentTime()))) {
                                textPaint5 = eve.M0;
                                charSequence = md6.M0(2131747358, null);
                            }
                        }
                    }
                }
            }
            if (this.O || hif.B(this.y)) {
                this.S = pm.M(20.0f);
                charSequence = null;
            }
        } else {
            if (lc2.Y(jlbVar3)) {
                charSequence = md6.M0(2131751913, null).toLowerCase();
            } else {
                boolean V = lc2.V(this.H);
                jlb jlbVar4 = this.H;
                if (V) {
                    int i9 = jlbVar4.participants_count;
                    charSequence = i9 != 0 ? md6.H(',', "Subscribers", i9) : !lc2.t0(jlbVar4) ? md6.M0(2131752258, null).toLowerCase() : md6.M0(2131752247, null).toLowerCase();
                } else {
                    int i10 = jlbVar4.participants_count;
                    charSequence = i10 != 0 ? md6.H(',', "Members", i10) : jlbVar4.has_geo ? md6.M0(2131748248, null) : lc2.p0(jlbVar4) ? md6.M0(2131747949, null) : !lc2.t0(this.H) ? md6.M0(2131748247, null).toLowerCase() : md6.M0(2131748244, null).toLowerCase();
                }
            }
            this.S = pm.M(19.0f);
        }
        if (this.I0) {
            TextPaint textPaint6 = this.K0;
            if (textPaint6 == null) {
                textPaint6 = new TextPaint(1);
                this.K0 = textPaint6;
            }
            textPaint6.setTextSize(pm.M(this.Q0 ? 13.0f : 15.0f));
            if (textPaint5 == eve.N0) {
                this.K0.setColor(eve.u0(eve.u6, aveVar));
            } else if (textPaint5 == eve.M0) {
                this.K0.setColor(eve.u0(eve.j6, aveVar));
            }
            textPaint5 = this.K0;
        }
        if (TextUtils.isEmpty(charSequence)) {
            i = i4;
            this.S = pm.M(20.0f);
            this.v0 = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint5, i4 - pm.M(12.0f), truncateAt), textPaint5, i4, alignment, 1.0f, 0.0f, false);
            i = i4;
            this.v0 = staticLayout;
            this.S = pm.M(9.0f);
            this.W -= pm.M(10.0f);
        }
        if (md6.a0) {
            M = (getMeasuredWidth() - pm.M(57.0f)) - getPaddingRight();
        } else {
            M = pm.M(this.Q0 ? 14.0f : this.R0 ? 15.0f : 11.0f) + getPaddingLeft();
        }
        this.y0.F.set(M, pm.M(this.Q0 ? 6.0f : 7.0f), pm.M(this.Q0 ? 44.0f : this.R0 ? 42.0f : 46.0f) + M, pm.M(this.Q0 ? 44.0f : 46.0f) + pm.M(this.Q0 ? 6.0f : 7.0f));
        boolean z2 = md6.a0;
        StaticLayout staticLayout2 = this.T;
        if (z2) {
            if (staticLayout2.getLineCount() > 0 && this.T.getLineLeft(0) == 0.0f) {
                double ceil = Math.ceil(this.T.getLineWidth(0));
                double d2 = this.a0;
                if (ceil < d2) {
                    this.R = (int) ((d2 - ceil) + this.R);
                }
            }
            StaticLayout staticLayout3 = this.v0;
            if (staticLayout3 != null && staticLayout3.getLineCount() > 0 && this.v0.getLineLeft(0) == 0.0f) {
                double ceil2 = Math.ceil(this.v0.getLineWidth(0));
                double d3 = i;
                if (ceil2 < d3) {
                    this.u0 = (int) ((d3 - ceil2) + this.u0);
                }
            }
        } else {
            if (staticLayout2.getLineCount() > 0 && this.T.getLineRight(0) == this.a0) {
                double ceil3 = Math.ceil(this.T.getLineWidth(0));
                double d4 = this.a0;
                if (ceil3 < d4) {
                    this.R = (int) (this.R - (d4 - ceil3));
                }
            }
            StaticLayout staticLayout4 = this.v0;
            if (staticLayout4 != null && staticLayout4.getLineCount() > 0 && this.v0.getLineRight(0) == i) {
                double ceil4 = Math.ceil(this.v0.getLineWidth(0));
                double d5 = i;
                if (ceil4 < d5) {
                    this.u0 = (int) (this.u0 - (d5 - ceil4));
                }
            }
        }
        this.R = getPaddingLeft() + this.R;
        this.u0 = getPaddingLeft() + this.u0;
        this.V = getPaddingLeft() + this.V;
        if (this.Q0) {
            this.R = pm.M(1.0f) + this.R;
            this.S = pm.M(1.0f) + this.S;
        }
    }

    public final void u(boolean z, boolean z2) {
        cg2 cg2Var = this.E0;
        if (cg2Var == null) {
            return;
        }
        cg2Var.a(z, z2);
    }

    @Override // xue
    public final void updateColors() {
        int i = this.U0;
        int i2 = fwe.b;
        if (i == i2) {
            if (this.T == null || getMeasuredWidth() <= 0) {
                return;
            }
            t();
            return;
        }
        this.U0 = i2;
        try {
            w(0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void v(Object obj, eub eubVar, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.h = charSequence;
        boolean z3 = obj instanceof w8d;
        int i = this.Q;
        jrc jrcVar = null;
        lrc lrcVar = null;
        jrcVar = null;
        if (z3) {
            this.y = (w8d) obj;
            this.H = null;
            this.J = null;
            jrc R2 = this.p0 ? rd7.w1(i).R2(this.y.id) : null;
            this.r0 = R2 instanceof mrc;
            this.s0 = pth.j(R2);
            setOpenBotButton(this.F0 && this.y.bot_has_main_app);
        } else if (obj instanceof jlb) {
            jlb jlbVar = (jlb) obj;
            this.H = jlbVar;
            this.y = null;
            this.J = null;
            if (jlbVar.send_paid_messages_stars != 0) {
                lrcVar = new lrc();
                lrcVar.stars_amount = jlbVar.send_paid_messages_stars;
            }
            this.r0 = false;
            this.s0 = pth.j(lrcVar);
            setOpenBotButton(false);
        } else if (obj instanceof tu2) {
            tu2 tu2Var = (tu2) obj;
            this.J = tu2Var;
            this.H = null;
            this.y = null;
            if (this.p0 && tu2Var.m != null) {
                jrcVar = rd7.w1(i).R2(this.J.m.id);
            }
            this.r0 = jrcVar instanceof mrc;
            this.s0 = pth.j(jrcVar);
            setOpenBotButton(false);
        } else {
            setOpenBotButton(false);
        }
        this.I = eubVar;
        this.s = charSequence2;
        this.g0 = z;
        this.O = z2;
        w(0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.x0 == drawable || this.w0 == drawable || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(int i) {
        Drawable drawable;
        int M;
        krb krbVar;
        String i2;
        boolean z;
        w8d w8dVar;
        TLRPC.FileLocation fileLocation;
        Drawable drawable2;
        w8d w8dVar2 = this.y;
        ImageReceiver imageReceiver = this.n;
        md0 md0Var = this.r;
        int i3 = this.Q;
        TLRPC.FileLocation fileLocation2 = null;
        if (w8dVar2 != null) {
            md0Var.p(w8dVar2);
            if (hif.B(this.y)) {
                md0Var.f(12);
                imageReceiver.b0(null, null, md0Var, null, null, 0);
            } else if (this.O) {
                md0Var.f(1);
                imageReceiver.b0(null, null, md0Var, null, null, 0);
            } else {
                w8d w8dVar3 = this.y;
                u9d u9dVar = w8dVar3.photo;
                if (u9dVar != null) {
                    fileLocation2 = u9dVar.photo_small;
                    Drawable drawable3 = u9dVar.strippedBitmap;
                    if (drawable3 != null) {
                        drawable2 = drawable3;
                        imageReceiver.Y(vo5.m(i3, 1, w8dVar3), "50_50", vo5.m(yhf.w0, 2, this.y), "50_50", drawable2, this.y, 0);
                    }
                }
                drawable2 = md0Var;
                imageReceiver.Y(vo5.m(i3, 1, w8dVar3), "50_50", vo5.m(yhf.w0, 2, this.y), "50_50", drawable2, this.y, 0);
            }
        } else {
            jlb jlbVar = this.H;
            if (jlbVar != null) {
                cob cobVar = jlbVar.photo;
                if (cobVar != null) {
                    fileLocation2 = cobVar.photo_small;
                    Drawable drawable4 = cobVar.strippedBitmap;
                    if (drawable4 != null) {
                        drawable = drawable4;
                        if (jlbVar.monoforum) {
                            md0Var.o(jlbVar);
                            imageReceiver.Y(vo5.m(i3, 1, this.H), "50_50", vo5.m(yhf.w0, 2, this.H), "50_50", drawable, this.H, 0);
                        } else {
                            dp4.o(i3, jlbVar, md0Var, imageReceiver);
                        }
                    }
                }
                drawable = md0Var;
                if (jlbVar.monoforum) {
                }
            } else {
                tu2 tu2Var = this.J;
                if (tu2Var != null) {
                    md0Var.j(0L, tu2Var.i, tu2Var.j, null);
                    imageReceiver.b0(null, null, md0Var, null, null, 0);
                } else {
                    md0Var.j(0L, null, null, null);
                    imageReceiver.b0(null, null, md0Var, null, null, 0);
                }
            }
        }
        if (lc2.Y(this.H)) {
            int M2 = pm.M(46.0f);
            Rect rect = sr3.a;
            M = (M2 * 20) / 72;
        } else {
            jlb jlbVar2 = this.H;
            if (jlbVar2 == null || !jlbVar2.monoforum) {
                M = pm.M(this.R0 ? 10.0f : (jlbVar2 == null || !jlbVar2.forum) ? 23.0f : 16.0f);
            } else {
                M = 0;
            }
        }
        imageReceiver.o0(M);
        if (i != 0) {
            int i4 = rd7.A5;
            boolean z2 = !(((i & 2) == 0 || this.y == null) && ((i & 8) == 0 || this.H == null)) && ((fileLocation = this.N) == null ? fileLocation2 != null : !(fileLocation2 != null && fileLocation.volume_id == fileLocation2.volume_id && fileLocation.local_id == fileLocation2.local_id));
            if (!z2 && (i & 4) != 0 && (w8dVar = this.y) != null) {
                x9d x9dVar = w8dVar.status;
                if ((x9dVar != null ? x9dVar.expires : 0) != this.M) {
                    z2 = true;
                }
            }
            if (!z2 && (524288 & i) != 0) {
                w8d w8dVar4 = this.y;
                if (w8dVar4 == null) {
                    jlb jlbVar3 = this.H;
                    if (jlbVar3 != null) {
                        z = jlbVar3.verified;
                    }
                } else {
                    z = w8dVar4.verified;
                }
                x(z, w8dVar4, this.H, true);
            }
            if ((!z2 && (i & 1) != 0 && this.y != null) || ((i & 16) != 0 && this.H != null)) {
                if (this.y != null) {
                    i2 = this.y.first_name + this.y.last_name;
                } else {
                    jlb jlbVar4 = this.H;
                    i2 = jlbVar4.monoforum ? dp4.i(i3, jlbVar4, false) : jlbVar4.title;
                }
                if (!i2.equals(this.L)) {
                    z2 = true;
                }
            }
            if (!((z2 || !this.g0 || (i & 256) == 0 || (krbVar = (krb) rd7.w1(i3).W.f(this.K)) == null || rd7.w1(i3).X0(krbVar) == this.h0) ? z2 : true)) {
                return;
            }
        }
        w8d w8dVar5 = this.y;
        if (w8dVar5 != null) {
            x9d x9dVar2 = w8dVar5.status;
            if (x9dVar2 != null) {
                this.M = x9dVar2.expires;
            } else {
                this.M = 0;
            }
            this.L = this.y.first_name + this.y.last_name;
        } else {
            jlb jlbVar5 = this.H;
            if (jlbVar5 != null) {
                this.L = jlbVar5.monoforum ? dp4.i(i3, jlbVar5, false) : jlbVar5.title;
            }
        }
        this.N = fileLocation2;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            requestLayout();
        } else {
            t();
        }
        postInvalidate();
    }

    public final void x(boolean z, w8d w8dVar, jlb jlbVar, boolean z2) {
        boolean z3 = md6.a0;
        cn cnVar = this.x0;
        cnVar.a = z3;
        int i = this.Q;
        ave aveVar = this.w;
        if (w8dVar == null || this.I != null || this.O || !rd7.w1(i).v2(w8dVar.id)) {
            if (this.L0) {
                if (z) {
                    cnVar.i(new mm2(eve.c1, eve.g1, 0, 0), z2);
                    cnVar.k(null);
                } else if (w8dVar != null && !this.O && pth.f(w8dVar.emoji_status) != 0) {
                    cnVar.j(pth.f(w8dVar.emoji_status), z2);
                    cnVar.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
                }
            }
            if (!this.L0 || jlbVar == null || this.O || pth.f(jlbVar.emoji_status) == 0) {
                if (this.L0 && w8dVar != null && !this.O) {
                    rd7.w1(i);
                    if (rd7.J2(w8dVar)) {
                        cnVar.i(kn8.d().e, z2);
                        cnVar.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
                    }
                }
                cnVar.i(null, z2);
                cnVar.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
            } else {
                cnVar.j(pth.f(jlbVar.emoji_status), z2);
                cnVar.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
            }
        } else {
            cnVar.i(null, z2);
            cnVar.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
        }
        long c = w8dVar != null ? pth.c(w8dVar) : jlbVar != null ? pth.c(jlbVar) : 0L;
        cn cnVar2 = this.w0;
        if (c == 0 || this.O) {
            cnVar2.i(null, z2);
        } else {
            cnVar2.j(c, z2);
        }
        cnVar2.k(Integer.valueOf(eve.u0(eve.t9, aveVar)));
    }
}
