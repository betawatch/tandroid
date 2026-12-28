// default package

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ze7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ xo6 c;

    public /* synthetic */ ze7(gj7 gj7Var, xo6 xo6Var, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = xo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = 0;
        switch (this.a) {
            case 0:
                gj7 gj7Var = this.b;
                xo6 xo6Var = this.c;
                xx7 notificationsController = gj7Var.getNotificationsController();
                notificationsController.getClass();
                if (xo6Var.m() != 0) {
                    for (int i = 0; i < xo6Var.m(); i++) {
                        ArrayList arrayList = (ArrayList) xo6Var.n(i);
                        if (arrayList != null) {
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                xa7 xa7Var = (xa7) arrayList.get(i2);
                                if (xa7Var != null && (message = xa7Var.k) != null) {
                                    ibc ibcVar = message.action;
                                    if (ibcVar instanceof gcc) {
                                        gcc gccVar = (gcc) ibcVar;
                                        if (gccVar.active || gccVar.missed) {
                                            VoIPGroupNotification.hide(a.b, notificationsController.currentAccount, xa7Var.j1());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    new ArrayList(0);
                    xx7.o0.b(new wu7(notificationsController, xo6Var, (byte) 7));
                }
                tte tteVar = gj7Var.m4;
                tteVar.getClass();
                HashSet hashSet = new HashSet();
                for (int i3 = 0; i3 < xo6Var.m(); i3++) {
                    ArrayList arrayList2 = (ArrayList) xo6Var.n(i3);
                    for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) tteVar.e.f(tte.q(((xa7) arrayList2.get(i4)).j1(), -xa7.E0(((xa7) arrayList2.get(i4)).k)));
                        if (tL_forumTopic != null) {
                            tL_forumTopic.topMessage = ((xa7) arrayList2.get(i4)).k;
                            hashSet.add(Long.valueOf(-xa7.E0(((xa7) arrayList2.get(i4)).k)));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    tteVar.z(((Long) it.next()).longValue(), true);
                }
                break;
            case 1:
                nm.h3(new ze7(this.b, this.c, b));
                break;
            default:
                gj7 gj7Var2 = this.b;
                xo6 xo6Var2 = this.c;
                for (int i5 = 0; i5 < xo6Var2.m(); i5++) {
                    gj7Var2.G5(0, xo6Var2.j(i5), (ArrayList) xo6Var2.n(i5));
                }
                gj7Var2.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }
}
