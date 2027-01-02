// default package

import android.location.Location;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k42 b;

    public /* synthetic */ y32(k42 k42Var, byte b) {
        this.a = b;
        this.b = k42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Location location;
        byte b = this.a;
        k42 k42Var = this.b;
        switch (b) {
            case 0:
            case 3:
                k42Var.d0();
                break;
            case 1:
                k42Var.r0();
                break;
            case 2:
                double[] dArr = k42Var.d.C4;
                k42Var.w0(dArr[0], dArr[1]);
                break;
            case 4:
                k42Var.getClass();
                pm.h3(new y32(k42Var, (byte) 7));
                break;
            case 5:
                re6 re6Var = k42Var.i0;
                k42Var.s0();
                if (!k42Var.F0) {
                    t35 t35Var = k42Var.b0;
                    if (t35Var != null && (location = k42Var.D0) != null) {
                        location.setLatitude(((ll5) t35Var.d().b).a);
                        k42Var.D0.setLongitude(((ll5) k42Var.b0.d().b).b);
                    }
                    re6Var.L(k42Var.D0);
                    re6Var.H();
                    break;
                } else {
                    k42Var.F0 = false;
                    break;
                }
                break;
            case 6:
                View view = k42Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    break;
                }
                break;
            case 7:
                View view2 = k42Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                k42Var.s0();
                break;
            case 8:
                k42Var.w0(0.0d, 0.0d);
                break;
            default:
                k42Var.o();
                k42Var.invalidate();
                break;
        }
    }
}
