// default package

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.text.TextUtils;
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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class y20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y20(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        y50 y50Var = (y50) this.b;
        File file = (File) this.c;
        synchronized (y50Var.m) {
            int i = 0;
            while (true) {
                int size = y50Var.m.size();
                ArrayList arrayList = y50Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        y50Var.h.b("temporary file deletion failed: " + file2.getName());
                    }
                    i++;
                } else {
                    arrayList.clear();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[LOOP:1: B:34:0x007a->B:35:0x007c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013c A[LOOP:5: B:79:0x013a->B:80:0x013c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        i20 i20Var;
        int i;
        int i2;
        hy0 hy0Var;
        kx0 kx0Var;
        TL_bots.BotInfo botInfo;
        TL_bots.botAppSettings botappsettings;
        int size;
        int i3;
        Iterator it;
        int size2;
        int i4;
        int size3;
        int i5;
        q21 q21Var;
        int size4;
        int i6;
        int size5;
        int i7;
        int size6;
        Iterator it2;
        int i8;
        HashMap hashMap;
        boolean z;
        boolean z2;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                fw2 fw2Var = (fw2) this.c;
                z20.a = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                fw2Var.e();
                return;
            case 1:
                a();
                return;
            case 2:
                y50 y50Var = (y50) this.b;
                Throwable th = (Throwable) this.c;
                y50Var.getClass();
                y50Var.h(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                return;
            case 3:
                sa7 sa7Var = (sa7) this.b;
                String str = (String) this.c;
                f60 f60Var = (f60) sa7Var.c;
                String str2 = ghe.a;
                ff3 ff3Var = ((nd4) f60Var).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1012, new ef3(U, str, (byte) 5));
                return;
            case 4:
                sa7 sa7Var2 = (sa7) this.b;
                yo2 yo2Var = (yo2) this.c;
                f60 f60Var2 = (f60) sa7Var2.c;
                String str3 = ghe.a;
                ((nd4) f60Var2).a.F.Y(yo2Var);
                return;
            case 5:
                x60 x60Var = (x60) this.b;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.c;
                if (x60Var.d == null || (i20Var = ((e70) x60Var.b.a).h) == null || audioDeviceInfo.equals((AudioDeviceInfo) i20Var.s)) {
                    return;
                }
                i20Var.s = audioDeviceInfo;
                Context context2 = (Context) i20Var.b;
                c20 c20Var = (c20) i20Var.w;
                List o = i20Var.o();
                tq9 tq9Var = f20.e;
                i20Var.p(f20.b(context2, context2.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c20Var, audioDeviceInfo, o));
                return;
            case 6:
                o1 o1Var = (o1) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                o90 o90Var = (o90) o1Var.b;
                if (arrayList.isEmpty()) {
                    return;
                }
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    o90Var.getMessagesController().c5(o90Var.h0() * 60, ((Long) arrayList.get(i9)).longValue());
                }
                if (o90Var.h0() > 0) {
                    w50.w(qo6.a0("AutodeleteTimerEnabledForChats", null, 2131753732, qo6.c0(o90Var.h0() * 60), qo6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size()))), x51.b0(o90Var), R.raw.fire_on, 36);
                    return;
                } else {
                    x51.b0(o90Var).Q(R.raw.fire_off, 36, qo6.a0("AutodeleteTimerDisabledForChats", null, 2131753733, qo6.G(arrayList.size(), "Chats", Integer.valueOf(arrayList.size())))).j();
                    return;
                }
            case 7:
                t35 t35Var = (t35) this.b;
                Object apply = ((md4) this.c).apply(t35Var.f);
                t35Var.f = apply;
                qg0 qg0Var = new qg0(t35Var, apply, (byte) 1);
                a1c a1cVar = (a1c) t35Var.c;
                if (a1cVar.a.getLooper().getThread().isAlive()) {
                    a1cVar.f(qg0Var);
                    return;
                }
                return;
            case 8:
                ((xi0) this.b).d.c(ake.a((Exception) this.c, -9223372036854775807L));
                return;
            case 9:
                hk0 hk0Var = (hk0) this.b;
                File file = (File) this.c;
                if (file == null) {
                    hk0Var.j = false;
                    e38.e().k(e38.Z4, new Object[0]);
                    return;
                }
                if (!TextUtils.isEmpty(hk0Var.d)) {
                    try {
                        new File(hk0Var.d).delete();
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                hk0Var.d = file.getAbsolutePath();
                hk0Var.f();
                hk0Var.k = 1.0f;
                hk0Var.j = false;
                e38.e().k(e38.Z4, new Object[0]);
                return;
            case 10:
                hm0 hm0Var = (hm0) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i10 = hm0Var.a;
                if (tLObject instanceof djc) {
                    hm0Var.b = System.currentTimeMillis();
                    djc djcVar = (djc) tLObject;
                    hm0Var.c = fm0.b(djcVar);
                    kq7.w1(i10).q4(djcVar.users, false);
                    at7.b0(i10).r1(djcVar.users, null, true, true);
                    SharedPreferences.Editor edit = kq7.w1(i10).d4.edit();
                    edit.putLong("bday_check", hm0Var.b);
                    gm0 gm0Var = new gm0();
                    gm0Var.a = djcVar.contacts;
                    SerializedData serializedData = new SerializedData(gm0Var.getObjectSize());
                    gm0Var.serializeToStream(serializedData);
                    edit.putString("bday_contacts", Utilities.f(serializedData.toByteArray()));
                    edit.apply();
                    e38.f(i10).k(e38.p5, new Object[0]);
                    hm0Var.e = false;
                    return;
                }
                return;
            case 11:
                at7 at7Var = (at7) this.b;
                qhe qheVar = (qhe) this.c;
                HashMap i0 = at7Var.i0();
                if (i0.isEmpty()) {
                    return;
                }
                an.h3(new th(qheVar, i0, (byte) 1));
                return;
            case 12:
                ((vka) this.b).a((ArrayList) this.c);
                return;
            case 13:
                ((oq0) this.b).a((TLRPC.TL_error) this.c);
                return;
            case 14:
                ((ee5) this.b).a((ArrayList) this.c);
                return;
            case 15:
                q51 I = x51.b0((rx1) this.b).I(R.raw.stars_send, qo6.M0(2131744545, null), an.X2(qo6.H(',', "StarsGiveawaySentPopupInfo", (int) ((TL_stars.TL_starsGiveawayOption) this.c).stars)));
                I.j = 5000;
                I.k(true);
                return;
            case 16:
                e38.f(mfe.w0).k(e38.Y2, ((vq0) this.b).V1, Boolean.TRUE, (TL_stories.PrepaidGiveaway) this.c);
                return;
            case 17:
                fr0 fr0Var = (fr0) this.b;
                opc opcVar = (opc) this.c;
                fr0Var.X = opcVar;
                if (opcVar != null) {
                    fr0Var.getMessagesController().I0().b(fr0Var.V, fr0Var.X, new xq0(fr0Var, (byte) 0));
                }
                fr0Var.l0.animate().cancel();
                fr0Var.l0.animate().alpha(0.0f).setDuration(100L).setStartDelay(0L).setListener(new g0(fr0Var, (byte) 25));
                fr0Var.Q0(true);
                fr0Var.R0(true);
                fr0Var.P0(null);
                return;
            case 18:
                cu0 cu0Var = (cu0) this.b;
                String str4 = (String) this.c;
                ArrayList arrayList2 = cu0Var.f;
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                    } else if (!TextUtils.equals(((zob) arrayList2.get(i11)).E, str4)) {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    cu0Var.r.f(str4.hashCode(), i11 + 1);
                    return;
                }
                return;
            case 19:
                yv0 yv0Var = (yv0) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i12 = yv0Var.a;
                ArrayList arrayList3 = yv0Var.e;
                yv0Var.i = 0;
                if (tLObject2 instanceof boc) {
                    boc bocVar = (boc) tLObject2;
                    kq7.w1(i12).q4(bocVar.users, false);
                    if (yv0Var.c <= 0) {
                        arrayList3.clear();
                    }
                    yv0Var.c = bocVar.count;
                    arrayList3.addAll(bocVar.connected_bots);
                    yv0Var.d = bocVar.connected_bots.isEmpty() || arrayList3.size() >= yv0Var.c;
                    i = 1;
                } else {
                    i = 1;
                    yv0Var.h = true;
                    yv0Var.d = true;
                }
                yv0Var.g = false;
                e38 f = e38.f(i12);
                Object[] objArr = new Object[i];
                objArr[0] = Long.valueOf(yv0Var.b);
                f.k(e38.S3, objArr);
                return;
            case 20:
                zv0 zv0Var = (zv0) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                int i13 = zv0Var.a;
                ArrayList arrayList4 = zv0Var.e;
                if (tLObject3 instanceof dpc) {
                    dpc dpcVar = (dpc) tLObject3;
                    kq7.w1(i13).q4(dpcVar.users, false);
                    if (zv0Var.c <= 0) {
                        arrayList4.clear();
                    }
                    zv0Var.c = dpcVar.count;
                    arrayList4.addAll(dpcVar.suggested_bots);
                    zv0Var.j = dpcVar.next_offset;
                    zv0Var.d = dpcVar.suggested_bots.isEmpty() || arrayList4.size() >= zv0Var.c;
                    i2 = 1;
                } else {
                    i2 = 1;
                    zv0Var.i = true;
                    zv0Var.d = true;
                }
                zv0Var.h = false;
                e38 f2 = e38.f(i13);
                Object[] objArr2 = new Object[i2];
                objArr2[0] = Long.valueOf(zv0Var.b);
                f2.k(e38.R3, objArr2);
                return;
            case 21:
                hy0 hy0Var2 = (hy0) this.b;
                ey0 ey0Var = (ey0) this.c;
                or0 or0Var = hy0Var2.n0;
                or0Var.f = true;
                or0Var.i();
                hy0Var2.s(ey0Var);
                return;
            case 22:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                if (botWebViewContainer$BotWebViewProxy == null || (hy0Var = botWebViewContainer$BotWebViewProxy.a) == null || (kx0Var = hy0Var.c) == null) {
                    return;
                }
                kx0Var.f(arrayList5);
                return;
            case 23:
                nz0 nz0Var = (nz0) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (userFull == null || (botInfo = userFull.bot_info) == null || (botappsettings = botInfo.app_settings) == null) {
                    return;
                }
                nz0Var.g(botappsettings, true);
                return;
            case 24:
                nz0 nz0Var2 = (nz0) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (nz0Var2.h0) {
                    return;
                }
                if (tL_error != null) {
                    nz0Var2.m(false);
                    return;
                } else {
                    an.i3(nz0Var2.y0, 60000L);
                    return;
                }
            case 25:
                nz0 nz0Var3 = (nz0) this.b;
                q51 Q = new x51(nz0Var3.u0, nz0Var3.J).Q(R.raw.contact_check, 36, an.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                return;
            case 26:
                q21 q21Var2 = (q21) this.b;
                g21 g21Var = (g21) this.c;
                if (q21Var2.d.get(Long.valueOf(g21Var.a)) == g21Var && g21Var.h == null && q21Var2.c == 2) {
                    q21Var2.p(g21Var);
                    return;
                }
                return;
            case 27:
                q21 q21Var3 = (q21) this.b;
                l21 l21Var = (l21) this.c;
                if (q21Var3.P.contains(l21Var)) {
                    q21Var3.q(l21Var);
                    return;
                }
                return;
            case 28:
                z21 z21Var = (z21) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                x21 x21Var = z21Var.i;
                x21Var.getClass();
                ArrayList arrayList7 = new ArrayList(arrayList6);
                Collections.sort(arrayList7, new wa((byte) 10));
                HashSet hashSet = new HashSet();
                int size7 = arrayList7.size();
                int i14 = 0;
                while (i14 < size7) {
                    Object obj = arrayList7.get(i14);
                    i14++;
                    n21 n21Var = (n21) obj;
                    if (hashSet.size() >= 4) {
                        HashSet hashSet2 = new HashSet();
                        size = arrayList6.size();
                        i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList6.get(i3);
                            i3++;
                            hashSet2.add(((n21) obj2).a);
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str5 = (String) it.next();
                            if (!x21Var.d.contains(str5)) {
                                Long l = (Long) x21Var.g.get(str5);
                                x21Var.i.put(str5, Long.valueOf(l != null ? l.longValue() + 1 : Long.MIN_VALUE));
                                x21Var.j.remove(str5);
                            }
                        }
                        x21Var.d = hashSet;
                        ArrayList arrayList8 = new ArrayList(x21Var.b.keySet());
                        size2 = arrayList8.size();
                        i4 = 0;
                        while (i4 < size2) {
                            Object obj3 = arrayList8.get(i4);
                            i4++;
                            String str6 = (String) obj3;
                            if (!hashSet.contains(str6)) {
                                boolean contains = hashSet2.contains(str6);
                                HashSet hashSet3 = x21Var.j;
                                if (contains) {
                                    hashSet3.add(str6);
                                } else {
                                    hashSet3.remove(str6);
                                    x21Var.h.remove(str6);
                                    x21Var.i.remove(str6);
                                    x21Var.e(str6);
                                }
                            }
                        }
                        ArrayList arrayList9 = new ArrayList(x21Var.g.keySet());
                        size3 = arrayList9.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj4 = arrayList9.get(i5);
                            i5++;
                            String str7 = (String) obj4;
                            if (!hashSet2.contains(str7)) {
                                x21Var.g.remove(str7);
                            }
                        }
                        q21Var = z21Var.d;
                        ArrayList arrayList10 = q21Var.P;
                        HashMap hashMap2 = new HashMap();
                        ArrayList arrayList11 = q21Var.H;
                        size4 = arrayList11.size();
                        i6 = 0;
                        while (i6 < size4) {
                            Object obj5 = arrayList11.get(i6);
                            i6++;
                            n21 n21Var2 = (n21) obj5;
                            hashMap2.put(n21Var2.a, Integer.valueOf(n21Var2.b));
                        }
                        arrayList11.clear();
                        arrayList11.addAll(arrayList6);
                        size5 = arrayList11.size();
                        i7 = 0;
                        while (i7 < size5) {
                            Object obj6 = arrayList11.get(i7);
                            i7++;
                            n21 n21Var3 = (n21) obj6;
                            Integer num = (Integer) hashMap2.get(n21Var3.a);
                            if (num != null && n21Var3.b > num.intValue()) {
                                String str8 = n21Var3.a;
                                f21 f21Var = q21Var.a;
                                int indexOf = arrayList11.indexOf(q21Var.l(str8));
                                if (indexOf >= 0) {
                                    int i15 = q21Var.h()[indexOf];
                                    ArrayList arrayList12 = new ArrayList();
                                    k21 k21Var = q21Var.L;
                                    if (k21Var != null && k21Var.b > f21Var.h()) {
                                        arrayList12.add((m21) q21Var.L.e);
                                    }
                                    arrayList12.addAll(q21Var.G);
                                    int size8 = arrayList12.size();
                                    int i16 = 0;
                                    while (i16 < size8) {
                                        Object obj7 = arrayList12.get(i16);
                                        i16++;
                                        m21 m21Var = (m21) obj7;
                                        ArrayList arrayList13 = m21Var.f;
                                        boolean z4 = z3;
                                        int size9 = arrayList13.size();
                                        int i17 = 0;
                                        while (i17 < size9) {
                                            Object obj8 = arrayList13.get(i17);
                                            i17++;
                                            int i18 = size5;
                                            p21 p21Var = (p21) obj8;
                                            HashMap hashMap3 = hashMap2;
                                            if (p21Var.a.equals(str8) && p21Var.c < i15) {
                                                l21 l21Var2 = new l21(m21Var, str8, p21Var.b, i15);
                                                arrayList10.add(l21Var2);
                                                q21Var.q(l21Var2);
                                            }
                                            size5 = i18;
                                            hashMap2 = hashMap3;
                                        }
                                        z3 = z4;
                                    }
                                    i8 = size5;
                                    hashMap = hashMap2;
                                    z = z3;
                                    StringBuilder p = g19.p("ceiling raised for ", str8, ": re-fetching ");
                                    p.append(arrayList10.size());
                                    p.append(" parts at q");
                                    p.append(i15);
                                    f21Var.a(p.toString());
                                    size5 = i8;
                                    z3 = z;
                                    hashMap2 = hashMap;
                                }
                            }
                            i8 = size5;
                            hashMap = hashMap2;
                            z = z3;
                            size5 = i8;
                            z3 = z;
                            hashMap2 = hashMap;
                        }
                        for (size6 = arrayList10.size() - 1; size6 >= 0; size6--) {
                            if (q21Var.l(((l21) arrayList10.get(size6)).b) == null) {
                                q21Var.f((l21) arrayList10.remove(size6));
                            }
                        }
                        it2 = q21Var.d.values().iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((g21) it2.next()).k.entrySet().iterator();
                            while (it3.hasNext()) {
                                o21 o21Var = (o21) ((Map.Entry) it3.next()).getValue();
                                if (q21Var.l(o21Var.a) == null) {
                                    q21Var.g(o21Var);
                                    it3.remove();
                                }
                            }
                        }
                        if (q21Var.c != 2) {
                            q21Var.j();
                            q21Var.w();
                            return;
                        }
                        return;
                    }
                    if (n21Var.b >= 1 && !x21Var.c.contains(n21Var.a)) {
                        hashSet.add(n21Var.a);
                    }
                }
                HashSet hashSet22 = new HashSet();
                size = arrayList6.size();
                i3 = 0;
                while (i3 < size) {
                }
                it = hashSet.iterator();
                while (it.hasNext()) {
                }
                x21Var.d = hashSet;
                ArrayList arrayList82 = new ArrayList(x21Var.b.keySet());
                size2 = arrayList82.size();
                i4 = 0;
                while (i4 < size2) {
                }
                ArrayList arrayList92 = new ArrayList(x21Var.g.keySet());
                size3 = arrayList92.size();
                i5 = 0;
                while (i5 < size3) {
                }
                q21Var = z21Var.d;
                ArrayList arrayList102 = q21Var.P;
                HashMap hashMap22 = new HashMap();
                ArrayList arrayList112 = q21Var.H;
                size4 = arrayList112.size();
                i6 = 0;
                while (i6 < size4) {
                }
                arrayList112.clear();
                arrayList112.addAll(arrayList6);
                size5 = arrayList112.size();
                i7 = 0;
                while (i7 < size5) {
                }
                while (size6 >= 0) {
                }
                it2 = q21Var.d.values().iterator();
                while (it2.hasNext()) {
                }
                if (q21Var.c != 2) {
                }
                break;
            default:
                z21 z21Var2 = (z21) this.b;
                Runnable runnable = (Runnable) this.c;
                synchronized (z21Var2.g) {
                    z2 = z21Var2.h;
                }
                if (z2) {
                    return;
                }
                runnable.run();
                return;
        }
    }
}
