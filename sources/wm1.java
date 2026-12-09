// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wm1(kw1 kw1Var, int i) {
        this.a = (byte) 4;
        this.b = kw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vd2 vd2Var;
        pa7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.e = kw1Var.getMessagesController().M0(Long.valueOf(kw1Var.e.id));
                if (kw1Var.Y7()) {
                    TLRPC.Chat chat = kw1Var.e;
                    if (chat.in_news || !we2.r0(chat)) {
                        kw1Var.ub = false;
                        if (z && !kw1Var.e.in_news) {
                            kw1Var.P4(true, false, true);
                            break;
                        } else {
                            kw1Var.Zb(kw1Var.e.in_news ? 2131752489 : 2131752491);
                            if (z && kw1Var.e.in_news) {
                                sn1 sn1Var = kw1Var.zb;
                                if (kw1Var.Y7() && !kw1Var.isFinishing()) {
                                    kw1Var.vb = true;
                                    bm.r(sn1Var);
                                    bm.g3(sn1Var, 3000L);
                                }
                            }
                        }
                    }
                }
                kw1Var.Qc(kw1Var.vb);
                break;
            case 1:
                kw1Var.presentFragment(new PremiumPreviewFragment(0, z ? "upload_speed" : "download_speed"));
                break;
            case 2:
                kw1Var.getNotificationsController().G(kw1Var.l6, 0L, !z);
                kw1Var.Qc(false);
                kw1Var.Zb(z ? 2131752303 : 2131752381);
                break;
            case 3:
                kw1Var.getMessagesController().b(!z ? 1 : 0, 0, kw1Var.l6);
                kw1Var.Zb(z ? 2131752233 : 2131752426);
                break;
            case 4:
                hs1 hs1Var = kw1Var.A0;
                if (hs1Var != null) {
                    int childCount = hs1Var.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = kw1Var.A0.getChildAt(i);
                        if ((childAt instanceof vd2) && (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) != null && messageObject.T(kw1Var.V3)) {
                            vd2Var.H3(z ? 1 : 0, true, true);
                        }
                    }
                }
                kw1Var.V3 = null;
                break;
            default:
                kw1Var.id(0, z);
                break;
        }
    }

    public /* synthetic */ wm1(kw1 kw1Var, boolean z, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = z;
    }
}
