// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class zr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ zr7(is7 is7Var, long j, int i, byte b) {
        this.a = b;
        this.b = is7Var;
        this.c = j;
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        boolean z2;
        byte b = this.a;
        int i2 = this.d;
        long j = this.c;
        is7 is7Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                xj6 xj6Var = is7Var.c;
                ArrayList arrayList = is7Var.a;
                xj6 xj6Var2 = is7Var.I;
                hs7 hs7Var = (hs7) xj6Var2.f(j);
                if (hs7Var != null) {
                    HashMap hashMap = hs7Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        xj6Var2.l(j);
                        is7Var.H.remove(hs7Var);
                        hg7 messagesStorage = is7Var.getMessagesStorage();
                        messagesStorage.a.b(new jf7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            n57 n57Var = (n57) arrayList.get(i);
                            if (n57Var != null && n57Var.N && n57Var.j1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) xj6Var.f(n57.E0(n57Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(n57Var.j1());
                                    if (sparseArray.size() <= 0) {
                                        xj6Var.l(n57.E0(n57Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            is7Var.e0(false);
                            break;
                        }
                    } else {
                        hg7 messagesStorage2 = is7Var.getMessagesStorage();
                        messagesStorage2.a.b(new kd7(messagesStorage2, hs7Var, (byte) 15));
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
                xj6 xj6Var3 = is7Var.c;
                ArrayList arrayList2 = is7Var.a;
                xj6 xj6Var4 = is7Var.I;
                hs7 hs7Var2 = (hs7) xj6Var4.f(j);
                if (hs7Var2 != null) {
                    xj6Var4.l(j);
                    is7Var.H.remove(hs7Var2);
                    hg7 messagesStorage3 = is7Var.getMessagesStorage();
                    messagesStorage3.a.b(new jf7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    n57 n57Var2 = (n57) arrayList2.get(i3);
                    if (n57Var2 != null && n57Var2.N && n57Var2.j1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) xj6Var3.f(n57.E0(n57Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(n57Var2.j1());
                            if (sparseArray2.size() <= 0) {
                                xj6Var3.l(n57.E0(n57Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    is7Var.e0(false);
                    is7Var.j0();
                    break;
                }
                break;
        }
    }
}
