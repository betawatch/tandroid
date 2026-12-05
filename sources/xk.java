// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                uo6 uo6Var = (uo6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                uo6Var.h = false;
                if (!uo6Var.i && i == 0) {
                    uo6Var.f = uo6Var.e;
                    uo6Var.e = bitmap2;
                    uo6Var.a.run();
                    break;
                }
                break;
        }
    }
}
