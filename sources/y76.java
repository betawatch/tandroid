// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class y76 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int b;
        int size = this.k.size();
        View view2 = null;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((zc9) this.k.get(i2)).a;
            lc9 lc9Var = (lc9) view3.getLayoutParams();
            if (view3 != view && !lc9Var.a.j() && (b = (lc9Var.b() - this.d) * this.e) >= 0 && b < i) {
                view2 = view3;
                if (b == 0) {
                    break;
                } else {
                    i = b;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((lc9) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(wc9 wc9Var) {
        int i = this.d;
        return i >= 0 && i < wc9Var.b();
    }

    public final View c(qi2 qi2Var) {
        List list = this.k;
        if (list == null) {
            View view = qi2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((zc9) this.k.get(i)).a;
            lc9 lc9Var = (lc9) view2.getLayoutParams();
            if (!lc9Var.a.j() && this.d == lc9Var.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
