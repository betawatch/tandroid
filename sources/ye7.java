// default package

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ye7 extends BaseAdapter {
    public final bf7 a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public ye7(bf7 bf7Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = bf7Var;
        this.f = i;
        a();
    }

    public final void a() {
        bf7 bf7Var = this.a;
        ff7 ff7Var = bf7Var.v;
        if (ff7Var != null) {
            bf7Var.i();
            ArrayList arrayList = bf7Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ff7) arrayList.get(i)) == ff7Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ff7 getItem(int i) {
        ArrayList l;
        boolean z = this.d;
        bf7 bf7Var = this.a;
        if (z) {
            bf7Var.i();
            l = bf7Var.j;
        } else {
            l = bf7Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ff7) l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList l;
        boolean z = this.d;
        bf7 bf7Var = this.a;
        if (z) {
            bf7Var.i();
            l = bf7Var.j;
        } else {
            l = bf7Var.l();
        }
        return this.b < 0 ? l.size() : l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        xf7 xf7Var = (xf7) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        xf7Var.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
