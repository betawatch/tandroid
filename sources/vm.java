// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vm implements wa6, ug3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public vm(View view) {
        this.a = view;
    }

    @Override // ug3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // wa6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vm)) {
            return false;
        }
        return this.a.equals(((vm) obj).a);
    }

    @Override // wa6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // wa6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
