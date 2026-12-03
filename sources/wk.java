// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wk(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                zArr[0] = i == 0;
                countDownLatch.countDown();
                break;
            case 1:
                os0 os0Var = (os0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                os0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += ol.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - os0Var.r) >= 0.02f) {
                        os0Var.r = f2;
                        os0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                io6 io6Var = (io6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                io6Var.h = false;
                if (!io6Var.i && i == 0) {
                    io6Var.f = io6Var.e;
                    io6Var.e = bitmap2;
                    io6Var.a.run();
                    break;
                }
                break;
        }
    }
}
