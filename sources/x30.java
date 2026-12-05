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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        boolean z;
        f11 f11Var = (f11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (f11Var.g) {
            z = f11Var.h;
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
        u00 u00Var;
        int i;
        int i2;
        pw0 pw0Var;
        tv0 tv0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        w01 w01Var;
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
                f40 f40Var = (f40) this.b;
                File file = (File) this.c;
                synchronized (f40Var.m) {
                    while (true) {
                        int size7 = f40Var.m.size();
                        ArrayList arrayList = f40Var.m;
                        if (i9 < size7) {
                            File file2 = (File) arrayList.get(i9);
                            if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                                f40Var.h.b("temporary file deletion failed: " + file2.getName());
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
                m40 m40Var = (m40) aj2Var.c;
                String str2 = wjc.a;
                dc3 dc3Var = ((o84) m40Var).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1012, new cc3(U, str, (byte) 1));
                return;
            case 2:
                aj2 aj2Var2 = (aj2) this.b;
                gm2 gm2Var = (gm2) this.c;
                m40 m40Var2 = (m40) aj2Var2.c;
                String str3 = wjc.a;
                ((o84) m40Var2).a.F.M(gm2Var);
                return;
            case 3:
                d50 d50Var = (d50) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (d50Var.d == null || (u00Var = ((k50) d50Var.b.b).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) u00Var.s)) {
                    return;
                }
                u00Var.s = audioDeviceInfo;
                Context context = (Context) u00Var.b;
                o00 o00Var = (o00) u00Var.w;
                List m = u00Var.m();
                yf9 yf9Var = r00.e;
                u00Var.n(r00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), o00Var, audioDeviceInfo, m));
                return;
            case 4:
                p1 p1Var = (p1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                u70 u70Var = (u70) p1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    u70Var.getMessagesController().W4(u70Var.Z() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (u70Var.Z() > 0) {
                    a10.v(ag6.a0("AutodeleteTimerEnabledForChats", null, 2131753763, ag6.c0(u70Var.Z() * 60), ag6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), c41.b0(u70Var), R.raw.fire_on, 36);
                    return;
                } else {
                    c41.b0(u70Var).Q(R.raw.fire_off, 36, ag6.a0("AutodeleteTimerDisabledForChats", null, 2131753764, ag6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 5:
                sx4 sx4Var = (sx4) this.b;
                Object apply = ((n84) this.c).apply(sx4Var.f);
                sx4Var.f = apply;
                xe0 xe0Var = new xe0(sx4Var, apply, (byte) 1);
                gob gobVar = (gob) sx4Var.c;
                if (gobVar.a.getLooper().getThread().isAlive()) {
                    gobVar.e(xe0Var);
                    return;
                }
                return;
            case 6:
                ni0 ni0Var = (ni0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    ni0Var.j = false;
                    rt7.e().k(rt7.V4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(ni0Var.d)) {
                    try {
                        new File(ni0Var.d).delete();
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                ni0Var.d = file3.getAbsolutePath();
                ni0Var.f();
                ni0Var.k = 1.0f;
                ni0Var.j = false;
                rt7.e().k(rt7.V4, new Object[0]);
                return;
            case 7:
                ok0 ok0Var = (ok0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = ok0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    ok0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    ok0Var.c = mk0.b(contactbirthdays);
                    kh7.s1(i11).k4(contactbirthdays.users, false);
                    ak7.a0(i11).o1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = kh7.s1(i11).a4.edit();
                    edit.putLong("bday_check", ok0Var.b);
                    nk0 nk0Var = new nk0();
                    nk0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(nk0Var.getObjectSize());
                    nk0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    rt7.f(i11).k(rt7.l5, new Object[0]);
                    ok0Var.e = false;
                    return;
                }
                return;
            case 8:
                ak7 ak7Var = (ak7) this.b;
                fkc fkcVar = (fkc) this.c;
                HashMap h0 = ak7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                pl.e3(new hg(fkcVar, h0, (byte) 1));
                return;
            case 9:
                ((i9a) this.b).a((ArrayList) this.c);
                return;
            case 10:
                ((ro0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 11:
                ((d75) this.b).a((ArrayList) this.c);
                return;
            case 12:
                u31 I = c41.b0((bw1) this.b).I(R.raw.stars_send, ag6.M0(2131744690, null), pl.U2(ag6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 13:
                rt7.f(nic.t0).k(rt7.Y2, ((yo0) this.b).S1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 14:
                jp0 jp0Var = (jp0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                jp0Var.U = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    jp0Var.getMessagesController().G0().b(jp0Var.S, jp0Var.U, new ap0(jp0Var, (byte) 0));
                }
                jp0Var.i0.animate().cancel();
                jp0Var.i0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new h0(jp0Var, (byte) 23));
                jp0Var.I0(true);
                jp0Var.J0(true);
                jp0Var.H0(null);
                return;
            case 15:
                is0 is0Var = (is0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = is0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((zcb) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    is0Var.r.e(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 16:
                gu0 gu0Var = (gu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = gu0Var.a;
                ArrayList arrayList4 = gu0Var.e;
                gu0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    kh7.s1(i13).k4(connectedstarrefbots.users, false);
                    if (gu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    gu0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    gu0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= gu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    gu0Var.h = true;
                    gu0Var.d = true;
                }
                gu0Var.g = false;
                rt7 f = rt7.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(gu0Var.b);
                f.k(rt7.P3, objArr);
                return;
            case 17:
                hu0 hu0Var = (hu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = hu0Var.a;
                ArrayList arrayList5 = hu0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    kh7.s1(i14).k4(suggestedstarrefbots.users, false);
                    if (hu0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    hu0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    hu0Var.j = suggestedstarrefbots.next_offset;
                    hu0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= hu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    hu0Var.i = true;
                    hu0Var.d = true;
                }
                hu0Var.h = false;
                rt7 f2 = rt7.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(hu0Var.b);
                f2.k(rt7.O3, objArr2);
                return;
            case 18:
                pw0 pw0Var2 = (pw0) this.b;
                nw0 nw0Var = (nw0) this.c;
                sp0 sp0Var = pw0Var2.k0;
                sp0Var.f = true;
                sp0Var.i();
                pw0Var2.s(nw0Var);
                return;
            case 19:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (pw0Var = botWebViewContainer$BotWebViewProxy.a) == null || (tv0Var = pw0Var.c) == null) {
                    return;
                }
                tv0Var.f(arrayList6);
                return;
            case 20:
                vx0 vx0Var = (vx0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                vx0Var.g(botappsettings, true);
                return;
            case 21:
                vx0 vx0Var2 = (vx0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (vx0Var2.e0) {
                    return;
                }
                if (tL_error != null) {
                    vx0Var2.m(false);
                    return;
                } else {
                    pl.f3(vx0Var2.v0, 60000L);
                    return;
                }
            case 22:
                vx0 vx0Var3 = (vx0) this.b;
                u31 Q = new c41(vx0Var3.r0, vx0Var3.G).Q(R.raw.contact_check, 36, pl.U2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 23:
                w01 w01Var2 = (w01) this.b;
                m01 m01Var = (m01) this.c;
                if (w01Var2.d.get(Long.valueOf(m01Var.a)) == m01Var && m01Var.h == null && w01Var2.c == 2) {
                    w01Var2.p(m01Var);
                    return;
                }
                return;
            case 24:
                w01 w01Var3 = (w01) this.b;
                r01 r01Var = (r01) this.c;
                if (w01Var3.P.contains(r01Var)) {
                    w01Var3.q(r01Var);
                    return;
                }
                return;
            case 25:
                f11 f11Var = (f11) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                d11 d11Var = f11Var.i;
                d11Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new ta((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    t01 t01Var = (t01) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((t01) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!d11Var.d.contains(str5)) {
                                Long l = (Long) d11Var.g.get(str5);
                                d11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                d11Var.j.remove(str5);
                            }
                        }
                        d11Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(d11Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = d11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    d11Var.h.remove(str6);
                                    d11Var.i.remove(str6);
                                    d11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(d11Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                d11Var.g.remove(str7);
                            }
                        }
                        w01Var = f11Var.d;
                        ArrayList arrayList11 = w01Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = w01Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            t01 t01Var2 = (t01) obj5;
                            hashMap2.put(t01Var2.a, Integer.valueOf(t01Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            t01 t01Var3 = (t01) obj6;
                            Integer num = (Integer) hashMap2.get(t01Var3.a);
                            if (num != null && t01Var3.b > num.intValue()) {
                                String str8 = t01Var3.a;
                                l01 l01Var = w01Var.a;
                                int indexOf = arrayList12.indexOf(w01Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = w01Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    q01 q01Var = w01Var.L;
                                    if (q01Var != null && q01Var.b > l01Var.h()) {
                                        arrayList13.add((s01) w01Var.L.e);
                                    }
                                    arrayList13.addAll(w01Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = i9;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        s01 s01Var = (s01) obj7;
                                        ArrayList arrayList14 = s01Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            v01 v01Var = (v01) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (v01Var.a.equals(str8) && v01Var.c < i16) {
                                                r01 r01Var2 = new r01(s01Var, str8, v01Var.b, i16);
                                                arrayList11.add(r01Var2);
                                                w01Var.q(r01Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = xq8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    l01Var.a(p.toString());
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
                            if (w01Var.l(((r01) arrayList11.get(size6)).b) == null) {
                                w01Var.f((r01) arrayList11.remove(size6));
                            }
                        }
                        it2 = w01Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((m01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                u01 u01Var = (u01) ((Map.Entry) it3.next()).getValue();
                                if (w01Var.l(u01Var.a) == null) {
                                    w01Var.g(u01Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (w01Var.c != 2) {
                            w01Var.j();
                            w01Var.w();
                            return;
                        }
                        return;
                    }
                    if (t01Var.b >= 1 && !d11Var.c.contains(t01Var.a)) {
                        hashSet.add(t01Var.a);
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
                d11Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(d11Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(d11Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                w01Var = f11Var.d;
                ArrayList arrayList112 = w01Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = w01Var.H;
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
                it2 = w01Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (w01Var.c != 2) {
                }
                break;
            case 26:
                a();
                return;
            case 27:
                ((o01) this.b).b((n01) this.c);
                return;
            case 28:
                ArrayList arrayList15 = (ArrayList) this.b;
                LongSparseArray longSparseArray = (LongSparseArray) this.c;
                n2e.c.addAll(0, arrayList15);
                for (int i20 = 0; i20 < longSparseArray.size(); i20++) {
                    n2e.d.put(longSparseArray.keyAt(i20), (m11) longSparseArray.valueAt(i20));
                }
                n2e.b = true;
                n2e.a = false;
                ArrayList arrayList16 = n2e.e;
                if (arrayList16 != null) {
                    int size11 = arrayList16.size();
                    while (i9 < size11) {
                        Object obj9 = arrayList16.get(i9);
                        i9++;
                        ((fkc) obj9).a(arrayList15);
                    }
                    n2e.e = null;
                    return;
                }
                return;
            default:
                u31 u31Var = (u31) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                u31Var.o = true;
                y21 y21Var = u31Var.e;
                if (y21Var instanceof z21) {
                    z21 z21Var = (z21) y21Var;
                    z21Var.b.setText(charSequence);
                    pl.R3(z21Var.d, false, false);
                    pl.R3(z21Var.b, true, false);
                }
                u31Var.i(true);
                return;
        }
    }
}
