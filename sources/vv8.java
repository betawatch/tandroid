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
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.y;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vv8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv8(Context context, ule uleVar) {
        super(context);
        this.a = (byte) 4;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, uleVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(yle.Ql, yle.t5, yle.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(nm.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 14:
                canvas.save();
                rlb rlbVar = (rlb) this.b;
                canvas.translate(rlbVar.g1.getX() + rlbVar.p0.getX(), rlbVar.g1.getY() + rlbVar.p0.getY());
                ilb ilbVar = rlbVar.g1;
                ilbVar.k(canvas, ilbVar.getBounds(), rlbVar.g1.getOver2Alpha());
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
            case 7:
                super.draw(canvas);
                noa noaVar = (noa) this.b;
                rn0 rn0Var = noaVar.P2;
                rn0Var.setBounds(0, (getMeasuredHeight() - noaVar.A2.d) - nm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                rn0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 4:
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
            case 4:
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
            case 2:
                o49 o49Var = (o49) obj;
                if (o49Var.getVisibility() == 0) {
                    float alpha = o49Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        o49Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 3:
                canvas2.save();
                canvas2.translate(nm.O(22.6f), nm.O(21.66f));
                ((kp9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 4:
                int M = nm.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 5:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 9:
                super.onDraw(canvas);
                int U0 = nm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = nm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                boa boaVar = (boa) obj;
                RectF rectF = boaVar.n;
                Paint paint2 = boaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), paint2);
                break;
            case 13:
                super.onDraw(canvas);
                int v0 = yle.v0(null, yle.Ej, false);
                yeb yebVar = (yeb) obj;
                vf1 vf1Var = yebVar.P;
                Paint paint3 = yebVar.a;
                paint3.setColor(v0);
                Paint paint4 = yebVar.b;
                paint4.setColor(v0);
                Paint paint5 = yebVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(ex7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = yebVar.d;
                paint6.setColor(yle.v0(null, yle.X5, false));
                canvas2.drawLine(nm.M(24.0f), nm.M(20.0f), getMeasuredWidth() - nm.M(24.0f), nm.M(20.0f), paint3);
                if (!yebVar.e) {
                    float f = yebVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        yebVar.N = f2;
                        if (f2 < 0.0f) {
                            yebVar.N = 0.0f;
                        }
                    }
                    int M2 = nm.M(24.0f);
                    if (yebVar.e) {
                        int M3 = nm.M(24.0f) + ((int) ((getMeasuredWidth() - (nm.M(24.0f) << 1)) * yebVar.J));
                        canvas2.drawLine(M2, nm.M(20.0f), nm.M(24.0f) + r2, nm.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, nm.M(20.0f) - nm.M(3.0f), nm.M(3.0f) + M3, nm.M(3.0f) + nm.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (yebVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (nm.M(24.0f) << 1)) * yebVar.I);
                        if (measuredWidth < nm.M(1.0f)) {
                            measuredWidth = nm.M(1.0f);
                        }
                        int M4 = nm.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, nm.M(20.0f), nm.M(24.0f) + measuredWidth, nm.M(20.0f), paint4);
                        canvas.drawRect(M4, nm.M(20.0f) - nm.M(3.0f), nm.M(3.0f) + M4, nm.M(3.0f) + nm.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = yebVar.O;
                    float f3 = yebVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        yebVar.N = f4;
                        if (f4 > 1.0f) {
                            yebVar.N = 1.0f;
                            yebVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        yebVar.N = f5;
                        if (f5 < 0.0f) {
                            yebVar.N = 0.0f;
                            yebVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = nm.P;
                rectF2.set(nm.M(24.0f), nm.M(17.0f), getMeasuredWidth() - nm.M(24.0f), nm.M(23.0f));
                vf1Var.f = getMeasuredWidth();
                vf1Var.a(nm.M(3.0f), canvas2, rectF2, null);
                int M22 = nm.M(24.0f);
                if (yebVar.e) {
                }
                if (yebVar.e) {
                }
                break;
            case 17:
                canvas2.drawColor(yle.u0(yle.Y6, ((naf) obj).K0));
                break;
            case 18:
                isf isfVar = (isf) obj;
                float f6 = isfVar.O.f(false, isfVar.N);
                if (isfVar.V != null && getWidth() > 0) {
                    isfVar.b(canvas2, f6);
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
            case 6:
                super.onLayout(z, i, i2, i3, i4);
                gaa gaaVar = (gaa) this.b;
                int[] iArr = gaaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = gaaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                nm.a2(gaaVar.c, rect, gaaVar.M, gaaVar.e);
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
            case 0:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M3 = nm.M(64.0f);
                    if (nm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M3) {
                        M3 = premiumPreviewFragment.Y.getMeasuredHeight() + nm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, TLObject.FLAG_30));
                break;
            case 4:
                setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(24.0f));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((koa) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 10:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((fua) obj).getMeasuredHeight());
                break;
            case 11:
                l9b l9bVar = (l9b) obj;
                if (l9bVar.L) {
                    M = (l9bVar.x0().getMeasuredHeight() + l9bVar.M) - nm.M(16.0f);
                } else {
                    int M4 = nm.M(140.0f) + l9bVar.M;
                    M = nm.M(24.0f) + l9bVar.H.getMeasuredHeight() > M4 ? nm.M(24.0f) + l9bVar.H.getMeasuredHeight() : M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 12:
                mcb mcbVar = ((ecb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - nm.M(4.0f);
                int i3 = mcbVar.r3;
                int max = Math.max(i3 > 0 ? nm.M(4.0f) + i3 : 0, (int) (size - Math.min(nm.M(4.0f) + ((r7.b() - 1) * size2), mcbVar.i3 * size2)));
                mcbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 13:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), TLObject.FLAG_30));
                break;
            case 15:
                wfe wfeVar = (wfe) obj;
                if (wfeVar.L) {
                    M2 = (wfeVar.x0().getMeasuredHeight() + wfeVar.M) - nm.M(16.0f);
                } else {
                    int M5 = nm.M(140.0f) + wfeVar.M;
                    M2 = nm.M(24.0f) + wfeVar.H.getMeasuredHeight() > M5 ? nm.M(24.0f) + wfeVar.H.getMeasuredHeight() : M5;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M2 - 0.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 16:
                super.setAlpha(f);
                View view2 = ((xxe) obj).fragmentView;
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
            case 9:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vv8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
