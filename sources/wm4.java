// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class wm4 implements yt3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ t43 b;

    public wm4(t43 t43Var, ArrayList arrayList) {
        this.b = t43Var;
        this.a = arrayList;
    }

    @Override // yt3
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        ArrayList arrayList = qsaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(qsaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
