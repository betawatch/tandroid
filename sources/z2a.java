// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class z2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3a b;
    public final /* synthetic */ long c;

    public /* synthetic */ z2a(g3a g3aVar, long j, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        long j = this.c;
        byte b3 = 1;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = g3aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) zl6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    g3aVar.getMessagesController().S.l(dialog.id);
                }
                g3aVar.getMessagesStorage().a.c(new z2a(g3aVar, j2, b3));
                oj7 messagesStorage = g3aVar.getMessagesStorage();
                messagesStorage.a.c(new lh7(messagesStorage, 1, j2, (byte) 0));
                g3aVar.getNotificationCenter().k(3, new Object[0]);
                g3aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                break;
            case 1:
                ol.d3(new z2a(g3aVar, j, b2));
                break;
            case 2:
                eu7 notificationsController = g3aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                g3aVar.getNotificationsController().J(longSparseIntArray);
                break;
            default:
                g3aVar.getMessagesController().V(0, j, false);
                break;
        }
    }
}
