// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setMainProfileTab;
import org.telegram.tlgen.TLMethod_channels_setMainProfileTab;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zd4(Object obj, int i, boolean z, byte b) {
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
        TLMethod_account_setMainProfileTab tLMethod_account_setMainProfileTab;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ie4 ie4Var = (ie4) obj;
                lf3 lf3Var = ie4Var.Q;
                byte b2 = ie4Var.a[i2].a.b;
                pl U = lf3Var.U();
                lf3Var.V(U, 1033, new hf3(U, i2, b2, z));
                break;
            case 1:
                b61 b0 = b61.b0((eo4) obj);
                if (z) {
                    G = uo6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = uo6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                u51 I = b0.I(i, G, uo6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                cq7 cq7Var = (cq7) obj;
                int i3 = 0;
                while (i3 < cq7Var.L0.size()) {
                    if (((ip7) cq7Var.L0.get(i3)).a == i2) {
                        cq7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                cq7Var.M0 = null;
                cq7Var.N0.clear();
                cq7Var.getNotificationCenter().k(v28.P2, new Object[0]);
                if (z) {
                    cq7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((epa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                a1b a1bVar = ((zya) obj).a;
                e eVar = a1bVar.k1;
                if (eVar != null) {
                    if (z) {
                        TLMethod_channels_setMainProfileTab tLMethod_channels_setMainProfileTab = new TLMethod_channels_setMainProfileTab();
                        tLMethod_channels_setMainProfileTab.tab = a1b.Z(i2, true);
                        tLMethod_channels_setMainProfileTab.channel = eVar.getMessagesController().j1(a1bVar.W0.id);
                        TLRPC.ChatFull chatFull = a1bVar.W0;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tLMethod_channels_setMainProfileTab.tab;
                        tLMethod_account_setMainProfileTab = tLMethod_channels_setMainProfileTab;
                    } else {
                        TLMethod_account_setMainProfileTab tLMethod_account_setMainProfileTab2 = new TLMethod_account_setMainProfileTab();
                        TLRPC.ProfileTab Z = a1b.Z(i2, true);
                        tLMethod_account_setMainProfileTab2.tab = Z;
                        TLRPC.UserFull userFull = a1bVar.X0;
                        tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = Z;
                            eVar.getMessagesStorage().p2(a1bVar.X0, true);
                            tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tLMethod_account_setMainProfileTab, null);
                    a1bVar.S1(true);
                    break;
                }
                break;
            default:
                zfb zfbVar = (zfb) obj;
                if (z) {
                    zfbVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) zfbVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zd4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
