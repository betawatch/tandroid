// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class zx1 extends FrameLayout {
    public final yx1 a;
    public final ww5 b;
    public View c;
    public int d;
    public boolean e;

    public zx1(Context context, ww5 ww5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = ww5Var;
        yx1 yx1Var = new yx1(this, bundle);
        this.a = yx1Var;
        yx1Var.yb = true;
    }

    public void a() {
        int i;
        yx1 yx1Var = this.a;
        if (yx1Var.onFragmentCreate()) {
            this.c = yx1Var.fragmentView;
            yx1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = yx1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    yx1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            ot1 ot1Var = yx1Var.E0;
            if (ot1Var != null && (i = this.d) != 0) {
                ot1Var.setPadding(0, i, 0, 0);
            }
            yx1Var.Ra();
            addView(this.c, hyg.c(-1.0f, -1));
            if (this.e) {
                yx1Var.onResume();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setTopPadding(int i) {
        this.d = i;
    }

    public void b(boolean z) {
    }
}
