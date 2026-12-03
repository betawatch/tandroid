// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class v63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public t63 e;
    public u63 f;
    public w63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                t63 t63Var = this.e;
                if (t63Var != null) {
                    cursor2.unregisterContentObserver(t63Var);
                }
                u63 u63Var = this.f;
                if (u63Var != null) {
                    cursor2.unregisterDataSetObserver(u63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                t63 t63Var2 = this.e;
                if (t63Var2 != null) {
                    cursor.registerContentObserver(t63Var2);
                }
                u63 u63Var2 = this.f;
                if (u63Var2 != null) {
                    cursor.registerDataSetObserver(u63Var2);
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
            clb clbVar = (clb) this;
            view = clbVar.s.inflate(clbVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        w63 w63Var = this.h;
        if (w63Var != null) {
            return w63Var;
        }
        w63 w63Var2 = new w63();
        w63Var2.a = this;
        this.h = w63Var2;
        return w63Var2;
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
            knb.g("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            knb.g(ep9.j(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            clb clbVar = (clb) this;
            view = clbVar.s.inflate(clbVar.n, viewGroup, false);
            view.setTag(new blb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(clbVar.F);
        }
        a(view, this.c);
        return view;
    }
}
