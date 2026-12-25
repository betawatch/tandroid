// default package

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_stories_getStoriesByID;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z08 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z08(pfd pfdVar, cxc cxcVar, c cVar, lf5 lf5Var) {
        this.a = (byte) 19;
        this.c = pfdVar;
        this.d = cxcVar;
        this.b = lf5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x06fc A[SYNTHETIC] */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Intent intent;
        int i;
        String str;
        int min;
        BufferedReader bufferedReader;
        hob hobVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 4;
        byte b2 = 5;
        int i2 = 0;
        switch (this.a) {
            case 0:
                d18 d18Var = (d18) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (d18Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", h03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    int i3 = 2;
                    if (str2.startsWith("+")) {
                        i = 2;
                    } else {
                        TLRPC.User f = yuc.h(d18Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            e = e;
                            i = i3;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                c33 c33Var = new c33();
                                c33Var.a = split[i3];
                                String str3 = split[0];
                                c33Var.c = str3;
                                i = i3;
                                try {
                                    c33Var.d = split[1];
                                    List list = (List) hashMap.get(str3);
                                    if (list == null) {
                                        String str4 = split[0];
                                        ArrayList arrayList3 = new ArrayList();
                                        hashMap.put(str4, arrayList3);
                                        list = arrayList3;
                                    }
                                    list.add(c33Var);
                                    i3 = i;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } else {
                                i = i3;
                                bufferedReader.close();
                                if (f != null || (str = f.phone) == null) {
                                    str = "";
                                }
                                min = Math.min(4, str.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str.substring(0, min));
                                        if (list2 == null || list2.size() <= 0) {
                                            min--;
                                        } else {
                                            String str5 = ((c33) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = jz6.n("+", str5, str2);
                                            i2 = 1;
                                        }
                                    }
                                }
                                if (i2 == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = jz6.n("+", upperCase, str2);
                                }
                            }
                            e = e2;
                            rk4.g(e, true);
                            if (f != null) {
                            }
                            str = "";
                            min = Math.min(4, str.length());
                            while (true) {
                                if (min >= 1) {
                                }
                                min--;
                            }
                            if (i2 == 0) {
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", Integer.valueOf(i));
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    d18Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                b98.x((TL_stars.TL_starGiftUnique) this.c, uo6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749484 : ((Boolean) this.d).booleanValue() ? 2131749481 : 2131749482, (String) this.b), null);
                break;
            case 2:
                ul8 ul8Var = (ul8) this.c;
                nvb nvbVar = (nvb) this.d;
                ab3 ab3Var = (ab3) this.b;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((TLRPC.InputStickerSet) obj);
                m54 m54Var = new m54(nvbVar.f, ul8Var.getContext(), ab3Var, arrayList4);
                fm8 fm8Var = ul8Var.C0.u1;
                if (fm8Var != null) {
                    ((evb) fm8Var).h(m54Var);
                    break;
                }
                break;
            case 3:
                em8 em8Var = (em8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                cxc cxcVar = (cxc) obj;
                jm8 jm8Var = em8Var.x;
                if (!(storyItem instanceof fob) || (hobVar = ((fob) storyItem).a) == null) {
                    TLMethod_stories_getStoriesByID tLMethod_stories_getStoriesByID = new TLMethod_stories_getStoriesByID();
                    tLMethod_stories_getStoriesByID.peer = cq7.w1(jm8Var.g2).n1(storyItem.dialogId);
                    tLMethod_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(jm8Var.g2).sendRequest(tLMethod_stories_getStoriesByID, new vi5(em8Var, storyItem, cxcVar, (byte) 28));
                    break;
                } else {
                    m98 m98Var = new m98((Object) hobVar, (Object) storyItem2, (Object) cxcVar, (byte) 10);
                    if (hobVar.F != 0) {
                        ConnectionsManager.getInstance(hobVar.c).cancelRequest(hobVar.F, true);
                        hobVar.F = 0;
                    }
                    hobVar.C = false;
                    hobVar.D = false;
                    hobVar.H(m98Var);
                    break;
                }
                break;
            case 4:
                em8 em8Var2 = (em8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                ab3 ab3Var2 = (ab3) this.b;
                oob oobVar = (oob) obj;
                jm8 jm8Var2 = em8Var2.x;
                jm8Var2.w1.b(oobVar.a, jm8Var2.f1, storyItem3);
                y50.w(uo6.a0(null, null, 2131744184, oobVar.b), new b61(jm8Var2.G0, ab3Var2), R.raw.contact_check, 36);
                break;
            case 5:
                w89 w89Var = (w89) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList5 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i4 = xia.i(tL_messages_stickerSet, num + "️⃣");
                    if (i4 == null) {
                        i4 = xia.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i4 == null) {
                        String[] strArr = z89.s;
                        rk4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i4);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    y89 y89Var = new y89(null);
                    w89Var.e.add(y89Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    y89Var.k1 = new x89(new Runnable[]{new x39(w89Var, y89Var, (byte) 19)});
                    y89Var.c0(tz5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    y89Var.H();
                    hashMap3.put(num2, y89Var);
                }
                for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                    Integer num3 = (Integer) arrayList5.get(i5);
                    num3.getClass();
                    w89Var.d.add((y89) hashMap3.get(num3));
                }
                w89Var.g[0] = true;
                w89Var.a();
                break;
            case 6:
                dba dbaVar = (dba) this.c;
                cq7 cq7Var = (cq7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    dbaVar.a(null);
                    break;
                } else {
                    TLObject f2 = cq7Var.f2(l.longValue());
                    if (f2 instanceof TLRPC.User) {
                        dbaVar.a(new eba(str6, (TLRPC.User) f2));
                        break;
                    } else if (f2 instanceof TLRPC.Chat) {
                        dbaVar.a(new fba(str6, (TLRPC.Chat) f2));
                        break;
                    }
                }
                break;
            case 7:
                xia xiaVar = (xia) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i6 = xiaVar.c0;
                ArrayList u0 = i57.e0(i6).u0(5);
                HashSet hashSet2 = new HashSet();
                String M3 = cn.M3(str7);
                String concat = " ".concat(M3);
                if (u0 != null) {
                    for (int i7 = 0; i7 < u0.size(); i7++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i7);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String M32 = cn.M3(tL_messages_stickerSet2.set.title);
                            if (M32.startsWith(M3) || M32.contains(concat)) {
                                arrayList6.add(new uia(M32));
                                arrayList6.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = i57.e0(i6).w0[1];
                if (arrayList7 != null) {
                    while (i2 < arrayList7.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList7.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String M33 = cn.M3(stickerSetCovered.set.title);
                            if (M33.startsWith(M3) || M33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = i57.e0(i6).n0(i57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new uia(stickerSetCovered.set.title));
                                    arrayList6.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i2++;
                    }
                }
                runnable.run();
                break;
            case 8:
                xia xiaVar2 = (xia) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                rn.g(xiaVar2.c0).f(arrayList8);
                int size = arrayList8.size();
                while (i2 < size) {
                    Object obj2 = arrayList8.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                ndb ndbVar = (ndb) this.c;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                ut9 ut9Var = (ut9) this.b;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    ndbVar.W2.add(starGift.slug);
                }
                ut9Var.a(bool2);
                break;
            case 10:
                boolean[] zArr = (boolean[]) this.c;
                fx0 fx0Var = (fx0) this.d;
                int[] iArr = (int[]) this.b;
                Boolean bool3 = (Boolean) obj;
                if (!zArr[0]) {
                    if (bool3.booleanValue()) {
                        int i8 = iArr[0] - 1;
                        iArr[0] = i8;
                        if (i8 == 0) {
                            fx0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr[0] = true;
                        fx0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 11:
                ndb ndbVar2 = (ndb) this.c;
                Long l2 = (Long) this.d;
                e85[] e85VarArr = (e85[]) this.b;
                j31 j31Var = (j31) obj;
                j31Var.d();
                ndbVar2.j1(l2.longValue(), new z08((Object) ndbVar2, (Object) j31Var, (Object) e85VarArr, (byte) 14));
                break;
            case 12:
                ndb ndbVar3 = (ndb) this.c;
                j31 j31Var2 = (j31) this.d;
                e85 e85Var = (e85) this.b;
                String str8 = (String) obj;
                j31Var2.b();
                if (!c.P(str8)) {
                    if (str8 != null) {
                        (e85Var != null ? new b61(e85Var.c, ndbVar3.K0) : ndbVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (e85Var != null) {
                            e85Var.dismiss();
                        }
                        ndbVar3.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof ycd) {
                            ((ycd) T).h1();
                            break;
                        }
                    }
                }
                break;
            case 13:
                ndb ndbVar4 = (ndb) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                z08 z08Var = (z08) this.b;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    ndbVar4.V2.add(tL_starGiftUnique.slug);
                }
                z08Var.a(bool4);
                break;
            case 14:
                ndb ndbVar5 = (ndb) this.c;
                j31 j31Var3 = (j31) this.d;
                e85[] e85VarArr2 = (e85[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                j31Var3.b();
                e85VarArr2[0].dismiss();
                if (tL_error != null) {
                    cn.g3(new xab(ndbVar5, tL_error, b));
                    break;
                } else {
                    ndbVar5.dismiss();
                    break;
                }
            case 15:
                ef efVar = (ef) this.c;
                ef efVar2 = (ef) this.d;
                mnb mnbVar = (mnb) this.b;
                efVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    efVar2.dismiss();
                    break;
                } else {
                    mnbVar.setErrorText(".");
                    cn.E3(-6.0f, mnbVar, null);
                    sz0.H.a();
                    cn.I3(mnbVar);
                    break;
                }
            case 16:
                ef efVar3 = (ef) this.c;
                cxc cxcVar2 = (cxc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                efVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    cxcVar2.a(inputPeer);
                    break;
                }
                break;
            case 17:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                js5 js5Var = (js5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    js5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 18:
                d81 d81Var = (d81) this.c;
                az7[] az7VarArr = (az7[]) this.d;
                z6c z6cVar = (z6c) this.b;
                String str9 = (String) obj;
                d81Var.setLoading(false);
                if (!c.P(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        az7VarArr[0].dismiss();
                        break;
                    } else {
                        new b61(az7VarArr[0].H, z6cVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 19:
                ((pfd) this.c).m0((cxc) this.d, (lf5) this.b, (ue5) obj);
                break;
            case 20:
                tgd tgdVar = (tgd) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!tgdVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(tgdVar.f, cVar.A())) {
                        tgdVar.h = false;
                        tgdVar.d0.setLoading(false);
                        b61.b0(tgdVar).f0(TextUtils.isEmpty(str10) ? uo6.M0(2131742461, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        me5 me5Var = new me5(cVar, str10, tgdVar.e, null, new ix0(tgdVar, cVar, user2, str10));
                        cVar.H0(me5Var);
                        tgdVar.n = new w85(me5Var, b2);
                        break;
                    }
                }
                break;
            case 21:
                ((ub9) ((View) obj)).v((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                d81 d81Var2 = (d81) this.c;
                az7 az7Var = (az7) this.d;
                z6c z6cVar2 = (z6c) this.b;
                String str11 = (String) obj;
                d81Var2.setLoading(false);
                if (str11 == null) {
                    az7Var.dismiss();
                    break;
                } else {
                    b61.d0(str11, az7Var.H, z6cVar2);
                    break;
                }
        }
    }

    public /* synthetic */ z08(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ z08(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ z08(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 21;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
