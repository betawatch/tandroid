// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yn4 implements pu3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ v33 b;

    public yn4(v33 v33Var, ArrayList arrayList) {
        this.b = v33Var;
        this.a = arrayList;
    }

    @Override // pu3
    public final void a(ata ataVar, boolean z, float f, float f2) {
        ArrayList arrayList = ataVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(ataVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
