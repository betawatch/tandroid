// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp3 b;

    public /* synthetic */ yn3(xp3 xp3Var, byte b) {
        this.a = b;
        this.b = xp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                xp3Var.d.f();
                break;
            case 1:
                yp3 yp3Var = xp3Var.O;
                up3 up3Var = xp3Var.a;
                if (up3Var != null && up3Var.getScrollState() == 0 && xp3Var.a.getChildCount() > 0 && xp3Var.a.getLayoutManager() != null) {
                    boolean z = xp3Var.s == 0 && yp3Var.F3() && xp3Var.w == 2;
                    float f = yp3Var.R;
                    vh6 vh6Var = (vh6) xp3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < xp3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(xp3Var.a.getChildAt(i4));
                        View childAt = xp3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - xp3Var.a.getPaddingTop();
                        if (yp3Var.O) {
                            f = 0.0f;
                        }
                        if (xp3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((xp3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            vh6Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                xp3Var.d.S(xp3Var.M);
                xp3Var.O.U = true;
                up3 up3Var2 = xp3Var.a;
                up3Var2.n3 = true;
                xp3Var.L = false;
                up3Var2.invalidate();
                break;
        }
    }
}
