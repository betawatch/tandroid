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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xv8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv8(Context context, rtb rtbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, rtbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(wtb.Yl, wtb.z5, wtb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(ol.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                nhb nhbVar = (nhb) this.b;
                canvas.translate(nhbVar.d1.getX() + nhbVar.m0.getX(), nhbVar.d1.getY() + nhbVar.m0.getY());
                dhb dhbVar = nhbVar.d1;
                dhbVar.k(canvas, dhbVar.getBounds(), nhbVar.d1.getOver2Alpha());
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
            case 5:
                super.draw(canvas);
                yja yjaVar = (yja) this.b;
                om0 om0Var = yjaVar.M2;
                om0Var.setBounds(0, (getMeasuredHeight() - yjaVar.x2.d) - ol.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                om0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 2:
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
            case 2:
                super.onDetachedFromWindow();
                ((CheckBoxBase) this.b).l = false;
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0161  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        Paint paint;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                canvas.save();
                canvas.translate(ol.O(22.6f), ol.O(21.66f));
                ((al9) obj).c.draw(canvas);
                canvas.restore();
                break;
            case 2:
                int M = ol.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas);
                break;
            case 3:
                ((SecretMediaViewer) obj).P.a(canvas, this);
                break;
            case 7:
                super.onDraw(canvas);
                int S0 = ol.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int S02 = ol.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                mja mjaVar = (mja) obj;
                RectF rectF = mjaVar.n;
                Paint paint2 = mjaVar.h;
                if (S0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{S0, S02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), paint2);
                break;
            case 11:
                super.onDraw(canvas);
                int w0 = wtb.w0(null, wtb.Mj, false);
                yab yabVar = (yab) obj;
                gf1 gf1Var = yabVar.M;
                Paint paint3 = yabVar.a;
                paint3.setColor(w0);
                Paint paint4 = yabVar.b;
                paint4.setColor(w0);
                Paint paint5 = yabVar.c;
                paint5.setColor(w0);
                paint4.setAlpha(ds7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = yabVar.d;
                paint6.setColor(wtb.w0(null, wtb.d6, false));
                canvas.drawLine(ol.M(24.0f), ol.M(20.0f), getMeasuredWidth() - ol.M(24.0f), ol.M(20.0f), paint3);
                if (!yabVar.e) {
                    float f = yabVar.K;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        yabVar.K = f2;
                        if (f2 < 0.0f) {
                            yabVar.K = 0.0f;
                        }
                    }
                    int M2 = ol.M(24.0f);
                    if (yabVar.e) {
                        int M3 = ol.M(24.0f) + ((int) ((getMeasuredWidth() - (ol.M(24.0f) << 1)) * yabVar.G));
                        i = 1;
                        canvas.drawLine(M2, ol.M(20.0f), ol.M(24.0f) + r2, ol.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, ol.M(20.0f) - ol.M(3.0f), ol.M(3.0f) + M3, ol.M(3.0f) + ol.M(20.0f), paint);
                    } else {
                        i = 1;
                        paint = paint6;
                    }
                    if (yabVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (ol.M(24.0f) << i)) * yabVar.F);
                        if (measuredWidth < ol.M(1.0f)) {
                            measuredWidth = ol.M(1.0f);
                        }
                        int M4 = ol.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, ol.M(20.0f), ol.M(24.0f) + measuredWidth, ol.M(20.0f), paint4);
                        canvas.drawRect(M4, ol.M(20.0f) - ol.M(3.0f), ol.M(3.0f) + M4, ol.M(3.0f) + ol.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = yabVar.L;
                    float f3 = yabVar.K;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        yabVar.K = f4;
                        if (f4 > 1.0f) {
                            yabVar.K = 1.0f;
                            yabVar.L = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        yabVar.K = f5;
                        if (f5 < 0.0f) {
                            yabVar.K = 0.0f;
                            yabVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = ol.P;
                rectF2.set(ol.M(24.0f), ol.M(17.0f), getMeasuredWidth() - ol.M(24.0f), ol.M(23.0f));
                gf1Var.f = getMeasuredWidth();
                gf1Var.a(ol.M(3.0f), canvas, rectF2, null);
                int M22 = ol.M(24.0f);
                if (yabVar.e) {
                }
                if (yabVar.e) {
                }
                break;
            case 15:
                canvas.drawColor(wtb.v0(wtb.e7, ((shc) obj).H0));
                break;
            case 16:
                kxc kxcVar = (kxc) obj;
                float e = kxcVar.L.e(false, kxcVar.K);
                if (kxcVar.R != null && getWidth() > 0) {
                    kxcVar.b(canvas, e);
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
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                m5a m5aVar = (m5a) this.b;
                int[] iArr = m5aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = m5aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                ol.X1(m5aVar.c, rect, m5aVar.J, m5aVar.e);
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
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(24.0f));
                break;
            case 3:
            case 4:
            case 5:
            case 7:
            case 12:
            default:
                super.onMeasure(i, i2);
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((vja) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((mqa) obj).getMeasuredHeight());
                break;
            case 9:
                e5b e5bVar = (e5b) obj;
                if (e5bVar.I) {
                    M = (e5bVar.p0().getMeasuredHeight() + e5bVar.J) - ol.M(16.0f);
                } else {
                    int M3 = ol.M(140.0f) + e5bVar.J;
                    M = ol.M(24.0f) + e5bVar.E.getMeasuredHeight() > M3 ? ol.M(24.0f) + e5bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 10:
                m8b m8bVar = ((e8b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - ol.M(4.0f);
                int i3 = m8bVar.o3;
                int max = Math.max(i3 > 0 ? ol.M(4.0f) + i3 : 0, (int) (size - Math.min(ol.M(4.0f) + ((r6.b() - 1) * size2), m8bVar.f3 * size2)));
                m8bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(40.0f), TLObject.FLAG_30));
                break;
            case 13:
                onb onbVar = (onb) obj;
                if (onbVar.I) {
                    M2 = (onbVar.p0().getMeasuredHeight() + onbVar.J) - ol.M(16.0f);
                } else {
                    int M4 = ol.M(140.0f) + onbVar.J;
                    M2 = ol.M(24.0f) + onbVar.E.getMeasuredHeight() > M4 ? ol.M(24.0f) + onbVar.E.getMeasuredHeight() : M4;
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
            case 14:
                super.setAlpha(f);
                View view2 = ((q5c) obj).fragmentView;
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
            case 7:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
