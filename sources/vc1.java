// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd1 b;

    public /* synthetic */ vc1(dd1 dd1Var, byte b) {
        this.a = b;
        this.b = dd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dd1 dd1Var = this.b;
        switch (b) {
            case 0:
                dd1Var.t();
                break;
            default:
                boolean z = dd1Var.m0;
                FrameLayout frameLayout = dd1Var.K;
                ad1 ad1Var = dd1Var.r;
                xc1 xc1Var = dd1Var.f;
                if (dd1Var.p0 != z) {
                    dd1Var.p0 = z;
                    ValueAnimator valueAnimator = dd1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        dd1Var.q0 = null;
                    }
                    xmc xmcVar = dd1Var.k0;
                    if (xmcVar != null) {
                        xmcVar.a(Boolean.valueOf(z));
                    }
                    dd1Var.d(z);
                    if (z) {
                        zc1 zc1Var = dd1Var.N;
                        if (zc1Var != null) {
                            zc1Var.setVisibility(0);
                        }
                        ad1Var.setVisibility(0);
                    } else {
                        xc1Var.getEditText().scrollBy(0, -xc1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(dd1Var.o0, z ? 1.0f : 0.0f);
                    dd1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(dd1Var, (byte) 26));
                    if (!z) {
                        xc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    dd1Var.q0.addListener(new a8((byte) 11, (Object) dd1Var, z));
                    ValueAnimator valueAnimator2 = dd1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        dd1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new ub4((byte) 1));
                        dd1Var.q0.setDuration(420L);
                    }
                    dd1Var.q0.start();
                    xw3 editText = xc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = dd1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        xc1Var.setSelection(z ? xc1Var.a.length() : 0);
                        xc1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        dd1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        dd1Var.g0.setInterpolator(f73.h);
                        dd1Var.g0.start();
                    }
                    xc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        xc1Var.getEditText().j(false, true);
                        break;
                    } else if (goa.o() >= 1 && !ye6.f()) {
                        Bitmap bitmap = dd1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            dd1Var.r0 = bitmap;
                        }
                        dd1Var.y0 = true;
                        dd1Var.i(bitmap);
                        dd1Var.y0 = false;
                        Bitmap bitmap2 = dd1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = dd1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            dd1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = dd1Var.t0;
                            if (matrix == null) {
                                dd1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            dd1Var.s0.setLocalMatrix(dd1Var.t0);
                            if (dd1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                dd1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            dd1Var.u0.setShader(dd1Var.s0);
                            break;
                        } else {
                            dd1Var.r0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
