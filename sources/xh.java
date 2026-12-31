// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ yjf e;
    public final /* synthetic */ long f;

    public /* synthetic */ xh(int i, long j, long j2, yjf yjfVar, long j3, byte b) {
        this.a = b;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = yjfVar;
        this.f = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wue j63Var;
        switch (this.a) {
            case 0:
                int i = this.b;
                xh xhVar = new xh(i, this.c, this.d, this.e, this.f, (byte) 1);
                if (!l0b.v(i, false).e) {
                    l0b v = l0b.v(i, false);
                    v.e = false;
                    v.n(xhVar, false, true);
                    v.e = true;
                    break;
                } else {
                    xhVar.run();
                    break;
                }
            default:
                int i2 = this.b;
                long j = l0b.v(i2, false).m().amount;
                long j2 = this.c;
                yjf yjfVar = this.e;
                long j3 = this.f;
                if (j >= j2) {
                    yjfVar.a(Long.valueOf(j3));
                    break;
                } else {
                    Activity v0 = pm.v0();
                    e T = LaunchActivity.T();
                    if (!PhotoViewer.q0().W0()) {
                        if (T == null) {
                            j63Var = null;
                        } else if (!T.hasShownSheet()) {
                            j63Var = T.getResourceProvider();
                        }
                        wue wueVar = j63Var;
                        if (v0 == null) {
                            long j4 = this.d;
                            new c2b(v0, wueVar, j2, 13, nth.r(i2, j4), new mg(yjfVar, j3, (byte) 0), j4).show();
                            break;
                        }
                    }
                    j63Var = new j63();
                    wue wueVar2 = j63Var;
                    if (v0 == null) {
                    }
                }
                break;
        }
    }
}
