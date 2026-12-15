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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt7 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yt7(z3d z3dVar, zmc zmcVar, c cVar, q95 q95Var) {
        this.a = (byte) 16;
        this.c = z3dVar;
        this.d = zmcVar;
        this.b = q95Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x068b A[SYNTHETIC] */
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Intent intent;
        int i;
        String str;
        int min;
        BufferedReader bufferedReader;
        pfb pfbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 4;
        byte b2 = 5;
        int i2 = 0;
        switch (this.a) {
            case 0:
                cu7 cu7Var = (cu7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (cu7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", by2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    int i3 = 2;
                    if (str2.startsWith("+")) {
                        i = 2;
                    } else {
                        TLRPC.User f = glc.h(cu7Var.a.getCurrentAccount()).f();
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
                                x03 x03Var = new x03();
                                x03Var.a = split[i3];
                                String str3 = split[0];
                                x03Var.c = str3;
                                i = i3;
                                try {
                                    x03Var.d = split[1];
                                    List list = (List) hashMap.get(str3);
                                    if (list == null) {
                                        String str4 = split[0];
                                        ArrayList arrayList3 = new ArrayList();
                                        hashMap.put(str4, arrayList3);
                                        list = arrayList3;
                                    }
                                    list.add(x03Var);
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
                                            String str5 = ((x03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = jo4.x("+", str5, str2);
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
                                    str2 = jo4.x("+", upperCase, str2);
                                }
                            }
                            e = e2;
                            cg4.g(e, true);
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
                    cu7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                w18.x((TL_stars.TL_starGiftUnique) this.c, ii6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749551 : ((Boolean) this.d).booleanValue() ? 2131749548 : 2131749549, (String) this.b), null);
                break;
            case 2:
                pe8 pe8Var = (pe8) this.c;
                qmb qmbVar = (qmb) this.d;
                s83 s83Var = (s83) this.b;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((TLRPC.InputStickerSet) obj);
                m14 m14Var = new m14(qmbVar.f, pe8Var.getContext(), s83Var, arrayList4);
                bf8 bf8Var = pe8Var.z0.r1;
                if (bf8Var != null) {
                    ((hmb) bf8Var).h(m14Var);
                    break;
                }
                break;
            case 3:
                af8 af8Var = (af8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                zmc zmcVar = (zmc) obj;
                ff8 ff8Var = af8Var.x;
                if (!(storyItem instanceof ofb) || (pfbVar = ((ofb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = mj7.s1(ff8Var.d2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(ff8Var.d2).sendRequest(tL_stories_getStoriesByID, new xc5(af8Var, storyItem, zmcVar, (byte) 28));
                    break;
                } else {
                    va8 va8Var = new va8(pfbVar, storyItem2, zmcVar, b);
                    if (pfbVar.F != 0) {
                        ConnectionsManager.getInstance(pfbVar.c).cancelRequest(pfbVar.F, true);
                        pfbVar.F = 0;
                    }
                    pfbVar.C = false;
                    pfbVar.D = false;
                    pfbVar.H(va8Var);
                    break;
                }
                break;
            case 4:
                af8 af8Var2 = (af8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                s83 s83Var2 = (s83) this.b;
                wfb wfbVar = (wfb) obj;
                ff8 ff8Var2 = af8Var2.x;
                ff8Var2.t1.b(wfbVar.a, ff8Var2.c1, storyItem3);
                o40.w(ii6.a0(null, null, 2131744291, wfbVar.b), new m41(ff8Var2.D0, s83Var2), R.raw.contact_check, 36);
                break;
            case 5:
                q19 q19Var = (q19) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList5 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = naa.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = naa.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = t19.s;
                        cg4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    s19 s19Var = new s19(null);
                    q19Var.e.add(s19Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    s19Var.h1 = new r19(new Runnable[]{new xz8(q19Var, s19Var, b2)});
                    s19Var.d0(tt5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    s19Var.I();
                    hashMap3.put(num2, s19Var);
                }
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    Integer num3 = (Integer) arrayList5.get(i4);
                    num3.getClass();
                    q19Var.d.add((s19) hashMap3.get(num3));
                }
                q19Var.g[0] = true;
                q19Var.a();
                break;
            case 6:
                x2a x2aVar = (x2a) this.c;
                mj7 mj7Var = (mj7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    x2aVar.a(null);
                    break;
                } else {
                    TLObject b22 = mj7Var.b2(l.longValue());
                    if (b22 instanceof TLRPC.User) {
                        x2aVar.a(new y2a(str6, (TLRPC.User) b22));
                        break;
                    } else if (b22 instanceof TLRPC.Chat) {
                        x2aVar.a(new z2a(str6, (TLRPC.Chat) b22));
                        break;
                    }
                }
                break;
            case 7:
                naa naaVar = (naa) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i5 = naaVar.W;
                ArrayList t0 = qy6.d0(i5).t0(5);
                HashSet hashSet2 = new HashSet();
                String L3 = bm.L3(str7);
                String concat = " ".concat(L3);
                if (t0 != null) {
                    for (int i6 = 0; i6 < t0.size(); i6++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String L32 = bm.L3(tL_messages_stickerSet2.set.title);
                            if (L32.startsWith(L3) || L32.contains(concat)) {
                                arrayList6.add(new kaa(L32));
                                arrayList6.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = qy6.d0(i5).t0[1];
                if (arrayList7 != null) {
                    while (i2 < arrayList7.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList7.get(i2);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String L33 = bm.L3(stickerSetCovered.set.title);
                            if (L33.startsWith(L3) || L33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = qy6.d0(i5).m0(qy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new kaa(stickerSetCovered.set.title));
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
                naa naaVar2 = (naa) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                qm.g(naaVar2.W).f(arrayList8);
                int size = arrayList8.size();
                while (i2 < size) {
                    Object obj2 = arrayList8.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                t4b t4bVar = (t4b) this.c;
                Long l2 = (Long) this.d;
                u25[] u25VarArr = (u25[]) this.b;
                u11 u11Var = (u11) obj;
                u11Var.d();
                t4bVar.g1(l2.longValue(), new yt7((Object) t4bVar, (Object) u11Var, (Object) u25VarArr, (byte) 10));
                break;
            case 10:
                t4b t4bVar2 = (t4b) this.c;
                u11 u11Var2 = (u11) this.d;
                u25[] u25VarArr2 = (u25[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                u11Var2.b();
                u25VarArr2[0].dismiss();
                if (tL_error != null) {
                    bm.f3(new bra((Object) t4bVar2, (Object) tL_error, (byte) 15));
                    break;
                } else {
                    t4bVar2.dismiss();
                    break;
                }
            case 11:
                t4b t4bVar3 = (t4b) this.c;
                u11 u11Var3 = (u11) this.d;
                u25 u25Var = (u25) this.b;
                String str8 = (String) obj;
                u11Var3.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (u25Var != null ? new m41(u25Var.c, t4bVar3.H0) : t4bVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (u25Var != null) {
                            u25Var.dismiss();
                        }
                        t4bVar3.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof k1d) {
                            ((k1d) S).X0();
                            break;
                        }
                    }
                }
                break;
            case 12:
                de deVar = (de) this.c;
                de deVar2 = (de) this.d;
                ueb uebVar = (ueb) this.b;
                deVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    deVar2.dismiss();
                    break;
                } else {
                    uebVar.setErrorText(".");
                    bm.D3(-6.0f, uebVar, null);
                    gy0.E.a();
                    bm.H3(uebVar);
                    break;
                }
            case 13:
                de deVar3 = (de) this.c;
                zmc zmcVar2 = (zmc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                deVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    zmcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                mm5 mm5Var = (mm5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    mm5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                o61 o61Var = (o61) this.c;
                yr7[] yr7VarArr = (yr7[]) this.d;
                ayb aybVar = (ayb) this.b;
                String str9 = (String) obj;
                o61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        yr7VarArr[0].dismiss();
                        break;
                    } else {
                        new m41(yr7VarArr[0].E, aybVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((z3d) this.c).g0((zmc) this.d, (q95) this.b, (z85) obj);
                break;
            case 17:
                d5d d5dVar = (d5d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!d5dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(d5dVar.f, cVar.y())) {
                        d5dVar.h = false;
                        d5dVar.a0.setLoading(false);
                        m41.b0(d5dVar).f0(TextUtils.isEmpty(str10) ? ii6.M0(2131742572, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        r85 r85Var = new r85(cVar, str10, d5dVar.e, null, new wv0(d5dVar, cVar, user2, str10));
                        cVar.E0(r85Var);
                        d5dVar.n = new ll4(r85Var, (byte) 27);
                        break;
                    }
                }
                break;
            case 18:
                ((h49) ((View) obj)).z((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                o61 o61Var2 = (o61) this.c;
                yr7 yr7Var = (yr7) this.d;
                ayb aybVar2 = (ayb) this.b;
                String str11 = (String) obj;
                o61Var2.setLoading(false);
                if (str11 == null) {
                    yr7Var.dismiss();
                    break;
                } else {
                    m41.d0(str11, yr7Var.E, aybVar2);
                    break;
                }
        }
    }

    public /* synthetic */ yt7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ yt7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ yt7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
