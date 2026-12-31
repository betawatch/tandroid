// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ TLObject r;

    public /* synthetic */ wm3(cw6 cw6Var, TLObject tLObject, ArrayList arrayList, int i, bm6 bm6Var, rzc rzcVar, zkd zkdVar, int i2) {
        this.a = (byte) 2;
        this.b = cw6Var;
        this.h = tLObject;
        this.n = arrayList;
        this.c = i;
        this.e = bm6Var;
        this.f = rzcVar;
        this.r = zkdVar;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ArrayList arrayList = this.n;
        int i2 = this.d;
        TLObject tLObject = this.r;
        Object obj = this.f;
        Object obj2 = this.e;
        int i3 = this.c;
        TLObject tLObject2 = this.h;
        Object obj3 = this.b;
        int i4 = 0;
        switch (b) {
            case 0:
                in3 in3Var = (in3) obj3;
                jxb jxbVar = (jxb) obj2;
                String str = (String) obj;
                oee oeeVar = (oee) tLObject;
                an3 an3Var = in3Var.n0;
                ArrayList arrayList2 = in3Var.M;
                ArrayList arrayList3 = in3Var.L;
                int i5 = in3Var.w0;
                if (i3 == in3Var.T && (i2 <= 0 || i2 == in3Var.h0)) {
                    in3Var.H0--;
                    if (jxbVar == null) {
                        in3Var.f0 = str;
                        pnd pndVar = (pnd) tLObject2;
                        wi7.c0(i5).s1(pndVar.users, pndVar.chats, true, true);
                        gg7.w1(i5).o4(pndVar.users, false);
                        gg7.w1(i5).h4(pndVar.chats, false);
                        if (oeeVar.offset_id == 0) {
                            arrayList2.clear();
                        }
                        in3Var.g0 = pndVar.next_rate;
                        int i6 = 0;
                        while (i6 < pndVar.messages.size()) {
                            fac facVar = pndVar.messages.get(i6);
                            int i7 = gg7.w1(i5).Z.get(z77.E0(facVar));
                            if (i7 == 0 || facVar.id > i7) {
                                z77 z77Var = (z77) arrayList.get(i6);
                                if (!arrayList3.isEmpty()) {
                                    for (int i8 = i4; i8 < arrayList3.size(); i8++) {
                                        z77 z77Var2 = (z77) arrayList3.get(i8);
                                        if (z77Var2 == null || z77Var == null || z77Var.j1() != z77Var2.j1() || z77.E0(z77Var.k) != z77.E0(z77Var2.k)) {
                                        }
                                    }
                                }
                                arrayList2.add(z77Var);
                                Integer num = (Integer) (facVar.out ? gg7.w1(i5).V : gg7.w1(i5).U).get(Long.valueOf(z77.E0(facVar)));
                                if (num != null) {
                                    facVar.unread = num.intValue() < facVar.id;
                                }
                            }
                            i6++;
                            i4 = 0;
                        }
                        in3Var.R = true;
                        in3Var.a0 = pndVar.messages.size() != 20;
                        if (i2 > 0) {
                            in3Var.k0 = i2;
                            if (in3Var.j0 != i2) {
                                in3Var.s.clear();
                            }
                            if (in3Var.i0 != i2) {
                                an3Var.b();
                            }
                        }
                        an3Var.f(in3Var.s, in3Var.z0);
                        nj3 nj3Var = in3Var.Y;
                        if (nj3Var != null) {
                            nj3Var.d(in3Var.H0 > 0, true);
                            in3Var.Y.c();
                        }
                        in3Var.K0 = true;
                        in3Var.L0 = true;
                        i = 0;
                        in3Var.d = false;
                        nve nveVar = in3Var.I0;
                        if (nveVar != null) {
                            ((TextView) nveVar.b).setText(rf6.a0(null, null, 2131745279, in3Var.d0));
                        }
                        in3Var.f();
                        in3Var.S = i;
                        break;
                    }
                }
                i = 0;
                in3Var.S = i;
                break;
            case 1:
                in3 in3Var2 = (in3) obj3;
                jxb jxbVar2 = (jxb) obj2;
                String str2 = (String) obj;
                lee leeVar = (lee) tLObject;
                an3 an3Var2 = in3Var2.n0;
                ArrayList arrayList4 = in3Var2.L;
                int i9 = in3Var2.w0;
                if (i3 == in3Var2.X && (i2 <= 0 || i2 == in3Var2.h0)) {
                    in3Var2.H0--;
                    if (jxbVar2 == null) {
                        in3Var2.f0 = str2;
                        pnd pndVar2 = (pnd) tLObject2;
                        wi7.c0(i9).s1(pndVar2.users, pndVar2.chats, true, true);
                        gg7.w1(i9).o4(pndVar2.users, false);
                        gg7.w1(i9).h4(pndVar2.chats, false);
                        if (leeVar.add_offset == 0) {
                            arrayList4.clear();
                        }
                        in3Var2.g0 = pndVar2.next_rate;
                        for (int i10 = 0; i10 < pndVar2.messages.size(); i10++) {
                            fac facVar2 = pndVar2.messages.get(i10);
                            int i11 = gg7.w1(i9).Z.get(z77.E0(facVar2));
                            if (i11 == 0 || facVar2.id > i11) {
                                arrayList4.add((z77) arrayList.get(i10));
                            }
                        }
                        in3Var2.R = true;
                        in3Var2.b0 = pndVar2.messages.size() != 20;
                        if (i2 > 0) {
                            in3Var2.k0 = i2;
                            if (in3Var2.j0 != i2) {
                                in3Var2.s.clear();
                            }
                            if (in3Var2.i0 != i2) {
                                an3Var2.b();
                            }
                        }
                        an3Var2.f(in3Var2.s, in3Var2.z0);
                        nj3 nj3Var2 = in3Var2.Y;
                        if (nj3Var2 != null) {
                            nj3Var2.d(in3Var2.H0 > 0, true);
                            in3Var2.Y.c();
                        }
                        in3Var2.f();
                    }
                }
                in3Var2.U = 0;
                break;
            default:
                cw6 cw6Var = (cw6) obj3;
                bm6 bm6Var = (bm6) obj2;
                zkd zkdVar = (zkd) tLObject;
                dpd dpdVar = (dpd) tLObject2;
                ArrayList arrayList5 = this.n;
                arrayList5.set(i3, dpdVar);
                bm6Var.k(((rzc) obj).id, dpdVar);
                if (bm6Var.m() == zkdVar.sets.size()) {
                    while (i4 < arrayList5.size()) {
                        if (arrayList5.get(i4) == null) {
                            arrayList5.remove(i4);
                            i4--;
                        }
                        i4++;
                    }
                    cw6Var.C1(this.d, arrayList5, false, (int) (System.currentTimeMillis() / 1000), zkdVar.hash2, null);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wm3(in3 in3Var, int i, int i2, jxb jxbVar, String str, TLObject tLObject, TLMethod tLMethod, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = in3Var;
        this.c = i;
        this.d = i2;
        this.e = jxbVar;
        this.f = str;
        this.h = tLObject;
        this.r = tLMethod;
        this.n = arrayList;
    }
}
