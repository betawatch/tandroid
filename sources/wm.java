// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wm implements ya6, vg3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public wm(View view) {
        this.a = view;
    }

    @Override // vg3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // ya6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wm)) {
            return false;
        }
        return this.a.equals(((wm) obj).a);
    }

    @Override // ya6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ya6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
