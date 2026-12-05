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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr7 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xr7(c1d c1dVar, fkc fkcVar, c cVar, m75 m75Var) {
        this.a = (byte) 16;
        this.c = c1dVar;
        this.d = fkcVar;
        this.b = m75Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        zcb zcbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                bs7 bs7Var = (bs7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (bs7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", ix2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str2.startsWith("+")) {
                        TLRPC.User f = nic.h(bs7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                d03 d03Var = new d03();
                                d03Var.a = split[2];
                                String str3 = split[0];
                                d03Var.c = str3;
                                d03Var.d = split[1];
                                List list = (List) hashMap.get(str3);
                                if (list == null) {
                                    String str4 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str4, list);
                                }
                                list.add(d03Var);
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
                                            String str5 = ((d03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = wx6.o("+", str5, str2);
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
                                    str2 = wx6.o("+", upperCase, str2);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", (Integer) 2);
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    bs7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                pz7.w((TL_stars.TL_starGiftUnique) this.c, ag6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749573 : ((Boolean) this.d).booleanValue() ? 2131749570 : 2131749571, (String) this.b));
                break;
            case 2:
                hc8 hc8Var = (hc8) this.c;
                ujb ujbVar = (ujb) this.d;
                w73 w73Var = (w73) this.b;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add((TLRPC.InputStickerSet) obj);
                p04 p04Var = new p04(ujbVar.f, hc8Var.getContext(), w73Var, arrayList3);
                sc8 sc8Var = hc8Var.z0.K1;
                if (sc8Var != null) {
                    ((ljb) sc8Var).h(p04Var);
                    break;
                }
                break;
            case 3:
                rc8 rc8Var = (rc8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                fkc fkcVar = (fkc) obj;
                wc8 wc8Var = rc8Var.x;
                if (!(storyItem instanceof ycb) || (zcbVar = ((ycb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = kh7.s1(wc8Var.w2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(wc8Var.w2).sendRequest(tL_stories_getStoriesByID, new oa5(rc8Var, storyItem, fkcVar, (byte) 28));
                    break;
                } else {
                    bc8 bc8Var = new bc8(zcbVar, storyItem2, fkcVar, b);
                    if (zcbVar.F != 0) {
                        ConnectionsManager.getInstance(zcbVar.c).cancelRequest(zcbVar.F, true);
                        zcbVar.F = 0;
                    }
                    zcbVar.C = false;
                    zcbVar.D = false;
                    zcbVar.H(bc8Var);
                    break;
                }
            case 4:
                rc8 rc8Var2 = (rc8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                w73 w73Var2 = (w73) this.b;
                gdb gdbVar = (gdb) obj;
                wc8 wc8Var2 = rc8Var2.x;
                wc8Var2.M1.b(gdbVar.a, wc8Var2.v1, storyItem3);
                a10.v(ag6.a0(null, null, 2131744329, gdbVar.b), new c41(wc8Var2.W0, w73Var2), R.raw.contact_check, 36);
                break;
            case 5:
                cz8 cz8Var = (cz8) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList4 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = g8a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = g8a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = fz8.s;
                        ef4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    ez8 ez8Var = new ez8(null);
                    cz8Var.e.add(ez8Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    ez8Var.h1 = new dz8(new Runnable[]{new qy8(cz8Var, ez8Var, b)});
                    ez8Var.d0(lr5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    ez8Var.I();
                    hashMap3.put(num2, ez8Var);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    Integer num3 = (Integer) arrayList4.get(i2);
                    num3.getClass();
                    cz8Var.d.add((ez8) hashMap3.get(num3));
                }
                cz8Var.g[0] = true;
                cz8Var.a();
                break;
            case 6:
                q0a q0aVar = (q0a) this.c;
                kh7 kh7Var = (kh7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    q0aVar.a(null);
                    break;
                } else {
                    TLObject b2 = kh7Var.b2(l.longValue());
                    if (b2 instanceof TLRPC.User) {
                        q0aVar.a(new r0a(str6, (TLRPC.User) b2));
                        break;
                    } else if (b2 instanceof TLRPC.Chat) {
                        q0aVar.a(new s0a(str6, (TLRPC.Chat) b2));
                        break;
                    }
                }
                break;
            case 7:
                g8a g8aVar = (g8a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList5 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = g8aVar.W;
                ArrayList t0 = sw6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String K3 = pl.K3(str7);
                String concat = " ".concat(K3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String K32 = pl.K3(tL_messages_stickerSet2.set.title);
                            if (K32.startsWith(K3) || K32.contains(concat)) {
                                arrayList5.add(new d8a(K32));
                                arrayList5.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList6 = sw6.d0(i3).t0[1];
                if (arrayList6 != null) {
                    while (i < arrayList6.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList6.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String K33 = pl.K3(stickerSetCovered.set.title);
                            if (K33.startsWith(K3) || K33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = sw6.d0(i3).m0(sw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList5.add(new d8a(stickerSetCovered.set.title));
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
            case 8:
                g8a g8aVar2 = (g8a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                em.g(g8aVar2.W).f(arrayList7);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj2 = arrayList7.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                d2b d2bVar = (d2b) this.c;
                Long l2 = (Long) this.d;
                t05[] t05VarArr = (t05[]) this.b;
                k11 k11Var = (k11) obj;
                k11Var.d();
                d2bVar.f1(l2.longValue(), new xr7((Object) d2bVar, (Object) k11Var, (Object) t05VarArr, (byte) 11));
                break;
            case 10:
                d2b d2bVar2 = (d2b) this.c;
                k11 k11Var2 = (k11) this.d;
                t05 t05Var = (t05) this.b;
                String str8 = (String) obj;
                k11Var2.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (t05Var != null ? new c41(t05Var.c, d2bVar2.H0) : d2bVar2.j()).f0(str8, false);
                        break;
                    } else {
                        if (t05Var != null) {
                            t05Var.dismiss();
                        }
                        d2bVar2.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof pyc) {
                            ((pyc) S).W0();
                            break;
                        }
                    }
                }
                break;
            case 11:
                d2b d2bVar3 = (d2b) this.c;
                k11 k11Var3 = (k11) this.d;
                t05[] t05VarArr2 = (t05[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                k11Var3.b();
                t05VarArr2[0].dismiss();
                if (tL_error != null) {
                    pl.e3(new pza(d2bVar3, tL_error, b));
                    break;
                } else {
                    d2bVar3.dismiss();
                    break;
                }
            case 12:
                qd qdVar = (qd) this.c;
                qd qdVar2 = (qd) this.d;
                ccb ccbVar = (ccb) this.b;
                qdVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qdVar2.dismiss();
                    break;
                } else {
                    ccbVar.setErrorText(".");
                    pl.C3(-6.0f, ccbVar, null);
                    wx0.E.a();
                    pl.G3(ccbVar);
                    break;
                }
            case 13:
                qd qdVar3 = (qd) this.c;
                fkc fkcVar2 = (fkc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                qdVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    fkcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                fk5 fk5Var = (fk5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    fk5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                b61 b61Var = (b61) this.c;
                xp7[] xp7VarArr = (xp7[]) this.d;
                hvb hvbVar = (hvb) this.b;
                String str9 = (String) obj;
                b61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        xp7VarArr[0].dismiss();
                        break;
                    } else {
                        new c41(xp7VarArr[0].E, hvbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((c1d) this.c).f0((fkc) this.d, (m75) this.b, (v65) obj);
                break;
            case 17:
                f2d f2dVar = (f2d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!f2dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(f2dVar.f, cVar.y())) {
                        f2dVar.h = false;
                        f2dVar.a0.setLoading(false);
                        c41.b0(f2dVar).f0(TextUtils.isEmpty(str10) ? ag6.M0(2131742611, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        n65 n65Var = new n65(cVar, str10, f2dVar.e, null, new mv0(f2dVar, cVar, user2, str10));
                        cVar.D0(n65Var);
                        f2dVar.n = new qk4(n65Var, (byte) 26);
                        break;
                    }
                }
                break;
            case 18:
                ((t19) ((View) obj)).x((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                b61 b61Var2 = (b61) this.c;
                xp7 xp7Var = (xp7) this.d;
                hvb hvbVar2 = (hvb) this.b;
                String str11 = (String) obj;
                b61Var2.setLoading(false);
                if (str11 == null) {
                    xp7Var.dismiss();
                    break;
                } else {
                    c41.d0(str11, xp7Var.E, hvbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ xr7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ xr7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ xr7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
