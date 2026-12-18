// default package

import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wc4(Object obj, int i, boolean z, byte b) {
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
                fd4 fd4Var = (fd4) obj;
                je3 je3Var = fd4Var.Q;
                byte b2 = fd4Var.a[i2].a.b;
                pk U = je3Var.U();
                je3Var.V(U, 1033, new fe3(U, i2, b2, z));
                break;
            case 1:
                d51 b0 = d51.b0((bn4) obj);
                if (z) {
                    G = on6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = R.raw.folder_in;
                } else {
                    G = on6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = R.raw.folder_out;
                }
                w41 I = b0.I(i, G, on6.M0(2131750622, null));
                I.j = 5000;
                I.j();
                break;
            case 2:
                ep7 ep7Var = (ep7) obj;
                int i3 = 0;
                while (i3 < ep7Var.L0.size()) {
                    if (((ko7) ep7Var.L0.get(i3)).a == i2) {
                        ep7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                ep7Var.M0 = null;
                ep7Var.N0.clear();
                ep7Var.getNotificationCenter().k(v18.P2, new Object[0]);
                if (z) {
                    ep7Var.getNotificationCenter().k(3, new Object[0]);
                    break;
                }
                break;
            case 3:
                HashMap hashMap = ((noa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    break;
                }
                break;
            case 4:
                m0b m0bVar = ((iya) obj).a;
                e eVar = m0bVar.i1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = m0b.Y(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(m0bVar.U0.id);
                        TLRPC.ChatFull chatFull = m0bVar.U0;
                        chatFull.flags2 |= TLObject.FLAG_22;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab Y = m0b.Y(i2, true);
                        tL_account_setMainProfileTab2.tab = Y;
                        TLRPC.UserFull userFull = m0bVar.V0;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= TLObject.FLAG_20;
                            userFull.main_tab = Y;
                            eVar.getMessagesStorage().p2(m0bVar.V0, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    m0bVar.R1(true);
                    break;
                }
                break;
            default:
                afb afbVar = (afb) obj;
                if (z) {
                    afbVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) afbVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wc4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
