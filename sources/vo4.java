// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class vo4 implements xu3 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ p53 b;

    public vo4(p53 p53Var, ArrayList arrayList) {
        this.b = p53Var;
        this.a = arrayList;
    }

    @Override // xu3
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        ArrayList arrayList = jxaVar.k;
        int indexOf = arrayList.indexOf(this);
        if (indexOf >= 0) {
            arrayList.set(indexOf, null);
        }
        ArrayList arrayList2 = this.a;
        arrayList2.add(jxaVar);
        if (arrayList2.size() == 2) {
            this.b.b();
        }
    }
}
