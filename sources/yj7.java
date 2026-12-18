// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ yj7(ep7 ep7Var, long j, long j2, ArrayList arrayList) {
        this.b = ep7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                sr7 messagesStorage = ep7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                ep7Var.getMessagesStorage().W1(j, -j, arrayList, messagesStorage.S0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                ep7 ep7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                cm.f3(new xj7(ep7Var2, arrayList2, j2, (byte) 1));
                sr7 messagesStorage2 = ep7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                ep7Var2.getMessagesStorage().W1(j3, j2, arrayList2, ep7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                khc khcVar = ep7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                khcVar.B(0, j4, j5, false);
                ep7Var.getMessagesStorage().n2(0, j4, j5, false);
                ep7Var.getNotificationCenter().k(v18.e5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ yj7(ep7 ep7Var, long j, ArrayList arrayList, long j2) {
        this.b = ep7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ yj7(ep7 ep7Var, ArrayList arrayList, long j, long j2) {
        this.b = ep7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
