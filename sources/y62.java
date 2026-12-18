// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k72 b;

    public /* synthetic */ y62(k72 k72Var, byte b) {
        this.a = b;
        this.b = k72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
            case 3:
                k72Var.d0();
                break;
            case 1:
                k72Var.q0();
                break;
            case 2:
                double[] dArr = k72Var.d.C4;
                k72Var.v0(dArr[0], dArr[1]);
                break;
            case 4:
                k72Var.getClass();
                cm.f3(new y62(k72Var, (byte) 7));
                break;
            case 5:
                wo6 wo6Var = k72Var.i0;
                k72Var.r0();
                if (!k72Var.F0) {
                    jb5 jb5Var = k72Var.b0;
                    if (jb5Var != null && (location = k72Var.D0) != null) {
                        location.setLatitude(((ev5) jb5Var.d().b).a);
                        k72Var.D0.setLongitude(((ev5) k72Var.b0.d().b).b);
                    }
                    wo6Var.L(k72Var.D0);
                    wo6Var.H();
                    break;
                } else {
                    k72Var.F0 = false;
                    break;
                }
                break;
            case 6:
                View view = k72Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = k72Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                k72Var.r0();
                break;
            case 8:
                k72Var.v0(0.0d, 0.0d);
                break;
            default:
                k72Var.o();
                k72Var.invalidate();
                break;
        }
    }
}
