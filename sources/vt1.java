// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vt1 extends ai8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ bw1 c;

    public vt1(bw1 bw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = bw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ai8, gi8
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((ks6) this.b.get(0), okcVar, z, i2, z2, 0L);
    }

    @Override // ai8, gi8
    public final fr5 k(int i) {
        return new fr5(this.a, null, 0);
    }
}
