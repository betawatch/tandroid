// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ydc extends jg9 {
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

    @Override // jg9
    public final int b() {
        return 2;
    }

    @Override // jg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new of9(new xdc(this.c, (byte) 0)) : new of9(this.d);
    }
}
