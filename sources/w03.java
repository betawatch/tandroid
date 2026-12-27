// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w03 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w03(c13 c13Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = c13Var;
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
                g13 g13Var = ((c13) obj2).a;
                if (g13Var.w != null && g13Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        g13Var.l.F(g13Var.W);
                    } else if (intValue == 1) {
                        g13Var.l.x(g13Var.W);
                    } else if (intValue == 2) {
                        g13Var.l.x(null);
                    } else if (intValue == 3) {
                        g13Var.l.K(g13Var.W);
                    } else if (intValue == 4) {
                        g13Var.l.u(g13Var.W);
                    } else if (intValue == 5) {
                        c57.e0(g13Var.r).d(2, g13Var.b0, g13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    g13Var.d();
                    break;
                }
                break;
            case 1:
                m91 m91Var = (m91) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, z ? "lastseen" : "readtime"));
                    m91Var.dismiss();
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
                qr8 qr8Var = (qr8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((t0b) qr8Var.b).h.p();
                }
                runnable4.run();
                break;
        }
    }

    public /* synthetic */ w03(qr8 qr8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = qr8Var;
        this.b = z;
        this.d = runnable;
    }

    public /* synthetic */ w03(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
