// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class z9g implements uo4 {
    public final /* synthetic */ Context a;

    public z9g(Context context) {
        this.a = context;
    }

    @Override // uo4
    public final void a() {
        x xVar = x.w;
        synchronized (xVar.a) {
            xVar.l = false;
        }
        xVar.b.removeCallbacks(xVar.v);
        xVar.b.postDelayed(xVar.v, 30000L);
    }

    @Override // uo4
    public final void b() {
        Utilities.e.b(new wg1(this.a, (byte) 29));
    }
}
