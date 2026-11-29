// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vt1 extends if8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ zv1 c;

    public vt1(zv1 zv1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = zv1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Cb(i2, arrayList, z, z2);
    }

    @Override // if8, of8
    public final boolean T() {
        return false;
    }

    @Override // if8, of8
    public final hp5 k(int i) {
        return null;
    }

    @Override // if8, of8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // if8, of8
    public final int D(int i, qhc qhcVar) {
        return i;
    }
}
