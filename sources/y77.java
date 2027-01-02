// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class y77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ xj6 c;
    public final /* synthetic */ xj6 d;

    public /* synthetic */ y77(rd7 rd7Var, xj6 xj6Var, xj6 xj6Var2, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = xj6Var;
        this.d = xj6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                rd7 rd7Var = this.b;
                xj6 xj6Var = this.c;
                xj6 xj6Var2 = this.d;
                if (xj6Var != null) {
                    int i = 0;
                    for (int m = xj6Var.m(); i < m; m = m) {
                        ArrayList arrayList2 = (ArrayList) xj6Var.n(i);
                        rd7Var.Y(arrayList2, null, null, xj6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                        i++;
                    }
                }
                if (xj6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    n57 n57Var = objArr == true ? SecretMediaViewer.d().j0 : null;
                    int m2 = xj6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = xj6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) xj6Var2.n(i2);
                        if (objArr == true && n57Var != null && n57Var.K1 == rd7Var.currentAccount && n57.E0(n57Var.k) == j && arrayList3.contains(Integer.valueOf(n57Var.j1()))) {
                            int j1 = n57Var.j1();
                            arrayList3.remove(Integer.valueOf(j1));
                            n57Var.I0 = true;
                            long T = rd7Var.T(j1, j);
                            arrayList = arrayList3;
                            rd7 rd7Var2 = rd7Var;
                            z = z2;
                            rd7Var = rd7Var2;
                            SecretMediaViewer.d().r1 = new h50((ih0) rd7Var2, T, j, j1, (byte) 4);
                            jq7 notificationCenter = rd7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = n57Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            hg7 messagesStorage = rd7Var.getMessagesStorage();
                            messagesStorage.a.b(new of7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new y77(rd7Var, xj6Var, xj6Var2, (byte) 3));
                break;
            case 1:
                rd7 rd7Var3 = this.b;
                xj6 xj6Var3 = this.c;
                xj6 xj6Var4 = this.d;
                rd7Var3.c0 = xj6Var3;
                rd7Var3.d0 = xj6Var4;
                break;
            case 2:
                rd7 rd7Var4 = this.b;
                xj6 xj6Var5 = this.c;
                xj6 xj6Var6 = this.d;
                rd7Var4.R1 = true;
                hg7 messagesStorage2 = rd7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ka7(messagesStorage2, xj6Var5, xj6Var6, (byte) 7));
                break;
            default:
                rd7 rd7Var5 = this.b;
                Utilities.d.b(new y77(rd7Var5, this.c, this.d, (byte) 2));
                rd7Var5.S1 = 0;
                rd7Var5.T1 = null;
                rd7Var5.U1 = null;
                break;
        }
    }
}
