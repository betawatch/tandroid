// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class z01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ z01(o11 o11Var, int i, m11 m11Var, int i2, e11 e11Var, f11 f11Var) {
        this.a = (byte) 0;
        this.d = o11Var;
        this.b = i;
        this.e = m11Var;
        this.c = i2;
        this.f = e11Var;
        this.h = f11Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r13v14, types: [ki6] */
    /* JADX WARN: Type inference failed for: r6v10, types: [ki6] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        String str;
        String str2;
        String str3;
        ?? r10;
        String p;
        byte b = this.a;
        int i2 = this.c;
        ?? r7 = 0;
        int i3 = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                o11 o11Var = (o11) obj4;
                m11 m11Var = (m11) obj3;
                e11 e11Var = (e11) obj2;
                f11 f11Var = (f11) obj;
                if (i3 == o11Var.b) {
                    int i4 = m11Var.f;
                    String str4 = m11Var.a;
                    if (i4 == i2) {
                        TreeMap treeMap = o11Var.d;
                        long j = e11Var.a;
                        if (treeMap.get(Long.valueOf(j)) == e11Var && e11Var.k.get(str4) == m11Var && m11Var.d != null) {
                            d11 d11Var = o11Var.a;
                            long h = d11Var.h();
                            m11Var.d = null;
                            o11Var.v--;
                            byte b2 = f11Var.a;
                            if (b2 == 0) {
                                m11Var.i = f11Var.b;
                                int i5 = f11Var.c;
                                m11Var.j = i5;
                                e11Var.l += i5;
                                o11Var.x(m11Var.c, i5);
                                o11Var.J.put(str4, Integer.valueOf(m11Var.c));
                                o11Var.i(e11Var, h);
                                break;
                            } else if (b2 == 1) {
                                o11Var.A(m11Var.g, h, m11Var.h);
                                m11Var.e = d11Var.j(new fx0(o11Var, e11Var, m11Var, (byte) 4), 100L);
                                break;
                            } else if (b2 == 2) {
                                StringBuilder o = vs8.o(j, "resync at video ", " ch ");
                                o.append(m11Var.b);
                                d11Var.a(o.toString());
                                o11Var.z(f11Var.d);
                                break;
                            } else if (b2 == 3) {
                                d11Var.a("rejoin needed at video " + j);
                                o11Var.e(false);
                                o11Var.c = (byte) 3;
                                o11Var.o = h;
                                d11Var.f();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                e42 e42Var = (e42) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                e42Var.getClass();
                String lowerCase = ((String) obj3).trim().toLowerCase();
                if (lowerCase.length() != 0) {
                    String S0 = ki6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i6 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr = new String[i6];
                    strArr[0] = lowerCase;
                    if (S0 != null) {
                        strArr[1] = S0;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                    int i7 = 0;
                    while (i7 < arrayList.size()) {
                        ex2 ex2Var = (ex2) arrayList.get(i7);
                        e42 e42Var2 = e42Var;
                        String lowerCase2 = hx2.m(r7, ex2Var.i, ex2Var.j).toLowerCase();
                        ArrayList arrayList5 = arrayList;
                        String S02 = ki6.D0().S0(lowerCase2, true, r7);
                        qzc qzcVar = ex2Var.m;
                        String[] strArr2 = strArr;
                        if (qzcVar != null) {
                            String lowerCase3 = hx2.m(r7, qzcVar.first_name, qzcVar.last_name).toLowerCase();
                            str2 = ki6.D0().S0(lowerCase2, true, r7);
                            str = lowerCase3;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        if (lowerCase2.equals(S02)) {
                            S02 = null;
                        }
                        boolean z = r7;
                        int i8 = r7;
                        while (i8 < i6) {
                            int i9 = i8;
                            String str5 = strArr2[i9];
                            if ((str == null || !(str.startsWith(str5) || g59.s(" ", str5, str))) && (str2 == null || !(str2.startsWith(str5) || g59.s(" ", str5, str2)))) {
                                str3 = str;
                                qzc qzcVar2 = ex2Var.m;
                                r10 = (qzcVar2 == null || (p = n6f.p(qzcVar2)) == null || !p.startsWith(str5)) ? (lowerCase2.startsWith(str5) || g59.s(" ", str5, lowerCase2) || (S02 != null && (S02.startsWith(str5) || g59.s(" ", str5, S02)))) ? 3 : z : 2;
                            } else {
                                str3 = str;
                                r10 = 1;
                            }
                            String str6 = lowerCase2;
                            if (r10 == 0 || (ex2Var.e.isEmpty() && ex2Var.g.isEmpty())) {
                                lowerCase2 = str6;
                                z = r10;
                                str = str3;
                                i8 = i9 + 1;
                            } else {
                                if (r10 == 3) {
                                    arrayList4.add(nm.s0(ex2Var.i, ex2Var.j, str5));
                                } else {
                                    qzc qzcVar3 = ex2Var.m;
                                    if (r10 == 1) {
                                        arrayList4.add(nm.s0(qzcVar3.first_name, qzcVar3.last_name, str5));
                                    } else {
                                        arrayList4.add(nm.s0("@" + n6f.p(qzcVar3), null, "@" + str5));
                                    }
                                }
                                qzc qzcVar4 = ex2Var.m;
                                if (qzcVar4 != null) {
                                    longSparseIntArray.put(qzcVar4.id, 1);
                                }
                                arrayList3.add(ex2Var);
                                i7++;
                                e42Var = e42Var2;
                                arrayList = arrayList5;
                                strArr = strArr2;
                                r7 = 0;
                            }
                        }
                        i7++;
                        e42Var = e42Var2;
                        arrayList = arrayList5;
                        strArr = strArr2;
                        r7 = 0;
                    }
                    e42 e42Var3 = e42Var;
                    String[] strArr3 = strArr;
                    int i10 = 0;
                    while (i10 < arrayList2.size()) {
                        rxb rxbVar = (rxb) arrayList2.get(i10);
                        if (longSparseIntArray.indexOfKey(rxbVar.user_id) < 0) {
                            qzc b22 = gj7.w1(i3).b2(Long.valueOf(rxbVar.user_id));
                            String lowerCase4 = hx2.m(0, b22.first_name, b22.last_name).toLowerCase();
                            String S03 = ki6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            int i11 = 0;
                            char c = 0;
                            while (i11 < i6) {
                                String str7 = strArr3[i11];
                                if (lowerCase4.startsWith(str7) || g59.s(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || g59.s(" ", str7, S03)))) {
                                    i = i10;
                                    c = 1;
                                } else {
                                    i = i10;
                                    String p2 = n6f.p(b22);
                                    if (p2 != null && p2.startsWith(str7)) {
                                        c = 2;
                                    }
                                }
                                if (c == 0 || b22.phone == null) {
                                    i11++;
                                    i10 = i;
                                } else {
                                    if (c == 1) {
                                        arrayList4.add(nm.s0(b22.first_name, b22.last_name, str7));
                                    } else {
                                        arrayList4.add(nm.s0("@" + n6f.p(b22), null, "@" + str7));
                                    }
                                    arrayList3.add(b22);
                                    i10 = i + 1;
                                }
                            }
                        }
                        i = i10;
                        i10 = i + 1;
                    }
                    nm.h3(new qv6((Object) e42Var3, this.c, (Object) arrayList3, (Object) arrayList4, (byte) 14));
                    break;
                } else {
                    e42Var.f = -1;
                    nm.h3(new qv6((Object) e42Var, e42Var.f, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 14));
                    break;
                }
                break;
            case 2:
                c18 c18Var = (c18) obj;
                l18.e(this.b, this.c, c18Var.i(), new y08(c18Var, (byte) 3), (dec) obj3, (wie) obj2, (Context) obj4);
                break;
            case 3:
                do9 do9Var = (do9) obj3;
                che cheVar = (che) obj2;
                in9 in9Var = (in9) obj;
                jn9 jn9Var = (jn9) ((cj9) obj4).c;
                if (do9Var.length() >= i3 && do9Var.getSelectionStart() != do9Var.getSelectionEnd() && cheVar.i0(in9Var.A0(), 0, i2, i3)) {
                    jn9Var.d = true;
                    do9Var.setSelection(i3);
                    jn9Var.d = false;
                    break;
                }
                break;
            default:
                String str8 = (String) obj4;
                String str9 = (String) obj2;
                TLObject tLObject = (TLObject) obj;
                HashMap hashMap = h7f.a;
                if (hashMap.get(str8) == ((Runnable[]) obj3)[0]) {
                    long e = h7f.e(i3, str9);
                    if (e != 0) {
                        if (!(tLObject instanceof j8d) || !((j8d) tLObject).bot_allowed) {
                            int i12 = i2 + 1;
                            h7f.f(i3, i12 < 12 ? 5000L : 15000L, str9, i12);
                            break;
                        } else {
                            hashMap.remove(str8);
                            h7f.b(i3, str9, e);
                            break;
                        }
                    } else {
                        hashMap.remove(str8);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ z01(e42 e42Var, String str, ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        this.a = (byte) 1;
        this.d = e42Var;
        this.e = str;
        this.f = arrayList;
        this.h = arrayList2;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ z01(Context context, int i, int i2, dec decVar, wie wieVar, c18 c18Var) {
        this.a = (byte) 2;
        this.d = context;
        this.b = i;
        this.c = i2;
        this.e = decVar;
        this.f = wieVar;
        this.h = c18Var;
    }

    public /* synthetic */ z01(Object obj, Object obj2, int i, Object obj3, Object obj4, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.f = obj3;
        this.h = obj4;
        this.c = i2;
    }
}
