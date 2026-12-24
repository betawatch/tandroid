// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yqd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zqd b;

    public /* synthetic */ yqd(zqd zqdVar, byte b) {
        this.a = b;
        this.b = zqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rqd a;
        byte b = this.a;
        zqd zqdVar = this.b;
        switch (b) {
            case 0:
                if (zqdVar.w != 0) {
                    zqdVar.i(false);
                    break;
                }
                break;
            default:
                int i = zqdVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    zqdVar.K = i2;
                    if (i2 == 0) {
                        if (zqdVar.L) {
                            a = zqdVar.r;
                        } else {
                            View view = zqdVar.I;
                            RectF rectF = ppd.e;
                            WeakHashMap weakHashMap = m4d.a;
                            a = ppd.a(f4d.a(view), view, view.getRootView());
                        }
                        zqdVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
