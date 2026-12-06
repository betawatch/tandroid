// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zb6 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ ac6 b;

    public zb6(ac6 ac6Var) {
        this.b = ac6Var;
        a();
    }

    public final void a() {
        u67 u67Var = this.b.c;
        y67 y67Var = u67Var.v;
        if (y67Var != null) {
            u67Var.i();
            ArrayList arrayList = u67Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((y67) arrayList.get(i)) == y67Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final y67 getItem(int i) {
        u67 u67Var = this.b.c;
        u67Var.i();
        ArrayList arrayList = u67Var.j;
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (y67) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        u67 u67Var = this.b.c;
        u67Var.i();
        int size = u67Var.j.size();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((q77) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
