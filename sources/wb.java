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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wb extends View {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(LaunchActivity launchActivity, bl5 bl5Var) {
        super(launchActivity);
        this.a = (byte) 15;
        this.b = bl5Var;
        q28.i(this);
        setOnClickListener(new pk3(this, launchActivity, (byte) 27));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 8:
                no0 no0Var = ((vd2) this.b).P;
                if (no0Var != null) {
                    no0Var.draw(canvas);
                }
                super.dispatchDraw(canvas);
                break;
            case 15:
                super.dispatchDraw(canvas);
                bl5 bl5Var = (bl5) this.b;
                if (bl5Var != null && bl5Var.a(canvas, getMeasuredWidth(), 0.0f)) {
                    invalidate();
                    break;
                }
                break;
            case 19:
                super.dispatchDraw(canvas);
                ib6 ib6Var = ((bs8) this.b).A0;
                if (ib6Var != null) {
                    ib6Var.d(canvas);
                    break;
                }
                break;
            case 24:
                super.dispatchDraw(canvas);
                nc8 nc8Var = ((rtb) this.b).s0;
                if (nc8Var != null) {
                    nc8Var.d(canvas);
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
                ((vmd) this.b).e(canvas, (getMeasuredWidth() - ((vmd) this.b).j()) / 2.0f, getMeasuredHeight() / 2.0f);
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
                v85 v85Var = (v85) this.b;
                if (v85Var != null && !v85Var.i) {
                    v85Var.i = true;
                    v85Var.a();
                    dq3 dq3Var = new dq3(v85Var, (byte) 13);
                    v85Var.h = dq3Var;
                    gl6.a(dq3Var);
                    break;
                }
                break;
            case 15:
                super.onAttachedToWindow();
                bl5 bl5Var = (bl5) this.b;
                if (bl5Var != null) {
                    bl5Var.g = this;
                    int i = 0;
                    while (true) {
                        cl5[] cl5VarArr = bl5Var.c;
                        if (i >= cl5VarArr.length) {
                            break;
                        } else {
                            cl5 cl5Var = cl5VarArr[i];
                            cl5Var.i.add(this);
                            cl5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onAttachedToWindow();
                ((ha8) this.b).f = true;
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
                v85 v85Var = (v85) this.b;
                if (v85Var != null && v85Var.i) {
                    v85Var.i = false;
                    v85Var.a();
                    dq3 dq3Var = v85Var.h;
                    HashSet hashSet = gl6.n;
                    if (hashSet != null) {
                        hashSet.remove(dq3Var);
                        break;
                    }
                }
                break;
            case 15:
                super.onDetachedFromWindow();
                bl5 bl5Var = (bl5) this.b;
                if (bl5Var != null && bl5Var.g != this) {
                    while (true) {
                        cl5[] cl5VarArr = bl5Var.c;
                        if (i >= cl5VarArr.length) {
                            bl5Var.g = null;
                            break;
                        } else {
                            cl5 cl5Var = cl5VarArr[i];
                            cl5Var.i.remove(this);
                            cl5Var.a();
                            i++;
                        }
                    }
                }
                break;
            case 23:
                super.onDetachedFromWindow();
                ((ha8) this.b).f = false;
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
                ht2 ht2Var = (ht2) this.b;
                bd5 bd5Var = ht2Var.D1;
                float max = Math.max(ht2Var.k1.e, ht2Var.l1.e);
                bd5 bd5Var2 = ht2Var.C1;
                bd5Var2.c(an.M(42.0f) + ht2Var.N1.b, 0);
                bd5Var2.setBounds(0, 0, getWidth(), an.M(56.0f) + ht2Var.N1.b);
                int i = fqd.U6;
                bd5Var2.b(fqd.q1(an.V1(1.0f, 0.8f, max), fqd.u0(i, ht2Var.K0)));
                bd5Var2.draw(canvas);
                if (ht2Var.G1) {
                    max = 1.0f;
                }
                int Y1 = an.Y1(max, an.M(48.0f) + ht2Var.N1.d, 0);
                int Y12 = an.Y1(max, an.M(72.0f), 0) + ht2Var.N1.d;
                float V1 = an.V1(0.8f, an.T0(ht2Var.N1.d), max);
                bd5Var.c(0, Y1);
                bd5Var.setBounds(0, getHeight() - Y12, getWidth(), getHeight());
                bd5Var.b(fqd.q1(V1, fqd.u0(i, ht2Var.K0)));
                bd5Var.draw(canvas);
                break;
            case 10:
                if (((y53) this.b).T1) {
                    canvas.drawRect(r2.v0, 0.0f, getMeasuredWidth() - r2.v0, 1.0f, fqd.h0);
                    break;
                }
                break;
            case 11:
                nn nnVar = ((ul3) this.b).r4;
                nnVar.setBounds(0, 0, getWidth(), getHeight());
                nnVar.draw(canvas);
                break;
            case 20:
                super.onDraw(canvas);
                ih6 ih6Var = (ih6) this.b;
                if (ih6Var.j2 - ih6Var.i2 > 1) {
                    Paint V0 = fqd.V0(ih6Var.K0);
                    if (V0 == null) {
                        V0 = fqd.h0;
                    }
                    canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, V0);
                    break;
                }
                break;
            case 21:
                canvas.drawColor(fqd.u0(fqd.Y6, ((sv7) this.b).K0));
                break;
            case 25:
                nn8 nn8Var = (nn8) this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, nn8Var.c.size())));
                TextPaint textPaint = nn8Var.Y;
                int max2 = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint.measureText(format))), an.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint.setColor(fqd.v0(null, fqd.w5, false));
                Paint paint = nn8Var.a0;
                paint.setColor(fqd.v0(null, fqd.b5, false));
                RectF rectF = nn8Var.Z;
                int i2 = max2 / 2;
                rectF.set(measuredWidth - i2, 0.0f, i2 + measuredWidth, getMeasuredHeight());
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
                paint.setColor(fqd.v0(null, fqd.v5, false));
                rectF.set(an.M(2.0f) + r11, an.M(2.0f), r6 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (r5 / 2), an.M(16.2f), textPaint);
                break;
            case 26:
                bp8 bp8Var = (bp8) this.b;
                String format2 = String.format("%d", Integer.valueOf(Math.max(1, bp8Var.c.size())));
                TextPaint textPaint2 = bp8Var.l0;
                int max3 = Math.max(an.M(16.0f) + ((int) Math.ceil(textPaint2.measureText(format2))), an.M(24.0f));
                int measuredWidth2 = getMeasuredWidth() / 2;
                getMeasuredHeight();
                textPaint2.setColor(fqd.v0(null, fqd.w5, false));
                Paint paint2 = bp8Var.n0;
                paint2.setColor(fqd.v0(null, bp8Var.y0, false));
                RectF rectF2 = bp8Var.m0;
                int i3 = max3 / 2;
                rectF2.set(measuredWidth2 - i3, 0.0f, i3 + measuredWidth2, getMeasuredHeight());
                canvas.drawRoundRect(rectF2, an.M(12.0f), an.M(12.0f), paint2);
                paint2.setColor(fqd.v0(null, fqd.v5, false));
                rectF2.set(an.M(2.0f) + r3, an.M(2.0f), r9 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF2, an.M(10.0f), an.M(10.0f), paint2);
                canvas.drawText(format2, measuredWidth2 - (r14 / 2), an.M(16.2f), textPaint2);
                break;
            case 27:
                ((PhotoViewer) this.b).t3.a(canvas, this);
                break;
            case 28:
                super.onDraw(canvas);
                ((hs8) this.b).j(canvas, getMeasuredWidth(), getMeasuredHeight());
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
                vh6 vh6Var = ((zq0) this.b).d.J;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, vh6Var instanceof em4 ? ((em4) vh6Var).J : 0), TLObject.FLAG_30));
                break;
            case 2:
                int size = View.MeasureSpec.getSize(i);
                ju0 ju0Var = (ju0) this.b;
                int height = ju0Var.getHeight();
                r6f r6fVar = ju0Var.e;
                m6f m6fVar = r6fVar.p;
                if (m6fVar == null || (round = m6fVar.h) <= 0) {
                    round = Math.round(r6fVar.b * 160.0f);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((f92) this.b).y.b0, TLObject.FLAG_30));
                break;
            case 6:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((na2) ((la2) this.b).e).g1);
                break;
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(((ib2) ((jt) this.b).d).Q, TLObject.FLAG_30));
                break;
            case 14:
                ad5 ad5Var = (ad5) this.b;
                if (ad5Var.L) {
                    i4 = (ad5Var.x0().getMeasuredHeight() + ad5Var.M) - an.M(16.0f);
                    ad5Var.N = i4;
                } else {
                    int M3 = an.M(140.0f) + ad5Var.M;
                    if (an.M(24.0f) + ad5Var.H.getMeasuredHeight() > M3) {
                        M3 = Math.max(M3, (an.M(24.0f) + ad5Var.H.getMeasuredHeight()) - ad5Var.P);
                    }
                    i4 = M3;
                    ad5Var.N = i4;
                }
                int i8 = (int) (i4 - 0.0f);
                ad5Var.N = i8;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30));
                break;
            case 15:
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(38.0f));
                break;
            case 16:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + Math.round(((vmd) this.b).j()), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(getPaddingBottom() + getPaddingTop() + Math.round(((vmd) this.b).h()), an.M(26.0f)), TLObject.FLAG_30));
                break;
            case 17:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f) + ((u56) this.b).c.h2, TLObject.FLAG_30));
                break;
            case 18:
                int M4 = an.M(48.0f);
                a66 a66Var = ((w56) this.b).n;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M4 + a66Var.h2 + a66Var.n2, TLObject.FLAG_30));
                break;
            case 23:
                ((View) getParent()).getMeasuredHeight();
                ha8 ha8Var = (ha8) this.b;
                Integer num = ha8Var.d;
                if (num != null) {
                    i5 = num.intValue();
                    ha8Var.h = i5;
                } else {
                    ha8Var.h = 0;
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
                View view = ((cb1) this.b).b.y.fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 12:
                super.setAlpha(f);
                View view2 = ((yp3) this.b).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 22:
                super.setAlpha(f);
                View view3 = ((k08) this.b).fragmentView;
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
                if (((v85) this.b) != null) {
                    if (isAttachedToWindow()) {
                        v85 v85Var = (v85) this.b;
                        if (v85Var.i) {
                            v85Var.i = false;
                            v85Var.a();
                            dq3 dq3Var = v85Var.h;
                            HashSet hashSet = gl6.n;
                            if (hashSet != null) {
                                hashSet.remove(dq3Var);
                            }
                        }
                    }
                    this.b = null;
                }
                super.setBackground(drawable);
                if (drawable instanceof v85) {
                    this.b = (v85) drawable;
                    if (isAttachedToWindow()) {
                        v85 v85Var2 = (v85) this.b;
                        if (!v85Var2.i) {
                            v85Var2.i = true;
                            v85Var2.a();
                            dq3 dq3Var2 = new dq3(v85Var2, (byte) 13);
                            v85Var2.h = dq3Var2;
                            gl6.a(dq3Var2);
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
