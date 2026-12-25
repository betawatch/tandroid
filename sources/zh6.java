// default package

import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zh6 {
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
            View view3 = ((vo9) this.k.get(i2)).a;
            ho9 ho9Var = (ho9) view3.getLayoutParams();
            if (view3 != view && !ho9Var.a.j() && (a = (ho9Var.a() - this.d) * this.e) >= 0 && a < i) {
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
            this.d = ((ho9) view2.getLayoutParams()).a();
        }
    }

    public final boolean b(so9 so9Var) {
        int i = this.d;
        return i >= 0 && i < so9Var.b();
    }

    public final View c(cm2 cm2Var) {
        List list = this.k;
        if (list == null) {
            View view = cm2Var.k(this.d, Long.MAX_VALUE).a;
            this.d += this.e;
            return view;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view2 = ((vo9) this.k.get(i)).a;
            ho9 ho9Var = (ho9) view2.getLayoutParams();
            if (!ho9Var.a.j() && this.d == ho9Var.a()) {
                a(view2);
                return view2;
            }
        }
        return null;
    }
}
