// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vh6 {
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
            View view3 = ((pp9) this.k.get(i2)).a;
            bp9 bp9Var = (bp9) view3.getLayoutParams();
            if (view3 != view && !bp9Var.a.j() && (a = (bp9Var.a() - this.d) * this.e) >= 0 && a < i) {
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
            this.d = ((bp9) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(mp9 mp9Var) {
        int i = this.d;
        return i >= 0 && i < mp9Var.b();
    }

    public final View c(vl2 vl2Var) {
        List list = this.k;
        if (list == null) {
            View view = vl2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((pp9) this.k.get(i)).a;
            bp9 bp9Var = (bp9) view2.getLayoutParams();
            if (!bp9Var.a.j() && this.d == bp9Var.a()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
