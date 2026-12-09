// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ glc e;
    public final /* synthetic */ long f;

    public /* synthetic */ we(int i, long j, long j2, glc glcVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = glcVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        iwb g83Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                long j = s5b.v(i, false).m().amount;
                long j2 = this.c;
                glc glcVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    glcVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = bm.v0();
                    e S = LaunchActivity.S();
                    if (!PhotoViewer.r0().V0()) {
                        if (S == null) {
                            g83Var = null;
                        } else if (!S.hasShownSheet()) {
                            g83Var = S.getResourceProvider();
                        }
                        iwb iwbVar = g83Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new m7b(v0, iwbVar, j2, 13, gi3.r(i, j4), new qf(glcVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    g83Var = new g83();
                    iwb iwbVar2 = g83Var;
                    if (v0 == null) {
                    }
                }
                break;
            default:
                int i2 = this.b;
                we weVar = new we(i2, this.c, this.d, this.e, this.f, (byte) 0);
                if (!s5b.v(i2, false).e) {
                    s5b v = s5b.v(i2, false);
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
