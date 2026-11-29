// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class w74 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w74(Object obj, int i, boolean z, byte b) {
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
                f84 f84Var = (f84) obj;
                mb3 mb3Var = f84Var.N;
                byte b2 = f84Var.a[i2].a.b;
                uk U = mb3Var.U();
                mb3Var.V(U, 1033, new mv2(U, i2, b2, z));
                break;
            case 1:
                d41 b0 = d41.b0((rg4) obj);
                if (z) {
                    G = nd6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = nd6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                v31 I = b0.I(i, G, nd6.M0(2131750596, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                ye7 ye7Var = (ye7) obj;
                int i3 = 0;
                while (i3 < ye7Var.G0.size()) {
                    if (((ee7) ye7Var.G0.get(i3)).a == i2) {
                        ye7Var.G0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                ye7Var.H0 = null;
                ye7Var.I0.clear();
                ye7Var.getNotificationCenter().k(op7.N2, new Object[0]);
                if (z) {
                    ye7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((jaa) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                zla zlaVar = ((yja) obj).a;
                e eVar = zlaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = zla.Y(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().i1(zlaVar.g1.id);
                        TLRPC.ChatFull chatFull = zlaVar.g1;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab Y = zla.Y(i2, true);
                        tL_account_setMainProfileTab2.tab = Y;
                        TLRPC.UserFull userFull = zlaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = Y;
                            eVar.getMessagesStorage().l2(zlaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    zlaVar.N1(true);
                    break;
                }
                break;
            default:
                e0b e0bVar = (e0b) obj;
                if (z) {
                    e0bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) e0bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ w74(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
