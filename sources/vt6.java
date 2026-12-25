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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vt6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        cq7 cq7Var = (cq7) this.b;
        long[] jArr = (long[]) this.c;
        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.d;
        int i = (int) jArr[1];
        cq7Var.getSendMessagesHelper().c0(i);
        cq7Var.getSendMessagesHelper().h0(i, false);
        v28 notificationCenter = cq7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(v28.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        cq7Var.getNotificationCenter().k(v28.K, Integer.valueOf(i), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        cq7 cq7Var = (cq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        jv6 jv6Var = cq7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof TL_account.RequirementToContact) {
                    TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList2.get(i);
                    if (!lvc.d((TL_account.RequirementToContact) jv6Var.f(longValue), requirementToContact)) {
                        if (requirementToContact == null || (requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                            jv6Var.l(longValue);
                        } else {
                            jv6Var.k(longValue, requirementToContact);
                        }
                        z = true;
                    }
                    TLRPC.UserFull c2 = cq7Var.c2(longValue);
                    if (c2 == null) {
                        qs7 messagesStorage = cq7Var.getMessagesStorage();
                        messagesStorage.a.b(new dp6((Object) messagesStorage, longValue, (Object) requirementToContact, (byte) 10));
                    } else if (lvc.a(c2, requirementToContact)) {
                        cq7Var.getMessagesStorage().p2(c2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            cq7Var.getNotificationCenter().k(v28.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        cq7 cq7Var = (cq7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        jv6 jv6Var = cq7Var.W;
        ArrayList arrayList = cq7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            jv6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (dialog == null) {
                    boolean z2 = e41.a;
                    cq7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = e41.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            cq7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = cq7Var.m0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        cq7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = cq7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) jv6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (cq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        cq7Var.getNotificationCenter().k(v28.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            ip7[] ip7VarArr = cq7Var.Q;
                            if (i5 >= ip7VarArr.length) {
                                break;
                            }
                            ip7 ip7Var = ip7VarArr[i5];
                            if (ip7Var != null && (ip7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = cq7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            cq7Var.n5(null);
            cq7Var.getNotificationCenter().k(v28.r, new Object[0]);
        }
        cq7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            cq7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0989  */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v10, types: [int] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        byte b;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b2;
        int i11;
        int i12;
        int i13;
        int i14;
        c33 c33Var;
        Object obj;
        boolean z;
        ArrayList arrayList;
        String str;
        byte b3 = this.a;
        byte b4 = 4;
        Object obj2 = null;
        byte b5 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b3) {
            case 0:
                fu6 fu6Var = (fu6) obj5;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                TLObject tLObject = (TLObject) obj3;
                byte b6 = fu6Var.l0;
                bv6 bv6Var = fu6Var.y0;
                fu6Var.y(false);
                fu6Var.j0 = false;
                if (tL_error == null) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    fu6Var.t();
                    fu6Var.s();
                    i4 = ((e) bv6Var).currentAccount;
                    yuc.h(i4).v(user);
                    i5 = ((e) bv6Var).currentAccount;
                    yuc.h(i5).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(user);
                    i6 = ((e) bv6Var).currentAccount;
                    qs7.a0(i6).q1(arrayList2, null, true, true);
                    i7 = ((e) bv6Var).currentAccount;
                    cq7.w1(i7).o4(user, false, false);
                    i8 = ((e) bv6Var).currentAccount;
                    v28.f(i8).k(49, new Object[0]);
                    bv6Var.getMessagesController().B4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b6 == 3) {
                        cn.U();
                    }
                    fu6Var.o(new rt6(fu6Var, (byte) 5));
                    break;
                } else {
                    fu6Var.k0 = tL_error.text;
                    fu6Var.j0 = false;
                    bv6Var.b2(false, true);
                    if ((b6 == 3 && ((i3 = fu6Var.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b6 == 2 && ((i2 = fu6Var.m0) == 4 || i2 == 3)) || (b6 == 4 && ((i = fu6Var.m0) == 2 || i == 17 || i == 16)))) {
                        fu6Var.r();
                    }
                    if (b6 == 15) {
                        v28.e().a(fu6Var, v28.p4);
                    } else if (b6 != 2) {
                        b = 3;
                        if (b6 == 3) {
                            cn.B3(true);
                            v28.e().a(fu6Var, v28.q4);
                        }
                        fu6Var.i0 = true;
                        if (b6 == b) {
                            if (tL_error.text.contains("PHONE_NUMBER_INVALID")) {
                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131748821, "InvalidPhoneNumber"));
                            } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                                fu6Var.x();
                                break;
                            } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                fu6Var.c(true);
                                bv6Var.a2(0, true, null, true);
                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                            } else {
                                bv6Var.P1(uo6.M0(2131745632, null), uo6.M0(2131751028, "ErrorOccurred") + "\n" + tL_error.text);
                            }
                            int i15 = 0;
                            while (true) {
                                po2 po2Var = fu6Var.f;
                                cp2[] cp2VarArr = po2Var.f;
                                if (i15 >= cp2VarArr.length) {
                                    po2Var.e = false;
                                    cp2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    cp2VarArr[i15].setText("");
                                    i15++;
                                }
                            }
                        }
                    } else {
                        cn.C3(true);
                        v28.e().a(fu6Var, v28.p4);
                    }
                    b = 3;
                    fu6Var.i0 = true;
                    if (b6 == b) {
                    }
                }
                break;
            case 1:
                fu6 fu6Var2 = (fu6) obj5;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj4;
                TLMethod_account_confirmPhone tLMethod_account_confirmPhone = (TLMethod_account_confirmPhone) obj3;
                byte b7 = fu6Var2.l0;
                bv6 bv6Var2 = fu6Var2.y0;
                fu6Var2.y(false);
                fu6Var2.j0 = false;
                if (tL_error2 == null) {
                    Activity parentActivity = bv6Var2.getParentActivity();
                    if (parentActivity != null) {
                        fu6Var2.o(new ht6(fu6Var2, parentActivity, b4));
                        break;
                    }
                } else {
                    fu6Var2.k0 = tL_error2.text;
                    if ((b7 == 3 && ((i12 = fu6Var2.m0) == 4 || i12 == 2 || i12 == 17 || i12 == 16)) || ((b7 == 2 && ((i10 = fu6Var2.m0) == 4 || i10 == 3)) || (b7 == 4 && ((i9 = fu6Var2.m0) == 2 || i9 == 17 || i9 == 16)))) {
                        fu6Var2.r();
                    }
                    if (b7 == 15) {
                        v28.e().a(fu6Var2, v28.p4);
                    } else if (b7 != 2) {
                        b2 = 3;
                        if (b7 == 3) {
                            cn.B3(true);
                            v28.e().a(fu6Var2, v28.q4);
                        }
                        fu6Var2.i0 = true;
                        if (b7 != b2) {
                            i11 = ((e) bv6Var2).currentAccount;
                            el.c0(i11, tL_error2, bv6Var2, tLMethod_account_confirmPhone, new Object[0]);
                        }
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            fu6Var2.x();
                            break;
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            fu6Var2.c(true);
                            bv6Var2.a2(0, true, null, true);
                            break;
                        }
                    } else {
                        cn.C3(true);
                        v28.e().a(fu6Var2, v28.p4);
                    }
                    b2 = 3;
                    fu6Var2.i0 = true;
                    if (b7 != b2) {
                    }
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    fu6Var2.x();
                }
                break;
            case 2:
                fu6 fu6Var3 = (fu6) obj5;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj4;
                TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = (TLMethod_account_confirmSimBind) obj3;
                fu6Var3.y(false);
                fu6Var3.j0 = false;
                bv6 bv6Var3 = fu6Var3.y0;
                if (tL_error3 == null) {
                    fu6Var3.o(new qr6(bv6Var3, (byte) 3));
                    break;
                } else if (bv6Var3.getParentActivity() != null) {
                    fu6Var3.k0 = tL_error3.text;
                    if (fu6Var3.l0 == 2) {
                        cn.C3(true);
                        v28.e().a(fu6Var3, v28.p4);
                    }
                    fu6Var3.i0 = true;
                    if (!tL_error3.text.contains("PHONE_CODE_EMPTY") && !tL_error3.text.contains("PHONE_CODE_INVALID")) {
                        if (!tL_error3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(tL_error3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(tL_error3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var3.getParentActivity());
                                String M0 = uo6.M0(2131744862, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = uo6.M0(2131744858, null);
                                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                                bv6Var3.showDialog(efVar, new bu6(fu6Var3, b5));
                                break;
                            } else {
                                i13 = ((e) bv6Var3).currentAccount;
                                el.c0(i13, tL_error3, bv6Var3, tLMethod_account_confirmSimBind, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bv6Var3.getParentActivity());
                            String M02 = uo6.M0(2131744874, null);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = M02;
                            efVar2.X = uo6.M0(2131744875, null);
                            alertDialog$Builder2.j(uo6.M0(2131747396, null), null);
                            bv6Var3.showDialog(efVar2, new bu6(fu6Var3, (byte) 0));
                            break;
                        }
                    } else {
                        fu6Var3.x();
                        break;
                    }
                }
                break;
            case 3:
                fu6 fu6Var4 = (fu6) obj5;
                Bundle bundle = (Bundle) obj4;
                fu6Var4.u0 = bundle;
                TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) ((TLObject) obj3);
                fu6Var4.v0 = tL_auth_sentCode;
                TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                    fu6Var4.m0 = 17;
                } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                    fu6Var4.m0 = 16;
                }
                fu6Var4.y0.F1(bundle, tL_auth_sentCode, true);
                break;
            case 4:
                ku6 ku6Var = (ku6) obj5;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj4;
                d81 d81Var = ku6Var.b;
                bv6 bv6Var4 = ku6Var.w;
                ku6Var.s = -1;
                if (tLObject2 instanceof TLRPC.auth_SentCode) {
                    ku6Var.f = false;
                    d81Var.setLoading(false);
                    dx5 parentLayout = bv6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) bs1.n(1, fragmentStack);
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
                    bv6Var4.F1(ku6Var.d, (TLRPC.auth_SentCode) tLObject2, true);
                    break;
                } else if (tL_error4 != null) {
                    String str2 = tL_error4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = tL_error4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            ku6Var.e = tL_error4.text;
                            ku6Var.f = false;
                            d81Var.setLoading(false);
                            new b61(bv6Var4.d0, null).H(R.raw.error, uo6.a0(null, null, 2131743327, tL_error4.text));
                            break;
                        } else {
                            bv6Var4.a2(0, true, null, true);
                            bv6Var4.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        cn.h3(new gu6(ku6Var, (byte) 0), Integer.parseInt(tL_error4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 5:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj4;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj3;
                bv6 bv6Var5 = ((ku6) obj5).w;
                bv6Var5.e = true;
                bv6 bv6Var6 = (bv6) LaunchActivity.N();
                if (bv6Var6 == null) {
                    i14 = ((e) bv6Var5).currentAccount;
                    bv6Var6 = new bv6(i14);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(bv6Var6);
                    }
                }
                bv6Var6.W1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                break;
            case 6:
                av6 av6Var = (av6) obj5;
                TLObject tLObject3 = (TLObject) obj3;
                HashMap hashMap = (HashMap) obj4;
                yu6 yu6Var = av6Var.a;
                if (tLObject3 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject3;
                    if (yu6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList4 = av6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 >= arrayList4.size()) {
                                    c33Var = null;
                                } else if (arrayList4.get(i17) == null || !((c33) arrayList4.get(i17)).a.equals(upperCase)) {
                                    i17++;
                                } else {
                                    c33Var = (c33) arrayList4.get(i17);
                                }
                            }
                            if (c33Var != null) {
                                yu6Var.setText(c33Var.c);
                                av6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                nx6 nx6Var = (nx6) obj5;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj3;
                if (((TLRPC.TL_error) obj4) != null) {
                    nx6Var.getClass();
                    break;
                } else {
                    nx6 nx6Var2 = nx6Var.w0.a;
                    int i18 = 0;
                    while (true) {
                        ArrayList arrayList5 = nx6Var2.n0;
                        if (i18 >= arrayList5.size()) {
                            break;
                        } else if (((TLRPC.TL_chatInviteExported) arrayList5.get(i18)).link.equals(tL_chatInviteExported.link)) {
                            fx6 s0 = nx6Var2.s0();
                            arrayList5.remove(i18);
                            nx6Var2.v0(s0);
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
            case 8:
                i57 i57Var = (i57) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj3;
                i57Var.U.put(str4, tL_messages_stickerSet);
                i57Var.V.k(tL_messages_stickerSet.set.id, str4);
                i57Var.getNotificationCenter().k(64, str4);
                break;
            case 9:
                ((i57) obj5).s2((TLRPC.Message) obj4, (String) obj3);
                break;
            case 10:
                boolean z2 = false;
                i57 i57Var2 = (i57) obj5;
                ArrayList arrayList6 = (ArrayList) obj4;
                d37 d37Var = (d37) obj3;
                int i19 = 0;
                while (i19 < arrayList6.size()) {
                    qh7 qh7Var = (qh7) arrayList6.get(i19);
                    TLRPC.TL_message e0 = i57Var2.getMessagesStorage().e0(qh7Var.i1(), qh7.E0(qh7Var.k));
                    TLRPC.Message message = qh7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    qh7Var.u6(z2);
                    i19++;
                    z2 = false;
                }
                d37Var.run();
                break;
            case 11:
                i57 i57Var3 = (i57) obj5;
                ArrayList arrayList7 = (ArrayList) obj4;
                ps7 ps7Var = (ps7) obj3;
                HashMap hashMap2 = i57Var3.D1;
                jv6 jv6Var = i57Var3.E1;
                jv6 jv6Var2 = i57Var3.C1;
                if (arrayList7 != null) {
                    int i20 = 0;
                    while (i20 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i20)).intValue();
                        long j = intValue;
                        ps7 ps7Var2 = (ps7) jv6Var.f(j);
                        if (ps7Var2 != null) {
                            hashMap2.remove(ps7Var2);
                            ArrayList arrayList8 = (ArrayList) jv6Var2.f(ps7Var2.a);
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
                                    jv6Var2.l(ps7Var2.a);
                                }
                            }
                            jv6Var.l(j);
                            i57Var3.getNotificationCenter().k(72, obj, ps7Var2);
                        } else {
                            obj = obj2;
                        }
                        i20++;
                        obj2 = obj;
                    }
                    break;
                } else if (ps7Var != null) {
                    hashMap2.remove(ps7Var);
                    jv6Var2.l(ps7Var.a);
                    i57Var3.getNotificationCenter().k(72, null, ps7Var);
                    break;
                }
                break;
            case 12:
                i57 i57Var4 = (i57) obj5;
                TLObject tLObject4 = (TLObject) obj3;
                TLRPC.Document document = (TLRPC.Document) obj4;
                if (tLObject4 != null) {
                    boolean z3 = tLObject4 instanceof TL_account.TL_savedRingtoneConverted;
                    i3a i3aVar = i57Var4.D0;
                    if (z3) {
                        i3aVar.a(((TL_account.TL_savedRingtoneConverted) tLObject4).document);
                        break;
                    } else {
                        i3aVar.a(document);
                        break;
                    }
                }
                break;
            case 13:
                i57 i57Var5 = (i57) obj5;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj4;
                String str5 = (String) obj3;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = i57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = i57Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        i57Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        int i22 = 0;
                        while (i22 < size2) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i22);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                for (?? r12 = r3; r12 < size3; r12++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, tL_emojiKeyword.emoticons.get(r12));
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
                        i57Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = i57Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    cn.g3(new x27(i57Var5, str5, b4));
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 14:
                qc7 qc7Var = (qc7) obj3;
                lf3 lf3Var = ((x67) obj5).c;
                zp9 g = ((v06) obj4).g();
                fr frVar = lf3Var.d;
                yd4 yd4Var = lf3Var.h;
                yd4Var.getClass();
                frVar.b = x06.q(g);
                if (!g.isEmpty()) {
                    frVar.e = (qc7) g.get(0);
                    qc7Var.getClass();
                    frVar.f = qc7Var;
                }
                if (((qc7) frVar.d) == null) {
                    frVar.d = fr.e(yd4Var, (x06) frVar.b, (qc7) frVar.e, (ibc) frVar.a);
                }
                frVar.s(yd4Var.y0());
                break;
            case 15:
                ta7 ta7Var = (ta7) obj5;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                ld4 ld4Var = ta7Var.u;
                if (ld4Var != null) {
                    ta7Var.t.p0(ld4Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    ta7Var.h.n0();
                    ta7Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 16:
                qa7 qa7Var = (qa7) obj5;
                s97 s97Var = (s97) obj4;
                KeyEvent keyEvent = (KeyEvent) obj3;
                ta7 ta7Var2 = qa7Var.b;
                if (ta7Var2.h(s97Var)) {
                    ta7Var2.a(keyEvent, false, false);
                } else {
                    lb7 lb7Var = ta7Var2.h;
                    mb7 mb7Var = s97Var.a;
                    mb7Var.getClass();
                    lb7Var.getClass();
                    lb7Var.g0(1, new xa7(lb7Var, (byte) 9), mb7Var, true);
                }
                qa7Var.a = null;
                break;
            case 17:
                ta7 ta7Var3 = (ta7) obj5;
                t97 t97Var = (t97) obj3;
                if (!ta7Var3.i()) {
                    ta7Var3.t();
                    wgf.b(ta7Var3.t, t97Var);
                    break;
                }
                break;
            case 18:
                Pair pair = (Pair) obj4;
                ((ad7) obj5).b.i.m(((Integer) pair.first).intValue(), (qc7) pair.second, (f6g) obj3);
                break;
            case 19:
                Pair pair2 = (Pair) obj4;
                ((ad7) obj5).b.i.a(((Integer) pair2.first).intValue(), (qc7) pair2.second, (Exception) obj3);
                break;
            case 20:
                ne7 ne7Var = (ne7) obj5;
                String str6 = (String) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                ne7Var.I0 = 0;
                if (str6.equals(ne7Var.H0) && (tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                    ArrayList arrayList9 = ne7Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    ne7Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList10 = ne7Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!ne7Var.s0 && (arrayList = ne7Var.E0) != null && !arrayList.isEmpty()) {
                        ne7Var.H();
                        ne7Var.Z.a(ne7Var.K() > 0);
                        ne7Var.s0 = true;
                    }
                    if (size5 != size6) {
                        ne7Var.f();
                        break;
                    }
                }
                break;
            case 21:
                ne7 ne7Var2 = (ne7) obj5;
                ne7Var2.t0 = null;
                ne7Var2.W((jv6) obj3, (ArrayList) obj4, true);
                break;
            case 22:
                ui7 ui7Var = (ui7) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                z6c z6cVar = ui7Var.c;
                TextView textView = ui7Var.f;
                TextView textView2 = ui7Var.e;
                if (tL_error5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        textView2.setText(uo6.M0(2131746757, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error5.text)) {
                        ui7Var.I = true;
                        textView2.setText(uo6.M0(2131746761, null));
                        textView.setText(uo6.M0(2131746759, null));
                    } else {
                        textView2.setText(uo6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new b61(n41.a(ui7Var.getContext()), z6cVar).g0(tL_error5, false);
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
                        str = (i25 == i23 && i24 == i26) ? uo6.a0(null, null, 2131746758, uo6.D0().o0().format(new Date(j2))) : (i25 + 1 == i23 && i24 == i26) ? uo6.a0(null, null, 2131746756, uo6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? uo6.a0(null, null, 2131746760, uo6.D0().p0().format(new Date(j2)), uo6.D0().o0().format(new Date(j2))) : uo6.a0(null, null, 2131746760, uo6.D0().B0().format(new Date(j2)), uo6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = ui7Var.d.animate().alpha(1.0f);
                k93 k93Var = k93.h;
                k09.u(alpha, k93Var, 320L);
                ui7Var.h.animate().alpha(0.0f).setInterpolator(k93Var).setDuration(320L).start();
                if (ui7Var.I) {
                    int i27 = d7c.c6;
                    k3a W = d7c.W(d7c.u0(i27, z6cVar), 6, 0);
                    b8c M = f8c.M(i27);
                    ui7Var.setBackground(W);
                    f8c.j(ui7Var, W, null, M, z6cVar);
                    ui7Var.setOnClickListener(new tw6(ui7Var, (byte) 3));
                    break;
                } else {
                    ui7Var.setBackground(null);
                    ui7Var.setOnClickListener(null);
                    break;
                }
            case 23:
                ((cq7) obj5).getNotificationCenter().k(v28.O2, (c7c) obj4, (b7c) obj3);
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
                    efVar3.setOnCancelListener(new ar1(zArr, b4));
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
                cq7 cq7Var = (cq7) obj5;
                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                cq7Var.p4(updates.users, false);
                cq7Var.i4(updates.chats, false);
                ((Runnable) obj3).run();
                break;
            default:
                ((cq7) obj5).getConnectionsManager().sendRequest((TLMethod_channels_editAdmin) obj4, (fn7) obj3);
                break;
        }
    }

    public /* synthetic */ vt6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }
}
