// default package

import android.content.Context;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yv1 extends LinearLayout {
    public final zv1[] a;

    public yv1(Context context) {
        super(context);
        this.a = new zv1[2];
    }

    public final void a(cs1 cs1Var, LinearLayout.LayoutParams layoutParams) {
        int childCount = getChildCount();
        if (childCount < 2) {
            this.a[childCount] = cs1Var;
            addView(cs1Var, layoutParams);
        }
    }

    public zv1[] getButtons() {
        return this.a;
    }
}
