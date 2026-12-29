// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wq4 extends ArrayAdapter {
    public final /* synthetic */ cr4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq4(cr4 cr4Var, Context context) {
        super(context, 0);
        this.a = cr4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        cr4 cr4Var = this.a;
        br4 br4Var = cr4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = cr4Var.I.getWidth();
        if (view != null) {
            int i2 = br4Var.b;
            er4.e(view, menuItem, br4Var.e.Q.j != null);
        } else {
            er4 er4Var = br4Var.e.Q;
            Context context = br4Var.d;
            qq4 qq4Var = er4.p;
            view = er4Var.b(context, menuItem, true, false, false);
            int i3 = br4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
