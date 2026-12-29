// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class z01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z01(int i, k2d k2dVar, TLRPC.Document document, int i2, pv0 pv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = k2dVar;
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
        cw6 cw6Var;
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
                p11 p11Var = (p11) obj3;
                k11 k11Var = (k11) obj2;
                g11 g11Var = (g11) obj;
                byte b3 = g11Var.a;
                ArrayList arrayList = p11Var.P;
                e11 e11Var = p11Var.a;
                if (i3 == p11Var.b) {
                    int i4 = k11Var.g;
                    l11 l11Var = k11Var.a;
                    if (i4 == i2 && k11Var.e != null && arrayList.contains(k11Var)) {
                        k11Var.e = null;
                        p11Var.v--;
                        if (b3 == 1) {
                            p11Var.A(k11Var.h, e11Var.h(), k11Var.i);
                            k11Var.f = e11Var.j(new j20(p11Var, k11Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(k11Var);
                            if (b3 == 0) {
                                p11Var.x(k11Var.d, g11Var.c);
                                o11 o11Var = new o11(k11Var.b, k11Var.c, k11Var.d, g11Var.b, g11Var.c);
                                ArrayList arrayList2 = l11Var.f;
                                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                    if (((o11) arrayList2.get(i5)).a.equals(k11Var.b)) {
                                        arrayList2.set(i5, o11Var);
                                    }
                                }
                                l11 l11Var2 = new l11(l11Var.a, 0, null, 0, l11Var.e);
                                l11Var2.f.add(o11Var);
                                e11Var.c(l11Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                p11 p11Var2 = (p11) obj3;
                f11 f11Var = (f11) obj2;
                g11 g11Var2 = (g11) obj;
                if (i3 == p11Var2.b) {
                    int i6 = f11Var.e;
                    long j = f11Var.a;
                    if (i6 == i2 && p11Var2.d.get(Long.valueOf(j)) == f11Var && f11Var.c != null) {
                        boolean z2 = p11Var2.F;
                        e11 e11Var2 = p11Var2.a;
                        long h = e11Var2.h();
                        f11Var.c = null;
                        p11Var2.v--;
                        byte b4 = g11Var2.a;
                        int i7 = g11Var2.c;
                        if (b4 != 0) {
                            if (b4 != 1) {
                                if (b4 != 2) {
                                    if (b4 == 3) {
                                        e11Var2.a("rejoin needed at " + j);
                                        p11Var2.e(false);
                                        p11Var2.c = (byte) 3;
                                        p11Var2.o = h;
                                        e11Var2.f();
                                        break;
                                    }
                                } else {
                                    p11Var2.A(f11Var.f, h, f11Var.g);
                                    e11Var2.a("resync at " + j);
                                    if (z2) {
                                        p11Var2.z(g11Var2.d);
                                        break;
                                    } else {
                                        p11Var2.e(false);
                                        p11.d(p11Var2.l);
                                        p11Var2.l = null;
                                        p11Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                p11Var2.A(f11Var.f, h, f11Var.g);
                                f11Var.d = e11Var2.j(new j20(p11Var2, f11Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            f11Var.h = g11Var2.b;
                            f11Var.i = i7;
                            f11Var.j = g11Var2.e;
                            if (z2) {
                                f11Var.l += i7;
                                HashMap hashMap = g11Var2.f;
                                if (hashMap != null) {
                                    p11Var2.I = hashMap;
                                    p11Var2.v(f11Var, hashMap);
                                }
                                p11Var2.i(f11Var, h);
                                break;
                            } else {
                                s84 k = p11Var2.k();
                                double max = h - Math.max(f11Var.f, p11Var2.w);
                                if (f11Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i7);
                                p11Var2.x(f11Var.b, i7);
                                p11Var2.w = h;
                                p11Var2.x = f11Var.b;
                                p11Var2.j();
                                p11Var2.w();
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
                if (mediaController.d1 == i3 && (cw6Var = mediaController.G0) != null && mediaController.y0 != null && tL_error == null) {
                    mediaController.b1 = false;
                    ifd ifdVar = (ifd) tLObject;
                    cw6Var.h = ifdVar.next_rate;
                    cn7.c0(i2).s1(ifdVar.users, ifdVar.chats, true, true);
                    mk7.w1(i2).o4(ifdVar.users, false);
                    mk7.w1(i2).h4(ifdVar.chats, false);
                    int size = ifdVar.messages.size();
                    int i8 = 0;
                    for (int i9 = 0; i9 < size; i9++) {
                        dc7 dc7Var = new dc7(i2, ifdVar.messages.get(i9), false, true);
                        if (!dc7Var.g5() && !hashMap2.containsKey(Integer.valueOf(dc7Var.j1()))) {
                            arrayList3.add(0, dc7Var);
                            hashMap2.put(Integer.valueOf(dc7Var.j1()), dc7Var);
                            i8++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (apa.J0) {
                        mediaController.a();
                    }
                    if (i8 != 0) {
                        ex7.f(mediaController.y0.K1).k(77, Integer.valueOf(i8));
                        break;
                    }
                }
                break;
            case 3:
                wp9 wp9Var = (wp9) obj2;
                yje yjeVar = (yje) obj;
                kp9 kp9Var = ((hp9) obj3).a;
                if (wp9Var.length() >= i3 && wp9Var.getSelectionStart() != wp9Var.getSelectionEnd() && yjeVar.i0(kp9Var, 0, i2, i3)) {
                    kp9Var.n = true;
                    wp9Var.setSelection(i3);
                    kp9Var.n = false;
                    break;
                }
                break;
            case 4:
                wp9 wp9Var2 = (wp9) obj2;
                yje yjeVar2 = (yje) obj;
                gv9 gv9Var = (gv9) ((xa8) obj3).b;
                if (wp9Var2.length() >= i3 && wp9Var2.getSelectionStart() != wp9Var2.getSelectionEnd()) {
                    if (yjeVar2.w()) {
                        gv9Var.x = true;
                        wp9Var2.setSelection(i3);
                        gv9Var.x = false;
                        break;
                    } else if (yjeVar2.i0(gv9Var, 0, i2, i3)) {
                        gv9Var.x = true;
                        wp9Var2.setSelection(i3);
                        gv9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                wp9 wp9Var3 = (wp9) obj2;
                yje yjeVar3 = (yje) obj;
                ov9 ov9Var = (ov9) ((h39) obj3).b;
                if (wp9Var3.length() >= i3 && wp9Var3.getSelectionStart() != wp9Var3.getSelectionEnd() && yjeVar3.i0(ov9Var, 0, i2, i3)) {
                    ov9Var.K = true;
                    wp9Var3.setSelection(i3);
                    ov9Var.K = false;
                    break;
                }
                break;
            case 6:
                wp9 wp9Var4 = (wp9) obj2;
                yje yjeVar4 = (yje) obj;
                bw9 bw9Var = ((wv9) obj3).a;
                if (wp9Var4.length() >= i3 && wp9Var4.getSelectionStart() != wp9Var4.getSelectionEnd()) {
                    if (yjeVar4.w()) {
                        bw9Var.J = true;
                        wp9Var4.setSelection(i3);
                        bw9Var.J = false;
                        break;
                    } else if (yjeVar4.i0(bw9Var, 0, i2, i3)) {
                        bw9Var.J = true;
                        wp9Var4.setSelection(i3);
                        bw9Var.J = false;
                        break;
                    }
                }
                break;
            case 7:
                wp9 wp9Var5 = (wp9) obj2;
                yje yjeVar5 = (yje) obj;
                bw9 bw9Var2 = ((xv9) obj3).a;
                if (wp9Var5.length() >= i3 && wp9Var5.getSelectionStart() != wp9Var5.getSelectionEnd()) {
                    if (yjeVar5.w()) {
                        bw9Var2.n = true;
                        wp9Var5.setSelection(i3);
                        bw9Var2.n = false;
                        break;
                    } else if (yjeVar5.i0(bw9Var2, 1, i2, i3)) {
                        bw9Var2.n = true;
                        wp9Var5.setSelection(i3);
                        bw9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                j5a j5aVar = (j5a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                j5aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i10 = this.c;
                if (length == 0) {
                    nm.h3(new xe7((Object) j5aVar, i10, (Object) new ArrayList(), (Object) new ArrayList(), (Object) j5aVar.L, (byte) 25));
                    break;
                } else {
                    String S0 = fj6.D0().S0(lowerCase, true, false);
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
                            if (j5aVar.K == null) {
                                j5aVar.K = new ArrayList();
                                ArrayList arrayList8 = jx2.r(i2).e0;
                                int size2 = arrayList8.size();
                                int i13 = 0;
                                while (i13 < size2) {
                                    Object obj4 = arrayList8.get(i13);
                                    i13++;
                                    gx2 gx2Var = (gx2) obj4;
                                    i5a i5aVar = new i5a();
                                    i5aVar.b = gx2Var;
                                    i5aVar.a = (gx2Var.i + " " + gx2Var.j).toLowerCase();
                                    (gx2Var.j + " " + gx2Var.i).toLowerCase();
                                    j5aVar.K.add(i5aVar);
                                }
                            }
                            for (int i14 = 0; i14 < j5aVar.K.size(); i14++) {
                                i5a i5aVar2 = (i5a) j5aVar.K.get(i14);
                                if ((S0 != null && (i5aVar2.a.toLowerCase().contains(S0) || i5aVar2.a.toLowerCase().contains(S0))) || i5aVar2.a.toLowerCase().contains(lowerCase) || i5aVar2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(i5aVar2.b);
                                }
                            }
                            nm.h3(new xe7((Object) j5aVar, i10, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            k2d b22 = mk7.w1(i2).b2(Long.valueOf(((zzb) arrayList4.get(i12)).user_id));
                            if (j5aVar.w || !b22.self) {
                                String[] strArr3 = new String[3];
                                strArr = strArr2;
                                strArr3[z ? 1 : 0] = jx2.m(z ? 1 : 0, b22.first_name, b22.last_name).toLowerCase();
                                String S02 = fj6.D0().S0(strArr3[z ? 1 : 0], true, z);
                                strArr3[1] = S02;
                                if (strArr3[z ? 1 : 0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (faf.B(b22)) {
                                    strArr3[2] = fj6.M0(2131745795, str2).toLowerCase();
                                } else if (b22.self) {
                                    strArr3[2] = fj6.M0(2131745430, str2).toLowerCase();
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
                                            if (str4 != null && (str4.startsWith(str3) || y69.s(" ", str3, str4))) {
                                                i15 = 1;
                                                String p = faf.p(b22);
                                                if (i15 == 0 && p != null && p.startsWith(str3)) {
                                                    i15 = 2;
                                                }
                                                if (i15 == 0) {
                                                    if (i15 == 1) {
                                                        arrayList6.add(nm.s0(b22.first_name, b22.last_name, str3));
                                                    } else {
                                                        arrayList6.add(nm.s0("@" + faf.p(b22), null, "@" + str3));
                                                    }
                                                    arrayList5.add(b22);
                                                } else {
                                                    i16++;
                                                    i11 = i;
                                                    z3 = false;
                                                }
                                            }
                                        }
                                        String p2 = faf.p(b22);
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
                pma.g(i3, (k2d) obj3, document, i2, new ima((pv0) obj, document, b2));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                yn9 yn9Var = (yn9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof cid) {
                    cid cidVar = (cid) tLObject2;
                    if (!cidVar.gifts.isEmpty()) {
                        yn9Var.a(cidVar.gifts.get(0));
                        break;
                    }
                }
                int i17 = i3 + 1;
                if (i17 < 6) {
                    nm.i3(new kr1((Object) str5, this.d, (Object) yn9Var, i17, (byte) 12), v4b.E3[i17]);
                    break;
                } else {
                    yn9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i18 = this.c;
                if (str6.equals(zaf.d(i18, str7))) {
                    mxd mxdVar = new mxd();
                    s5c s5cVar = new s5c();
                    s5cVar.username = str7;
                    mxdVar.collectible = s5cVar;
                    ConnectionsManager.getInstance(i18).sendRequest(mxdVar, new no3(str6, runnableArr, i18, str7, this.d));
                    break;
                } else {
                    zaf.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ z01(p11 p11Var, int i, Object obj, int i2, g11 g11Var, byte b) {
        this.a = b;
        this.b = p11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = g11Var;
    }

    public /* synthetic */ z01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ z01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ z01(TLObject tLObject, yn9 yn9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = yn9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
