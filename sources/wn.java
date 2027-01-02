// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wn implements h86, mf3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public wn(View view) {
        this.a = view;
    }

    @Override // mf3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // h86
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wn)) {
            return false;
        }
        return this.a.equals(((wn) obj).a);
    }

    @Override // h86
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // h86
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
