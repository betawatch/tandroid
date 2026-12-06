// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wd5 extends mre {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ zd5 c;

    public wd5(zd5 zd5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = zd5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // mre
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // mre
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        zd5 zd5Var = this.c;
        if (i < size && i2 < zd5Var.e.size()) {
            return ((re2) arrayList.get(i)).equals(zd5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = zd5Var.e;
        ArrayList arrayList3 = zd5Var.e;
        ArrayList arrayList4 = zd5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return k97.C1((i < arrayList.size() ? ((re2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == k97.C1((i2 < arrayList3.size() ? ((re2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return k97.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == k97.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // mre
    public final int c() {
        zd5 zd5Var = this.c;
        return zd5Var.f.size() + zd5Var.e.size();
    }

    @Override // mre
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
