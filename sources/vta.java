// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vta implements rc6, eh3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public vta(View view) {
        this.a = view;
    }

    @Override // eh3
    public final void a() {
        View view = this.a;
        if (wta.g(view)) {
            return;
        }
        if (view instanceof xta) {
            ((xta) view).X();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // rc6
    public final int b(boolean z) {
        return 0;
    }

    public final void c(float f, float f2) {
        float f3 = this.c;
        if (f3 == f && this.d == f2) {
            return;
        }
        View view = this.a;
        if (f3 == 1.0f) {
            this.e = view.getAlpha();
        }
        this.c = f;
        this.d = f2;
        view.setAlpha(this.e * f);
        float min = Math.min(am.U1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vta) && ((vta) obj).a == this.a;
    }

    @Override // rc6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // rc6
    public final int getWidth() {
        return wta.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
