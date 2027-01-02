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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yh6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        rd7 rd7Var = (rd7) this.b;
        long[] jArr = (long[]) this.c;
        z4d z4dVar = (z4d) this.d;
        int i = (int) jArr[1];
        rd7Var.getSendMessagesHelper().c0(i);
        rd7Var.getSendMessagesHelper().h0(i, false);
        jq7 notificationCenter = rd7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(z4dVar.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(jq7.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        rd7Var.getNotificationCenter().k(jq7.K, Integer.valueOf(i), Integer.valueOf(z4dVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        rd7 rd7Var = (rd7) this.b;
        TLObject tLObject = (TLObject) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        xj6 xj6Var = rd7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof jrc) {
                    jrc jrcVar = (jrc) arrayList2.get(i);
                    if (!hif.d((jrc) xj6Var.f(longValue), jrcVar)) {
                        if (jrcVar == null || (jrcVar instanceof krc)) {
                            xj6Var.l(longValue);
                        } else {
                            xj6Var.k(longValue, jrcVar);
                        }
                        z = true;
                    }
                    x8d c2 = rd7Var.c2(longValue);
                    if (c2 == null) {
                        hg7 messagesStorage = rd7Var.getMessagesStorage();
                        messagesStorage.a.b(new vd6((Object) messagesStorage, longValue, (Object) jrcVar, (byte) 12));
                    } else if (hif.a(c2, jrcVar)) {
                        rd7Var.getMessagesStorage().r2(c2, true);
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            rd7Var.getNotificationCenter().k(jq7.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        rd7 rd7Var = (rd7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        xj6 xj6Var = rd7Var.W;
        ArrayList arrayList = rd7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                krb krbVar = (krb) xj6Var.f(keyAt);
                if (krbVar == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((krb) arrayList.get(i2)).id == keyAt) {
                            xj6Var.k(keyAt, (krb) arrayList.get(i2));
                            krbVar = (krb) arrayList.get(i2);
                            break;
                        }
                        i2++;
                    }
                }
                if (krbVar == null) {
                    boolean z2 = i21.a;
                    rd7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = krbVar.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    krbVar.unread_count = valueAt;
                    boolean z3 = i21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            rd7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = rd7Var.m0();
                            }
                        }
                    } else if (!krbVar.unread_mark && valueAt != 0) {
                        rd7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = rd7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                krb krbVar2 = (krb) xj6Var.f(longSparseIntArray2.keyAt(i4));
                if (krbVar2 != null) {
                    krbVar2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (rd7Var.s0.contains(Long.valueOf(krbVar2.id))) {
                        rd7Var.getNotificationCenter().k(jq7.g1, Long.valueOf(krbVar2.id), 0L, Integer.valueOf(krbVar2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            xc7[] xc7VarArr = rd7Var.Q;
                            if (i5 >= xc7VarArr.length) {
                                break;
                            }
                            xc7 xc7Var = xc7VarArr[i5];
                            if (xc7Var != null && (xc7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = rd7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            rd7Var.m5(null);
            rd7Var.getNotificationCenter().k(jq7.r, new Object[0]);
        }
        rd7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            rd7Var.getNotificationsController().O(longSparseIntArray);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0974  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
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
        ox2 ox2Var;
        Object obj;
        boolean z;
        ArrayList arrayList;
        String str;
        byte b3 = this.a;
        byte b4 = 6;
        byte b5 = 4;
        Object obj2 = null;
        byte b6 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b3) {
            case 0:
                bi6 bi6Var = (bi6) obj5;
                TLRPC.FileLocation fileLocation = ((qnc) obj4).location;
                bi6Var.S = fileLocation;
                bi6Var.T = ((qnc) obj3).location;
                bi6Var.e.m(vo5.e(fileLocation), "50_50", bi6Var.f, null);
                break;
            case 1:
                ui6 ui6Var = (ui6) obj5;
                bvb bvbVar = (bvb) obj4;
                TLObject tLObject = (TLObject) obj3;
                byte b7 = ui6Var.l0;
                pj6 pj6Var = ui6Var.y0;
                ui6Var.y(false);
                ui6Var.j0 = false;
                if (bvbVar == null) {
                    w8d w8dVar = (w8d) tLObject;
                    ui6Var.t();
                    ui6Var.s();
                    i4 = ((e) pj6Var).currentAccount;
                    yhf.h(i4).v(w8dVar);
                    i5 = ((e) pj6Var).currentAccount;
                    yhf.h(i5).u(true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(w8dVar);
                    i6 = ((e) pj6Var).currentAccount;
                    hg7.c0(i6).s1(arrayList2, null, true, true);
                    i7 = ((e) pj6Var).currentAccount;
                    rd7.w1(i7).n4(w8dVar, false, false);
                    i8 = ((e) pj6Var).currentAccount;
                    jq7.f(i8).k(49, new Object[0]);
                    pj6Var.getMessagesController().A4(0L, "VALIDATE_PHONE_NUMBER");
                    if (b7 == 3) {
                        pm.U();
                    }
                    ui6Var.o(new hi6(ui6Var, b4));
                    break;
                } else {
                    ui6Var.k0 = bvbVar.text;
                    ui6Var.j0 = false;
                    pj6Var.b2(false, true);
                    if ((b7 == 3 && ((i3 = ui6Var.m0) == 4 || i3 == 2 || i3 == 17 || i3 == 16)) || ((b7 == 2 && ((i2 = ui6Var.m0) == 4 || i2 == 3)) || (b7 == 4 && ((i = ui6Var.m0) == 2 || i == 17 || i == 16)))) {
                        ui6Var.r();
                    }
                    if (b7 == 15) {
                        jq7.e().a(ui6Var, jq7.p4);
                    } else if (b7 != 2) {
                        b = 3;
                        if (b7 == 3) {
                            pm.C3(true);
                            jq7.e().a(ui6Var, jq7.q4);
                        }
                        ui6Var.i0 = true;
                        if (b7 == b) {
                            if (bvbVar.text.contains("PHONE_NUMBER_INVALID")) {
                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131748821, "InvalidPhoneNumber"));
                            } else if (bvbVar.text.contains("PHONE_CODE_EMPTY") || bvbVar.text.contains("PHONE_CODE_INVALID")) {
                                ui6Var.x();
                                break;
                            } else if (bvbVar.text.contains("PHONE_CODE_EXPIRED")) {
                                ui6Var.c(true);
                                pj6Var.a2(0, true, null, true);
                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751944, "CodeExpired"));
                            } else if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131750605, "FloodWait"));
                            } else {
                                pj6Var.P1(md6.M0(2131745599, null), md6.M0(2131751028, "ErrorOccurred") + "\n" + bvbVar.text);
                            }
                            int i15 = 0;
                            while (true) {
                                mj2 mj2Var = ui6Var.f;
                                zj2[] zj2VarArr = mj2Var.f;
                                if (i15 >= zj2VarArr.length) {
                                    mj2Var.e = false;
                                    zj2VarArr[0].requestFocus();
                                    break;
                                } else {
                                    zj2VarArr[i15].setText("");
                                    i15++;
                                }
                            }
                        }
                    } else {
                        pm.D3(true);
                        jq7.e().a(ui6Var, jq7.p4);
                    }
                    b = 3;
                    ui6Var.i0 = true;
                    if (b7 == b) {
                    }
                }
                break;
            case 2:
                ui6 ui6Var2 = (ui6) obj5;
                bvb bvbVar2 = (bvb) obj4;
                zvd zvdVar = (zvd) obj3;
                byte b8 = ui6Var2.l0;
                pj6 pj6Var2 = ui6Var2.y0;
                ui6Var2.y(false);
                ui6Var2.j0 = false;
                if (bvbVar2 == null) {
                    Activity parentActivity = pj6Var2.getParentActivity();
                    if (parentActivity != null) {
                        ui6Var2.o(new hh6(ui6Var2, parentActivity, b4));
                        break;
                    }
                } else {
                    ui6Var2.k0 = bvbVar2.text;
                    if ((b8 == 3 && ((i12 = ui6Var2.m0) == 4 || i12 == 2 || i12 == 17 || i12 == 16)) || ((b8 == 2 && ((i10 = ui6Var2.m0) == 4 || i10 == 3)) || (b8 == 4 && ((i9 = ui6Var2.m0) == 2 || i9 == 17 || i9 == 16)))) {
                        ui6Var2.r();
                    }
                    if (b8 == 15) {
                        jq7.e().a(ui6Var2, jq7.p4);
                    } else if (b8 != 2) {
                        b2 = 3;
                        if (b8 == 3) {
                            pm.C3(true);
                            jq7.e().a(ui6Var2, jq7.q4);
                        }
                        ui6Var2.i0 = true;
                        if (b8 != b2) {
                            i11 = ((e) pj6Var2).currentAccount;
                            sk.c0(i11, bvbVar2, pj6Var2, zvdVar, new Object[0]);
                        }
                        if (!bvbVar2.text.contains("PHONE_CODE_EMPTY") || bvbVar2.text.contains("PHONE_CODE_INVALID")) {
                            ui6Var2.x();
                            break;
                        } else if (bvbVar2.text.contains("PHONE_CODE_EXPIRED")) {
                            ui6Var2.c(true);
                            pj6Var2.a2(0, true, null, true);
                            break;
                        }
                    } else {
                        pm.D3(true);
                        jq7.e().a(ui6Var2, jq7.p4);
                    }
                    b2 = 3;
                    ui6Var2.i0 = true;
                    if (b8 != b2) {
                    }
                    if (!bvbVar2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    ui6Var2.x();
                }
                break;
            case 3:
                ui6 ui6Var3 = (ui6) obj5;
                bvb bvbVar3 = (bvb) obj4;
                awd awdVar = (awd) obj3;
                ui6Var3.y(false);
                ui6Var3.j0 = false;
                pj6 pj6Var3 = ui6Var3.y0;
                if (bvbVar3 == null) {
                    ui6Var3.o(new eg6(pj6Var3, (byte) 3));
                    break;
                } else if (pj6Var3.getParentActivity() != null) {
                    ui6Var3.k0 = bvbVar3.text;
                    if (ui6Var3.l0 == 2) {
                        pm.D3(true);
                        jq7.e().a(ui6Var3, jq7.p4);
                    }
                    ui6Var3.i0 = true;
                    if (!bvbVar3.text.contains("PHONE_CODE_EMPTY") && !bvbVar3.text.contains("PHONE_CODE_INVALID")) {
                        if (!bvbVar3.text.contains("PHONE_CODE_EXPIRED") && !"SIM_BIND_STATUS_INVALID".equals(bvbVar3.text)) {
                            if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(bvbVar3.text)) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pj6Var3.getParentActivity());
                                String M0 = md6.M0(2131744829, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = md6.M0(2131744825, null);
                                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                                pj6Var3.showDialog(bfVar, new qi6(ui6Var3, b6));
                                break;
                            } else {
                                i13 = ((e) pj6Var3).currentAccount;
                                sk.c0(i13, bvbVar3, pj6Var3, awdVar, new Object[0]);
                                break;
                            }
                        } else {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pj6Var3.getParentActivity());
                            String M02 = md6.M0(2131744841, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = md6.M0(2131744842, null);
                            alertDialog$Builder2.j(md6.M0(2131747363, null), null);
                            pj6Var3.showDialog(bfVar2, new qi6(ui6Var3, (byte) 0));
                            break;
                        }
                    } else {
                        ui6Var3.x();
                        break;
                    }
                }
                break;
            case 4:
                ui6 ui6Var4 = (ui6) obj5;
                Bundle bundle = (Bundle) obj4;
                ui6Var4.u0 = bundle;
                dhd dhdVar = (dhd) ((TLObject) obj3);
                ui6Var4.v0 = dhdVar;
                rgd rgdVar = dhdVar.type;
                if (rgdVar instanceof bhd) {
                    ui6Var4.m0 = 17;
                } else if (rgdVar instanceof chd) {
                    ui6Var4.m0 = 16;
                }
                ui6Var4.y0.F1(bundle, dhdVar, true);
                break;
            case 5:
                zi6 zi6Var = (zi6) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                bvb bvbVar4 = (bvb) obj3;
                e61 e61Var = zi6Var.b;
                pj6 pj6Var4 = zi6Var.w;
                zi6Var.s = -1;
                if (tLObject2 instanceof qgd) {
                    zi6Var.f = false;
                    e61Var.setLoading(false);
                    hm5 parentLayout = pj6Var4.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        e eVar = fragmentStack.isEmpty() ? null : (e) op1.n(1, fragmentStack);
                        ArrayList arrayList3 = new ArrayList(fragmentStack);
                        int size = arrayList3.size();
                        int i16 = 0;
                        while (i16 < size) {
                            Object obj6 = arrayList3.get(i16);
                            i16++;
                            e eVar2 = (e) obj6;
                            if ((eVar2 instanceof m) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof m) {
                            ((ActionBarLayout) parentLayout).k(true, false);
                        }
                    }
                    pj6Var4.F1(zi6Var.d, (qgd) tLObject2, true);
                    break;
                } else if (bvbVar4 != null) {
                    String str2 = bvbVar4.text;
                    if (str2 == null || !str2.startsWith("FLOOD_WAIT_")) {
                        String str3 = bvbVar4.text;
                        if (str3 == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                            zi6Var.e = bvbVar4.text;
                            zi6Var.f = false;
                            e61Var.setLoading(false);
                            new d41(pj6Var4.d0, null).H(R.raw.error, md6.a0(null, null, 2131743229, bvbVar4.text));
                            break;
                        } else {
                            pj6Var4.a2(0, true, null, true);
                            pj6Var4.P1(md6.M0(2131745599, null), md6.M0(2131751944, null));
                            break;
                        }
                    } else {
                        pm.i3(new vi6(zi6Var, (byte) 0), Integer.parseInt(bvbVar4.text.substring(11)) * 1000);
                        break;
                    }
                }
                break;
            case 6:
                s5c s5cVar = (s5c) obj4;
                d7d d7dVar = (d7d) obj3;
                pj6 pj6Var5 = ((zi6) obj5).w;
                pj6Var5.e = true;
                pj6 pj6Var6 = (pj6) LaunchActivity.N();
                if (pj6Var6 == null) {
                    i14 = ((e) pj6Var5).currentAccount;
                    pj6Var6 = new pj6(i14);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(pj6Var6);
                    }
                }
                pj6Var6.W1(s5cVar.phone_number, d7dVar.sent_code);
                break;
            case 7:
                oj6 oj6Var = (oj6) obj5;
                TLObject tLObject3 = (TLObject) obj4;
                HashMap hashMap = (HashMap) obj3;
                mj6 mj6Var = oj6Var.a;
                if (tLObject3 != null) {
                    whc whcVar = (whc) tLObject3;
                    if (mj6Var.length() == 0) {
                        String upperCase = whcVar.country.toUpperCase();
                        ArrayList arrayList4 = oj6Var.K;
                        if (((String) hashMap.get(upperCase)) != null && arrayList4 != null) {
                            int i17 = 0;
                            while (true) {
                                if (i17 >= arrayList4.size()) {
                                    ox2Var = null;
                                } else if (arrayList4.get(i17) == null || !((ox2) arrayList4.get(i17)).a.equals(upperCase)) {
                                    i17++;
                                } else {
                                    ox2Var = (ox2) arrayList4.get(i17);
                                }
                            }
                            if (ox2Var != null) {
                                mj6Var.setText(ox2Var.c);
                                oj6Var.I = (byte) 0;
                                break;
                            }
                        }
                    }
                }
                break;
            case 8:
                ul6 ul6Var = (ul6) obj5;
                cvb cvbVar = (cvb) obj3;
                if (((bvb) obj4) != null) {
                    ul6Var.getClass();
                    break;
                } else {
                    ul6 ul6Var2 = (ul6) ul6Var.w0.a;
                    int i18 = 0;
                    while (true) {
                        ArrayList arrayList5 = ul6Var2.n0;
                        if (i18 >= arrayList5.size()) {
                            break;
                        } else if (((cvb) arrayList5.get(i18)).link.equals(cvbVar.link)) {
                            pl6 t0 = ul6Var2.t0();
                            arrayList5.remove(i18);
                            ul6Var2.v0(t0);
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
            case 9:
                boolean z2 = false;
                ut6 ut6Var = (ut6) obj5;
                ArrayList arrayList6 = (ArrayList) obj4;
                cs6 cs6Var = (cs6) obj3;
                int i19 = 0;
                while (i19 < arrayList6.size()) {
                    n57 n57Var = (n57) arrayList6.get(i19);
                    lgc g0 = ut6Var.getMessagesStorage().g0(n57Var.j1(), n57.E0(n57Var.k));
                    a9c a9cVar = n57Var.k;
                    a9cVar.translatedToLanguage = g0.translatedToLanguage;
                    a9cVar.translatedText = g0.translatedText;
                    n57Var.w6(z2);
                    i19++;
                    z2 = false;
                }
                cs6Var.run();
                break;
            case 10:
                ut6 ut6Var2 = (ut6) obj5;
                ArrayList arrayList7 = (ArrayList) obj4;
                gg7 gg7Var = (gg7) obj3;
                HashMap hashMap2 = ut6Var2.D1;
                xj6 xj6Var = ut6Var2.E1;
                xj6 xj6Var2 = ut6Var2.C1;
                if (arrayList7 != null) {
                    int i20 = 0;
                    while (i20 < arrayList7.size()) {
                        int intValue = ((Integer) arrayList7.get(i20)).intValue();
                        long j = intValue;
                        gg7 gg7Var2 = (gg7) xj6Var.f(j);
                        if (gg7Var2 != null) {
                            hashMap2.remove(gg7Var2);
                            ArrayList arrayList8 = (ArrayList) xj6Var2.f(gg7Var2.a);
                            obj = obj2;
                            if (arrayList8 != null) {
                                int i21 = 0;
                                while (i21 < arrayList8.size()) {
                                    a9c a9cVar2 = (a9c) arrayList8.get(i21);
                                    if (a9cVar2 == null || a9cVar2.id == intValue) {
                                        arrayList8.remove(i21);
                                        i21--;
                                    }
                                    i21++;
                                }
                                if (arrayList8.isEmpty()) {
                                    xj6Var2.l(gg7Var2.a);
                                }
                            }
                            xj6Var.l(j);
                            ut6Var2.getNotificationCenter().k(72, obj, gg7Var2);
                        } else {
                            obj = obj2;
                        }
                        i20++;
                        obj2 = obj;
                    }
                    break;
                } else if (gg7Var != null) {
                    hashMap2.remove(gg7Var);
                    xj6Var2.l(gg7Var.a);
                    ut6Var2.getNotificationCenter().k(72, null, gg7Var);
                    break;
                }
                break;
            case 11:
                ut6 ut6Var3 = (ut6) obj5;
                ttb ttbVar = (ttb) obj4;
                String str4 = (String) obj3;
                try {
                    if (!ttbVar.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = ut6Var3.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = ut6Var3.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        ut6Var3.getMessagesStorage().b.beginTransaction();
                        int size2 = ttbVar.keywords.size();
                        int i22 = 0;
                        while (i22 < size2) {
                            qtb qtbVar = ttbVar.keywords.get(i22);
                            if (qtbVar instanceof rtb) {
                                rtb rtbVar = (rtb) qtbVar;
                                String lowerCase = rtbVar.keyword.toLowerCase();
                                int size3 = rtbVar.emoticons.size();
                                for (?? r12 = r7; r12 < size3; r12++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, ttbVar.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, rtbVar.emoticons.get(r12));
                                    executeFast.step();
                                    r7 = r7;
                                }
                                z = r7;
                            } else {
                                z = r7;
                                if (qtbVar instanceof stb) {
                                    stb stbVar = (stb) qtbVar;
                                    String lowerCase2 = stbVar.keyword.toLowerCase();
                                    int size4 = stbVar.emoticons.size();
                                    for (?? r11 = z; r11 < size4; r11++) {
                                        executeFast2.requery();
                                        executeFast2.bindString(1, ttbVar.lang_code);
                                        executeFast2.bindString(2, lowerCase2);
                                        executeFast2.bindString(3, stbVar.emoticons.get(r11));
                                        executeFast2.step();
                                    }
                                }
                            }
                            i22++;
                            r7 = z;
                        }
                        ut6Var3.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = ut6Var3.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str4);
                    executeFast3.bindString(2, ttbVar.lang_code);
                    executeFast3.bindInteger(3, ttbVar.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    pm.h3(new mr6(ut6Var3, str4, b5));
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 12:
                ut6 ut6Var4 = (ut6) obj5;
                TLObject tLObject4 = (TLObject) obj4;
                dsb dsbVar = (dsb) obj3;
                if (tLObject4 != null) {
                    boolean z3 = tLObject4 instanceof efd;
                    im9 im9Var = ut6Var4.D0;
                    if (z3) {
                        im9Var.a(((efd) tLObject4).document);
                        break;
                    } else {
                        im9Var.a(dsbVar);
                        break;
                    }
                }
                break;
            case 13:
                ((ut6) obj5).s2((a9c) obj4, (String) obj3);
                break;
            case 14:
                ut6 ut6Var5 = (ut6) obj5;
                String str5 = (String) obj4;
                jpd jpdVar = (jpd) obj3;
                ut6Var5.U.put(str5, jpdVar);
                ut6Var5.V.k(jpdVar.set.id, str5);
                ut6Var5.getNotificationCenter().k(64, str5);
                break;
            case 15:
                c17 c17Var = (c17) obj3;
                p93 p93Var = ((kv6) obj5).c;
                da9 g = ((vp5) obj4).g();
                sq sqVar = p93Var.d;
                m64 m64Var = p93Var.h;
                m64Var.getClass();
                sqVar.b = xp5.q(g);
                if (!g.isEmpty()) {
                    sqVar.e = (c17) g.get(0);
                    c17Var.getClass();
                    sqVar.f = c17Var;
                }
                if (((c17) sqVar.d) == null) {
                    sqVar.d = sq.h(m64Var, (xp5) sqVar.b, (c17) sqVar.e, (aze) sqVar.a);
                }
                sqVar.v(m64Var.y0());
                break;
            case 16:
                gz6 gz6Var = (gz6) obj5;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                z54 z54Var = gz6Var.u;
                if (z54Var != null) {
                    gz6Var.t.p0(z54Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    gz6Var.h.n0();
                    gz6Var.g.T();
                }
                countDownLatch.countDown();
                break;
            case 17:
                dz6 dz6Var = (dz6) obj5;
                ey6 ey6Var = (ey6) obj4;
                KeyEvent keyEvent = (KeyEvent) obj3;
                gz6 gz6Var2 = dz6Var.b;
                if (gz6Var2.h(ey6Var)) {
                    gz6Var2.a(keyEvent, false, false);
                } else {
                    yz6 yz6Var = gz6Var2.h;
                    zz6 zz6Var = ey6Var.a;
                    zz6Var.getClass();
                    yz6Var.getClass();
                    yz6Var.g0(1, new kz6(yz6Var, (byte) 9), zz6Var, true);
                }
                dz6Var.a = null;
                break;
            case 18:
                gz6 gz6Var3 = (gz6) obj5;
                fy6 fy6Var = (fy6) obj3;
                if (!gz6Var3.i()) {
                    gz6Var3.t();
                    c4i.b(gz6Var3.t, fy6Var);
                    break;
                }
                break;
            case 19:
                Pair pair = (Pair) obj4;
                ((m17) obj5).b.i.H(((Integer) pair.first).intValue(), (c17) pair.second, (hjh) obj3);
                break;
            case 20:
                Pair pair2 = (Pair) obj4;
                ((m17) obj5).b.i.a(((Integer) pair2.first).intValue(), (c17) pair2.second, (Exception) obj3);
                break;
            case 21:
                u27 u27Var = (u27) obj5;
                String str6 = (String) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                u27Var.I0 = 0;
                if (str6.equals(u27Var.H0) && (tLObject5 instanceof rpd)) {
                    rpd rpdVar = (rpd) tLObject5;
                    ArrayList arrayList9 = u27Var.E0;
                    int size5 = arrayList9 != null ? arrayList9.size() : 0;
                    u27Var.F("sticker_search_".concat(str6), rpdVar.stickers);
                    ArrayList arrayList10 = u27Var.E0;
                    int size6 = arrayList10 != null ? arrayList10.size() : 0;
                    if (!u27Var.s0 && (arrayList = u27Var.E0) != null && !arrayList.isEmpty()) {
                        u27Var.H();
                        u27Var.Z.B(u27Var.K() > 0);
                        u27Var.s0 = true;
                    }
                    if (size5 != size6) {
                        u27Var.f();
                        break;
                    }
                }
                break;
            case 22:
                u27 u27Var2 = (u27) obj5;
                u27Var2.t0 = null;
                u27Var2.W((xj6) obj3, (ArrayList) obj4, true);
                break;
            case 23:
                m67 m67Var = (m67) obj5;
                bvb bvbVar5 = (bvb) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                ave aveVar = m67Var.c;
                TextView textView = m67Var.f;
                TextView textView2 = m67Var.e;
                if (bvbVar5 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(bvbVar5.text)) {
                        textView2.setText(md6.M0(2131746724, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(bvbVar5.text)) {
                        m67Var.I = true;
                        textView2.setText(md6.M0(2131746728, null));
                        textView.setText(md6.M0(2131746726, null));
                    } else {
                        textView2.setText(md6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new d41(r21.a(m67Var.getContext()), aveVar).f0(bvbVar5, false);
                    }
                } else if (tLObject6 instanceof mic) {
                    long j2 = ((mic) tLObject6).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i23 = calendar.get(6);
                        int i24 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i25 = calendar.get(6);
                        int i26 = calendar.get(1);
                        str = (i25 == i23 && i24 == i26) ? md6.a0(null, null, 2131746725, md6.D0().o0().format(new Date(j2))) : (i25 + 1 == i23 && i24 == i26) ? md6.a0(null, null, 2131746723, md6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? md6.a0(null, null, 2131746727, md6.D0().p0().format(new Date(j2)), md6.D0().o0().format(new Date(j2))) : md6.a0(null, null, 2131746727, md6.D0().B0().format(new Date(j2)), md6.D0().o0().format(new Date(j2)));
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = m67Var.d.animate().alpha(1.0f);
                q33 q33Var = q33.h;
                qm8.u(alpha, q33Var, 320L);
                m67Var.h.animate().alpha(0.0f).setInterpolator(q33Var).setDuration(320L).start();
                if (m67Var.I) {
                    int i27 = eve.c6;
                    km9 W = eve.W(eve.u0(i27, aveVar), 6, 0);
                    bwe M = fwe.M(i27);
                    m67Var.setBackground(W);
                    fwe.j(m67Var, W, null, M, aveVar);
                    m67Var.setOnClickListener(new gl6(m67Var, (byte) 3));
                    break;
                } else {
                    m67Var.setBackground(null);
                    m67Var.setOnClickListener(null);
                    break;
                }
            case 24:
                a();
                break;
            case 25:
                b();
                break;
            case 26:
                ((rd7) obj5).getNotificationCenter().k(jq7.O2, (dve) obj4, (cve) obj3);
                break;
            case 27:
                bf[] bfVarArr = (bf[]) obj5;
                boolean[] zArr = (boolean[]) obj4;
                e eVar3 = (e) obj3;
                bf bfVar3 = bfVarArr[0];
                if (bfVar3 != null) {
                    bfVar3.setOnCancelListener(new oo1(zArr, b5));
                    eVar3.showDialog(bfVarArr[0]);
                    break;
                }
                break;
            case 28:
                c();
                break;
            default:
                ((rd7) obj5).getConnectionsManager().sendRequest((l2e) obj4, (ja7) obj3);
                break;
        }
    }
}
