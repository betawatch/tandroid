// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vl0 implements Runnable {
    public boolean a;
    public int b;
    public int c;
    public final /* synthetic */ wl0 d;

    public vl0(wl0 wl0Var) {
        this.d = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        wl0 wl0Var = this.d;
        Paint paint = wl0Var.w;
        if (wl0Var.f == null) {
            wl0Var.f = new Bitmap[2];
            wl0Var.i = new Canvas[2];
        }
        int i = (int) (this.b / 15.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = (int) ((i2 == 0 ? wl0Var.s : this.c) / 15.0f);
            Bitmap bitmap2 = wl0Var.f[i2];
            if (bitmap2 != null && ((bitmap2.getHeight() != i3 || wl0Var.f[i2].getWidth() != i) && (bitmap = wl0Var.f[i2]) != null)) {
                bitmap.recycle();
                wl0Var.f[i2] = null;
            }
            System.currentTimeMillis();
            Bitmap[] bitmapArr = wl0Var.f;
            if (bitmapArr[i2] == null) {
                try {
                    bitmapArr[i2] = Bitmap.createBitmap(i, i3, Bitmap.Config.ARGB_8888);
                    wl0Var.i[i2] = new Canvas(wl0Var.f[i2]);
                    wl0Var.i[i2].scale(i / wl0Var.e[i2].getWidth(), i3 / wl0Var.e[i2].getHeight());
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
            }
            Bitmap[] bitmapArr2 = wl0Var.f;
            if (i2 == 1) {
                bitmapArr2[i2].eraseColor(brb.v0(brb.d6, wl0Var.y));
            } else {
                bitmapArr2[i2].eraseColor(0);
            }
            paint.setAlpha(op7.d4);
            Utilities.stackBlurBitmap(wl0Var.e[i2], 15);
            Canvas canvas = wl0Var.i[i2];
            if (canvas != null) {
                canvas.drawBitmap(wl0Var.e[i2], 0.0f, 0.0f, paint);
            }
            if (this.a) {
                return;
            } else {
                i2++;
            }
        }
        hm.c3(new f00(this, (byte) 12));
    }
}
