// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class y63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public w63 e;
    public x63 f;
    public z63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                w63 w63Var = this.e;
                if (w63Var != null) {
                    cursor2.unregisterContentObserver(w63Var);
                }
                x63 x63Var = this.f;
                if (x63Var != null) {
                    cursor2.unregisterDataSetObserver(x63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                w63 w63Var2 = this.e;
                if (w63Var2 != null) {
                    cursor.registerContentObserver(w63Var2);
                }
                x63 x63Var2 = this.f;
                if (x63Var2 != null) {
                    cursor.registerDataSetObserver(x63Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            return null;
        }
        this.c.moveToPosition(i);
        if (view == null) {
            xmb xmbVar = (xmb) this;
            view = xmbVar.s.inflate(xmbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        z63 z63Var = this.h;
        if (z63Var != null) {
            return z63Var;
        }
        z63 z63Var2 = new z63();
        z63Var2.a = this;
        this.h = z63Var2;
        return z63Var2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null && cursor.moveToPosition(i)) {
            return this.c.getLong(this.d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.a) {
            fpb.c("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            fpb.c(to9.k(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            xmb xmbVar = (xmb) this;
            view = xmbVar.s.inflate(xmbVar.n, viewGroup, false);
            view.setTag(new wmb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(xmbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
