// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wm implements ib6, ug3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public wm(View view) {
        this.a = view;
    }

    @Override // ug3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // ib6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wm)) {
            return false;
        }
        return this.a.equals(((wm) obj).a);
    }

    @Override // ib6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ib6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
