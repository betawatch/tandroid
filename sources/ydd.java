// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ydd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zdd b;

    public /* synthetic */ ydd(zdd zddVar, byte b) {
        this.a = b;
        this.b = zddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rdd a;
        byte b = this.a;
        zdd zddVar = this.b;
        switch (b) {
            case 0:
                if (zddVar.w != 0) {
                    zddVar.i(false);
                    break;
                }
                break;
            default:
                int i = zddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    zddVar.H = i2;
                    if (i2 == 0) {
                        if (zddVar.I) {
                            a = zddVar.r;
                        } else {
                            View view = zddVar.F;
                            RectF rectF = pcd.e;
                            WeakHashMap weakHashMap = vrc.a;
                            a = pcd.a(orc.a(view), view, view.getRootView());
                        }
                        zddVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
