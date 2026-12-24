// default package

import android.app.Activity;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_account_confirmPhone;
import org.telegram.tlgen.TLMethod_account_confirmSimBind;
import org.telegram.tlgen.TLMethod_channels_editAdmin;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vn6(ko6 ko6Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.b = ko6Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        boolean z;
        pk7 pk7Var = (pk7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        kp6 kp6Var = pk7Var.T;
        ArrayList arrayList = pk7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            kp6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (dialog == null) {
                    boolean z2 = l21.a;
                    pk7Var.d0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = l21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            pk7Var.r2(keyAt, 0L, null);
                            if (!z) {
                                z = pk7Var.l0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        pk7Var.r2(keyAt, 0L, null);
                        if (!z) {
                            z = pk7Var.l0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) kp6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (pk7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        pk7Var.getNotificationCenter().k(xw7.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            vj7[] vj7VarArr = pk7Var.N;
                            if (i5 >= vj7VarArr.length) {
                                break;
                            }
                            vj7 vj7Var = vj7VarArr[i5];
                            if (vj7Var != null && (vj7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = pk7Var.l0();
                        }
                    }
                }
            }
        }
        if (z) {
            pk7Var.k5(null);
            pk7Var.getNotificationCenter().k(xw7.r, new Object[0]);
        }
        pk7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            pk7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:412:0x0944, code lost:
    
        if (r5 != 3) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0954, code lost:
    
        if (r5 == 16) goto L336;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:386:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x098c  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x099d  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0969  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        boolean z;
        byte b2;
        int i;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        u03 u03Var;
        byte b3;
        Object obj;
        ArrayList arrayList;
        String str;
        boolean z4;
        byte b4 = this.a;
        byte b5 = 4;
        Object obj2 = null;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        byte b6 = 1;
        byte b7 = 0;
        switch (b4) {
            case 0:
                fo6 fo6Var = (fo6) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                TLMethod_account_confirmPhone tLMethod_account_confirmPhone = (TLMethod_account_confirmPhone) obj3;
                byte b8 = fo6Var.i0;
                cp6 cp6Var = fo6Var.v0;
                fo6Var.z(false);
                fo6Var.g0 = false;
                if (tL_error == null) {
                    Activity parentActivity = cp6Var.getParentActivity();
                    if (parentActivity != null) {
                        fo6Var.o(new n86(fo6Var, parentActivity, (byte) 26));
                        break;
                    }
                } else {
                    fo6Var.h0 = tL_error.text;
                    if (b8 != 3 || ((i2 = fo6Var.j0) != 4 && i2 != 2 && i2 != 17 && i2 != 16)) {
                        if (b8 == 2) {
                            int i5 = fo6Var.j0;
                            b = 4;
                            if (i5 != 4) {
                                break;
                            }
                        } else {
                            b = 4;
                        }
                        if (b8 == b) {
                            int i6 = fo6Var.j0;
                            if (i6 != 2) {
                                if (i6 != 17) {
                                    break;
                                }
                            }
                        }
                        if (b8 == 15) {
                            z = true;
                            if (b8 != 2) {
                                b2 = 3;
                                if (b8 == 3) {
                                    bm.B3(true);
                                    xw7.e().a(fo6Var, xw7.p4);
                                }
                                fo6Var.f0 = z;
                                if (b8 != b2) {
                                    i = ((e) cp6Var).currentAccount;
                                    dk.c0(i, tL_error, cp6Var, tLMethod_account_confirmPhone, new Object[0]);
                                }
                                if (!tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                                    fo6Var.y();
                                    break;
                                } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    fo6Var.c(true);
                                    cp6Var.T1(0, true, null, true);
                                    break;
                                }
                            } else {
                                bm.C3(true);
                                xw7.e().a(fo6Var, xw7.o4);
                            }
                        } else {
                            xw7.e().a(fo6Var, xw7.o4);
                            z = true;
                        }
                        b2 = 3;
                        fo6Var.f0 = z;
                        if (b8 != b2) {
                        }
                        if (!tL_error.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        fo6Var.y();
                    }
                    fo6Var.r();
                    if (b8 == 15) {
                    }
                    b2 = 3;
                    fo6Var.f0 = z;
                    if (b8 != b2) {
                    }
                    if (!tL_error.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    fo6Var.y();
                }
                break;
            case 1:
                fo6 fo6Var2 = (fo6) obj5;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) obj3;
                fo6Var2.z(false);
                fo6Var2.g0 = false;
                cp6 cp6Var2 = fo6Var2.v0;
                if (tL_error2 == null) {
                    fo6Var2.o(new rl6(cp6Var2, (byte) 3));
                    break;
                } else if (cp6Var2.getParentActivity() != null) {
                    fo6Var2.h0 = tL_error2.text;
                    if (fo6Var2.i0 == 2) {
                        z2 = true;
                        bm.C3(true);
                        xw7.e().a(fo6Var2, xw7.o4);
                    } else {
                        z2 = true;
                    }
                    fo6Var2.f0 = z2;
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                        if (!tL_error2.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(tL_error2.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error2.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var2.getParentActivity());
                                String M0 = wi6.M0(2131744890, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M0;
                                deVar.U = wi6.M0(2131744886, null);
                                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                cp6Var2.showDialog(deVar, new bo6(fo6Var2, (byte) 1));
                                break;
                            } else {
                                i3 = ((e) cp6Var2).currentAccount;
                                dk.c0(i3, tL_error2, cp6Var2, tLMethod_account_confirmSimBind, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cp6Var2.getParentActivity());
                            String M02 = wi6.M0(2131744902, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M02;
                            deVar2.U = wi6.M0(2131744903, null);
                            alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                            cp6Var2.showDialog(deVar2, new bo6(fo6Var2, b7));
                            break;
                        }
                    } else {
                        fo6Var2.y();
                        break;
                    }
                }
                break;
            case 2:
                fo6 fo6Var3 = (fo6) obj5;
                Bundle bundle = (Bundle) obj4;
                fo6Var3.r0 = bundle;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) obj3);
                fo6Var3.s0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    fo6Var3.j0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    fo6Var3.j0 = 16;
                }
                fo6Var3.v0.y1(bundle, tL_auth_sentCode, true);
                break;
            case 3:
                ko6 ko6Var = (ko6) obj5;
                TLObject tLObject = (TLObject) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                l61 l61Var = ko6Var.b;
                cp6 cp6Var3 = ko6Var.w;
                ko6Var.s = -1;
                if (tLObject instanceof TLRPC.auth_SentCode) {
                    ko6Var.f = false;
                    l61Var.setLoading(false);
                    tr5 parentLayout = cp6Var3.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) xr1.p(1, fragmentStack);
                        ArrayList arrayList2 = new ArrayList(fragmentStack);
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj6 = arrayList2.get(i7);
                            i7++;
                            e eVar2 = (e) obj6;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            z3 = true;
                            ((ActionBarLayout) parentLayout).j(true, false);
                            cp6Var3.y1(ko6Var.d, (TLRPC.auth_SentCode) tLObject, z3);
                            break;
                        }
                    }
                    z3 = true;
                    cp6Var3.y1(ko6Var.d, (TLRPC.auth_SentCode) tLObject, z3);
                } else if (tL_error3 != null) {
                    String str2 = tL_error3.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error3.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            ko6Var.e = tL_error3.text;
                            ko6Var.f = false;
                            l61Var.setLoading(false);
                            new j41(cp6Var3.a0, null).H(R.raw.error, wi6.a0(null, null, 2131743355, tL_error3.text));
                            break;
                        } else {
                            cp6Var3.T1(0, true, null, true);
                            cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                            break;
                        }
                    } else {
                        bm.h3(new go6(ko6Var, b7), Integer.parseInt(tL_error3.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 4:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj3;
                cp6 cp6Var4 = ((ko6) obj5).w;
                cp6Var4.e = true;
                cp6 cp6Var5 = (cp6) LaunchActivity.N();
                if (cp6Var5 == null) {
                    i4 = ((e) cp6Var4).currentAccount;
                    cp6Var5 = new cp6(i4);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(cp6Var5);
                    }
                }
                cp6Var5.P1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 5:
                bp6 bp6Var = (bp6) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                HashMap hashMap = (HashMap) obj3;
                zo6 zo6Var = bp6Var.a;
                if (tLObject2 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject2;
                    if (zo6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList3 = bp6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList3 != null) {
                            int i8 = 0;
                            while (true) {
                                if (i8 >= arrayList3.size()) {
                                    u03Var = null;
                                } else if (arrayList3.get(i8) == null || !((u03) arrayList3.get(i8)).a.equals(upperCase)) {
                                    i8++;
                                } else {
                                    u03Var = (u03) arrayList3.get(i8);
                                }
                            }
                            if (u03Var != null) {
                                zo6Var.setText(u03Var.c);
                                bp6Var.F = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 6:
                or6 or6Var = (or6) obj5;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                if (((TLRPC.TL_error) obj4) != null) {
                    or6Var.getClass();
                    break;
                } else {
                    or6 or6Var2 = or6Var.t0.a;
                    while (true) {
                        ArrayList arrayList4 = or6Var2.k0;
                        if (b7 >= arrayList4.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList4.get(b7)).link.equals(tL_chatInviteExported.link)) {
                            gr6 l0 = or6Var2.l0();
                            arrayList4.remove(b7);
                            or6Var2.n0(l0);
                            break;
                        } else {
                            b7++;
                        }
                    }
                }
            case 7:
                uz6 uz6Var = (uz6) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj3;
                uz6Var.R.put(str4, tL_messages_stickerSet);
                uz6Var.S.k(tL_messages_stickerSet.set.id, str4);
                uz6Var.getNotificationCenter().k(64, str4);
                break;
            case 8:
                ((uz6) obj5).s2((TLRPC.Message) obj4, (String) obj3);
                break;
            case 9:
                uz6 uz6Var2 = (uz6) obj5;
                ArrayList arrayList5 = (ArrayList) obj4;
                px6 px6Var = (px6) obj3;
                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                    fc7 fc7Var = (fc7) arrayList5.get(i9);
                    TLRPC.TL_message e0 = uz6Var2.getMessagesStorage().e0(fc7Var.i1(), fc7.E0(fc7Var.k));
                    TLRPC.Message message = fc7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    fc7Var.s6(false);
                }
                px6Var.run();
                break;
            case 10:
                uz6 uz6Var3 = (uz6) obj5;
                ArrayList arrayList6 = (ArrayList) obj4;
                dn7 dn7Var = (dn7) obj3;
                HashMap hashMap2 = uz6Var3.A1;
                kp6 kp6Var = uz6Var3.B1;
                kp6 kp6Var2 = uz6Var3.z1;
                if (arrayList6 != null) {
                    int i10 = 0;
                    while (i10 < arrayList6.size()) {
                        int intValue = ((Integer) arrayList6.get(i10)).intValue();
                        long j = intValue;
                        dn7 dn7Var2 = (dn7) kp6Var.f(j);
                        if (dn7Var2 != null) {
                            hashMap2.remove(dn7Var2);
                            obj = obj2;
                            ArrayList arrayList7 = (ArrayList) kp6Var2.f(dn7Var2.a);
                            b3 = b6;
                            if (arrayList7 != null) {
                                int i11 = 0;
                                while (i11 < arrayList7.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i11);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList7.remove(i11);
                                        i11--;
                                    }
                                    i11++;
                                }
                                if (arrayList7.isEmpty()) {
                                    kp6Var2.l(dn7Var2.a);
                                }
                            }
                            kp6Var.l(j);
                            xw7 notificationCenter = uz6Var3.getNotificationCenter();
                            Object[] objArr = new Object[2];
                            objArr[0] = obj;
                            objArr[b3] = dn7Var2;
                            notificationCenter.k(72, objArr);
                        } else {
                            b3 = b6;
                            obj = obj2;
                        }
                        i10++;
                        obj2 = obj;
                        b6 = b3;
                    }
                    break;
                } else if (dn7Var != null) {
                    hashMap2.remove(dn7Var);
                    kp6Var2.l(dn7Var.a);
                    uz6Var3.getNotificationCenter().k(72, null, dn7Var);
                    break;
                }
                break;
            case 11:
                uz6 uz6Var4 = (uz6) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                TLRPC.Document document = (TLRPC.Document) obj3;
                if (tLObject3 != null) {
                    boolean z5 = tLObject3 instanceof TL_account.TL_savedRingtoneConverted;
                    rx9 rx9Var = uz6Var4.A0;
                    if (z5) {
                        rx9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject3).document);
                        break;
                    } else {
                        rx9Var.a(document);
                        break;
                    }
                }
                break;
            case 12:
                int i12 = 3;
                uz6 uz6Var5 = (uz6) obj5;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj4;
                String str5 = (String) obj3;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = uz6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = uz6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        uz6Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i13);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                int i14 = 0;
                                while (i14 < size3) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(i12, tL_emojiKeyword.emoticons.get(i14));
                                    executeFast.step();
                                    i14++;
                                    i12 = 3;
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size4 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i15 = 0; i15 < size4; i15++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i15));
                                    executeFast2.step();
                                }
                            }
                            i13++;
                            i12 = 3;
                        }
                        uz6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = uz6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    bm.g3(new ix6(uz6Var5, str5, b5));
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 13:
                f77 f77Var = (f77) obj3;
                uc3 uc3Var = ((k17) obj5).c;
                gk9 f = ((iv5) obj4).f();
                eq eqVar = uc3Var.d;
                o94 o94Var = uc3Var.h;
                o94Var.getClass();
                eqVar.b = lv5.q(f);
                if (!f.isEmpty()) {
                    eqVar.e = (f77) f.get(0);
                    f77Var.getClass();
                    eqVar.f = f77Var;
                }
                if (((f77) eqVar.d) == null) {
                    eqVar.d = eq.e(o94Var, (lv5) eqVar.b, (f77) eqVar.e, (v4c) eqVar.a);
                }
                eqVar.s(o94Var.y0());
                break;
            case 14:
                i57 i57Var = (i57) obj5;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                tv6 tv6Var = i57Var.u;
                if (tv6Var != null) {
                    i57Var.t.p0(tv6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    i57Var.h.n0();
                    i57Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 15:
                f57 f57Var = (f57) obj5;
                g47 g47Var = (g47) obj4;
                KeyEvent keyEvent = (KeyEvent) obj3;
                i57 i57Var2 = f57Var.b;
                if (i57Var2.h(g47Var)) {
                    i57Var2.a(keyEvent, false, false);
                } else {
                    z57 z57Var = i57Var2.h;
                    a67 a67Var = g47Var.a;
                    a67Var.getClass();
                    z57Var.getClass();
                    z57Var.g0(1, new m57(z57Var, (byte) 9), a67Var, true);
                }
                f57Var.a = null;
                break;
            case 16:
                i57 i57Var3 = (i57) obj5;
                h47 h47Var = (h47) obj3;
                if (!i57Var3.i()) {
                    i57Var3.t();
                    f8f.b(i57Var3.t, h47Var);
                    break;
                }
                break;
            case 17:
                Pair pair = (Pair) obj4;
                ((p77) obj5).b.i.N(((Integer) pair.first).intValue(), (f77) pair.second, (bm2) obj3);
                break;
            case 18:
                Pair pair2 = (Pair) obj4;
                ((p77) obj5).b.i.a(((Integer) pair2.first).intValue(), (f77) pair2.second, (Exception) obj3);
                break;
            case 19:
                b97 b97Var = (b97) obj5;
                String str6 = (String) obj4;
                TLObject tLObject4 = (TLObject) obj3;
                b97Var.F0 = 0;
                if (str6.equals(b97Var.E0) && (tLObject4 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                    ArrayList arrayList8 = b97Var.B0;
                    int size5 = arrayList8 != null ? arrayList8.size() : 0;
                    b97Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList9 = b97Var.B0;
                    int size6 = arrayList9 != null ? arrayList9.size() : 0;
                    if (!b97Var.p0 && (arrayList = b97Var.B0) != null && !arrayList.isEmpty()) {
                        b97Var.H();
                        b97Var.W.a(b97Var.K() > 0);
                        b97Var.p0 = true;
                    }
                    if (size5 != size6) {
                        b97Var.f();
                        break;
                    }
                }
                break;
            case 20:
                b97 b97Var2 = (b97) obj5;
                b97Var2.q0 = null;
                b97Var2.W((kp6) obj3, (ArrayList) obj4, true);
                break;
            case 21:
                jd7 jd7Var = (jd7) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                k0c k0cVar = jd7Var.c;
                TextView textView = jd7Var.f;
                TextView textView2 = jd7Var.e;
                if (tL_error4 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error4.text)) {
                        textView2.setText(wi6.M0(2131746785, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error4.text)) {
                        jd7Var.F = true;
                        textView2.setText(wi6.M0(2131746789, null));
                        textView.setText(wi6.M0(2131746787, null));
                    } else {
                        textView2.setText(wi6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new j41(u21.a(jd7Var.getContext()), k0cVar).g0(tL_error4, false);
                    }
                } else if (tLObject5 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject5).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i16 = calendar.get(6);
                        int i17 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i18 = calendar.get(6);
                        int i19 = calendar.get(1);
                        str = (i18 == i16 && i17 == i19) ? wi6.a0(null, null, 2131746786, wi6.D0().o0().format(new Date(j2))) : (i18 + 1 == i16 && i17 == i19) ? wi6.a0(null, null, 2131746784, wi6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? wi6.a0(null, null, 2131746788, wi6.D0().p0().format(new Date(j2)), wi6.D0().o0().format(new Date(j2))) : wi6.a0(null, null, 2131746788, wi6.D0().B0().format(new Date(j2)), wi6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = jd7Var.d.animate().alpha(1.0f);
                a73 a73Var = a73.h;
                vu8.u(alpha, a73Var, 320L);
                jd7Var.h.animate().alpha(0.0f).setInterpolator(a73Var).setDuration(320L).start();
                if (jd7Var.F) {
                    int i20 = p0c.c6;
                    tx9 W = p0c.W(p0c.u0(i20, k0cVar), 6, 0);
                    n1c M = r1c.M(i20);
                    jd7Var.setBackground(W);
                    r1c.j(jd7Var, W, null, M, k0cVar);
                    jd7Var.setOnClickListener(new v17(jd7Var, b6));
                    break;
                } else {
                    jd7Var.setBackground(null);
                    jd7Var.setOnClickListener(null);
                    break;
                }
            case 22:
                ((pk7) obj5).getNotificationCenter().k(xw7.O2, (o0c) obj4, (n0c) obj3);
                break;
            case 23:
                pk7 pk7Var = (pk7) obj5;
                long[] jArr = (long[]) obj4;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj3;
                int i21 = (int) jArr[1];
                pk7Var.getSendMessagesHelper().c0(i21);
                pk7Var.getSendMessagesHelper().h0(i21, false);
                xw7 notificationCenter2 = pk7Var.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i21);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter2.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                pk7Var.getNotificationCenter().k(22, Integer.valueOf(i21), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                break;
            case 24:
                de[] deVarArr = (de[]) obj5;
                boolean[] zArr = (boolean[]) obj4;
                e eVar3 = (e) obj3;
                de deVar3 = deVarArr[0];
                if (deVar3 != null) {
                    deVar3.setOnCancelListener(new gp1(zArr, b5));
                    eVar3.showDialog(deVarArr[0]);
                    break;
                }
                break;
            case 25:
                pk7 pk7Var2 = (pk7) obj5;
                TLObject tLObject6 = (TLObject) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                kp6 kp6Var3 = pk7Var2.X4;
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject6).objects;
                    int i22 = 0;
                    z4 = false;
                    while (i22 < Math.min(arrayList10.size(), arrayList11.size())) {
                        long longValue = ((Long) arrayList10.get(i22)).longValue();
                        if (arrayList11.get(i22) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList11.get(i22);
                            z4 = z4;
                            if (!moc.d((TL_account.RequirementToContact) kp6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    kp6Var3.l(longValue);
                                } else {
                                    kp6Var3.k(longValue, requirementToContact);
                                }
                                z4 = true;
                            }
                            TLRPC.UserFull a2 = pk7Var2.a2(longValue);
                            if (a2 == null) {
                                en7 messagesStorage = pk7Var2.getMessagesStorage();
                                messagesStorage.a.b(new kx6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 8));
                            } else if (moc.a(a2, requirementToContact)) {
                                pk7Var2.getMessagesStorage().p2(a2, true);
                            }
                            z4 = true;
                        }
                        i22++;
                        z4 = z4;
                    }
                } else {
                    z4 = false;
                }
                if (z4) {
                    pk7Var2.getNotificationCenter().k(xw7.o3, new Object[0]);
                    break;
                }
                break;
            case 26:
                a();
                break;
            case 27:
                pk7 pk7Var3 = (pk7) obj5;
                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                pk7Var3.m4(updates.users, false);
                pk7Var3.f4(updates.chats, false);
                ((Runnable) obj3).run();
                break;
            case 28:
                ((pk7) obj5).getConnectionsManager().sendRequest((TLMethod_channels_editAdmin) obj4, (th7) obj3);
                break;
            default:
                ((pk7) obj5).getConnectionsManager().sendRequest((TLMethod_messages_editChatAdmin) obj4, (kk3) obj3);
                break;
        }
    }

    public /* synthetic */ vn6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
