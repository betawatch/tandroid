// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z7e extends to9 {
    public Context c;
    public View d;
    public int e;

    public final void D(View view) {
        if (this.d == view) {
            return;
        }
        this.e++;
        this.d = view;
        g(1);
    }

    @Override // to9
    public final int b() {
        return 2;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new yn9(new y7e(this.c, (byte) 0)) : new yn9(this.d);
    }
}
