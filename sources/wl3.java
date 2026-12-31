// default package

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wl3(int i, String str, boolean z, ibd ibdVar, v62 v62Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = ibdVar;
        this.e = v62Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0288, code lost:
    
        if (r2.isEmpty() != false) goto L122;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList<s8d> arrayList;
        String str;
        TLRPC.Document document;
        byte b = this.a;
        char c = 1;
        final byte b2 = 0;
        final boolean z = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.f;
        final int i2 = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = (bm3) obj3;
                oee oeeVar = (oee) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList2 = bm3Var.Z;
                int i3 = bm3Var.T;
                if (i2 == bm3Var.j0 && TextUtils.equals(oeeVar.q, bm3Var.k0)) {
                    bm3Var.f0 = false;
                    if (!z) {
                        arrayList2.clear();
                    }
                    if (tLObject instanceof pnd) {
                        pnd pndVar = (pnd) tLObject;
                        wi7.c0(i3).s1(pndVar.users, pndVar.chats, true, true);
                        gg7.w1(i3).o4(pndVar.users, false);
                        gg7.w1(i3).h4(pndVar.chats, false);
                        ArrayList<fac> arrayList3 = pndVar.messages;
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            fac facVar = arrayList3.get(i4);
                            i4++;
                            z77 z77Var = new z77(i3, facVar, false, true);
                            z77Var.a6(bm3Var.k0, true);
                            arrayList2.add(z77Var);
                        }
                        bm3Var.h0 = pndVar instanceof tnd;
                        arrayList2.size();
                        bm3Var.i0 = pndVar.next_rate;
                    }
                    bm3Var.O(true);
                    break;
                }
                break;
            case 1:
                g1a g1aVar = (g1a) obj3;
                oee oeeVar2 = (oee) obj2;
                TLObject tLObject2 = (TLObject) obj;
                ArrayList arrayList4 = g1aVar.V;
                int i5 = g1aVar.T;
                if (i2 == g1aVar.g0 && TextUtils.equals(oeeVar2.q, g1aVar.h0)) {
                    g1aVar.c0 = false;
                    if (!z) {
                        arrayList4.clear();
                    }
                    if (tLObject2 instanceof pnd) {
                        pnd pndVar2 = (pnd) tLObject2;
                        wi7.c0(i5).s1(pndVar2.users, pndVar2.chats, true, true);
                        gg7.w1(i5).o4(pndVar2.users, false);
                        gg7.w1(i5).h4(pndVar2.chats, false);
                        ArrayList<fac> arrayList5 = pndVar2.messages;
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            fac facVar2 = arrayList5.get(i6);
                            i6++;
                            z77 z77Var2 = new z77(i5, facVar2, false, true);
                            z77Var2.a6(g1aVar.h0, true);
                            arrayList4.add(z77Var2);
                        }
                        g1aVar.e0 = pndVar2 instanceof tnd;
                        arrayList4.size();
                        g1aVar.f0 = pndVar2.next_rate;
                    }
                    g1aVar.O(true);
                    break;
                }
                break;
            case 2:
                final g27 g27Var = (g27) obj3;
                final f27 f27Var = (f27) obj;
                g27Var.j0((h27) obj2, new f27() { // from class: x17
                    @Override // f27
                    public final void a(l07 l07Var) {
                        f27 f27Var2 = f27Var;
                        g27 g27Var2 = g27.this;
                        n17 n17Var = g27Var2.j;
                        oh2 oh2Var = g27Var2.g;
                        int i7 = i2;
                        if (!oh2Var.C(l07Var, i7)) {
                            if (i7 == 1) {
                                n17Var.t();
                                if (n17Var.t.s()) {
                                    return;
                                }
                                log.g("MediaSessionLegacyStub", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                                return;
                            }
                            return;
                        }
                        fk7 fk7Var = n17Var.e;
                        n17Var.q(l07Var);
                        fk7Var.getClass();
                        try {
                            f27Var2.a(l07Var);
                        } catch (RemoteException e) {
                            log.h("MediaSessionLegacyStub", "Exception in " + l07Var, e);
                        }
                        if (z) {
                            il8 il8Var = new il8();
                            il8Var.a.c(i7);
                            il8Var.b();
                            n17Var.n(l07Var);
                        }
                    }
                });
                break;
            case 3:
                gg7 gg7Var = (gg7) obj3;
                iqb iqbVar = (iqb) obj2;
                final in1 in1Var = (in1) obj;
                LongSparseIntArray longSparseIntArray = gg7Var.x0;
                bm6 bm6Var = gg7Var.w0;
                ArrayList arrayList6 = (ArrayList) bm6Var.f(iqbVar.id);
                bm6 bm6Var2 = gg7Var.y0;
                ArrayList arrayList7 = (ArrayList) bm6Var2.f(iqbVar.id);
                if (z) {
                    if (arrayList6 != null) {
                        arrayList6.remove(Integer.valueOf(i2));
                        break;
                    }
                    bm6Var.e(iqbVar.id);
                    if (iqbVar.megagroup) {
                        if (arrayList7 != null) {
                            arrayList7.remove(Integer.valueOf(i2));
                            if (!arrayList7.isEmpty()) {
                            }
                        }
                        bm6Var2.e(iqbVar.id);
                        break;
                    }
                } else {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                        bm6Var.k(iqbVar.id, arrayList6);
                    }
                    if (!arrayList6.contains(Integer.valueOf(i2))) {
                        arrayList6.add(Integer.valueOf(i2));
                    }
                    if (gg7Var.v0.indexOfKey(iqbVar.id) < 0) {
                        if (in1Var != null) {
                            pm.h3(new Runnable() { // from class: kb7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b3 = b2;
                                    in1 in1Var2 = in1Var;
                                    switch (b3) {
                                        case 0:
                                            in1Var2.accept(Boolean.TRUE);
                                            break;
                                        default:
                                            in1Var2.accept(Boolean.FALSE);
                                            break;
                                    }
                                }
                            });
                        }
                        gg7Var.L0(iqbVar.id, 3, 0L, null);
                    } else if (in1Var != null) {
                        final char c2 = c == true ? 1 : 0;
                        pm.h3(new Runnable() { // from class: kb7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = c2;
                                in1 in1Var2 = in1Var;
                                switch (b3) {
                                    case 0:
                                        in1Var2.accept(Boolean.TRUE);
                                        break;
                                    default:
                                        in1Var2.accept(Boolean.FALSE);
                                        break;
                                }
                            }
                        });
                    }
                    if (iqbVar.megagroup && !iqbVar.monoforum) {
                        if (arrayList7 == null) {
                            arrayList7 = new ArrayList();
                            bm6Var2.k(iqbVar.id, arrayList7);
                        }
                        if (!arrayList7.contains(Integer.valueOf(i2))) {
                            arrayList7.add(Integer.valueOf(i2));
                        }
                        if (longSparseIntArray.indexOfKey(iqbVar.id) < 0) {
                            longSparseIntArray.put(iqbVar.id, 0);
                            break;
                        }
                    }
                }
                break;
            case 4:
                q38 q38Var = (q38) obj3;
                gt5 gt5Var = (gt5) obj;
                q38Var.d((e78) obj2, i2, z ? q38Var.h : null);
                if (z) {
                    q38Var.h = null;
                }
                if (gt5Var != null) {
                    gt5Var.run();
                    break;
                }
                break;
            case 5:
                hba hbaVar = (hba) obj3;
                TLObject tLObject3 = (TLObject) obj;
                waa waaVar = (waa) obj2;
                if (tLObject3 instanceof rfc) {
                    rfc rfcVar = (rfc) tLObject3;
                    o3c o3cVar = new o3c();
                    o3cVar.live_photo = true;
                    o3cVar.file = waaVar.j;
                    o3cVar.spoiler = z;
                    if (i2 != 0) {
                        o3cVar.ttl_seconds = i2;
                        o3cVar.flags |= 2;
                    }
                    d1c d1cVar = new d1c((byte) 0);
                    o3cVar.video = d1cVar;
                    TLRPC.Document document2 = rfcVar.document;
                    d1cVar.id = document2.id;
                    d1cVar.access_hash = document2.access_hash;
                    d1cVar.file_reference = document2.file_reference;
                    TLMethod tLMethod = waaVar.c;
                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        ((TLRPC.TL_messages_sendMedia) tLMethod).media = o3cVar;
                    } else if (tLMethod instanceof y5e) {
                        ((y5e) tLMethod).media = o3cVar;
                    } else if (tLMethod instanceof k7e) {
                        ((k7e) tLMethod).answer.input_media = o3cVar;
                    } else {
                        ((y8e) tLMethod).media = o3cVar;
                    }
                    hbaVar.M(tLMethod, waaVar.m, waaVar.f, waaVar, waaVar.K, null, waaVar.H);
                    break;
                } else {
                    waaVar.c();
                    break;
                }
            case 6:
                c0b c0bVar = (c0b) obj3;
                TLObject tLObject4 = (TLObject) obj;
                ArrayList arrayList8 = c0bVar.l;
                int i7 = c0bVar.a;
                if (((int[]) obj2)[0] == c0bVar.m) {
                    c0bVar.i = false;
                    c0bVar.m = -1;
                    if (tLObject4 instanceof uqd) {
                        uqd uqdVar = (uqd) tLObject4;
                        gg7 w1 = gg7.w1(i7);
                        ArrayList<s8d> arrayList9 = uqdVar.users;
                        if (arrayList9 == null || (i2 != -1 && i2 == w1.E4)) {
                            i = 2;
                        } else {
                            long e = w1.getUserConfig().e();
                            int i8 = 0;
                            while (true) {
                                if (i8 < arrayList9.size()) {
                                    s8d s8dVar = arrayList9.get(i8);
                                    if (s8dVar != null) {
                                        i = 2;
                                        if (s8dVar.id == e) {
                                            arrayList = new ArrayList<>(arrayList9);
                                            arrayList.remove(i8);
                                        }
                                    }
                                    i8++;
                                } else {
                                    i = 2;
                                    arrayList = null;
                                }
                            }
                            if (arrayList != null) {
                                arrayList9 = arrayList;
                            }
                        }
                        w1.o4(arrayList9, false);
                        gg7.w1(i7).h4(uqdVar.chats, false);
                        if (z) {
                            arrayList8.clear();
                        }
                        arrayList8.addAll(uqdVar.gifts);
                        c0bVar.k = uqdVar.next_offset;
                        c0bVar.n = uqdVar.count;
                        c0bVar.h = (uqdVar.flags & i) != 0 ? Boolean.valueOf(uqdVar.chat_notifications_enabled) : null;
                        c0bVar.j = arrayList8.size() > c0bVar.n || c0bVar.k == null;
                    } else {
                        i = 2;
                        c0bVar.j = true;
                    }
                    ws7 f = ws7.f(i7);
                    Object[] objArr = new Object[i];
                    objArr[0] = Long.valueOf(c0bVar.b);
                    objArr[1] = c0bVar;
                    f.k(ws7.M3, objArr);
                    break;
                }
                break;
            case 7:
                String str2 = (String) obj3;
                ImageReceiver imageReceiver = (ImageReceiver) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (z) {
                    str = zhf.h(i2).g0;
                    if (str == null) {
                        cw6.e0(i2).F();
                        break;
                    }
                } else {
                    str = zhf.h(i2).f0;
                    if (str == null) {
                        cw6.e0(i2).C();
                        break;
                    }
                }
                dpd r0 = cw6.e0(i2).r0(str);
                if (r0 == null) {
                    r0 = cw6.e0(i2).p0(str);
                }
                if (r0 != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < r0.packs.size()) {
                            qzc qzcVar = r0.packs.get(i9);
                            if (!TextUtils.equals(qzcVar.emoticon, str2) || qzcVar.documents.isEmpty()) {
                                i9++;
                            } else {
                                long longValue = qzcVar.documents.get(0).longValue();
                                for (int i10 = 0; i10 < r0.documents.size(); i10++) {
                                    document = r0.documents.get(i10);
                                    if (document == null || document.id != longValue) {
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document == null && !r0.documents.isEmpty()) {
                        document = r0.documents.get(0);
                    }
                } else {
                    document = null;
                }
                if (document != null) {
                    imageReceiver.y0 = true;
                    imageReceiver.k1 = new ina((Object) zArr, (byte) 3);
                    ijb f2 = lr3.f(document, ave.U6, 0.3f, null);
                    TLRPC.PhotoSize y = le4.y(document.thumbs, ws7.p2, true, null, true);
                    imageReceiver.L(0);
                    imageReceiver.X(tq5.c(document), "160_160_nr", tq5.d(y, document), "160_160", f2, document.size, "tgs", r0, 1);
                    break;
                } else {
                    cw6.e0(i2).f1(str, false, r0 == null);
                    break;
                }
                break;
            default:
                String str3 = (String) obj3;
                ibd ibdVar = (ibd) obj2;
                v62 v62Var = (v62) obj;
                q4g[] q4gVarArr = q4g.f;
                q4g q4gVar = q4gVarArr[i2];
                if (q4gVar == null) {
                    q4gVar = new q4g(i2);
                    q4gVarArr[i2] = q4gVar;
                }
                q4gVar.d(str3, this.d, ibdVar.document, ibdVar, v62Var);
                break;
        }
    }

    public /* synthetic */ wl3(g27 g27Var, h27 h27Var, int i, f27 f27Var, boolean z) {
        this.a = (byte) 2;
        this.f = g27Var;
        this.c = h27Var;
        this.b = i;
        this.e = f27Var;
        this.d = z;
    }

    public /* synthetic */ wl3(gg7 gg7Var, iqb iqbVar, boolean z, int i, in1 in1Var) {
        this.a = (byte) 3;
        this.f = gg7Var;
        this.c = iqbVar;
        this.d = z;
        this.b = i;
        this.e = in1Var;
    }

    public /* synthetic */ wl3(q38 q38Var, e78 e78Var, int i, boolean z, gt5 gt5Var) {
        this.a = (byte) 4;
        this.f = q38Var;
        this.c = e78Var;
        this.b = i;
        this.d = z;
        this.e = gt5Var;
    }

    public /* synthetic */ wl3(hba hbaVar, TLObject tLObject, waa waaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = hbaVar;
        this.e = tLObject;
        this.c = waaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ wl3(c0b c0bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = c0bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ wl3(kgf kgfVar, int i, oee oeeVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kgfVar;
        this.b = i;
        this.c = oeeVar;
        this.d = z;
        this.e = tLObject;
    }

    public /* synthetic */ wl3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
