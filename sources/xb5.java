// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xb5 extends yth {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ac5 c;

    public xb5(ac5 ac5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = ac5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // yth
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        ac5 ac5Var = this.c;
        if (i < size && i2 < ac5Var.e.size()) {
            return ((kc2) arrayList.get(i)).equals(ac5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = ac5Var.e;
        ArrayList arrayList3 = ac5Var.e;
        ArrayList arrayList4 = ac5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return n57.G1((i < arrayList.size() ? ((kc2) arrayList.get(i)).a : (pwb) arrayList5.get(size2)).peer) == n57.G1((i2 < arrayList3.size() ? ((kc2) arrayList3.get(i2)).a : (pwb) arrayList4.get(size3)).peer);
        }
        return n57.G1(((pwb) arrayList5.get(size2)).peer) == n57.G1(((pwb) arrayList4.get(size3)).peer);
    }

    @Override // yth
    public final int c() {
        ac5 ac5Var = this.c;
        return ac5Var.f.size() + ac5Var.e.size();
    }

    @Override // yth
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
