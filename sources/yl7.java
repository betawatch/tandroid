// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl7 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;

    public /* synthetic */ yl7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new dm7(pq7Var, (TL_account.TL_webBrowserSettings) obj2, objArr == true ? 1 : 0));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    pq7Var.j5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    pq7Var.d4(updates, false);
                }
                cn.g3(new co7(pq7Var, (byte) 2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    pq7Var.d4(updates2, false);
                }
                cn.g3(new co7(pq7Var, objArr2 == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    pq7Var.j5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    pq7Var.u5 = emojiGameInfo;
                }
                ArrayList arrayList = pq7Var.t5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((kyc) obj3).a(Boolean.valueOf(pq7Var.u5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                pq7Var.t5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    pq7Var.d4(updates3, false);
                    break;
                }
                break;
        }
    }
}
