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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x79 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x79(Context context, h8c h8cVar) {
        super(context);
        this.a = (byte) 3;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, h8cVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(l8c.Ql, l8c.t5, l8c.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(cn.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 13:
                canvas.save();
                svb svbVar = (svb) this.b;
                canvas.translate(svbVar.g1.getX() + svbVar.p0.getX(), svbVar.g1.getY() + svbVar.p0.getY());
                jvb jvbVar = svbVar.g1;
                jvbVar.k(canvas, jvbVar.getBounds(), svbVar.g1.getOver2Alpha());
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
                jxa jxaVar = (jxa) this.b;
                ro0 ro0Var = jxaVar.P2;
                ro0Var.setBounds(0, (getMeasuredHeight() - jxaVar.A2.d) - cn.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                ro0Var.draw(canvas);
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
                vb9 vb9Var = (vb9) obj;
                if (vb9Var.getVisibility() == 0) {
                    float alpha = vb9Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        vb9Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 2:
                canvas2.save();
                canvas2.translate(cn.O(22.6f), cn.O(21.66f));
                ((dx9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 3:
                int M = cn.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 4:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 8:
                super.onDraw(canvas);
                int U0 = cn.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = cn.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                xwa xwaVar = (xwa) obj;
                RectF rectF = xwaVar.n;
                Paint paint2 = xwaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), paint2);
                break;
            case 12:
                super.onDraw(canvas);
                int v0 = l8c.v0(null, l8c.Ej, false);
                vob vobVar = (vob) obj;
                jh1 jh1Var = vobVar.P;
                Paint paint3 = vobVar.a;
                paint3.setColor(v0);
                Paint paint4 = vobVar.b;
                paint4.setColor(v0);
                Paint paint5 = vobVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(j38.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = vobVar.d;
                paint6.setColor(l8c.v0(null, l8c.X5, false));
                canvas2.drawLine(cn.M(24.0f), cn.M(20.0f), getMeasuredWidth() - cn.M(24.0f), cn.M(20.0f), paint3);
                if (!vobVar.e) {
                    float f = vobVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        vobVar.N = f2;
                        if (f2 < 0.0f) {
                            vobVar.N = 0.0f;
                        }
                    }
                    int M2 = cn.M(24.0f);
                    if (vobVar.e) {
                        int M3 = cn.M(24.0f) + ((int) ((getMeasuredWidth() - (cn.M(24.0f) << 1)) * vobVar.J));
                        canvas2.drawLine(M2, cn.M(20.0f), cn.M(24.0f) + r2, cn.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, cn.M(20.0f) - cn.M(3.0f), cn.M(3.0f) + M3, cn.M(3.0f) + cn.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (vobVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (cn.M(24.0f) << 1)) * vobVar.I);
                        if (measuredWidth < cn.M(1.0f)) {
                            measuredWidth = cn.M(1.0f);
                        }
                        int M4 = cn.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, cn.M(20.0f), cn.M(24.0f) + measuredWidth, cn.M(20.0f), paint4);
                        canvas.drawRect(M4, cn.M(20.0f) - cn.M(3.0f), cn.M(3.0f) + M4, cn.M(3.0f) + cn.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = vobVar.O;
                    float f3 = vobVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        vobVar.N = f4;
                        if (f4 > 1.0f) {
                            vobVar.N = 1.0f;
                            vobVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        vobVar.N = f5;
                        if (f5 < 0.0f) {
                            vobVar.N = 0.0f;
                            vobVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF2 = cn.P;
                rectF2.set(cn.M(24.0f), cn.M(17.0f), getMeasuredWidth() - cn.M(24.0f), cn.M(23.0f));
                jh1Var.f = getMeasuredWidth();
                jh1Var.a(cn.M(3.0f), canvas2, rectF2, null);
                int M22 = cn.M(24.0f);
                if (vobVar.e) {
                }
                if (vobVar.e) {
                }
                break;
            case 16:
                canvas2.drawColor(l8c.u0(l8c.Y6, ((bxc) obj).K0));
                break;
            case 17:
                ved vedVar = (ved) obj;
                float f6 = vedVar.O.f(false, vedVar.N);
                if (vedVar.V != null && getWidth() > 0) {
                    vedVar.b(canvas2, f6);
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
                nia niaVar = (nia) this.b;
                int[] iArr = niaVar.K;
                getLocationOnScreen(iArr);
                Rect rect = niaVar.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                cn.a2(niaVar.c, rect, niaVar.M, niaVar.e);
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(24.0f));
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((gxa) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 9:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((s3b) obj).getMeasuredHeight());
                break;
            case 10:
                djb djbVar = (djb) obj;
                if (djbVar.L) {
                    M = (djbVar.x0().getMeasuredHeight() + djbVar.M) - cn.M(16.0f);
                } else {
                    int M3 = cn.M(140.0f) + djbVar.M;
                    M = cn.M(24.0f) + djbVar.H.getMeasuredHeight() > M3 ? cn.M(24.0f) + djbVar.H.getMeasuredHeight() : M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 11:
                imb imbVar = ((amb) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - cn.M(4.0f);
                int i3 = imbVar.r3;
                int max = Math.max(i3 > 0 ? cn.M(4.0f) + i3 : 0, (int) (size - Math.min(cn.M(4.0f) + ((r6.b() - 1) * size2), imbVar.i3 * size2)));
                imbVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), TLObject.FLAG_30));
                break;
            case 14:
                d2c d2cVar = (d2c) obj;
                if (d2cVar.L) {
                    M2 = (d2cVar.x0().getMeasuredHeight() + d2cVar.M) - cn.M(16.0f);
                } else {
                    int M4 = cn.M(140.0f) + d2cVar.M;
                    M2 = cn.M(24.0f) + d2cVar.H.getMeasuredHeight() > M4 ? cn.M(24.0f) + d2cVar.H.getMeasuredHeight() : M4;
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
                View view2 = ((qkc) obj).fragmentView;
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
    public /* synthetic */ x79(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
