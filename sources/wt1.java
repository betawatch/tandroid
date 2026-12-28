// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wt1 extends hl8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yv1 c;

    public wt1(yv1 yv1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = yv1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Nb(i2, arrayList, z, z2);
    }

    @Override // hl8, nl8
    public final boolean T() {
        return false;
    }

    @Override // hl8, nl8
    public final au5 k(int i) {
        return null;
    }

    @Override // hl8, nl8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // hl8, nl8
    public final int D(int i, daf dafVar) {
        return i;
    }
}
