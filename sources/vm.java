// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vm implements xa6, ug3 {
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

    @Override // xa6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vm)) {
            return false;
        }
        return this.a.equals(((vm) obj).a);
    }

    @Override // xa6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // xa6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
