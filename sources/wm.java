// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
