// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class v8c extends cc9 {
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

    @Override // cc9
    public final int b() {
        return 2;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        return i == 0 ? new eb9(new u8c(this.c, (byte) 0)) : new eb9(this.d);
    }
}
