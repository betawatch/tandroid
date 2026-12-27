// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class yw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ hh7 d;

    public /* synthetic */ yw3(bx3 bx3Var, TLRPC.Document document, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = bx3Var;
        this.c = document;
        this.d = hh7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        TLRPC.Document I0;
        TLRPC.Document I02;
        byte b2 = this.a;
        hh7 hh7Var = this.d;
        TLRPC.Document document = this.c;
        bx3 bx3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = bx3Var.L;
                ArrayList arrayList2 = bx3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        hh7 hh7Var2 = (hh7) arrayList.get(i);
                        if (hh7Var2 == null || (I02 = hh7Var2.I0()) == null || I02.id != document.id) {
                            i++;
                        } else {
                            b = 1;
                        }
                    } else {
                        b = 0;
                    }
                }
                if (b == 0) {
                    for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                        hh7 hh7Var3 = (hh7) arrayList2.get(i2);
                        if (hh7Var3 != null && (I0 = hh7Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, hh7Var);
                                bx3Var.getMessagesStorage().a.b(new ww3(bx3Var, hh7Var, (byte) 2));
                            }
                            bx3Var.getNotificationCenter().k(q28.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                bx3Var.getNotificationCenter().k(q28.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = bx3Var.L;
                ArrayList arrayList4 = bx3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((hh7) arrayList4.get(i3)).I0() != null && ((hh7) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, hh7Var);
                                bx3Var.M.put(hh7Var.i1(), hh7Var);
                                o1 o1Var = bx3Var.W;
                                an.r(o1Var);
                                an.i3(o1Var, 60000L);
                            } else if (((hh7) arrayList3.get(i4)).I0() == null || ((hh7) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        bx3Var.getNotificationCenter().k(q28.k5, new Object[0]);
                        bx3Var.getMessagesStorage().a.b(new ww3(bx3Var, hh7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
