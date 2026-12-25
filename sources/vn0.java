// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vn0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ wn0 d;

    public vn0(wn0 wn0Var) {
        this.d = wn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        wn0 wn0Var = this.d;
        Paint paint = wn0Var.w;
        if (wn0Var.f == null) {
            wn0Var.f = new Bitmap[2];
            wn0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? wn0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = wn0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || wn0Var.f[i2].getWidth() != i) && (bitmap = wn0Var.f[i2]) != null)) {
                bitmap.recycle();
                wn0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = wn0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    wn0Var.i[i2] = new Canvas(wn0Var.f[i2]);
                    wn0Var.i[i2].scale(i / wn0Var.e[i2].getWidth(), i3 / wn0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = wn0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(d7c.u0(d7c.X5, wn0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(v28.d4);
            Utilities.stackBlurBitmap(wn0Var.e[i2], 15);
            Canvas canvas = wn0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(wn0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        cn.g3(new h00(this, (byte) 14));
    }
}
