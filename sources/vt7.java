// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                am6 am6Var = fu7Var.c;
                ArrayList arrayList = fu7Var.a;
                am6 am6Var2 = fu7Var.F;
                eu7 eu7Var = (eu7) am6Var2.f(j);
                if (eu7Var != null) {
                    HashMap hashMap = eu7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        am6Var2.l(j);
                        fu7Var.E.remove(eu7Var);
                        pj7 messagesStorage = fu7Var.getMessagesStorage();
                        messagesStorage.a.c(new ri7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            t87 t87Var = (t87) arrayList.get(i);
                            if (t87Var != null && t87Var.N && t87Var.e1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) am6Var.f(t87.B0(t87Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(t87Var.e1());
                                    if (sparseArray.size() <= 0) {
                                        am6Var.l(t87.B0(t87Var.k));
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
                        messagesStorage2.a.c(new wc7(messagesStorage2, eu7Var, (byte) 25));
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
                am6 am6Var3 = fu7Var.c;
                ArrayList arrayList2 = fu7Var.a;
                am6 am6Var4 = fu7Var.F;
                eu7 eu7Var2 = (eu7) am6Var4.f(j);
                if (eu7Var2 != null) {
                    am6Var4.l(j);
                    fu7Var.E.remove(eu7Var2);
                    pj7 messagesStorage3 = fu7Var.getMessagesStorage();
                    messagesStorage3.a.c(new ri7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    t87 t87Var2 = (t87) arrayList2.get(i3);
                    if (t87Var2 != null && t87Var2.N && t87Var2.e1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) am6Var3.f(t87.B0(t87Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(t87Var2.e1());
                            if (sparseArray2.size() <= 0) {
                                am6Var3.l(t87.B0(t87Var2.k));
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
