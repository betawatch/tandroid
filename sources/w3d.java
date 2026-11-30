// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class w3d implements gp4 {
    public final /* synthetic */ Context a;

    public w3d(Context context) {
        this.a = context;
    }

    @Override // gp4
    public final void a() {
        x xVar = x.v;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.u);
        xVar.b.postDelayed(xVar.u, 30000L);
    }

    @Override // gp4
    public final void b() {
        Utilities.e.c(new zf1(this.a, (byte) 29));
    }
}
