// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xbg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ybg b;

    public /* synthetic */ xbg(ybg ybgVar, byte b) {
        this.a = b;
        this.b = ybgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qbg a;
        byte b = this.a;
        ybg ybgVar = this.b;
        switch (b) {
            case 0:
                if (ybgVar.w != 0) {
                    ybgVar.i(false);
                    break;
                }
                break;
            default:
                int i = ybgVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    ybgVar.K = i2;
                    if (i2 == 0) {
                        if (ybgVar.L) {
                            a = ybgVar.r;
                        } else {
                            View view = ybgVar.I;
                            RectF rectF = oag.e;
                            WeakHashMap weakHashMap = fqf.a;
                            a = oag.a(ypf.a(view), view, view.getRootView());
                        }
                        ybgVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
