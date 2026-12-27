// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class yk7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ yk7(kq7 kq7Var, long j, long j2, ArrayList arrayList) {
        this.b = kq7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                at7 messagesStorage = kq7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                kq7Var.getMessagesStorage().X1(j, -j, arrayList, messagesStorage.T0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                kq7 kq7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                an.h3(new xk7(kq7Var2, arrayList2, j2, (byte) 1));
                at7 messagesStorage2 = kq7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.G(arrayList2, j3);
                kq7Var2.getMessagesStorage().X1(j3, j2, arrayList2, kq7Var2.getMessagesStorage().T0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                u2e u2eVar = kq7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                u2eVar.C(0, j4, j5, false);
                kq7Var.getMessagesStorage().o2(0, j4, j5, false);
                kq7Var.getNotificationCenter().k(e38.i5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ yk7(kq7 kq7Var, long j, ArrayList arrayList, long j2) {
        this.b = kq7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ yk7(kq7 kq7Var, ArrayList arrayList, long j, long j2) {
        this.b = kq7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
