// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v69 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v69(Context context, bqd bqdVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, bqdVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(fqd.Ql, fqd.t5, fqd.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(an.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                nub nubVar = (nub) this.b;
                canvas.translate(nubVar.g1.getX() + nubVar.p0.getX(), nubVar.g1.getY() + nubVar.p0.getY());
                dub dubVar = nubVar.g1;
                dubVar.k(canvas, dubVar.getBounds(), nubVar.g1.getOver2Alpha());
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 6:
                super.draw(canvas);
                bwa bwaVar = (bwa) this.b;
                no0 no0Var = bwaVar.P2;
                no0Var.setBounds(0, (getMeasuredHeight() - bwaVar.A2.d) - an.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                no0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                ((CheckBoxBase) this.b).l = true;
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0163  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2 = canvas;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                sa9 sa9Var = (sa9) obj;
                if (sa9Var.getVisibility() == 0) {
                    float alpha = sa9Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        sa9Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(an.O(22.6f), an.O(21.66f));
                ((xv9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = an.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int U0 = an.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = an.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                pva pvaVar = (pva) obj;
                RectF rectF = pvaVar.n;
                Paint paint2 = pvaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int v0 = fqd.v0(null, fqd.Ej, false);
                pnb pnbVar = (pnb) obj;
                ch1 ch1Var = pnbVar.P;
                Paint paint3 = pnbVar.a;
                paint3.setColor(v0);
                Paint paint4 = pnbVar.b;
                paint4.setColor(v0);
                Paint paint5 = pnbVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(q28.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = pnbVar.d;
                paint6.setColor(fqd.v0(null, fqd.X5, false));
                canvas2.drawLine(an.M(24.0f), an.M(20.0f), getMeasuredWidth() - an.M(24.0f), an.M(20.0f), paint3);
                if (!pnbVar.e) {
                    float f = pnbVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        pnbVar.N = f2;
                        if (f2 < 0.0f) {
                            pnbVar.N = 0.0f;
                        }
                    }
                    int M2 = an.M(24.0f);
                    if (pnbVar.e) {
                        int M3 = an.M(24.0f) + ((int) ((getMeasuredWidth() - (an.M(24.0f) << 1)) * pnbVar.J));
                        canvas2.drawLine(M2, an.M(20.0f), an.M(24.0f) + r2, an.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, an.M(20.0f) - an.M(3.0f), an.M(3.0f) + M3, an.M(3.0f) + an.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (pnbVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (an.M(24.0f) << 1)) * pnbVar.I);
                        if (measuredWidth < an.M(1.0f)) {
                            measuredWidth = an.M(1.0f);
                        }
                        int M4 = an.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, an.M(20.0f), an.M(24.0f) + measuredWidth, an.M(20.0f), paint4);
                        canvas.drawRect(M4, an.M(20.0f) - an.M(3.0f), an.M(3.0f) + M4, an.M(3.0f) + an.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = pnbVar.O;
                    float f3 = pnbVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        pnbVar.N = f4;
                        if (f4 > 1.0f) {
                            pnbVar.N = 1.0f;
                            pnbVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        pnbVar.N = f5;
                        if (f5 < 0.0f) {
                            pnbVar.N = 0.0f;
                            pnbVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = an.P;
                rectF2.set(an.M(24.0f), an.M(17.0f), getMeasuredWidth() - an.M(24.0f), an.M(23.0f));
                ch1Var.f = getMeasuredWidth();
                ch1Var.a(an.M(3.0f), canvas2, rectF2, null);
                int M22 = an.M(24.0f);
                if (pnbVar.e) {
                }
                if (pnbVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(fqd.u0(fqd.Y6, ((uee) obj).K0));
                break;
            case 17:
                nwe nweVar = (nwe) obj;
                float f6 = nweVar.O.f(false, nweVar.N);
                if (nweVar.V != null && getWidth() > 0) {
                    nweVar.b(canvas2, f6);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                fha fhaVar = (fha) this.b;
                int[] iArr = fhaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = fhaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                an.a2(fhaVar.c, rect, fhaVar.M, fhaVar.e);
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(24.0f));
                break;
            case 4:
            case 5:
            case 6:
            case 8:
            case 13:
            default:
                super.onMeasure(i, i2);
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((yva) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((l2b) obj).getMeasuredHeight());
                break;
            case 10:
                xhb xhbVar = (xhb) obj;
                if (xhbVar.L) {
                    M = (xhbVar.x0().getMeasuredHeight() + xhbVar.M) - an.M(16.0f);
                } else {
                    int M3 = an.M(140.0f) + xhbVar.M;
                    M = an.M(24.0f) + xhbVar.H.getMeasuredHeight() > M3 ? an.M(24.0f) + xhbVar.H.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                clb clbVar = ((ukb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - an.M(4.0f);
                int i3 = clbVar.r3;
                int max = Math.max(i3 > 0 ? an.M(4.0f) + i3 : 0, (int) (size - Math.min(an.M(4.0f) + ((r6.b() - 1) * size2), clbVar.i3 * size2)));
                clbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                zjd zjdVar = (zjd) obj;
                if (zjdVar.L) {
                    M2 = (zjdVar.x0().getMeasuredHeight() + zjdVar.M) - an.M(16.0f);
                } else {
                    int M4 = an.M(140.0f) + zjdVar.M;
                    M2 = an.M(24.0f) + zjdVar.H.getMeasuredHeight() > M4 ? an.M(24.0f) + zjdVar.H.getMeasuredHeight() : M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M2 - 0.0f), TLObject.FLAG_30));
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 15:
                super.setAlpha(f);
                View view2 = ((h2e) obj).fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            default:
                super.setAlpha(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        switch (this.a) {
            case 8:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v69(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
