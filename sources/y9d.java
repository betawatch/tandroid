// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class y9d implements qr4 {
    public final /* synthetic */ Context a;

    public y9d(Context context) {
        this.a = context;
    }

    @Override // qr4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // qr4
    public final void b() {
        Utilities.e.b(new gh1(this.a, (byte) 29));
    }
}
