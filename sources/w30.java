// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioDeviceInfo;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        e11 e11Var = (e11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (e11Var.g) {
            z = e11Var.h;
        }
        if (z) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd A[LOOP:3: B:44:0x00db->B:45:0x00dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019d A[LOOP:7: B:89:0x019b->B:90:0x019d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01be  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        t00 t00Var;
        int i;
        int i2;
        ow0 ow0Var;
        sv0 sv0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        v01 v01Var;
        int size4;
        int i6;
        int size5;
        int i7;
        int size6;
        Iterator it2;
        int i8;
        HashMap hashMap;
        boolean z;
        int i9 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                e40 e40Var = (e40) this.b;
                File file = (File) this.c;
                synchronized (e40Var.m) {
                    while (true) {
                        int size7 = e40Var.m.size();
                        ArrayList arrayList = e40Var.m;
                        if (i9 < size7) {
                            File file2 = (File) arrayList.get(i9);
                            if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                                e40Var.h.b("temporary file deletion failed: " + file2.getName());
                            }
                            i9++;
                        } else {
                            arrayList.clear();
                        }
                    }
                }
                return;
            case 1:
                aj2 aj2Var = (aj2) this.b;
                String str = (String) this.c;
                l40 l40Var = (l40) aj2Var.c;
                String str2 = hic.a;
                dc3 dc3Var = ((o84) l40Var).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1012, new cc3(U, str, (byte) 1));
                return;
            case 2:
                aj2 aj2Var2 = (aj2) this.b;
                gm2 gm2Var = (gm2) this.c;
                l40 l40Var2 = (l40) aj2Var2.c;
                String str3 = hic.a;
                ((o84) l40Var2).a.F.K(gm2Var);
                return;
            case 3:
                c50 c50Var = (c50) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (c50Var.d == null || (t00Var = ((j50) c50Var.b.b).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) t00Var.s)) {
                    return;
                }
                t00Var.s = audioDeviceInfo;
                Context context = (Context) t00Var.b;
                n00 n00Var = (n00) t00Var.w;
                List m = t00Var.m();
                te9 te9Var = q00.e;
                t00Var.n(q00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), n00Var, audioDeviceInfo, m));
                return;
            case 4:
                p1 p1Var = (p1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                t70 t70Var = (t70) p1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    t70Var.getMessagesController().U4(t70Var.Z() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (t70Var.Z() > 0) {
                    z00.v(pf6.a0("AutodeleteTimerEnabledForChats", null, 2131753763, pf6.c0(t70Var.Z() * 60), pf6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), b41.b0(t70Var), R.raw.fire_on, 36);
                    return;
                } else {
                    b41.b0(t70Var).Q(R.raw.fire_off, 36, pf6.a0("AutodeleteTimerDisabledForChats", null, 2131753764, pf6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 5:
                jx4 jx4Var = (jx4) this.b;
                Object apply = ((n84) this.c).apply(jx4Var.f);
                jx4Var.f = apply;
                we0 we0Var = new we0(jx4Var, apply, (byte) 1);
                tmb tmbVar = (tmb) jx4Var.c;
                if (tmbVar.a.getLooper().getThread().isAlive()) {
                    tmbVar.e(we0Var);
                    return;
                }
                return;
            case 6:
                mi0 mi0Var = (mi0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    mi0Var.j = false;
                    es7.e().k(es7.T4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(mi0Var.d)) {
                    try {
                        new File(mi0Var.d).delete();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                mi0Var.d = file3.getAbsolutePath();
                mi0Var.f();
                mi0Var.k = 1.0f;
                mi0Var.j = false;
                es7.e().k(es7.T4, new Object[0]);
                return;
            case 7:
                nk0 nk0Var = (nk0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = nk0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    nk0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    nk0Var.c = lk0.b(contactbirthdays);
                    zg7.s1(i11).i4(contactbirthdays.users, false);
                    pj7.a0(i11).n1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = zg7.s1(i11).Y3.edit();
                    edit.putLong("bday_check", nk0Var.b);
                    mk0 mk0Var = new mk0();
                    mk0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(mk0Var.getObjectSize());
                    mk0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    es7.f(i11).k(es7.j5, new Object[0]);
                    nk0Var.e = false;
                    return;
                }
                return;
            case 8:
                pj7 pj7Var = (pj7) this.b;
                qic qicVar = (qic) this.c;
                HashMap h0 = pj7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                ol.d3(new gg(qicVar, h0, (byte) 1));
                return;
            case 9:
                ((b8a) this.b).a((ArrayList) this.c);
                return;
            case 10:
                ((qo0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((u65) this.b).a((ArrayList) this.c);
                return;
            case 12:
                t31 I = b41.b0((bw1) this.b).I(R.raw.stars_send, pf6.M0(2131744735, null), ol.T2(pf6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 13:
                es7.f(ygc.t0).k(es7.W2, ((xo0) this.b).S1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 14:
                ip0 ip0Var = (ip0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                ip0Var.U = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    ip0Var.getMessagesController().G0().b(ip0Var.S, ip0Var.U, new zo0(ip0Var, (byte) 0));
                }
                ip0Var.i0.animate().cancel();
                ip0Var.i0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new h0(ip0Var, (byte) 23));
                ip0Var.I0(true);
                ip0Var.J0(true);
                ip0Var.H0(null);
                return;
            case 15:
                hs0 hs0Var = (hs0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = hs0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((kbb) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    hs0Var.r.e(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 16:
                fu0 fu0Var = (fu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = fu0Var.a;
                ArrayList arrayList4 = fu0Var.e;
                fu0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    zg7.s1(i13).i4(connectedstarrefbots.users, false);
                    if (fu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    fu0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    fu0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= fu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    fu0Var.h = true;
                    fu0Var.d = true;
                }
                fu0Var.g = false;
                es7 f = es7.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(fu0Var.b);
                f.k(es7.N3, objArr);
                return;
            case 17:
                gu0 gu0Var = (gu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = gu0Var.a;
                ArrayList arrayList5 = gu0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    zg7.s1(i14).i4(suggestedstarrefbots.users, false);
                    if (gu0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    gu0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    gu0Var.j = suggestedstarrefbots.next_offset;
                    gu0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= gu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    gu0Var.i = true;
                    gu0Var.d = true;
                }
                gu0Var.h = false;
                es7 f2 = es7.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(gu0Var.b);
                f2.k(es7.M3, objArr2);
                return;
            case 18:
                ow0 ow0Var2 = (ow0) this.b;
                mw0 mw0Var = (mw0) this.c;
                rp0 rp0Var = ow0Var2.k0;
                rp0Var.f = true;
                rp0Var.i();
                ow0Var2.s(mw0Var);
                return;
            case 19:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (ow0Var = botWebViewContainer$BotWebViewProxy.a) == null || (sv0Var = ow0Var.c) == null) {
                    return;
                }
                sv0Var.f(arrayList6);
                return;
            case 20:
                ux0 ux0Var = (ux0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                ux0Var.g(botappsettings, true);
                return;
            case 21:
                ux0 ux0Var2 = (ux0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ux0Var2.e0) {
                    return;
                }
                if (tL_error != null) {
                    ux0Var2.m(false);
                    return;
                } else {
                    ol.e3(ux0Var2.v0, 60000L);
                    return;
                }
            case 22:
                ux0 ux0Var3 = (ux0) this.b;
                t31 Q = new b41(ux0Var3.r0, ux0Var3.G).Q(R.raw.contact_check, 36, ol.T2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 23:
                v01 v01Var2 = (v01) this.b;
                l01 l01Var = (l01) this.c;
                if (v01Var2.d.get(Long.valueOf(l01Var.a)) == l01Var && l01Var.h == null && v01Var2.c == 2) {
                    v01Var2.p(l01Var);
                    return;
                }
                return;
            case 24:
                v01 v01Var3 = (v01) this.b;
                q01 q01Var = (q01) this.c;
                if (v01Var3.P.contains(q01Var)) {
                    v01Var3.q(q01Var);
                    return;
                }
                return;
            case 25:
                e11 e11Var = (e11) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                c11 c11Var = e11Var.i;
                c11Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new ta((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    s01 s01Var = (s01) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((s01) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!c11Var.d.contains(str5)) {
                                Long l = (Long) c11Var.g.get(str5);
                                c11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                c11Var.j.remove(str5);
                            }
                        }
                        c11Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(c11Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = c11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    c11Var.h.remove(str6);
                                    c11Var.i.remove(str6);
                                    c11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(c11Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                c11Var.g.remove(str7);
                            }
                        }
                        v01Var = e11Var.d;
                        ArrayList arrayList11 = v01Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = v01Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            s01 s01Var2 = (s01) obj5;
                            hashMap2.put(s01Var2.a, Integer.valueOf(s01Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            s01 s01Var3 = (s01) obj6;
                            Integer num = (Integer) hashMap2.get(s01Var3.a);
                            if (num != null && s01Var3.b > num.intValue()) {
                                String str8 = s01Var3.a;
                                k01 k01Var = v01Var.a;
                                int indexOf = arrayList12.indexOf(v01Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = v01Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    p01 p01Var = v01Var.L;
                                    if (p01Var != null && p01Var.b > k01Var.h()) {
                                        arrayList13.add((r01) v01Var.L.e);
                                    }
                                    arrayList13.addAll(v01Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = i9;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        r01 r01Var = (r01) obj7;
                                        ArrayList arrayList14 = r01Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            u01 u01Var = (u01) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (u01Var.a.equals(str8) && u01Var.c < i16) {
                                                q01 q01Var2 = new q01(r01Var, str8, u01Var.b, i16);
                                                arrayList11.add(q01Var2);
                                                v01Var.q(q01Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = op8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    k01Var.c(p.toString());
                                    size5 = i8;
                                    z2 = z;
                                    hashMap2 = hashMap;
                                    i9 = 0;
                                }
                            }
                            i8 = size5;
                            hashMap = hashMap2;
                            z = z2;
                            size5 = i8;
                            z2 = z;
                            hashMap2 = hashMap;
                            i9 = 0;
                        }
                        for (size6 = arrayList11.size() - 1; size6 >= 0; size6--) {
                            if (v01Var.l(((q01) arrayList11.get(size6)).b) == null) {
                                v01Var.f((q01) arrayList11.remove(size6));
                            }
                        }
                        it2 = v01Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((l01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                t01 t01Var = (t01) ((Map.Entry) it3.next()).getValue();
                                if (v01Var.l(t01Var.a) == null) {
                                    v01Var.g(t01Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (v01Var.c != 2) {
                            v01Var.j();
                            v01Var.w();
                            return;
                        }
                        return;
                    }
                    if (s01Var.b >= 1 && !c11Var.c.contains(s01Var.a)) {
                        hashSet.add(s01Var.a);
                    }
                }
                HashSet hashSet22 = new HashSet();
                size = arrayList7.size();
                i3 = 0;
                while (i3 < size) {
                }
                it = hashSet.iterator();
                while (it.hasNext()) {
                }
                c11Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(c11Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(c11Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                v01Var = e11Var.d;
                ArrayList arrayList112 = v01Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = v01Var.H;
                size4 = arrayList122.size();
                i6 = 0;
                while (i6 < size4) {
                }
                arrayList122.clear();
                arrayList122.addAll(arrayList7);
                size5 = arrayList122.size();
                i7 = 0;
                while (i7 < size5) {
                }
                while (size6 >= 0) {
                }
                it2 = v01Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (v01Var.c != 2) {
                }
                break;
            case 26:
                a();
                return;
            case 27:
                ((n01) this.b).b((m01) this.c);
                return;
            case 28:
                ArrayList arrayList15 = (ArrayList) this.b;
                LongSparseArray longSparseArray = (LongSparseArray) this.c;
                y0e.c.addAll(0, arrayList15);
                for (int i20 = 0; i20 < longSparseArray.size(); i20++) {
                    y0e.d.put(longSparseArray.keyAt(i20), (l11) longSparseArray.valueAt(i20));
                }
                y0e.b = true;
                y0e.a = false;
                ArrayList arrayList16 = y0e.e;
                if (arrayList16 != null) {
                    int size11 = arrayList16.size();
                    while (i9 < size11) {
                        Object obj9 = arrayList16.get(i9);
                        i9++;
                        ((qic) obj9).a(arrayList15);
                    }
                    y0e.e = null;
                    return;
                }
                return;
            default:
                t31 t31Var = (t31) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                t31Var.o = true;
                x21 x21Var = t31Var.e;
                if (x21Var instanceof y21) {
                    y21 y21Var = (y21) x21Var;
                    y21Var.b.setText(charSequence);
                    ol.Q3(y21Var.d, false, false);
                    ol.Q3(y21Var.b, true, false);
                }
                t31Var.i(true);
                return;
        }
    }
}
