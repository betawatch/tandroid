// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xx3(y74 y74Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 12;
        this.b = y74Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        xx3 xx3Var;
        Object obj;
        int i;
        int i2;
        sde sdeVar;
        ArrayList arrayList;
        pc4 pc4Var;
        TLRPC.Document document;
        byte b = 5;
        int i3 = 0;
        switch (this.a) {
            case 0:
                by3 by3Var = (by3) this.b;
                ArrayList arrayList2 = by3Var.y;
                ArrayList arrayList3 = by3Var.x;
                if (by3Var.r != 0) {
                    yuc yucVar = new yuc();
                    yucVar.msg_id = by3Var.r;
                    yucVar.emoticon = by3Var.w;
                    yucVar.interaction = new nub();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList2.get(i4)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList3.get(i4)).longValue() / 1000.0f);
                            jSONArray.put(i4, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        yucVar.interaction.data = jSONObject.toString();
                        lfe lfeVar = new lfe();
                        long j = by3Var.N;
                        if (j != 0) {
                            lfeVar.top_msg_id = (int) j;
                            lfeVar.flags |= 1;
                        }
                        lfeVar.action = yucVar;
                        lfeVar.peer = gg7.w1(by3Var.b).n1(by3Var.M);
                        ConnectionsManager.getInstance(by3Var.b).sendRequest(lfeVar, null);
                        by3Var.r = 0;
                        by3Var.w = null;
                        by3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        by3Var.r = 0;
                        xx3Var = null;
                        by3Var.w = null;
                        by3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        qe4.g(e, true);
                    }
                }
                xx3Var = null;
                by3Var.H = xx3Var;
                return;
            case 1:
                w28 w28Var = (w28) this.b;
                c41.e();
                gq8 gq8Var = new gq8((e) new wv0(w28Var), 14, false);
                gq8Var.setOnDismissListener(new j5((byte) 6));
                gq8Var.show();
                return;
            case 2:
                ((my3) this.b).F();
                return;
            case 3:
                ty3 ty3Var = (ty3) this.b;
                ArrayList arrayList4 = ty3Var.w;
                ArrayList arrayList5 = ty3Var.s;
                uy3 uy3Var = ty3Var.R;
                fz3 fz3Var = uy3Var.s;
                int i5 = fz3.B1;
                cw6 e0 = cw6.e0(fz3Var.a);
                String str = ty3Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (uy3Var.a == 1 && wx3.d(ty3Var.L)) {
                        gce gceVar = new gce();
                        gceVar.emoticon = ty3Var.L;
                        gceVar.hash = 0L;
                        ConnectionsManager.getInstance(fz3Var.a).sendRequest(gceVar, new sy3(ty3Var, str, (byte) 0));
                        return;
                    }
                    String[] H0 = pm.H0();
                    String[] strArr = ty3Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        cw6.e0(fz3Var.a).P(H0, false);
                    }
                    ty3Var.N = H0;
                    e0.Y(H0, ty3Var.L, false, new qu2((Object) ty3Var, (Object) str, (Object) e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList k0 = e0.k0(7, false);
                ty3Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                ty3Var.H.clear();
                ty3Var.n.clear();
                ty3Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(k0);
                ty3Var.y = k0.size() + ty3Var.y;
                ty3Var.M = ty3Var.L;
                ty3Var.f();
                ky3 ky3Var = uy3Var.b;
                int i6 = ky3.r3;
                ky3Var.I1(0, 0);
                uy3Var.f.c(false);
                uy3Var.e.n(false);
                return;
            case 4:
                yy3 yy3Var = (yy3) ((u) this.b).b;
                if (yy3Var.n) {
                    return;
                }
                yy3Var.r.setVisibility(8);
                return;
            case 5:
                cz3 cz3Var = (cz3) ((bz3) this.b).b;
                ArrayList arrayList6 = cz3Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                cz3Var.l.f(true, 0.0f);
                int i7 = cz3Var.k + 1;
                cz3Var.k = i7;
                if (i7 > arrayList6.size() - 1) {
                    cz3Var.k = 0;
                }
                l89 l89Var = cz3Var.j;
                l89Var.e((p99) arrayList6.get(cz3Var.k));
                cz3Var.j = cz3Var.i;
                cz3Var.i = l89Var;
                cz3Var.p.invalidate();
                return;
            case 6:
                ((h04) this.b).a(true, true);
                return;
            case 7:
                f24 f24Var = (f24) this.b;
                if (f24Var.e0.getEmojiView() != null) {
                    w34 emojiView = f24Var.e0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = pz3.a;
                        int i8 = sparseIntArray.get(8);
                        if (i8 > 0) {
                            emojiView.T.I0();
                            emojiView.U(i8);
                            emojiView.D(i8, pm.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 8:
                y24 y24Var = (y24) this.b;
                z24 z24Var = y24Var.a;
                if (z24Var.J.c0.J) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                z24Var.J.c0.d(true);
                z24Var.F(new ly3(y24Var, arrayList7, b), arrayList7, true);
                return;
            case 9:
                s24 s24Var = (s24) this.b;
                s24Var.x.f = true;
                s24Var.a(true);
                return;
            case 10:
                pm.U3(((o14) this.b).h, true, true);
                return;
            case 11:
                e84 e84Var = (e84) this.b;
                dx4 dx4Var = e84Var.C;
                Context context = e84Var.e;
                String str2 = pjf.a;
                int generateAudioSessionId = f20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                dx4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((zjb) dx4Var.c).a.getLooper()) {
                    obj = dx4Var.e;
                } else {
                    a7i.q(myLooper == ((zjb) dx4Var.b).a.getLooper());
                    obj = dx4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    dx4Var.f = valueOf;
                    rf0 rf0Var = new rf0(dx4Var, valueOf, (byte) 0);
                    zjb zjbVar = (zjb) dx4Var.c;
                    if (zjbVar.a.getLooper().getThread().isAlive()) {
                        zjbVar.f(rf0Var);
                    }
                    zjb zjbVar2 = e84Var.l.h;
                    yjb b2 = zjbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = zjbVar2.a;
                    Message message = b2.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b2.a();
                    return;
                }
                return;
            case 12:
                e84 e84Var2 = ((y74) this.b).a;
                e84Var2.t1(null);
                e84Var2.g1(0, 0);
                return;
            case 13:
                wl8 wl8Var = (wl8) this.b;
                try {
                    synchronized (wl8Var) {
                    }
                    try {
                        wl8Var.a.d(wl8Var.c, wl8Var.d);
                        wl8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        wl8Var.a(true);
                        throw th;
                    }
                } catch (n74 e2) {
                    log.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    une.c(e2);
                    return;
                }
            case 14:
                new zta(((ho2) this.b).getContext()).show();
                return;
            case 15:
                v94 v94Var = (v94) this.b;
                ((pmf) v94Var.a).f(new t94(v94Var, b), true);
                return;
            case 16:
                int i9 = 0;
                ia4 ia4Var = (ia4) this.b;
                LongSparseArray longSparseArray = ia4Var.c;
                while (longSparseArray.size() > 0) {
                    int i10 = i9;
                    long keyAt = longSparseArray.keyAt(i10);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(i10);
                    longSparseArray.removeAt(i10);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    ia4Var.d.addAll(arrayList8);
                    sbf sbfVar = new sbf((Object) ia4Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        sbfVar.a(new ArrayList());
                    } else {
                        wi7 c0 = wi7.c0(ia4Var.a);
                        c0.a.b(new ov2(c0, arrayList8, sbfVar, (byte) 23));
                    }
                    i9 = 0;
                }
                longSparseArray.clear();
                return;
            case 17:
                mc4 mc4Var = (mc4) this.b;
                mc4Var.a(mc4Var.O);
                return;
            case 18:
                ((nc4) this.b).b();
                return;
            case 19:
                ((mo6) this.b).q();
                return;
            case 20:
                String str3 = "feed.likePost";
                yc4 yc4Var = (yc4) this.b;
                HashMap hashMap2 = yc4Var.c;
                ud3 ud3Var = yc4Var.a;
                String str4 = ud3Var.a;
                ArrayList arrayList9 = yc4Var.b;
                yc4Var.h = false;
                yc4Var.g = false;
                if (yc4Var.f) {
                    return;
                }
                yc4Var.c();
                int i11 = zhf.w0;
                for (int i12 = 0; i12 < 4; i12++) {
                    if (str4.equals(sc4.i(i12))) {
                        i11 = i12;
                    }
                }
                int g = sc4.g(i11);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    vc4 vc4Var = (vc4) it.next();
                    int i13 = g - vc4Var.j;
                    Integer num = vc4Var.i;
                    if (i13 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        vc4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(vc4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    yc4Var.d();
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                int size2 = arrayList9.size();
                int i14 = 0;
                while (i14 < size2) {
                    Object obj2 = arrayList9.get(i14);
                    i14++;
                    vc4 vc4Var2 = (vc4) obj2;
                    int i15 = size2;
                    (hashMap2.containsKey(Long.valueOf(vc4Var2.c)) ? arrayList11 : arrayList10).add(vc4Var2);
                    size2 = i15;
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(yc4Var.j, arrayList10.size());
                for (int i16 = 0; i16 < min; i16++) {
                    vc4 vc4Var3 = (vc4) arrayList9.get(i16);
                    if (vc4Var3.g.equals("feed.likePost") || vc4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i16);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                yc4Var.f = true;
                int i17 = yc4Var.k + 1;
                yc4Var.k = i17;
                ug ugVar = new ug(yc4Var, i17, arrayList12, b);
                int i18 = -1;
                for (int i19 = 0; i19 < 4; i19++) {
                    if (str4.equals(sc4.i(i19))) {
                        i18 = i19;
                    }
                }
                if (i18 >= 0) {
                    sde sdeVar2 = new sde();
                    sdeVar2.events = new ArrayList<>();
                    int size3 = arrayList12.size();
                    int i20 = 0;
                    while (i20 < size3) {
                        Object obj3 = arrayList12.get(i20);
                        i20++;
                        vc4 vc4Var4 = (vc4) obj3;
                        int i21 = size3;
                        long j2 = vc4Var4.a;
                        tc4 tc4Var = vc4Var4.f;
                        i2 = i3;
                        int i22 = vc4Var4.d;
                        String str5 = str3;
                        i = i17;
                        h4c j3 = sc4.j(i18, j2, vc4Var4.b, vc4Var4.k, vc4Var4.l);
                        if (j3 == null) {
                            sc4.e.postRunnable(new rc4(ugVar, (byte) 1), 0L);
                        } else {
                            if (vc4Var4.g.equals(str5) || vc4Var4.g.equals("feed.dislikePost")) {
                                f6e f6eVar = new f6e();
                                z5e z5eVar = new z5e();
                                z5eVar.peer = j3;
                                f6eVar.peer = j3;
                                z5eVar.msg_id = i22;
                                f6eVar.msg_id = i22;
                                sdeVar = z5eVar;
                                if (vc4Var4.g.equals(str5)) {
                                    sdeVar = f6eVar;
                                }
                                arrayList = arrayList12;
                                int[] iArr = {i2};
                                int i23 = i18;
                                pm.h3(new rg((Object) ud3Var, (Object) iArr, i23, (Object) sdeVar, (Object) ugVar, (Object) arrayList, (byte) 6));
                                pc4Var = new pc4((byte) 1, i23, iArr);
                                sc4.e.postRunnable(new jt6((Object) yc4Var, i, (Object) pc4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            i1c i1cVar = new i1c();
                            i1cVar.peer = j3;
                            i1cVar.msg_id = i22;
                            i1cVar.action = vc4Var4.g;
                            i1cVar.surface = vc4Var4.e;
                            i1cVar.flags = 96;
                            if (tc4Var != null) {
                                String str6 = tc4Var.c;
                                int i24 = str6 != null ? 4 : i2;
                                Long l = tc4Var.a;
                                i1cVar.flags = 96 | i24 | (l != null ? 3 : i2);
                                i1cVar.recommendation_id = l != null ? l.longValue() : 0L;
                                i1cVar.recommendation_rank = tc4Var.b;
                                i1cVar.recommendation_role = str6;
                            }
                            String str7 = vc4Var4.h;
                            if (str7 != null) {
                                i1cVar.flags |= 8;
                                i1cVar.kind = str7;
                            }
                            Integer num2 = vc4Var4.i;
                            if (num2 != null) {
                                i1cVar.flags |= 16;
                                i1cVar.duration_ms = num2.intValue();
                            }
                            i1cVar.event_time = vc4Var4.j;
                            i1cVar.random_id = vc4Var4.c;
                            sdeVar2.events.add(i1cVar);
                            str3 = str5;
                            size3 = i21;
                            i3 = i2;
                            i17 = i;
                        }
                    }
                    i = i17;
                    i2 = i3;
                    sdeVar = sdeVar2;
                    arrayList = arrayList12;
                    int[] iArr2 = {i2};
                    int i232 = i18;
                    pm.h3(new rg((Object) ud3Var, (Object) iArr2, i232, (Object) sdeVar, (Object) ugVar, (Object) arrayList, (byte) 6));
                    pc4Var = new pc4((byte) 1, i232, iArr2);
                    sc4.e.postRunnable(new jt6((Object) yc4Var, i, (Object) pc4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                sc4.e.postRunnable(new rc4(ugVar, false ? 1 : 0), 0L);
                i = i17;
                arrayList = arrayList12;
                pc4Var = null;
                sc4.e.postRunnable(new jt6((Object) yc4Var, i, (Object) pc4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 21:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 22:
                ye4 ye4Var = (ye4) this.b;
                ye4Var.c();
                try {
                    ye4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ye4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 23:
                c1d c1dVar = (c1d) this.b;
                ArrayList arrayList13 = ave.F;
                int size4 = arrayList13.size();
                for (int i25 = 0; i25 < size4; i25++) {
                    c1d c1dVar2 = ((zue) arrayList13.get(i25)).J;
                    if (c1dVar2 != null && c1dVar2.id == c1dVar.id) {
                        TLRPC.Document document2 = c1dVar2.document;
                        if (document2 == null || (document = c1dVar.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        ave.x1(true, false);
                        return;
                    }
                }
                return;
            case 24:
                hg4 hg4Var = (hg4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) hg4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 25:
                ((zg4) this.b).q0(true);
                return;
            case 26:
                ((yg4) this.b).a.getBackground().setState(new int[0]);
                return;
            case 27:
                qi4 qi4Var = (qi4) ((pi4) this.b).g;
                ArrayList arrayList14 = qi4Var.h;
                if (zhf.h(zhf.w0).p()) {
                    return;
                }
                int i26 = 0;
                while (i26 < arrayList14.size()) {
                    if (((mi4) arrayList14.get(i26)).e && i26 != 0) {
                        st stVar = qi4Var.M;
                        qi4 qi4Var2 = (qi4) stVar.e;
                        ArrayList arrayList15 = qi4Var2.h;
                        SparseIntArray sparseIntArray2 = qi4Var2.p0;
                        int size5 = arrayList15.size();
                        if (i26 >= 0 && i26 < size5) {
                            ArrayList V0 = gg7.w1(zhf.w0).V0();
                            int i27 = sparseIntArray2.get(i26);
                            int i28 = ((mi4) arrayList15.get(i26)).a;
                            for (int i29 = i26 - 1; i29 >= 0; i29--) {
                                sparseIntArray2.put(i29 + 1, sparseIntArray2.get(i29));
                            }
                            mf7 mf7Var = (mf7) V0.remove(i26);
                            mf7Var.f = 0;
                            V0.add(0, mf7Var);
                            sparseIntArray2.put(0, i27);
                            arrayList15.add(0, (mi4) arrayList15.remove(i26));
                            ((mi4) arrayList15.get(0)).a = i28;
                            for (int i30 = 0; i30 <= i26; i30++) {
                                ((mi4) arrayList15.get(i30)).a = i30;
                                ((mf7) V0.get(i30)).f = i30;
                            }
                            int i31 = 0;
                            while (i31 <= i26) {
                                if (qi4Var2.O == i31) {
                                    int i32 = i31 == i26 ? 0 : i31 + 1;
                                    qi4Var2.P = i32;
                                    qi4Var2.O = i32;
                                }
                                if (qi4Var2.v0 == i31) {
                                    int i33 = i31 == i26 ? 0 : i31 + 1;
                                    qi4Var2.w0 = i33;
                                    qi4Var2.v0 = i33;
                                }
                                i31++;
                            }
                            stVar.j(i26, 0);
                            qi4Var2.N.p0(((mi4) arrayList15.get(i26)).a, i28);
                            qi4Var2.o();
                            qi4Var2.H = true;
                            qi4Var2.J.setItemAnimator(qi4Var2.x0);
                        }
                        qi4Var.J.B0(0);
                        qi4Var.g();
                        return;
                    }
                    i26++;
                }
                return;
            case 28:
                hj4 hj4Var = (hj4) this.b;
                pm.r(hj4Var.r0);
                hj4Var.a.a(false, true);
                return;
            default:
                hj4 hj4Var2 = (hj4) ((qo2) this.b).b;
                hj4Var2.h(hj4Var2.I, hj4Var2.J, hj4Var2.L, hj4Var2.K, hj4Var2.H, hj4Var2.N, hj4Var2.x, false);
                return;
        }
    }

    public /* synthetic */ xx3(o84 o84Var, wl8 wl8Var) {
        this.a = (byte) 13;
        this.b = wl8Var;
    }

    public /* synthetic */ xx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
