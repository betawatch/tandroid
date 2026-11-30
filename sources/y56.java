// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y56 {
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
            View view3 = ((na9) this.k.get(i2)).a;
            z99 z99Var = (z99) view3.getLayoutParams();
            if (view3 != view && !z99Var.a.j() && (b = (z99Var.b() - this.d) * this.e) >= 0 && b < i) {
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
            this.d = ((z99) view2.getLayoutParams()).b();
        }
    }

    public final boolean b(ka9 ka9Var) {
        int i = this.d;
        return i >= 0 && i < ka9Var.b();
    }

    public final View c(wh2 wh2Var) {
        List list = this.k;
        if (list == null) {
            View view = wh2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((na9) this.k.get(i)).a;
            z99 z99Var = (z99) view2.getLayoutParams();
            if (!z99Var.a.j() && this.d == z99Var.b()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
