// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xja implements h86, mf3 {
    public final View a;
    public boolean b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;

    public xja(View view) {
        this.a = view;
    }

    @Override // mf3
    public final void a() {
        View view = this.a;
        if (yja.g(view)) {
            return;
        }
        if (view instanceof zja) {
            ((zja) view).Y();
        } else {
            view.setVisibility(8);
        }
        c(1.0f, 1.0f);
    }

    @Override // h86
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
        float min = Math.min(pm.V1(0.6f, 1.0f, f), f2);
        view.setScaleX(min);
        view.setScaleY(min);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof xja) && ((xja) obj).a == this.a;
    }

    @Override // h86
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // h86
    public final int getWidth() {
        return yja.e(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
