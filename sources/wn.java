// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wn implements ka6, pg3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public wn(View view) {
        this.a = view;
    }

    @Override // pg3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // ka6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wn)) {
            return false;
        }
        return this.a.equals(((wn) obj).a);
    }

    @Override // ka6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ka6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
