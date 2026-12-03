// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class vf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ bm6 c;
    public final /* synthetic */ bm6 d;

    public /* synthetic */ vf7(ah7 ah7Var, bm6 bm6Var, bm6 bm6Var2, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = bm6Var;
        this.d = bm6Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        ArrayList arrayList;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                ah7 ah7Var = this.b;
                bm6 bm6Var = this.c;
                bm6 bm6Var2 = this.d;
                if (bm6Var != null) {
                    int i = 0;
                    for (int m = bm6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) bm6Var.n(i);
                        ah7Var.Y(arrayList2, null, null, bm6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (bm6Var2 != null) {
                    boolean z = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    u87 u87Var = z ? SecretMediaViewer.d().g0 : null;
                    int m2 = bm6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = bm6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) bm6Var2.n(i2);
                        if (z && u87Var != null && u87Var.K1 == ah7Var.currentAccount && u87.B0(u87Var.k) == j && arrayList3.contains(Integer.valueOf(u87Var.f1()))) {
                            int f1 = u87Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            u87Var.I0 = true;
                            long T = ah7Var.T(f1, j);
                            arrayList = arrayList3;
                            ah7 ah7Var2 = ah7Var;
                            b = b2;
                            ah7Var = ah7Var2;
                            SecretMediaViewer.d().o1 = new j40((pg0) ah7Var2, T, j, f1, (byte) 4);
                            es7 notificationCenter = ah7Var.getNotificationCenter();
                            Object[] objArr = new Object[1];
                            objArr[b] = u87Var.k;
                            notificationCenter.k(49, objArr);
                        } else {
                            b = b2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            pj7 messagesStorage = ah7Var.getMessagesStorage();
                            messagesStorage.a.b(new xi7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        b2 = b;
                    }
                }
                Utilities.d.b(new vf7(ah7Var, bm6Var, bm6Var2, (byte) 3));
                break;
            case 1:
                ah7 ah7Var3 = this.b;
                bm6 bm6Var3 = this.c;
                bm6 bm6Var4 = this.d;
                ah7Var3.Z = bm6Var3;
                ah7Var3.a0 = bm6Var4;
                break;
            case 2:
                ah7 ah7Var4 = this.b;
                bm6 bm6Var5 = this.c;
                bm6 bm6Var6 = this.d;
                ah7Var4.O1 = true;
                pj7 messagesStorage2 = ah7Var4.getMessagesStorage();
                messagesStorage2.a.b(new vh7(messagesStorage2, bm6Var5, bm6Var6, b2));
                break;
            default:
                ah7 ah7Var5 = this.b;
                Utilities.d.b(new vf7(ah7Var5, this.c, this.d, (byte) 2));
                ah7Var5.P1 = 0;
                ah7Var5.Q1 = null;
                ah7Var5.R1 = null;
                break;
        }
    }
}
