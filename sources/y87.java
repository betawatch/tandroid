// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y87 extends su3 {
    public final byte E;
    public k87 F;
    public l87 G;
    public final byte y;

    public y87(Context context, boolean z) {
        super(context, z);
        if (1 == x87.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
        } else {
            this.y = (byte) 22;
            this.E = (byte) 21;
        }
    }

    @Override // su3, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        e87 e87Var;
        int i;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                e87Var = (e87) headerViewListAdapter.getWrappedAdapter();
            } else {
                e87Var = (e87) adapter;
                i = 0;
            }
            l87 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= e87Var.getCount()) ? null : e87Var.getItem(i2);
            l87 l87Var = this.G;
            if (l87Var != item) {
                h87 h87Var = e87Var.a;
                if (l87Var != null) {
                    this.F.j(h87Var, l87Var);
                }
                this.G = item;
                if (item != null) {
                    this.F.t(h87Var, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (i == this.E) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (e87) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (e87) adapter).a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(k87 k87Var) {
        this.F = k87Var;
    }

    @Override // su3, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
