// default package

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vq4 extends ArrayAdapter {
    public final /* synthetic */ br4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq4(br4 br4Var, Context context) {
        super(context, 0);
        this.a = br4Var;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        br4 br4Var = this.a;
        ar4 ar4Var = br4Var.q;
        MenuItem menuItem = (MenuItem) getItem(i);
        int width = br4Var.I.getWidth();
        if (view != null) {
            int i2 = ar4Var.b;
            dr4.e(view, menuItem, ar4Var.e.Q.j != null);
        } else {
            dr4 dr4Var = ar4Var.e.Q;
            Context context = ar4Var.d;
            pq4 pq4Var = dr4.p;
            view = dr4Var.b(context, menuItem, true, false, false);
            int i3 = ar4Var.c;
            view.setPadding(i3, 0, i3, 0);
        }
        view.setMinimumWidth(width);
        return view;
    }
}
