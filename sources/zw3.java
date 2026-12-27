// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx3 b;
    public final /* synthetic */ TLRPC.Document c;
    public final /* synthetic */ vh7 d;

    public /* synthetic */ zw3(cx3 cx3Var, TLRPC.Document document, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = cx3Var;
        this.c = document;
        this.d = vh7Var;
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
        vh7 vh7Var = this.d;
        TLRPC.Document document = this.c;
        cx3 cx3Var = this.b;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ArrayList arrayList = cx3Var.L;
                ArrayList arrayList2 = cx3Var.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        vh7 vh7Var2 = (vh7) arrayList.get(i);
                        if (vh7Var2 == null || (I02 = vh7Var2.I0()) == null || I02.id != document.id) {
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
                        vh7 vh7Var3 = (vh7) arrayList2.get(i2);
                        if (vh7Var3 != null && (I0 = vh7Var3.I0()) != null && I0.id == document.id) {
                            if (b3 == 0) {
                                arrayList2.add(0, vh7Var);
                                cx3Var.getMessagesStorage().a.b(new xw3(cx3Var, vh7Var, (byte) 2));
                            }
                            cx3Var.getNotificationCenter().k(e38.k5, new Object[0]);
                            break;
                        }
                    }
                }
                b3 = b;
                if (b3 == 0) {
                }
                cx3Var.getNotificationCenter().k(e38.k5, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = cx3Var.L;
                ArrayList arrayList4 = cx3Var.K;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    if (((vh7) arrayList4.get(i3)).I0() != null && ((vh7) arrayList4.get(i3)).I0().id == document.id) {
                        arrayList4.remove(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList3.size()) {
                                arrayList3.add(0, vh7Var);
                                cx3Var.M.put(vh7Var.i1(), vh7Var);
                                o1 o1Var = cx3Var.W;
                                an.r(o1Var);
                                an.i3(o1Var, 60000L);
                            } else if (((vh7) arrayList3.get(i4)).I0() == null || ((vh7) arrayList3.get(i4)).I0().id != document.id) {
                                i4++;
                            }
                        }
                        cx3Var.getNotificationCenter().k(e38.k5, new Object[0]);
                        cx3Var.getMessagesStorage().a.b(new xw3(cx3Var, vh7Var, b3));
                        break;
                    }
                }
                break;
        }
    }
}
