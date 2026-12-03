// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class v84 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v84(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        String G;
        int i;
        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                e94 e94Var = (e94) obj;
                ec3 ec3Var = e94Var.N;
                byte b2 = e94Var.a[i2].a.b;
                ck U = ec3Var.U();
                ec3Var.V(U, 1033, new ew2(U, i2, b2, z));
                break;
            case 1:
                c41 b0 = c41.b0((hi4) obj);
                if (z) {
                    G = qf6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = qf6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                u31 I = b0.I(i, G, qf6.M0(2131750620, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                ah7 ah7Var = (ah7) obj;
                int i3 = 0;
                while (i3 < ah7Var.I0.size()) {
                    if (((gg7) ah7Var.I0.get(i3)).a == i2) {
                        ah7Var.I0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                ah7Var.J0 = null;
                ah7Var.K0.clear();
                ah7Var.getNotificationCenter().k(es7.N2, new Object[0]);
                if (z) {
                    ah7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((dda) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                uoa uoaVar = ((tma) obj).a;
                e eVar = uoaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = uoa.a0(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(uoaVar.g1.id);
                        TLRPC.ChatFull chatFull = uoaVar.g1;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab a0 = uoa.a0(i2, true);
                        tL_account_setMainProfileTab2.tab = a0;
                        TLRPC.UserFull userFull = uoaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = a0;
                            eVar.getMessagesStorage().m2(uoaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    uoaVar.S1(true);
                    break;
                }
                break;
            default:
                c3b c3bVar = (c3b) obj;
                if (z) {
                    c3bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) c3bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ v84(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
