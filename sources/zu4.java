// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zu4 extends ArrayAdapter {
    public final /* synthetic */ fv4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu4(fv4 fv4Var, Context context) {
        super(context, 0);
        this.a = fv4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        fv4 fv4Var = this.a;
        ev4 ev4Var = fv4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = fv4Var.I.getWidth();
        if (view != null) {
            int i2 = ev4Var.b;
            hv4.e(view, menuItem, ev4Var.e.Q.j != null);
        } else {
            hv4 hv4Var = ev4Var.e.Q;
            Context context = ev4Var.d;
            tu4 tu4Var = hv4.p;
            view = hv4Var.b(context, menuItem, true, false, false);
            int i3 = ev4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
