// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h62 b;

    public /* synthetic */ w52(h62 h62Var, byte b) {
        this.a = b;
        this.b = h62Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        h62 h62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                h62Var.d0();
                break;
            case 1:
                h62Var.q0();
                break;
            case 2:
                double[] dArr = h62Var.d.z4;
                h62Var.v0(dArr[0], dArr[1]);
                break;
            case 4:
                h62Var.getClass();
                ul.e3(new w52(h62Var, (byte) 7));
                break;
            case 5:
                mh6 mh6Var = h62Var.f0;
                h62Var.r0();
                if (!h62Var.C0) {
                    w45 w45Var = h62Var.V;
                    if (w45Var != null && (location = h62Var.A0) != null) {
                        location.setLatitude(((jo5) w45Var.d().b).a);
                        h62Var.A0.setLongitude(((jo5) h62Var.V.d().b).b);
                    }
                    mh6Var.L(h62Var.A0);
                    mh6Var.H();
                    break;
                } else {
                    h62Var.C0 = false;
                    break;
                }
            case 6:
                View view = h62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = h62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                h62Var.r0();
                break;
            case 8:
                h62Var.v0(0.0d, 0.0d);
                break;
            default:
                h62Var.d.e.g();
                h62Var.invalidate();
                break;
        }
    }
}
