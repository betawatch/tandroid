// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class vf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ vf7(qh7 qh7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                if (j21.a) {
                    if4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (qh7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) qh7Var.T.f(dialog.id);
                    if (dialog2 != null) {
                        if (j21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            f10.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            qh7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (j21.a) {
                            if4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        gk7 messagesStorage = qh7Var.getMessagesStorage();
                        messagesStorage.a.b(new qu6((Object) messagesStorage, dialog.id, (Object) new vf7(qh7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                qh7Var.W0.e(dialog.id);
                break;
            default:
                qh7Var.V(3, dialog.id, false);
                break;
        }
    }
}
