// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wdd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xdd b;

    public /* synthetic */ wdd(xdd xddVar, byte b) {
        this.a = b;
        this.b = xddVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pdd a;
        byte b = this.a;
        xdd xddVar = this.b;
        switch (b) {
            case 0:
                if (xddVar.w != 0) {
                    xddVar.i(false);
                    break;
                }
                break;
            default:
                int i = xddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    xddVar.H = i2;
                    if (i2 == 0) {
                        if (xddVar.I) {
                            a = xddVar.r;
                        } else {
                            View view = xddVar.F;
                            RectF rectF = ncd.e;
                            WeakHashMap weakHashMap = trc.a;
                            a = ncd.a(mrc.a(view), view, view.getRootView());
                        }
                        xddVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
