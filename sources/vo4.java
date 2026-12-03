// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vo4 extends ArrayAdapter {
    public final /* synthetic */ bp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo4(bp4 bp4Var, Context context) {
        super(context, 0);
        this.a = bp4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        bp4 bp4Var = this.a;
        ap4 ap4Var = bp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = bp4Var.I.getWidth();
        if (view != null) {
            int i2 = ap4Var.b;
            dp4.e(view, menuItem, ap4Var.e.Q.j != null);
        } else {
            dp4 dp4Var = ap4Var.e.Q;
            Context context = ap4Var.d;
            qo4 qo4Var = dp4.p;
            view = dp4Var.b(context, menuItem, true, false, false);
            int i3 = ap4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
