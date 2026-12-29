// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.widget.ImageView;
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
import org.webrtc.EglBase;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xy3(z94 z94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 15;
        this.b = z94Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        xy3 xy3Var;
        Object obj;
        int i;
        r4e r4eVar;
        ArrayList arrayList;
        qe4 qe4Var;
        TLRPC.Document document;
        byte b = 5;
        switch (this.a) {
            case 0:
                ((EglBase.EglConnection) this.b).release();
                return;
            case 1:
                f21.u(((hz3) ((bw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 2:
                hz3 hz3Var = ((gz3) this.b).a;
                hz3Var.q1.setVisibility(4);
                hz3Var.p1.setVisibility(4);
                ImageView imageView = hz3Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 3:
                sz3 sz3Var = (sz3) this.b;
                ArrayList arrayList2 = sz3Var.y;
                ArrayList arrayList3 = sz3Var.x;
                if (sz3Var.r != 0) {
                    pqc pqcVar = new pqc();
                    pqcVar.msg_id = sz3Var.r;
                    pqcVar.emoticon = sz3Var.w;
                    pqcVar.interaction = new d0c();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("v", 1);
                        JSONArray jSONArray = new JSONArray();
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("i", ((Integer) arrayList2.get(i2)).intValue() + 1);
                            jSONObject2.put("t", ((Long) arrayList3.get(i2)).longValue() / 1000.0f);
                            jSONArray.put(i2, jSONObject2);
                        }
                        jSONObject.put("a", jSONArray);
                        pqcVar.interaction.data = jSONObject.toString();
                        k6e k6eVar = new k6e();
                        long j = sz3Var.N;
                        if (j != 0) {
                            k6eVar.top_msg_id = (int) j;
                            k6eVar.flags |= 1;
                        }
                        k6eVar.action = pqcVar;
                        k6eVar.peer = mk7.w1(sz3Var.b).n1(sz3Var.M);
                        ConnectionsManager.getInstance(sz3Var.b).sendRequest(k6eVar, null);
                        sz3Var.r = 0;
                        sz3Var.w = null;
                        sz3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        sz3Var.r = 0;
                        xy3Var = null;
                        sz3Var.w = null;
                        sz3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        ug4.g(e, true);
                    }
                }
                xy3Var = null;
                sz3Var.H = xy3Var;
                return;
            case 4:
                g78 g78Var = (g78) this.b;
                o41.e();
                dv8 dv8Var = new dv8((e) new hw0(g78Var), 14, false);
                dv8Var.setOnDismissListener(new h5((byte) 6));
                dv8Var.show();
                return;
            case 5:
                ((d04) this.b).F();
                return;
            case 6:
                k04 k04Var = (k04) this.b;
                ArrayList arrayList4 = k04Var.w;
                ArrayList arrayList5 = k04Var.s;
                l04 l04Var = k04Var.R;
                w04 w04Var = l04Var.s;
                int i3 = w04.B1;
                zz6 e0 = zz6.e0(w04Var.a);
                String str = k04Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (l04Var.a == 1 && oz3.d(k04Var.L)) {
                        f3e f3eVar = new f3e();
                        f3eVar.emoticon = k04Var.L;
                        f3eVar.hash = 0L;
                        ConnectionsManager.getInstance(w04Var.a).sendRequest(f3eVar, new j04(k04Var, str, (byte) 0));
                        return;
                    }
                    String[] H0 = nm.H0();
                    String[] strArr = k04Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        zz6.e0(w04Var.a).P(H0, false);
                    }
                    k04Var.N = H0;
                    e0.Y(H0, k04Var.L, false, new fw2((Object) k04Var, (Object) str, (Object) e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList k0 = e0.k0(7, false);
                k04Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                k04Var.H.clear();
                k04Var.n.clear();
                k04Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(k0);
                k04Var.y = k0.size() + k04Var.y;
                k04Var.M = k04Var.L;
                k04Var.f();
                b04 b04Var = l04Var.b;
                int i4 = b04.r3;
                b04Var.I1(0, 0);
                l04Var.f.c(false);
                l04Var.e.n(false);
                return;
            case 7:
                p04 p04Var = (p04) ((u) this.b).b;
                if (p04Var.n) {
                    return;
                }
                p04Var.r.setVisibility(8);
                return;
            case 8:
                t04 t04Var = (t04) ((s04) this.b).b;
                ArrayList arrayList6 = t04Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                t04Var.l.f(true, 0.0f);
                int i5 = t04Var.k + 1;
                t04Var.k = i5;
                if (i5 > arrayList6.size() - 1) {
                    t04Var.k = 0;
                }
                wd9 wd9Var = t04Var.j;
                wd9Var.e((af9) arrayList6.get(t04Var.k));
                t04Var.j = t04Var.i;
                t04Var.i = wd9Var;
                t04Var.p.invalidate();
                return;
            case 9:
                ((b24) this.b).a(true, true);
                return;
            case 10:
                z34 z34Var = (z34) this.b;
                if (z34Var.e0.getEmojiView() != null) {
                    u54 emojiView = z34Var.e0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = g14.a;
                        int i6 = sparseIntArray.get(8);
                        if (i6 > 0) {
                            emojiView.T.I0();
                            emojiView.U(i6);
                            emojiView.D(i6, nm.M(-9.0f));
                            emojiView.j(0, null);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 11:
                u44 u44Var = (u44) this.b;
                v44 v44Var = u44Var.a;
                if (v44Var.J.c0.J) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                v44Var.J.c0.d(true);
                v44Var.F(new c04(u44Var, arrayList7, b), arrayList7, true);
                return;
            case 12:
                n44 n44Var = (n44) this.b;
                n44Var.x.f = true;
                n44Var.a(true);
                return;
            case 13:
                nm.U3(((i34) this.b).h, true, true);
                return;
            case 14:
                fa4 fa4Var = (fa4) this.b;
                tz4 tz4Var = fa4Var.C;
                Context context = fa4Var.e;
                String str2 = lbf.a;
                int generateAudioSessionId = k20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                tz4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((krb) tz4Var.c).a.getLooper()) {
                    obj = tz4Var.e;
                } else {
                    wyh.q(myLooper == ((krb) tz4Var.b).a.getLooper());
                    obj = tz4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    tz4Var.f = valueOf;
                    xf0 xf0Var = new xf0(tz4Var, valueOf, (byte) 0);
                    krb krbVar = (krb) tz4Var.c;
                    if (krbVar.a.getLooper().getThread().isAlive()) {
                        krbVar.f(xf0Var);
                    }
                    krb krbVar2 = fa4Var.l.h;
                    jrb b2 = krbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = krbVar2.a;
                    Message message = b2.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b2.a();
                    return;
                }
                return;
            case 15:
                fa4 fa4Var2 = ((z94) this.b).a;
                fa4Var2.t1(null);
                fa4Var2.g1(0, 0);
                return;
            case 16:
                qq8 qq8Var = (qq8) this.b;
                try {
                    synchronized (qq8Var) {
                    }
                    try {
                        qq8Var.a.d(qq8Var.c, qq8Var.d);
                        qq8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        qq8Var.a(true);
                        throw th;
                    }
                } catch (o94 e2) {
                    tgg.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    cze.i(e2);
                    return;
                }
            case 17:
                new r0b(((vp2) this.b).getContext()).show();
                return;
            case 18:
                wb4 wb4Var = (wb4) this.b;
                ((mef) wb4Var.a).f(new ub4(wb4Var, b), true);
                return;
            case 19:
                jc4 jc4Var = (jc4) this.b;
                LongSparseArray longSparseArray = jc4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    jc4Var.d.addAll(arrayList8);
                    k3f k3fVar = new k3f((Object) jc4Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        k3fVar.a(new ArrayList());
                    } else {
                        cn7 c0 = cn7.c0(jc4Var.a);
                        c0.a.b(new ex2(c0, arrayList8, k3fVar, (byte) 23));
                    }
                }
                longSparseArray.clear();
                return;
            case 20:
                ne4 ne4Var = (ne4) this.b;
                ne4Var.a(ne4Var.O);
                return;
            case 21:
                ((oe4) this.b).b();
                return;
            case 22:
                ((ue4) this.b).a();
                return;
            case 23:
                bf4 bf4Var = (bf4) this.b;
                HashMap hashMap2 = bf4Var.c;
                te4 te4Var = bf4Var.a;
                String str3 = te4Var.a;
                ArrayList arrayList9 = bf4Var.b;
                bf4Var.h = false;
                bf4Var.g = false;
                if (bf4Var.f) {
                    return;
                }
                bf4Var.c();
                int i7 = t9f.w0;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (str3.equals(ve4.i(i8))) {
                        i7 = i8;
                    }
                }
                int g = ve4.g(i7);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    ye4 ye4Var = (ye4) it.next();
                    int i9 = g - ye4Var.j;
                    Integer num = ye4Var.i;
                    if (i9 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        ye4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(ye4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    bf4Var.d();
                }
                if (arrayList9.isEmpty()) {
                    return;
                }
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                int size2 = arrayList9.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList9.get(i10);
                    i10++;
                    ye4 ye4Var2 = (ye4) obj2;
                    (hashMap2.containsKey(Long.valueOf(ye4Var2.c)) ? arrayList11 : arrayList10).add(ye4Var2);
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(bf4Var.j, arrayList10.size());
                for (int i11 = 0; i11 < min; i11++) {
                    ye4 ye4Var3 = (ye4) arrayList9.get(i11);
                    if (ye4Var3.g.equals("feed.likePost") || ye4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i11);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                bf4Var.f = true;
                int i12 = bf4Var.k + 1;
                bf4Var.k = i12;
                tg tgVar = new tg(bf4Var, i12, arrayList12, b);
                int i13 = -1;
                for (int i14 = 0; i14 < 4; i14++) {
                    if (str3.equals(ve4.i(i14))) {
                        i13 = i14;
                    }
                }
                if (i13 >= 0) {
                    r4e r4eVar2 = new r4e();
                    r4eVar2.events = new ArrayList<>();
                    int size3 = arrayList12.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj3 = arrayList12.get(i15);
                        int i16 = i15 + 1;
                        ye4 ye4Var4 = (ye4) obj3;
                        long j2 = ye4Var4.a;
                        we4 we4Var = ye4Var4.f;
                        int i17 = ye4Var4.d;
                        int i18 = size3;
                        i = i12;
                        g8c j3 = ve4.j(i13, j2, ye4Var4.b, ye4Var4.k, ye4Var4.l);
                        if (j3 == null) {
                            ve4.e.postRunnable(new se4(tgVar, (byte) 1), 0L);
                        } else {
                            if (ye4Var4.g.equals("feed.likePost") || ye4Var4.g.equals("feed.dislikePost")) {
                                dxd dxdVar = new dxd();
                                xwd xwdVar = new xwd();
                                xwdVar.peer = j3;
                                dxdVar.peer = j3;
                                xwdVar.msg_id = i17;
                                dxdVar.msg_id = i17;
                                r4eVar = xwdVar;
                                if (ye4Var4.g.equals("feed.likePost")) {
                                    r4eVar = dxdVar;
                                }
                                int[] iArr = {0};
                                pg pgVar = new pg((Object) te4Var, (Object) iArr, i13, (Object) r4eVar, (Object) tgVar, (Object) arrayList12, (byte) 6);
                                arrayList = arrayList12;
                                nm.h3(pgVar);
                                qe4Var = new qe4((byte) 1, i13, iArr);
                                ve4.e.postRunnable(new ww6((Object) bf4Var, i, (Object) qe4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            e6c e6cVar = new e6c();
                            e6cVar.peer = j3;
                            e6cVar.msg_id = i17;
                            e6cVar.action = ye4Var4.g;
                            e6cVar.surface = ye4Var4.e;
                            e6cVar.flags = 96;
                            if (we4Var != null) {
                                String str4 = we4Var.c;
                                int i19 = str4 != null ? 4 : 0;
                                Long l = we4Var.a;
                                e6cVar.flags = 96 | i19 | (l != null ? 3 : 0);
                                e6cVar.recommendation_id = l != null ? l.longValue() : 0L;
                                e6cVar.recommendation_rank = we4Var.b;
                                e6cVar.recommendation_role = str4;
                            }
                            String str5 = ye4Var4.h;
                            if (str5 != null) {
                                e6cVar.flags |= 8;
                                e6cVar.kind = str5;
                            }
                            Integer num2 = ye4Var4.i;
                            if (num2 != null) {
                                e6cVar.flags |= 16;
                                e6cVar.duration_ms = num2.intValue();
                            }
                            e6cVar.event_time = ye4Var4.j;
                            e6cVar.random_id = ye4Var4.c;
                            r4eVar2.events.add(e6cVar);
                            size3 = i18;
                            i15 = i16;
                            i12 = i;
                        }
                    }
                    i = i12;
                    r4eVar = r4eVar2;
                    int[] iArr2 = {0};
                    pg pgVar2 = new pg((Object) te4Var, (Object) iArr2, i13, (Object) r4eVar, (Object) tgVar, (Object) arrayList12, (byte) 6);
                    arrayList = arrayList12;
                    nm.h3(pgVar2);
                    qe4Var = new qe4((byte) 1, i13, iArr2);
                    ve4.e.postRunnable(new ww6((Object) bf4Var, i, (Object) qe4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                ve4.e.postRunnable(new se4(tgVar, (byte) 0), 0L);
                i = i12;
                arrayList = arrayList12;
                qe4Var = null;
                ve4.e.postRunnable(new ww6((Object) bf4Var, i, (Object) qe4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 24:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 25:
                ch4 ch4Var = (ch4) this.b;
                ch4Var.c();
                try {
                    ch4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    ch4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
            case 26:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList13 = yle.F;
                int size4 = arrayList13.size();
                for (int i20 = 0; i20 < size4; i20++) {
                    TLRPC.TL_theme tL_theme2 = ((xle) arrayList13.get(i20)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        yle.x1(true, false);
                        return;
                    }
                }
                return;
            case 27:
                li4 li4Var = (li4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) li4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 28:
                ((fj4) this.b).r0(true);
                return;
            default:
                ((dj4) this.b).a.getBackground().setState(new int[0]);
                return;
        }
    }

    public /* synthetic */ xy3(pa4 pa4Var, qq8 qq8Var) {
        this.a = (byte) 16;
        this.b = qq8Var;
    }

    public /* synthetic */ xy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
