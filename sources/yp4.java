// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yp4 extends ArrayAdapter {
    public final /* synthetic */ eq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp4(eq4 eq4Var, Context context) {
        super(context, 0);
        this.a = eq4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        eq4 eq4Var = this.a;
        dq4 dq4Var = eq4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = eq4Var.I.getWidth();
        if (view != null) {
            int i2 = dq4Var.b;
            gq4.e(view, menuItem, dq4Var.e.Q.j != null);
        } else {
            gq4 gq4Var = dq4Var.e.Q;
            Context context = dq4Var.d;
            sp4 sp4Var = gq4.p;
            view = gq4Var.b(context, menuItem, true, false, false);
            int i3 = dq4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
