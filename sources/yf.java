// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ cxc e;
    public final /* synthetic */ long f;

    public /* synthetic */ yf(int i, long j, long j2, cxc cxcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = cxcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z6c ab3Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = zfb.v(i, false).m().amount;
                long j2 = this.c;
                cxc cxcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    cxcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = cn.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.r0().W0()) {
                        if (T == null) {
                            ab3Var = null;
                        } else if (!T.hasShownSheet()) {
                            ab3Var = T.getResourceProvider();
                        }
                        z6c z6cVar = ab3Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new thb(v0, z6cVar, j2, 13, im3.r(i, j4), new rg(cxcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    ab3Var = new ab3();
                    z6c z6cVar2 = ab3Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                yf yfVar = new yf(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!zfb.v(i2, false).e) {
                    zfb v = zfb.v(i2, false);
                    v.e = false;
                    v.n(yfVar, false, true);
                    v.e = true;
                    break;
                } else {
                    yfVar.run();
                    break;
                }
        }
    }
}
