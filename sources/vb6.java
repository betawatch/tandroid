// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vb6 {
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
        int a;
        int size = this.k.size();
        View view2 = null;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((ci9) this.k.get(i2)).a;
            oh9 oh9Var = (oh9) view3.getLayoutParams();
            if (view3 != view && !oh9Var.a.j() && (a = (oh9Var.a() - this.d) * this.e) >= 0 && a < i) {
                view2 = view3;
                if (a == 0) {
                    break;
                } else {
                    i = a;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((oh9) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(zh9 zh9Var) {
        int i = this.d;
        return i >= 0 && i < zh9Var.b();
    }

    public final View c(jj2 jj2Var) {
        List list = this.k;
        if (list == null) {
            View view = jj2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((ci9) this.k.get(i)).a;
            oh9 oh9Var = (oh9) view2.getLayoutParams();
            if (!oh9Var.a.j() && this.d == oh9Var.a()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
