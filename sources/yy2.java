// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy2 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yy2(ez2 ez2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ez2Var;
        this.d = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                iz2 iz2Var = ((ez2) obj2).a;
                if (iz2Var.w != null && iz2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        iz2Var.l.z(iz2Var.W);
                    } else if (intValue == 1) {
                        iz2Var.l.r(iz2Var.W);
                    } else if (intValue == 2) {
                        iz2Var.l.r(null);
                    } else if (intValue == 3) {
                        iz2Var.l.E(iz2Var.W);
                    } else if (intValue == 4) {
                        iz2Var.l.o(iz2Var.W);
                    } else if (intValue == 5) {
                        my6.d0(iz2Var.r).d(2, iz2Var.b0, iz2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    iz2Var.d();
                    break;
                }
                break;
            case 1:
                c81 c81Var = (c81) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    c81Var.dismiss();
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 2:
                Runnable runnable2 = (Runnable) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (!z) {
                    runnable2 = runnable3;
                }
                runnable2.run();
                break;
            default:
                o89 o89Var = (o89) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((nsa) o89Var.b).J.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ yy2(o89 o89Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = o89Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ yy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
