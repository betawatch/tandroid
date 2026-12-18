// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ yvc e;
    public final /* synthetic */ long f;

    public /* synthetic */ xe(int i, long j, long j2, yvc yvcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = yvcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        f6c y93Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = afb.v(i, false).m().amount;
                long j2 = this.c;
                yvc yvcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    yvcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = cm.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.q0().V0()) {
                        if (S == null) {
                            y93Var = null;
                        } else if (!S.hasShownSheet()) {
                            y93Var = S.getResourceProvider();
                        }
                        f6c f6cVar = y93Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new ugb(v0, f6cVar, j2, 13, gl3.r(i, j4), new rf(yvcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    y93Var = new y93();
                    f6c f6cVar2 = y93Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                xe xeVar = new xe(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!afb.v(i2, false).e) {
                    afb v = afb.v(i2, false);
                    v.e = false;
                    v.n(xeVar, false, true);
                    v.e = true;
                    break;
                } else {
                    xeVar.run();
                    break;
                }
        }
    }
}
