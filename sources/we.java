// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ xmc e;
    public final /* synthetic */ long f;

    public /* synthetic */ we(int i, long j, long j2, xmc xmcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = xmcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        yxb s83Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = d7b.v(i, false).m().amount;
                long j2 = this.c;
                xmc xmcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    xmcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = bm.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            s83Var = null;
                        } else if (!S.hasShownSheet()) {
                            s83Var = S.getResourceProvider();
                        }
                        yxb yxbVar = s83Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new y8b(v0, yxbVar, j2, 13, si3.r(i, j4), new qf(xmcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    s83Var = new s83();
                    yxb yxbVar2 = s83Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                we weVar = new we(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!d7b.v(i2, false).e) {
                    d7b v = d7b.v(i2, false);
                    v.e = false;
                    v.n(weVar, false, true);
                    v.e = true;
                    break;
                } else {
                    weVar.run();
                    break;
                }
        }
    }
}
