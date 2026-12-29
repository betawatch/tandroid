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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wy6 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wy6(luf lufVar, ubf ubfVar, c cVar, fb5 fb5Var) {
        this.a = (byte) 23;
        this.b = lufVar;
        this.c = ubfVar;
        this.d = fb5Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        TLRPC.Document document;
        int i;
        Intent intent;
        String str;
        BufferedReader bufferedReader;
        jfb jfbVar;
        TLRPC.StickerSet stickerSet;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.StickerSet stickerSet2;
        byte b = 5;
        byte b2 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                boolean[] zArr = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                ry6 ry6Var = (ry6) this.d;
                ArrayList arrayList2 = (ArrayList) obj;
                if (!zArr[0]) {
                    arrayListArr[0] = arrayList2;
                    ry6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 1:
                String str2 = (String) this.b;
                cg0 cg0Var = (cg0) this.c;
                String str3 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j = oz3.j(str2, null);
                    for (int i3 = 0; i3 < j.size(); i3++) {
                        ((mz3) j.get(i3)).c = oz3.c(((mz3) j.get(i3)).c.toString());
                    }
                    int i4 = 0;
                    while (true) {
                        if (i4 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i4);
                            int size = j.size();
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj2 = j.get(i5);
                                i5++;
                                mz3 mz3Var = (mz3) obj2;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(oz3.c(tL_messages_stickerSet.packs.get(i).emoticon), mz3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i4++;
                    }
                    if (document != null) {
                        cg0Var.q(au5.b(document), str3, bt3.f(document, yle.g6, 0.2f, null), document);
                        cg0Var.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                boolean[] zArr2 = (boolean[]) this.b;
                wsb[] wsbVarArr = (wsb[]) this.c;
                cg7 cg7Var = (cg7) this.d;
                l2d l2dVar = (l2d) obj;
                if (!zArr2[0]) {
                    if (l2dVar != null) {
                        wsbVarArr[0] = l2dVar.bot_info;
                    }
                    nm.h3(cg7Var);
                    break;
                }
                break;
            case 3:
                ov7 ov7Var = (ov7) this.b;
                k2d k2dVar = (k2d) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                if (ov7Var.a.getParentActivity() != null) {
                    if (bool.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (k2dVar != null) {
                        intent2.putExtra("name", jx2.m(0, k2dVar.first_name, k2dVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str4.startsWith("+")) {
                        k2d f = t9f.h(ov7Var.a.getCurrentAccount()).f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                d03 d03Var = new d03();
                                d03Var.a = split[2];
                                String str5 = split[0];
                                d03Var.c = str5;
                                d03Var.d = split[1];
                                List list = (List) hashMap.get(str5);
                                if (list == null) {
                                    String str6 = split[0];
                                    list = new ArrayList();
                                    hashMap.put(str6, list);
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
                                            String str7 = ((d03) list2.get(0)).c;
                                            if (str7.endsWith("0") && str4.startsWith("0")) {
                                                str4 = str4.substring(1);
                                            }
                                            str4 = zt6.o("+", str7, str4);
                                            i2 = 1;
                                        }
                                    }
                                }
                                if (i2 == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str4.startsWith("0")) {
                                        str4 = str4.substring(1);
                                    }
                                    str4 = zt6.o("+", upperCase, str4);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str4);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    ov7Var.a.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 4:
                v38.x((TL_stars.TL_starGiftUnique) this.b, fj6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749484 : ((Boolean) this.c).booleanValue() ? 2131749481 : 2131749482, (String) this.d), null);
                break;
            case 5:
                eg8 eg8Var = (eg8) this.b;
                lmb lmbVar = (lmb) this.c;
                y73 y73Var = (y73) this.d;
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add((oac) obj);
                f24 f24Var = new f24(lmbVar.f, eg8Var.getContext(), y73Var, arrayList4);
                pg8 pg8Var = eg8Var.C0.u1;
                if (pg8Var != null) {
                    ((cmb) pg8Var).h(f24Var);
                    break;
                }
                break;
            case 6:
                og8 og8Var = (og8) this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                ubf ubfVar = (ubf) obj;
                tg8 tg8Var = og8Var.x;
                if (!(storyItem instanceof ifb) || (jfbVar = ((ifb) storyItem).a) == null) {
                    kde kdeVar = new kde();
                    kdeVar.peer = mk7.w1(tg8Var.g2).n1(storyItem.dialogId);
                    kdeVar.id.add(Integer.valueOf(storyItem.id));
                    ConnectionsManager.getInstance(tg8Var.g2).sendRequest(kdeVar, new pc8(og8Var, storyItem, ubfVar, b2));
                    break;
                } else {
                    s28 s28Var = new s28((Object) jfbVar, (Object) storyItem2, (Object) ubfVar, (byte) 13);
                    if (jfbVar.F != 0) {
                        ConnectionsManager.getInstance(jfbVar.c).cancelRequest(jfbVar.F, true);
                        jfbVar.F = 0;
                    }
                    jfbVar.C = false;
                    jfbVar.D = false;
                    jfbVar.H(s28Var);
                    break;
                }
                break;
            case 7:
                og8 og8Var2 = (og8) this.b;
                TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) this.c;
                y73 y73Var2 = (y73) this.d;
                qfb qfbVar = (qfb) obj;
                tg8 tg8Var2 = og8Var2.x;
                tg8Var2.w1.b(qfbVar.a, tg8Var2.f1, storyItem3);
                h50.w(fj6.a0(null, null, 2131744151, qfbVar.b), new v41(tg8Var2.G0, y73Var2), R.raw.contact_check, 36);
                break;
            case 8:
                o29 o29Var = (o29) this.b;
                HashSet hashSet = (HashSet) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                HashMap hashMap2 = new HashMap();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    TLRPC.Document i6 = qba.i(tL_messages_stickerSet2, num + "️⃣");
                    if (i6 == null) {
                        i6 = qba.i(tL_messages_stickerSet2, num + "⃣");
                    }
                    if (i6 == null) {
                        String[] strArr = r29.s;
                        ug4.d("couldn't find " + num + "️⃣ emoji in FestiveFontEmoji");
                        break;
                    } else {
                        hashMap2.put(num, i6);
                    }
                }
                HashMap hashMap3 = new HashMap();
                for (Map.Entry entry : hashMap2.entrySet()) {
                    Integer num2 = (Integer) entry.getKey();
                    num2.getClass();
                    q29 q29Var = new q29(null);
                    o29Var.e.add(q29Var);
                    TLRPC.Document document2 = (TLRPC.Document) entry.getValue();
                    q29Var.k1 = new p29(new Runnable[]{new zw8(o29Var, q29Var, (byte) 24)});
                    q29Var.b0(au5.b(document2), "80_80", null, null, tL_messages_stickerSet2, 0);
                    q29Var.H();
                    hashMap3.put(num2, q29Var);
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    Integer num3 = (Integer) arrayList5.get(i7);
                    num3.getClass();
                    o29Var.d.add((q29) hashMap3.get(num3));
                }
                o29Var.g[0] = true;
                o29Var.a();
                break;
            case 9:
                a4a a4aVar = (a4a) this.b;
                mk7 mk7Var = (mk7) this.c;
                String str8 = (String) this.d;
                Long l = (Long) obj;
                if (l == null) {
                    a4aVar.a(null);
                    break;
                } else {
                    TLObject f2 = mk7Var.f2(l.longValue());
                    if (f2 instanceof k2d) {
                        a4aVar.a(new b4a(str8, (k2d) f2, (byte) 0));
                        break;
                    } else if (f2 instanceof bxb) {
                        a4aVar.a(new b4a(str8, (bxb) f2, (byte) 1));
                        break;
                    }
                }
                break;
            case 10:
                qba qbaVar = (qba) this.b;
                String str9 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                Runnable runnable = (Runnable) obj;
                int i8 = qbaVar.c0;
                ArrayList u0 = zz6.e0(i8).u0(5);
                HashSet hashSet2 = new HashSet();
                String N3 = nm.N3(str9);
                String concat = " ".concat(N3);
                if (u0 != null) {
                    for (int i9 = 0; i9 < u0.size(); i9++) {
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) u0.get(i9);
                        if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && tL_messages_stickerSet3.documents != null && !hashSet2.contains(Long.valueOf(stickerSet2.id))) {
                            String N32 = nm.N3(tL_messages_stickerSet3.set.title);
                            if (N32.startsWith(N3) || N32.contains(concat)) {
                                arrayList6.add(new nba(N32));
                                arrayList6.addAll(tL_messages_stickerSet3.documents);
                                hashSet2.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                            }
                        }
                    }
                }
                ArrayList arrayList7 = zz6.e0(i8).w0[1];
                if (arrayList7 != null) {
                    while (i2 < arrayList7.size()) {
                        juc jucVar = (juc) arrayList7.get(i2);
                        if (jucVar != null && (stickerSet = jucVar.set) != null && stickerSet.title != null && !hashSet2.contains(Long.valueOf(stickerSet.id))) {
                            String N33 = nm.N3(jucVar.set.title);
                            if (N33.startsWith(N3) || N33.contains(concat)) {
                                if (jucVar instanceof nuc) {
                                    TLRPC.TL_messages_stickerSet n0 = zz6.e0(i8).n0(zz6.c0(jucVar.set), Integer.valueOf(jucVar.set.hash), true, false, null);
                                    arrayList = n0 != null ? n0.documents : null;
                                } else {
                                    arrayList = jucVar instanceof luc ? ((luc) jucVar).documents : jucVar.covers;
                                }
                                if (arrayList != null && arrayList.size() != 0) {
                                    arrayList6.add(new nba(jucVar.set.title));
                                    arrayList6.addAll(arrayList);
                                    hashSet2.add(Long.valueOf(jucVar.set.id));
                                }
                            }
                        }
                        i2++;
                    }
                }
                runnable.run();
                break;
            case 11:
                qba qbaVar2 = (qba) this.b;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                cn.g(qbaVar2.c0).f(arrayList8);
                int size2 = arrayList8.size();
                while (i2 < size2) {
                    Object obj3 = arrayList8.get(i2);
                    i2++;
                    linkedHashSet.add(Long.valueOf(((TLRPC.Document) obj3).id));
                }
                runnable2.run();
                break;
            case 12:
                v4b v4bVar = (v4b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                yn9 yn9Var = (yn9) this.d;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    v4bVar.W2.add(starGift.slug);
                }
                yn9Var.a(bool2);
                break;
            case 13:
                boolean[] zArr3 = (boolean[]) this.b;
                bw0 bw0Var = (bw0) this.c;
                int[] iArr = (int[]) this.d;
                Boolean bool3 = (Boolean) obj;
                if (!zArr3[0]) {
                    if (bool3.booleanValue()) {
                        int i10 = iArr[0] - 1;
                        iArr[0] = i10;
                        if (i10 == 0) {
                            bw0Var.a(Boolean.TRUE);
                            break;
                        }
                    } else {
                        zArr3[0] = true;
                        bw0Var.a(Boolean.FALSE);
                        break;
                    }
                }
                break;
            case 14:
                v4b v4bVar2 = (v4b) this.b;
                Long l2 = (Long) this.c;
                a45[] a45VarArr = (a45[]) this.d;
                e21 e21Var = (e21) obj;
                e21Var.d();
                v4bVar2.j1(l2.longValue(), new wy6((Object) v4bVar2, (Object) e21Var, (Object) a45VarArr, (byte) 17));
                break;
            case 15:
                v4b v4bVar3 = (v4b) this.b;
                e21 e21Var2 = (e21) this.c;
                a45 a45Var = (a45) this.d;
                String str10 = (String) obj;
                e21Var2.b();
                if (!c.P(str10)) {
                    if (str10 != null) {
                        (a45Var != null ? new v41(a45Var.c, v4bVar3.K0) : v4bVar3.i()).f0(str10, false);
                        break;
                    } else {
                        if (a45Var != null) {
                            a45Var.dismiss();
                        }
                        v4bVar3.dismiss();
                        e T = LaunchActivity.T();
                        if (T instanceof wrf) {
                            ((wrf) T).h1();
                            break;
                        }
                    }
                }
                break;
            case 16:
                v4b v4bVar4 = (v4b) this.b;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.c;
                wy6 wy6Var = (wy6) this.d;
                Boolean bool4 = (Boolean) obj;
                if (bool4.booleanValue()) {
                    v4bVar4.V2.add(tL_starGiftUnique.slug);
                }
                wy6Var.a(bool4);
                break;
            case 17:
                v4b v4bVar5 = (v4b) this.b;
                e21 e21Var3 = (e21) this.c;
                a45[] a45VarArr2 = (a45[]) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                e21Var3.b();
                a45VarArr2[0].dismiss();
                if (tL_error != null) {
                    nm.h3(new o1b((Object) v4bVar5, (Object) tL_error, (byte) 6));
                    break;
                } else {
                    v4bVar5.dismiss();
                    break;
                }
            case 18:
                ze zeVar = (ze) this.b;
                ze zeVar2 = (ze) this.c;
                oeb oebVar = (oeb) this.d;
                zeVar.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    zeVar2.dismiss();
                    break;
                } else {
                    oebVar.setErrorText(".");
                    nm.F3(-6.0f, oebVar, null);
                    oy0.H.a();
                    nm.J3(oebVar);
                    break;
                }
            case 19:
                ze zeVar3 = (ze) this.b;
                ubf ubfVar2 = (ubf) this.c;
                g8c g8cVar = (g8c) this.d;
                zeVar3.dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ubfVar2.a(g8cVar);
                    break;
                }
                break;
            case 20:
                bgf bgfVar = (bgf) this.b;
                String[] strArr2 = (String[]) this.c;
                uhb uhbVar = (uhb) this.d;
                Boolean bool5 = (Boolean) obj;
                vk8 vk8Var = bgfVar.a;
                if (bgfVar.i == strArr2) {
                    bgfVar.c();
                    if (!bool5.booleanValue()) {
                        PhotoViewer photoViewer = vk8Var.a;
                        mob.w(null, 2131748393, new v41(photoViewer.i0, photoViewer.z2), null);
                    } else if (bgfVar.b == uhbVar && bgfVar.d) {
                        bgfVar.a(false);
                        n92.h();
                    }
                    vk8Var.a();
                    break;
                }
                break;
            case 21:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.b;
                rm5 rm5Var = (rm5) this.c;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) this.d;
                TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                if (wallettransaction2 != null) {
                    wallettransaction2.incoming = wallettransaction.incoming;
                    wallettransaction2.peer = wallettransaction.peer;
                    wallettransactionArr[0] = wallettransaction2;
                    rm5Var.a(wallettransaction2);
                    break;
                }
                break;
            case 22:
                w61 w61Var = (w61) this.b;
                kt7[] kt7VarArr = (kt7[]) this.c;
                ule uleVar = (ule) this.d;
                String str11 = (String) obj;
                w61Var.setLoading(false);
                if (!c.P(str11)) {
                    if (TextUtils.isEmpty(str11)) {
                        kt7VarArr[0].dismiss();
                        break;
                    } else {
                        new v41(kt7VarArr[0].H, uleVar).f0(str11, false);
                        break;
                    }
                }
                break;
            case 23:
                ((luf) this.b).n0((ubf) this.c, (fb5) this.d, (pa5) obj);
                break;
            case 24:
                ((l59) ((View) obj)).w((k2d) this.b, null, (CharSequence) this.c, (CharSequence) this.d, false, false);
                break;
            case 25:
                pvf pvfVar = (pvf) this.b;
                c cVar = (c) this.c;
                k2d k2dVar2 = (k2d) this.d;
                String str12 = (String) obj;
                if (!pvfVar.r) {
                    if (TextUtils.isEmpty(str12) || !c.b(pvfVar.f, cVar.A())) {
                        pvfVar.h = false;
                        pvfVar.d0.setLoading(false);
                        v41.b0(pvfVar).f0(TextUtils.isEmpty(str12) ? fj6.M0(2131742426, null) : "WALLET_CHANGED", false);
                        break;
                    } else {
                        ha5 ha5Var = new ha5(cVar, str12, pvfVar.e, null, new ew0(pvfVar, cVar, k2dVar2, str12));
                        cVar.H0(ha5Var);
                        pvfVar.n = new s45(ha5Var, b);
                        break;
                    }
                }
                break;
            default:
                w61 w61Var2 = (w61) this.b;
                kt7 kt7Var = (kt7) this.c;
                ule uleVar2 = (ule) this.d;
                String str13 = (String) obj;
                w61Var2.setLoading(false);
                if (str13 == null) {
                    kt7Var.dismiss();
                    break;
                } else {
                    v41.d0(str13, kt7Var.H, uleVar2);
                    break;
                }
        }
    }

    public /* synthetic */ wy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
