// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class x87 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ x87(ce7 ce7Var, long j, long j2, ArrayList arrayList) {
        this.b = ce7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                rg7 messagesStorage = ce7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                ce7Var.getMessagesStorage().T1(j, -j, arrayList, messagesStorage.P0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                ce7 ce7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                gl.d3(new w87(ce7Var2, arrayList2, j2, (byte) 1));
                rg7 messagesStorage2 = ce7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                ce7Var2.getMessagesStorage().T1(j3, j2, arrayList2, ce7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                h1c h1cVar = ce7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                h1cVar.B(0, j4, j5, false);
                ce7Var.getMessagesStorage().j2(0, j4, j5, false);
                ce7Var.getNotificationCenter().k(ep7.c5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ x87(ce7 ce7Var, long j, ArrayList arrayList, long j2) {
        this.b = ce7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ x87(ce7 ce7Var, ArrayList arrayList, long j, long j2) {
        this.b = ce7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
