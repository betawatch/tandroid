// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wt1 extends bi8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ bw1 c;

    public wt1(bw1 bw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = bw1Var;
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
    public final gr5 k(int i) {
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
