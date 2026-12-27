// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw0 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yw0(hy0 hy0Var, ey0 ey0Var, String str, fw0 fw0Var, String str2) {
        this.a = (byte) 0;
        this.b = hy0Var;
        this.e = ey0Var;
        this.c = str;
        this.f = fw0Var;
        this.d = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ege
    public final void a(Object obj) {
        qx1 qx1Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj2 = this.d;
        Object obj3 = this.f;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.b;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) obj6;
                ey0 ey0Var = (ey0) obj5;
                String str = (String) obj4;
                fw0 fw0Var = (fw0) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (str3 == null) {
                    hy0Var.u(ey0Var, "secure_storage_failed", hy0.y("req_id", str, "error", "RESTORE_CANCELLED"));
                    break;
                } else {
                    try {
                        fw0Var.j(str3);
                        hy0Var.u(ey0Var, "secure_storage_key_restored", hy0.y("req_id", str, "value", (String) fw0Var.f(str2).first));
                        break;
                    } catch (Exception e) {
                        hy0Var.u(ey0Var, "secure_storage_failed", hy0.y("req_id", str, "error", e.getMessage()));
                        return;
                    }
                }
            case 1:
                an.h3(new fl7((hy0) obj6, (File) obj, (df) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                an.h3(new fl7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final qx1 qx1Var2 = (qx1) obj6;
                vf2 vf2Var = (vf2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull c2 = user != null ? qx1Var2.getMessagesController().c2(user.id) : null;
                w66 L = w66.L(qx1Var2, vf2Var);
                jba jbaVar = new jba(qx1Var2.getParentActivity(), qx1Var2.Na);
                L.p = new yo1(jbaVar, b2);
                ho7 ho7Var = new ho7(qx1Var2, user, str4, (byte) 10);
                w66 M = L.M();
                M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(L, objArr4 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, oo6.M0(2131751640, null), new fy0(qx1Var2, L, str4), false);
                M.b(R.drawable.menu_contact_existing, oo6.M0(2131754368, null), new sq1(ho7Var, objArr3 == true ? 1 : 0), false);
                byte b3 = 4;
                if (tL_contact == null && (user == null || !qx1Var2.getContactsController().j0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, oo6.M0(2131754370, null), new s30(L, M, b3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, oo6.M0(2131748749, null), new co1(qx1Var2, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, oo6.M0(2131742968, null), new co1(qx1Var2, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, oo6.M0(2131751683, null), new co1(qx1Var2, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, oo6.M0(2131747398, null));
                } else {
                    L.b(R.drawable.msg_discussion, oo6.M0(2131745157, null), new tq1(qx1Var2, user, objArr2 == true ? 1 : 0), false);
                    if (!nee.D(user)) {
                        String M0 = oo6.M0(2131742967, null);
                        final Object[] objArr5 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: qq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr5;
                                qx1 qx1Var3 = qx1Var2;
                                switch (b4) {
                                    case 0:
                                        TLRPC.UserFull userFull = c2;
                                        wpe.m(user, false, userFull != null && userFull.video_calls_available, qx1Var3.getParentActivity(), userFull, qx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = c2;
                                        wpe.m(user, true, userFull2 != null && userFull2.video_calls_available, qx1Var3.getParentActivity(), userFull2, qx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, oo6.M0(2131743057, null), new Runnable() { // from class: qq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                qx1 qx1Var3 = qx1Var2;
                                switch (b42) {
                                    case 0:
                                        TLRPC.UserFull userFull = c2;
                                        wpe.m(user, false, userFull != null && userFull.video_calls_available, qx1Var3.getParentActivity(), userFull, qx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = c2;
                                        wpe.m(user, true, userFull2 != null && userFull2.video_calls_available, qx1Var3.getParentActivity(), userFull2, qx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, oo6.M0(2131742968, null), new co1(qx1Var2, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, oo6.M0(2131751683, null), new co1(qx1Var2, str4, (byte) 7), false);
                    L.k();
                    L.n(user, oo6.M0(2131742992, null), new fy0(qx1Var2, jbaVar, user, (byte) 28));
                }
                jbaVar.e(L);
                if (characterStyle instanceof fbe) {
                    String url = ((fbe) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, q28.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    jbaVar.f(vf2Var, characterStyle, spannableString, false);
                } else {
                    jbaVar.f(vf2Var, characterStyle, null, false);
                }
                qx1Var2.showDialog(jbaVar);
                break;
            case 4:
                qx1 qx1Var3 = (qx1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                dh7 dh7Var = (dh7) obj3;
                Long l = (Long) obj;
                int i2 = qx1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    qx1Var = qx1Var3;
                    dl.I(qx1Var3.getParentActivity(), qx1Var3.q6, new mv((Object) qx1Var, (Object) tL_document, obj7, str5, (byte) 3), qx1Var.Na);
                } else {
                    qx1Var = qx1Var3;
                    qx1Var.getSendMessagesHelper().t0(tL_document, str5, qx1Var.q6, qx1Var.K5, qx1Var.q4, null, qx1Var.I5, dh7Var, true, 0, 0, false, obj7, qx1Var.h7(), l.longValue(), qx1Var.t7(), qx1Var.D5);
                }
                qx1Var.M7(false);
                qx1Var.e0.k(tL_document);
                qx1Var.e0.setFieldText("");
                break;
            case 5:
                yp3 yp3Var = (yp3) obj6;
                Long l2 = (Long) obj4;
                ((df) obj5).dismiss();
                yp3Var.getMessagesController().g3(l2, null, 32);
                sp3 sp3Var = yp3Var.H2;
                yp3Var.removeSelfFromStack();
                ((el1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (sp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ls7.a(-l2.longValue(), 0L));
                    sp3Var.s(yp3Var, arrayList, null, false, yp3Var.O2, yp3Var.P2, yp3Var.Q2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                i84 i84Var = ((h84) obj6).a;
                String str6 = i84Var.w;
                ArrayList arrayList5 = i84Var.r;
                ArrayList arrayList6 = i84Var.h;
                ArrayList arrayList7 = i84Var.s;
                i94 i94Var = i84Var.J;
                v74 v74Var = i94Var.T;
                if (((String) obj4).equals(str6)) {
                    i94Var.c0.d(false);
                    i84Var.H = true;
                    un9 adapter = v74Var.getAdapter();
                    i84 i84Var2 = i94Var.W;
                    if (adapter != i84Var2) {
                        v74Var.setAdapter(i84Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(i84Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        b84 b84Var = (b84) obj8;
                        if (longSparseIntArray.indexOfKey(b84Var.c.id) < 0) {
                            longSparseIntArray.append(b84Var.c.id, 1);
                            arrayList7.add(b84Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        b84 b84Var2 = (b84) obj9;
                        if (longSparseIntArray.indexOfKey(b84Var2.c.id) < 0) {
                            longSparseIntArray.append(b84Var2.c.id, 1);
                            arrayList7.add(b84Var2);
                        }
                    }
                    i84Var.f();
                    break;
                }
                break;
            case 7:
                gy7 gy7Var = (gy7) obj4;
                bqd bqdVar = (bqd) obj2;
                wq1 wq1Var = (wq1) obj3;
                String str7 = (String) obj;
                ((hh5) obj6).d = false;
                ((y71) obj5).setLoading(false);
                if (str7 != null) {
                    w51.d0(str7, gy7Var.H, bqdVar);
                }
                wq1Var.run();
                break;
            case 8:
                hdb hdbVar = (hdb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                u71[] u71VarArr = (u71[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new j9b(hdbVar.getContext(), hdbVar.K0, hdbVar.a, starGift.title, arrayList8, false).show();
                } else {
                    hdbVar.x2(u71VarArr[0], oo6.a0(null, null, 2131749923, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                hvd hvdVar = (hvd) obj4;
                k3f k3fVar = (k3f) obj2;
                ege egeVar = (ege) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                hvd.a((gvd) obj6);
                if (!((boolean[]) obj5)[0]) {
                    gvd d = hvd.d(hvdVar, "parseJSON");
                    try {
                        k3fVar.c = k3fVar.i(k3fVar.a, jSONObject);
                    } catch (Exception e2) {
                        hvd.c(hvdVar, "error: " + e2);
                        lk4.g(e2, true);
                    }
                    hvd.a(d);
                    egeVar.a(k3fVar);
                    TLRPC.TL_webPage tL_webPage = k3fVar.c;
                    if (tL_webPage != null) {
                        k3f.e.put(tL_webPage, k3fVar);
                    }
                    hvd.b(hvdVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yw0(h84 h84Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = h84Var;
        this.c = str;
        this.e = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    public /* synthetic */ yw0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
        this.f = obj5;
    }
}
