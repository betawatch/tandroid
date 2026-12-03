// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class vt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ vt7(fu7 fu7Var, long j, int i, byte b) {
        this.a = b;
        this.b = fu7Var;
        this.c = j;
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        boolean z2;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.d;
        long j = this.c;
        fu7 fu7Var = this.b;
        switch (b) {
            case 0:
                bm6 bm6Var = fu7Var.c;
                ArrayList arrayList = fu7Var.a;
                bm6 bm6Var2 = fu7Var.F;
                eu7 eu7Var = (eu7) bm6Var2.f(j);
                if (eu7Var != null) {
                    HashMap hashMap = eu7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        bm6Var2.l(j);
                        fu7Var.E.remove(eu7Var);
                        pj7 messagesStorage = fu7Var.getMessagesStorage();
                        messagesStorage.a.b(new ri7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            u87 u87Var = (u87) arrayList.get(i);
                            if (u87Var != null && u87Var.N && u87Var.f1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) bm6Var.f(u87.B0(u87Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(u87Var.f1());
                                    if (sparseArray.size() <= 0) {
                                        bm6Var.l(u87.B0(u87Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            fu7Var.Z(false);
                            break;
                        }
                    } else {
                        pj7 messagesStorage2 = fu7Var.getMessagesStorage();
                        messagesStorage2.a.b(new hd7(messagesStorage2, eu7Var, (byte) 26));
                    }
                }
                z = false;
                i = 0;
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                break;
            default:
                bm6 bm6Var3 = fu7Var.c;
                ArrayList arrayList2 = fu7Var.a;
                bm6 bm6Var4 = fu7Var.F;
                eu7 eu7Var2 = (eu7) bm6Var4.f(j);
                if (eu7Var2 != null) {
                    bm6Var4.l(j);
                    fu7Var.E.remove(eu7Var2);
                    pj7 messagesStorage3 = fu7Var.getMessagesStorage();
                    messagesStorage3.a.b(new ri7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    u87 u87Var2 = (u87) arrayList2.get(i3);
                    if (u87Var2 != null && u87Var2.N && u87Var2.f1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) bm6Var3.f(u87.B0(u87Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(u87Var2.f1());
                            if (sparseArray2.size() <= 0) {
                                bm6Var3.l(u87.B0(u87Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    fu7Var.Z(false);
                    fu7Var.d0();
                    break;
                }
                break;
        }
    }
}
