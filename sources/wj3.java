// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_checkHistoryImportPeer;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ wj3(om3 om3Var, de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLMethod_messages_checkHistoryImportPeer tLMethod_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = om3Var;
        this.d = deVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = tLMethod_messages_checkHistoryImportPeer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((om3) obj7).T3((de) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLMethod_messages_checkHistoryImportPeer) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                k0c k0cVar = (k0c) obj5;
                mm9 mm9Var = new mm9(context, k0cVar, this.b, (byte[]) obj4);
                mm9Var.E0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                mm9Var.q1 = new gm9((Runnable) obj3, (j41) obj2, context, k0cVar, (Runnable) obj);
                mm9Var.show();
                break;
            case 2:
                o6b o6bVar = (o6b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                o6bVar.getClass();
                ((r11) obj4).c(false);
                ((de) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            o6bVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new uab(o6bVar.getContext(), o6bVar.H0, this.b, 16, null, new qma((Object) o6bVar, (Object) charSequence, (byte) 27), 0L).show();
                            break;
                        }
                    }
                } else {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = o6bVar.z2;
                    o6bVar.o2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                    bm.g3(new qma((Object) o6bVar, (Object) tL_starGiftUnique, (byte) 26));
                    break;
                }
                break;
            case 3:
                bic bicVar = (bic) obj7;
                fc7 fc7Var = (fc7) obj6;
                b31 b31Var = (b31) obj2;
                bicVar.getClass();
                TLRPC.Message message = fc7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = qgc.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                bicVar.getMessagesStorage().c2(b31Var.a, fc7Var.k);
                bicVar.N.remove(b31Var);
                bm.h3((xk8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (xpc) obj);
                break;
        }
    }

    public /* synthetic */ wj3(o6b o6bVar, r11 r11Var, de deVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = o6bVar;
        this.f = r11Var;
        this.d = deVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ wj3(bic bicVar, fc7 fc7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, b31 b31Var, xk8 xk8Var, long j) {
        this.a = (byte) 3;
        this.c = bicVar;
        this.d = fc7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = b31Var;
        this.r = xk8Var;
        this.b = j;
    }

    public /* synthetic */ wj3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}
