// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xt1 extends bi8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ cw1 c;

    public xt1(cw1 cw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = cw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override // bi8, hi8
    public final boolean T() {
        return false;
    }

    @Override // bi8, hi8
    public final hr5 k(int i) {
        return null;
    }

    @Override // bi8, hi8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // bi8, hi8
    public final int D(int i, pkc pkcVar) {
        return i;
    }
}
