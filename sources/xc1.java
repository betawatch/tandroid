// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed1 b;

    public /* synthetic */ xc1(ed1 ed1Var, byte b) {
        this.a = b;
        this.b = ed1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed1 ed1Var = this.b;
        switch (b) {
            case 0:
                ed1Var.t();
                break;
            default:
                boolean z = ed1Var.p0;
                FrameLayout frameLayout = ed1Var.N;
                bd1 bd1Var = ed1Var.r;
                zc1 zc1Var = ed1Var.f;
                if (ed1Var.s0 != z) {
                    ed1Var.s0 = z;
                    ValueAnimator valueAnimator = ed1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ed1Var.t0 = null;
                    }
                    d8f d8fVar = ed1Var.n0;
                    if (d8fVar != null) {
                        d8fVar.a(Boolean.valueOf(z));
                    }
                    ed1Var.d(z);
                    if (z) {
                        ad1 ad1Var = ed1Var.Q;
                        if (ad1Var != null) {
                            ad1Var.setVisibility(0);
                        }
                        bd1Var.setVisibility(0);
                    } else {
                        zc1Var.getEditText().scrollBy(0, -zc1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ed1Var.r0, z ? 1.0f : 0.0f);
                    ed1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(ed1Var, (byte) 27));
                    if (!z) {
                        zc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    ed1Var.t0.addListener(new y7((Object) ed1Var, z, (byte) 10));
                    ValueAnimator valueAnimator2 = ed1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(ib.w);
                        ed1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new pc4((byte) 1));
                        ed1Var.t0.setDuration(420L);
                    }
                    ed1Var.t0.start();
                    nx3 editText = zc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = ed1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        zc1Var.setSelection(z ? zc1Var.a.length() : 0);
                        zc1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        ed1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        ed1Var.j0.setInterpolator(h63.h);
                        ed1Var.j0.start();
                    }
                    zc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        zc1Var.getEditText().j(false, true);
                        break;
                    } else if (fna.o() >= 1 && !crh.f()) {
                        Bitmap bitmap = ed1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            ed1Var.u0 = bitmap;
                        }
                        ed1Var.B0 = true;
                        ed1Var.i(bitmap);
                        ed1Var.B0 = false;
                        Bitmap bitmap2 = ed1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = ed1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            ed1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = ed1Var.w0;
                            if (matrix == null) {
                                ed1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            ed1Var.v0.setLocalMatrix(ed1Var.w0);
                            if (ed1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                ed1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            ed1Var.x0.setShader(ed1Var.v0);
                            break;
                        } else {
                            ed1Var.u0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
