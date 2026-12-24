// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class yf7 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;

    public /* synthetic */ yf7(pk7 pk7Var, byte b) {
        this.a = b;
        this.b = pk7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new dg7(pk7Var, (TL_account.TL_webBrowserSettings) obj2, objArr == true ? 1 : 0));
                break;
            case 1:
                TL_account.WebBrowserSettings webBrowserSettings = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings instanceof TL_account.TL_webBrowserSettings) {
                    pk7Var.h5((TL_account.TL_webBrowserSettings) webBrowserSettings);
                    break;
                }
                break;
            case 2:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    pk7Var.b4(updates, false);
                }
                bm.g3(new ai7(pk7Var, (byte) 2));
                break;
            case 3:
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                if (updates2 != null) {
                    pk7Var.b4(updates2, false);
                }
                bm.g3(new ai7(pk7Var, objArr2 == true ? 1 : 0));
                break;
            case 4:
                TL_account.WebBrowserSettings webBrowserSettings2 = (TL_account.WebBrowserSettings) obj;
                if (webBrowserSettings2 instanceof TL_account.TL_webBrowserSettings) {
                    pk7Var.h5((TL_account.TL_webBrowserSettings) webBrowserSettings2);
                    break;
                }
                break;
            case 5:
                TLRPC.EmojiGameInfo emojiGameInfo = (TLRPC.EmojiGameInfo) obj;
                if (emojiGameInfo != null) {
                    pk7Var.q5 = emojiGameInfo;
                }
                ArrayList arrayList = pk7Var.p5;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((cqc) obj3).a(Boolean.valueOf(pk7Var.q5 instanceof TLRPC.TL_emojiGameDiceInfo));
                }
                pk7Var.p5 = null;
                break;
            default:
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                if (updates3 != null) {
                    pk7Var.b4(updates3, false);
                    break;
                }
                break;
        }
    }
}
