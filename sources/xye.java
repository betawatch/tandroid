// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xye extends of9 {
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

    @Override // of9
    public final int b() {
        return 2;
    }

    @Override // of9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new ue9(new yle(this.c, (byte) 1)) : new ue9(this.d);
    }
}
