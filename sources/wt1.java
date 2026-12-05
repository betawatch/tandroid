// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wt1 extends ij8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ bw1 c;

    public wt1(bw1 bw1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = bw1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override // ij8, oj8
    public final boolean T() {
        return false;
    }

    @Override // ij8, oj8
    public final or5 k(int i) {
        return null;
    }

    @Override // ij8, oj8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ij8, oj8
    public final int D(int i, emc emcVar) {
        return i;
    }
}
