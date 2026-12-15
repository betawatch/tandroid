// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ cnc e;
    public final /* synthetic */ long f;

    public /* synthetic */ we(int i, long j, long j2, cnc cncVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = cncVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cyb s83Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = g7b.v(i, false).m().amount;
                long j2 = this.c;
                cnc cncVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    cncVar.a(Long.valueOf(j3));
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
                        cyb cybVar = s83Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new b9b(v0, cybVar, j2, 13, si3.r(i, j4), new qf(cncVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    s83Var = new s83();
                    cyb cybVar2 = s83Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                we weVar = new we(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!g7b.v(i2, false).e) {
                    g7b v = g7b.v(i2, false);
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
