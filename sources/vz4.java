// default package

import android.app.Activity;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ TL_fragment.TL_collectibleInfo c;

    public /* synthetic */ vz4(Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = activity;
        this.c = tL_collectibleInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                g31.u(this.b, this.c.url);
                break;
            default:
                g31.u(this.b, this.c.url);
                break;
        }
    }
}
