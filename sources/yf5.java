// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yf5 extends due {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ bg5 c;

    public yf5(bg5 bg5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = bg5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // due
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // due
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        bg5 bg5Var = this.c;
        if (i < size && i2 < bg5Var.e.size()) {
            return ((af2) arrayList.get(i)).equals(bg5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = bg5Var.e;
        ArrayList arrayList3 = bg5Var.e;
        ArrayList arrayList4 = bg5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return bb7.C1((i < arrayList.size() ? ((af2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == bb7.C1((i2 < arrayList3.size() ? ((af2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return bb7.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == bb7.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // due
    public final int c() {
        bg5 bg5Var = this.c;
        return bg5Var.f.size() + bg5Var.e.size();
    }

    @Override // due
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
