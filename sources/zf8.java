// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.y;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zf8 extends View {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf8(Context context, ave aveVar) {
        super(context);
        this.a = (byte) 7;
        CheckBoxBase checkBoxBase = new CheckBoxBase(20, aveVar, this);
        this.b = checkBoxBase;
        checkBoxBase.h(eve.Ql, eve.t5, eve.e7);
        checkBoxBase.d(10);
        checkBoxBase.k(true);
        checkBoxBase.i(pm.M(5.0f));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 17:
                canvas.save();
                e9b e9bVar = (e9b) this.b;
                canvas.translate(e9bVar.g1.getX() + e9bVar.p0.getX(), e9bVar.g1.getY() + e9bVar.p0.getY());
                v8b v8bVar = e9bVar.g1;
                v8bVar.k(canvas, v8bVar.getBounds(), e9bVar.g1.getOver2Alpha());
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                super.draw(canvas);
                go8 go8Var = (go8) obj;
                an8 an8Var = go8Var.w;
                ImageReceiver imageReceiver2 = go8Var.c;
                ImageReceiver imageReceiver3 = go8Var.d;
                if (go8Var.s) {
                    imageReceiver2.b0(vo5.b(go8Var.r), null, iuh.e(go8Var.r, eve.U6, 0.5f, null), "webp", null, 1);
                    if (n57.k4(go8Var.r)) {
                        imageReceiver = imageReceiver3;
                        imageReceiver.Z(vo5.d(n57.K1(go8Var.r), go8Var.r), "140_140", null, null, "tgs", null, 1);
                        if (!go8Var.e) {
                            if (go8Var.h == 0.0f) {
                                go8Var.h = 1.0f;
                                if (imageReceiver.x() != null) {
                                    imageReceiver.x().J(0, false, false);
                                }
                            }
                            if (imageReceiver.x() != null) {
                                imageReceiver.x().start();
                            }
                            if (imageReceiver.x() != null && imageReceiver.x().w() && an8Var.y3) {
                                pm.r(an8Var.p3);
                                pm.i3(an8Var.p3, 0L);
                            }
                        } else if (imageReceiver.x() != null) {
                            imageReceiver.x().stop();
                        }
                        if (go8Var.f) {
                            if (imageReceiver2.x() != null) {
                                imageReceiver2.x().stop();
                            }
                        } else if (imageReceiver2.x() != null) {
                            imageReceiver2.x().start();
                        }
                        z = go8Var.f;
                        float f = go8Var.n;
                        if (z) {
                            if (f != 0.0f) {
                                go8Var.n = f - 0.10666667f;
                                invalidate();
                            }
                        } else if (f != 1.0f) {
                            go8Var.n = f + 0.10666667f;
                            invalidate();
                        }
                        go8Var.n = Utilities.i(go8Var.n, 1.0f, 0.0f);
                        z2 = go8Var.e;
                        float f2 = go8Var.h;
                        if (z2) {
                            if (f2 != 0.0f) {
                                go8Var.h = f2 - 0.10666667f;
                                invalidate();
                            }
                        } else if (f2 != 1.0f) {
                            go8Var.h = f2 + 0.10666667f;
                            invalidate();
                        }
                        go8Var.h = Utilities.i(go8Var.h, 1.0f, 0.0f);
                        float f3 = an8Var.v3 * 0.45f;
                        float f4 = 1.499267f * f3;
                        float measuredWidth = getMeasuredWidth() - f4;
                        float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                        float f5 = f4 - f3;
                        imageReceiver2.g0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                        imageReceiver2.setAlpha((go8Var.n * 0.7f) + 0.3f);
                        imageReceiver2.g(canvas);
                        if (go8Var.h == 0.0f) {
                            imageReceiver.g0(measuredWidth, measuredHeight, f4, f4);
                            imageReceiver.setAlpha(go8Var.h);
                            imageReceiver.g(canvas);
                            break;
                        }
                    }
                }
                imageReceiver = imageReceiver3;
                if (!go8Var.e) {
                }
                if (go8Var.f) {
                }
                z = go8Var.f;
                float f6 = go8Var.n;
                if (z) {
                }
                go8Var.n = Utilities.i(go8Var.n, 1.0f, 0.0f);
                z2 = go8Var.e;
                float f22 = go8Var.h;
                if (z2) {
                }
                go8Var.h = Utilities.i(go8Var.h, 1.0f, 0.0f);
                float f32 = an8Var.v3 * 0.45f;
                float f42 = 1.499267f * f32;
                float measuredWidth2 = getMeasuredWidth() - f42;
                float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
                float f52 = f42 - f32;
                imageReceiver2.g0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
                imageReceiver2.setAlpha((go8Var.n * 0.7f) + 0.3f);
                imageReceiver2.g(canvas);
                if (go8Var.h == 0.0f) {
                }
                break;
            case 10:
                super.draw(canvas);
                lda ldaVar = (lda) obj;
                in0 in0Var = ldaVar.P2;
                in0Var.setBounds(0, (getMeasuredHeight() - ldaVar.A2.d) - pm.M(72.0f), getMeasuredWidth(), getMeasuredHeight());
                in0Var.draw(canvas);
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 7:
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
            case 7:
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
            case 0:
                super.onDraw(canvas);
                ((af8) obj).i(canvas2, getMeasuredWidth(), getMeasuredHeight());
                break;
            case 4:
                aw8 aw8Var = (aw8) obj;
                if (aw8Var.getVisibility() == 0) {
                    float alpha = aw8Var.getAlpha();
                    if (alpha > 0.0f) {
                        if (alpha < 1.0f) {
                            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f));
                            canvas2 = canvas;
                        }
                        aw8Var.a(canvas2, true);
                        if (alpha < 1.0f) {
                            canvas2.restore();
                            break;
                        }
                    }
                }
                break;
            case 5:
                lx8 lx8Var = (lx8) obj;
                RectF rectF = lx8Var.H;
                Bitmap bitmap = lx8Var.K;
                if (bitmap != null && !bitmap.isRecycled()) {
                    rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                    canvas2.drawBitmap(lx8Var.K, (Rect) null, rectF, lx8Var.y);
                    break;
                }
                break;
            case 6:
                canvas2.save();
                canvas2.translate(pm.O(22.6f), pm.O(21.66f));
                ((zf9) obj).c.draw(canvas2);
                canvas2.restore();
                break;
            case 7:
                int M = pm.M(20.0f);
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                checkBoxBase.e((getWidth() - M) / 2, (getHeight() - M) / 2, M, M);
                checkBoxBase.a(canvas2);
                break;
            case 8:
                ((SecretMediaViewer) obj).S.a(canvas2, this);
                break;
            case 12:
                super.onDraw(canvas);
                int U0 = pm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -9057429, -10513163);
                int U02 = pm.U0(getTranslationX() / getMeasuredWidth(), 1.0f, -11554882, -4629871);
                ada adaVar = (ada) obj;
                RectF rectF2 = adaVar.n;
                Paint paint2 = adaVar.h;
                if (U0 != 0) {
                    paint2.setShader(new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), 0.0f, new int[]{U0, U02}, (float[]) null, Shader.TileMode.CLAMP));
                }
                rectF2.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                canvas2.drawRoundRect(rectF2, pm.M(18.0f), pm.M(18.0f), paint2);
                break;
            case 16:
                super.onDraw(canvas);
                int v0 = eve.v0(null, eve.Ej, false);
                q2b q2bVar = (q2b) obj;
                af1 af1Var = q2bVar.P;
                Paint paint3 = q2bVar.a;
                paint3.setColor(v0);
                Paint paint4 = q2bVar.b;
                paint4.setColor(v0);
                Paint paint5 = q2bVar.c;
                paint5.setColor(v0);
                paint4.setAlpha(jq7.d4);
                paint5.setAlpha(82);
                paint3.setAlpha(46);
                Paint paint6 = q2bVar.d;
                paint6.setColor(eve.v0(null, eve.X5, false));
                canvas2.drawLine(pm.M(24.0f), pm.M(20.0f), getMeasuredWidth() - pm.M(24.0f), pm.M(20.0f), paint3);
                if (!q2bVar.e) {
                    float f = q2bVar.N;
                    if (f != 0.0f) {
                        float f2 = f - 0.10666667f;
                        q2bVar.N = f2;
                        if (f2 < 0.0f) {
                            q2bVar.N = 0.0f;
                        }
                    }
                    int M2 = pm.M(24.0f);
                    if (q2bVar.e) {
                        int M3 = pm.M(24.0f) + ((int) ((getMeasuredWidth() - (pm.M(24.0f) << 1)) * q2bVar.J));
                        canvas2.drawLine(M2, pm.M(20.0f), pm.M(24.0f) + r2, pm.M(20.0f), paint5);
                        paint = paint6;
                        canvas.drawRect(M3, pm.M(20.0f) - pm.M(3.0f), pm.M(3.0f) + M3, pm.M(3.0f) + pm.M(20.0f), paint);
                    } else {
                        paint = paint6;
                    }
                    if (q2bVar.e) {
                        int measuredWidth = (int) ((getMeasuredWidth() - (pm.M(24.0f) << 1)) * q2bVar.I);
                        if (measuredWidth < pm.M(1.0f)) {
                            measuredWidth = pm.M(1.0f);
                        }
                        int M4 = pm.M(24.0f) + measuredWidth;
                        canvas.drawLine(M2, pm.M(20.0f), pm.M(24.0f) + measuredWidth, pm.M(20.0f), paint4);
                        canvas.drawRect(M4, pm.M(20.0f) - pm.M(3.0f), pm.M(3.0f) + M4, pm.M(3.0f) + pm.M(20.0f), paint);
                        break;
                    }
                } else {
                    boolean z = q2bVar.O;
                    float f3 = q2bVar.N;
                    if (z) {
                        float f4 = f3 + 0.024615385f;
                        q2bVar.N = f4;
                        if (f4 > 1.0f) {
                            q2bVar.N = 1.0f;
                            q2bVar.O = false;
                        }
                    } else {
                        float f5 = f3 - 0.024615385f;
                        q2bVar.N = f5;
                        if (f5 < 0.0f) {
                            q2bVar.N = 0.0f;
                            q2bVar.O = true;
                        }
                    }
                }
                invalidate();
                RectF rectF3 = pm.P;
                rectF3.set(pm.M(24.0f), pm.M(17.0f), getMeasuredWidth() - pm.M(24.0f), pm.M(23.0f));
                af1Var.f = getMeasuredWidth();
                af1Var.a(pm.M(3.0f), canvas2, rectF3, null);
                int M22 = pm.M(24.0f);
                if (q2bVar.e) {
                }
                if (q2bVar.e) {
                }
                break;
            case 20:
                canvas2.drawColor(eve.u0(eve.Y6, ((pif) obj).K0));
                break;
            case 21:
                e0g e0gVar = (e0g) obj;
                float f6 = e0gVar.O.f(false, e0gVar.N);
                if (e0gVar.V != null && getWidth() > 0) {
                    e0gVar.b(canvas2, f6);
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
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                vz9 vz9Var = (vz9) this.b;
                int[] iArr = vz9Var.K;
                getLocationOnScreen(iArr);
                Rect rect = vz9Var.d;
                int i5 = iArr[0];
                rect.set(i5, iArr[1], getWidth() + i5, getHeight() + iArr[1]);
                pm.a2(vz9Var.c, rect, vz9Var.M, vz9Var.e);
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
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                if (premiumPreviewFragment.a0) {
                    premiumPreviewFragment.c0 = 0;
                } else {
                    int M3 = pm.M(64.0f);
                    if (pm.M(8.0f) + premiumPreviewFragment.Y.getMeasuredHeight() > M3) {
                        M3 = premiumPreviewFragment.Y.getMeasuredHeight() + pm.M(8.0f);
                    }
                    premiumPreviewFragment.c0 = M3;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(premiumPreviewFragment.c0, TLObject.FLAG_30));
                break;
            case 7:
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(24.0f));
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(((ida) obj).O.D1.R, TLObject.FLAG_30));
                break;
            case 13:
                setMeasuredDimension(View.MeasureSpec.getSize(i), ((ria) obj).getMeasuredHeight());
                break;
            case 14:
                oxa oxaVar = (oxa) obj;
                if (oxaVar.L) {
                    M = (oxaVar.x0().getMeasuredHeight() + oxaVar.M) - pm.M(16.0f);
                } else {
                    int M4 = pm.M(140.0f) + oxaVar.M;
                    M = pm.M(24.0f) + oxaVar.H.getMeasuredHeight() > M4 ? pm.M(24.0f) + oxaVar.H.getMeasuredHeight() : M4;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (M - 0.0f), TLObject.FLAG_30));
                break;
            case 15:
                l0b l0bVar = ((e0b) obj).d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ((View) getParent()).getMeasuredWidth();
                }
                int size2 = View.MeasureSpec.getSize(i2) - pm.M(4.0f);
                int i3 = l0bVar.r3;
                int max = Math.max(i3 > 0 ? pm.M(4.0f) + i3 : 0, (int) (size - Math.min(pm.M(4.0f) + ((r7.b() - 1) * size2), l0bVar.i3 * size2)));
                l0bVar.q3 = max;
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), i2);
                break;
            case 16:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(40.0f), TLObject.FLAG_30));
                break;
            case 18:
                epe epeVar = (epe) obj;
                if (epeVar.L) {
                    M2 = (epeVar.x0().getMeasuredHeight() + epeVar.M) - pm.M(16.0f);
                } else {
                    int M5 = pm.M(140.0f) + epeVar.M;
                    M2 = pm.M(24.0f) + epeVar.H.getMeasuredHeight() > M5 ? pm.M(24.0f) + epeVar.H.getMeasuredHeight() : M5;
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
            case 3:
                super.setAlpha(f);
                View view = ((ProfileActivity) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                super.setAlpha(f);
                View view2 = ((n6f) obj).fragmentView;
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
            case 12:
                super.setTranslationX(f);
                invalidate();
                break;
            default:
                super.setTranslationX(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zf8(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
