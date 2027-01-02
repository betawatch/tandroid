// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wu1 extends FrameLayout {
    public ke a;
    public uu1 b;
    public boolean c;

    public final void a(uu1 uu1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = uu1Var;
            uu1Var.setVisibility(8);
            addView(uu1Var, layoutParams);
        }
    }

    public final void b(ke keVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = keVar;
            addView(keVar, layoutParams);
        }
    }

    public uu1 getEditView() {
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
