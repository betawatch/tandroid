// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ wo6 c;
    public final /* synthetic */ wo6 d;

    public /* synthetic */ vd7(oj7 oj7Var, wo6 wo6Var, wo6 wo6Var2, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = wo6Var;
        this.d = wo6Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ArrayList arrayList;
        byte b = 2;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                oj7 oj7Var = this.b;
                wo6 wo6Var = this.c;
                wo6 wo6Var2 = this.d;
                if (wo6Var != null) {
                    int m = wo6Var.m();
                    for (int i = 0; i < m; i++) {
                        ArrayList arrayList2 = (ArrayList) wo6Var.n(i);
                        oj7Var.Y(arrayList2, null, null, wo6Var.j(i), true, 0, !arrayList2.isEmpty() && ((Integer) arrayList2.get(0)).intValue() > 0, 0L, null, 0);
                    }
                }
                if (wo6Var2 != null) {
                    Object[] objArr = SecretMediaViewer.e() && SecretMediaViewer.d().s;
                    db7 db7Var = objArr == true ? SecretMediaViewer.d().g0 : null;
                    int m2 = wo6Var2.m();
                    int i2 = 0;
                    while (i2 < m2) {
                        long j = wo6Var2.j(i2);
                        ArrayList arrayList3 = (ArrayList) wo6Var2.n(i2);
                        if (objArr == true && db7Var != null && db7Var.K1 == oj7Var.currentAccount && db7.B0(db7Var.k) == j && arrayList3.contains(Integer.valueOf(db7Var.f1()))) {
                            int f1 = db7Var.f1();
                            arrayList3.remove(Integer.valueOf(f1));
                            db7Var.I0 = true;
                            long T = oj7Var.T(f1, j);
                            arrayList = arrayList3;
                            oj7 oj7Var2 = oj7Var;
                            z = z2;
                            oj7Var = oj7Var2;
                            SecretMediaViewer.d().o1 = new u40((zg0) oj7Var2, T, j, f1, (byte) 4);
                            uv7 notificationCenter = oj7Var.getNotificationCenter();
                            Object[] objArr2 = new Object[1];
                            objArr2[z ? 1 : 0] = db7Var.k;
                            notificationCenter.k(51, objArr2);
                        } else {
                            z = z2;
                            arrayList = arrayList3;
                        }
                        if (!arrayList.isEmpty()) {
                            cm7 messagesStorage = oj7Var.getMessagesStorage();
                            messagesStorage.a.b(new kl7(messagesStorage, arrayList, j, (byte) 1));
                        }
                        i2++;
                        z2 = z;
                    }
                }
                Utilities.d.b(new vd7(oj7Var, wo6Var, wo6Var2, (byte) 3));
                break;
            case 1:
                oj7 oj7Var3 = this.b;
                wo6 wo6Var3 = this.c;
                wo6 wo6Var4 = this.d;
                oj7Var3.Z = wo6Var3;
                oj7Var3.a0 = wo6Var4;
                break;
            case 2:
                oj7 oj7Var4 = this.b;
                wo6 wo6Var5 = this.c;
                wo6 wo6Var6 = this.d;
                oj7Var4.O1 = true;
                cm7 messagesStorage2 = oj7Var4.getMessagesStorage();
                messagesStorage2.a.b(new ij7(messagesStorage2, wo6Var5, wo6Var6, (byte) 2));
                break;
            default:
                oj7 oj7Var5 = this.b;
                Utilities.d.b(new vd7(oj7Var5, this.c, this.d, b));
                oj7Var5.P1 = 0;
                oj7Var5.Q1 = null;
                oj7Var5.R1 = null;
                break;
        }
    }
}
