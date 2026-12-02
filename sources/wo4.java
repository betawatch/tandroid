// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wo4 extends ArrayAdapter {
    public final /* synthetic */ cp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo4(cp4 cp4Var, Context context) {
        super(context, 0);
        this.a = cp4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        cp4 cp4Var = this.a;
        bp4 bp4Var = cp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = cp4Var.I.getWidth();
        if (view != null) {
            int i2 = bp4Var.b;
            ep4.e(view, menuItem, bp4Var.e.Q.j != null);
        } else {
            ep4 ep4Var = bp4Var.e.Q;
            Context context = bp4Var.d;
            ro4 ro4Var = ep4.p;
            view = ep4Var.b(context, menuItem, true, false, false);
            int i3 = bp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
