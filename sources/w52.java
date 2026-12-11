// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i62 b;

    public /* synthetic */ w52(i62 i62Var, byte b) {
        this.a = b;
        this.b = i62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        i62 i62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                i62Var.d0();
                break;
            case 1:
                i62Var.q0();
                break;
            case 2:
                double[] dArr = i62Var.d.z4;
                i62Var.v0(dArr[0], dArr[1]);
                break;
            case 4:
                i62Var.getClass();
                am.f3(new w52(i62Var, (byte) 7));
                break;
            case 5:
                qi6 qi6Var = i62Var.f0;
                i62Var.r0();
                if (!i62Var.C0) {
                    a65 a65Var = i62Var.V;
                    if (a65Var != null && (location = i62Var.A0) != null) {
                        location.setLatitude(((mp5) a65Var.d().b).a);
                        i62Var.A0.setLongitude(((mp5) i62Var.V.d().b).b);
                    }
                    qi6Var.L(i62Var.A0);
                    qi6Var.H();
                    break;
                } else {
                    i62Var.C0 = false;
                    break;
                }
            case 6:
                View view = i62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = i62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                i62Var.r0();
                break;
            case 8:
                i62Var.v0(0.0d, 0.0d);
                break;
            default:
                i62Var.d.e.g();
                i62Var.invalidate();
                break;
        }
    }
}
