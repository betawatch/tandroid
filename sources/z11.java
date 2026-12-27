// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class z11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z11(int i, TLRPC.User user, TLRPC.Document document, int i2, pw0 pw0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = pw0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fd A[LOOP:1: B:54:0x0193->B:73:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        g17 g17Var;
        String[] strArr;
        int i;
        byte b = this.a;
        int i2 = 3;
        String str = null;
        int i3 = this.d;
        int i4 = this.c;
        Object obj = this.e;
        Object obj2 = this.f;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                p21 p21Var = (p21) obj3;
                k21 k21Var = (k21) obj2;
                g21 g21Var = (g21) obj;
                byte b2 = g21Var.a;
                ArrayList arrayList = p21Var.P;
                e21 e21Var = p21Var.a;
                if (i4 == p21Var.b) {
                    int i5 = k21Var.g;
                    l21 l21Var = k21Var.a;
                    if (i5 == i3 && k21Var.e != null && arrayList.contains(k21Var)) {
                        k21Var.e = null;
                        p21Var.v--;
                        if (b2 == 1) {
                            p21Var.A(k21Var.h, e21Var.h(), k21Var.i);
                            k21Var.f = e21Var.j(new y20(p21Var, k21Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(k21Var);
                            if (b2 == 0) {
                                p21Var.x(k21Var.d, g21Var.c);
                                o21 o21Var = new o21(k21Var.b, k21Var.c, k21Var.d, g21Var.b, g21Var.c);
                                ArrayList arrayList2 = l21Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((o21) arrayList2.get(i6)).a.equals(k21Var.b)) {
                                        arrayList2.set(i6, o21Var);
                                    }
                                }
                                l21 l21Var2 = new l21(l21Var.a, 0, null, 0, l21Var.e);
                                l21Var2.f.add(o21Var);
                                e21Var.c(l21Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                p21 p21Var2 = (p21) obj3;
                f21 f21Var = (f21) obj2;
                g21 g21Var2 = (g21) obj;
                if (i4 == p21Var2.b) {
                    int i7 = f21Var.e;
                    long j = f21Var.a;
                    if (i7 == i3 && p21Var2.d.get(Long.valueOf(j)) == f21Var && f21Var.c != null) {
                        boolean z = p21Var2.F;
                        e21 e21Var2 = p21Var2.a;
                        long h = e21Var2.h();
                        f21Var.c = null;
                        p21Var2.v--;
                        byte b3 = g21Var2.a;
                        int i8 = g21Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        e21Var2.a("rejoin needed at " + j);
                                        p21Var2.e(false);
                                        p21Var2.c = (byte) 3;
                                        p21Var2.o = h;
                                        e21Var2.f();
                                        break;
                                    }
                                } else {
                                    p21Var2.A(f21Var.f, h, f21Var.g);
                                    e21Var2.a("resync at " + j);
                                    if (z) {
                                        p21Var2.z(g21Var2.d);
                                        break;
                                    } else {
                                        p21Var2.e(false);
                                        p21.d(p21Var2.l);
                                        p21Var2.l = null;
                                        p21Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                p21Var2.A(f21Var.f, h, f21Var.g);
                                f21Var.d = e21Var2.j(new y20(p21Var2, f21Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            f21Var.h = g21Var2.b;
                            f21Var.i = i8;
                            f21Var.j = g21Var2.e;
                            if (z) {
                                f21Var.l += i8;
                                HashMap hashMap = g21Var2.f;
                                if (hashMap != null) {
                                    p21Var2.I = hashMap;
                                    p21Var2.v(f21Var, hashMap);
                                }
                                p21Var2.i(f21Var, h);
                                break;
                            } else {
                                fc4 k = p21Var2.k();
                                double max = h - Math.max(f21Var.f, p21Var2.w);
                                if (f21Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                p21Var2.x(f21Var.b, i8);
                                p21Var2.w = h;
                                p21Var2.x = f21Var.b;
                                p21Var2.j();
                                p21Var2.w();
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
                if (mediaController.d1 == i4 && (g17Var = mediaController.G0) != null && mediaController.y0 != null && tL_error == null) {
                    mediaController.b1 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    g17Var.h = messages_messages.next_rate;
                    ms7.b0(i3).r1(messages_messages.users, messages_messages.chats, true, true);
                    wp7.w1(i3).q4(messages_messages.users, false);
                    wp7.w1(i3).j4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        hh7 hh7Var = new hh7(i3, messages_messages.messages.get(i10), false, true);
                        if (!hh7Var.e5() && !hashMap2.containsKey(Integer.valueOf(hh7Var.i1()))) {
                            arrayList3.add(0, hh7Var);
                            hashMap2.put(Integer.valueOf(hh7Var.i1()), hh7Var);
                            i9++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (pwa.J0) {
                        mediaController.a();
                    }
                    if (i9 != 0) {
                        q28.f(mediaController.y0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                jw9 jw9Var = (jw9) obj2;
                hod hodVar = (hod) obj;
                xv9 xv9Var = ((uv9) obj3).a;
                if (jw9Var.length() >= i4 && jw9Var.getSelectionStart() != jw9Var.getSelectionEnd() && hodVar.i0(xv9Var, 0, i3, i4)) {
                    xv9Var.n = true;
                    jw9Var.setSelection(i4);
                    xv9Var.n = false;
                    break;
                }
                break;
            case 4:
                jw9 jw9Var2 = (jw9) obj2;
                hod hodVar2 = (hod) obj;
                v1a v1aVar = (v1a) ((d79) obj3).b;
                if (jw9Var2.length() >= i4 && jw9Var2.getSelectionStart() != jw9Var2.getSelectionEnd()) {
                    if (hodVar2.w()) {
                        v1aVar.x = true;
                        jw9Var2.setSelection(i4);
                        v1aVar.x = false;
                        break;
                    } else if (hodVar2.i0(v1aVar, 0, i3, i4)) {
                        v1aVar.x = true;
                        jw9Var2.setSelection(i4);
                        v1aVar.x = false;
                        break;
                    }
                }
                break;
            case 5:
                jw9 jw9Var3 = (jw9) obj2;
                hod hodVar3 = (hod) obj;
                d2a d2aVar = (d2a) ((jc5) obj3).b;
                if (jw9Var3.length() >= i4 && jw9Var3.getSelectionStart() != jw9Var3.getSelectionEnd() && hodVar3.i0(d2aVar, 0, i3, i4)) {
                    d2aVar.K = true;
                    jw9Var3.setSelection(i4);
                    d2aVar.K = false;
                    break;
                }
                break;
            case 6:
                jw9 jw9Var4 = (jw9) obj2;
                hod hodVar4 = (hod) obj;
                q2a q2aVar = ((l2a) obj3).a;
                if (jw9Var4.length() >= i4 && jw9Var4.getSelectionStart() != jw9Var4.getSelectionEnd()) {
                    if (hodVar4.w()) {
                        q2aVar.J = true;
                        jw9Var4.setSelection(i4);
                        q2aVar.J = false;
                        break;
                    } else if (hodVar4.i0(q2aVar, 0, i3, i4)) {
                        q2aVar.J = true;
                        jw9Var4.setSelection(i4);
                        q2aVar.J = false;
                        break;
                    }
                }
                break;
            case 7:
                jw9 jw9Var5 = (jw9) obj2;
                hod hodVar5 = (hod) obj;
                q2a q2aVar2 = ((m2a) obj3).a;
                if (jw9Var5.length() >= i4 && jw9Var5.getSelectionStart() != jw9Var5.getSelectionEnd()) {
                    if (hodVar5.w()) {
                        q2aVar2.n = true;
                        jw9Var5.setSelection(i4);
                        q2aVar2.n = false;
                        break;
                    } else if (hodVar5.i0(q2aVar2, 1, i3, i4)) {
                        q2aVar2.n = true;
                        jw9Var5.setSelection(i4);
                        q2aVar2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                ica icaVar = (ica) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                icaVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    an.h3(new ek7((Object) icaVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) icaVar.L, (byte) 25));
                    break;
                } else {
                    String S0 = oo6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i12 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i12];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    int i13 = 0;
                    while (true) {
                        String str2 = str;
                        if (i13 >= arrayList4.size()) {
                            if (icaVar.K == null) {
                                icaVar.K = new ArrayList();
                                ArrayList arrayList8 = a03.r(i3).e0;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj4 = arrayList8.get(i14);
                                    i14++;
                                    xz2 xz2Var = (xz2) obj4;
                                    hca hcaVar = new hca();
                                    hcaVar.b = xz2Var;
                                    hcaVar.a = (xz2Var.i + " " + xz2Var.j).toLowerCase();
                                    (xz2Var.j + " " + xz2Var.i).toLowerCase();
                                    icaVar.K.add(hcaVar);
                                }
                            }
                            for (int i15 = 0; i15 < icaVar.K.size(); i15++) {
                                hca hcaVar2 = (hca) icaVar.K.get(i15);
                                if ((S0 != null && (hcaVar2.a.toLowerCase().contains(S0) || hcaVar2.a.toLowerCase().contains(S0))) || hcaVar2.a.toLowerCase().contains(lowerCase) || hcaVar2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(hcaVar2.b);
                                }
                            }
                            an.h3(new ek7((Object) icaVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            ArrayList arrayList9 = arrayList4;
                            TLRPC.User b22 = wp7.w1(i3).b2(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                            if (icaVar.w || !b22.self) {
                                String[] strArr3 = new String[i2];
                                strArr3[0] = a03.m(0, b22.first_name, b22.last_name).toLowerCase();
                                strArr = strArr2;
                                String S02 = oo6.D0().S0(strArr3[0], true, false);
                                strArr3[1] = S02;
                                if (strArr3[0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (nee.B(b22)) {
                                    strArr3[2] = oo6.M0(2131745828, str2).toLowerCase();
                                } else if (b22.self) {
                                    strArr3[2] = oo6.M0(2131745463, str2).toLowerCase();
                                }
                                boolean z2 = false;
                                int i16 = 0;
                                while (true) {
                                    if (i16 < i12) {
                                        String str3 = strArr[i16];
                                        i = i12;
                                        for (int i17 = 0; i17 < 3; i17++) {
                                            String str4 = strArr3[i17];
                                            if (str4 != null && (str4.startsWith(str3) || dd9.s(" ", str3, str4))) {
                                                z2 = true;
                                                String p = nee.p(b22);
                                                if (!z2 && p != null && p.startsWith(str3)) {
                                                    z2 = 2;
                                                }
                                                if (z2) {
                                                    i16++;
                                                    i12 = i;
                                                } else {
                                                    if (z2) {
                                                        arrayList6.add(an.s0(b22.first_name, b22.last_name, str3));
                                                    } else {
                                                        arrayList6.add(an.s0("@" + nee.p(b22), null, "@" + str3));
                                                    }
                                                    arrayList5.add(b22);
                                                }
                                            }
                                        }
                                        String p2 = nee.p(b22);
                                        if (!z2) {
                                            z2 = 2;
                                        }
                                        if (z2) {
                                        }
                                    } else {
                                        i = i12;
                                    }
                                }
                            } else {
                                i = i12;
                                strArr = strArr2;
                            }
                            i13++;
                            strArr2 = strArr;
                            arrayList4 = arrayList9;
                            i12 = i;
                            i2 = 3;
                            str = null;
                        }
                    }
                }
                break;
            case 9:
                TLRPC.Document document = (TLRPC.Document) obj2;
                eua.g(i4, (TLRPC.User) obj3, document, i3, new xta((pw0) obj, document, (byte) 0));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                qt9 qt9Var = (qt9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    if (!tL_payments_savedStarGifts.gifts.isEmpty()) {
                        qt9Var.a(tL_payments_savedStarGifts.gifts.get(0));
                        break;
                    }
                }
                int i18 = i4 + 1;
                if (i18 < 6) {
                    an.i3(new ts1((Object) str5, this.d, (Object) qt9Var, i18, (byte) 12), hdb.E3[i18]);
                    break;
                } else {
                    qt9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i19 = this.c;
                if (str6.equals(ife.d(i19, str7))) {
                    g1d g1dVar = new g1d();
                    z2c z2cVar = new z2c();
                    z2cVar.username = str7;
                    g1dVar.collectible = z2cVar;
                    ConnectionsManager.getInstance(i19).sendRequest(g1dVar, new lr3(str6, runnableArr, i19, str7, this.d));
                    break;
                } else {
                    ife.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ z11(p21 p21Var, int i, Object obj, int i2, g21 g21Var, byte b) {
        this.a = b;
        this.b = p21Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = g21Var;
    }

    public /* synthetic */ z11(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ z11(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ z11(TLObject tLObject, qt9 qt9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = qt9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
