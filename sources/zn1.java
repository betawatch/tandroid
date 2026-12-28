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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zn1(yv1 yv1Var, kr1 kr1Var, od2 od2Var, String str, CharacterStyle characterStyle) {
        this.a = (byte) 1;
        this.b = yv1Var;
        this.c = kr1Var;
        this.d = od2Var;
        this.e = str;
        this.f = characterStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026a  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v5, types: [org.telegram.ui.ActionBar.e, yv1] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v4 */
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        long j;
        Boolean bool;
        SpannableString spannableString;
        int i;
        int i2;
        ylc ylcVar;
        TLRPC.Message message;
        String str;
        ?? r13;
        String str2;
        boolean z2;
        String z3;
        String str3;
        boolean z4;
        ?? r28;
        long j2;
        int i3;
        int i4;
        String str4 = "NULL_ERROR";
        byte b = 27;
        qzc qzcVar = null;
        r5 = null;
        qzc qzcVar2 = null;
        String str5 = null;
        qzcVar = null;
        byte b2 = 1;
        r8 = true;
        boolean z5 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                boolean[] zArr = (boolean[]) this.d;
                kr1 kr1Var = (kr1) this.c;
                qzc[] qzcVarArr = (qzc[]) this.e;
                qea qeaVar = (qea) this.f;
                d2d d2dVar = (d2d) obj;
                if (!zArr[0]) {
                    if (kr1Var != null) {
                        kr1Var.c(false);
                    }
                    if (d2dVar != null && d2dVar.user_id != 0) {
                        qzcVar = yv1Var.getMessagesController().b2(Long.valueOf(d2dVar.user_id));
                    }
                    qzcVarArr[0] = qzcVar;
                    qeaVar.run();
                    break;
                }
                break;
            case 1:
                ?? r1 = (yv1) this.b;
                kr1 kr1Var2 = (kr1) this.c;
                od2 od2Var = (od2) this.d;
                String str6 = (String) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                TLObject tLObject = (TLObject) obj;
                Boolean bool2 = (Boolean) obj2;
                kr1Var2.c(false);
                if (tLObject instanceof qzc) {
                    j = ((qzc) tLObject).id;
                    z = false;
                } else if (tLObject instanceof tub) {
                    tub tubVar = (tub) tLObject;
                    j = -tubVar.id;
                    z = pe2.V(tubVar);
                    b2 = 0;
                } else {
                    z = false;
                    b2 = 0;
                    j = 0;
                }
                g16 L = g16.L(r1, od2Var);
                q2a q2aVar = new q2a(r1.getParentActivity(), r1.Na);
                L.p = new on1(q2aVar, b3);
                boolean z6 = z;
                if (j != 0) {
                    if (z) {
                        i = 2131743007;
                        i2 = R.drawable.msg_channel;
                    } else {
                        i = 2131745157;
                        i2 = R.drawable.msg_discussion;
                    }
                    bool = bool2;
                    L.b(i2, ki6.M0(i, null), new vp0(r1, j, (byte) 4), false);
                    str5 = null;
                } else {
                    bool = bool2;
                }
                L.b(R.drawable.msg_copy, ki6.M0(2131746242, str5), new wn1(r1, q2aVar, str6, (byte) 3), false);
                if (bool.booleanValue()) {
                    L.b(R.drawable.outline_gram_24, ki6.M0(2131752596, str5), new sm1(r1, str6, (byte) 11), false);
                }
                L.k();
                if (j != 0) {
                    spannableString = null;
                    L.n(tLObject, ki6.M0(b2 != 0 ? 2131742992 : z6 ? 2131743006 : 2131742999, null), new vp0(r1, j, (byte) 5));
                } else {
                    spannableString = null;
                    L.p(13, nm.M(200.0f), ki6.M0(2131747702, null));
                }
                q2aVar.e(L);
                q2aVar.f(od2Var, characterStyle, spannableString, false);
                r1.showDialog(q2aVar);
                break;
            case 2:
                yv1 yv1Var2 = (yv1) this.b;
                lr1 lr1Var = (lr1) this.d;
                int[] iArr = (int[]) this.c;
                od2 od2Var2 = (od2) this.e;
                xa7 xa7Var = (xa7) this.f;
                pcd pcdVar = (pcd) obj;
                if (yv1Var2.Kc == lr1Var) {
                    iArr[0] = 0;
                    lr1Var.c(false);
                    if (pcdVar != null) {
                        yv1Var2.getMessagesController().q4(pcdVar.users, false);
                        yv1Var2.getMessagesController().j4(pcdVar.chats, false);
                        int i5 = 0;
                        while (true) {
                            if (i5 < pcdVar.messages.size()) {
                                TLRPC.Message message2 = pcdVar.messages.get(i5);
                                if (message2 == null || (ylcVar = message2.rich_message) == null) {
                                    i5++;
                                }
                            } else {
                                ylcVar = null;
                            }
                        }
                        if (ylcVar != null && (message = xa7Var.k) != null) {
                            message.rich_message = ylcVar;
                            xa7Var.o0(null);
                            kv1 kv1Var = yv1Var2.Fd;
                            if (kv1Var != null && od2Var2 != null) {
                                kv1Var.e(od2Var2, true, false, true);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                c cVar = (c) this.b;
                mp1 mp1Var = (mp1) this.d;
                la5 la5Var = (la5) this.c;
                oa5 oa5Var = (oa5) this.e;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.f;
                ezc ezcVar = (ezc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ayc I = c.I(ezcVar);
                if (ezcVar != null) {
                    Utilities.d.b(new mj4(cVar, ezcVar, b));
                }
                if (I != null) {
                    String str7 = I.msg_hash;
                    if (!TextUtils.isEmpty(str7) && c.B0(str7) != null) {
                        c.V("disable backup: transfer is sent, msg_hash=" + I.msg_hash + ", gasless=" + I.gasless);
                        a aVar = new a(cVar);
                        aVar.a = I.msg_hash;
                        aVar.c = la5Var.c;
                        aVar.b = oa5Var;
                        if (I.transaction != null) {
                            aVar.a();
                        } else {
                            cVar.s.add(aVar);
                        }
                        cVar.d(wallettransaction, I);
                        break;
                    }
                }
                mp1Var.run();
                if (tL_error != null && (str = tL_error.text) != null) {
                    str4 = str;
                }
                c.o("disable backup: sendTransfer: ".concat(str4));
                break;
            case 4:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) this.d;
                vfa vfaVar = (vfa) this.c;
                xa7 xa7Var2 = (xa7) this.e;
                mp1 mp1Var2 = (mp1) this.f;
                ezc ezcVar2 = (ezc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ayc I2 = c.I(ezcVar2);
                if (tL_error2 == null && I2 != null) {
                    String str8 = I2.msg_hash;
                    if (!TextUtils.isEmpty(str8) && c.B0(str8) != null) {
                        r13 = true;
                        ?? r14 = (!wallettransaction2.pending || wallettransaction2.failed || TextUtils.isEmpty(wallettransaction2.id)) ? false : true;
                        if (r13 == false && r14 == false) {
                            z5 = false;
                        }
                        vfaVar.k(xa7Var2, ezcVar2, z5);
                        if (ezcVar2 != null) {
                            Utilities.d.b(new mj4(cVar2, ezcVar2, b));
                        }
                        if (r13 != true) {
                            c.V("transfer is sent, msg_hash=" + I2.msg_hash + ", gasless=" + I2.gasless);
                            Runnable runnable = (Runnable) cVar2.r.remove(wallettransaction2);
                            if (runnable != null) {
                                runnable.run();
                            }
                            cVar2.d(wallettransaction2, I2);
                            break;
                        } else {
                            mp1Var2.run();
                            if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                str4 = str2;
                            }
                            c.o("sendTransfer: ".concat(str4));
                            break;
                        }
                    }
                }
                r13 = false;
                if (!wallettransaction2.pending) {
                }
                if (r13 == false) {
                    z5 = false;
                }
                vfaVar.k(xa7Var2, ezcVar2, z5);
                if (ezcVar2 != null) {
                }
                if (r13 != true) {
                }
                break;
            case 5:
                sc5 sc5Var = (sc5) this.b;
                d8f d8fVar = (d8f) this.d;
                pc5 pc5Var = (pc5) this.c;
                oa5 oa5Var2 = (oa5) this.e;
                fce fceVar = (fce) this.f;
                ezc ezcVar3 = (ezc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (ezcVar3 != null) {
                    z2 = ezcVar3.update instanceof ayc;
                    ArrayList<zsc> arrayList = ezcVar3.updates;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        zsc zscVar = arrayList.get(i6);
                        i6++;
                        z2 |= zscVar instanceof ayc;
                    }
                    Utilities.d.b(new va5(sc5Var, ezcVar3, b2));
                } else {
                    z2 = false;
                }
                if (tL_error3 != null && "WALLET_KEY_MISMATCH".equals(tL_error3.text)) {
                    sc5Var.b.O();
                }
                if (tL_error3 == null) {
                    if (z2) {
                        b3 = -1;
                        str3 = Base64.encodeToString(fceVar.data_normal, 2);
                        z3 = null;
                        sc5Var.y(pc5Var, oa5Var2, str3, b3, z3, d8fVar);
                        break;
                    }
                    d8fVar.a(sc5.z(tL_error3, "sendTransfer"));
                    break;
                } else {
                    int i7 = tL_error3.code;
                    if (i7 >= 0 && i7 < 500) {
                        z3 = sc5.z(tL_error3, "sendTransfer");
                        str3 = null;
                        sc5Var.y(pc5Var, oa5Var2, str3, b3, z3, d8fVar);
                    }
                    d8fVar.a(sc5.z(tL_error3, "sendTransfer"));
                }
                break;
            case 6:
                sc5 sc5Var2 = (sc5) this.b;
                sh7 sh7Var = (sh7) this.d;
                ssc sscVar = (ssc) this.c;
                String str9 = (String) this.e;
                byte[] bArr = (byte[]) this.f;
                oa5 oa5Var3 = (oa5) obj;
                String str10 = (String) obj2;
                sc5Var2.getClass();
                if (str10 == null) {
                    if (oa5Var3 != null) {
                        oa5 b4 = oa5Var3.b();
                        aa5 aa5Var = new aa5((Object) b4, (Object) sh7Var, (byte) 7);
                        mce mceVar = new mce();
                        mceVar.session_id = sscVar.id;
                        sc5Var2.f.sendRequestTyped(mceVar, new lc(b3), new pb5(sc5Var2, aa5Var, b4, sscVar, str9, bArr));
                        break;
                    } else {
                        str10 = "Recovery phrase is unavailable";
                    }
                }
                sh7Var.a(str10);
                break;
            case 7:
                gu7 gu7Var = (gu7) this.b;
                bu1 bu1Var = (bu1) this.d;
                kd6 kd6Var = (kd6) this.c;
                String str11 = (String) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                TLObject tLObject2 = (TLObject) obj;
                Boolean bool3 = (Boolean) obj2;
                gu7Var.getClass();
                bu1Var.c(false);
                st7 st7Var = gu7Var.a;
                if (st7Var.getParentActivity() != null) {
                    if (tLObject2 instanceof qzc) {
                        j2 = ((qzc) tLObject2).id;
                        r28 = true;
                        z4 = false;
                    } else if (tLObject2 instanceof tub) {
                        tub tubVar2 = (tub) tLObject2;
                        j2 = -tubVar2.id;
                        z4 = pe2.V(tubVar2);
                        r28 = false;
                    } else {
                        z4 = false;
                        r28 = false;
                        j2 = 0;
                    }
                    g16 L2 = g16.L(st7Var, kd6Var);
                    q2a e = gu7Var.e(L2);
                    if (j2 != 0) {
                        if (z4) {
                            i3 = 2131743007;
                            i4 = R.drawable.msg_channel;
                        } else {
                            i3 = 2131745157;
                            i4 = R.drawable.msg_discussion;
                        }
                        L2.b(i4, ki6.M0(i3, null), new eu7(gu7Var, j2, b3), false);
                    }
                    L2.b(R.drawable.msg_copy, ki6.M0(2131746242, null), new du7(gu7Var, e, str11, b2), false);
                    if (bool3.booleanValue()) {
                        L2.b(R.drawable.outline_gram_24, ki6.M0(2131752596, null), new bu7(gu7Var, str11, (byte) 7), false);
                    }
                    L2.k();
                    if (j2 != 0) {
                        L2.n(tLObject2, ki6.M0(r28 != false ? 2131742992 : z4 ? 2131743006 : 2131742999, null), new eu7(gu7Var, j2, b2));
                    } else {
                        L2.p(13, nm.M(200.0f), ki6.M0(2131747702, null));
                    }
                    gu7Var.h(e, L2, kd6Var, characterStyle2, null);
                    break;
                }
                break;
            default:
                gu7 gu7Var2 = (gu7) this.b;
                boolean[] zArr2 = (boolean[]) this.d;
                bu1 bu1Var2 = (bu1) this.c;
                qzc[] qzcVarArr2 = (qzc[]) this.e;
                qea qeaVar2 = (qea) this.f;
                d2d d2dVar2 = (d2d) obj;
                if (!zArr2[0]) {
                    if (bu1Var2 != null) {
                        bu1Var2.c(false);
                    }
                    if (d2dVar2 != null && d2dVar2.user_id != 0) {
                        qzcVar2 = gu7Var2.a().b2(Long.valueOf(d2dVar2.user_id));
                    }
                    qzcVarArr2[0] = qzcVar2;
                    qeaVar2.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zn1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
