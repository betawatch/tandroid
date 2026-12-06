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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn1 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wn1(gw1 gw1Var, jr1 jr1Var, qd2 qd2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = gw1Var;
        this.c = jr1Var;
        this.d = qd2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        String str;
        boolean z;
        Object[] objArr;
        long j;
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
        byte b = 16;
        byte b2 = 4;
        String str6 = null;
        r6 = null;
        TLRPC.User user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                gw1 gw1Var = (gw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                jr1 jr1Var = (jr1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                cea ceaVar = (cea) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (jr1Var != null) {
                        jr1Var.c(false);
                    }
                    userArr[0] = (walletuseraddress == null || walletuseraddress.user_id == 0) ? null : gw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    ceaVar.run();
                    break;
                }
                break;
            case 1:
                gw1 gw1Var2 = (gw1) this.b;
                jr1 jr1Var2 = (jr1) this.c;
                qd2 qd2Var = (qd2) this.d;
                String str7 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                jr1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    str = str7;
                    j = ((TLRPC.User) tLObject).id;
                    objArr = true;
                    z = false;
                } else {
                    str = str7;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        j = -chat.id;
                        z = se2.V(chat);
                        objArr = false;
                    } else {
                        z = false;
                        objArr = false;
                        j = 0;
                    }
                }
                sy5 L = sy5.L(gw1Var2, qd2Var);
                o1a o1aVar = new o1a(gw1Var2.getParentActivity(), gw1Var2.Da);
                L.p = new kn1(o1aVar, r10 ? (byte) 1 : (byte) 0);
                if (j != 0) {
                    if (z) {
                        i = 2131743155;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745274;
                        i2 = R.drawable.msg_discussion;
                    }
                    L.b(i2, fg6.M0(i, null), new ap0(gw1Var2, j, b2), false);
                    str6 = null;
                }
                String M0 = fg6.M0(2131746353, str6);
                boolean z7 = z;
                String str8 = str;
                L.b(R.drawable.msg_copy, M0, new tn1(gw1Var2, o1aVar, str8, (byte) 2), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, fg6.M0(2131752627, null), new pm1(gw1Var2, str8, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, fg6.M0(objArr != false ? 2131743140 : z7 ? 2131743154 : 2131743147, null), new ap0(gw1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, ul.M(200.0f), fg6.M0(2131747812, null));
                }
                o1aVar.e(L);
                o1aVar.f(qd2Var, characterStyle, spannableString, false);
                gw1Var2.showDialog(o1aVar);
                break;
            case 2:
                gw1 gw1Var3 = (gw1) this.b;
                kr1 kr1Var = (kr1) this.d;
                int[] iArr = (int[]) this.c;
                qd2 qd2Var2 = (qd2) this.e;
                k97 k97Var = (k97) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (gw1Var3.yc == kr1Var) {
                    iArr[0] = 0;
                    kr1Var.c(false);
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
                        if (richMessage != null && (message = k97Var.k) != null) {
                            message.rich_message = richMessage;
                            k97Var.y2 = null;
                            qv1 qv1Var = gw1Var3.td;
                            if (qv1Var != null && qd2Var2 != null) {
                                qv1Var.e(qd2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                jp1 jp1Var = (jp1) this.d;
                y65 y65Var = (y65) this.c;
                b75 b75Var = (b75) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.b(new zh4(cVar, updates, b));
                }
                if (G != null) {
                    String str9 = G.msg_hash;
                    if (!TextUtils.isEmpty(str9) && c.x0(str9) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = y65Var.c;
                        aVar.b = b75Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                jp1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.m("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                vea veaVar = (vea) this.c;
                k97 k97Var2 = (k97) this.e;
                jp1 jp1Var2 = (jp1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str10 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str10) && c.x0(str10) != null) {
                        z2 = true;
                        veaVar.k(k97Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.b(new zh4(cVar2, updates2, b));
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
                            jp1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.m("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                z2 = false;
                veaVar.k(k97Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                h95 h95Var = (h95) this.b;
                yt ytVar = (yt) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str11 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                b75 b75Var2 = (b75) obj;
                String str12 = (String) obj2;
                h95Var.getClass();
                if (str12 == null) {
                    if (b75Var2 != null) {
                        b75 b3 = b75Var2.b();
                        j75 j75Var = new j75(b3, ytVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        h95Var.f.sendRequestTyped(tonconnectgetnexteventid, new sc(r10 ? (byte) 1 : (byte) 0), new h85(h95Var, j75Var, b3, tonconnectsession, str11, bArr));
                        break;
                    } else {
                        str12 = "Recovery phrase is unavailable";
                    }
                }
                ytVar.a(str12);
                break;
            case 6:
                h95 h95Var2 = (h95) this.b;
                mkc mkcVar = (mkc) this.d;
                d95 d95Var = (d95) this.c;
                b75 b75Var3 = (b75) this.e;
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
                    Utilities.d.b(new zh4(h95Var2, updates3, (byte) 20));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    h95Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str4 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        h95Var2.y(d95Var, b75Var3, str4, i5, z4, mkcVar);
                        break;
                    }
                    mkcVar.a(h95.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = h95.z(tL_error3, "sendTransfer");
                        str4 = null;
                        h95Var2.y(d95Var, b75Var3, str4, i5, z4, mkcVar);
                    }
                    mkcVar.a(h95.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                hs7 hs7Var = (hs7) this.b;
                hu1 hu1Var = (hu1) this.d;
                db6 db6Var = (db6) this.c;
                String str13 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                hs7Var.getClass();
                hu1Var.c(false);
                rr7 rr7Var = hs7Var.a;
                if (rr7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = se2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    sy5 L2 = sy5.L(rr7Var, db6Var);
                    o1a e = hs7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743155;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745274;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, fg6.M0(i3, null), new fs7(hs7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, fg6.M0(2131746353, null), new es7(hs7Var, e, str13, (byte) 1), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, fg6.M0(2131752627, null), new cs7(hs7Var, str13, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, fg6.M0(z6 ? 2131743140 : z5 ? 2131743154 : 2131743147, null), new fs7(hs7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, ul.M(200.0f), fg6.M0(2131747812, null));
                    }
                    hs7Var.h(e, L2, db6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                hs7 hs7Var2 = (hs7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                hu1 hu1Var2 = (hu1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                cea ceaVar2 = (cea) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (hu1Var2 != null) {
                        hu1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user = hs7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user;
                    ceaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
