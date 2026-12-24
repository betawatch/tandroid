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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, ml5 ml5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = ml5Var;
        j38.i(this);
        setOnClickListener(new yk3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                ro0 ro0Var = ((ee2) this.b).P;
                if (ro0Var != null) {
                    ro0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                ml5 ml5Var = (ml5) this.b;
                if (ml5Var != null && ml5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                sb6 sb6Var = ((ft8) this.b).A0;
                if (sb6Var != null) {
                    sb6Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                sd8 sd8Var = ((xub) this.b).s0;
                if (sd8Var != null) {
                    sd8Var.d(canvas);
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
                ((z4c) this.b).e(canvas, (getMeasuredWidth() - ((z4c) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                b95 b95Var = (b95) this.b;
                if (b95Var != null && !b95Var.i) {
                    b95Var.i = true;
                    b95Var.a();
                    lq3 lq3Var = new lq3(b95Var, (byte) 13);
                    b95Var.h = lq3Var;
                    ol6.a(lq3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                ml5 ml5Var = (ml5) this.b;
                if (ml5Var != null) {
                    ml5Var.g = this;
                    int i = 0;
                    while (true) {
                        nl5[] nl5VarArr = ml5Var.c;
                        if (i >= nl5VarArr.length) {
                            break;
                        } else {
                            nl5 nl5Var = nl5VarArr[i];
                            nl5Var.i.add(this);
                            nl5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((lb8) this.b).f = true;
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
                b95 b95Var = (b95) this.b;
                if (b95Var != null && b95Var.i) {
                    b95Var.i = false;
                    b95Var.a();
                    lq3 lq3Var = b95Var.h;
                    HashSet hashSet = ol6.n;
                    if (hashSet != null) {
                        hashSet.remove(lq3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                ml5 ml5Var = (ml5) this.b;
                if (ml5Var != null && ml5Var.g != this) {
                    while (true) {
                        nl5[] nl5VarArr = ml5Var.c;
                        if (i >= nl5VarArr.length) {
                            ml5Var.g = null;
                            break;
                        } else {
                            nl5 nl5Var = nl5VarArr[i];
                            nl5Var.i.remove(this);
                            nl5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((lb8) this.b).f = false;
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
                ou0 ou0Var = (ou0) this.b;
                canvas.drawColor(ou0Var.s);
                if (ou0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                qt2 qt2Var = (qt2) this.b;
                id5 id5Var = qt2Var.D1;
                float max = Math.max(qt2Var.k1.e, qt2Var.l1.e);
                id5 id5Var2 = qt2Var.C1;
                id5Var2.c(cn.M(42.0f) + qt2Var.N1.b, 0);
                id5Var2.setBounds(0, 0, getWidth(), cn.M(56.0f) + qt2Var.N1.b);
                int i = l8c.U6;
                id5Var2.b(l8c.q1(cn.V1(1.0f, 0.8f, max), l8c.u0(i, qt2Var.K0)));
                id5Var2.draw(canvas);
                if (qt2Var.G1) {
                    max = 1.0f;
                }
                int Y1 = cn.Y1(max, cn.M(48.0f) + qt2Var.N1.d, 0);
                int Y12 = cn.Y1(max, cn.M(72.0f), 0) + qt2Var.N1.d;
                float V1 = cn.V1(0.8f, cn.T0(qt2Var.N1.d), max);
                id5Var.c(0, Y1);
                id5Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                id5Var.b(l8c.q1(V1, l8c.u0(i, qt2Var.K0)));
                id5Var.draw(canvas);
                break;
            case 10:
                if (((h63) this.b).T1) {
                    canvas.drawRect(r2.v0, 0.0f, getMeasuredWidth() - r2.v0, 1.0f, l8c.h0);
                    break;
                }
                break;
            case 11:
                pn pnVar = ((cm3) this.b).q4;
                pnVar.setBounds(0, 0, getWidth(), getHeight());
                pnVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                rh6 rh6Var = (rh6) this.b;
                if (rh6Var.j2 - rh6Var.i2 > 1) {
                    Paint V0 = l8c.V0(rh6Var.K0);
                    if (V0 == null) {
                        V0 = l8c.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(l8c.u0(l8c.Y6, ((kw7) this.b).K0));
                break;
            case 25:
                ro8 ro8Var = (ro8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, ro8Var.c.size())));
                TextPaint textPaint = ro8Var.Y;
                int max2 = Math.max(cn.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), cn.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(l8c.v0(null, l8c.w5, false));
                Paint paint = ro8Var.a0;
                paint.setColor(l8c.v0(null, l8c.b5, false));
                RectF rectF = ro8Var.Z;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
                paint.setColor(l8c.v0(null, l8c.v5, false));
                rectF.set(cn.M(2.0f) + r11, cn.M(2.0f), r6 - cn.M(2.0f), getMeasuredHeight() - cn.M(2.0f));
                canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), cn.M(16.2f), textPaint);
                break;
            case 26:
                gq8 gq8Var = (gq8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, gq8Var.c.size())));
                TextPaint textPaint2 = gq8Var.l0;
                int max3 = Math.max(cn.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), cn.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(l8c.v0(null, l8c.w5, false));
                Paint paint2 = gq8Var.n0;
                paint2.setColor(l8c.v0(null, gq8Var.y0, false));
                RectF rectF2 = gq8Var.m0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, cn.M(12.0f), cn.M(12.0f), paint2);
                paint2.setColor(l8c.v0(null, l8c.v5, false));
                rectF2.set(cn.M(2.0f) + r3, cn.M(2.0f), r9 - cn.M(2.0f), getMeasuredHeight() - cn.M(2.0f));
                canvas.drawRoundRect(rectF2, cn.M(10.0f), cn.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), cn.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((lt8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ou0 ou0Var = (ou0) this.b;
                if (ou0Var.J) {
                    ou0Var.e.m(motionEvent, true);
                }
                return ou0Var.J;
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
                di6 di6Var = ((dr0) this.b).d.J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, di6Var instanceof mm4 ? ((mm4) di6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ou0 ou0Var = (ou0) this.b;
                int height = ou0Var.getHeight();
                bpd bpdVar = ou0Var.e;
                wod wodVar = bpdVar.p;
                if (wodVar == null || (round = wodVar.h) <= 0) {
                    round = Math.round(bpdVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                k11 k11Var = (k11) this.b;
                int i7 = k11Var.p1;
                int M2 = (i7 == 0 ? cn.M(300.0f) : (int) (i7 * k11Var.t1)) - (((k11Var.z1 - k11Var.A1) - k11Var.B1) - k11Var.C1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((n92) this.b).y.b0, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((va2) ((ta2) this.b).e).g1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((rb2) ((lt) this.b).d).Q, TLObject.FLAG_30));
                break;
            case 14:
                hd5 hd5Var = (hd5) this.b;
                if (hd5Var.L) {
                    i4 = (hd5Var.x0().getMeasuredHeight() + hd5Var.M) - cn.M(16.0f);
                    hd5Var.N = i4;
                } else {
                    int M3 = cn.M(140.0f) + hd5Var.M;
                    if (cn.M(24.0f) + hd5Var.H.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (cn.M(24.0f) + hd5Var.H.getMeasuredHeight()) - hd5Var.P);
                    }
                    i4 = M3;
                    hd5Var.N = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                hd5Var.N = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((z4c) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((z4c) this.b).h()), cn.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f) + ((e66) this.b).c.h2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = cn.M(48.0f);
                k66 k66Var = ((g66) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + k66Var.h2 + k66Var.n2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                lb8 lb8Var = (lb8) this.b;
                Integer num = lb8Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    lb8Var.h = i5;
                } else {
                    lb8Var.h = 0;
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
                ou0 ou0Var = (ou0) this.b;
                return ou0Var.J && ou0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((jb1) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((gq3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((c18) this.b).fragmentView;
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
                if (((b95) this.b) != null) {
                    if (isAttachedToWindow()) {
                        b95 b95Var = (b95) this.b;
                        if (b95Var.i) {
                            b95Var.i = false;
                            b95Var.a();
                            lq3 lq3Var = b95Var.h;
                            HashSet hashSet = ol6.n;
                            if (hashSet != null) {
                                hashSet.remove(lq3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof b95) {
                    this.b = (b95) drawable;
                    if (isAttachedToWindow()) {
                        b95 b95Var2 = (b95) this.b;
                        if (!b95Var2.i) {
                            b95Var2.i = true;
                            b95Var2.a();
                            lq3 lq3Var2 = new lq3(b95Var2, (byte) 13);
                            b95Var2.h = lq3Var2;
                            ol6.a(lq3Var2);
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
                k11 k11Var = (k11) this.b;
                int i = k11.Q1;
                k11Var.b.invalidate();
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
    public wb(k11 k11Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = k11Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
