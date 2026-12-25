// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ jv6 c;
    public final /* synthetic */ jv6 d;

    public /* synthetic */ wo7(cq7 cq7Var, jv6 jv6Var, jv6 jv6Var2, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = jv6Var;
        this.d = jv6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                cq7 cq7Var = this.b;
                jv6 jv6Var = this.c;
                jv6 jv6Var2 = this.d;
                if (jv6Var != null) {
                    int i = 0;
                    for (int m = jv6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) jv6Var.n(i);
                        cq7Var.Y(arrayList2, null, null, jv6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (jv6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    qh7 qh7Var = objArr == true ? SecretMediaViewer.d().j0 : null;
                    int m2 = jv6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = jv6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) jv6Var2.n(i2);
                        if (objArr == true && qh7Var != null && qh7Var.K1 == cq7Var.currentAccount && qh7.E0(qh7Var.k) == j && arrayList3.contains(Integer.valueOf(qh7Var.i1()))) {
                            int i1 = qh7Var.i1();
                            arrayList3.remove(Integer.valueOf(i1));
                            qh7Var.I0 = true;
                            long T = cq7Var.T(i1, j);
                            arrayList = arrayList3;
                            cq7 cq7Var2 = cq7Var;
                            z = z2;
                            cq7Var = cq7Var2;
                            SecretMediaViewer.d().r1 = new e60((li0) cq7Var2, T, j, i1, (byte) 4);
                            v28 notificationCenter = cq7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = qh7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            qs7 messagesStorage = cq7Var.getMessagesStorage();
                            messagesStorage.a.b(new yr7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new wo7(cq7Var, jv6Var, jv6Var2, (byte) 3));
                break;
            case 1:
                cq7 cq7Var3 = this.b;
                jv6 jv6Var3 = this.c;
                jv6 jv6Var4 = this.d;
                cq7Var3.c0 = jv6Var3;
                cq7Var3.d0 = jv6Var4;
                break;
            case 2:
                cq7 cq7Var4 = this.b;
                jv6 jv6Var5 = this.c;
                jv6 jv6Var6 = this.d;
                cq7Var4.R1 = true;
                qs7 messagesStorage2 = cq7Var4.getMessagesStorage();
                messagesStorage2.a.b(new gn7(messagesStorage2, jv6Var5, jv6Var6, (byte) 6));
                break;
            default:
                cq7 cq7Var5 = this.b;
                Utilities.d.b(new wo7(cq7Var5, this.c, this.d, (byte) 2));
                cq7Var5.S1 = 0;
                cq7Var5.T1 = null;
                cq7Var5.U1 = null;
                break;
        }
    }
}
