// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ xkc e;
    public final /* synthetic */ long f;

    public /* synthetic */ ve(int i, long j, long j2, xkc xkcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = xkcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ewb e83Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = o5b.v(i, false).m().amount;
                long j2 = this.c;
                xkc xkcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    xkcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = am.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            e83Var = null;
                        } else if (!S.hasShownSheet()) {
                            e83Var = S.getResourceProvider();
                        }
                        ewb ewbVar = e83Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new i7b(v0, ewbVar, j2, 13, fi3.r(i, j4), new pf(xkcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    e83Var = new e83();
                    ewb ewbVar2 = e83Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                ve veVar = new ve(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!o5b.v(i2, false).e) {
                    o5b v = o5b.v(i2, false);
                    v.e = false;
                    v.n(veVar, false, true);
                    v.e = true;
                    break;
                } else {
                    veVar.run();
                    break;
                }
        }
    }
}
