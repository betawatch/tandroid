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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ xi(int i, long j, ny0 ny0Var, opb opbVar, ave aveVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = opbVar;
        this.d = ny0Var;
        this.h = aveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        Integer num2;
        Vector vector;
        int i;
        lwb lwbVar = null;
        r6 = null;
        jlb jlbVar = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i2 = this.b;
                e61 e61Var = (e61) this.f;
                ny0 ny0Var = (ny0) this.d;
                long j = this.c;
                bvb bvbVar = (bvb) this.h;
                if (tLObject instanceof k8d) {
                    k8d k8dVar = (k8d) tLObject;
                    rd7.w1(i2).o4(k8dVar.users, false);
                    rd7.w1(i2).h4(k8dVar.chats, false);
                    ArrayList z0 = rd7.z0(k8dVar, m4d.class);
                    int size = z0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = z0.get(i3);
                        i3++;
                        lwbVar = ((m4d) obj).call;
                    }
                    Utilities.d.b(new rg(i2, k8dVar, (byte) 0));
                    if (lwbVar != null && LaunchActivity.N1 != null) {
                        ny0Var.dismiss();
                        u6a.B(i2).q0(s6a.a(j, lwbVar.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof ku1) {
                                ku1 ku1Var = (ku1) T;
                                if (ku1Var.a() == j && ku1Var.k4 == 0) {
                                }
                            }
                            T.presentFragment(ku1.ra(j));
                            break;
                        }
                    } else {
                        e61Var.setLoading(false);
                        break;
                    }
                } else if (tLObject instanceof hsd) {
                    hsd hsdVar = (hsd) tLObject;
                    rd7.w1(i2).o4(hsdVar.users, false);
                    rd7.w1(i2).h4(hsdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        e61Var.setLoading(false);
                        break;
                    } else {
                        k0c k0cVar = new k0c();
                        lwb lwbVar2 = hsdVar.call;
                        k0cVar.id = lwbVar2.id;
                        k0cVar.access_hash = lwbVar2.access_hash;
                        ny0Var.dismiss();
                        efi.g(LaunchActivity.N1, i2, k0cVar, false, hsdVar.call, null);
                        u6a.B(i2).q0(s6a.a(j, hsdVar.call.invite_link));
                        break;
                    }
                } else if (bvbVar != null) {
                    qm8.v(ny0Var.H, null, bvbVar, false);
                    break;
                }
                break;
            case 1:
                int i4 = this.b;
                Context context = (Context) this.e;
                long j2 = this.c;
                opb opbVar = (opb) this.f;
                nu0.g(i4).f(context, j2, opbVar.bot_id, new tg1(i4, j2, (ny0) this.d, opbVar, (ave) this.h, context));
                break;
            case 2:
                final s67 s67Var = (s67) this.f;
                bvb bvbVar2 = (bvb) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j3 = this.c;
                final int i5 = this.b;
                jlb jlbVar2 = (jlb) this.d;
                Integer num3 = 0;
                if (bvbVar2 != null || !(tLObject2 instanceof Vector)) {
                    s67Var.b();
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
                        if (obj2 instanceof iqc) {
                            iqc iqcVar = (iqc) obj2;
                            int i7 = iqcVar.date;
                            num = num3;
                            long j4 = iqcVar.user_id;
                            Long valueOf = Long.valueOf(j4);
                            if (j3 != j4) {
                                rd7.w1(i5).b2(valueOf);
                                arrayList3.add(new Pair(valueOf, Integer.valueOf(i7)));
                                arrayList.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j3 != l.longValue()) {
                                    if (l.longValue() > 0) {
                                        rd7.w1(i5).b2(l);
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
                                        rd7.w1(i5).O0(Long.valueOf(-l.longValue()));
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
                            s67Var.a.add((Long) pair.first);
                            s67Var.b.add((Integer) pair.second);
                            s67Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        s67Var.b();
                        break;
                    } else if (lc2.T(jlbVar2)) {
                        b3e b3eVar = new b3e();
                        b3eVar.limit = rd7.w1(i5).r4.f1.f();
                        b3eVar.offset = 0;
                        b3eVar.filter = new elb((byte) 3);
                        b3eVar.channel = rd7.w1(i5).j1(jlbVar2.id);
                        final byte b = 0;
                        ConnectionsManager.getInstance(i5).sendRequest(b3eVar, new RequestDelegate() { // from class: p67
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, bvb bvbVar3) {
                                switch (b) {
                                    case 0:
                                        final byte b2 = 1;
                                        final s67 s67Var2 = s67Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        pm.h3(new Runnable() { // from class: q67
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                int i10 = 0;
                                                ArrayList arrayList5 = arrayList4;
                                                HashMap hashMap3 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                s67 s67Var3 = s67Var2;
                                                switch (b3) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            uld uldVar = (uld) tLObject4;
                                                            for (int i12 = 0; i12 < uldVar.users.size(); i12++) {
                                                                w8d w8dVar = uldVar.users.get(i12);
                                                                rd7.w1(i11).n4(w8dVar, false, false);
                                                                hashMap3.put(Long.valueOf(w8dVar.id), w8dVar);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair2 = (Pair) arrayList5.get(i10);
                                                                s67Var3.a.add((Long) pair2.first);
                                                                s67Var3.b.add((Integer) pair2.second);
                                                                s67Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i10++;
                                                            }
                                                        }
                                                        s67Var3.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            mhd mhdVar = (mhd) tLObject4;
                                                            for (int i13 = 0; i13 < mhdVar.users.size(); i13++) {
                                                                w8d w8dVar2 = mhdVar.users.get(i13);
                                                                rd7.w1(i11).n4(w8dVar2, false, false);
                                                                hashMap3.put(Long.valueOf(w8dVar2.id), w8dVar2);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair3 = (Pair) arrayList5.get(i10);
                                                                s67Var3.a.add((Long) pair3.first);
                                                                s67Var3.b.add((Integer) pair3.second);
                                                                s67Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i10++;
                                                            }
                                                        }
                                                        s67Var3.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 0;
                                        final s67 s67Var3 = s67Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        pm.h3(new Runnable() { // from class: q67
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                s67 s67Var32 = s67Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            uld uldVar = (uld) tLObject4;
                                                            for (int i12 = 0; i12 < uldVar.users.size(); i12++) {
                                                                w8d w8dVar = uldVar.users.get(i12);
                                                                rd7.w1(i11).n4(w8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(w8dVar.id), w8dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                s67Var32.a.add((Long) pair2.first);
                                                                s67Var32.b.add((Integer) pair2.second);
                                                                s67Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        s67Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            mhd mhdVar = (mhd) tLObject4;
                                                            for (int i13 = 0; i13 < mhdVar.users.size(); i13++) {
                                                                w8d w8dVar2 = mhdVar.users.get(i13);
                                                                rd7.w1(i11).n4(w8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(w8dVar2.id), w8dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                s67Var32.a.add((Long) pair3.first);
                                                                s67Var32.b.add((Integer) pair3.second);
                                                                s67Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        s67Var32.b();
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
                        uae uaeVar = new uae();
                        uaeVar.chat_id = jlbVar2.id;
                        final byte b2 = 1;
                        ConnectionsManager.getInstance(i5).sendRequest(uaeVar, new RequestDelegate() { // from class: p67
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, bvb bvbVar3) {
                                switch (b2) {
                                    case 0:
                                        final byte b22 = 1;
                                        final s67 s67Var2 = s67Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        pm.h3(new Runnable() { // from class: q67
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList4;
                                                HashMap hashMap32 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                s67 s67Var32 = s67Var2;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            uld uldVar = (uld) tLObject4;
                                                            for (int i12 = 0; i12 < uldVar.users.size(); i12++) {
                                                                w8d w8dVar = uldVar.users.get(i12);
                                                                rd7.w1(i11).n4(w8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(w8dVar.id), w8dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                s67Var32.a.add((Long) pair2.first);
                                                                s67Var32.b.add((Integer) pair2.second);
                                                                s67Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        s67Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            mhd mhdVar = (mhd) tLObject4;
                                                            for (int i13 = 0; i13 < mhdVar.users.size(); i13++) {
                                                                w8d w8dVar2 = mhdVar.users.get(i13);
                                                                rd7.w1(i11).n4(w8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(w8dVar2.id), w8dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                s67Var32.a.add((Long) pair3.first);
                                                                s67Var32.b.add((Integer) pair3.second);
                                                                s67Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        s67Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 0;
                                        final s67 s67Var3 = s67Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        pm.h3(new Runnable() { // from class: q67
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                s67 s67Var32 = s67Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            uld uldVar = (uld) tLObject4;
                                                            for (int i12 = 0; i12 < uldVar.users.size(); i12++) {
                                                                w8d w8dVar = uldVar.users.get(i12);
                                                                rd7.w1(i11).n4(w8dVar, false, false);
                                                                hashMap32.put(Long.valueOf(w8dVar.id), w8dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                s67Var32.a.add((Long) pair2.first);
                                                                s67Var32.b.add((Integer) pair2.second);
                                                                s67Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        s67Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            mhd mhdVar = (mhd) tLObject4;
                                                            for (int i13 = 0; i13 < mhdVar.users.size(); i13++) {
                                                                w8d w8dVar2 = mhdVar.users.get(i13);
                                                                rd7.w1(i11).n4(w8dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(w8dVar2.id), w8dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                s67Var32.a.add((Long) pair3.first);
                                                                s67Var32.b.add((Integer) pair3.second);
                                                                s67Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        s67Var32.b();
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
                kxc kxcVar = (kxc) this.f;
                long j5 = this.c;
                String str = (String) this.d;
                int i9 = this.b;
                cqa cqaVar = (cqa) this.h;
                runnable.run();
                ww7.x(kxcVar, j5 != 0 ? md6.a0(null, null, 2131749521, str, pth.r(i9, j5)) : md6.a0(null, null, 2131749522, str), cqaVar);
                break;
            case 4:
                opa opaVar = (opa) this.e;
                kxc kxcVar2 = (kxc) this.f;
                Boolean bool = (Boolean) this.d;
                String str2 = (String) this.h;
                int i10 = this.b;
                long j6 = this.c;
                opaVar.run();
                ww7.x(kxcVar2, md6.a0(null, null, bool.booleanValue() ? 2131749379 : 2131749380, str2), null);
                String str3 = kxcVar2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    pm.i3(new kv1(i10, 0, j6, str3, true), ww7.b[0]);
                    break;
                }
                break;
            case 5:
                ((mu8) this.f).c((TLObject) this.e, (hg7) this.d, this.c, this.b, (ArrayList) this.h);
                break;
            case 6:
                ((mr9) this.e).l((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                break;
            default:
                n57 n57Var = (n57) this.e;
                a9c a9cVar = (a9c) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i11 = this.b;
                long j7 = this.c;
                HashMap hashMap2 = l9f.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(l9f.v(n57Var)));
                }
                a9cVar.voiceTranscription = str4;
                if (iArr.length <= 0) {
                    iArr = null;
                }
                a9cVar.voiceTranscriptionWords = iArr;
                a9cVar.voiceTranscriptionLocal = true;
                a9cVar.voiceTranscriptionFinal = true;
                a9cVar.voiceTranscriptionOpen = true;
                a9cVar.voiceTranscriptionId = 0L;
                l9f.u(n57Var);
                hg7 c0 = hg7.c0(i11);
                c0.a.b(new s00((Object) c0, n57Var.j1(), j7, (Object) a9cVar, (Object) str4, (byte) 8));
                jq7 f = jq7.f(i11);
                Boolean bool2 = Boolean.TRUE;
                f.k(jq7.C1, n57Var, null, null, bool2, bool2);
                int[] iArr2 = a9cVar.voiceTranscriptionWords;
                a9c a9cVar2 = n57Var.k;
                if (!TextUtils.isEmpty(str4) && a9cVar2 != null && !a9cVar2.transcribed && TextUtils.isEmpty(a9cVar2.message) && !n57Var.r1 && n57.f5(n57Var.k)) {
                    int i12 = n57Var.K1;
                    rd7 w1 = rd7.w1(i12);
                    ylc ylcVar = a9cVar2.peer_id;
                    if (ylcVar != null) {
                        long j8 = ylcVar.channel_id;
                        if (j8 != 0) {
                            jlbVar = w1.O0(Long.valueOf(j8));
                        }
                    }
                    if (n57Var.u(jlbVar)) {
                        d9e d9eVar = new d9e();
                        d9eVar.peer = w1.n1(n57.E0(n57Var.k));
                        d9eVar.id = n57Var.j1();
                        d9eVar.message = str4;
                        d9eVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            d9eVar.transcription_timestamps = new ArrayList<>();
                            for (int i13 = 0; i13 + 3 < iArr2.length; i13 += 4) {
                                d2d d2dVar = new d2d();
                                d2dVar.offset = iArr2[i13];
                                d2dVar.time_ms = iArr2[i13 + 2];
                                d9eVar.transcription_timestamps.add(d2dVar);
                            }
                        }
                        if (i21.a) {
                            xc4.b("saving local transcription of msg_id=" + d9eVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i12).sendRequest(d9eVar, new fja(w1, d9eVar, (byte) 22));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xi(s67 s67Var, bvb bvbVar, TLObject tLObject, long j, int i, jlb jlbVar) {
        this.a = (byte) 2;
        this.f = s67Var;
        this.h = bvbVar;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = jlbVar;
    }

    public /* synthetic */ xi(mu8 mu8Var, TLObject tLObject, hg7 hg7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = mu8Var;
        this.e = tLObject;
        this.d = hg7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public /* synthetic */ xi(mr9 mr9Var, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = mr9Var;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public /* synthetic */ xi(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public /* synthetic */ xi(Runnable runnable, kxc kxcVar, long j, String str, int i, cqa cqaVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = kxcVar;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = cqaVar;
    }

    public /* synthetic */ xi(TLObject tLObject, int i, e61 e61Var, ny0 ny0Var, long j, bvb bvbVar) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = e61Var;
        this.d = ny0Var;
        this.c = j;
        this.h = bvbVar;
    }
}
