// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xs1 extends ye8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ cv1 c;

    public xs1(cv1 cv1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = cv1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Bb(i2, arrayList, z, z2);
    }

    @Override // ye8, ef8
    public final boolean T() {
        return false;
    }

    @Override // ye8, ef8
    public final lo5 k(int i) {
        return null;
    }

    @Override // ye8, ef8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ye8, ef8
    public final int D(int i, fhc fhcVar) {
        return i;
    }
}
