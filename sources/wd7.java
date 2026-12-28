// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wd7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ wd7(gj7 gj7Var, long j, long j2, ArrayList arrayList) {
        this.b = gj7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                gj7Var.getMessagesStorage().X1(j, -j, arrayList, messagesStorage.T0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                gj7 gj7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                nm.h3(new vd7(gj7Var2, arrayList2, j2, (byte) 1));
                xl7 messagesStorage2 = gj7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.G(arrayList2, j3);
                gj7Var2.getMessagesStorage().X1(j3, j2, arrayList2, gj7Var2.getMessagesStorage().T0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                tte tteVar = gj7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                tteVar.C(0, j4, j5, false);
                gj7Var.getMessagesStorage().o2(0, j4, j5, false);
                gj7Var.getNotificationCenter().k(yv7.i5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ wd7(gj7 gj7Var, long j, ArrayList arrayList, long j2) {
        this.b = gj7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ wd7(gj7 gj7Var, ArrayList arrayList, long j, long j2) {
        this.b = gj7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
