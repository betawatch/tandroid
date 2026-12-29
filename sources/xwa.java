// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xwa extends View {
    public float H;
    public int I;
    public String[] J;
    public int[] K;
    public Drawable[] L;
    public int M;
    public int N;
    public float O;
    public final sn P;
    public final sn Q;
    public wwa R;
    public final ule S;
    public final kf6 a;
    public final Paint b;
    public final Paint c;
    public final TextPaint d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public boolean x;
    public float y;

    public xwa(Context context, ule uleVar) {
        super(context);
        this.s = -1;
        this.N = TLObject.FLAG_31;
        i63 i63Var = i63.f;
        this.P = new sn(120L, this, i63Var);
        this.Q = new sn(150L, this, i63Var);
        this.S = uleVar;
        this.b = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStrokeWidth(nm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        textPaint.setTextSize(nm.M(13.0f));
        this.a = new kf6(this, (byte) 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOption(int i) {
        if (this.M != i) {
            nm.c4(this);
        }
        this.M = i;
        wwa wwaVar = this.R;
        if (wwaVar != null) {
            wwaVar.m(i);
        }
        invalidate();
    }

    public final void b(int i, Drawable[] drawableArr, String... strArr) {
        this.J = strArr;
        this.L = drawableArr;
        this.M = i;
        this.K = new int[strArr.length];
        int i2 = 0;
        while (true) {
            if (i2 >= this.J.length) {
                break;
            }
            this.K[i2] = (int) Math.ceil(this.d.measureText(r7[i2]));
            i2++;
        }
        Drawable[] drawableArr2 = this.L;
        if (drawableArr2 != null) {
            for (Drawable drawable : drawableArr2) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
        }
        requestLayout();
    }

    public int getSelectedIndex() {
        return this.M;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        int i2;
        Canvas canvas2 = canvas;
        boolean z = false;
        float f3 = this.P.f(false, this.M);
        float f4 = 0.0f;
        float f5 = 1.0f;
        float f6 = this.Q.f(false, this.w ? 1.0f : 0.0f);
        int i3 = 2;
        int M = nm.M(11.0f) + (getMeasuredHeight() / 2);
        int i4 = 0;
        while (true) {
            int length = this.J.length;
            int i5 = this.n;
            int i6 = this.r;
            ule uleVar = this.S;
            Paint paint = this.b;
            if (i4 >= length) {
                int i7 = i6 + (this.h << 1);
                int i8 = this.f;
                float f7 = ((i7 + i8) * f3) + i5 + (i8 / 2);
                int i9 = yle.H6;
                paint.setColor(so2.p(yle.u0(i9, uleVar), 80));
                float f8 = M;
                canvas2.drawCircle(f7, f8, nm.M(f6 * 12.0f), paint);
                paint.setColor(yle.u0(i9, uleVar));
                canvas2.drawCircle(f7, f8, nm.M(6.0f), paint);
                return;
            }
            int i10 = i6 + (this.h << 1);
            int i11 = this.f;
            int i12 = (i11 / i3) + ((i10 + i11) * i4) + i5;
            float f9 = i4;
            float f10 = f9 - f3;
            boolean z2 = z;
            float max = Math.max(f4, f5 - Math.abs(f10));
            float a = mvh.a((f3 - f9) + f5, f4, f5);
            int u0 = yle.u0(yle.G6, uleVar);
            float f11 = f5;
            int u02 = yle.u0(yle.H6, uleVar);
            int i13 = this.N;
            int i14 = i3;
            int f12 = so2.f(a, u0, yle.q1((i13 == Integer.MIN_VALUE || i4 > i13) ? f11 : 0.5f, u02));
            paint.setColor(f12);
            Paint paint2 = this.c;
            paint2.setColor(f12);
            float f13 = M;
            canvas2.drawCircle(i12, f13, nm.Y1(max, this.f / 2, nm.M(6.0f)), paint);
            if (i4 != 0) {
                int i15 = (i12 - (this.f / 2)) - this.h;
                int i16 = this.r;
                int i17 = i15 - i16;
                f = 3.0f;
                int i18 = this.s;
                if (i18 == -1 || i4 - 1 < i18) {
                    i = i12;
                    float f14 = f10 - f11;
                    float a2 = mvh.a(f11 - Math.abs(f14), 0.0f, f11);
                    int M2 = (int) (i16 - (nm.M(3.0f) * mvh.a(f11 - Math.min(Math.abs(f10), Math.abs(f14)), 0.0f, f11)));
                    f11 = 1.0f;
                    canvas2 = canvas;
                    canvas2.drawRect((int) ((nm.M(3.0f) * a2) + i17), M - nm.M(1.0f), M2 + r2, nm.M(1.0f) + M, paint);
                } else {
                    int M3 = nm.M(3.0f) + i17;
                    int M4 = (i16 - nm.M(3.0f)) / nm.M(13.0f);
                    if (this.e != M4) {
                        i2 = M3;
                        i = i12;
                        float[] fArr = new float[i14];
                        fArr[z2 ? 1 : 0] = nm.M(6.0f);
                        fArr[1] = (r15 - (nm.M(8.0f) * M4)) / (M4 - 1);
                        paint2.setPathEffect(new DashPathEffect(fArr, 0.0f));
                        this.e = M4;
                    } else {
                        i2 = M3;
                        i = i12;
                    }
                    canvas2 = canvas;
                    canvas2.drawLine(nm.M(f11) + i2, f13, (i2 + r15) - nm.M(f11), f13, paint2);
                }
            } else {
                i = i12;
                f = 3.0f;
            }
            int i19 = this.K[i4];
            String str = this.J[i4];
            int f15 = so2.f(max, yle.u0(yle.s6, uleVar), yle.u0(yle.h6, uleVar));
            TextPaint textPaint = this.d;
            textPaint.setColor(f15);
            if (this.L != null) {
                canvas2.save();
                if (i4 == 0) {
                    canvas2.translate(nm.M(12.0f), nm.M(15.5f));
                } else if (i4 == this.J.length - 1) {
                    canvas2.translate(((getMeasuredWidth() - i19) - nm.M(22.0f)) - nm.M(10.0f), nm.M(28.0f) - nm.M(12.5f));
                } else {
                    canvas2.translate((i - (i19 / 2)) - nm.M(10.0f), nm.M(28.0f) - nm.M(12.5f));
                }
                this.L[i4].setColorFilter(textPaint.getColor(), PorterDuff.Mode.MULTIPLY);
                this.L[i4].draw(canvas2);
                canvas2.restore();
                canvas2.save();
                f2 = 0.0f;
                canvas2.translate((this.L[i4].getIntrinsicWidth() / 2.0f) - nm.M(i4 == 0 ? f : 2.0f), 0.0f);
            } else {
                f2 = 0.0f;
            }
            if (i4 == 0) {
                canvas2.drawText(str, nm.M(22.0f), nm.M(28.0f), textPaint);
            } else if (i4 == this.J.length - 1) {
                canvas2.drawText(str, (getMeasuredWidth() - i19) - nm.M(22.0f), nm.M(28.0f), textPaint);
            } else {
                canvas2.drawText(str, i - (i19 / 2), nm.M(28.0f), textPaint);
            }
            if (this.L != null) {
                canvas2.restore();
            }
            i4++;
            f4 = f2;
            z = z2 ? 1 : 0;
            f5 = f11;
            i3 = 2;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.e(this, accessibilityNodeInfo);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(74.0f), TLObject.FLAG_30));
        this.f = nm.M(6.0f);
        this.h = nm.M(2.0f);
        this.n = nm.M(22.0f);
        int measuredWidth = getMeasuredWidth();
        int i3 = this.f;
        String[] strArr = this.J;
        this.r = (((measuredWidth - (i3 * strArr.length)) - ((strArr.length - 1) * (this.h << 1))) - (this.n << 1)) / Math.max(1, strArr.length - 1);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float a = mvh.a(((this.f / 2.0f) + (x - this.n)) / ((this.r + (this.h << 1)) + r3), 0.0f, this.J.length - 1);
        boolean z = Math.abs(a - ((float) Math.round(a))) < 0.35f;
        if (z) {
            a = Math.round(a);
        }
        int i = this.N;
        if (i != Integer.MIN_VALUE) {
            a = Math.max(a, i);
        }
        if (motionEvent.getAction() == 0) {
            this.y = x;
            this.H = y;
            this.O = a;
            this.I = this.M;
            this.x = true;
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 2) {
            if (!this.w && Math.abs(this.y - x) > Math.abs(this.H - y)) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (this.x && Math.abs(this.y - x) >= nm.e) {
                this.w = true;
                this.x = false;
            }
            if (this.w) {
                this.O = a;
                invalidate();
                if (Math.round(this.O) != this.M && z) {
                    setOption(Math.round(this.O));
                }
            }
            invalidate();
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return true;
        }
        if (this.w) {
            int i2 = this.M;
            if (i2 != this.I) {
                setOption(i2);
            }
        } else {
            this.O = a;
            if (motionEvent.getAction() == 1 && Math.round(this.O) != this.M) {
                setOption(Math.round(this.O));
            }
        }
        wwa wwaVar = this.R;
        if (wwaVar != null) {
            wwaVar.o();
        }
        this.x = false;
        this.w = false;
        invalidate();
        getParent().requestDisallowInterceptTouchEvent(false);
        return true;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return super.performAccessibilityAction(i, bundle) || this.a.g(this, i, bundle);
    }

    public void setCallback(wwa wwaVar) {
        this.R = wwaVar;
    }

    public void setDashedFrom(int i) {
        this.s = i;
    }

    public void setMinAllowedIndex(int i) {
        String[] strArr;
        if (i != -1 && (strArr = this.J) != null) {
            i = Math.min(i, strArr.length - 1);
        }
        if (this.N != i) {
            this.N = i;
            if (this.M < i) {
                this.M = i;
            }
            invalidate();
        }
    }
}
