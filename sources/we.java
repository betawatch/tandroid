// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ zmc e;
    public final /* synthetic */ long f;

    public /* synthetic */ we(int i, long j, long j2, zmc zmcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = zmcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ayb s83Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = e7b.v(i, false).m().amount;
                long j2 = this.c;
                zmc zmcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    zmcVar.a(Long.valueOf(j3));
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
                        ayb aybVar = s83Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new z8b(v0, aybVar, j2, 13, si3.r(i, j4), new qf(zmcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    s83Var = new s83();
                    ayb aybVar2 = s83Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                we weVar = new we(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!e7b.v(i2, false).e) {
                    e7b v = e7b.v(i2, false);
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
