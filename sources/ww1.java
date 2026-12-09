// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ww1 extends FrameLayout {
    public kd a;
    public uw1 b;
    public boolean c;

    public final void a(uw1 uw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = uw1Var;
            uw1Var.setVisibility(8);
            addView(uw1Var, layoutParams);
        }
    }

    public final void b(kd kdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = kdVar;
            addView(kdVar, layoutParams);
        }
    }

    public uw1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        this.c = z;
        this.a.setVisibility(z ? 8 : 0);
        this.b.setVisibility(z ? 0 : 8);
    }

    public void setEditSuggestionMode(boolean z) {
        setEditMode(z);
        if (z) {
            this.a.setVisibility(0);
        }
        this.b.a[0].setOnlyIconMode(z);
        this.b.a[1].setOnlyIconMode(z);
    }
}
