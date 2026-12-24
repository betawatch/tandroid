// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vt1 extends kn8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ zv1 c;

    public vt1(zv1 zv1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = zv1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Bb(i2, arrayList, z, z2);
    }

    @Override // kn8, qn8
    public final boolean T() {
        return false;
    }

    @Override // kn8, qn8
    public final iu5 k(int i) {
        return null;
    }

    @Override // kn8, qn8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // kn8, qn8
    public final int D(int i, fsc fscVar) {
        return i;
    }
}
