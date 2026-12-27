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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm7 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xm7(rye ryeVar, ege egeVar, c cVar, ff5 ff5Var) {
        this.a = (byte) 20;
        this.b = ryeVar;
        this.c = egeVar;
        this.d = ff5Var;
    }

    @Override // ege
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        aob aobVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 2;
        int i = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                wl7 wl7Var = (wl7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    an.h3(wl7Var);
                    break;
                }
                break;
            case 1:
                y08 y08Var = (y08) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str2 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (y08Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", a03.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = aee.h(y08Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                v23 v23Var = new v23();
                                v23Var.a = split[2];
                                String str3 = split[0];
                                v23Var.c = str3;
                                v23Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(v23Var);
                            } else {
                                bufferedReader.close();
                                if (f == null || (str = f.phone) == null) {
                                    str = "";
                                }
                                int min = Math.min(4, str.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list2 = (List) hashMap.get(str.substring(0, min));
                                        if (list2 == null || list2.size() <= 0) {
                                            min--;
                                        } else {
                                            String str5 = ((v23) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = cz6.n("+", str5, str2);
                                            i = 1;
                                        }
                                    }
                                }
                                if (i == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str2.startsWith("0")) {
                                        str2 = str2.substring(1);
                                    }
                                    str2 = cz6.n("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    y08Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 2:
                w88.x((TL_stars.TL_starGiftUnique) this.b, oo6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749484 : ((Boolean) this.c).booleanValue() ? 2131749481 : 2131749482, (String) this.d), null);
                break;
            case 3:
                ql8 ql8Var = (ql8) this.b;
                gvb gvbVar = (gvb) this.c;
                ta3 ta3Var = (ta3) this.d;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                h54 h54Var = new h54(gvbVar.f, ql8Var.getContext(), ta3Var, arrayList3);
                bm8 bm8Var = ql8Var.C0.u1;
                if (bm8Var != null) {
                    ((xub) bm8Var).h(h54Var);
                    break;
                }
                break;
            case 4:
                am8 am8Var = (am8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ege egeVar = (ege) obj;
                fm8 fm8Var = am8Var.x;
                if (!(storyItem instanceof ynb) || (aobVar = ((ynb) storyItem).a) == null) {
                    ghd ghdVar = new ghd();
                    ghdVar.peer = wp7.w1(fm8Var.g2).n1(storyItem.dialogId);
                    ghdVar.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(fm8Var.g2).sendRequest(ghdVar, new oi5(am8Var, storyItem, egeVar, (byte) 28));
                    break;
                } else {
                    h98 h98Var = new h98((Object) aobVar, (Object) storyItem2, (Object) egeVar, (byte) 10);
                    if (aobVar.F != 0) {
                        ConnectionsManager.getInstance(aobVar.c).cancelRequest(aobVar.F, true);
                        aobVar.F = 0;
                    }
                    aobVar.C = false;
                    aobVar.D = false;
                    aobVar.H(h98Var);
                    break;
                }
                break;
            case 5:
                am8 am8Var2 = (am8) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                ta3 ta3Var2 = (ta3) this.d;
                hob hobVar = (hob) obj;
                fm8 fm8Var2 = am8Var2.x;
                fm8Var2.w1.b(hobVar.a, fm8Var2.f1, storyItem3);
                w50.w(oo6.a0(null, null, 2131744184, hobVar.b), new w51(fm8Var2.G0, ta3Var2), R.raw.contact_check, 36);
                break;
            case 6:
                s89 s89Var = (s89) this.b;
                HashSet hashSet = (HashSet) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i2 = pia.i(tL_messages_stickerSet, num + "️⃣");
                    if (i2 == null) {
                        i2 = pia.i(tL_messages_stickerSet, num + "⃣");
                    }
                    if (i2 == null) {
                        String[] strArr = v89.s;
                        lk4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i2);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    u89 u89Var = new u89(null);
                    s89Var.e.add(u89Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    u89Var.k1 = new t89(new Runnable[]{new s39(s89Var, u89Var, (byte) 19)});
                    u89Var.c0(mz5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    u89Var.H();
                    hashMap3.put(num2, u89Var);
                }
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    Integer num3 = (Integer) arrayList4.get(i3);
                    num3.getClass();
                    s89Var.d.add((u89) hashMap3.get(num3));
                }
                s89Var.g[0] = true;
                s89Var.a();
                break;
            case 7:
                waa waaVar = (waa) this.b;
                wp7 wp7Var = (wp7) this.c;
                String str6 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    waaVar.a(null);
                    break;
                } else {
                    TLObject f2 = wp7Var.f2(l.longValue());
                    if (f2 instanceof TLRPC.User) {
                        waaVar.a(new xaa(str6, (TLRPC.User) f2));
                        break;
                    } else if (f2 instanceof TLRPC.Chat) {
                        waaVar.a(new yaa(str6, (TLRPC.Chat) f2));
                        break;
                    }
                }
                break;
            case 8:
                pia piaVar = (pia) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i4 = piaVar.c0;
                ArrayList u0 = c57.e0(i4).u0(5);
                HashSet hashSet2 = new HashSet();
                String N3 = an.N3(str7);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i5 = 0; i5 < u0.size(); i5++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) u0.get(i5);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String N32 = an.N3(tL_messages_stickerSet2.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList5.add(new mia(N32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = c57.e0(i4).w0[1];
                if (arrayList6 != null) {
                    while (i < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String N33 = an.N3(stickerSetCovered.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet n0 = c57.e0(i4).n0(c57.c0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new mia(stickerSetCovered.set.title));
                                    arrayList5.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(stickerSetCovered.set.id));
                                }
                            }
                        }
                        i++;
                    }
                }
                runnable.run();
                break;
            case 9:
                pia piaVar2 = (pia) this.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                pn.g(piaVar2.c0).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 10:
                hdb hdbVar = (hdb) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                qt9 qt9Var = (qt9) this.d;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    hdbVar.W2.add(starGift.slug);
                }
                qt9Var.a(bool2);
                break;
            case 11:
                boolean[] zArr2 = (boolean[]) this.b;
                bx0 bx0Var = (bx0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool3 = (Boolean) obj;
                if (!zArr2[0]) {
                    if (bool3.booleanValue()) {
                        int i6 = iArr[0] - 1;
                        iArr[0] = i6;
                        if (i6 == 0) {
                            bx0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr2[0] = true;
                        bx0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 12:
                hdb hdbVar2 = (hdb) this.b;
                Long l2 = (Long) this.c;
                a85[] a85VarArr = (a85[]) this.d;
                e31 e31Var = (e31) obj;
                e31Var.d();
                hdbVar2.j1(l2.longValue(), new xm7((Object) hdbVar2, (Object) e31Var, (Object) a85VarArr, (byte) 15));
                break;
            case 13:
                hdb hdbVar3 = (hdb) this.b;
                e31 e31Var2 = (e31) this.c;
                a85 a85Var = (a85) this.d;
                String str8 = (String) obj;
                e31Var2.b();
                if (!c.P(str8)) {
                    if (str8 != null) {
                        (a85Var != null ? new w51(a85Var.c, hdbVar3.K0) : hdbVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (a85Var != null) {
                            a85Var.dismiss();
                        }
                        hdbVar3.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof bwe) {
                            ((bwe) T).h1();
                            break;
                        }
                    }
                }
                break;
            case 14:
                hdb hdbVar4 = (hdb) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                xm7 xm7Var = (xm7) this.d;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    hdbVar4.V2.add(tL_starGiftUnique.slug);
                }
                xm7Var.a(bool4);
                break;
            case 15:
                hdb hdbVar5 = (hdb) this.b;
                e31 e31Var3 = (e31) this.c;
                a85[] a85VarArr2 = (a85[]) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e31Var3.b();
                a85VarArr2[0].dismiss();
                if (tL_error != null) {
                    an.h3(new uab(hdbVar5, tL_error, b));
                    break;
                } else {
                    hdbVar5.dismiss();
                    break;
                }
            case 16:
                df dfVar = (df) this.b;
                df dfVar2 = (df) this.c;
                fnb fnbVar = (fnb) this.d;
                dfVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    dfVar2.dismiss();
                    break;
                } else {
                    fnbVar.setErrorText(".");
                    an.F3(-6.0f, fnbVar, null);
                    oz0.H.a();
                    an.J3(fnbVar);
                    break;
                }
            case 17:
                df dfVar3 = (df) this.b;
                ege egeVar2 = (ege) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                dfVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    egeVar2.a(inputPeer);
                    break;
                }
                break;
            case 18:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                cs5 cs5Var = (cs5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    cs5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 19:
                y71 y71Var = (y71) this.b;
                xy7[] xy7VarArr = (xy7[]) this.c;
                bqd bqdVar = (bqd) this.d;
                String str9 = (String) obj;
                y71Var.setLoading(false);
                if (!c.P(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        xy7VarArr[0].dismiss();
                        break;
                    } else {
                        new w51(xy7VarArr[0].H, bqdVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 20:
                ((rye) this.b).n0((ege) this.c, (ff5) this.d, (qe5) obj);
                break;
            case 21:
                vze vzeVar = (vze) this.b;
                c cVar = (c) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!vzeVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(vzeVar.f, cVar.A())) {
                        vzeVar.h = false;
                        vzeVar.d0.setLoading(false);
                        w51.b0(vzeVar).f0(TextUtils.isEmpty(str10) ? oo6.M0(2131742461, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        ie5 ie5Var = new ie5(cVar, str10, vzeVar.e, null, new ex0(vzeVar, cVar, user2, str10));
                        cVar.H0(ie5Var);
                        vzeVar.n = new kb5(ie5Var, (byte) 3);
                        break;
                    }
                }
                break;
            case 22:
                ((qb9) ((View) obj)).t((TLRPC.User) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                break;
            default:
                y71 y71Var2 = (y71) this.b;
                xy7 xy7Var = (xy7) this.c;
                bqd bqdVar2 = (bqd) this.d;
                String str11 = (String) obj;
                y71Var2.setLoading(false);
                if (str11 == null) {
                    xy7Var.dismiss();
                    break;
                } else {
                    w51.d0(str11, xy7Var.H, bqdVar2);
                    break;
                }
        }
    }

    public /* synthetic */ xm7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
