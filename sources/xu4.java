// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xu4 extends ArrayAdapter {
    public final /* synthetic */ dv4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu4(dv4 dv4Var, Context context) {
        super(context, 0);
        this.a = dv4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        dv4 dv4Var = this.a;
        cv4 cv4Var = dv4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = dv4Var.I.getWidth();
        if (view != null) {
            int i2 = cv4Var.b;
            fv4.e(view, menuItem, cv4Var.e.Q.j != null);
        } else {
            fv4 fv4Var = cv4Var.e.Q;
            Context context = cv4Var.d;
            ru4 ru4Var = fv4.p;
            view = fv4Var.b(context, menuItem, true, false, false);
            int i3 = cv4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
