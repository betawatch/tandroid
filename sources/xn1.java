// default package

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn1 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xn1(gw1 gw1Var, kr1 kr1Var, yd2 yd2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = gw1Var;
        this.c = kr1Var;
        this.d = yd2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        Object[] objArr;
        long j;
        Object[] objArr2;
        String str;
        SpannableString spannableString;
        int i;
        int i2;
        TL_iv.RichMessage richMessage;
        TLRPC.Message message;
        String str2;
        boolean z2;
        String str3;
        boolean z3;
        String z4;
        String str4;
        boolean z5;
        boolean z6;
        long j2;
        int i3;
        int i4;
        String str5 = "NULL_ERROR";
        byte b = 18;
        byte b2 = 5;
        TLRPC.User user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                gw1 gw1Var = (gw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                kr1 kr1Var = (kr1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                xfa xfaVar = (xfa) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (kr1Var != null) {
                        kr1Var.c(false);
                    }
                    userArr[0] = (walletuseraddress == null || walletuseraddress.user_id == 0) ? null : gw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    xfaVar.run();
                    break;
                }
                break;
            case 1:
                gw1 gw1Var2 = (gw1) this.b;
                kr1 kr1Var2 = (kr1) this.c;
                yd2 yd2Var = (yd2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                kr1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    objArr = true;
                    z = false;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = bf2.V(chat);
                    objArr = false;
                } else {
                    z = false;
                    objArr = false;
                    j = 0;
                }
                s06 L = s06.L(gw1Var2, yd2Var);
                j3a j3aVar = new j3a(gw1Var2.getParentActivity(), gw1Var2.Ga);
                L.p = new ln1(j3aVar, r10 ? (byte) 1 : (byte) 0);
                boolean z7 = z;
                if (j != 0) {
                    if (z) {
                        i = 2131743116;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745235;
                        i2 = R.drawable.msg_discussion;
                    }
                    objArr2 = objArr;
                    L.b(i2, hi6.M0(i, null), new gp0(gw1Var2, j, (byte) 4), false);
                    str = null;
                } else {
                    objArr2 = objArr;
                    str = null;
                }
                L.b(R.drawable.msg_copy, hi6.M0(2131746320, str), new un1(gw1Var2, j3aVar, str6, (byte) 2), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, hi6.M0(2131752628, str), new qm1(gw1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, hi6.M0(objArr2 != false ? 2131743101 : z7 ? 2131743115 : 2131743108, null), new gp0(gw1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, bm.M(200.0f), hi6.M0(2131747779, null));
                }
                j3aVar.e(L);
                j3aVar.f(yd2Var, characterStyle, spannableString, false);
                gw1Var2.showDialog(j3aVar);
                break;
            case 2:
                gw1 gw1Var3 = (gw1) this.b;
                lr1 lr1Var = (lr1) this.d;
                int[] iArr = (int[]) this.c;
                yd2 yd2Var2 = (yd2) this.e;
                ab7 ab7Var = (ab7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (gw1Var3.Bc == lr1Var) {
                    iArr[0] = 0;
                    lr1Var.c(false);
                    if (messages_messages != null) {
                        gw1Var3.getMessagesController().k4(messages_messages.users, false);
                        gw1Var3.getMessagesController().d4(messages_messages.chats, false);
                        int i6 = 0;
                        while (true) {
                            if (i6 < messages_messages.messages.size()) {
                                TLRPC.Message message2 = messages_messages.messages.get(i6);
                                if (message2 == null || (richMessage = message2.rich_message) == null) {
                                    i6++;
                                }
                            } else {
                                richMessage = null;
                            }
                        }
                        if (richMessage != null && (message = ab7Var.k) != null) {
                            message.rich_message = richMessage;
                            ab7Var.n0(null);
                            qv1 qv1Var = gw1Var3.wd;
                            if (qv1Var != null && yd2Var2 != null) {
                                qv1Var.e(yd2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                kp1 kp1Var = (kp1) this.d;
                v85 v85Var = (v85) this.c;
                y85 y85Var = (y85) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.b(new ri4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.y0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = v85Var.c;
                        aVar.b = y85Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                kp1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.m("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                qga qgaVar = (qga) this.c;
                ab7 ab7Var2 = (ab7) this.e;
                kp1 kp1Var2 = (kp1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.y0(str8) != null) {
                        z2 = true;
                        qgaVar.k(ab7Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.b(new ri4(cVar2, updates2, b));
                        }
                        if (!z2) {
                            c.S("transfer is sent, msg_hash=" + G2.msg_hash + ", gasless=" + G2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, G2);
                            break;
                        } else {
                            kp1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.m("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                z2 = false;
                qgaVar.k(ab7Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                eb5 eb5Var = (eb5) this.b;
                rd rdVar = (rd) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                y85 y85Var2 = (y85) obj;
                String str10 = (String) obj2;
                eb5Var.getClass();
                if (str10 == null) {
                    if (y85Var2 != null) {
                        y85 b3 = y85Var2.b();
                        l85 l85Var = new l85(b3, rdVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        eb5Var.f.sendRequestTyped(tonconnectgetnexteventid, new tc(r10 ? (byte) 1 : (byte) 0), new ea5(eb5Var, l85Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                rdVar.a(str10);
                break;
            case 6:
                eb5 eb5Var2 = (eb5) this.b;
                xmc xmcVar = (xmc) this.d;
                ab5 ab5Var = (ab5) this.c;
                y85 y85Var3 = (y85) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                TLRPC.Updates updates3 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (updates3 != null) {
                    z3 = updates3.update instanceof TL_update.TL_updateSentWalletTransaction;
                    ArrayList<TLRPC.Update> arrayList = updates3.updates;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        TLRPC.Update update = arrayList.get(i7);
                        i7++;
                        z3 |= update instanceof TL_update.TL_updateSentWalletTransaction;
                    }
                    Utilities.d.b(new ri4(eb5Var2, updates3, (byte) 22));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    eb5Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str4 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        eb5Var2.y(ab5Var, y85Var3, str4, i5, z4, xmcVar);
                        break;
                    }
                    xmcVar.a(eb5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = eb5.z(tL_error3, "sendTransfer");
                        str4 = null;
                        eb5Var2.y(ab5Var, y85Var3, str4, i5, z4, xmcVar);
                    }
                    xmcVar.a(eb5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                bu7 bu7Var = (bu7) this.b;
                hu1 hu1Var = (hu1) this.d;
                fd6 fd6Var = (fd6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                bu7Var.getClass();
                hu1Var.c(false);
                mt7 mt7Var = bu7Var.a;
                if (mt7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = bf2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    s06 L2 = s06.L(mt7Var, fd6Var);
                    j3a e = bu7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743116;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745235;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, hi6.M0(i3, null), new zt7(bu7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, hi6.M0(2131746320, null), new yt7(bu7Var, e, str11, (byte) 1), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, hi6.M0(2131752628, null), new wt7(bu7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, hi6.M0(z6 ? 2131743101 : z5 ? 2131743115 : 2131743108, null), new zt7(bu7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, bm.M(200.0f), hi6.M0(2131747779, null));
                    }
                    bu7Var.h(e, L2, fd6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                bu7 bu7Var2 = (bu7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                hu1 hu1Var2 = (hu1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                xfa xfaVar2 = (xfa) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (hu1Var2 != null) {
                        hu1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user = bu7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user;
                    xfaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
