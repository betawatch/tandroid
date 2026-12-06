// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl3 b;

    public /* synthetic */ xj3(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 1;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                wl3Var.d.f();
                break;
            case 1:
                xl3 xl3Var = wl3Var.L;
                tl3 tl3Var = wl3Var.a;
                if (tl3Var != null && tl3Var.getScrollState() == 0 && wl3Var.a.getChildCount() > 0 && wl3Var.a.getLayoutManager() != null) {
                    boolean z = wl3Var.s == 0 && xl3Var.x3() && wl3Var.w == 2;
                    float f = xl3Var.O;
                    l96 l96Var = (l96) wl3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i3 = -1;
                    for (int i4 = 0; i4 < wl3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(wl3Var.a.getChildAt(i4));
                        View childAt = wl3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - wl3Var.a.getPaddingTop();
                        if (xl3Var.L) {
                            f = 0.0f;
                        }
                        if (wl3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((wl3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            l96Var.g1(i, (int) top);
                            break;
                        }
                    }
                }
                break;
            default:
                wl3Var.d.S(wl3Var.J);
                wl3Var.L.R = true;
                tl3 tl3Var2 = wl3Var.a;
                tl3Var2.l3 = true;
                wl3Var.I = false;
                tl3Var2.invalidate();
                break;
        }
    }
}
