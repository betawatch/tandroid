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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw0 implements qhe {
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
    @Override // qhe
    public final void a(Object obj) {
        rx1 rx1Var;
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
                an.h3(new ul7((hy0) obj6, (File) obj, (df) obj5, (String) obj4, (String) obj2, (String) obj3));
                break;
            case 2:
                an.h3(new ul7(obj6, obj, obj5, obj4, obj2, obj3, (byte) 6));
                break;
            case 3:
                final rx1 rx1Var2 = (rx1) obj6;
                wf2 wf2Var = (wf2) obj5;
                String str4 = (String) obj4;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj2;
                CharacterStyle characterStyle = (CharacterStyle) obj3;
                final TLRPC.User user = (TLRPC.User) obj;
                final TLRPC.UserFull c2 = user != null ? rx1Var2.getMessagesController().c2(user.id) : null;
                y66 L = y66.L(rx1Var2, wf2Var);
                ica icaVar = new ica(rx1Var2.getParentActivity(), rx1Var2.Na);
                L.p = new zo1(icaVar, b2);
                vo7 vo7Var = new vo7(rx1Var2, user, str4, (byte) 10);
                y66 M = L.M();
                M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(L, objArr4 == true ? 1 : 0), false);
                M.k();
                M.b(R.drawable.msg_addbot, qo6.M0(2131751640, null), new fy0(rx1Var2, L, str4), false);
                M.b(R.drawable.menu_contact_existing, qo6.M0(2131754368, null), new tq1(vo7Var, objArr3 == true ? 1 : 0), false);
                byte b3 = 4;
                if (tL_contact == null && (user == null || !rx1Var2.getContactsController().j0.containsKey(Long.valueOf(user.id)))) {
                    L.b(R.drawable.msg_contact_add, qo6.M0(2131754370, null), new s30(L, M, b3), false);
                    L.k();
                }
                if (user == null) {
                    L.b(R.drawable.menu_invit_telegram, qo6.M0(2131748749, null), new do1(rx1Var2, str4, (byte) 8), false);
                    L.b(R.drawable.msg_calls_regular, qo6.M0(2131742968, null), new do1(rx1Var2, str4, (byte) 9), false);
                    L.b(R.drawable.msg_copy, qo6.M0(2131751683, null), new do1(rx1Var2, str4, (byte) 10), false);
                    L.k();
                    L.p(13, -1, qo6.M0(2131747398, null));
                } else {
                    L.b(R.drawable.msg_discussion, qo6.M0(2131745157, null), new uq1(rx1Var2, user, objArr2 == true ? 1 : 0), false);
                    if (!zfe.D(user)) {
                        String M0 = qo6.M0(2131742967, null);
                        final Object[] objArr5 = objArr == true ? 1 : 0;
                        L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: rq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = objArr5;
                                rx1 rx1Var3 = rx1Var2;
                                switch (b4) {
                                    case 0:
                                        TLRPC.UserFull userFull = c2;
                                        lre.m(user, false, userFull != null && userFull.video_calls_available, rx1Var3.getParentActivity(), userFull, rx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = c2;
                                        lre.m(user, true, userFull2 != null && userFull2.video_calls_available, rx1Var3.getParentActivity(), userFull2, rx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                        final byte b4 = 1;
                        L.b(R.drawable.msg_videocall, qo6.M0(2131743057, null), new Runnable() { // from class: rq1
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                rx1 rx1Var3 = rx1Var2;
                                switch (b42) {
                                    case 0:
                                        TLRPC.UserFull userFull = c2;
                                        lre.m(user, false, userFull != null && userFull.video_calls_available, rx1Var3.getParentActivity(), userFull, rx1Var3.getAccountInstance());
                                        break;
                                    default:
                                        TLRPC.UserFull userFull2 = c2;
                                        lre.m(user, true, userFull2 != null && userFull2.video_calls_available, rx1Var3.getParentActivity(), userFull2, rx1Var3.getAccountInstance());
                                        break;
                                }
                            }
                        }, false);
                    }
                    L.b(R.drawable.msg_calls_regular, qo6.M0(2131742968, null), new do1(rx1Var2, str4, (byte) 6), false);
                    L.b(R.drawable.msg_copy, qo6.M0(2131751683, null), new do1(rx1Var2, str4, (byte) 7), false);
                    L.k();
                    L.n(user, qo6.M0(2131742992, null), new fy0(rx1Var2, icaVar, user, (byte) 28));
                }
                icaVar.e(L);
                if (characterStyle instanceof rce) {
                    String url = ((rce) characterStyle).getURL();
                    String trim = (url != null ? url : "").trim();
                    if (trim.startsWith("tel:")) {
                        trim = trim.substring(4);
                    }
                    if (trim.length() > 204) {
                        trim = trim.substring(0, e38.h3).concat("…");
                    }
                    SpannableString spannableString = new SpannableString(trim);
                    spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    icaVar.f(wf2Var, characterStyle, spannableString, false);
                } else {
                    icaVar.f(wf2Var, characterStyle, null, false);
                }
                rx1Var2.showDialog(icaVar);
                break;
            case 4:
                rx1 rx1Var3 = (rx1) obj6;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj5;
                String str5 = (String) obj4;
                rh7 rh7Var = (rh7) obj3;
                Long l = (Long) obj;
                int i2 = rx1Var3.k4;
                Object obj7 = this.d;
                if (i2 == 1) {
                    rx1Var = rx1Var3;
                    dl.I(rx1Var3.getParentActivity(), rx1Var3.q6, new mv((Object) rx1Var, (Object) tL_document, obj7, str5, (byte) 3), rx1Var.Na);
                } else {
                    rx1Var = rx1Var3;
                    rx1Var.getSendMessagesHelper().t0(tL_document, str5, rx1Var.q6, rx1Var.K5, rx1Var.q4, null, rx1Var.I5, rh7Var, true, 0, 0, false, obj7, rx1Var.h7(), l.longValue(), rx1Var.t7(), rx1Var.D5);
                }
                rx1Var.M7(false);
                rx1Var.e0.k(tL_document);
                rx1Var.e0.setFieldText("");
                break;
            case 5:
                zp3 zp3Var = (zp3) obj6;
                Long l2 = (Long) obj4;
                ((df) obj5).dismiss();
                zp3Var.getMessagesController().g3(l2, null, 32);
                tp3 tp3Var = zp3Var.H2;
                zp3Var.removeSelfFromStack();
                ((fl1) obj2).removeSelfFromStack();
                ((e) obj3).finishFragment();
                if (tp3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(zs7.a(-l2.longValue(), 0L));
                    tp3Var.s(zp3Var, arrayList, null, false, zp3Var.O2, zp3Var.P2, zp3Var.Q2, null);
                    break;
                }
                break;
            case 6:
                ArrayList arrayList2 = (ArrayList) obj5;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj3;
                j84 j84Var = ((i84) obj6).a;
                String str6 = j84Var.w;
                ArrayList arrayList5 = j84Var.r;
                ArrayList arrayList6 = j84Var.h;
                ArrayList arrayList7 = j84Var.s;
                j94 j94Var = j84Var.J;
                w74 w74Var = j94Var.T;
                if (((String) obj4).equals(str6)) {
                    j94Var.c0.d(false);
                    j84Var.H = true;
                    to9 adapter = w74Var.getAdapter();
                    j84 j84Var2 = j94Var.W;
                    if (adapter != j84Var2) {
                        w74Var.setAdapter(j84Var2);
                    }
                    arrayList6.clear();
                    arrayList6.addAll(j84Var.n);
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    arrayList7.clear();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        c84 c84Var = (c84) obj8;
                        if (longSparseIntArray.indexOfKey(c84Var.c.id) < 0) {
                            longSparseIntArray.append(c84Var.c.id, 1);
                            arrayList7.add(c84Var);
                        }
                    }
                    int size2 = arrayList4.size();
                    while (i < size2) {
                        Object obj9 = arrayList4.get(i);
                        i++;
                        c84 c84Var2 = (c84) obj9;
                        if (longSparseIntArray.indexOfKey(c84Var2.c.id) < 0) {
                            longSparseIntArray.append(c84Var2.c.id, 1);
                            arrayList7.add(c84Var2);
                        }
                    }
                    j84Var.f();
                    break;
                }
                break;
            case 7:
                uy7 uy7Var = (uy7) obj4;
                krd krdVar = (krd) obj2;
                xq1 xq1Var = (xq1) obj3;
                String str7 = (String) obj;
                ((jh5) obj6).d = false;
                ((z71) obj5).setLoading(false);
                if (str7 != null) {
                    x51.d0(str7, uy7Var.H, krdVar);
                }
                xq1Var.run();
                break;
            case 8:
                geb gebVar = (geb) obj6;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj5;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) obj4;
                v71[] v71VarArr = (v71[]) obj2;
                boolean[] zArr = (boolean[]) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                if (arrayList8 != null) {
                    new iab(gebVar.getContext(), gebVar.K0, gebVar.a, starGift.title, arrayList8, false).show();
                } else {
                    gebVar.x2(v71VarArr[0], qo6.a0(null, null, 2131749923, fc.R0(starGiftAttribute.getRarityPermille())), false);
                }
                zArr[0] = false;
                break;
            default:
                uwd uwdVar = (uwd) obj4;
                z4f z4fVar = (z4f) obj2;
                qhe qheVar = (qhe) obj3;
                JSONObject jSONObject = (JSONObject) obj;
                uwd.a((twd) obj6);
                if (!((boolean[]) obj5)[0]) {
                    twd d = uwd.d(uwdVar, "parseJSON");
                    try {
                        z4fVar.c = z4fVar.i(z4fVar.a, jSONObject);
                    } catch (Exception e2) {
                        uwd.c(uwdVar, "error: " + e2);
                        mk4.g(e2, true);
                    }
                    uwd.a(d);
                    qheVar.a(z4fVar);
                    TLRPC.TL_webPage tL_webPage = z4fVar.c;
                    if (tL_webPage != null) {
                        z4f.e.put(tL_webPage, z4fVar);
                    }
                    uwd.b(uwdVar);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yw0(i84 i84Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.b = i84Var;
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
