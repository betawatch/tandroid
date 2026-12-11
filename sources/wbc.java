// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wbc extends df9 {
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

    @Override // df9
    public final int b() {
        return 2;
    }

    @Override // df9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new ie9(new vbc(this.c, (byte) 0)) : new ie9(this.d);
    }
}
