// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class zb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ qm6 c;
    public final /* synthetic */ qm6 d;

    public /* synthetic */ zb7(qh7 qh7Var, qm6 qm6Var, qm6 qm6Var2, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = qm6Var;
        this.d = qm6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                qh7 qh7Var = this.b;
                qm6 qm6Var = this.c;
                qm6 qm6Var2 = this.d;
                if (qm6Var != null) {
                    int i = 0;
                    for (int m = qm6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) qm6Var.n(i);
                        qh7Var.Y(arrayList2, null, null, qm6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (qm6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    k97 k97Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = qm6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = qm6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) qm6Var2.n(i2);
                        if (objArr == true && k97Var != null && k97Var.K1 == qh7Var.currentAccount && k97.B0(k97Var.k) == j && arrayList3.contains(Integer.valueOf(k97Var.f1()))) {
                            int f1 = k97Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            k97Var.I0 = true;
                            long T = qh7Var.T(f1, j);
                            arrayList = arrayList3;
                            qh7 qh7Var2 = qh7Var;
                            z = z2;
                            qh7Var = qh7Var2;
                            SecretMediaViewer.d().o1 = new o40((ug0) qh7Var2, T, j, f1, (byte) 4);
                            yt7 notificationCenter = qh7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = k97Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            gk7 messagesStorage = qh7Var.getMessagesStorage();
                            messagesStorage.a.b(new nj7(messagesStorage, arrayList, j, (byte) 2));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new zb7(qh7Var, qm6Var, qm6Var2, (byte) 3));
                break;
            case 1:
                qh7 qh7Var3 = this.b;
                qm6 qm6Var3 = this.c;
                qm6 qm6Var4 = this.d;
                qh7Var3.Z = qm6Var3;
                qh7Var3.a0 = qm6Var4;
                break;
            case 2:
                qh7 qh7Var4 = this.b;
                qm6 qm6Var5 = this.c;
                qm6 qm6Var6 = this.d;
                qh7Var4.O1 = true;
                gk7 messagesStorage2 = qh7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ci7(messagesStorage2, qm6Var5, qm6Var6, (byte) 1));
                break;
            default:
                qh7 qh7Var5 = this.b;
                Utilities.d.b(new zb7(qh7Var5, this.c, this.d, (byte) 2));
                qh7Var5.P1 = 0;
                qh7Var5.Q1 = null;
                qh7Var5.R1 = null;
                break;
        }
    }
}
