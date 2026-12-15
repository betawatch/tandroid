// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                i62Var.e0();
                break;
            case 1:
                i62Var.r0();
                break;
            case 2:
                double[] dArr = i62Var.d.z4;
                i62Var.w0(dArr[0], dArr[1]);
                break;
            case 4:
                i62Var.getClass();
                bm.f3(new w52(i62Var, (byte) 7));
                break;
            case 5:
                rj6 rj6Var = i62Var.f0;
                i62Var.s0();
                if (!i62Var.C0) {
                    v65 v65Var = i62Var.V;
                    if (v65Var != null && (location = i62Var.A0) != null) {
                        location.setLatitude(((mq5) v65Var.d().b).a);
                        i62Var.A0.setLongitude(((mq5) i62Var.V.d().b).b);
                    }
                    rj6Var.L(i62Var.A0);
                    rj6Var.H();
                    break;
                } else {
                    i62Var.C0 = false;
                    break;
                }
                break;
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
                i62Var.s0();
                break;
            case 8:
                i62Var.w0(0.0d, 0.0d);
                break;
            default:
                i62Var.o();
                i62Var.invalidate();
                break;
        }
    }
}
