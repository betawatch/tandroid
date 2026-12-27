// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ege e;
    public final /* synthetic */ long f;

    public /* synthetic */ xf(int i, long j, long j2, ege egeVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = egeVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bqd ta3Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = tfb.v(i, false).m().amount;
                long j2 = this.c;
                ege egeVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    egeVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = an.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.s0().W0()) {
                        if (T == null) {
                            ta3Var = null;
                        } else if (!T.hasShownSheet()) {
                            ta3Var = T.getResourceProvider();
                        }
                        bqd bqdVar = ta3Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new mhb(v0, bqdVar, j2, 13, cm3.r(i, j4), new qg(egeVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    ta3Var = new ta3();
                    bqd bqdVar2 = ta3Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                xf xfVar = new xf(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!tfb.v(i2, false).e) {
                    tfb v = tfb.v(i2, false);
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
