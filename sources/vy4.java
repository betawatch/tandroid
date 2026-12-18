// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ TL_fragment.TL_collectibleInfo c;

    public /* synthetic */ vy4(Context context, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = context;
        this.c = tL_collectibleInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                l21.u(this.b, this.c.url);
                break;
            default:
                l21.u(this.b, this.c.url);
                break;
        }
    }
}
