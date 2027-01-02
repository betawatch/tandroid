// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class x6b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7b b;

    public /* synthetic */ x6b(e7b e7bVar, byte b) {
        this.a = b;
        this.b = e7bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h7b h7bVar;
        byte b = this.a;
        e7b e7bVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                HashMap hashMap = e7bVar.d;
                xj6 xj6Var = e7bVar.b;
                ArrayList arrayList = e7bVar.c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xj6Var.k(((Long) obj).longValue(), Boolean.FALSE);
                }
                for (ArrayList arrayList2 : hashMap.values()) {
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        xj6Var.k(((Long) obj2).longValue(), Boolean.FALSE);
                    }
                }
                arrayList.clear();
                hashMap.clear();
                e7bVar.d0.C1.clear();
                e7bVar.y.d.a();
                e7bVar.g(true);
                e7bVar.f(true);
                break;
            case 1:
                HashMap hashMap2 = e7bVar.d;
                ArrayList arrayList3 = e7bVar.c;
                j7b j7bVar = e7bVar.d0;
                e61 e61Var = e7bVar.w;
                if (!e61Var.U) {
                    int i3 = j7b.W1;
                    int i4 = j7bVar.a;
                    HashMap hashMap3 = j7bVar.n1;
                    ArrayList arrayList4 = j7bVar.m1;
                    HashMap hashMap4 = j7bVar.r1;
                    ArrayList arrayList5 = j7bVar.q1;
                    rd7 w1 = rd7.w1(i4);
                    int i5 = e7bVar.a;
                    if (i5 == 5) {
                        w6b w6bVar = j7bVar.O1;
                        if (w6bVar != null) {
                            w6bVar.a(arrayList3);
                        }
                        j7bVar.dismiss();
                        break;
                    } else if (i5 == 1) {
                        f5e f5eVar = new f5e();
                        f5eVar.id = new ArrayList<>();
                        f5eVar.id.addAll(arrayList3);
                        e61Var.setLoading(true);
                        ConnectionsManager.getInstance(j7bVar.a).sendRequest(f5eVar, new fja(e7bVar, w1, (byte) 15));
                        break;
                    } else if (i5 == 0) {
                        int i6 = j7bVar.G1;
                        if (i6 == 3) {
                            h7bVar = new h7b(j7bVar.G1, j7bVar.a, new ArrayList(j7b.I0(arrayList5, hashMap4)));
                            ArrayList arrayList6 = h7bVar.c;
                            arrayList6.clear();
                            arrayList6.addAll(arrayList5);
                            HashMap hashMap5 = h7bVar.d;
                            hashMap5.clear();
                            hashMap5.putAll(hashMap4);
                        } else if (i6 == 2) {
                            h7bVar = new h7b(i6, j7bVar.a, j7bVar.p1);
                        } else if (i6 == 4) {
                            h7bVar = new h7b(j7bVar.G1, j7bVar.a, new ArrayList(j7b.I0(arrayList4, hashMap3)));
                            ArrayList arrayList7 = h7bVar.c;
                            arrayList7.clear();
                            arrayList7.addAll(arrayList4);
                            HashMap hashMap6 = h7bVar.d;
                            hashMap6.clear();
                            hashMap6.putAll(hashMap3);
                        } else {
                            h7bVar = new h7b(i6, j7bVar.a, (ArrayList) null);
                        }
                        j7bVar.C0(h7bVar, new t88(j7bVar, (byte) 1), false);
                        break;
                    } else if (i5 == 2) {
                        if (j7bVar.S1) {
                            j7bVar.B0();
                            j7bVar.C0(new h7b(2, j7bVar.a, arrayList3), new t88(j7bVar, (byte) 1), false);
                            break;
                        } else {
                            j7bVar.B0();
                            j7bVar.k1.E(0);
                            break;
                        }
                    } else if (i5 == 3) {
                        if (j7bVar.S1) {
                            HashSet I0 = j7b.I0(arrayList3, hashMap2);
                            if (!I0.isEmpty()) {
                                j7bVar.B0();
                                h7b h7bVar2 = new h7b(3, j7bVar.a, new ArrayList(I0));
                                ArrayList arrayList8 = h7bVar2.c;
                                arrayList8.clear();
                                arrayList8.addAll(arrayList3);
                                HashMap hashMap7 = h7bVar2.d;
                                hashMap7.clear();
                                hashMap7.putAll(hashMap2);
                                j7bVar.C0(h7bVar2, new v6b(e7bVar, (byte) 1), false);
                                break;
                            }
                        } else if (!j7b.I0(arrayList3, hashMap2).isEmpty()) {
                            j7bVar.G1 = 3;
                            j7bVar.B0();
                            j7bVar.k1.E(0);
                            break;
                        }
                    } else if (i5 == 6) {
                        HashSet I02 = j7b.I0(arrayList3, hashMap2);
                        e61Var.setLoading(true);
                        o3b S1 = rd7.w1(j7bVar.a).S1();
                        v6b v6bVar = new v6b(e7bVar, (byte) 2);
                        int i7 = S1.a;
                        u5e u5eVar = new u5e();
                        u5eVar.id = new ArrayList<>();
                        u5eVar.my_stories_from = true;
                        HashSet hashSet = S1.L;
                        u5eVar.limit = hashSet.size();
                        int size3 = S1.N - hashSet.size();
                        S1.N = size3;
                        if (size3 < 0) {
                            S1.N = 0;
                        }
                        hashSet.clear();
                        Iterator it = I02.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            r2c n1 = rd7.w1(i7).n1(l.longValue());
                            if (!(n1 instanceof z2c)) {
                                hashSet.add(l);
                                u5eVar.id.add(n1);
                            }
                        }
                        S1.N = hashSet.size() + S1.N;
                        u5eVar.limit = Math.max(u5eVar.limit, hashSet.size());
                        ConnectionsManager.getInstance(i7).sendRequest(u5eVar, new xfa(v6bVar, (byte) 7));
                        break;
                    } else {
                        j7bVar.G1 = i5;
                        j7bVar.B0();
                        j7bVar.k1.E(0);
                        break;
                    }
                }
                break;
            default:
                j7b j7bVar2 = e7bVar.d0;
                if (j7bVar2.H1) {
                    j7bVar2.F1 = 5;
                    j7bVar2.k1.E(1);
                    break;
                } else {
                    j7b j7bVar3 = new j7b(e7bVar.getContext(), j7bVar2.K0);
                    j7bVar3.O1 = new w6b(e7bVar, b2);
                    j7bVar3.J1 = j7bVar2.J1;
                    j7bVar3.show();
                    break;
                }
        }
    }
}
