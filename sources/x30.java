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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        g11 g11Var = (g11) this.b;
        Runnable runnable = (Runnable) this.c;
        synchronized (g11Var.g) {
            z = g11Var.h;
        }
        if (z) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8 A[LOOP:3: B:39:0x00b6->B:40:0x00b8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0178 A[LOOP:7: B:84:0x0176->B:85:0x0178, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0199  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        u00 u00Var;
        int i;
        int i2;
        qw0 qw0Var;
        uv0 uv0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        x01 x01Var;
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
                h40 h40Var = (h40) this.b;
                Throwable th = (Throwable) this.c;
                h40Var.getClass();
                h40Var.g(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 1:
                h40 h40Var2 = (h40) this.b;
                File file = (File) this.c;
                synchronized (h40Var2.m) {
                    while (true) {
                        int size7 = h40Var2.m.size();
                        ArrayList arrayList = h40Var2.m;
                        if (i9 < size7) {
                            File file2 = (File) arrayList.get(i9);
                            if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                                h40Var2.h.b("temporary file deletion failed: " + file2.getName());
                            }
                            i9++;
                        } else {
                            arrayList.clear();
                        }
                    }
                }
                return;
            case 2:
                nz6 nz6Var = (nz6) this.b;
                String str = (String) this.c;
                o40 o40Var = (o40) nz6Var.c;
                String str2 = ifc.a;
                mb3 mb3Var = ((q74) o40Var).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1012, new lb3(U, str, (byte) 1));
                return;
            case 3:
                nz6 nz6Var2 = (nz6) this.b;
                wl2 wl2Var = (wl2) this.c;
                o40 o40Var2 = (o40) nz6Var2.c;
                String str3 = ifc.a;
                ((q74) o40Var2).a.F.w(wl2Var);
                return;
            case 4:
                f50 f50Var = (f50) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (f50Var.d == null || (u00Var = ((m50) f50Var.b.b).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) u00Var.s)) {
                    return;
                }
                u00Var.s = audioDeviceInfo;
                Context context = (Context) u00Var.b;
                o00 o00Var = (o00) u00Var.w;
                List k = u00Var.k();
                bc9 bc9Var = r00.e;
                u00Var.l(r00.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), o00Var, audioDeviceInfo, k));
                return;
            case 5:
                p1 p1Var = (p1) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                w70 w70Var = (w70) p1Var.b;
                if (arrayList2.isEmpty()) {
                    return;
                }
                for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                    w70Var.getMessagesController().W4(w70Var.Z() * 60, ((Long) arrayList2.get(i10)).longValue());
                }
                if (w70Var.Z() > 0) {
                    b10.v(nd6.a0("AutodeleteTimerEnabledForChats", null, 2131753739, nd6.c0(w70Var.Z() * 60), nd6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size()))), d41.b0(w70Var), R.raw.fire_on, 36);
                    return;
                } else {
                    d41.b0(w70Var).Q(R.raw.fire_off, 36, nd6.a0("AutodeleteTimerDisabledForChats", null, 2131753740, nd6.G(arrayList2.size(), "Chats", Integer.valueOf(arrayList2.size())))).j();
                    return;
                }
            case 6:
                sv4 sv4Var = (sv4) this.b;
                Object apply = ((p74) this.c).apply(sv4Var.f);
                sv4Var.f = apply;
                ze0 ze0Var = new ze0(sv4Var, apply, (byte) 1);
                xjb xjbVar = (xjb) sv4Var.c;
                if (xjbVar.a.getLooper().getThread().isAlive()) {
                    xjbVar.e(ze0Var);
                    return;
                }
                return;
            case 7:
                pi0 pi0Var = (pi0) this.b;
                File file3 = (File) this.c;
                if (file3 == null) {
                    pi0Var.j = false;
                    op7.e().k(op7.T4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(pi0Var.d)) {
                    try {
                        new File(pi0Var.d).delete();
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                pi0Var.d = file3.getAbsolutePath();
                pi0Var.f();
                pi0Var.k = 1.0f;
                pi0Var.j = false;
                op7.e().k(op7.T4, new Object[0]);
                return;
            case 8:
                pk0 pk0Var = (pk0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i11 = pk0Var.a;
                if (tLObject instanceof TL_account.contactBirthdays) {
                    pk0Var.b = System.currentTimeMillis();
                    TL_account.contactBirthdays contactbirthdays = (TL_account.contactBirthdays) tLObject;
                    pk0Var.c = nk0.b(contactbirthdays);
                    ye7.t1(i11).k4(contactbirthdays.users, false);
                    nh7.a0(i11).n1(contactbirthdays.users, null, true, true);
                    SharedPreferences.Editor edit = ye7.t1(i11).Y3.edit();
                    edit.putLong("bday_check", pk0Var.b);
                    ok0 ok0Var = new ok0();
                    ok0Var.a = contactbirthdays.contacts;
                    SerializedData serializedData = new SerializedData(ok0Var.getObjectSize());
                    ok0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    op7.f(i11).k(op7.j5, new Object[0]);
                    pk0Var.e = false;
                    return;
                }
                return;
            case 9:
                nh7 nh7Var = (nh7) this.b;
                rfc rfcVar = (rfc) this.c;
                HashMap h0 = nh7Var.h0();
                if (h0.isEmpty()) {
                    return;
                }
                hm.c3(new zg(rfcVar, h0, (byte) 1));
                return;
            case 10:
                ((i5a) this.b).a((ArrayList) this.c);
                return;
            case 11:
                ((to0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 12:
                ((i45) this.b).a((ArrayList) this.c);
                return;
            case 13:
                v31 I = d41.b0((zv1) this.b).I(R.raw.stars_send, nd6.M0(2131744717, null), hm.S2(nd6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 14:
                op7.f(aec.t0).k(op7.W2, ((ap0) this.b).W1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 15:
                lp0 lp0Var = (lp0) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                lp0Var.U = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    lp0Var.getMessagesController().H0().b(lp0Var.S, lp0Var.U, new cp0(lp0Var, (byte) 0));
                }
                lp0Var.i0.animate().cancel();
                lp0Var.i0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new h0(lp0Var, (byte) 23));
                lp0Var.I0(true);
                lp0Var.J0(true);
                lp0Var.H0(null);
                return;
            case 16:
                ks0 ks0Var = (ks0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList3 = ks0Var.f;
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList3.size()) {
                        i12 = -1;
                    } else if (!TextUtils.equals(((m8b) arrayList3.get(i12)).E, str4)) {
                        i12++;
                    }
                }
                if (i12 >= 0) {
                    ks0Var.r.e(str4.hashCode(), i12 + 1);
                    return;
                }
                return;
            case 17:
                hu0 hu0Var = (hu0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i13 = hu0Var.a;
                ArrayList arrayList4 = hu0Var.e;
                hu0Var.i = 0;
                if (tLObject2 instanceof TL_payments.connectedStarRefBots) {
                    TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject2;
                    ye7.t1(i13).k4(connectedstarrefbots.users, false);
                    if (hu0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    hu0Var.c = connectedstarrefbots.count;
                    arrayList4.addAll(connectedstarrefbots.connected_bots);
                    hu0Var.d = connectedstarrefbots.connected_bots.isEmpty() || arrayList4.size() >= hu0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    hu0Var.h = true;
                    hu0Var.d = true;
                }
                hu0Var.g = false;
                op7 f = op7.f(i13);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(hu0Var.b);
                f.k(op7.N3, objArr);
                return;
            case 18:
                iu0 iu0Var = (iu0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i14 = iu0Var.a;
                ArrayList arrayList5 = iu0Var.e;
                if (tLObject3 instanceof TL_payments.suggestedStarRefBots) {
                    TL_payments.suggestedStarRefBots suggestedstarrefbots = (TL_payments.suggestedStarRefBots) tLObject3;
                    ye7.t1(i14).k4(suggestedstarrefbots.users, false);
                    if (iu0Var.c <= 0) {
                        arrayList5.clear();
                    }
                    iu0Var.c = suggestedstarrefbots.count;
                    arrayList5.addAll(suggestedstarrefbots.suggested_bots);
                    iu0Var.j = suggestedstarrefbots.next_offset;
                    iu0Var.d = suggestedstarrefbots.suggested_bots.isEmpty() || arrayList5.size() >= iu0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    iu0Var.i = true;
                    iu0Var.d = true;
                }
                iu0Var.h = false;
                op7 f2 = op7.f(i14);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(iu0Var.b);
                f2.k(op7.M3, objArr2);
                return;
            case 19:
                qw0 qw0Var2 = (qw0) this.b;
                ow0 ow0Var = (ow0) this.c;
                up0 up0Var = qw0Var2.k0;
                up0Var.f = true;
                up0Var.i();
                qw0Var2.s(ow0Var);
                return;
            case 20:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (qw0Var = botWebViewContainer$BotWebViewProxy.a) == null || (uv0Var = qw0Var.c) == null) {
                    return;
                }
                uv0Var.f(arrayList6);
                return;
            case 21:
                wx0 wx0Var = (wx0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                wx0Var.g(botappsettings, true);
                return;
            case 22:
                wx0 wx0Var2 = (wx0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (wx0Var2.e0) {
                    return;
                }
                if (tL_error != null) {
                    wx0Var2.m(false);
                    return;
                } else {
                    hm.d3(wx0Var2.v0, 60000L);
                    return;
                }
            case 23:
                wx0 wx0Var3 = (wx0) this.b;
                v31 Q = new d41(wx0Var3.r0, wx0Var3.G).Q(R.raw.contact_check, 36, hm.S2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 24:
                x01 x01Var2 = (x01) this.b;
                n01 n01Var = (n01) this.c;
                if (x01Var2.d.get(Long.valueOf(n01Var.a)) == n01Var && n01Var.h == null && x01Var2.c == 2) {
                    x01Var2.p(n01Var);
                    return;
                }
                return;
            case 25:
                x01 x01Var3 = (x01) this.b;
                s01 s01Var = (s01) this.c;
                if (x01Var3.P.contains(s01Var)) {
                    x01Var3.q(s01Var);
                    return;
                }
                return;
            case 26:
                g11 g11Var = (g11) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                e11 e11Var = g11Var.i;
                e11Var.getClass();
                ArrayList arrayList8 = new ArrayList(arrayList7);
                Collections.sort(arrayList8, new ta((byte) 10));
                HashSet hashSet = new HashSet();
                int size8 = arrayList8.size();
                int i15 = 0;
                while (i15 < size8) {
                    Object obj = arrayList8.get(i15);
                    i15++;
                    u01 u01Var = (u01) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList7.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList7.get(i3);
                            i3++;
                            hashSet2.add(((u01) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!e11Var.d.contains(str5)) {
                                Long l = (Long) e11Var.g.get(str5);
                                e11Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                e11Var.j.remove(str5);
                            }
                        }
                        e11Var.d = hashSet;
                        ArrayList arrayList9 = new ArrayList(e11Var.b.keySet());
                        size2 = arrayList9.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList9.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = e11Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    e11Var.h.remove(str6);
                                    e11Var.i.remove(str6);
                                    e11Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList10 = new ArrayList(e11Var.g.keySet());
                        size3 = arrayList10.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList10.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                e11Var.g.remove(str7);
                            }
                        }
                        x01Var = g11Var.d;
                        ArrayList arrayList11 = x01Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList12 = x01Var.H;
                        size4 = arrayList12.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList12.get(i6);
                            i6++;
                            u01 u01Var2 = (u01) obj5;
                            hashMap2.put(u01Var2.a, Integer.valueOf(u01Var2.b));
                        }
                        arrayList12.clear();
                        arrayList12.addAll(arrayList7);
                        size5 = arrayList12.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList12.get(i7);
                            i7++;
                            u01 u01Var3 = (u01) obj6;
                            Integer num = (Integer) hashMap2.get(u01Var3.a);
                            if (num != null && u01Var3.b > num.intValue()) {
                                String str8 = u01Var3.a;
                                m01 m01Var = x01Var.a;
                                int indexOf = arrayList12.indexOf(x01Var.l(str8));
                                if (indexOf >= 0) {
                                    int i16 = x01Var.h()[indexOf];
                                    ArrayList arrayList13 = new ArrayList();
                                    r01 r01Var = x01Var.L;
                                    if (r01Var != null && r01Var.b > m01Var.h()) {
                                        arrayList13.add((t01) x01Var.L.e);
                                    }
                                    arrayList13.addAll(x01Var.G);
                                    int size9 = arrayList13.size();
                                    int i17 = i9;
                                    while (i17 < size9) {
                                        Object obj7 = arrayList13.get(i17);
                                        i17++;
                                        t01 t01Var = (t01) obj7;
                                        ArrayList arrayList14 = t01Var.f;
                                        boolean z3 = z2;
                                        int size10 = arrayList14.size();
                                        int i18 = 0;
                                        while (i18 < size10) {
                                            Object obj8 = arrayList14.get(i18);
                                            i18++;
                                            int i19 = size5;
                                            w01 w01Var = (w01) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (w01Var.a.equals(str8) && w01Var.c < i16) {
                                                s01 s01Var2 = new s01(t01Var, str8, w01Var.b, i16);
                                                arrayList11.add(s01Var2);
                                                x01Var.q(s01Var2);
                                            }
                                            size5 = i19;
                                            hashMap2 = hashMap3;
                                        }
                                        z2 = z3;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z2;
                                    StringBuilder p = um8.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList11.size());
                                    p.append(" parts at q");
                                    p.append(i16);
                                    m01Var.c(p.toString());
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
                            if (x01Var.l(((s01) arrayList11.get(size6)).b) == null) {
                                x01Var.f((s01) arrayList11.remove(size6));
                            }
                        }
                        it2 = x01Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((n01) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                v01 v01Var = (v01) ((Map.Entry) it3.next()).getValue();
                                if (x01Var.l(v01Var.a) == null) {
                                    x01Var.g(v01Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (x01Var.c != 2) {
                            x01Var.j();
                            x01Var.w();
                            return;
                        }
                        return;
                    }
                    if (u01Var.b >= 1 && !e11Var.c.contains(u01Var.a)) {
                        hashSet.add(u01Var.a);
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
                e11Var.d = hashSet;
                ArrayList arrayList92 = new ArrayList(e11Var.b.keySet());
                size2 = arrayList92.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList102 = new ArrayList(e11Var.g.keySet());
                size3 = arrayList102.size();
                i5 = 0;
                while (i5 < size3) {
                }
                x01Var = g11Var.d;
                ArrayList arrayList112 = x01Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList122 = x01Var.H;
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
                it2 = x01Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (x01Var.c != 2) {
                }
                break;
            case 27:
                a();
                return;
            case 28:
                ((p01) this.b).b((o01) this.c);
                return;
            default:
                ArrayList arrayList15 = (ArrayList) this.b;
                LongSparseArray longSparseArray = (LongSparseArray) this.c;
                dxd.c.addAll(0, arrayList15);
                for (int i20 = 0; i20 < longSparseArray.size(); i20++) {
                    dxd.d.put(longSparseArray.keyAt(i20), (n11) longSparseArray.valueAt(i20));
                }
                dxd.b = true;
                dxd.a = false;
                ArrayList arrayList16 = dxd.e;
                if (arrayList16 != null) {
                    int size11 = arrayList16.size();
                    while (i9 < size11) {
                        Object obj9 = arrayList16.get(i9);
                        i9++;
                        ((rfc) obj9).a(arrayList15);
                    }
                    dxd.e = null;
                    return;
                }
                return;
        }
    }
}
