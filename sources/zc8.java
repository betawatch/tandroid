// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zc8 extends bf0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final /* synthetic */ dd8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc8(dd8 dd8Var, Context context) {
        super(context);
        this.L = dd8Var;
        this.H = new Paint(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0151  */
    @Override // bf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        ms6 ms6Var;
        Drawable drawable;
        int k;
        dd8 dd8Var = this.L;
        Paint paint = dd8Var.K;
        em emVar = this.e;
        ImageReceiver imageReceiver = emVar != null ? emVar.k : this.a;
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
        if (!dd8Var.e0) {
            ImageReceiver imageReceiver3 = dd8Var.a.getImageReceiver();
            if (imageReceiver3.E() && imageReceiver3.i1 == 1.0f && imageReceiver3.R0) {
                Bitmap n = imageReceiver3.n();
                k = (n == null || n.hasAlpha()) ? dd8Var.d0 : 0;
            } else {
                k = mo2.k(wtb.v0(wtb.X9, dd8Var.M), dd8Var.d0);
            }
            if (k != 0) {
                paint.setColor(k);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
                imageReceiver.h(canvas2, null);
                if (dd8Var.P) {
                    this.b.h(canvas2, null);
                    if (dd8Var.O == null) {
                        if (dd8Var.N == null) {
                            fva fvaVar = new fva();
                            dd8Var.N = fvaVar;
                            fvaVar.i(mo2.o(-1, 82));
                        }
                        dd8Var.N.setBounds(0, 0, getWidth(), getHeight());
                        dd8Var.N.draw(canvas2);
                    }
                    invalidate();
                }
                f = dd8Var.W;
                Bitmap bitmap = dd8Var.U;
                if (f == 1.0f) {
                    if (bitmap != null) {
                        int interpolation = (int) (k63.f.getInterpolation(1.0f - f) * 255.0f);
                        Paint paint2 = this.H;
                        paint2.setAlpha(interpolation);
                        canvas2.drawBitmap(dd8Var.U, 0.0f, 0.0f, paint2);
                        long min = Math.min(16L, System.currentTimeMillis() - this.I);
                        Float f2 = dd8Var.V;
                        dd8Var.W = x07.w(min, f2 == null ? 250.0f : f2.floatValue(), dd8Var.W, 1.0f);
                        this.I = System.currentTimeMillis();
                        invalidate();
                        if (dd8Var.O != null) {
                            dd8Var.b.invalidate();
                        }
                    }
                } else if (bitmap != null) {
                    bitmap.recycle();
                    dd8Var.U = null;
                    dd8Var.V = null;
                    invalidate();
                }
                if (dd8Var.s) {
                    return;
                }
                bd8 bd8Var = dd8Var.a0;
                if ((bd8Var == null || !((i72) ((se1) bd8Var).b).s) && (ms6Var = dd8Var.I) != null && ms6Var.h() && dd8Var.I.d()) {
                    if (dd8Var.I.i()) {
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
                    drawable.setBounds((int) (imageReceiver.L0 + pl.M(8.0f)), (int) (imageReceiver.M0 + pl.M(8.0f)), (int) (imageReceiver.L0 + pl.M(30.0f)), (int) (imageReceiver.M0 + pl.M(26.0f)));
                    drawable.draw(canvas2);
                    return;
                }
                return;
            }
        }
        canvas2 = canvas;
        imageReceiver.h(canvas2, null);
        if (dd8Var.P) {
        }
        f = dd8Var.W;
        Bitmap bitmap2 = dd8Var.U;
        if (f == 1.0f) {
        }
        if (dd8Var.s) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dd8 dd8Var = this.L;
        ms6 ms6Var = dd8Var.I;
        dd8Var.i(ms6Var != null && ms6Var.M);
    }
}
