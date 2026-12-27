// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qhe e;
    public final /* synthetic */ long f;

    public /* synthetic */ xf(int i, long j, long j2, qhe qheVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = qheVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        krd ua3Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = sgb.v(i, false).m().amount;
                long j2 = this.c;
                qhe qheVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    qheVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = an.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.s0().W0()) {
                        if (T == null) {
                            ua3Var = null;
                        } else if (!T.hasShownSheet()) {
                            ua3Var = T.getResourceProvider();
                        }
                        krd krdVar = ua3Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new lib(v0, krdVar, j2, 13, dm3.r(i, j4), new qg(qheVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    ua3Var = new ua3();
                    krd krdVar2 = ua3Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                xf xfVar = new xf(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!sgb.v(i2, false).e) {
                    sgb v = sgb.v(i2, false);
                    v.e = false;
                    v.n(xfVar, false, true);
                    v.e = true;
                    break;
                } else {
                    xfVar.run();
                    break;
                }
        }
    }
}
