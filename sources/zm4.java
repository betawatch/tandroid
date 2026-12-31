// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
import java.util.Random;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class zm4 extends View implements tue {
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final wue P;
    public float[] Q;
    public Paint R;
    public int S;
    public int T;
    public float U;
    public zm4 V;
    public boolean W;
    public int a;
    public float a0;
    public LinearGradient b;
    public final Paint c;
    public final Paint d;
    public long e;
    public int f;
    public final Matrix h;
    public final RectF n;
    public int r;
    public int s;
    public int w;
    public boolean x;
    public boolean y;

    public zm4(Context context, wue wueVar) {
        super(context);
        this.c = new Paint();
        this.d = new Paint();
        this.n = new RectF();
        this.x = true;
        this.L = ave.A8;
        this.M = ave.c6;
        this.N = -1;
        this.O = 1;
        this.P = wueVar;
        this.h = new Matrix();
    }

    public final float a(float f) {
        return rf6.a0 ? getMeasuredWidth() - f : f;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.L));
        hashSet.add(Integer.valueOf(this.M));
    }

    public final void b(RectF rectF) {
        if (rf6.a0) {
            rectF.left = getMeasuredWidth() - rectF.left;
            rectF.right = getMeasuredWidth() - rectF.right;
        }
    }

    public final int c(int i) {
        switch (getViewType()) {
            case 1:
                return pm.M(78.0f) + 1;
            case 2:
                return pm.M(2.0f) + ((i - ((getColumnsCount() - 1) * pm.M(2.0f))) / getColumnsCount());
            case 3:
            case 4:
                return pm.M(56.0f);
            case 5:
                return pm.M(80.0f);
            case 6:
            case 18:
                return pm.M(64.0f);
            case 7:
                return pm.M((oia.l1 ? 78 : 72) + 1);
            case 8:
                return pm.M(61.0f);
            case 9:
                return pm.M(66.0f);
            case 10:
                return pm.M(58.0f);
            case 11:
                return pm.M(36.0f);
            case 12:
                return pm.M(103.0f);
            case 13:
            case 14:
            case 17:
            case 20:
            case 27:
            default:
                return 0;
            case 15:
                return pm.M(107.0f);
            case 16:
            case 23:
                return pm.M(50.0f);
            case 19:
                return pm.M(58.0f);
            case 21:
                return pm.M(58.0f);
            case 22:
                return pm.M(60.0f);
            case 24:
                return pm.M((oia.l1 ? 76 : 64) + 1);
            case 25:
                return pm.M(51.0f);
            case 26:
                return pm.M(50.0f) + 1;
            case 28:
                return pm.M(58.0f);
            case 29:
                return pm.M(60.0f) + 1;
            case ws7.S /* 30 */:
                return pm.M(32.0f);
            case 31:
                return pm.M(48.0f) + 1;
            case 32:
                return pm.M(56.0f) + 1;
            case 33:
                return pm.M(58.0f);
            case 34:
                return pm.M(140.0f);
            case 35:
                return pm.M(112.0f);
            case 36:
                return pm.M(108.0f);
            case 37:
                return pm.M(73.0f);
            case 38:
                return pm.M(58.0f);
            case 39:
                return pm.M(99.0f);
        }
    }

    public final int d(int i) {
        return ave.u0(i, this.P);
    }

    public final void e(int i, int i2, int i3) {
        this.L = i;
        this.M = i2;
        this.N = i3;
        invalidate();
    }

    public final void f() {
        zm4 zm4Var = this.V;
        if (zm4Var != null) {
            zm4Var.f();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long abs = Math.abs(this.e - elapsedRealtime);
        if (abs > 17) {
            abs = 16;
        }
        if (abs < 4) {
            abs = 0;
        }
        int i = this.S;
        if (i == 0) {
            i = getMeasuredWidth();
        }
        int i2 = this.I;
        if (i2 == 34 || i2 == 35 || i2 == 36) {
            i = Math.max(i, pm.q.x);
        }
        int i3 = this.T;
        if (i3 == 0) {
            i3 = getMeasuredHeight();
        }
        this.e = elapsedRealtime;
        boolean z = this.H;
        Matrix matrix = this.h;
        if (z || this.I == 13 || getViewType() == 14 || getViewType() == 17) {
            int i4 = (int) (((abs * i) / 400.0f) + this.f);
            this.f = i4;
            if (i4 >= (i << 1)) {
                i4 = (-this.a) << 1;
                this.f = i4;
            }
            matrix.setTranslate(i4 + this.U, 0.0f);
        } else {
            int i5 = (int) (((abs * i3) / 400.0f) + this.f);
            this.f = i5;
            if (i5 >= (i3 << 1)) {
                i5 = (-this.a) << 1;
                this.f = i5;
            }
            matrix.setTranslate(this.U, i5);
        }
        LinearGradient linearGradient = this.b;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
    }

    public int getAdditionalHeight() {
        return 0;
    }

    public int getColumnsCount() {
        return 2;
    }

    public Paint getPaint() {
        return this.c;
    }

    public int getViewType() {
        return this.I;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2;
        Paint paint2;
        float f;
        if (this.V != null) {
            if (getParent() != null) {
                View view = (View) getParent();
                zm4 zm4Var = this.V;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                float f2 = -getX();
                zm4Var.S = measuredWidth;
                zm4Var.T = measuredHeight;
                zm4Var.U = f2;
            }
            paint = this.V.c;
        } else {
            paint = this.c;
        }
        Paint paint3 = paint;
        if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
            this.U = -getX();
        }
        updateColors();
        f();
        int i = this.J;
        if (this.y) {
            int M = pm.M(32.0f) + i;
            int i2 = this.N;
            Paint paint4 = this.d;
            if (i2 >= 0) {
                paint4.setColor(d(i2));
            }
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), pm.M(32.0f), this.N >= 0 ? paint4 : paint3);
            canvas2 = canvas;
            i = M;
        } else {
            canvas2 = canvas;
        }
        int viewType = getViewType();
        float f3 = 8.0f;
        float f4 = 2.0f;
        int i3 = 0;
        RectF rectF = this.n;
        if (viewType == 39) {
            canvas2.save();
            if (rf6.a0) {
                canvas2.scale(-1.0f, 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
            }
            int i4 = 0;
            while (i < getMeasuredHeight()) {
                canvas2.drawCircle(pm.M(22.0f), pm.M(18.0f) + i, pm.M(f3), paint3);
                rectF.set(pm.M(36.0f), pm.M(12.0f) + i, pm.M(128.0f), pm.M(24.0f) + i);
                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                rectF.set(getMeasuredWidth() - pm.M(83.0f), pm.M(10.0f) + i, getMeasuredWidth() - pm.M(11.0f), pm.M(82.0f) + i);
                canvas2.drawRoundRect(rectF, pm.M(f3), pm.M(f3), paint3);
                int i5 = 0;
                while (i5 < 3) {
                    int i6 = i5 * 18;
                    rectF.set(pm.M(14.0f), pm.M(i6 + 33) + i, getMeasuredWidth() - pm.M(i5 == 2 ? 136.0f : 100.0f), pm.M(i6 + 45) + i);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    i5++;
                    f3 = f3;
                }
                float f5 = f3;
                i = of4.i(this, i);
                if (this.H && (i4 = i4 + 1) >= this.O) {
                    break;
                } else {
                    f3 = f5;
                }
            }
            canvas2.restore();
        } else {
            float f6 = 8.0f;
            int i7 = 1;
            if (getViewType() == 7) {
                while (i <= getMeasuredHeight()) {
                    int c = c(getMeasuredWidth());
                    canvas2.drawCircle(a(pm.M(10.0f) + r4), (c >> 1) + i, pm.M(28.0f), paint3);
                    rectF.set(pm.M(76.0f), pm.M(16.0f) + i, pm.M(148.0f), pm.M(24.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    rectF.set(pm.M(76.0f), pm.M(38.0f) + i, pm.M(268.0f), pm.M(46.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    if (oia.l1) {
                        rectF.set(pm.M(76.0f), pm.M(54.0f) + i, pm.M(220.0f), pm.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(16.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    }
                    i = of4.i(this, i);
                    int i8 = i3 + 1;
                    if (this.H && i8 >= this.O) {
                        break;
                    } else {
                        i3 = i8;
                    }
                }
            } else if (getViewType() == 24) {
                while (i <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(pm.M(10.0f) + r3), dd8.v(10.0f, i, r3), pm.M(14.0f), paint3);
                    canvas2.save();
                    canvas2.translate(0.0f, -pm.M(4.0f));
                    rectF.set(pm.M(50.0f), pm.M(16.0f) + i, pm.M(148.0f), pm.M(24.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    rectF.set(pm.M(50.0f), pm.M(38.0f) + i, pm.M(268.0f), pm.M(46.0f) + i);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    if (oia.l1) {
                        rectF.set(pm.M(50.0f), pm.M(54.0f) + i, pm.M(220.0f), pm.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    }
                    if (this.x) {
                        rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(16.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    }
                    canvas2.restore();
                    i += c(getMeasuredWidth());
                    int i9 = i3 + 1;
                    if (this.H && i9 >= this.O) {
                        break;
                    } else {
                        i3 = i9;
                    }
                }
            } else if (getViewType() == 18) {
                int i10 = i;
                while (i10 <= getMeasuredHeight()) {
                    canvas2.drawCircle(a(dd8.v(9.0f, this.K, r1)), pm.M(32.0f) + i10, pm.M(25.0f), paint3);
                    int i11 = i3 % 2 == 0 ? 52 : 72;
                    rectF.set(pm.M(76.0f), pm.M(20.0f) + i10, pm.M(i11 + 76), pm.M(28.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    rectF.set(pm.M(i11 + 84), pm.M(20.0f) + i10, pm.M(i11 + ws7.x2), pm.M(28.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    rectF.set(pm.M(76.0f), pm.M(42.0f) + i10, pm.M(140.0f), pm.M(50.0f) + i10);
                    b(rectF);
                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint3);
                    Canvas canvas3 = canvas2;
                    Paint paint5 = paint3;
                    canvas3.drawLine(pm.M(76.0f), of4.i(this, i10), getMeasuredWidth(), of4.i(this, i10), paint5);
                    canvas2 = canvas3;
                    i10 = of4.i(this, i10);
                    int i12 = i3 + 1;
                    if (this.H && i12 >= this.O) {
                        break;
                    }
                    i3 = i12;
                    paint3 = paint5;
                }
            } else {
                Paint paint6 = paint3;
                float f7 = 10.0f;
                float f8 = 6.0f;
                if (getViewType() == 37 || getViewType() == 38) {
                    boolean z = getViewType() == 37;
                    int c2 = c(getMeasuredWidth());
                    while (i <= getMeasuredHeight()) {
                        int i13 = this.K;
                        if (z) {
                            canvas2.drawCircle(pm.M(36.0f) + i13, pm.M(35.0f) + i, pm.M(23.0f), paint6);
                        } else {
                            rectF.set(pm.M(15.0f) + i13, pm.M(6.0f) + i, pm.M(61.0f) + this.K, pm.M(52.0f) + i);
                            canvas2.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint6);
                        }
                        float M2 = pm.M(71.0f) + this.K;
                        float max = Math.max(M2, getMeasuredWidth() - pm.M(z ? 76.0f : 20.0f));
                        rectF.set(M2, pm.M(14.0f) + i, Math.min(pm.M(100.0f) + M2, max), pm.M(22.0f) + i);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(M2, pm.M(z ? 33.0f : 36.0f) + i, Math.min(pm.M(140.0f) + M2, max), pm.M(z ? 41.0f : 44.0f) + i);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (z) {
                            rectF.set(M2, pm.M(51.0f) + i, Math.min(pm.M(80.0f) + M2, max), pm.M(59.0f) + i);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                            if (getMeasuredWidth() - pm.M(68.0f) >= M2) {
                                rectF.set(getMeasuredWidth() - pm.M(68.0f), pm.M(15.0f) + i, getMeasuredWidth() - pm.M(20.0f), pm.M(23.0f) + i);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                            }
                        }
                        i += c2;
                        int i14 = i3 + 1;
                        if (this.H && i14 >= this.O) {
                            break;
                        } else {
                            i3 = i14;
                        }
                    }
                } else if (getViewType() == 19) {
                    int i15 = i;
                    while (i15 <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(dd8.v(9.0f, this.K, r1)), pm.M(29.0f) + i15, pm.M(20.0f), paint6);
                        rectF.set(pm.M(76.0f), pm.M(16.0f) + i15, pm.M((i3 % 2 == 0 ? 92 : 128) + 76), pm.M(24.0f) + i15);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(76.0f), pm.M(38.0f) + i15, pm.M(240.0f), pm.M(46.0f) + i15);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        Canvas canvas4 = canvas2;
                        Paint paint7 = paint6;
                        canvas4.drawLine(pm.M(76.0f), of4.i(this, i15), getMeasuredWidth(), of4.i(this, i15), paint7);
                        canvas2 = canvas4;
                        paint6 = paint7;
                        i15 = of4.i(this, i15);
                        int i16 = i3 + 1;
                        if (this.H && i16 >= this.O) {
                            break;
                        } else {
                            i3 = i16;
                        }
                    }
                } else if (getViewType() == 1) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(pm.M(9.0f) + r4), (pm.M(78.0f) >> 1) + i, pm.M(25.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(20.0f) + i, pm.M(140.0f), pm.M(28.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(42.0f) + i, pm.M(260.0f), pm.M(50.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(20.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        i = of4.i(this, i);
                        int i17 = i3 + 1;
                        if (this.H && i17 >= this.O) {
                            break;
                        } else {
                            i3 = i17;
                        }
                    }
                } else if (getViewType() == 2 || getViewType() == 27) {
                    int i18 = 2;
                    int measuredWidth2 = (getMeasuredWidth() - ((getColumnsCount() - 1) * pm.M(2.0f))) / getColumnsCount();
                    int i19 = getViewType() == 27 ? (int) (measuredWidth2 * 1.25f) : measuredWidth2;
                    int i20 = i;
                    int i21 = 0;
                    while (true) {
                        if (i20 >= getMeasuredHeight() && !this.H) {
                            break;
                        }
                        int i22 = 0;
                        while (i22 < getColumnsCount()) {
                            if (i21 != 0 || i22 >= this.w) {
                                paint2 = paint6;
                                canvas.drawRect((pm.M(2.0f) + measuredWidth2) * i22, i20, r1 + measuredWidth2, i20 + i19, paint2);
                            } else {
                                paint2 = paint6;
                            }
                            i22++;
                            paint6 = paint2;
                        }
                        Paint paint8 = paint6;
                        i20 = dd8.v(2.0f, i19, i20);
                        i21++;
                        int i23 = i18;
                        if (this.H && i21 >= i23) {
                            break;
                        }
                        i18 = i23;
                        paint6 = paint8;
                    }
                } else if (getViewType() == 3) {
                    while (i <= getMeasuredHeight()) {
                        rectF.set(pm.M(12.0f), pm.M(8.0f) + i, pm.M(52.0f), pm.M(48.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(12.0f) + i, pm.M(140.0f), pm.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(34.0f) + i, pm.M(260.0f), pm.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(12.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        i = of4.i(this, i);
                        int i24 = i3 + 1;
                        if (this.H && i24 >= this.O) {
                            break;
                        } else {
                            i3 = i24;
                        }
                    }
                } else if (getViewType() == 4) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(pm.M(12.0f) + r4), dd8.v(6.0f, i, r4), pm.M(44.0f) >> 1, paint6);
                        rectF.set(pm.M(68.0f), pm.M(12.0f) + i, pm.M(140.0f), pm.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(34.0f) + i, pm.M(260.0f), pm.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(12.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        i = of4.i(this, i);
                        int i25 = i3 + 1;
                        if (this.H && i25 >= this.O) {
                            break;
                        } else {
                            i3 = i25;
                        }
                    }
                } else if (getViewType() == 5) {
                    while (i <= getMeasuredHeight()) {
                        rectF.set(pm.M(10.0f), pm.M(11.0f) + i, pm.M(62.0f), pm.M(63.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(12.0f) + i, pm.M(140.0f), pm.M(20.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(34.0f) + i, pm.M(268.0f), pm.M(42.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f), pm.M(54.0f) + i, pm.M(188.0f), pm.M(62.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(12.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(20.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        i = of4.i(this, i);
                        int i26 = i3 + 1;
                        if (this.H && i26 >= this.O) {
                            break;
                        } else {
                            i3 = i26;
                        }
                    }
                } else if (getViewType() == 6 || getViewType() == 10) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(dd8.v(9.0f, this.K, r4)), (pm.M(64.0f) >> 1) + i, pm.M(23.0f), paint6);
                        rectF.set(pm.M(68.0f) + this.K, pm.M(17.0f) + i, pm.M(260.0f) + this.K, pm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f) + this.K, pm.M(39.0f) + i, pm.M(140.0f) + this.K, pm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(20.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        i = of4.i(this, i);
                        int i27 = i3 + 1;
                        if (this.H && i27 >= this.O) {
                            break;
                        } else {
                            i3 = i27;
                        }
                    }
                } else if (getViewType() == 29) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(dd8.v(9.0f, this.K, r4)), (pm.M(64.0f) >> 1) + i, pm.M(23.0f), paint6);
                        rectF.set(pm.M(68.0f) + this.K, pm.M(17.0f) + i, pm.M(260.0f) + this.K, pm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f) + this.K, pm.M(39.0f) + i, pm.M(140.0f) + this.K, pm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        i = of4.i(this, i);
                        int i28 = i3 + 1;
                        if (this.H && i28 >= this.O) {
                            break;
                        } else {
                            i3 = i28;
                        }
                    }
                } else if (getViewType() == 33) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(dd8.v(13.0f, this.K, r4)), (pm.M(58.0f) >> 1) + i, pm.M(23.0f), paint6);
                        rectF.set(pm.M(72.0f) + this.K, pm.M(17.0f) + i, pm.M(260.0f) + this.K, pm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(72.0f) + this.K, pm.M(39.0f) + i, pm.M(140.0f) + this.K, pm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        i = of4.i(this, i);
                        int i29 = i3 + 1;
                        if (this.H && i29 >= this.O) {
                            break;
                        } else {
                            i3 = i29;
                        }
                    }
                } else if (getViewType() == 30) {
                    while (i <= getMeasuredHeight()) {
                        i += c(getMeasuredWidth());
                        rectF.set(0.0f, i, getMeasuredWidth(), i);
                        b(rectF);
                        canvas2.drawRect(rectF, paint6);
                        int i30 = i3 + 1;
                        if (this.H && i30 >= this.O) {
                            break;
                        } else {
                            i3 = i30;
                        }
                    }
                } else if (getViewType() == 8) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(dd8.v(11.0f, this.K, r4)), (pm.M(64.0f) >> 1) + i, pm.M(23.0f), paint6);
                        rectF.set(pm.M(68.0f) + this.K, pm.M(17.0f) + i, pm.M(140.0f) + this.K, pm.M(25.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(68.0f) + this.K, pm.M(39.0f) + i, pm.M(260.0f) + this.K, pm.M(47.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(20.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        i = of4.i(this, i);
                        int i31 = i3 + 1;
                        if (this.H && i31 >= this.O) {
                            break;
                        } else {
                            i3 = i31;
                        }
                    }
                } else if (getViewType() == 9) {
                    while (i <= getMeasuredHeight()) {
                        canvas2.drawCircle(a(pm.M(35.0f)), (c(getMeasuredWidth()) >> 1) + i, pm.M(32.0f) / 2, paint6);
                        rectF.set(pm.M(72.0f), pm.M(16.0f) + i, pm.M(268.0f), pm.M(24.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(pm.M(72.0f), pm.M(38.0f) + i, pm.M(140.0f), pm.M(46.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        if (this.x) {
                            rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(16.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(24.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        i = of4.i(this, i);
                        int i32 = i3 + 1;
                        if (this.H && i32 >= this.O) {
                            break;
                        } else {
                            i3 = i32;
                        }
                    }
                } else if (getViewType() == 11) {
                    int i33 = 0;
                    while (i <= getMeasuredHeight()) {
                        rectF.set(pm.M(18.0f), pm.M(14.0f), (getMeasuredWidth() * 0.5f) + pm.M(this.Q[0] * 40.0f), pm.M(8.0f) + pm.M(14.0f));
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        rectF.set(getMeasuredWidth() - pm.M(18.0f), pm.M(14.0f), (getMeasuredWidth() - (getMeasuredWidth() * 0.2f)) - pm.M(this.Q[0] * 20.0f), pm.M(8.0f) + pm.M(14.0f));
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                        i = of4.i(this, i);
                        i33++;
                        if (this.H && i33 >= this.O) {
                            break;
                        }
                    }
                } else if (getViewType() == 12) {
                    int M3 = pm.M(14.0f) + i;
                    while (M3 <= getMeasuredHeight()) {
                        int measuredWidth3 = getMeasuredWidth() / 4;
                        for (int i34 = 0; i34 < 4; i34++) {
                            float f9 = (measuredWidth3 / 2.0f) + (measuredWidth3 * i34);
                            canvas2.drawCircle(f9, (pm.M(56.0f) / 2.0f) + pm.M(7.0f) + M3, pm.M(28.0f), paint6);
                            float M4 = pm.M(16.0f) + pm.M(56.0f) + pm.M(7.0f) + M3;
                            RectF rectF2 = pm.P;
                            rectF2.set(f9 - pm.M(24.0f), M4 - pm.M(4.0f), f9 + pm.M(24.0f), M4 + pm.M(4.0f));
                            canvas2.drawRoundRect(rectF2, pm.M(4.0f), pm.M(4.0f), paint6);
                        }
                        M3 = of4.i(this, M3);
                        if (this.H) {
                            break;
                        }
                    }
                } else if (getViewType() == 13) {
                    float measuredHeight2 = getMeasuredHeight() / 2.0f;
                    RectF rectF3 = pm.P;
                    rectF3.set(pm.M(40.0f), measuredHeight2 - pm.M(4.0f), getMeasuredWidth() - pm.M(120.0f), pm.M(4.0f) + measuredHeight2);
                    canvas2.drawRoundRect(rectF3, pm.M(4.0f), pm.M(4.0f), paint6);
                    if (this.R == null) {
                        Paint paint9 = new Paint(1);
                        this.R = paint9;
                        paint9.setColor(ave.t0(ave.A8));
                    }
                    for (int i35 = 0; i35 < 3; i35++) {
                        canvas2.drawCircle(dd8.x(12.0f, i35, pm.M(13.0f) + (getMeasuredWidth() - pm.M(56.0f))), measuredHeight2, pm.M(13.0f), this.R);
                        canvas2.drawCircle(dd8.x(12.0f, i35, pm.M(13.0f) + (getMeasuredWidth() - pm.M(56.0f))), measuredHeight2, pm.M(12.0f), paint6);
                    }
                } else {
                    float f10 = 21.0f;
                    if (getViewType() == 14 || getViewType() == 17) {
                        int M5 = pm.M(12.0f);
                        int M6 = pm.M(77.0f);
                        int M7 = pm.M(4.0f);
                        float M8 = pm.M(21.0f);
                        float M9 = pm.M(41.0f);
                        while (M5 < getMeasuredWidth()) {
                            Paint paint10 = this.R;
                            if (paint10 == null) {
                                paint10 = new Paint(i7);
                                this.R = paint10;
                            }
                            paint10.setColor(ave.u0(ave.b5, this.P));
                            RectF rectF4 = pm.P;
                            int i36 = M5 + M6;
                            int i37 = i7;
                            float f11 = f10;
                            rectF4.set(pm.M(4.0f) + M5, pm.M(4.0f), i36 - pm.M(4.0f), getMeasuredHeight() - pm.M(4.0f));
                            canvas2.drawRoundRect(rectF4, pm.M(f8), pm.M(f8), paint6);
                            if (getViewType() == 14) {
                                float M10 = pm.M(8.0f) + M7;
                                float f12 = M5;
                                float M11 = pm.M(22.0f) + M7 + f12;
                                rectF.set(M11, M10, M11 + M9, M10 + M8);
                                canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                                float M12 = pm.M(4.0f) + M8 + M10;
                                float M13 = f12 + pm.M(5.0f) + M7;
                                rectF.set(M13, M12, M13 + M9, M12 + M8);
                                canvas2.drawRoundRect(rectF, rectF.height() * 0.5f, rectF.height() * 0.5f, this.R);
                            } else if (getViewType() == 17) {
                                float M14 = pm.M(5.0f);
                                float M15 = pm.M(32.0f);
                                f = f8;
                                float x = vp1.x(M6, M15, f4, M5);
                                rectF4.set(x, pm.M(f11), M15 + x, pm.M(32.0f) + r13);
                                canvas2.drawRoundRect(rectF4, M14, M14, this.R);
                                canvas2.drawCircle((M6 / 2) + M5, getMeasuredHeight() - pm.M(20.0f), pm.M(8.0f), this.R);
                                M5 = i36;
                                i7 = i37;
                                f10 = f11;
                                f8 = f;
                                f4 = 2.0f;
                            }
                            f = f8;
                            canvas2.drawCircle((M6 / 2) + M5, getMeasuredHeight() - pm.M(20.0f), pm.M(8.0f), this.R);
                            M5 = i36;
                            i7 = i37;
                            f10 = f11;
                            f8 = f;
                            f4 = 2.0f;
                        }
                    } else if (getViewType() == 15) {
                        int M16 = pm.M(23.0f);
                        int M17 = pm.M(4.0f);
                        while (i <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(dd8.v(12.0f, this.K, M16)), dd8.v(f6, i, M16), M16, paint6);
                            rectF.set(pm.M(74.0f) + this.K, pm.M(12.0f) + i, pm.M(260.0f) + this.K, pm.M(20.0f) + i);
                            b(rectF);
                            float f13 = M17;
                            canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            rectF.set(pm.M(74.0f) + this.K, pm.M(36.0f) + i, pm.M(140.0f) + this.K, pm.M(42.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            if (this.a0 > 0.0f) {
                                rectF.set(pm.M(73.0f) + this.K, pm.M(62.0f) + i, pm.M(73.0f) + this.K + this.a0, pm.M(94.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, f13, f13, paint6);
                            }
                            i = of4.i(this, i);
                            int i38 = i3 + 1;
                            if (this.H && i38 >= this.O) {
                                break;
                            }
                            i3 = i38;
                            f6 = 8.0f;
                        }
                    } else if (getViewType() == 16 || getViewType() == 23) {
                        int i39 = 0;
                        while (i <= getMeasuredHeight()) {
                            canvas2.drawCircle(a(dd8.v(8.0f, this.K, r5)), pm.M(24.0f) + i, pm.M(18.0f), paint6);
                            rectF.set(pm.M(58.0f) + this.K, pm.M(20.0f) + i, getWidth() - pm.M(53.0f), pm.M(28.0f) + i);
                            b(rectF);
                            canvas2.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint6);
                            if (i39 < 4) {
                                canvas2.drawCircle(a(zo6.A(12.0f, getWidth(), r5)), pm.M(24.0f) + i, pm.M(12.0f), paint6);
                            }
                            i = of4.i(this, i);
                            i39++;
                            if (this.H && i39 >= this.O) {
                                break;
                            }
                        }
                        rectF.set(pm.M(8.0f) + this.K, pm.M(20.0f) + i, getWidth() - pm.M(8.0f), pm.M(28.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint6);
                        rectF.set(pm.M(8.0f) + this.K, pm.M(36.0f) + i, getWidth() - pm.M(53.0f), pm.M(44.0f) + i);
                        b(rectF);
                        canvas2.drawRoundRect(rectF, pm.M(8.0f), pm.M(8.0f), paint6);
                    } else {
                        int i40 = this.I;
                        if (i40 == 21) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(pm.M(20.0f) + r4), (pm.M(58.0f) >> 1) + i, pm.M(46.0f) >> 1, paint6);
                                rectF.set(pm.M(74.0f), pm.M(16.0f) + i, pm.M(140.0f), pm.M(24.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                rectF.set(pm.M(74.0f), pm.M(38.0f) + i, pm.M(260.0f), pm.M(46.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                i = of4.i(this, i);
                                int i41 = i3 + 1;
                                if (this.H && i41 >= this.O) {
                                    break;
                                } else {
                                    i3 = i41;
                                }
                            }
                        } else if (i40 == 22) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(pm.M(20.0f) + r4), dd8.v(6.0f, i, r4), pm.M(48.0f) >> 1, paint6);
                                rectF.set(pm.M(76.0f), pm.M(16.0f) + i, pm.M(140.0f), pm.M(24.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                rectF.set(pm.M(76.0f), pm.M(38.0f) + i, pm.M(260.0f), pm.M(46.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                i = of4.i(this, i);
                                int i42 = i3 + 1;
                                if (this.H && i42 >= this.O) {
                                    break;
                                } else {
                                    i3 = i42;
                                }
                            }
                        } else if (i40 == 25) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(pm.M(17.0f) + r4, dd8.v(6.0f, i, r4), pm.M(38.0f) >> 1, paint6);
                                rectF.set(pm.M(76.0f), pm.M(21.0f) + i, pm.M(220.0f), pm.M(29.0f) + i);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                i = of4.i(this, i);
                                int i43 = i3 + 1;
                                if (this.H && i43 >= this.O) {
                                    break;
                                } else {
                                    i3 = i43;
                                }
                            }
                        } else if (i40 == 26) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(rf6.a0 ? zo6.A(21.0f, getMeasuredWidth(), r4) : pm.M(21.0f) + r4, dd8.v(16.0f, i, r4), pm.M(21.0f) >> 1, paint6);
                                rectF.set(pm.M(60.0f), pm.M(21.0f) + i, pm.M(190.0f), pm.M(29.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                rectF.set(getMeasuredWidth() - pm.M(16.0f), pm.M(21.0f) + i, getMeasuredWidth() - pm.M(62.0f), pm.M(29.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                i = of4.i(this, i);
                                int i44 = i3 + 1;
                                if (this.H && i44 >= this.O) {
                                    break;
                                } else {
                                    i3 = i44;
                                }
                            }
                        } else if (getViewType() == 28) {
                            while (i <= getMeasuredHeight()) {
                                canvas2.drawCircle(a(dd8.v(f7, this.K, r4)), (pm.M(58.0f) >> 1) + i, pm.M(24.0f), paint6);
                                rectF.set(pm.M(68.0f) + this.K, pm.M(17.0f) + i, pm.M(260.0f) + this.K, pm.M(25.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                rectF.set(pm.M(68.0f) + this.K, pm.M(39.0f) + i, pm.M(140.0f) + this.K, pm.M(47.0f) + i);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                if (this.x) {
                                    rectF.set(getMeasuredWidth() - pm.M(50.0f), pm.M(20.0f) + i, getMeasuredWidth() - pm.M(12.0f), pm.M(28.0f) + i);
                                    b(rectF);
                                    canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                }
                                i = of4.i(this, i);
                                int i45 = i3 + 1;
                                if (this.H && i45 >= this.O) {
                                    break;
                                }
                                i3 = i45;
                                f7 = 10.0f;
                            }
                        } else if (getViewType() == 31) {
                            while (i <= getMeasuredHeight()) {
                                int c3 = c(getMeasuredWidth());
                                float f14 = i;
                                rectF.set(pm.M(18.0f) + this.K, ((c3 - pm.M(22.0f)) / 2.0f) + f14, pm.M(40.0f) + this.K, ((pm.M(22.0f) + c3) / 2.0f) + f14);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(11.0f), pm.M(11.0f), paint6);
                                rectF.set(pm.M(58.0f) + this.K, ((c3 - pm.M(8.0f)) / 2.0f) + f14, c50.z(19.0f, getMeasuredWidth(), pm.M(132.0f) + this.K), ((pm.M(8.0f) + c3) / 2.0f) + f14);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                i += c3;
                                int i46 = i3 + 1;
                                if (this.H && i46 >= this.O) {
                                    break;
                                } else {
                                    i3 = i46;
                                }
                            }
                        } else if (getViewType() == 32) {
                            while (i <= getMeasuredHeight()) {
                                int c4 = c(getMeasuredWidth());
                                float f15 = i;
                                rectF.set(pm.M(10.0f) + this.K, ((c4 - pm.M(32.0f)) / 2.0f) + f15, pm.M(42.0f) + this.K, ((pm.M(32.0f) + c4) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint6);
                                rectF.set(pm.M(64.0f) + this.K, (((c4 - pm.M(14.0f)) - pm.M(10.0f)) / 2.0f) + f15, c50.z(19.0f, getMeasuredWidth(), pm.M(118.0f) + this.K), ((pm.M(10.0f) + (c4 - pm.M(14.0f))) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                rectF.set(pm.M(64.0f) + this.K, (((pm.M(14.0f) + c4) - pm.M(8.0f)) / 2.0f) + f15, c50.z(19.0f, getMeasuredWidth(), pm.M(144.0f) + this.K), ((pm.M(8.0f) + (pm.M(14.0f) + c4)) / 2.0f) + f15);
                                b(rectF);
                                canvas2.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint6);
                                i += c4;
                                int i47 = i3 + 1;
                                if (this.H && i47 >= this.O) {
                                    break;
                                } else {
                                    i3 = i47;
                                }
                            }
                        } else if (getViewType() == 34 || getViewType() == 35 || getViewType() == 36) {
                            rectF.set(this.K, this.J, getMeasuredWidth() - this.K, getMeasuredHeight() - this.J);
                            rectF.inset(pm.M(3.33f), pm.M(4.0f));
                            canvas2.drawRoundRect(rectF, pm.M(11.0f), pm.M(11.0f), paint6);
                        }
                    }
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.H) {
            super.onMeasure(i, i2);
            return;
        }
        int i3 = this.O;
        if (i3 > 1 && this.W) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + (c(View.MeasureSpec.getSize(i)) * this.O), TLObject.FLAG_30));
        } else if (i3 <= 1 || View.MeasureSpec.getSize(i2) <= 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + c(View.MeasureSpec.getSize(i)), TLObject.FLAG_30));
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getAdditionalHeight() + Math.min(View.MeasureSpec.getSize(i2), c(View.MeasureSpec.getSize(i)) * this.O), TLObject.FLAG_30));
        }
    }

    public void setGlobalGradientView(zm4 zm4Var) {
        this.V = zm4Var;
    }

    public void setIgnoreHeightCheck(boolean z) {
        this.W = z;
    }

    public void setIsSingleCell(boolean z) {
        this.H = z;
    }

    public void setItemsCount(int i) {
        this.O = i;
    }

    public void setMemberRequestButton(boolean z) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.M(14.0f));
        this.a0 = textPaint.measureText(rf6.M0(z ? 2131754371 : 2131754366, null)) + pm.M(34.0f);
    }

    public void setPaddingLeft(int i) {
        this.K = i;
        invalidate();
    }

    public void setPaddingTop(int i) {
        this.J = i;
        invalidate();
    }

    public void setUseHeaderOffset(boolean z) {
        this.y = z;
    }

    public void setViewType(int i) {
        this.I = i;
        if (i == 11) {
            Random random = new Random();
            this.Q = new float[2];
            for (int i2 = 0; i2 < 2; i2++) {
                this.Q[i2] = Math.abs(random.nextInt() % 1000) / 1000.0f;
            }
        }
        invalidate();
    }

    @Override // tue
    public final void updateColors() {
        LinearGradient linearGradient;
        int i;
        zm4 zm4Var = this.V;
        if (zm4Var != null) {
            zm4Var.updateColors();
            return;
        }
        int i2 = this.L;
        wue wueVar = this.P;
        int u0 = ave.u0(i2, wueVar);
        int u02 = ave.u0(this.M, wueVar);
        if (this.s == u02 && this.r == u0) {
            return;
        }
        this.r = u0;
        this.s = u02;
        int i3 = this.I;
        if (i3 == 34 || i3 == 35 || i3 == 36) {
            this.a = pm.q.x;
        } else if (this.H || i3 == 13 || i3 == 14 || i3 == 17) {
            this.a = pm.M(200.0f);
        } else {
            this.a = pm.M(600.0f);
        }
        if (this.H || (i = this.I) == 13 || i == 14 || i == 17) {
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, this.a, 0.0f, new int[]{u02, u0, u0, u02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient2;
            linearGradient = linearGradient2;
        } else {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.a, new int[]{u02, u0, u0, u02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.b = linearGradient;
        }
        this.c.setShader(linearGradient);
    }

    public zm4(Context context) {
        this(context, null);
    }
}
