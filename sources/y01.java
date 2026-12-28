// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class y01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ y01(int i, qzc qzcVar, TLRPC.Document document, int i2, pv0 pv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = qzcVar;
        this.f = document;
        this.d = i2;
        this.e = pv0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01fb A[LOOP:1: B:54:0x0192->B:73:0x01fb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v15, types: [int] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        vu6 vu6Var;
        String[] strArr;
        int i;
        byte b = this.a;
        String str = null;
        int i2 = this.d;
        int i3 = this.c;
        boolean z = false;
        byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.f;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                o11 o11Var = (o11) obj3;
                j11 j11Var = (j11) obj2;
                f11 f11Var = (f11) obj;
                byte b3 = f11Var.a;
                ArrayList arrayList = o11Var.P;
                d11 d11Var = o11Var.a;
                if (i3 == o11Var.b) {
                    int i4 = j11Var.g;
                    k11 k11Var = j11Var.a;
                    if (i4 == i2 && j11Var.e != null && arrayList.contains(j11Var)) {
                        j11Var.e = null;
                        o11Var.v--;
                        if (b3 == 1) {
                            o11Var.A(j11Var.h, d11Var.h(), j11Var.i);
                            j11Var.f = d11Var.j(new j20(o11Var, j11Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(j11Var);
                            if (b3 == 0) {
                                o11Var.x(j11Var.d, f11Var.c);
                                n11 n11Var = new n11(j11Var.b, j11Var.c, j11Var.d, f11Var.b, f11Var.c);
                                ArrayList arrayList2 = k11Var.f;
                                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                    if (((n11) arrayList2.get(i5)).a.equals(j11Var.b)) {
                                        arrayList2.set(i5, n11Var);
                                    }
                                }
                                k11 k11Var2 = new k11(k11Var.a, 0, null, 0, k11Var.e);
                                k11Var2.f.add(n11Var);
                                d11Var.c(k11Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                o11 o11Var2 = (o11) obj3;
                e11 e11Var = (e11) obj2;
                f11 f11Var2 = (f11) obj;
                if (i3 == o11Var2.b) {
                    int i6 = e11Var.e;
                    long j = e11Var.a;
                    if (i6 == i2 && o11Var2.d.get(Long.valueOf(j)) == e11Var && e11Var.c != null) {
                        boolean z2 = o11Var2.F;
                        d11 d11Var2 = o11Var2.a;
                        long h = d11Var2.h();
                        e11Var.c = null;
                        o11Var2.v--;
                        byte b4 = f11Var2.a;
                        int i7 = f11Var2.c;
                        if (b4 != 0) {
                            if (b4 != 1) {
                                if (b4 != 2) {
                                    if (b4 == 3) {
                                        d11Var2.a("rejoin needed at " + j);
                                        o11Var2.e(false);
                                        o11Var2.c = (byte) 3;
                                        o11Var2.o = h;
                                        d11Var2.f();
                                        break;
                                    }
                                } else {
                                    o11Var2.A(e11Var.f, h, e11Var.g);
                                    d11Var2.a("resync at " + j);
                                    if (z2) {
                                        o11Var2.z(f11Var2.d);
                                        break;
                                    } else {
                                        o11Var2.e(false);
                                        o11.d(o11Var2.l);
                                        o11Var2.l = null;
                                        o11Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                o11Var2.A(e11Var.f, h, e11Var.g);
                                e11Var.d = d11Var2.j(new j20(o11Var2, e11Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            e11Var.h = f11Var2.b;
                            e11Var.i = i7;
                            e11Var.j = f11Var2.e;
                            if (z2) {
                                e11Var.l += i7;
                                HashMap hashMap = f11Var2.f;
                                if (hashMap != null) {
                                    o11Var2.I = hashMap;
                                    o11Var2.v(e11Var, hashMap);
                                }
                                o11Var2.i(e11Var, h);
                                break;
                            } else {
                                r84 k = o11Var2.k();
                                double max = h - Math.max(e11Var.f, o11Var2.w);
                                if (e11Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i7);
                                o11Var2.x(e11Var.b, i7);
                                o11Var2.w = h;
                                o11Var2.x = e11Var.b;
                                o11Var2.j();
                                o11Var2.w();
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                MediaController mediaController = (MediaController) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ArrayList arrayList3 = mediaController.V0;
                HashMap hashMap2 = mediaController.W0;
                if (mediaController.d1 == i3 && (vu6Var = mediaController.G0) != null && mediaController.y0 != null && tL_error == null) {
                    mediaController.b1 = false;
                    pcd pcdVar = (pcd) tLObject;
                    vu6Var.h = pcdVar.next_rate;
                    xl7.b0(i2).r1(pcdVar.users, pcdVar.chats, true, true);
                    gj7.w1(i2).q4(pcdVar.users, false);
                    gj7.w1(i2).j4(pcdVar.chats, false);
                    int size = pcdVar.messages.size();
                    int i8 = 0;
                    for (int i9 = 0; i9 < size; i9++) {
                        xa7 xa7Var = new xa7(i2, pcdVar.messages.get(i9), false, true);
                        if (!xa7Var.f5() && !hashMap2.containsKey(Integer.valueOf(xa7Var.j1()))) {
                            arrayList3.add(0, xa7Var);
                            hashMap2.put(Integer.valueOf(xa7Var.j1()), xa7Var);
                            i8++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (fna.J0) {
                        mediaController.a();
                    }
                    if (i8 != 0) {
                        yv7.f(mediaController.y0.K1).k(77, Integer.valueOf(i8));
                        break;
                    }
                }
                break;
            case 3:
                do9 do9Var = (do9) obj2;
                che cheVar = (che) obj;
                rn9 rn9Var = ((on9) obj3).a;
                if (do9Var.length() >= i3 && do9Var.getSelectionStart() != do9Var.getSelectionEnd() && cheVar.i0(rn9Var, 0, i2, i3)) {
                    rn9Var.n = true;
                    do9Var.setSelection(i3);
                    rn9Var.n = false;
                    break;
                }
                break;
            case 4:
                do9 do9Var2 = (do9) obj2;
                che cheVar2 = (che) obj;
                nt9 nt9Var = (nt9) ((f98) obj3).b;
                if (do9Var2.length() >= i3 && do9Var2.getSelectionStart() != do9Var2.getSelectionEnd()) {
                    if (cheVar2.w()) {
                        nt9Var.x = true;
                        do9Var2.setSelection(i3);
                        nt9Var.x = false;
                        break;
                    } else if (cheVar2.i0(nt9Var, 0, i2, i3)) {
                        nt9Var.x = true;
                        do9Var2.setSelection(i3);
                        nt9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                do9 do9Var3 = (do9) obj2;
                che cheVar3 = (che) obj;
                ut9 ut9Var = (ut9) ((q19) obj3).b;
                if (do9Var3.length() >= i3 && do9Var3.getSelectionStart() != do9Var3.getSelectionEnd() && cheVar3.i0(ut9Var, 0, i2, i3)) {
                    ut9Var.K = true;
                    do9Var3.setSelection(i3);
                    ut9Var.K = false;
                    break;
                }
                break;
            case 6:
                do9 do9Var4 = (do9) obj2;
                che cheVar4 = (che) obj;
                hu9 hu9Var = ((cu9) obj3).a;
                if (do9Var4.length() >= i3 && do9Var4.getSelectionStart() != do9Var4.getSelectionEnd()) {
                    if (cheVar4.w()) {
                        hu9Var.J = true;
                        do9Var4.setSelection(i3);
                        hu9Var.J = false;
                        break;
                    } else if (cheVar4.i0(hu9Var, 0, i2, i3)) {
                        hu9Var.J = true;
                        do9Var4.setSelection(i3);
                        hu9Var.J = false;
                        break;
                    }
                }
                break;
            case 7:
                do9 do9Var5 = (do9) obj2;
                che cheVar5 = (che) obj;
                hu9 hu9Var2 = ((du9) obj3).a;
                if (do9Var5.length() >= i3 && do9Var5.getSelectionStart() != do9Var5.getSelectionEnd()) {
                    if (cheVar5.w()) {
                        hu9Var2.n = true;
                        do9Var5.setSelection(i3);
                        hu9Var2.n = false;
                        break;
                    } else if (cheVar5.i0(hu9Var2, 1, i2, i3)) {
                        hu9Var2.n = true;
                        do9Var5.setSelection(i3);
                        hu9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                o3a o3aVar = (o3a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                o3aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i10 = this.c;
                if (length == 0) {
                    nm.h3(new qd7((Object) o3aVar, i10, (Object) new ArrayList(), (Object) new ArrayList(), (Object) o3aVar.L, (byte) 25));
                    break;
                } else {
                    String S0 = ki6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i11 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i11];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    int i12 = 0;
                    while (true) {
                        String str2 = str;
                        if (i12 >= arrayList4.size()) {
                            if (o3aVar.K == null) {
                                o3aVar.K = new ArrayList();
                                ArrayList arrayList8 = hx2.r(i2).e0;
                                int size2 = arrayList8.size();
                                int i13 = 0;
                                while (i13 < size2) {
                                    Object obj4 = arrayList8.get(i13);
                                    i13++;
                                    ex2 ex2Var = (ex2) obj4;
                                    n3a n3aVar = new n3a();
                                    n3aVar.b = ex2Var;
                                    n3aVar.a = (ex2Var.i + " " + ex2Var.j).toLowerCase();
                                    (ex2Var.j + " " + ex2Var.i).toLowerCase();
                                    o3aVar.K.add(n3aVar);
                                }
                            }
                            for (int i14 = 0; i14 < o3aVar.K.size(); i14++) {
                                n3a n3aVar2 = (n3a) o3aVar.K.get(i14);
                                if ((S0 != null && (n3aVar2.a.toLowerCase().contains(S0) || n3aVar2.a.toLowerCase().contains(S0))) || n3aVar2.a.toLowerCase().contains(lowerCase) || n3aVar2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(n3aVar2.b);
                                }
                            }
                            nm.h3(new qd7((Object) o3aVar, i10, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            qzc b22 = gj7.w1(i2).b2(Long.valueOf(((rxb) arrayList4.get(i12)).user_id));
                            if (o3aVar.w || !b22.self) {
                                String[] strArr3 = new String[3];
                                strArr = strArr2;
                                strArr3[z ? 1 : 0] = hx2.m(z ? 1 : 0, b22.first_name, b22.last_name).toLowerCase();
                                String S02 = ki6.D0().S0(strArr3[z ? 1 : 0], true, z);
                                strArr3[1] = S02;
                                if (strArr3[z ? 1 : 0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (n6f.B(b22)) {
                                    strArr3[2] = ki6.M0(2131745828, str2).toLowerCase();
                                } else if (b22.self) {
                                    strArr3[2] = ki6.M0(2131745463, str2).toLowerCase();
                                }
                                int i15 = z ? 1 : 0;
                                int i16 = i15;
                                boolean z3 = z;
                                while (true) {
                                    if (i16 < i11) {
                                        String str3 = strArr[i16];
                                        i = i11;
                                        for (?? r9 = z3; r9 < 3; r9++) {
                                            String str4 = strArr3[r9];
                                            if (str4 != null && (str4.startsWith(str3) || g59.s(" ", str3, str4))) {
                                                i15 = 1;
                                                String p = n6f.p(b22);
                                                if (i15 == 0 && p != null && p.startsWith(str3)) {
                                                    i15 = 2;
                                                }
                                                if (i15 == 0) {
                                                    if (i15 == 1) {
                                                        arrayList6.add(nm.s0(b22.first_name, b22.last_name, str3));
                                                    } else {
                                                        arrayList6.add(nm.s0("@" + n6f.p(b22), null, "@" + str3));
                                                    }
                                                    arrayList5.add(b22);
                                                } else {
                                                    i16++;
                                                    i11 = i;
                                                    z3 = false;
                                                }
                                            }
                                        }
                                        String p2 = n6f.p(b22);
                                        if (i15 == 0) {
                                            i15 = 2;
                                        }
                                        if (i15 == 0) {
                                        }
                                    } else {
                                        i = i11;
                                    }
                                }
                            } else {
                                i = i11;
                                strArr = strArr2;
                            }
                            i12++;
                            strArr2 = strArr;
                            i11 = i;
                            str = null;
                            z = false;
                        }
                    }
                }
                break;
            case 9:
                TLRPC.Document document = (TLRPC.Document) obj2;
                uka.g(i3, (qzc) obj3, document, i2, new nka((pv0) obj, document, b2));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                jl9 jl9Var = (jl9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof ifd) {
                    ifd ifdVar = (ifd) tLObject2;
                    if (!ifdVar.gifts.isEmpty()) {
                        jl9Var.a(ifdVar.gifts.get(0));
                        break;
                    }
                }
                int i17 = i3 + 1;
                if (i17 < 6) {
                    nm.i3(new ir1((Object) str5, this.d, (Object) jl9Var, i17, (byte) 12), c3b.E3[i17]);
                    break;
                } else {
                    jl9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i18 = this.c;
                if (str6.equals(h7f.d(i18, str7))) {
                    rud rudVar = new rud();
                    b3c b3cVar = new b3c();
                    b3cVar.username = str7;
                    rudVar.collectible = b3cVar;
                    ConnectionsManager.getInstance(i18).sendRequest(rudVar, new mo3(str6, runnableArr, i18, str7, this.d));
                    break;
                } else {
                    h7f.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ y01(o11 o11Var, int i, Object obj, int i2, f11 f11Var, byte b) {
        this.a = b;
        this.b = o11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = f11Var;
    }

    public /* synthetic */ y01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ y01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ y01(TLObject tLObject, jl9 jl9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = jl9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
