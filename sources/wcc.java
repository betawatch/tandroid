// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndc b;
    public final /* synthetic */ long c;

    public /* synthetic */ wcc(ndc ndcVar, long j, byte b) {
        this.a = b;
        this.b = ndcVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ndc ndcVar = this.b;
        switch (b) {
            case 0:
                dv7.f(ndcVar.currentAccount).k(dv7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) ndcVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        pa7 pa7Var = (pa7) arrayList.get(i);
                        if (pa7Var == null || pa7Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(ndcVar.getMessagesStorage().e0(pa7Var.f1(), pa7.B0(pa7Var.k)));
                        }
                    }
                    bm.f3(new wx6((Object) ndcVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
