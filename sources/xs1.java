// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xs1 extends gg8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ cv1 c;

    public xs1(cv1 cv1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = cv1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Bb(i2, arrayList, z, z2);
    }

    @Override // gg8, mg8
    public final boolean T() {
        return false;
    }

    @Override // gg8, mg8
    public final pp5 k(int i) {
        return null;
    }

    @Override // gg8, mg8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // gg8, mg8
    public final int D(int i, nic nicVar) {
        return i;
    }
}
