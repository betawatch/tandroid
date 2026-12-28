// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ d8f e;
    public final /* synthetic */ long f;

    public /* synthetic */ vh(int i, long j, long j2, d8f d8fVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = d8fVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wie x73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                vh vhVar = new vh(i, this.c, this.d, this.e, this.f, (byte) 1);
                if (!o5b.v(i, false).e) {
                    o5b v = o5b.v(i, false);
                    v.e = false;
                    v.n(vhVar, false, true);
                    v.e = true;
                    break;
                } else {
                    vhVar.run();
                    break;
                }
            default:
                int i2 = this.b;
                long j = o5b.v(i2, false).m().amount;
                long j2 = this.c;
                d8f d8fVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    d8fVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = nm.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.s0().W0()) {
                        if (T == null) {
                            x73Var = null;
                        } else if (!T.hasShownSheet()) {
                            x73Var = T.getResourceProvider();
                        }
                        wie wieVar = x73Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new h7b(v0, wieVar, j2, 13, fj3.r(i2, j4), new lg(d8fVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    x73Var = new x73();
                    wie wieVar2 = x73Var;
                    if (v0 == null) {
                    }
                }
                break;
        }
    }
}
