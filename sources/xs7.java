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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs7 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xs7(t1d t1dVar, xkc xkcVar, c cVar, w85 w85Var) {
        this.a = (byte) 16;
        this.c = t1dVar;
        this.d = xkcVar;
        this.b = w85Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x068b A[SYNTHETIC] */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        Intent intent;
        byte b;
        String str;
        int min;
        BufferedReader bufferedReader;
        zdb zdbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b2 = 2;
        byte b3 = 4;
        int i = 0;
        switch (this.a) {
            case 0:
                bt7 bt7Var = (bt7) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                String str2 = (String) this.b;
                Boolean bool = (Boolean) obj;
                if (bt7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", px2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (str2.startsWith("+")) {
                        b = 2;
                    } else {
                        TLRPC.User f = djc.h(bt7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            e = e;
                            b = b2;
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                k03 k03Var = new k03();
                                k03Var.a = split[b2];
                                String str3 = split[0];
                                k03Var.c = str3;
                                b = b2;
                                try {
                                    k03Var.d = split[1];
                                    List list = (List) hashMap.get(str3);
                                    if (list == null) {
                                        String str4 = split[0];
                                        ArrayList arrayList3 = new ArrayList();
                                        hashMap.put(str4, arrayList3);
                                        list = arrayList3;
                                    }
                                    list.add(k03Var);
                                    b2 = b;
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } else {
                                b = b2;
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
                                            String str5 = ((k03) list2.get(0)).c;
                                            if (str5.endsWith("0") && str2.startsWith("0")) {
                                                str2 = str2.substring(1);
                                            }
                                            str2 = ah4.y("+", str5, str2);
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
                                    str2 = ah4.y("+", upperCase, str2);
                                }
                            }
                            e = e2;
                            lf4.g(e, true);
                            if (f != null) {
                            }
                            str = "";
                            min = Math.min(4, str.length());
                            while (true) {
                                if (min >= 1) {
                                }
                                min--;
                            }
                            if (i == 0) {
                            }
                        }
                    }
                    contentValues.put("data1", str2);
                    contentValues.put("data2", Integer.valueOf(b));
                    arrayList2.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList2);
                    bt7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 1:
                q08.x((TL_stars.TL_starGiftUnique) this.c, jh6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749560 : ((Boolean) this.d).booleanValue() ? 2131749557 : 2131749558, (String) this.b));
                break;
            case 2:
                jd8 jd8Var = (jd8) this.c;
                ukb ukbVar = (ukb) this.d;
                e83 e83Var = (e83) this.b;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((TLRPC.InputStickerSet) obj);
                w04 w04Var = new w04(ukbVar.f, jd8Var.getContext(), e83Var, arrayList4);
                vd8 vd8Var = jd8Var.z0.q1;
                if (vd8Var != null) {
                    ((lkb) vd8Var).h(w04Var);
                    break;
                }
                break;
            case 3:
                ud8 ud8Var = (ud8) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.b;
                xkc xkcVar = (xkc) obj;
                zd8 zd8Var = ud8Var.x;
                if (!(storyItem instanceof ydb) || (zdbVar = ((ydb) storyItem).a) == null) {
                    TL_stories.TL_stories_getStoriesByID tL_stories_getStoriesByID = new TL_stories.TL_stories_getStoriesByID();
                    tL_stories_getStoriesByID.peer = li7.s1(zd8Var.c2).j1(storyItem.dialogId);
                    tL_stories_getStoriesByID.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(zd8Var.c2).sendRequest(tL_stories_getStoriesByID, new zb5(ud8Var, storyItem, xkcVar, (byte) 28));
                    break;
                } else {
                    p98 p98Var = new p98(zdbVar, storyItem2, xkcVar, b2);
                    if (zdbVar.F != 0) {
                        ConnectionsManager.getInstance(zdbVar.c).cancelRequest(zdbVar.F, true);
                        zdbVar.F = 0;
                    }
                    zdbVar.C = false;
                    zdbVar.D = false;
                    zdbVar.H(p98Var);
                    break;
                }
                break;
            case 4:
                ud8 ud8Var2 = (ud8) this.c;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.d;
                e83 e83Var2 = (e83) this.b;
                geb gebVar = (geb) obj;
                zd8 zd8Var2 = ud8Var2.x;
                zd8Var2.s1.b(gebVar.a, zd8Var2.b1, storyItem3);
                j10.v(jh6.a0(null, null, 2131744307, gebVar.b), new m41(zd8Var2.C0, e83Var2), R.raw.contact_check, 36);
                break;
            case 5:
                k09 k09Var = (k09) this.c;
                HashSet hashSet = (HashSet) this.d;
                ArrayList arrayList5 = (ArrayList) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document j = e9a.j(tL_messages_stickerSet, num + "️⃣");
                    if (j == null) {
                        j = e9a.j(tL_messages_stickerSet, num + "⃣");
                    }
                    if (j == null) {
                        String[] strArr = n09.s;
                        lf4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, j);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    m09 m09Var = new m09(null);
                    k09Var.e.add(m09Var);
                    TLRPC.Document document = (TLRPC.Document) entry.getValue();
                    m09Var.h1 = new l09(new Runnable[]{new iz8(k09Var, m09Var, b3)});
                    m09Var.d0(vs5.b(document), "80_80", null, null, tL_messages_stickerSet, 0);
                    m09Var.I();
                    hashMap3.put(num2, m09Var);
                }
                for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                    Integer num3 = (Integer) arrayList5.get(i2);
                    num3.getClass();
                    k09Var.d.add((m09) hashMap3.get(num3));
                }
                k09Var.g[0] = true;
                k09Var.a();
                break;
            case 6:
                n1a n1aVar = (n1a) this.c;
                li7 li7Var = (li7) this.d;
                String str6 = (String) this.b;
                Long l = (Long) obj;
                if (l == null) {
                    n1aVar.a(null);
                    break;
                } else {
                    TLObject b22 = li7Var.b2(l.longValue());
                    if (b22 instanceof TLRPC.User) {
                        n1aVar.a(new o1a(str6, (TLRPC.User) b22));
                        break;
                    } else if (b22 instanceof TLRPC.Chat) {
                        n1aVar.a(new p1a(str6, (TLRPC.Chat) b22));
                        break;
                    }
                }
                break;
            case 7:
                e9a e9aVar = (e9a) this.c;
                String str7 = (String) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i3 = e9aVar.W;
                ArrayList t0 = rx6.d0(i3).t0(5);
                HashSet hashSet2 = new HashSet();
                String L3 = am.L3(str7);
                String concat = " ".concat(L3);
                if (t0 != null) {
                    for (int i4 = 0; i4 < t0.size(); i4++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) t0.get(i4);
                        if (tL_messages_stickerSet2 != null && (stickerSet2 = tL_messages_stickerSet2.set) != null && stickerSet2.title != null && tL_messages_stickerSet2.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String L32 = am.L3(tL_messages_stickerSet2.set.title);
                            if (L32.startsWith(L3) || L32.contains(concat)) {
                                arrayList6.add(new b9a(L32));
                                arrayList6.addAll(tL_messages_stickerSet2.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = rx6.d0(i3).t0[1];
                if (arrayList7 != null) {
                    while (i < arrayList7.size()) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList7.get(i);
                        if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String L33 = am.L3(stickerSetCovered.set.title);
                            if (L33.startsWith(L3) || L33.contains(concat)) {
                                if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                    TLRPC.TL_messages_stickerSet m0 = rx6.d0(i3).m0(rx6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                    arrayList = m0 != null ? m0.documents : null;
                                } else {
                                    arrayList = stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered ? ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents : stickerSetCovered.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new b9a(stickerSetCovered.set.title));
                                    arrayList6.addAll(arrayList);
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
                e9a e9aVar2 = (e9a) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                pm.g(e9aVar2.W).f(arrayList8);
                int size = arrayList8.size();
                while (i < size) {
                    Object obj2 = arrayList8.get(i);
                    i++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj2).id));
                }
                runnable2.run();
                break;
            case 9:
                d3b d3bVar = (d3b) this.c;
                Long l2 = (Long) this.d;
                d25[] d25VarArr = (d25[]) this.b;
                u11 u11Var = (u11) obj;
                u11Var.d();
                d3bVar.g1(l2.longValue(), new xs7((Object) d3bVar, (Object) u11Var, (Object) d25VarArr, (byte) 10));
                break;
            case 10:
                d3b d3bVar2 = (d3b) this.c;
                u11 u11Var2 = (u11) this.d;
                d25[] d25VarArr2 = (d25[]) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                u11Var2.b();
                d25VarArr2[0].dismiss();
                if (tL_error != null) {
                    am.f3(new zpa((Object) d3bVar2, (Object) tL_error, (byte) 11));
                    break;
                } else {
                    d3bVar2.dismiss();
                    break;
                }
            case 11:
                d3b d3bVar3 = (d3b) this.c;
                u11 u11Var3 = (u11) this.d;
                d25 d25Var = (d25) this.b;
                String str8 = (String) obj;
                u11Var3.b();
                if (!c.N(str8)) {
                    if (str8 != null) {
                        (d25Var != null ? new m41(d25Var.c, d3bVar3.H0) : d3bVar3.j()).f0(str8, false);
                        break;
                    } else {
                        if (d25Var != null) {
                            d25Var.dismiss();
                        }
                        d3bVar3.dismiss();
                        e S = LaunchActivity.S();
                        if (S instanceof hzc) {
                            ((hzc) S).X0();
                            break;
                        }
                    }
                }
                break;
            case 12:
                ce ceVar = (ce) this.c;
                ce ceVar2 = (ce) this.d;
                ddb ddbVar = (ddb) this.b;
                ceVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ceVar2.dismiss();
                    break;
                } else {
                    ddbVar.setErrorText(".");
                    am.D3(-6.0f, ddbVar, null);
                    gy0.E.a();
                    am.H3(ddbVar);
                    break;
                }
            case 13:
                ce ceVar3 = (ce) this.c;
                xkc xkcVar2 = (xkc) this.d;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.b;
                ceVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xkcVar2.a(inputPeer);
                    break;
                }
                break;
            case 14:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ol5 ol5Var = (ol5) this.d;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.b;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    ol5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 15:
                l61 l61Var = (l61) this.c;
                yq7[] yq7VarArr = (yq7[]) this.d;
                ewb ewbVar = (ewb) this.b;
                String str9 = (String) obj;
                l61Var.setLoading(false);
                if (!c.N(str9)) {
                    if (TextUtils.isEmpty(str9)) {
                        yq7VarArr[0].dismiss();
                        break;
                    } else {
                        new m41(yq7VarArr[0].E, ewbVar).f0(str9, false);
                        break;
                    }
                }
                break;
            case 16:
                ((t1d) this.c).g0((xkc) this.d, (w85) this.b, (g85) obj);
                break;
            case 17:
                x2d x2dVar = (x2d) this.c;
                c cVar = (c) this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                String str10 = (String) obj;
                if (!x2dVar.r) {
                    if (TextUtils.isEmpty(str10) || !c.b(x2dVar.f, cVar.y())) {
                        x2dVar.h = false;
                        x2dVar.a0.setLoading(false);
                        m41.b0(x2dVar).f0(TextUtils.isEmpty(str10) ? jh6.M0(2131742589, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        y75 y75Var = new y75(cVar, str10, x2dVar.e, null, new wv0(x2dVar, cVar, user2, str10));
                        cVar.D0(y75Var);
                        x2dVar.n = new wk4(y75Var, (byte) 27);
                        break;
                    }
                }
                break;
            case 18:
                ((b39) ((View) obj)).x((TLRPC.User) this.d, null, (CharSequence) this.c, (CharSequence) this.b, false, false);
                break;
            default:
                l61 l61Var2 = (l61) this.c;
                yq7 yq7Var = (yq7) this.d;
                ewb ewbVar2 = (ewb) this.b;
                String str11 = (String) obj;
                l61Var2.setLoading(false);
                if (str11 == null) {
                    yq7Var.dismiss();
                    break;
                } else {
                    m41.d0(str11, yq7Var.E, ewbVar2);
                    break;
                }
        }
    }

    public /* synthetic */ xs7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ xs7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ xs7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
