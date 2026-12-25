// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, il5 il5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = il5Var;
        v28.i(this);
        setOnClickListener(new wk3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                qo0 qo0Var = ((de2) this.b).P;
                if (qo0Var != null) {
                    qo0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                il5 il5Var = (il5) this.b;
                if (il5Var != null && il5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                pb6 pb6Var = ((fs8) this.b).A0;
                if (pb6Var != null) {
                    pb6Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                sc8 sc8Var = ((ytb) this.b).s0;
                if (sc8Var != null) {
                    sc8Var.d(canvas);
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 16:
                super.draw(canvas);
                ((t3c) this.b).e(canvas, (getMeasuredWidth() - ((t3c) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 13:
                super.onAttachedToWindow();
                a95 a95Var = (a95) this.b;
                if (a95Var != null && !a95Var.i) {
                    a95Var.i = true;
                    a95Var.a();
                    jq3 jq3Var = new jq3(a95Var, (byte) 13);
                    a95Var.h = jq3Var;
                    ml6.a(jq3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                il5 il5Var = (il5) this.b;
                if (il5Var != null) {
                    il5Var.g = this;
                    int i = 0;
                    while (true) {
                        jl5[] jl5VarArr = il5Var.c;
                        if (i >= jl5VarArr.length) {
                            break;
                        } else {
                            jl5 jl5Var = jl5VarArr[i];
                            jl5Var.i.add(this);
                            jl5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((ma8) this.b).f = true;
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        int i = 0;
        switch (this.a) {
            case 13:
                super.onDetachedFromWindow();
                a95 a95Var = (a95) this.b;
                if (a95Var != null && a95Var.i) {
                    a95Var.i = false;
                    a95Var.a();
                    jq3 jq3Var = a95Var.h;
                    HashSet hashSet = ml6.n;
                    if (hashSet != null) {
                        hashSet.remove(jq3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                il5 il5Var = (il5) this.b;
                if (il5Var != null && il5Var.g != this) {
                    while (true) {
                        jl5[] jl5VarArr = il5Var.c;
                        if (i >= jl5VarArr.length) {
                            il5Var.g = null;
                            break;
                        } else {
                            jl5 jl5Var = jl5VarArr[i];
                            jl5Var.i.remove(this);
                            jl5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((ma8) this.b).f = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                nu0 nu0Var = (nu0) this.b;
                canvas.drawColor(nu0Var.s);
                if (nu0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                ot2 ot2Var = (ot2) this.b;
                fd5 fd5Var = ot2Var.D1;
                float max = Math.max(ot2Var.k1.e, ot2Var.l1.e);
                fd5 fd5Var2 = ot2Var.C1;
                fd5Var2.c(cn.M(42.0f) + ot2Var.N1.b, 0);
                fd5Var2.setBounds(0, 0, getWidth(), cn.M(56.0f) + ot2Var.N1.b);
                int i = d7c.U6;
                fd5Var2.b(d7c.q1(cn.V1(1.0f, 0.8f, max), d7c.u0(i, ot2Var.K0)));
                fd5Var2.draw(canvas);
                if (ot2Var.G1) {
                    max = 1.0f;
                }
                int Y1 = cn.Y1(max, cn.M(48.0f) + ot2Var.N1.d, 0);
                int Y12 = cn.Y1(max, cn.M(72.0f), 0) + ot2Var.N1.d;
                float V1 = cn.V1(0.8f, cn.T0(ot2Var.N1.d), max);
                fd5Var.c(0, Y1);
                fd5Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                fd5Var.b(d7c.q1(V1, d7c.u0(i, ot2Var.K0)));
                fd5Var.draw(canvas);
                break;
            case 10:
                if (((f63) this.b).T1) {
                    canvas.drawRect(r2.v0, 0.0f, getMeasuredWidth() - r2.v0, 1.0f, d7c.h0);
                    break;
                }
                break;
            case 11:
                pn pnVar = ((am3) this.b).q4;
                pnVar.setBounds(0, 0, getWidth(), getHeight());
                pnVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                ph6 ph6Var = (ph6) this.b;
                if (ph6Var.j2 - ph6Var.i2 > 1) {
                    Paint V0 = d7c.V0(ph6Var.K0);
                    if (V0 == null) {
                        V0 = d7c.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(d7c.u0(d7c.Y6, ((wv7) this.b).K0));
                break;
            case 25:
                rn8 rn8Var = (rn8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, rn8Var.c.size())));
                TextPaint textPaint = rn8Var.Y;
                int max2 = Math.max(cn.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), cn.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(d7c.v0(null, d7c.w5, false));
                Paint paint = rn8Var.a0;
                paint.setColor(d7c.v0(null, d7c.b5, false));
                RectF rectF = rn8Var.Z;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
                paint.setColor(d7c.v0(null, d7c.v5, false));
                rectF.set(cn.M(2.0f) + r11, cn.M(2.0f), r6 - cn.M(2.0f), getMeasuredHeight() - cn.M(2.0f));
                canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), cn.M(16.2f), textPaint);
                break;
            case 26:
                gp8 gp8Var = (gp8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, gp8Var.c.size())));
                TextPaint textPaint2 = gp8Var.l0;
                int max3 = Math.max(cn.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), cn.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(d7c.v0(null, d7c.w5, false));
                Paint paint2 = gp8Var.n0;
                paint2.setColor(d7c.v0(null, gp8Var.y0, false));
                RectF rectF2 = gp8Var.m0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, cn.M(12.0f), cn.M(12.0f), paint2);
                paint2.setColor(d7c.v0(null, d7c.v5, false));
                rectF2.set(cn.M(2.0f) + r3, cn.M(2.0f), r9 - cn.M(2.0f), getMeasuredHeight() - cn.M(2.0f));
                canvas.drawRoundRect(rectF2, cn.M(10.0f), cn.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), cn.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((ls8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                nu0 nu0Var = (nu0) this.b;
                if (nu0Var.J) {
                    nu0Var.e.m(motionEvent, true);
                }
                return nu0Var.J;
            default:
                return super.onHoverEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        a aVar;
        int round;
        int i4;
        int i5 = 0;
        switch (this.a) {
            case 0:
                fc fcVar = (fc) this.b;
                if (fcVar.L) {
                    int i6 = fcVar.M;
                    aVar = ((e) fcVar).actionBar;
                    i3 = (aVar.getMeasuredHeight() + i6) - cn.M(16.0f);
                } else {
                    int M = cn.M(140.0f) + fcVar.M;
                    if (cn.M(24.0f) + fcVar.H.getMeasuredHeight() > M) {
                        M = cn.M(24.0f) + fcVar.H.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                bi6 bi6Var = ((cr0) this.b).d.J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, bi6Var instanceof km4 ? ((km4) bi6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                nu0 nu0Var = (nu0) this.b;
                int height = nu0Var.getHeight();
                rnd rndVar = nu0Var.e;
                mnd mndVar = rndVar.p;
                if (mndVar == null || (round = mndVar.h) <= 0) {
                    round = Math.round(rndVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                j11 j11Var = (j11) this.b;
                int i7 = j11Var.p1;
                int M2 = (i7 == 0 ? cn.M(300.0f) : (int) (i7 * j11Var.t1)) - (((j11Var.z1 - j11Var.A1) - j11Var.B1) - j11Var.C1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((l92) this.b).y.b0, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((ta2) ((ra2) this.b).e).g1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((pb2) ((lt) this.b).d).Q, TLObject.FLAG_30));
                break;
            case 14:
                ed5 ed5Var = (ed5) this.b;
                if (ed5Var.L) {
                    i4 = (ed5Var.x0().getMeasuredHeight() + ed5Var.M) - cn.M(16.0f);
                    ed5Var.N = i4;
                } else {
                    int M3 = cn.M(140.0f) + ed5Var.M;
                    if (cn.M(24.0f) + ed5Var.H.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (cn.M(24.0f) + ed5Var.H.getMeasuredHeight()) - ed5Var.P);
                    }
                    i4 = M3;
                    ed5Var.N = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                ed5Var.N = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((t3c) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((t3c) this.b).h()), cn.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f) + ((b66) this.b).c.h2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = cn.M(48.0f);
                h66 h66Var = ((d66) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + h66Var.h2 + h66Var.n2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                ma8 ma8Var = (ma8) this.b;
                Integer num = ma8Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    ma8Var.h = i5;
                } else {
                    ma8Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M5 = cn.M(64.0f);
                    if (cn.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.Y.getMeasuredHeight() + cn.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M5;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 2:
                nu0 nu0Var = (nu0) this.b;
                return nu0Var.J && nu0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((hb1) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((eq3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((o08) this.b).fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        switch (this.a) {
            case 13:
                if (((a95) this.b) != null) {
                    if (isAttachedToWindow()) {
                        a95 a95Var = (a95) this.b;
                        if (a95Var.i) {
                            a95Var.i = false;
                            a95Var.a();
                            jq3 jq3Var = a95Var.h;
                            HashSet hashSet = ml6.n;
                            if (hashSet != null) {
                                hashSet.remove(jq3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof a95) {
                    this.b = (a95) drawable;
                    if (isAttachedToWindow()) {
                        a95 a95Var2 = (a95) this.b;
                        if (!a95Var2.i) {
                            a95Var2.i = true;
                            a95Var2.a();
                            jq3 jq3Var2 = new jq3(a95Var2, (byte) 13);
                            a95Var2.h = jq3Var2;
                            ml6.a(jq3Var2);
                            break;
                        }
                    }
                }
                break;
            default:
                super.setBackground(drawable);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 3:
                super.setTranslationY(f);
                j11 j11Var = (j11) this.b;
                int i = j11.Q1;
                j11Var.b.invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(Context context, byte b) {
        super(context);
        this.a = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(j11 j11Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = j11Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
