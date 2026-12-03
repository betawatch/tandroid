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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yv8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv8(Context context, stb stbVar) {
        super(context);
        this.a = (byte) 2;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, stbVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(wtb.Yl, wtb.z5, wtb.k7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(pl.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 12:
                canvas.save();
                ohb ohbVar = (ohb) this.b;
                canvas.translate(ohbVar.d1.getX() + ohbVar.m0.getX(), ohbVar.d1.getY() + ohbVar.m0.getY());
                ehb ehbVar = ohbVar.d1;
                ehbVar.k(canvas, ehbVar.getBounds(), ohbVar.d1.getOver2Alpha());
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
                zja zjaVar = (zja) this.b;
                pm0 pm0Var = zjaVar.M2;
                pm0Var.setBounds(0, (getMeasuredHeight() - zjaVar.x2.d) - pl.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                pm0Var.draw(canvas);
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
                canvas.translate(pl.O(22.6f), pl.O(21.66f));
                ((bl9) obj).c.draw(canvas);
                canvas.restore();
                break;
            case 2:
                int M = pl.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas);
                break;
            case 3:
                ((SecretMediaViewer) obj).P.a(canvas, this);
                break;
            case 7:
                super.onDraw(canvas);
                int S0 = pl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int S02 = pl.S0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                nja njaVar = (nja) obj;
                RectF rectF = njaVar.n;
                Paint paint2 = njaVar.h;
                if (S0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{S0, S02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), paint2);
                break;
            case 11:
                super.onDraw(canvas);
                int w0 = wtb.w0(null, wtb.Mj, false);
                zab zabVar = (zab) obj;
                hf1 hf1Var = zabVar.M;
                Paint paint3 = zabVar.a;
                paint3.setColor(w0);
                Paint paint4 = zabVar.b;
                paint4.setColor(w0);
                Paint paint5 = zabVar.c;
                paint5.setColor(w0);
                paint4.setAlpha(es7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = zabVar.d;
                paint6.setColor(wtb.w0(null, wtb.d6, false));
                canvas.drawLine(pl.M(24.0f), pl.M(20.0f), getMeasuredWidth() - pl.M(24.0f), pl.M(20.0f), paint3);
                if (!zabVar.e) {
                    float f = zabVar.K;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        zabVar.K = f2;
                        if (f2 < 0.0f) {
                            zabVar.K = 0.0f;
                        }
                    }
                    int M2 = pl.M(24.0f);
                    if (zabVar.e) {
                        int M3 = pl.M(24.0f) + ((int) ((getMeasuredWidth() - (pl.M(24.0f) << 1)) * zabVar.G));
                        i = 1;
                        canvas.drawLine(M2, pl.M(20.0f), pl.M(24.0f) + r2, pl.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, pl.M(20.0f) - pl.M(3.0f), pl.M(3.0f) + M3, pl.M(3.0f) + pl.M(20.0f), paint);
                    } else {
                        i = 1;
                        paint = paint6;
                    }
                    if (zabVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (pl.M(24.0f) << i)) * zabVar.F);
                        if (measuredWidth < pl.M(1.0f)) {
                            measuredWidth = pl.M(1.0f);
                        }
                        int M4 = pl.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, pl.M(20.0f), pl.M(24.0f) + measuredWidth, pl.M(20.0f), paint4);
                        canvas.drawRect(M4, pl.M(20.0f) - pl.M(3.0f), pl.M(3.0f) + M4, pl.M(3.0f) + pl.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = zabVar.L;
                    float f3 = zabVar.K;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        zabVar.K = f4;
                        if (f4 > 1.0f) {
                            zabVar.K = 1.0f;
                            zabVar.L = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        zabVar.K = f5;
                        if (f5 < 0.0f) {
                            zabVar.K = 0.0f;
                            zabVar.L = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = pl.P;
                rectF2.set(pl.M(24.0f), pl.M(17.0f), getMeasuredWidth() - pl.M(24.0f), pl.M(23.0f));
                hf1Var.f = getMeasuredWidth();
                hf1Var.a(pl.M(3.0f), canvas, rectF2, null);
                int M22 = pl.M(24.0f);
                if (zabVar.e) {
                }
                if (zabVar.e) {
                }
                break;
            case 15:
                canvas.drawColor(wtb.v0(wtb.e7, ((thc) obj).H0));
                break;
            case 16:
                lxc lxcVar = (lxc) obj;
                float e = lxcVar.L.e(false, lxcVar.K);
                if (lxcVar.R != null && getWidth() > 0) {
                    lxcVar.b(canvas, e);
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
                n5a n5aVar = (n5a) this.b;
                int[] iArr = n5aVar.H;
                getLocationOnScreen(iArr);
                Rect rect = n5aVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                pl.Y1(n5aVar.c, rect, n5aVar.J, n5aVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((wja) obj).L.A1.R, TLObject.FLAG_30));
                break;
            case 8:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((nqa) obj).getMeasuredHeight());
                break;
            case 9:
                f5b f5bVar = (f5b) obj;
                if (f5bVar.I) {
                    M = (f5bVar.p0().getMeasuredHeight() + f5bVar.J) - pl.M(16.0f);
                } else {
                    int M3 = pl.M(140.0f) + f5bVar.J;
                    M = pl.M(24.0f) + f5bVar.E.getMeasuredHeight() > M3 ? pl.M(24.0f) + f5bVar.E.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 10:
                n8b n8bVar = ((f8b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - pl.M(4.0f);
                int i3 = n8bVar.o3;
                int max = Math.max(i3 > 0 ? pl.M(4.0f) + i3 : 0, (int) (size - Math.min(pl.M(4.0f) + ((r6.b() - 1) * size2), n8bVar.f3 * size2)));
                n8bVar.n3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), TLObject.FLAG_30));
                break;
            case 13:
                pnb pnbVar = (pnb) obj;
                if (pnbVar.I) {
                    M2 = (pnbVar.p0().getMeasuredHeight() + pnbVar.J) - pl.M(16.0f);
                } else {
                    int M4 = pl.M(140.0f) + pnbVar.J;
                    M2 = pl.M(24.0f) + pnbVar.E.getMeasuredHeight() > M4 ? pl.M(24.0f) + pnbVar.E.getMeasuredHeight() : M4;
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
                View view2 = ((r5c) obj).fragmentView;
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
    public /* synthetic */ yv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
