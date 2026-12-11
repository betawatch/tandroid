// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public /* synthetic */ xr4(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                if (z7cVar.getParentLayout() != null) {
                    z7cVar.I = true;
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", z7cVar.a);
                    hw1 hw1Var = new hw1(bundle);
                    hw1Var.Ma = true;
                    z7cVar.presentFragment(hw1Var);
                    break;
                }
                break;
            case 1:
                z7cVar.z0();
                z7cVar.D0();
                break;
            case 2:
                z7cVar.z0();
                break;
            case 3:
                z7cVar.T0(true);
                break;
            case 4:
                z7cVar.B0 = null;
                z7cVar.a1(true, false);
                break;
            case 5:
                z7cVar.finishPreviewFragment();
                break;
            default:
                z7cVar.O.postOnAnimation(new xr4(z7cVar, (byte) 2));
                break;
        }
    }
}
