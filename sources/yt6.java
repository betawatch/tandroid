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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yt6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }

    private final void a() {
        pq7 pq7Var = (pq7) this.b;
        long[] jArr = (long[]) this.c;
        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.d;
        int i = (int) jArr[1];
        pq7Var.getSendMessagesHelper().c0(i);
        pq7Var.getSendMessagesHelper().h0(i, false);
        j38 notificationCenter = pq7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(j38.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        pq7Var.getNotificationCenter().k(j38.K, Integer.valueOf(i), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        pq7 pq7Var = (pq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        mv6 mv6Var = pq7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof TL_account.RequirementToContact) {
                    TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList2.get(i);
                    if (!uwc.d((TL_account.RequirementToContact) mv6Var.f(longValue), requirementToContact)) {
                        if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                            mv6Var.l(longValue);
                        } else {
                            mv6Var.k(longValue, requirementToContact);
                        }
                        z = true;
                    }
                    TLRPC.UserFull b2 = pq7Var.b2(longValue);
                    if (b2 == null) {
                        et7 messagesStorage = pq7Var.getMessagesStorage();
                        messagesStorage.a.b(new gp6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 10));
                    } else if (uwc.a(b2, requirementToContact)) {
                        pq7Var.getMessagesStorage().p2(b2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            pq7Var.getNotificationCenter().k(j38.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        pq7 pq7Var = (pq7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        mv6 mv6Var = pq7Var.W;
        ArrayList arrayList = pq7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            mv6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (dialog == null) {
                    boolean z2 = g41.a;
                    pq7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = g41.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            pq7Var.s2(keyAt, 0L, null);
                            if (!z) {
                                z = pq7Var.l0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        pq7Var.s2(keyAt, 0L, null);
                        if (!z) {
                            z = pq7Var.l0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) mv6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (pq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        pq7Var.getNotificationCenter().k(j38.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            vp7[] vp7VarArr = pq7Var.Q;
                            if (i5 >= vp7VarArr.length) {
                                break;
                            }
                            vp7 vp7Var = vp7VarArr[i5];
                            if (vp7Var != null && (vp7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = pq7Var.l0();
                        }
                    }
                }
            }
        }
        if (z) {
            pq7Var.m5(null);
            pq7Var.getNotificationCenter().k(j38.r, new Object[0]);
        }
        pq7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            pq7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20, types: [int] */
    /* JADX WARN: Type inference failed for: r14v22 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        e33 e33Var;
        Object obj;
        boolean z;
        ArrayList arrayList;
        String str;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        Object obj2 = null;
        byte b4 = 2;
        byte b5 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                iu6 iu6Var = (iu6) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                TLObject tLObject = (TLObject) obj3;
                byte b6 = iu6Var.l0;
                ev6 ev6Var = iu6Var.y0;
                iu6Var.y(false);
                iu6Var.j0 = false;
                if (tL_error == null) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    iu6Var.t();
                    iu6Var.s();
                    i4 = ((e) ev6Var).currentAccount;
                    hwc.h(i4).v(user);
                    i5 = ((e) ev6Var).currentAccount;
                    hwc.h(i5).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(user);
                    i6 = ((e) ev6Var).currentAccount;
                    et7.a0(i6).q1(arrayList2, null, true, true);
                    i7 = ((e) ev6Var).currentAccount;
                    pq7.v1(i7).n4(user, false, false);
                    i8 = ((e) ev6Var).currentAccount;
                    j38.f(i8).k(49, new Object[0]);
                    ev6Var.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b6 == 3) {
                        cn.U();
                    }
                    iu6Var.o(new ut6(iu6Var, (byte) 5));
                    break;
                } else {
                    iu6Var.k0 = tL_error.text;
                    iu6Var.j0 = false;
                    ev6Var.b2(false, true);
                    if ((b6 == 3 && ((i3 = iu6Var.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b6 == 2 && ((i2 = iu6Var.m0) == 4 || i2 == 3)) || (b6 == 4 && ((i = iu6Var.m0) == 2 || i == 17 || i == 16)))) {
                        iu6Var.r();
                    }
                    if (b6 == 15) {
                        j38.e().a(iu6Var, j38.p4);
                    } else if (b6 == 2) {
                        cn.C3(true);
                        j38.e().a(iu6Var, j38.p4);
                    } else if (b6 == 3) {
                        cn.B3(true);
                        j38.e().a(iu6Var, j38.q4);
                    }
                    iu6Var.i0 = true;
                    if (b6 != 3) {
                        if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, "InvalidPhoneNumber"));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            iu6Var.x();
                            break;
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            iu6Var.c(true);
                            ev6Var.a2(0, true, null, true);
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                        } else {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                        }
                        int i15 = 0;
                        while (true) {
                            ro2 ro2Var = iu6Var.f;
                            ep2[] ep2VarArr = ro2Var.f;
                            if (i15 >= ep2VarArr.length) {
                                ro2Var.e = false;
                                ep2VarArr[0].requestFocus();
                                break;
                            } else {
                                ep2VarArr[i15].setText("");
                                i15++;
                            }
                        }
                    }
                }
                break;
            case 1:
                iu6 iu6Var2 = (iu6) obj5;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLMethod_account_confirmPhone tLMethod_account_confirmPhone = (TLMethod_account_confirmPhone) obj3;
                byte b7 = iu6Var2.l0;
                ev6 ev6Var2 = iu6Var2.y0;
                iu6Var2.y(false);
                iu6Var2.j0 = false;
                if (tL_error2 == null) {
                    Activity parentActivity = ev6Var2.getParentActivity();
                    if (parentActivity != null) {
                        iu6Var2.o(new kt6(iu6Var2, parentActivity, b3));
                        break;
                    }
                } else {
                    iu6Var2.k0 = tL_error2.text;
                    if ((b7 == 3 && ((i12 = iu6Var2.m0) == 4 || i12 == 2 || i12 == 17 || i12 == 16)) || ((b7 == 2 && ((i10 = iu6Var2.m0) == 4 || i10 == 3)) || (b7 == 4 && ((i9 = iu6Var2.m0) == 2 || i9 == 17 || i9 == 16)))) {
                        iu6Var2.r();
                    }
                    if (b7 == 15) {
                        j38.e().a(iu6Var2, j38.p4);
                    } else if (b7 == 2) {
                        cn.C3(true);
                        j38.e().a(iu6Var2, j38.p4);
                    } else if (b7 == 3) {
                        cn.B3(true);
                        j38.e().a(iu6Var2, j38.q4);
                    }
                    iu6Var2.i0 = true;
                    if (b7 != 3) {
                        i11 = ((e) ev6Var2).currentAccount;
                        el.c0(i11, tL_error2, ev6Var2, tLMethod_account_confirmPhone, new Object[0]);
                    }
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY") && !tL_error2.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            iu6Var2.c(true);
                            ev6Var2.a2(0, true, null, true);
                            break;
                        }
                    } else {
                        iu6Var2.x();
                        break;
                    }
                }
                break;
            case 2:
                iu6 iu6Var3 = (iu6) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) obj3;
                iu6Var3.y(false);
                iu6Var3.j0 = false;
                ev6 ev6Var3 = iu6Var3.y0;
                if (tL_error3 == null) {
                    iu6Var3.o(new tr6(ev6Var3, b2));
                    break;
                } else if (ev6Var3.getParentActivity() != null) {
                    iu6Var3.k0 = tL_error3.text;
                    if (iu6Var3.l0 == 2) {
                        cn.C3(true);
                        j38.e().a(iu6Var3, j38.p4);
                    }
                    iu6Var3.i0 = true;
                    if (!tL_error3.text.contains("PHONE_CODE_EMPTY") && !tL_error3.text.contains("PHONE_CODE_INVALID")) {
                        if (!tL_error3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(tL_error3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var3.getParentActivity());
                                String M0 = xo6.M0(2131744859, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131744855, null);
                                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                ev6Var3.showDialog(efVar, new eu6(iu6Var3, b5));
                                break;
                            } else {
                                i13 = ((e) ev6Var3).currentAccount;
                                el.c0(i13, tL_error3, ev6Var3, tLMethod_account_confirmSimBind, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ev6Var3.getParentActivity());
                            String M02 = xo6.M0(2131744871, null);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = M02;
                            efVar2.X = xo6.M0(2131744872, null);
                            alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                            ev6Var3.showDialog(efVar2, new eu6(iu6Var3, (byte) 0));
                            break;
                        }
                    } else {
                        iu6Var3.x();
                        break;
                    }
                }
                break;
            case 3:
                iu6 iu6Var4 = (iu6) obj5;
                Bundle bundle = (Bundle) obj4;
                iu6Var4.u0 = bundle;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) obj3);
                iu6Var4.v0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    iu6Var4.m0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    iu6Var4.m0 = 16;
                }
                iu6Var4.y0.F1(bundle, tL_auth_sentCode, true);
                break;
            case 4:
                nu6 nu6Var = (nu6) obj5;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                f81 f81Var = nu6Var.b;
                ev6 ev6Var4 = nu6Var.w;
                nu6Var.s = -1;
                if (tLObject2 instanceof TLRPC.auth_SentCode) {
                    nu6Var.f = false;
                    f81Var.setLoading(false);
                    hx5 parentLayout = ev6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) ds1.n(1, fragmentStack);
                        ArrayList arrayList3 = new ArrayList(fragmentStack);
                        int size = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size) {
                            Object obj6 = arrayList3.get(i16);
                            i16++;
                            e eVar2 = (e) obj6;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).k(true, false);
                        }
                    }
                    ev6Var4.F1(nu6Var.d, (TLRPC.auth_SentCode) tLObject2, true);
                    break;
                } else if (tL_error4 != null) {
                    String str2 = tL_error4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            nu6Var.e = tL_error4.text;
                            nu6Var.f = false;
                            f81Var.setLoading(false);
                            new d61(ev6Var4.d0, null).H(R.raw.error, xo6.a0(null, null, 2131743324, tL_error4.text));
                            break;
                        } else {
                            ev6Var4.a2(0, true, null, true);
                            ev6Var4.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        cn.h3(new ju6(nu6Var, (byte) 0), Integer.parseInt(tL_error4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 5:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj3;
                ev6 ev6Var5 = ((nu6) obj5).w;
                ev6Var5.e = true;
                ev6 ev6Var6 = (ev6) LaunchActivity.N();
                if (ev6Var6 == null) {
                    i14 = ((e) ev6Var5).currentAccount;
                    ev6Var6 = new ev6(i14);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(ev6Var6);
                    }
                }
                ev6Var6.W1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 6:
                dv6 dv6Var = (dv6) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                HashMap hashMap = (HashMap) obj4;
                bv6 bv6Var = dv6Var.a;
                if (tLObject3 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject3;
                    if (bv6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList4 = dv6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 >= arrayList4.size()) {
                                    e33Var = null;
                                } else if (arrayList4.get(i17) == null || !((e33) arrayList4.get(i17)).a.equals(upperCase)) {
                                    i17++;
                                } else {
                                    e33Var = (e33) arrayList4.get(i17);
                                }
                            }
                            if (e33Var != null) {
                                bv6Var.setText(e33Var.c);
                                dv6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                qx6 qx6Var = (qx6) obj5;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                if (((TLRPC.TL_error) obj4) != null) {
                    qx6Var.getClass();
                    break;
                } else {
                    qx6 qx6Var2 = qx6Var.w0.a;
                    int i18 = 0;
                    while (true) {
                        ArrayList arrayList5 = qx6Var2.n0;
                        if (i18 >= arrayList5.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList5.get(i18)).link.equals(tL_chatInviteExported.link)) {
                            hx6 s0 = qx6Var2.s0();
                            arrayList5.remove(i18);
                            qx6Var2.u0(s0);
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
            case 8:
                x57 x57Var = (x57) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj3;
                x57Var.U.put(str4, tL_messages_stickerSet);
                x57Var.V.k(tL_messages_stickerSet.set.id, str4);
                x57Var.getNotificationCenter().k(64, str4);
                break;
            case 9:
                ((x57) obj5).s2((TLRPC.Message) obj4, (String) obj3);
                break;
            case 10:
                boolean z2 = false;
                x57 x57Var2 = (x57) obj5;
                ArrayList arrayList6 = (ArrayList) obj4;
                r37 r37Var = (r37) obj3;
                int i19 = 0;
                while (i19 < arrayList6.size()) {
                    fi7 fi7Var = (fi7) arrayList6.get(i19);
                    TLRPC.TL_message e0 = x57Var2.getMessagesStorage().e0(fi7Var.i1(), fi7.E0(fi7Var.k));
                    TLRPC.Message message = fi7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    fi7Var.u6(z2);
                    i19++;
                    z2 = false;
                }
                r37Var.run();
                break;
            case 11:
                x57 x57Var3 = (x57) obj5;
                ArrayList arrayList7 = (ArrayList) obj4;
                dt7 dt7Var = (dt7) obj3;
                HashMap hashMap2 = x57Var3.D1;
                mv6 mv6Var = x57Var3.E1;
                mv6 mv6Var2 = x57Var3.C1;
                if (arrayList7 != null) {
                    int i20 = 0;
                    while (i20 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i20)).intValue();
                        long j = intValue;
                        dt7 dt7Var2 = (dt7) mv6Var.f(j);
                        if (dt7Var2 != null) {
                            hashMap2.remove(dt7Var2);
                            ArrayList arrayList8 = (ArrayList) mv6Var2.f(dt7Var2.a);
                            obj = obj2;
                            if (arrayList8 != null) {
                                int i21 = 0;
                                while (i21 < arrayList8.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList8.get(i21);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList8.remove(i21);
                                        i21--;
                                    }
                                    i21++;
                                }
                                if (arrayList8.isEmpty()) {
                                    mv6Var2.l(dt7Var2.a);
                                }
                            }
                            mv6Var.l(j);
                            x57Var3.getNotificationCenter().k(72, obj, dt7Var2);
                        } else {
                            obj = obj2;
                        }
                        i20++;
                        obj2 = obj;
                    }
                    break;
                } else if (dt7Var != null) {
                    hashMap2.remove(dt7Var);
                    mv6Var2.l(dt7Var.a);
                    x57Var3.getNotificationCenter().k(72, null, dt7Var);
                    break;
                }
                break;
            case 12:
                x57 x57Var4 = (x57) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TLRPC.Document document = (TLRPC.Document) obj4;
                if (tLObject4 != null) {
                    boolean z3 = tLObject4 instanceof TL_account.TL_savedRingtoneConverted;
                    j4a j4aVar = x57Var4.D0;
                    if (z3) {
                        j4aVar.a(((TL_account.TL_savedRingtoneConverted) tLObject4).document);
                        break;
                    } else {
                        j4aVar.a(document);
                        break;
                    }
                }
                break;
            case 13:
                x57 x57Var5 = (x57) obj5;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj4;
                String str5 = (String) obj3;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = x57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = x57Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        x57Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        int i22 = 0;
                        while (i22 < size2) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i22);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                for (?? r14 = r3; r14 < size3; r14++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, tL_emojiKeyword.emoticons.get(r14));
                                    executeFast.step();
                                    r3 = r3;
                                }
                                z = r3;
                            } else {
                                z = r3;
                                if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                    TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                    String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                    int size4 = tL_emojiKeywordDeleted.emoticons.size();
                                    for (?? r11 = z; r11 < size4; r11++) {
                                        executeFast2.requery();
                                        executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                        executeFast2.bindString(2, lowerCase2);
                                        executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(r11));
                                        executeFast2.step();
                                    }
                                }
                            }
                            i22++;
                            r3 = z;
                        }
                        x57Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = x57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    cn.g3(new l37(x57Var5, str5, b3));
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 14:
                fd7 fd7Var = (fd7) obj3;
                nf3 nf3Var = ((m77) obj5).c;
                zq9 g = ((z06) obj4).g();
                fr frVar = nf3Var.d;
                ae4 ae4Var = nf3Var.h;
                ae4Var.getClass();
                frVar.b = b16.q(g);
                if (!g.isEmpty()) {
                    frVar.e = (fd7) g.get(0);
                    fd7Var.getClass();
                    frVar.f = fd7Var;
                }
                if (((fd7) frVar.d) == null) {
                    frVar.d = fr.e(ae4Var, (b16) frVar.b, (fd7) frVar.e, (tcc) frVar.a);
                }
                frVar.s(ae4Var.y0());
                break;
            case 15:
                ib7 ib7Var = (ib7) obj5;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                nd4 nd4Var = ib7Var.u;
                if (nd4Var != null) {
                    ib7Var.t.p0(nd4Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    ib7Var.h.n0();
                    ib7Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 16:
                fb7 fb7Var = (fb7) obj5;
                ha7 ha7Var = (ha7) obj4;
                KeyEvent keyEvent = (KeyEvent) obj3;
                ib7 ib7Var2 = fb7Var.b;
                if (ib7Var2.h(ha7Var)) {
                    ib7Var2.a(keyEvent, false, false);
                } else {
                    ac7 ac7Var = ib7Var2.h;
                    bc7 bc7Var = ha7Var.a;
                    bc7Var.getClass();
                    ac7Var.getClass();
                    ac7Var.g0(1, new mb7(ac7Var, (byte) 9), bc7Var, true);
                }
                fb7Var.a = null;
                break;
            case 17:
                ib7 ib7Var3 = (ib7) obj5;
                ia7 ia7Var = (ia7) obj3;
                if (!ib7Var3.i()) {
                    ib7Var3.t();
                    eif.b(ib7Var3.t, ia7Var);
                    break;
                }
                break;
            case 18:
                Pair pair = (Pair) obj4;
                ((pd7) obj5).b.i.m(((Integer) pair.first).intValue(), (fd7) pair.second, (o7g) obj3);
                break;
            case 19:
                Pair pair2 = (Pair) obj4;
                ((pd7) obj5).b.i.a(((Integer) pair2.first).intValue(), (fd7) pair2.second, (Exception) obj3);
                break;
            case 20:
                cf7 cf7Var = (cf7) obj5;
                String str6 = (String) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                cf7Var.I0 = 0;
                if (str6.equals(cf7Var.H0) && (tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                    ArrayList arrayList9 = cf7Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    cf7Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList10 = cf7Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!cf7Var.s0 && (arrayList = cf7Var.E0) != null && !arrayList.isEmpty()) {
                        cf7Var.H();
                        cf7Var.Z.a(cf7Var.K() > 0);
                        cf7Var.s0 = true;
                    }
                    if (size5 != size6) {
                        cf7Var.f();
                        break;
                    }
                }
                break;
            case 21:
                cf7 cf7Var2 = (cf7) obj5;
                cf7Var2.t0 = null;
                cf7Var2.W((mv6) obj3, (ArrayList) obj4, true);
                break;
            case 22:
                ij7 ij7Var = (ij7) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                h8c h8cVar = ij7Var.c;
                TextView textView = ij7Var.f;
                TextView textView2 = ij7Var.e;
                if (tL_error5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        textView2.setText(xo6.M0(2131746754, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        ij7Var.I = true;
                        textView2.setText(xo6.M0(2131746758, null));
                        textView.setText(xo6.M0(2131746756, null));
                    } else {
                        textView2.setText(xo6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new d61(p41.a(ij7Var.getContext()), h8cVar).g0(tL_error5, false);
                    }
                } else if (tLObject6 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject6).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i23 = calendar.get(6);
                        int i24 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i25 = calendar.get(6);
                        int i26 = calendar.get(1);
                        str = (i25 == i23 && i24 == i26) ? xo6.a0(null, null, 2131746755, xo6.D0().o0().format(new Date(j2))) : (i25 + 1 == i23 && i24 == i26) ? xo6.a0(null, null, 2131746753, xo6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? xo6.a0(null, null, 2131746757, xo6.D0().p0().format(new Date(j2)), xo6.D0().o0().format(new Date(j2))) : xo6.a0(null, null, 2131746757, xo6.D0().B0().format(new Date(j2)), xo6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = ij7Var.d.animate().alpha(1.0f);
                m93 m93Var = m93.h;
                j19.u(alpha, m93Var, 320L);
                ij7Var.h.animate().alpha(0.0f).setInterpolator(m93Var).setDuration(320L).start();
                if (ij7Var.I) {
                    int i27 = l8c.c6;
                    l4a W = l8c.W(l8c.u0(i27, h8cVar), 6, 0);
                    j9c M = n9c.M(i27);
                    ij7Var.setBackground(W);
                    n9c.j(ij7Var, W, null, M, h8cVar);
                    ij7Var.setOnClickListener(new jx6(ij7Var, b4));
                    break;
                } else {
                    ij7Var.setBackground(null);
                    ij7Var.setOnClickListener(null);
                    break;
                }
            case 23:
                ((pq7) obj5).getNotificationCenter().k(j38.O2, (k8c) obj4, (j8c) obj3);
                break;
            case 24:
                a();
                break;
            case 25:
                ef[] efVarArr = (ef[]) obj5;
                boolean[] zArr = (boolean[]) obj4;
                e eVar3 = (e) obj3;
                ef efVar3 = efVarArr[0];
                if (efVar3 != null) {
                    efVar3.setOnCancelListener(new cr1(zArr, b3));
                    eVar3.showDialog(efVarArr[0]);
                    break;
                }
                break;
            case 26:
                b();
                break;
            case 27:
                c();
                break;
            case 28:
                pq7 pq7Var = (pq7) obj5;
                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                pq7Var.o4(updates.users, false);
                pq7Var.h4(updates.chats, false);
                ((Runnable) obj3).run();
                break;
            default:
                ((pq7) obj5).getConnectionsManager().sendRequest((TLMethod_channels_editAdmin) obj4, (un7) obj3);
                break;
        }
    }

    public /* synthetic */ yt6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
