// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wt1 extends ai8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ bw1 c;

    public wt1(bw1 bw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = bw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ai8, gi8
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override // ai8, gi8
    public final boolean T() {
        return false;
    }

    @Override // ai8, gi8
    public final fr5 k(int i) {
        return null;
    }

    @Override // ai8, gi8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ai8, gi8
    public final int D(int i, okc okcVar) {
        return i;
    }
}
