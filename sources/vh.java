// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ubf e;
    public final /* synthetic */ long f;

    public /* synthetic */ vh(int i, long j, long j2, ubf ubfVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = ubfVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ule y73Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                vh vhVar = new vh(i, this.c, this.d, this.e, this.f, (byte) 1);
                if (!h7b.v(i, false).e) {
                    h7b v = h7b.v(i, false);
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
                long j = h7b.v(i2, false).m().amount;
                long j2 = this.c;
                ubf ubfVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    ubfVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = nm.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.s0().W0()) {
                        if (T == null) {
                            y73Var = null;
                        } else if (!T.hasShownSheet()) {
                            y73Var = T.getResourceProvider();
                        }
                        ule uleVar = y73Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new a9b(v0, uleVar, j2, 13, gj3.r(i2, j4), new lg(ubfVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    y73Var = new y73();
                    ule uleVar2 = y73Var;
                    if (v0 == null) {
                    }
                }
                break;
        }
    }
}
