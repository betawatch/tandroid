// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xo4 extends ArrayAdapter {
    public final /* synthetic */ dp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo4(dp4 dp4Var, Context context) {
        super(context, 0);
        this.a = dp4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        dp4 dp4Var = this.a;
        cp4 cp4Var = dp4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = dp4Var.I.getWidth();
        if (view != null) {
            int i2 = cp4Var.b;
            fp4.e(view, menuItem, cp4Var.e.Q.j != null);
        } else {
            fp4 fp4Var = cp4Var.e.Q;
            Context context = cp4Var.d;
            so4 so4Var = fp4.p;
            view = fp4Var.b(context, menuItem, true, false, false);
            int i3 = cp4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
