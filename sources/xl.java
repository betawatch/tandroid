// default package

import android.graphics.Bitmap;
import android.view.PixelCopy;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xl(Object obj, Object obj2, byte b) {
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
                ws0 ws0Var = (ws0) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                ws0Var.getClass();
                if (i == 0) {
                    float f = 0.0f;
                    for (int i2 = 0; i2 < 16; i2++) {
                        for (int i3 = 0; i3 < 4; i3++) {
                            f += pm.B(bitmap.getPixel(i2, i3));
                        }
                    }
                    float f2 = f / 64.0f;
                    bitmap.recycle();
                    if (Math.abs(f2 - ws0Var.r) >= 0.02f) {
                        ws0Var.r = f2;
                        ws0Var.checkSystemBarColors();
                        break;
                    }
                }
                break;
            default:
                gm6 gm6Var = (gm6) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                gm6Var.h = false;
                if (!gm6Var.i && i == 0) {
                    gm6Var.f = gm6Var.e;
                    gm6Var.e = bitmap2;
                    gm6Var.a.run();
                    break;
                }
                break;
        }
    }
}
