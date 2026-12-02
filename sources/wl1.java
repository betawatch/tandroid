// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wl1(ov1 ov1Var, int i) {
        this.a = (byte) 4;
        this.b = ov1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yc2 yc2Var;
        z77 messageObject;
        byte b = this.a;
        boolean z = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.e = ov1Var.getMessagesController().M0(Long.valueOf(ov1Var.e.id));
                if (ov1Var.Y7()) {
                    TLRPC.Chat chat = ov1Var.e;
                    if (chat.in_news || !ae2.r0(chat)) {
                        ov1Var.ub = false;
                        if (z && !ov1Var.e.in_news) {
                            ov1Var.P4(true, false, true);
                            break;
                        } else {
                            ov1Var.Yb(ov1Var.e.in_news ? 2131752488 : 2131752490);
                        }
                    }
                }
                ov1Var.Oc(false);
                break;
            case 1:
                ov1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                ov1Var.getNotificationsController().G(ov1Var.l6, 0L, !z);
                ov1Var.Oc(false);
                ov1Var.Yb(z ? 2131752302 : 2131752380);
                break;
            case 3:
                ov1Var.getMessagesController().b(!z ? 1 : 0, 0, ov1Var.l6);
                ov1Var.Yb(z ? 2131752232 : 2131752425);
                break;
            case 4:
                jr1 jr1Var = ov1Var.A0;
                if (jr1Var != null) {
                    int childCount = jr1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = ov1Var.A0.getChildAt(i);
                        if ((childAt instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && messageObject.T(ov1Var.V3)) {
                            yc2Var.J3(z ? 1 : 0, true, true);
                        }
                    }
                }
                ov1Var.V3 = null;
                break;
            default:
                ov1Var.fd(0, z);
                break;
        }
    }

    public /* synthetic */ wl1(ov1 ov1Var, boolean z, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = z;
    }
}
