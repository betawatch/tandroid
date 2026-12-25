// default package

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class v93 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public t93 e;
    public u93 f;
    public w93 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                t93 t93Var = this.e;
                if (t93Var != null) {
                    cursor2.unregisterContentObserver(t93Var);
                }
                u93 u93Var = this.f;
                if (u93Var != null) {
                    cursor2.unregisterDataSetObserver(u93Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                t93 t93Var2 = this.e;
                if (t93Var2 != null) {
                    cursor.registerContentObserver(t93Var2);
                }
                u93 u93Var2 = this.f;
                if (u93Var2 != null) {
                    cursor.registerDataSetObserver(u93Var2);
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
            iyb iybVar = (iyb) this;
            view = iybVar.s.inflate(iybVar.r, viewGroup, false);
        }
        a(view, this.c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        w93 w93Var = this.h;
        if (w93Var != null) {
            return w93Var;
        }
        w93 w93Var2 = new w93();
        w93Var2.a = this;
        this.h = w93Var2;
        return w93Var2;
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
            qac.g("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.c.moveToPosition(i)) {
            qac.g(bxb.i(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            iyb iybVar = (iyb) this;
            view = iybVar.s.inflate(iybVar.n, viewGroup, false);
            view.setTag(new hyb(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(iybVar.I);
        }
        a(view, this.c);
        return view;
    }
}
