// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class z97 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ z97(ef7 ef7Var, long j, long j2, ArrayList arrayList) {
        this.b = ef7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                uh7 messagesStorage = ef7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                ef7Var.getMessagesStorage().T1(j, -j, arrayList, messagesStorage.P0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                ef7 ef7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                hl.d3(new y97(ef7Var2, arrayList2, j2, (byte) 1));
                uh7 messagesStorage2 = ef7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                ef7Var2.getMessagesStorage().T1(j3, j2, arrayList2, ef7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                p2c p2cVar = ef7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                p2cVar.B(0, j4, j5, false);
                ef7Var.getMessagesStorage().j2(0, j4, j5, false);
                ef7Var.getNotificationCenter().k(lq7.c5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ z97(ef7 ef7Var, long j, ArrayList arrayList, long j2) {
        this.b = ef7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ z97(ef7 ef7Var, ArrayList arrayList, long j, long j2) {
        this.b = ef7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
