// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ ug7 d;

    public /* synthetic */ yv3(bw3 bw3Var, TLRPC.Document document, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = bw3Var;
        this.c = document;
        this.d = ug7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        TLRPC.Document F0;
        TLRPC.Document F02;
        byte b2 = this.a;
        ug7 ug7Var = this.d;
        TLRPC.Document document = this.c;
        bw3 bw3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = bw3Var.L;
                ArrayList arrayList2 = bw3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        ug7 ug7Var2 = (ug7) arrayList.get(i);
                        if (ug7Var2 == null || (F02 = ug7Var2.F0()) == null || F02.id != document.id) {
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
                        ug7 ug7Var3 = (ug7) arrayList2.get(i2);
                        if (ug7Var3 != null && (F0 = ug7Var3.F0()) != null && F0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, ug7Var);
                                bw3Var.getMessagesStorage().a.b(new wv3(bw3Var, ug7Var, (byte) 2));
                            }
                            bw3Var.getNotificationCenter().k(v18.g5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                bw3Var.getNotificationCenter().k(v18.g5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = bw3Var.L;
                ArrayList arrayList4 = bw3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((ug7) arrayList4.get(i3)).F0() != null && ((ug7) arrayList4.get(i3)).F0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, ug7Var);
                                bw3Var.M.put(ug7Var.f1(), ug7Var);
                                o1 o1Var = bw3Var.W;
                                cm.r(o1Var);
                                cm.g3(o1Var, 60000L);
                            } else if (((ug7) arrayList3.get(i4)).F0() == null || ((ug7) arrayList3.get(i4)).F0().id != document.id) {
                                i4++;
                            }
                        }
                        bw3Var.getNotificationCenter().k(v18.g5, new Object[0]);
                        bw3Var.getMessagesStorage().a.b(new wv3(bw3Var, ug7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
