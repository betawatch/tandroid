// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ yi(int i, long j, sy0 sy0Var, iub iubVar, wue wueVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = iubVar;
        this.d = sy0Var;
        this.h = wueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        Integer num2;
        Vector vector;
        int i;
        tyb tybVar = null;
        r6 = null;
        iqb iqbVar = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i2 = this.b;
                k61 k61Var = (k61) this.f;
                sy0 sy0Var = (sy0) this.d;
                long j = this.c;
                jxb jxbVar = (jxb) this.h;
                if (tLObject instanceof g8d) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(i2).o4(g8dVar.users, false);
                    gg7.w1(i2).h4(g8dVar.chats, false);
                    ArrayList z0 = gg7.z0(g8dVar, i4d.class);
                    int size = z0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = z0.get(i3);
                        i3++;
                        tybVar = ((i4d) obj).call;
                    }
                    Utilities.d.b(new og(i2, g8dVar, (byte) 0));
                    if (tybVar != null && LaunchActivity.N1 != null) {
                        sy0Var.dismiss();
                        hba.B(i2).q0(fba.a(j, tybVar.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof wu1) {
                                wu1 wu1Var = (wu1) T;
                                if (wu1Var.a() == j && wu1Var.k4 == 0) {
                                }
                            }
                            T.presentFragment(wu1.ra(j));
                            break;
                        }
                    } else {
                        k61Var.setLoading(false);
                        break;
                    }
                } else if (tLObject instanceof csd) {
                    csd csdVar = (csd) tLObject;
                    gg7.w1(i2).o4(csdVar.users, false);
                    gg7.w1(i2).h4(csdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        k61Var.setLoading(false);
                        break;
                    } else {
                        d2c d2cVar = new d2c();
                        tyb tybVar2 = csdVar.call;
                        d2cVar.id = tybVar2.id;
                        d2cVar.access_hash = tybVar2.access_hash;
                        sy0Var.dismiss();
                        pei.g(LaunchActivity.N1, i2, d2cVar, false, csdVar.call, null);
                        hba.B(i2).q0(fba.a(j, csdVar.call.invite_link));
                        break;
                    }
                } else if (jxbVar != null) {
                    qp8.v(sy0Var.H, null, jxbVar, false);
                    break;
                }
                break;
            case 1:
                int i4 = this.b;
                Context context = (Context) this.e;
                long j2 = this.c;
                iub iubVar = (iub) this.f;
                qu0.g(i4).f(context, j2, iubVar.bot_id, new zg1(i4, j2, (sy0) this.d, iubVar, (wue) this.h, context));
                break;
            case 2:
                final g97 g97Var = (g97) this.f;
                jxb jxbVar2 = (jxb) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j3 = this.c;
                final int i5 = this.b;
                iqb iqbVar2 = (iqb) this.d;
                Integer num3 = 0;
                if (jxbVar2 != null || !(tLObject2 instanceof Vector)) {
                    g97Var.b();
                    break;
                } else {
                    Vector vector2 = (Vector) tLObject2;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    final ArrayList arrayList3 = new ArrayList();
                    int size2 = vector2.objects.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = vector2.objects.get(i6);
                        if (obj2 instanceof zqc) {
                            zqc zqcVar = (zqc) obj2;
                            int i7 = zqcVar.date;
                            num = num3;
                            long j4 = zqcVar.user_id;
                            Long valueOf = Long.valueOf(j4);
                            if (j3 != j4) {
                                gg7.w1(i5).b2(valueOf);
                                arrayList3.add(new Pair(valueOf, Integer.valueOf(i7)));
                                arrayList.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j3 != l.longValue()) {
                                    if (l.longValue() > 0) {
                                        gg7.w1(i5).b2(l);
                                        num2 = num;
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList.add(l);
                                        vector = vector2;
                                        i = i6;
                                        i6 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    } else {
                                        num2 = num;
                                        vector = vector2;
                                        i = i6;
                                        gg7.w1(i5).O0(Long.valueOf(-l.longValue()));
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList2.add(l);
                                        i6 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    }
                                }
                            }
                        }
                        num2 = num;
                        vector = vector2;
                        i = i6;
                        i6 = i + 1;
                        vector2 = vector;
                        num3 = num2;
                    }
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            Pair pair = (Pair) arrayList3.get(i8);
                            g97Var.a.add((Long) pair.first);
                            g97Var.b.add((Integer) pair.second);
                            g97Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        g97Var.b();
                        break;
                    } else if (gd2.T(iqbVar2)) {
                        w2e w2eVar = new w2e();
                        w2eVar.limit = gg7.w1(i5).r4.f1.f();
                        w2eVar.offset = 0;
                        w2eVar.filter = new dqb((byte) 3);
                        w2eVar.channel = gg7.w1(i5).j1(iqbVar2.id);
                        final byte b = 0;
                        ConnectionsManager.getInstance(i5).sendRequest(w2eVar, new RequestDelegate() { // from class: d97
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, jxb jxbVar3) {
                                switch (b) {
                                    case 0:
                                        final byte b2 = 1;
                                        final g97 g97Var2 = g97Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        pm.h3(new Runnable() { // from class: e97
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                int i10 = 0;
                                                ArrayList arrayList5 = arrayList4;
                                                HashMap hashMap3 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                g97 g97Var3 = g97Var2;
                                                switch (b3) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            qld qldVar = (qld) tLObject4;
                                                            for (int i12 = 0; i12 < qldVar.users.size(); i12++) {
                                                                s8d s8dVar = qldVar.users.get(i12);
                                                                gg7.w1(i11).n4(s8dVar, false, false);
                                                                hashMap3.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair2 = (Pair) arrayList5.get(i10);
                                                                g97Var3.a.add((Long) pair2.first);
                                                                g97Var3.b.add((Integer) pair2.second);
                                                                g97Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i10++;
                                                            }
                                                        }
                                                        g97Var3.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            ihd ihdVar = (ihd) tLObject4;
                                                            for (int i13 = 0; i13 < ihdVar.users.size(); i13++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i13);
                                                                gg7.w1(i11).n4(s8dVar2, false, false);
                                                                hashMap3.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair3 = (Pair) arrayList5.get(i10);
                                                                g97Var3.a.add((Long) pair3.first);
                                                                g97Var3.b.add((Integer) pair3.second);
                                                                g97Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i10++;
                                                            }
                                                        }
                                                        g97Var3.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 0;
                                        final g97 g97Var3 = g97Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        pm.h3(new Runnable() { // from class: e97
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                g97 g97Var32 = g97Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            qld qldVar = (qld) tLObject4;
                                                            for (int i12 = 0; i12 < qldVar.users.size(); i12++) {
                                                                s8d s8dVar = qldVar.users.get(i12);
                                                                gg7.w1(i11).n4(s8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                g97Var32.a.add((Long) pair2.first);
                                                                g97Var32.b.add((Integer) pair2.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            ihd ihdVar = (ihd) tLObject4;
                                                            for (int i13 = 0; i13 < ihdVar.users.size(); i13++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i13);
                                                                gg7.w1(i11).n4(s8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                g97Var32.a.add((Long) pair3.first);
                                                                g97Var32.b.add((Integer) pair3.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        pae paeVar = new pae();
                        paeVar.chat_id = iqbVar2.id;
                        final byte b2 = 1;
                        ConnectionsManager.getInstance(i5).sendRequest(paeVar, new RequestDelegate() { // from class: d97
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, jxb jxbVar3) {
                                switch (b2) {
                                    case 0:
                                        final byte b22 = 1;
                                        final g97 g97Var2 = g97Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        pm.h3(new Runnable() { // from class: e97
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList4;
                                                HashMap hashMap32 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                g97 g97Var32 = g97Var2;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            qld qldVar = (qld) tLObject4;
                                                            for (int i12 = 0; i12 < qldVar.users.size(); i12++) {
                                                                s8d s8dVar = qldVar.users.get(i12);
                                                                gg7.w1(i11).n4(s8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                g97Var32.a.add((Long) pair2.first);
                                                                g97Var32.b.add((Integer) pair2.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            ihd ihdVar = (ihd) tLObject4;
                                                            for (int i13 = 0; i13 < ihdVar.users.size(); i13++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i13);
                                                                gg7.w1(i11).n4(s8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                g97Var32.a.add((Long) pair3.first);
                                                                g97Var32.b.add((Integer) pair3.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 0;
                                        final g97 g97Var3 = g97Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        pm.h3(new Runnable() { // from class: e97
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                g97 g97Var32 = g97Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            qld qldVar = (qld) tLObject4;
                                                            for (int i12 = 0; i12 < qldVar.users.size(); i12++) {
                                                                s8d s8dVar = qldVar.users.get(i12);
                                                                gg7.w1(i11).n4(s8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar.id), s8dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                g97Var32.a.add((Long) pair2.first);
                                                                g97Var32.b.add((Integer) pair2.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            ihd ihdVar = (ihd) tLObject4;
                                                            for (int i13 = 0; i13 < ihdVar.users.size(); i13++) {
                                                                s8d s8dVar2 = ihdVar.users.get(i13);
                                                                gg7.w1(i11).n4(s8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(s8dVar2.id), s8dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                g97Var32.a.add((Long) pair3.first);
                                                                g97Var32.b.add((Integer) pair3.second);
                                                                g97Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        g97Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
                break;
            case 3:
                Runnable runnable = (Runnable) this.e;
                nxc nxcVar = (nxc) this.f;
                long j5 = this.c;
                String str = (String) this.d;
                int i9 = this.b;
                yua yuaVar = (yua) this.h;
                runnable.run();
                mz7.x(nxcVar, j5 != 0 ? rf6.a0(null, null, 2131749521, str, nth.r(i9, j5)) : rf6.a0(null, null, 2131749522, str), yuaVar);
                break;
            case 4:
                rua ruaVar = (rua) this.e;
                nxc nxcVar2 = (nxc) this.f;
                Boolean bool = (Boolean) this.d;
                String str2 = (String) this.h;
                int i10 = this.b;
                long j6 = this.c;
                ruaVar.run();
                mz7.x(nxcVar2, rf6.a0(null, null, bool.booleanValue() ? 2131749379 : 2131749380, str2), null);
                String str3 = nxcVar2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    pm.i3(new xv1(i10, 0, j6, str3, true), mz7.b[0]);
                    break;
                }
                break;
            case 5:
                ((ux8) this.f).c((TLObject) this.e, (wi7) this.d, this.c, this.b, (ArrayList) this.h);
                break;
            case 6:
                ((uv9) this.e).j((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                break;
            default:
                z77 z77Var = (z77) this.e;
                fac facVar = (fac) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i11 = this.b;
                long j7 = this.c;
                HashMap hashMap2 = k9f.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(k9f.v(z77Var)));
                }
                facVar.voiceTranscription = str4;
                if (iArr.length <= 0) {
                    iArr = null;
                }
                facVar.voiceTranscriptionWords = iArr;
                facVar.voiceTranscriptionLocal = true;
                facVar.voiceTranscriptionFinal = true;
                facVar.voiceTranscriptionOpen = true;
                facVar.voiceTranscriptionId = 0L;
                k9f.u(z77Var);
                wi7 c0 = wi7.c0(i11);
                c0.a.b(new t00((Object) c0, z77Var.j1(), j7, (Object) facVar, (Object) str4, (byte) 8));
                ws7 f = ws7.f(i11);
                Boolean bool2 = Boolean.TRUE;
                f.k(ws7.C1, z77Var, null, null, bool2, bool2);
                int[] iArr2 = facVar.voiceTranscriptionWords;
                fac facVar2 = z77Var.k;
                if (!TextUtils.isEmpty(str4) && facVar2 != null && !facVar2.transcribed && TextUtils.isEmpty(facVar2.message) && !z77Var.r1 && z77.f5(z77Var.k)) {
                    int i12 = z77Var.K1;
                    gg7 w1 = gg7.w1(i12);
                    bnc bncVar = facVar2.peer_id;
                    if (bncVar != null) {
                        long j8 = bncVar.channel_id;
                        if (j8 != 0) {
                            iqbVar = w1.O0(Long.valueOf(j8));
                        }
                    }
                    if (z77Var.u(iqbVar)) {
                        y8e y8eVar = new y8e();
                        y8eVar.peer = w1.n1(z77.E0(z77Var.k));
                        y8eVar.id = z77Var.j1();
                        y8eVar.message = str4;
                        y8eVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            y8eVar.transcription_timestamps = new ArrayList<>();
                            for (int i13 = 0; i13 + 3 < iArr2.length; i13 += 4) {
                                z1d z1dVar = new z1d();
                                z1dVar.offset = iArr2[i13];
                                z1dVar.time_ms = iArr2[i13 + 2];
                                y8eVar.transcription_timestamps.add(z1dVar);
                            }
                        }
                        if (n21.a) {
                            qe4.b("saving local transcription of msg_id=" + y8eVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i12).sendRequest(y8eVar, new boa(w1, y8eVar, (byte) 22));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yi(g97 g97Var, jxb jxbVar, TLObject tLObject, long j, int i, iqb iqbVar) {
        this.a = (byte) 2;
        this.f = g97Var;
        this.h = jxbVar;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = iqbVar;
    }

    public /* synthetic */ yi(ux8 ux8Var, TLObject tLObject, wi7 wi7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = ux8Var;
        this.e = tLObject;
        this.d = wi7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public /* synthetic */ yi(uv9 uv9Var, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = uv9Var;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public /* synthetic */ yi(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public /* synthetic */ yi(Runnable runnable, nxc nxcVar, long j, String str, int i, yua yuaVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = nxcVar;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = yuaVar;
    }

    public /* synthetic */ yi(TLObject tLObject, int i, k61 k61Var, sy0 sy0Var, long j, jxb jxbVar) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = k61Var;
        this.d = sy0Var;
        this.c = j;
        this.h = jxbVar;
    }
}
