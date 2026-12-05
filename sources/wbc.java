// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class wbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ncc b;
    public final /* synthetic */ long c;

    public /* synthetic */ wbc(ncc nccVar, long j, byte b) {
        this.a = b;
        this.b = nccVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ncc nccVar = this.b;
        switch (b) {
            case 0:
                rt7.f(nccVar.currentAccount).k(rt7.Q1, Long.valueOf(j));
                break;
            default:
                ArrayList arrayList = (ArrayList) nccVar.n.U.f(j);
                if (arrayList != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        e97 e97Var = (e97) arrayList.get(i);
                        if (e97Var == null || e97Var.k == null) {
                            arrayList2.add(null);
                        } else {
                            arrayList2.add(nccVar.getMessagesStorage().e0(e97Var.f1(), e97.B0(e97Var.k)));
                        }
                    }
                    pl.e3(new lw6((Object) nccVar, (Object) arrayList2, (Object) arrayList, (byte) 5));
                    break;
                }
                break;
        }
    }
}
