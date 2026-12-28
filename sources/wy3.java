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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wy3(y94 y94Var, SurfaceTexture surfaceTexture) {
        this.a = (byte) 15;
        this.b = y94Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        wy3 wy3Var;
        Object obj;
        int i;
        u1e u1eVar;
        ArrayList arrayList;
        pe4 pe4Var;
        TLRPC.Document document;
        byte b = 5;
        switch (this.a) {
            case 0:
                ((EglBase.EglConnection) this.b).release();
                return;
            case 1:
                e21.u(((gz3) ((bw) this.b).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                return;
            case 2:
                gz3 gz3Var = ((fz3) this.b).a;
                gz3Var.q1.setVisibility(4);
                gz3Var.p1.setVisibility(4);
                ImageView imageView = gz3Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                return;
            case 3:
                rz3 rz3Var = (rz3) this.b;
                ArrayList arrayList2 = rz3Var.y;
                ArrayList arrayList3 = rz3Var.x;
                if (rz3Var.r != 0) {
                    xnc xncVar = new xnc();
                    xncVar.msg_id = rz3Var.r;
                    xncVar.emoticon = rz3Var.w;
                    xncVar.interaction = new vxb();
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
                        xncVar.interaction.data = jSONObject.toString();
                        n3e n3eVar = new n3e();
                        long j = rz3Var.N;
                        if (j != 0) {
                            n3eVar.top_msg_id = (int) j;
                            n3eVar.flags |= 1;
                        }
                        n3eVar.action = xncVar;
                        n3eVar.peer = gj7.w1(rz3Var.b).n1(rz3Var.M);
                        ConnectionsManager.getInstance(rz3Var.b).sendRequest(n3eVar, null);
                        rz3Var.r = 0;
                        rz3Var.w = null;
                        rz3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                    } catch (JSONException e) {
                        rz3Var.r = 0;
                        wy3Var = null;
                        rz3Var.w = null;
                        rz3Var.s = 0L;
                        arrayList3.clear();
                        arrayList2.clear();
                        tg4.g(e, true);
                    }
                }
                wy3Var = null;
                rz3Var.H = wy3Var;
                return;
            case 4:
                o58 o58Var = (o58) this.b;
                n41.e();
                lt8 lt8Var = new lt8((e) new hw0(o58Var), 14, false);
                lt8Var.setOnDismissListener(new h5((byte) 6));
                lt8Var.show();
                return;
            case 5:
                ((c04) this.b).F();
                return;
            case 6:
                j04 j04Var = (j04) this.b;
                ArrayList arrayList4 = j04Var.w;
                ArrayList arrayList5 = j04Var.s;
                k04 k04Var = j04Var.R;
                v04 v04Var = k04Var.s;
                int i3 = v04.B1;
                sy6 e0 = sy6.e0(v04Var.a);
                String str = j04Var.L;
                if (!"premium".equalsIgnoreCase(str)) {
                    if (k04Var.a == 1 && nz3.d(j04Var.L)) {
                        i0e i0eVar = new i0e();
                        i0eVar.emoticon = j04Var.L;
                        i0eVar.hash = 0L;
                        ConnectionsManager.getInstance(v04Var.a).sendRequest(i0eVar, new i04(j04Var, str, (byte) 0));
                        return;
                    }
                    String[] H0 = nm.H0();
                    String[] strArr = j04Var.N;
                    if (strArr == null || !Arrays.equals(H0, strArr)) {
                        sy6.e0(v04Var.a).P(H0, false);
                    }
                    j04Var.N = H0;
                    e0.Y(H0, j04Var.L, false, new ew2((Object) j04Var, (Object) str, (Object) e0, (byte) 8), false, false, false, true, 50);
                    return;
                }
                ArrayList k0 = e0.k0(7, false);
                j04Var.y = 0;
                arrayList5.clear();
                arrayList4.clear();
                j04Var.H.clear();
                j04Var.n.clear();
                j04Var.y++;
                arrayList5.add(null);
                arrayList4.add(0L);
                arrayList5.addAll(k0);
                j04Var.y = k0.size() + j04Var.y;
                j04Var.M = j04Var.L;
                j04Var.f();
                a04 a04Var = k04Var.b;
                int i4 = a04.r3;
                a04Var.I1(0, 0);
                k04Var.f.c(false);
                k04Var.e.n(false);
                return;
            case 7:
                o04 o04Var = (o04) ((u) this.b).b;
                if (o04Var.n) {
                    return;
                }
                o04Var.r.setVisibility(8);
                return;
            case 8:
                s04 s04Var = (s04) ((r04) this.b).b;
                ArrayList arrayList6 = s04Var.o;
                if (arrayList6.isEmpty()) {
                    return;
                }
                s04Var.l.f(true, 0.0f);
                int i5 = s04Var.k + 1;
                s04Var.k = i5;
                if (i5 > arrayList6.size() - 1) {
                    s04Var.k = 0;
                }
                ec9 ec9Var = s04Var.j;
                ec9Var.e((id9) arrayList6.get(s04Var.k));
                s04Var.j = s04Var.i;
                s04Var.i = ec9Var;
                s04Var.p.invalidate();
                return;
            case 9:
                ((a24) this.b).a(true, true);
                return;
            case 10:
                y34 y34Var = (y34) this.b;
                if (y34Var.e0.getEmojiView() != null) {
                    t54 emojiView = y34Var.e0.getEmojiView();
                    if (emojiView.j0) {
                        return;
                    }
                    try {
                        SparseIntArray sparseIntArray = emojiView.V.s;
                        char[] cArr = f14.a;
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
                t44 t44Var = (t44) this.b;
                u44 u44Var = t44Var.a;
                if (u44Var.J.c0.J) {
                    return;
                }
                ArrayList arrayList7 = new ArrayList();
                u44Var.J.c0.d(true);
                u44Var.F(new b04(t44Var, arrayList7, b), arrayList7, true);
                return;
            case 12:
                m44 m44Var = (m44) this.b;
                m44Var.x.f = true;
                m44Var.a(true);
                return;
            case 13:
                nm.U3(((h34) this.b).h, true, true);
                return;
            case 14:
                ea4 ea4Var = (ea4) this.b;
                sz4 sz4Var = ea4Var.C;
                Context context = ea4Var.e;
                String str2 = t7f.a;
                int generateAudioSessionId = k20.e(context).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                sz4Var.getClass();
                Looper myLooper = Looper.myLooper();
                if (myLooper == ((cpb) sz4Var.c).a.getLooper()) {
                    obj = sz4Var.e;
                } else {
                    evh.q(myLooper == ((cpb) sz4Var.b).a.getLooper());
                    obj = sz4Var.f;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf = Integer.valueOf(generateAudioSessionId);
                    sz4Var.f = valueOf;
                    xf0 xf0Var = new xf0(sz4Var, valueOf, (byte) 0);
                    cpb cpbVar = (cpb) sz4Var.c;
                    if (cpbVar.a.getLooper().getThread().isAlive()) {
                        cpbVar.f(xf0Var);
                    }
                    cpb cpbVar2 = ea4Var.l.h;
                    bpb b2 = cpbVar2.b(40, generateAudioSessionId, 0);
                    Handler handler = cpbVar2.a;
                    Message message = b2.a;
                    message.getClass();
                    handler.sendMessageAtFrontOfQueue(message);
                    b2.a();
                    return;
                }
                return;
            case 15:
                ea4 ea4Var2 = ((y94) this.b).a;
                ea4Var2.t1(null);
                ea4Var2.g1(0, 0);
                return;
            case 16:
                yo8 yo8Var = (yo8) this.b;
                try {
                    synchronized (yo8Var) {
                    }
                    try {
                        yo8Var.a.d(yo8Var.c, yo8Var.d);
                        yo8Var.a(true);
                        return;
                    } catch (Throwable th) {
                        yo8Var.a(true);
                        throw th;
                    }
                } catch (n94 e2) {
                    cdg.e("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e2);
                    wte.l(e2);
                    return;
                }
            case 17:
                new wya(((up2) this.b).getContext()).show();
                return;
            case 18:
                vb4 vb4Var = (vb4) this.b;
                ((qaf) vb4Var.a).f(new tb4(vb4Var, b), true);
                return;
            case 19:
                ic4 ic4Var = (ic4) this.b;
                LongSparseArray longSparseArray = ic4Var.c;
                while (longSparseArray.size() > 0) {
                    long keyAt = longSparseArray.keyAt(0);
                    HashMap hashMap = (HashMap) longSparseArray.valueAt(0);
                    longSparseArray.removeAt(0);
                    ArrayList arrayList8 = new ArrayList(hashMap.keySet());
                    ic4Var.d.addAll(arrayList8);
                    yze yzeVar = new yze((Object) ic4Var, keyAt, (Object) arrayList8, (Object) hashMap, (byte) 4);
                    if (arrayList8.isEmpty()) {
                        yzeVar.a(new ArrayList());
                    } else {
                        xl7 b0 = xl7.b0(ic4Var.a);
                        b0.a.b(new u03(b0, arrayList8, yzeVar, (byte) 22));
                    }
                }
                longSparseArray.clear();
                return;
            case 20:
                me4 me4Var = (me4) this.b;
                me4Var.a(me4Var.O);
                return;
            case 21:
                ((ne4) this.b).b();
                return;
            case 22:
                ((te4) this.b).a();
                return;
            case 23:
                af4 af4Var = (af4) this.b;
                HashMap hashMap2 = af4Var.c;
                se4 se4Var = af4Var.a;
                String str3 = se4Var.a;
                ArrayList arrayList9 = af4Var.b;
                af4Var.h = false;
                af4Var.g = false;
                if (af4Var.f) {
                    return;
                }
                af4Var.c();
                int i7 = b6f.w0;
                for (int i8 = 0; i8 < 4; i8++) {
                    if (str3.equals(ue4.i(i8))) {
                        i7 = i8;
                    }
                }
                int g = ue4.g(i7);
                int size = arrayList9.size();
                Iterator it = arrayList9.iterator();
                while (it.hasNext()) {
                    xe4 xe4Var = (xe4) it.next();
                    int i9 = g - xe4Var.j;
                    Integer num = xe4Var.i;
                    if (i9 - (num != null ? num.intValue() / 1000 : 0) >= 3600) {
                        xe4Var.toString();
                        it.remove();
                        hashMap2.remove(Long.valueOf(xe4Var.c));
                    }
                }
                if (arrayList9.size() < size) {
                    af4Var.d();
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
                    xe4 xe4Var2 = (xe4) obj2;
                    (hashMap2.containsKey(Long.valueOf(xe4Var2.c)) ? arrayList11 : arrayList10).add(xe4Var2);
                }
                arrayList9.clear();
                arrayList9.addAll(arrayList10);
                arrayList9.addAll(arrayList11);
                int min = arrayList10.isEmpty() ? 1 : Math.min(af4Var.j, arrayList10.size());
                for (int i11 = 0; i11 < min; i11++) {
                    xe4 xe4Var3 = (xe4) arrayList9.get(i11);
                    if (xe4Var3.g.equals("feed.likePost") || xe4Var3.g.equals("feed.dislikePost")) {
                        min = Math.max(1, i11);
                    }
                }
                ArrayList arrayList12 = new ArrayList(arrayList9.subList(0, min));
                af4Var.f = true;
                int i12 = af4Var.k + 1;
                af4Var.k = i12;
                tg tgVar = new tg(af4Var, i12, arrayList12, b);
                int i13 = -1;
                for (int i14 = 0; i14 < 4; i14++) {
                    if (str3.equals(ue4.i(i14))) {
                        i13 = i14;
                    }
                }
                if (i13 >= 0) {
                    u1e u1eVar2 = new u1e();
                    u1eVar2.events = new ArrayList<>();
                    int size3 = arrayList12.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj3 = arrayList12.get(i15);
                        int i16 = i15 + 1;
                        xe4 xe4Var4 = (xe4) obj3;
                        long j2 = xe4Var4.a;
                        ve4 ve4Var = xe4Var4.f;
                        int i17 = xe4Var4.d;
                        int i18 = size3;
                        i = i12;
                        p5c j3 = ue4.j(i13, j2, xe4Var4.b, xe4Var4.k, xe4Var4.l);
                        if (j3 == null) {
                            ue4.e.postRunnable(new re4(tgVar, (byte) 1), 0L);
                        } else {
                            if (xe4Var4.g.equals("feed.likePost") || xe4Var4.g.equals("feed.dislikePost")) {
                                iud iudVar = new iud();
                                cud cudVar = new cud();
                                cudVar.peer = j3;
                                iudVar.peer = j3;
                                cudVar.msg_id = i17;
                                iudVar.msg_id = i17;
                                u1eVar = cudVar;
                                if (xe4Var4.g.equals("feed.likePost")) {
                                    u1eVar = iudVar;
                                }
                                int[] iArr = {0};
                                pg pgVar = new pg((Object) se4Var, (Object) iArr, i13, (Object) u1eVar, (Object) tgVar, (Object) arrayList12, (byte) 6);
                                arrayList = arrayList12;
                                nm.h3(pgVar);
                                pe4Var = new pe4((byte) 1, i13, iArr);
                                ue4.e.postRunnable(new qv6((Object) af4Var, i, (Object) pe4Var, (Object) arrayList, (byte) 23), 60000L);
                                return;
                            }
                            n3c n3cVar = new n3c();
                            n3cVar.peer = j3;
                            n3cVar.msg_id = i17;
                            n3cVar.action = xe4Var4.g;
                            n3cVar.surface = xe4Var4.e;
                            n3cVar.flags = 96;
                            if (ve4Var != null) {
                                String str4 = ve4Var.c;
                                int i19 = str4 != null ? 4 : 0;
                                Long l = ve4Var.a;
                                n3cVar.flags = 96 | i19 | (l != null ? 3 : 0);
                                n3cVar.recommendation_id = l != null ? l.longValue() : 0L;
                                n3cVar.recommendation_rank = ve4Var.b;
                                n3cVar.recommendation_role = str4;
                            }
                            String str5 = xe4Var4.h;
                            if (str5 != null) {
                                n3cVar.flags |= 8;
                                n3cVar.kind = str5;
                            }
                            Integer num2 = xe4Var4.i;
                            if (num2 != null) {
                                n3cVar.flags |= 16;
                                n3cVar.duration_ms = num2.intValue();
                            }
                            n3cVar.event_time = xe4Var4.j;
                            n3cVar.random_id = xe4Var4.c;
                            u1eVar2.events.add(n3cVar);
                            size3 = i18;
                            i15 = i16;
                            i12 = i;
                        }
                    }
                    i = i12;
                    u1eVar = u1eVar2;
                    int[] iArr2 = {0};
                    pg pgVar2 = new pg((Object) se4Var, (Object) iArr2, i13, (Object) u1eVar, (Object) tgVar, (Object) arrayList12, (byte) 6);
                    arrayList = arrayList12;
                    nm.h3(pgVar2);
                    pe4Var = new pe4((byte) 1, i13, iArr2);
                    ue4.e.postRunnable(new qv6((Object) af4Var, i, (Object) pe4Var, (Object) arrayList, (byte) 23), 60000L);
                    return;
                }
                ue4.e.postRunnable(new re4(tgVar, (byte) 0), 0L);
                i = i12;
                arrayList = arrayList12;
                pe4Var = null;
                ue4.e.postRunnable(new qv6((Object) af4Var, i, (Object) pe4Var, (Object) arrayList, (byte) 23), 60000L);
                return;
            case 24:
                ((FfmpegAudioWaveformLoader) this.b).lambda$destroy$2();
                return;
            case 25:
                bh4 bh4Var = (bh4) this.b;
                bh4Var.c();
                try {
                    bh4Var.c.executeFast("DELETE FROM paths WHERE 1").stepThis().dispose();
                    bh4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 26:
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.b;
                ArrayList arrayList13 = aje.F;
                int size4 = arrayList13.size();
                for (int i20 = 0; i20 < size4; i20++) {
                    TLRPC.TL_theme tL_theme2 = ((zie) arrayList13.get(i20)).J;
                    if (tL_theme2 != null && tL_theme2.id == tL_theme.id) {
                        TLRPC.Document document2 = tL_theme2.document;
                        if (document2 == null || (document = tL_theme.document) == null) {
                            return;
                        }
                        document2.file_reference = document.file_reference;
                        aje.x1(true, false);
                        return;
                    }
                }
                return;
            case 27:
                ki4 ki4Var = (ki4) this.b;
                FilesMigrationService.d = false;
                FilesMigrationService filesMigrationService = (FilesMigrationService) ki4Var.b;
                filesMigrationService.stopForeground(true);
                filesMigrationService.stopSelf();
                return;
            case 28:
                ((ej4) this.b).r0(true);
                return;
            default:
                ((cj4) this.b).a.getBackground().setState(new int[0]);
                return;
        }
    }

    public /* synthetic */ wy3(oa4 oa4Var, yo8 yo8Var) {
        this.a = (byte) 16;
        this.b = yo8Var;
    }

    public /* synthetic */ wy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
