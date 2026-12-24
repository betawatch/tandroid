// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class y48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h58 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ y48(h58 h58Var, long j, int i, byte b) {
        this.a = b;
        this.b = h58Var;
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
        h58 h58Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                mv6 mv6Var = h58Var.c;
                ArrayList arrayList = h58Var.a;
                mv6 mv6Var2 = h58Var.I;
                g58 g58Var = (g58) mv6Var2.f(j);
                if (g58Var != null) {
                    HashMap hashMap = g58Var.c;
                    hashMap.remove(Integer.valueOf(i2));
                    if (hashMap.isEmpty()) {
                        mv6Var2.l(j);
                        h58Var.H.remove(g58Var);
                        et7 messagesStorage = h58Var.getMessagesStorage();
                        messagesStorage.a.b(new hs7(messagesStorage, j, b2));
                        z = true;
                        i = 0;
                        while (i < arrayList.size()) {
                            fi7 fi7Var = (fi7) arrayList.get(i);
                            if (fi7Var != null && fi7Var.N && fi7Var.i1() == i2) {
                                arrayList.remove(i);
                                i--;
                                SparseArray sparseArray = (SparseArray) mv6Var.f(fi7.E0(fi7Var.k));
                                if (sparseArray != null) {
                                    sparseArray.remove(fi7Var.i1());
                                    if (sparseArray.size() <= 0) {
                                        mv6Var.l(fi7.E0(fi7Var.k));
                                    }
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (!z) {
                            h58Var.Z(false);
                            break;
                        }
                    } else {
                        et7 messagesStorage2 = h58Var.getMessagesStorage();
                        messagesStorage2.a.b(new ar7(messagesStorage2, g58Var, (byte) 13));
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
                mv6 mv6Var3 = h58Var.c;
                ArrayList arrayList2 = h58Var.a;
                mv6 mv6Var4 = h58Var.I;
                g58 g58Var2 = (g58) mv6Var4.f(j);
                if (g58Var2 != null) {
                    mv6Var4.l(j);
                    h58Var.H.remove(g58Var2);
                    et7 messagesStorage3 = h58Var.getMessagesStorage();
                    messagesStorage3.a.b(new hs7(messagesStorage3, j, b2));
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i3 = 0;
                while (i3 < arrayList2.size()) {
                    fi7 fi7Var2 = (fi7) arrayList2.get(i3);
                    if (fi7Var2 != null && fi7Var2.N && fi7Var2.i1() <= i2) {
                        arrayList2.remove(i3);
                        i3--;
                        SparseArray sparseArray2 = (SparseArray) mv6Var3.f(fi7.E0(fi7Var2.k));
                        if (sparseArray2 != null) {
                            sparseArray2.remove(fi7Var2.i1());
                            if (sparseArray2.size() <= 0) {
                                mv6Var3.l(fi7.E0(fi7Var2.k));
                            }
                        }
                        z2 = true;
                    }
                    i3++;
                }
                if (z2) {
                    h58Var.Z(false);
                    h58Var.d0();
                    break;
                }
                break;
        }
    }
}
