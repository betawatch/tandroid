// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class zo4 implements zu3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ t53 b;

    public zo4(t53 t53Var, ArrayList arrayList) {
        this.b = t53Var;
        this.a = arrayList;
    }

    @Override // zu3
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        ArrayList arrayList = zxaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(zxaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
