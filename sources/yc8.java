// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yc8 extends af0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ cd8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc8(cd8 cd8Var, Context context) {
        super(context);
        this.L = cd8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // af0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        ks6 ks6Var;
        Drawable drawable;
        int k;
        cd8 cd8Var = this.L;
        Paint paint = cd8Var.K;
        dm dmVar = this.e;
        ImageReceiver imageReceiver = dmVar != null ? dmVar.k : this.a;
        if (imageReceiver == null) {
            return;
        }
        if (this.c == -1 || this.d == -1) {
            imageReceiver.i0(0.0f, 0.0f, getWidth(), getHeight());
            this.b.i0(0.0f, 0.0f, getWidth(), getHeight());
        } else {
            float width = (getWidth() - this.c) / 2;
            int height = getHeight();
            imageReceiver.i0(width, (height - r3) / 2, this.c, this.d);
            ImageReceiver imageReceiver2 = this.b;
            float width2 = (getWidth() - this.c) / 2;
            int height2 = getHeight();
            imageReceiver2.i0(width2, (height2 - r4) / 2, this.c, this.d);
        }
        if (!cd8Var.e0) {
            ImageReceiver imageReceiver3 = cd8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? cd8Var.d0 : 0;
            } else {
                k = lo2.k(wtb.v0(wtb.X9, cd8Var.M), cd8Var.d0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (cd8Var.P) {
                    this.b.h(canvas2, null);
                    if (cd8Var.O == null) {
                        if (cd8Var.N == null) {
                            eva evaVar = new eva();
                            cd8Var.N = evaVar;
                            evaVar.i(lo2.o(-1, 82));
                        }
                        cd8Var.N.setBounds(0, 0, getWidth(), getHeight());
                        cd8Var.N.draw(canvas2);
                    }
                    invalidate();
                }
                f = cd8Var.W;
                Bitmap bitmap = cd8Var.U;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (j63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(cd8Var.U, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = cd8Var.V;
                        cd8Var.W = my6.z(min, f2 == null ? 250.0f : f2.floatValue(), cd8Var.W, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (cd8Var.O != null) {
                            cd8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    cd8Var.U = null;
                    cd8Var.V = null;
                    invalidate();
                }
                if (cd8Var.s) {
                    return;
                }
                ad8 ad8Var = cd8Var.a0;
                if ((ad8Var == null || !((h72) ((re1) ad8Var).b).s) && (ks6Var = cd8Var.I) != null && ks6Var.h() && cd8Var.I.d()) {
                    if (cd8Var.I.i()) {
                        drawable = this.K;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_off).mutate();
                            this.K = drawable;
                        }
                    } else {
                        drawable = this.J;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(R.drawable.media_live_on).mutate();
                            this.J = drawable;
                        }
                    }
                    drawable.setBounds((int) (imageReceiver.L0 + ol.M(8.0f)), (int) (imageReceiver.M0 + ol.M(8.0f)), (int) (imageReceiver.L0 + ol.M(30.0f)), (int) (imageReceiver.M0 + ol.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.h(canvas2, null);
        if (cd8Var.P) {
        }
        f = cd8Var.W;
        Bitmap bitmap2 = cd8Var.U;
        if (f == 1.0f) {
        }
        if (cd8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        cd8 cd8Var = this.L;
        ks6 ks6Var = cd8Var.I;
        cd8Var.i(ks6Var != null && ks6Var.M);
    }
}
