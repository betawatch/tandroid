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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, dl5 dl5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = dl5Var;
        e38.i(this);
        setOnClickListener(new qk3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                no0 no0Var = ((wd2) this.b).P;
                if (no0Var != null) {
                    no0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                dl5 dl5Var = (dl5) this.b;
                if (dl5Var != null && dl5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                kb6 kb6Var = ((bt8) this.b).A0;
                if (kb6Var != null) {
                    kb6Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                nd8 nd8Var = ((qub) this.b).s0;
                if (nd8Var != null) {
                    nd8Var.d(canvas);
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
                ((eod) this.b).e(canvas, (getMeasuredWidth() - ((eod) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                w85 w85Var = (w85) this.b;
                if (w85Var != null && !w85Var.i) {
                    w85Var.i = true;
                    w85Var.a();
                    eq3 eq3Var = new eq3(w85Var, (byte) 13);
                    w85Var.h = eq3Var;
                    il6.a(eq3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                dl5 dl5Var = (dl5) this.b;
                if (dl5Var != null) {
                    dl5Var.g = this;
                    int i = 0;
                    while (true) {
                        el5[] el5VarArr = dl5Var.c;
                        if (i >= el5VarArr.length) {
                            break;
                        } else {
                            el5 el5Var = el5VarArr[i];
                            el5Var.i.add(this);
                            el5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((hb8) this.b).f = true;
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
                w85 w85Var = (w85) this.b;
                if (w85Var != null && w85Var.i) {
                    w85Var.i = false;
                    w85Var.a();
                    eq3 eq3Var = w85Var.h;
                    HashSet hashSet = il6.n;
                    if (hashSet != null) {
                        hashSet.remove(eq3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                dl5 dl5Var = (dl5) this.b;
                if (dl5Var != null && dl5Var.g != this) {
                    while (true) {
                        el5[] el5VarArr = dl5Var.c;
                        if (i >= el5VarArr.length) {
                            dl5Var.g = null;
                            break;
                        } else {
                            el5 el5Var = el5VarArr[i];
                            el5Var.i.remove(this);
                            el5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((hb8) this.b).f = false;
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
                ju0 ju0Var = (ju0) this.b;
                canvas.drawColor(ju0Var.s);
                if (ju0Var.e.c(canvas, getWidth())) {
                    invalidate();
                    break;
                }
                break;
            case 9:
                super.onDraw(canvas);
                it2 it2Var = (it2) this.b;
                cd5 cd5Var = it2Var.D1;
                float max = Math.max(it2Var.k1.e, it2Var.l1.e);
                cd5 cd5Var2 = it2Var.C1;
                cd5Var2.c(an.M(42.0f) + it2Var.N1.b, 0);
                cd5Var2.setBounds(0, 0, getWidth(), an.M(56.0f) + it2Var.N1.b);
                int i = ord.U6;
                cd5Var2.b(ord.q1(an.V1(1.0f, 0.8f, max), ord.u0(i, it2Var.K0)));
                cd5Var2.draw(canvas);
                if (it2Var.G1) {
                    max = 1.0f;
                }
                int Y1 = an.Y1(max, an.M(48.0f) + it2Var.N1.d, 0);
                int Y12 = an.Y1(max, an.M(72.0f), 0) + it2Var.N1.d;
                float V1 = an.V1(0.8f, an.T0(it2Var.N1.d), max);
                cd5Var.c(0, Y1);
                cd5Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                cd5Var.b(ord.q1(V1, ord.u0(i, it2Var.K0)));
                cd5Var.draw(canvas);
                break;
            case 10:
                if (((z53) this.b).T1) {
                    canvas.drawRect(r2.v0, 0.0f, getMeasuredWidth() - r2.v0, 1.0f, ord.h0);
                    break;
                }
                break;
            case 11:
                nn nnVar = ((vl3) this.b).r4;
                nnVar.setBounds(0, 0, getWidth(), getHeight());
                nnVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                kh6 kh6Var = (kh6) this.b;
                if (kh6Var.j2 - kh6Var.i2 > 1) {
                    Paint V0 = ord.V0(kh6Var.K0);
                    if (V0 == null) {
                        V0 = ord.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(ord.u0(ord.Y6, ((gw7) this.b).K0));
                break;
            case 25:
                no8 no8Var = (no8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, no8Var.c.size())));
                TextPaint textPaint = no8Var.Y;
                int max2 = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), an.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(ord.v0(null, ord.w5, false));
                Paint paint = no8Var.a0;
                paint.setColor(ord.v0(null, ord.b5, false));
                RectF rectF = no8Var.Z;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
                paint.setColor(ord.v0(null, ord.v5, false));
                rectF.set(an.M(2.0f) + r11, an.M(2.0f), r6 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), an.M(16.2f), textPaint);
                break;
            case 26:
                bq8 bq8Var = (bq8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, bq8Var.c.size())));
                TextPaint textPaint2 = bq8Var.l0;
                int max3 = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), an.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(ord.v0(null, ord.w5, false));
                Paint paint2 = bq8Var.n0;
                paint2.setColor(ord.v0(null, bq8Var.y0, false));
                RectF rectF2 = bq8Var.m0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, an.M(12.0f), an.M(12.0f), paint2);
                paint2.setColor(ord.v0(null, ord.v5, false));
                rectF2.set(an.M(2.0f) + r3, an.M(2.0f), r9 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF2, an.M(10.0f), an.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), an.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((ht8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                ju0 ju0Var = (ju0) this.b;
                if (ju0Var.J) {
                    ju0Var.e.m(motionEvent, true);
                }
                return ju0Var.J;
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
                    i3 = (aVar.getMeasuredHeight() + i6) - an.M(16.0f);
                } else {
                    int M = an.M(140.0f) + fcVar.M;
                    if (an.M(24.0f) + fcVar.H.getMeasuredHeight() > M) {
                        M = an.M(24.0f) + fcVar.H.getMeasuredHeight();
                    }
                    i3 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i3 - 0.0f), TLObject.FLAG_30));
                break;
            case 1:
                xh6 xh6Var = ((zq0) this.b).d.J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, xh6Var instanceof fm4 ? ((fm4) xh6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ju0 ju0Var = (ju0) this.b;
                int height = ju0Var.getHeight();
                g8f g8fVar = ju0Var.e;
                b8f b8fVar = g8fVar.p;
                if (b8fVar == null || (round = b8fVar.h) <= 0) {
                    round = Math.round(g8fVar.b * 160.0f);
                }
                setMeasuredDimension(size, Math.max(height, round));
                break;
            case 3:
                e11 e11Var = (e11) this.b;
                int i7 = e11Var.p1;
                int M2 = (i7 == 0 ? an.M(300.0f) : (int) (i7 * e11Var.t1)) - (((e11Var.z1 - e11Var.A1) - e11Var.B1) - e11Var.C1);
                if (M2 < 1) {
                    M2 = 1;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((g92) this.b).y.b0, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((oa2) ((ma2) this.b).e).g1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((jb2) ((jt) this.b).d).Q, TLObject.FLAG_30));
                break;
            case 14:
                bd5 bd5Var = (bd5) this.b;
                if (bd5Var.L) {
                    i4 = (bd5Var.x0().getMeasuredHeight() + bd5Var.M) - an.M(16.0f);
                    bd5Var.N = i4;
                } else {
                    int M3 = an.M(140.0f) + bd5Var.M;
                    if (an.M(24.0f) + bd5Var.H.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (an.M(24.0f) + bd5Var.H.getMeasuredHeight()) - bd5Var.P);
                    }
                    i4 = M3;
                    bd5Var.N = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                bd5Var.N = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((eod) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((eod) this.b).h()), an.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f) + ((w56) this.b).c.h2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = an.M(48.0f);
                c66 c66Var = ((y56) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + c66Var.h2 + c66Var.n2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                hb8 hb8Var = (hb8) this.b;
                Integer num = hb8Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    hb8Var.h = i5;
                } else {
                    hb8Var.h = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i5, TLObject.FLAG_30));
                break;
            case 29:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) this.b).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M5 = an.M(64.0f);
                    if (an.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M5) {
                        M5 = premiumPreviewFragment.Y.getMeasuredHeight() + an.M(8.0f);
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
                ju0 ju0Var = (ju0) this.b;
                return ju0Var.J && ju0Var.e.n(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.a) {
            case 4:
                super.setAlpha(f);
                View view = ((db1) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((zp3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((y08) this.b).fragmentView;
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
                if (((w85) this.b) != null) {
                    if (isAttachedToWindow()) {
                        w85 w85Var = (w85) this.b;
                        if (w85Var.i) {
                            w85Var.i = false;
                            w85Var.a();
                            eq3 eq3Var = w85Var.h;
                            HashSet hashSet = il6.n;
                            if (hashSet != null) {
                                hashSet.remove(eq3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof w85) {
                    this.b = (w85) drawable;
                    if (isAttachedToWindow()) {
                        w85 w85Var2 = (w85) this.b;
                        if (!w85Var2.i) {
                            w85Var2.i = true;
                            w85Var2.a();
                            eq3 eq3Var2 = new eq3(w85Var2, (byte) 13);
                            w85Var2.h = eq3Var2;
                            il6.a(eq3Var2);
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
                e11 e11Var = (e11) this.b;
                int i = e11.Q1;
                e11Var.b.invalidate();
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
    public wb(e11 e11Var, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = e11Var;
        setTag(-33024);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
