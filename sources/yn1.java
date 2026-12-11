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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn1 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yn1(hw1 hw1Var, mr1 mr1Var, td2 td2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = hw1Var;
        this.c = mr1Var;
        this.d = td2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026e  */
    @Override // qkc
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
        byte b = 19;
        byte b2 = 5;
        TLRPC.User user = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                hw1 hw1Var = (hw1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                mr1 mr1Var = (mr1) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                pea peaVar = (pea) this.f;
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                if (!zArr[0]) {
                    if (mr1Var != null) {
                        mr1Var.c(false);
                    }
                    userArr[0] = (walletuseraddress == null || walletuseraddress.user_id == 0) ? null : hw1Var.getMessagesController().X1(Long.valueOf(walletuseraddress.user_id));
                    peaVar.run();
                    break;
                }
                break;
            case 1:
                hw1 hw1Var2 = (hw1) this.b;
                mr1 mr1Var2 = (mr1) this.c;
                td2 td2Var = (td2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool = (Boolean) obj2;
                mr1Var2.c(false);
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                    objArr = true;
                    z = false;
                } else if (tLObject instanceof TLRPC.Chat) {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    j = -chat.id;
                    z = ve2.V(chat);
                    objArr = false;
                } else {
                    z = false;
                    objArr = false;
                    j = 0;
                }
                uz5 L = uz5.L(hw1Var2, td2Var);
                a2a a2aVar = new a2a(hw1Var2.getParentActivity(), hw1Var2.Ha);
                L.p = new mn1(a2aVar, r10 ? (byte) 1 : (byte) 0);
                boolean z7 = z;
                if (j != 0) {
                    if (z) {
                        i = 2131743132;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745251;
                        i2 = R.drawable.msg_discussion;
                    }
                    objArr2 = objArr;
                    L.b(i2, jh6.M0(i, null), new gp0(hw1Var2, j, (byte) 4), false);
                    str = null;
                } else {
                    objArr2 = objArr;
                    str = null;
                }
                L.b(R.drawable.msg_copy, jh6.M0(2131746336, str), new vn1(hw1Var2, a2aVar, str6, (byte) 2), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, jh6.M0(2131752628, str), new rm1(hw1Var2, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, jh6.M0(objArr2 != false ? 2131743117 : z7 ? 2131743131 : 2131743124, null), new gp0(hw1Var2, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, am.M(200.0f), jh6.M0(2131747795, null));
                }
                a2aVar.e(L);
                a2aVar.f(td2Var, characterStyle, spannableString, false);
                hw1Var2.showDialog(a2aVar);
                break;
            case 2:
                hw1 hw1Var3 = (hw1) this.b;
                nr1 nr1Var = (nr1) this.d;
                int[] iArr = (int[]) this.c;
                td2 td2Var2 = (td2) this.e;
                ca7 ca7Var = (ca7) this.f;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                if (hw1Var3.Cc == nr1Var) {
                    iArr[0] = 0;
                    nr1Var.c(false);
                    if (messages_messages != null) {
                        hw1Var3.getMessagesController().k4(messages_messages.users, false);
                        hw1Var3.getMessagesController().d4(messages_messages.chats, false);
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
                        if (richMessage != null && (message = ca7Var.k) != null) {
                            message.rich_message = richMessage;
                            ca7Var.n0(null);
                            rv1 rv1Var = hw1Var3.xd;
                            if (rv1Var != null && td2Var2 != null) {
                                rv1Var.e(td2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                lp1 lp1Var = (lp1) this.d;
                d85 d85Var = (d85) this.c;
                g85 g85Var = (g85) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G = c.G(updates);
                if (updates != null) {
                    Utilities.d.b(new ci4(cVar, updates, b));
                }
                if (G != null) {
                    String str7 = G.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.x0(str7) != null) {
                        c.S("disable backup: transfer is sent, msg_hash=" + G.msg_hash + ", gasless=" + G.gasless);
                        a aVar = new a(cVar);
                        aVar.a = G.msg_hash;
                        aVar.c = d85Var.c;
                        aVar.b = g85Var;
                        if (G.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, G);
                        break;
                    }
                }
                lp1Var.run();
                if (tL_error != null && (str2 = tL_error.text) != null) {
                    str5 = str2;
                }
                c.m("disable backup: sendTransfer: ".concat(str5));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                ifa ifaVar = (ifa) this.c;
                ca7 ca7Var2 = (ca7) this.e;
                lp1 lp1Var2 = (lp1) this.f;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TL_update.TL_updateSentWalletTransaction G2 = c.G(updates2);
                if (tL_error2 == null && G2 != null) {
                    String str8 = G2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.x0(str8) != null) {
                        z2 = true;
                        ifaVar.k(ca7Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                        if (updates2 != null) {
                            Utilities.d.b(new ci4(cVar2, updates2, b));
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
                            lp1Var2.run();
                            if (tL_error2 != null && (str3 = tL_error2.text) != null) {
                                str5 = str3;
                            }
                            c.m("sendTransfer: ".concat(str5));
                            break;
                        }
                    }
                }
                z2 = false;
                ifaVar.k(ca7Var2, updates2, !z2 || (wallettransaction2.pending && !wallettransaction2.failed && !TextUtils.isEmpty(wallettransaction2.id)));
                if (updates2 != null) {
                }
                if (!z2) {
                }
                break;
            case 5:
                la5 la5Var = (la5) this.b;
                qd qdVar = (qd) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                g85 g85Var2 = (g85) obj;
                String str10 = (String) obj2;
                la5Var.getClass();
                if (str10 == null) {
                    if (g85Var2 != null) {
                        g85 b3 = g85Var2.b();
                        t75 t75Var = new t75(b3, qdVar, b2);
                        TL_wallet.tonConnectGetNextEventId tonconnectgetnexteventid = new TL_wallet.tonConnectGetNextEventId();
                        tonconnectgetnexteventid.session_id = tonconnectsession.id;
                        la5Var.f.sendRequestTyped(tonconnectgetnexteventid, new sc(r10 ? (byte) 1 : (byte) 0), new l95(la5Var, t75Var, b3, tonconnectsession, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                qdVar.a(str10);
                break;
            case 6:
                la5 la5Var2 = (la5) this.b;
                xkc xkcVar = (xkc) this.d;
                ha5 ha5Var = (ha5) this.c;
                g85 g85Var3 = (g85) this.e;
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
                    Utilities.d.b(new ci4(la5Var2, updates3, (byte) 23));
                } else {
                    z3 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    la5Var2.b.M();
                }
                if (tL_error3 == null) {
                    if (z3) {
                        i5 = -1;
                        str4 = Base64.encodeToString(sendtransfer.data_normal, 2);
                        z4 = null;
                        la5Var2.y(ha5Var, g85Var3, str4, i5, z4, xkcVar);
                        break;
                    }
                    xkcVar.a(la5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i8 = tL_error3.code;
                    if (i8 >= 0 && i8 < 500) {
                        z4 = la5.z(tL_error3, "sendTransfer");
                        str4 = null;
                        la5Var2.y(ha5Var, g85Var3, str4, i5, z4, xkcVar);
                    }
                    xkcVar.a(la5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 7:
                bt7 bt7Var = (bt7) this.b;
                iu1 iu1Var = (iu1) this.d;
                hc6 hc6Var = (hc6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                bt7Var.getClass();
                iu1Var.c(false);
                ms7 ms7Var = bt7Var.a;
                if (ms7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof TLRPC.User) {
                        j2 = ((TLRPC.User) tLObject2).id;
                        z5 = false;
                        z6 = true;
                    } else if (tLObject2 instanceof TLRPC.Chat) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) tLObject2;
                        j2 = -chat2.id;
                        z5 = ve2.V(chat2);
                        z6 = false;
                    } else {
                        z5 = false;
                        z6 = false;
                        j2 = 0;
                    }
                    uz5 L2 = uz5.L(ms7Var, hc6Var);
                    a2a e = bt7Var.e(L2);
                    if (j2 != 0) {
                        if (z5) {
                            i3 = 2131743132;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745251;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, jh6.M0(i3, null), new zs7(bt7Var, j2, r10 ? (byte) 1 : (byte) 0), false);
                    }
                    L2.b(R.drawable.msg_copy, jh6.M0(2131746336, null), new ys7(bt7Var, e, str11, (byte) 1), false);
                    if (bool2.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, jh6.M0(2131752628, null), new ws7(bt7Var, str11, (byte) 6), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, jh6.M0(z6 ? 2131743117 : z5 ? 2131743131 : 2131743124, null), new zs7(bt7Var, j2, (byte) 1));
                    } else {
                        L2.p(13, am.M(200.0f), jh6.M0(2131747795, null));
                    }
                    bt7Var.h(e, L2, hc6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                bt7 bt7Var2 = (bt7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                iu1 iu1Var2 = (iu1) this.c;
                TLRPC.User[] userArr2 = (TLRPC.User[]) this.e;
                pea peaVar2 = (pea) this.f;
                TL_wallet.walletUserAddress walletuseraddress2 = (TL_wallet.walletUserAddress) obj;
                if (!zArr2[0]) {
                    if (iu1Var2 != null) {
                        iu1Var2.c(false);
                    }
                    if (walletuseraddress2 != null && walletuseraddress2.user_id != 0) {
                        user = bt7Var2.a().X1(Long.valueOf(walletuseraddress2.user_id));
                    }
                    userArr2[0] = user;
                    peaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
