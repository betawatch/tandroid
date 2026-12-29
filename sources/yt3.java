// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class yt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ dc7 d;

    public /* synthetic */ yt3(bu3 bu3Var, TLRPC.Document document, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = bu3Var;
        this.c = document;
        this.d = dc7Var;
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
        dc7 dc7Var = this.d;
        TLRPC.Document document = this.c;
        bu3 bu3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = bu3Var.L;
                ArrayList arrayList2 = bu3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        dc7 dc7Var2 = (dc7) arrayList.get(i);
                        if (dc7Var2 == null || (I02 = dc7Var2.I0()) == null || I02.id != document.id) {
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
                        dc7 dc7Var3 = (dc7) arrayList2.get(i2);
                        if (dc7Var3 != null && (I0 = dc7Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, dc7Var);
                                bu3Var.getMessagesStorage().a.b(new wt3(bu3Var, dc7Var, (byte) 2));
                            }
                            bu3Var.getNotificationCenter().k(ex7.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                bu3Var.getNotificationCenter().k(ex7.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = bu3Var.L;
                ArrayList arrayList4 = bu3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((dc7) arrayList4.get(i3)).I0() != null && ((dc7) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, dc7Var);
                                bu3Var.M.put(dc7Var.j1(), dc7Var);
                                o1 o1Var = bu3Var.W;
                                nm.r(o1Var);
                                nm.i3(o1Var, 60000L);
                            } else if (((dc7) arrayList3.get(i4)).I0() == null || ((dc7) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        bu3Var.getNotificationCenter().k(ex7.k5, new Object[0]);
                        bu3Var.getMessagesStorage().a.b(new wt3(bu3Var, dc7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
