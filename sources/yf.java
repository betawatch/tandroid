// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ kyc e;
    public final /* synthetic */ long f;

    public /* synthetic */ yf(int i, long j, long j2, kyc kycVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = kycVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        h8c cb3Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = ygb.v(i, false).m().amount;
                long j2 = this.c;
                kyc kycVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    kycVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = cn.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.r0().W0()) {
                        if (T == null) {
                            cb3Var = null;
                        } else if (!T.hasShownSheet()) {
                            cb3Var = T.getResourceProvider();
                        }
                        h8c h8cVar = cb3Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new sib(v0, h8cVar, j2, 13, km3.r(i, j4), new rg(kycVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    cb3Var = new cb3();
                    h8c h8cVar2 = cb3Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                yf yfVar = new yf(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!ygb.v(i2, false).e) {
                    ygb v = ygb.v(i2, false);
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
