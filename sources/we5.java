// default package

import android.widget.LinearLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class we5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ uz7 b;
    public final /* synthetic */ se5 c;
    public final /* synthetic */ te5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we5(LaunchActivity launchActivity, uz7 uz7Var, se5 se5Var, te5 te5Var) {
        super(launchActivity);
        this.b = uz7Var;
        this.c = se5Var;
        this.d = te5Var;
        this.a = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a = true;
        uz7 uz7Var = this.b;
        uz7Var.setItemCount(5);
        se5 se5Var = this.c;
        se5Var.setItemCount(5);
        te5 te5Var = this.d;
        te5Var.setItemCount(5);
        uz7Var.getLayoutParams().height = bm.M(54.0f) * 5;
        se5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        te5Var.getLayoutParams().height = bm.M(54.0f) * 5;
        this.a = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }
}
