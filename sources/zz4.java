// default package

import android.app.Activity;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ TL_fragment.TL_collectibleInfo c;

    public /* synthetic */ zz4(Activity activity, TL_fragment.TL_collectibleInfo tL_collectibleInfo, byte b) {
        this.a = b;
        this.b = activity;
        this.c = tL_collectibleInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k31.u(this.b, this.c.url);
                break;
            default:
                k31.u(this.b, this.c.url);
                break;
        }
    }
}
