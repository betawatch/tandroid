// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xk implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xk(Object obj, Object obj2, byte b) {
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
                ps0 ps0Var = (ps0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                ps0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += pl.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - ps0Var.r) >= 0.02f) {
                        ps0Var.r = f2;
                        ps0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                ko6 ko6Var = (ko6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                ko6Var.h = false;
                if (!ko6Var.i && i == 0) {
                    ko6Var.f = ko6Var.e;
                    ko6Var.e = bitmap2;
                    ko6Var.a.run();
                    break;
                }
                break;
        }
    }
}
