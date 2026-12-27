// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y89 extends View {
    public int a;
    public int b;
    public final /* synthetic */ b99 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y89(b99 b99Var, Context context) {
        super(context);
        this.c = b99Var;
        this.a = 0;
        this.b = 0;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.b;
        ProfileActivity profileActivity = this.c.e;
        if (i3 != profileActivity.a.getMeasuredHeight()) {
            this.a = 0;
        }
        this.b = profileActivity.a.getMeasuredHeight();
        int childCount = profileActivity.a.getChildCount();
        if (childCount != profileActivity.d.e.R2) {
            setMeasuredDimension(profileActivity.a.getMeasuredWidth(), this.a);
            return;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = profileActivity.a.getChildAt(i5);
            profileActivity.a.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0 && U != profileActivity.G3) {
                i4 += profileActivity.a.getChildAt(i5).getMeasuredHeight();
            }
        }
        View view = profileActivity.fragmentView;
        int measuredHeight = (((view == null ? 0 : view.getMeasuredHeight()) - a.getCurrentActionBarHeight()) - an.m) - i4;
        if (measuredHeight > profileActivity.r2()) {
            measuredHeight = 0;
        }
        int i6 = measuredHeight > 0 ? measuredHeight : 0;
        int measuredWidth = profileActivity.a.getMeasuredWidth();
        this.a = i6;
        setMeasuredDimension(measuredWidth, i6);
    }
}
