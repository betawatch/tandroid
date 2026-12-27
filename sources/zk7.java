// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk7 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;

    public /* synthetic */ zk7(wp7 wp7Var, byte b) {
        this.a = b;
        this.b = wp7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new hl7(wp7Var, (TL_account.TL_webBrowserSettings) obj2, (byte) 1));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    wp7Var.l5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    wp7Var.f4(updates, false);
                }
                an.h3(new in7(wp7Var, objArr == true ? 1 : 0));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    wp7Var.f4(updates2, false);
                }
                an.h3(new in7(wp7Var, (byte) 2));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    wp7Var.l5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    wp7Var.u5 = emojiGameInfo;
                }
                ArrayList arrayList = wp7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((ege) obj3).a(Boolean.valueOf(wp7Var.u5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                wp7Var.t5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    wp7Var.f4(updates3, false);
                    break;
                }
                break;
        }
    }
}
