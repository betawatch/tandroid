// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ cqc e;
    public final /* synthetic */ long f;

    public /* synthetic */ we(int i, long j, long j2, cqc cqcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = cqcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        k0c n83Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = a9b.v(i, false).m().amount;
                long j2 = this.c;
                cqc cqcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    cqcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = bm.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.s0().W0()) {
                        if (T == null) {
                            n83Var = null;
                        } else if (!T.hasShownSheet()) {
                            n83Var = T.getResourceProvider();
                        }
                        k0c k0cVar = n83Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new uab(v0, k0cVar, j2, 13, qi3.r(i, j4), new qf(cqcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    n83Var = new n83();
                    k0c k0cVar2 = n83Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                we weVar = new we(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!a9b.v(i2, false).e) {
                    a9b v = a9b.v(i2, false);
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
