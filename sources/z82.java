// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z82 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b(Object obj, Object obj2) {
        final g1a g1aVar = (g1a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = g1aVar.V;
        ArrayList arrayList3 = g1aVar.b0;
        int i = g1aVar.T;
        final byte b = 0;
        int i2 = 0;
        final byte b2 = 1;
        if (TextUtils.isEmpty(g1aVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    arrayList.add(aff.t(rf6.M0(2131745268, null), rf6.M0(g1aVar.a0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: cm3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            g1a g1aVar2 = g1aVar;
                            switch (b3) {
                                case 0:
                                    g1aVar2.a0 = !g1aVar2.a0;
                                    g1aVar2.O(true);
                                    if (g1aVar2.a0) {
                                        pm.x1(g1aVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                                default:
                                    g1aVar2.Z = !g1aVar2.Z;
                                    g1aVar2.O(true);
                                    if (g1aVar2.Z) {
                                        pm.x1(g1aVar2.j0.getParentActivity().getCurrentFocus());
                                        break;
                                    }
                                    break;
                            }
                        }
                    }));
                } else {
                    arrayList.add(aff.s(rf6.M0(2131745268, null)));
                }
                int size = arrayList3.size();
                if (!g1aVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i3 = 0; i3 < size; i3++) {
                    aff x = aff.x((TLObject) arrayList3.get(i3));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = gg7.w1(i).W4;
            hf7 hf7Var = hashMap == null ? null : (hf7) hashMap.get(0L);
            if (hf7Var == null) {
                arrayList.add(aff.p(30));
                arrayList.add(aff.p(29));
                arrayList.add(aff.p(29));
                arrayList.add(aff.p(29));
                arrayList.add(aff.p(29));
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = hf7Var.b;
            int size2 = arrayList5.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj3 = arrayList5.get(i4);
                i4++;
                TLObject tLObject = (TLObject) obj3;
                if (tLObject instanceof iqb) {
                    iqb iqbVar = (iqb) tLObject;
                    iqb O0 = gg7.w1(i).O0(Long.valueOf(iqbVar.id));
                    if (gd2.r0(iqbVar) && (O0 == null || gd2.r0(O0))) {
                        arrayList4.add(iqbVar);
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList.add(aff.s(rf6.M0(2131745240, null)));
            }
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                arrayList.add(aff.x((iqb) obj4));
            }
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = g1aVar.W;
        int size4 = arrayList7.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj5 = arrayList7.get(i5);
            i5++;
            iqb iqbVar2 = (iqb) obj5;
            iqb O02 = gg7.w1(i).O0(Long.valueOf(iqbVar2.id));
            if (gd2.r0(iqbVar2) && (O02 == null || gd2.r0(O02))) {
                arrayList6.add(iqbVar2);
            }
        }
        ArrayList arrayList8 = g1aVar.X;
        int size5 = arrayList8.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayList8.get(i6);
            i6++;
            iqb iqbVar3 = (iqb) obj6;
            iqb O03 = gg7.w1(i).O0(Long.valueOf(iqbVar3.id));
            if (gd2.r0(iqbVar3) && (O03 == null || gd2.r0(O03))) {
                arrayList6.add(iqbVar3);
            }
        }
        ArrayList arrayList9 = g1aVar.Y;
        int size6 = arrayList9.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayList9.get(i7);
            i7++;
            iqb iqbVar4 = (iqb) obj7;
            iqb O04 = gg7.w1(i).O0(Long.valueOf(iqbVar4.id));
            if (gd2.r0(iqbVar4) && (O04 == null || gd2.r0(O04))) {
                arrayList6.add(iqbVar4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() <= 5 || arrayList2.isEmpty()) {
                arrayList.add(aff.s(rf6.M0(2131745343, null)));
            } else {
                arrayList.add(aff.t(rf6.M0(2131745343, null), rf6.M0(g1aVar.Z ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: cm3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        g1a g1aVar2 = g1aVar;
                        switch (b3) {
                            case 0:
                                g1aVar2.a0 = !g1aVar2.a0;
                                g1aVar2.O(true);
                                if (g1aVar2.a0) {
                                    pm.x1(g1aVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                            default:
                                g1aVar2.Z = !g1aVar2.Z;
                                g1aVar2.O(true);
                                if (g1aVar2.Z) {
                                    pm.x1(g1aVar2.j0.getParentActivity().getCurrentFocus());
                                    break;
                                }
                                break;
                        }
                    }
                }));
            }
            int size7 = arrayList6.size();
            if (!g1aVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i8 = 0; i8 < size7; i8++) {
                arrayList.add(aff.x((TLObject) arrayList6.get(i8)));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(aff.s(rf6.M0(2131745285, null)));
        int size8 = arrayList2.size();
        while (b < size8) {
            Object obj8 = arrayList2.get(b);
            aff affVar = new aff(33);
            affVar.H = (z77) obj8;
            arrayList.add(affVar);
            b++;
        }
        if (g1aVar.e0) {
            arrayList.add(aff.p(1));
        }
    }

    private final void c(Object obj, Object obj2) {
        ewc ewcVar = (ewc) obj2;
        e1a e1aVar = (e1a) ((in3) this.b);
        jl3 jl3Var = e1aVar.M0;
        pm.x1(jl3Var.getParentActivity().getCurrentFocus());
        wx5 L = wx5.L(jl3Var, (f09) obj);
        if (!TextUtils.isEmpty(ewcVar.sponsor_info) || !TextUtils.isEmpty(ewcVar.additional_info)) {
            wx5 M = L.M();
            M.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new po1(L, (byte) 8), false);
            M.k();
            if (!TextUtils.isEmpty(ewcVar.sponsor_info)) {
                M.p(13, -1, ewcVar.sponsor_info);
            }
            if (!TextUtils.isEmpty(ewcVar.additional_info)) {
                if (!TextUtils.isEmpty(ewcVar.sponsor_info)) {
                    M.k();
                }
                M.p(13, -1, ewcVar.additional_info);
            }
            L.b(R.drawable.msg_channel, rf6.M0(2131744666, null), new y20(L, M, (byte) 11), false);
        }
        L.b(R.drawable.msg_info, rf6.M0(2131754939, null), new pu8((Object) e1aVar, (Object) jl3Var, (Object) e1aVar.N0, (Object) L, (byte) 14), false);
        L.b(R.drawable.msg_block2, rf6.M0(2131745763, null), new pu8((Object) e1aVar, (Object) jl3Var, (Object) ewcVar, (Object) L, (byte) 15), false);
        L.k();
        L.b(R.drawable.msg_cancel, rf6.M0(2131745851, null), new yy8(e1aVar, jl3Var, L, (byte) 23), false);
        L.Y(rf6.a0 ? 3 : 5);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        uy3 uy3Var = (uy3) this.b;
        String str = (String) obj;
        fz3 fz3Var = uy3Var.s;
        fz3Var.k1 = str;
        fz3Var.l1 = ((Integer) obj2).intValue();
        uy3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        w34 w34Var = (w34) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        h34 h34Var = w34Var.V1;
        if (h34Var == null || !(h34Var.getDrawable() instanceof ur2)) {
            return;
        }
        ur2 ur2Var = (ur2) w34Var.V1.getDrawable();
        int intValue = num.intValue();
        int intValue2 = num2.intValue();
        vr2 vr2Var = ur2Var.c;
        if (vr2Var.a != intValue) {
            vr2 vr2Var2 = ur2Var.g;
            if (vr2Var2 != null) {
                ur2Var.c = vr2Var2;
                vr2Var = vr2Var2;
            }
            if (vr2Var.a != intValue) {
                vr2Var = new vr2(intValue, vr2Var.b ? 1 : 0);
            }
            ur2Var.g = vr2Var;
            un unVar = ur2Var.e;
            if (unVar != null) {
                unVar.f(true, 0.0f);
            }
        }
        vr2 vr2Var3 = ur2Var.d;
        if (vr2Var3.a != intValue2) {
            vr2 vr2Var4 = ur2Var.h;
            if (vr2Var4 != null) {
                ur2Var.d = vr2Var4;
                vr2Var3 = vr2Var4;
            }
            if (vr2Var3.a != intValue2) {
                vr2Var3 = new vr2(intValue2, vr2Var3.b ? 1 : 0);
            }
            ur2Var.h = vr2Var3;
            un unVar2 = ur2Var.f;
            if (unVar2 != null) {
                unVar2.f(true, 0.0f);
            }
        }
        ur2Var.invalidateSelf();
        String str = (String) w34Var.V1.getTag();
        if (num.intValue() == -1 && num2.intValue() == -1) {
            wx3.j.remove(str);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(num.intValue() >= 0 ? (String) wr2.a.get(num.intValue()) : "");
            sb.append("\u200d");
            sb.append(num2.intValue() >= 0 ? (String) wr2.a.get(num2.intValue()) : "");
            wx3.j.put(str, sb.toString());
        }
        wx3.r();
    }

    private final void f(Object obj, Object obj2) {
        z24 z24Var = (z24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = z24Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            t24 t24Var = (t24) obj3;
            dpd dpdVar = t24Var.b;
            if (dpdVar != null) {
                boolean z = dpdVar.set.id == z24Var.d;
                int i2 = b34.b;
                aff M = aff.M(b34.class);
                long j = dpdVar.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = dpdVar;
                M.e = z;
                arrayList.add(M);
            } else {
                szc szcVar = t24Var.a;
                if (szcVar != null) {
                    arrayList.add(b34.i(szcVar, t24Var, szcVar.set.id == z24Var.d));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        s34 s34Var = (s34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = s34Var.I;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList2.get(i);
            i++;
            dpd dpdVar = (dpd) obj3;
            if (longSparseIntArray.indexOfKey(dpdVar.set.id) < 0) {
                longSparseIntArray.append(dpdVar.set.id, 1);
                boolean z = dpdVar.set.id == s34Var.d;
                int i2 = b34.b;
                aff M = aff.M(b34.class);
                long j = dpdVar.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = dpdVar;
                M.e = z;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = s34Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            t24 t24Var = (t24) obj4;
            rzc rzcVar = t24Var.c;
            if (longSparseIntArray.indexOfKey(rzcVar.id) < 0) {
                longSparseIntArray.append(rzcVar.id, 1);
                arrayList.add(b34.i(t24Var.a, t24Var, rzcVar.id == s34Var.d));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        p44 p44Var = (p44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        String M0 = rf6.M0(2131743402, null);
        aff affVar = new aff(2);
        affVar.m = M0;
        affVar.k = R.raw.topics_top;
        arrayList.add(affVar);
        aff i = aff.i(1, rf6.M0(2131743405, null));
        i.N(p44Var.c);
        arrayList.add(i);
        if (p44Var.c) {
            arrayList.add(aff.E(null));
            arrayList.add(aff.v(rf6.M0(2131743401, null)));
            ol3 ol3Var = new ol3(p44Var, (byte) 7);
            int i2 = n44.b;
            aff M = aff.M(n44.class);
            M.d = 2;
            M.H = ol3Var;
            M.A = p44Var.e ? 2 : p44Var.d ? 0 : 1;
            arrayList.add(M);
            arrayList.add(aff.E(rf6.M0(2131743400, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        ho2 ho2Var = (ho2) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(aff.k((LinearLayout) ho2Var.T1));
        arrayList.add(w84.i(rf6.M0(2131750790, null), rf6.M0(2131750791, null), R.drawable.msg_gift_premium));
        arrayList.add(w84.i(rf6.M0(2131750788, null), pm.I2(pm.S2(rf6.M0(2131750789, null), -1, 0, new xx3((Object) ho2Var, (byte) 14), null), true), R.drawable.msg_bot));
        arrayList.add(w84.i(rf6.M0(2131750786, null), rf6.M0(2131750787, null), R.drawable.menu_unlock));
        arrayList.add(w84.i(rf6.M0(2131750784, null), rf6.M0(2131750785, null), R.drawable.menu_feature_paid));
        arrayList.add(aff.F(pm.M(68.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rjf
    public final void a(Object obj, Object obj2) {
        int i;
        byte b;
        byte b2;
        byte b3;
        int i2;
        q9d q9dVar;
        byte b4 = 13;
        final byte b5 = 1;
        final byte b6 = 0;
        int i3 = 0;
        int i4 = 0;
        r13 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                f92 f92Var = (f92) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = f92Var.J;
                vre vreVar = f92Var.e;
                if (vreVar != null && f92Var.f != null) {
                    arrayList.add(aff.j(1, vreVar));
                    arrayList.add(aff.l(2, f92Var.f));
                    int i5 = f92Var.c0;
                    if (i5 == 1 || i5 == 0 || f92Var.a) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            View view = (View) arrayList2.get(i6);
                            arrayList.add(((Boolean) f92Var.K.get(i6)).booleanValue() ? aff.l(i6 + 100, view) : aff.j(i6 + 100, view));
                        }
                        break;
                    }
                }
                break;
            case 1:
                u92 u92Var = (u92) this.b;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    j41.b0(u92Var).f0(jxbVar, false);
                }
                pm.F2(u92Var.o0);
                pm.F2(u92Var.l0);
                pm.F2(u92Var.n0);
                break;
            case 2:
                gf2 gf2Var = (gf2) this.b;
                g8d g8dVar = (g8d) obj;
                if (g8dVar != null) {
                    gf2Var.getMessagesController().d4(g8dVar, false);
                    break;
                }
                break;
            case 3:
                pm.i3(new jf2((ig2) this.b, (byte) 1), 1000L);
                break;
            case 4:
                mg2 mg2Var = (mg2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                kgfVar.J = true;
                arrayList3.add(aff.l(-5, mg2Var.U1));
                hub hubVar = mg2Var.R1;
                if (hubVar != null) {
                    if (TLObject.hasFlag(hubVar.flags, 1) || TLObject.hasFlag(hubVar.flags, 2) || TLObject.hasFlag(hubVar.flags, 4)) {
                        arrayList3.add(aff.v(rf6.M0(2131745082, null)));
                        if (TLObject.hasFlag(hubVar.flags, 1)) {
                            arrayList3.add(aff.f(rf6.M0(2131745079, null), hubVar.device, 1));
                        }
                        if (TLObject.hasFlag(hubVar.flags, 4)) {
                            i = 2;
                            arrayList3.add(aff.f(rf6.M0(2131745078, null), hubVar.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(hubVar.flags, i)) {
                            arrayList3.add(aff.f(rf6.M0(2131745080, null), rf6.x(hubVar.date, false), 3));
                        }
                        arrayList3.add(aff.E(null));
                    }
                    kgfVar.V();
                    arrayList3.add(aff.v(rf6.M0(2131752762, null)));
                    aff y = aff.y(-1, rf6.M0(2131752724, null));
                    y.N(mg2Var.Z1);
                    arrayList3.add(y);
                    int i7 = mg2.e2;
                    aff y2 = aff.y(-2, rf6.M0(2131752719, null));
                    y2.N(!mg2Var.Z1);
                    arrayList3.add(y2);
                    kgfVar.U();
                    arrayList3.add(aff.E(null));
                    z51 z51Var = mg2Var.T1;
                    if (z51Var != null) {
                        z51Var.a(arrayList3, kgfVar, true);
                    }
                    arrayList3.add(aff.E(rf6.M0(2131752761, null)));
                    break;
                }
                break;
            case 5:
                final vg2 vg2Var = (vg2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                kgf kgfVar2 = (kgf) obj2;
                LongSparseArray longSparseArray = vg2Var.R;
                String M0 = rf6.M0(2131752726, null);
                String M02 = rf6.M0(2131752725, null);
                aff affVar = new aff(2);
                affVar.m = M0;
                affVar.p = M02;
                affVar.n = "tg_superplaceholders_android_2";
                affVar.o = "🤖🏝️";
                affVar.A = ws7.E1;
                arrayList4.add(affVar);
                if (vg2Var.Q != null) {
                    kgfVar2.V();
                    long j = vg2Var.Q.id;
                    aff affVar2 = new aff(13);
                    affVar2.y = j;
                    affVar2.N(true);
                    affVar2.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b6;
                            vg2 vg2Var2 = vg2Var;
                            switch (b7) {
                                case 0:
                                    vg2Var2.Q = null;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 1:
                                    knb knbVar = vg2Var2.N;
                                    if (knbVar.reply && knbVar.read_messages && knbVar.delete_received_messages && knbVar.delete_sent_messages) {
                                        knbVar.delete_sent_messages = false;
                                        knbVar.delete_received_messages = false;
                                        knbVar.read_messages = false;
                                        knbVar.reply = false;
                                    } else {
                                        knbVar.delete_sent_messages = true;
                                        knbVar.delete_received_messages = true;
                                        knbVar.read_messages = true;
                                        knbVar.reply = true;
                                    }
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 2:
                                    knb knbVar2 = vg2Var2.N;
                                    if (!knbVar2.edit_name || !knbVar2.edit_bio || !knbVar2.edit_profile_photo || !knbVar2.edit_username) {
                                        vg2Var2.e0(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        knbVar2.edit_username = false;
                                        knbVar2.edit_profile_photo = false;
                                        knbVar2.edit_bio = false;
                                        knbVar2.edit_name = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    knb knbVar3 = vg2Var2.N;
                                    if (!knbVar3.view_gifts || !knbVar3.sell_gifts || !knbVar3.change_gift_settings || !knbVar3.transfer_and_upgrade_gifts || !knbVar3.transfer_stars) {
                                        vg2Var2.e0(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        knbVar3.transfer_stars = false;
                                        knbVar3.transfer_and_upgrade_gifts = false;
                                        knbVar3.change_gift_settings = false;
                                        knbVar3.sell_gifts = false;
                                        knbVar3.view_gifts = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.N.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(affVar2);
                    kgfVar2.U();
                    b = 1;
                } else {
                    kgfVar2.V();
                    arrayList4.add(aff.k(vg2Var.e));
                    longSparseArray.clear();
                    int i8 = 0;
                    byte b7 = 0;
                    while (i8 < vg2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) vg2Var.d.d.get(i8);
                        if (tLObject instanceof s8d) {
                            s8d s8dVar = (s8d) tLObject;
                            if (s8dVar.bot) {
                                byte b8 = b5;
                                i2 = i8;
                                long j2 = s8dVar.id;
                                String str = vg2Var.H;
                                b3 = b8;
                                aff affVar3 = new aff(13);
                                affVar3.y = j2;
                                affVar3.o = str;
                                arrayList4.add(affVar3);
                                longSparseArray.put(s8dVar.id, s8dVar);
                                b7 = b3;
                                i8 = i2 + 1;
                                b5 = b3;
                            }
                        }
                        b3 = b5;
                        i2 = i8;
                        i8 = i2 + 1;
                        b5 = b3;
                    }
                    b = b5;
                    for (int i9 = 0; i9 < vg2Var.d.e.size(); i9++) {
                        TLObject tLObject2 = (TLObject) vg2Var.d.e.get(i9);
                        if (tLObject2 instanceof s8d) {
                            s8d s8dVar2 = (s8d) tLObject2;
                            if (s8dVar2.bot) {
                                long j3 = s8dVar2.id;
                                String str2 = vg2Var.H;
                                aff affVar4 = new aff(13);
                                affVar4.y = j3;
                                affVar4.o = str2;
                                arrayList4.add(affVar4);
                                longSparseArray.put(s8dVar2.id, s8dVar2);
                                b7 = b;
                            }
                        }
                    }
                    if (longSparseArray.size() > 0 || !(!TextUtils.isEmpty(vg2Var.f.getText().toString()) || vg2Var.d.e() || vg2Var.y)) {
                        b2 = b7;
                    } else {
                        arrayList4.add(aff.k(vg2Var.n));
                        b2 = b;
                    }
                    vg2Var.h.setVisibility(b2 != 0 ? 0 : 8);
                    kgfVar2.U();
                }
                arrayList4.add(aff.E(rf6.M0(2131752758, null)));
                kgfVar2.V();
                aff v = aff.v(rf6.M0(2131752762, null));
                v.g = vg2Var.Q != null ? b : 0;
                arrayList4.add(v);
                aff y3 = aff.y(-1, rf6.M0(2131752724, null));
                y3.N(vg2Var.M);
                y3.g = vg2Var.Q != null ? b : 0;
                arrayList4.add(y3);
                aff y4 = aff.y(-2, rf6.M0(2131752719, null));
                y4.N(!vg2Var.M);
                y4.g = vg2Var.Q != null ? b : 0;
                arrayList4.add(y4);
                kgfVar2.U();
                arrayList4.add(aff.E(null));
                vg2Var.w.a(arrayList4, kgfVar2, vg2Var.Q != null ? b : 0);
                arrayList4.add(aff.E(rf6.M0(2131752761, null)));
                if (vg2Var.Q != null) {
                    kgfVar2.V();
                    arrayList4.add(aff.v(rf6.M0(2131752751, null)));
                    String M03 = rf6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    knb knbVar = vg2Var.N;
                    sb.append((knbVar.reply ? 1 : 0) + 1 + (knbVar.read_messages ? 1 : 0) + (knbVar.delete_sent_messages ? 1 : 0) + (knbVar.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    aff o = aff.o(-4, M03, sb.toString());
                    knb knbVar2 = vg2Var.N;
                    o.N((knbVar2.reply && knbVar2.read_messages && knbVar2.delete_received_messages && knbVar2.delete_sent_messages) ? b : 0);
                    o.f = !vg2Var.T;
                    boolean z2 = b;
                    final byte b9 = z2 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b9;
                            vg2 vg2Var2 = vg2Var;
                            switch (b72) {
                                case 0:
                                    vg2Var2.Q = null;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 1:
                                    knb knbVar3 = vg2Var2.N;
                                    if (knbVar3.reply && knbVar3.read_messages && knbVar3.delete_received_messages && knbVar3.delete_sent_messages) {
                                        knbVar3.delete_sent_messages = false;
                                        knbVar3.delete_received_messages = false;
                                        knbVar3.read_messages = false;
                                        knbVar3.reply = false;
                                    } else {
                                        knbVar3.delete_sent_messages = true;
                                        knbVar3.delete_received_messages = true;
                                        knbVar3.read_messages = true;
                                        knbVar3.reply = true;
                                    }
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 2:
                                    knb knbVar22 = vg2Var2.N;
                                    if (!knbVar22.edit_name || !knbVar22.edit_bio || !knbVar22.edit_profile_photo || !knbVar22.edit_username) {
                                        vg2Var2.e0(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        knbVar22.edit_username = false;
                                        knbVar22.edit_profile_photo = false;
                                        knbVar22.edit_bio = false;
                                        knbVar22.edit_name = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    knb knbVar32 = vg2Var2.N;
                                    if (!knbVar32.view_gifts || !knbVar32.sell_gifts || !knbVar32.change_gift_settings || !knbVar32.transfer_and_upgrade_gifts || !knbVar32.transfer_stars) {
                                        vg2Var2.e0(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        knbVar32.transfer_stars = false;
                                        knbVar32.transfer_and_upgrade_gifts = false;
                                        knbVar32.change_gift_settings = false;
                                        knbVar32.sell_gifts = false;
                                        knbVar32.view_gifts = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.N.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (vg2Var.T) {
                        aff A = aff.A(-5, rf6.M0(2131752740, null));
                        A.N(z2);
                        A.g = false;
                        A.i = z2 ? 1 : 0;
                        arrayList4.add(A);
                        aff A2 = aff.A(-6, rf6.M0(2131752739, null));
                        A2.N(vg2Var.N.reply);
                        A2.i = z2 ? 1 : 0;
                        arrayList4.add(A2);
                        aff A3 = aff.A(-7, rf6.M0(2131752741, null));
                        A3.N(vg2Var.N.read_messages);
                        A3.i = z2 ? 1 : 0;
                        arrayList4.add(A3);
                        aff A4 = aff.A(-8, rf6.M0(2131752742, null));
                        A4.N(vg2Var.N.delete_sent_messages);
                        A4.i = z2 ? 1 : 0;
                        arrayList4.add(A4);
                        aff A5 = aff.A(-9, rf6.M0(2131752743, null));
                        A5.N(vg2Var.N.delete_received_messages);
                        A5.i = z2 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = rf6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    knb knbVar3 = vg2Var.N;
                    sb2.append((knbVar3.edit_name ? 1 : 0) + (knbVar3.edit_bio ? 1 : 0) + (knbVar3.edit_profile_photo ? 1 : 0) + (knbVar3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    aff o2 = aff.o(-10, M04, sb2.toString());
                    knb knbVar4 = vg2Var.N;
                    o2.N(knbVar4.edit_name && knbVar4.edit_bio && knbVar4.edit_profile_photo && knbVar4.edit_username);
                    o2.f = !vg2Var.U;
                    final byte b10 = 2;
                    o2.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b10;
                            vg2 vg2Var2 = vg2Var;
                            switch (b72) {
                                case 0:
                                    vg2Var2.Q = null;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 1:
                                    knb knbVar32 = vg2Var2.N;
                                    if (knbVar32.reply && knbVar32.read_messages && knbVar32.delete_received_messages && knbVar32.delete_sent_messages) {
                                        knbVar32.delete_sent_messages = false;
                                        knbVar32.delete_received_messages = false;
                                        knbVar32.read_messages = false;
                                        knbVar32.reply = false;
                                    } else {
                                        knbVar32.delete_sent_messages = true;
                                        knbVar32.delete_received_messages = true;
                                        knbVar32.read_messages = true;
                                        knbVar32.reply = true;
                                    }
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 2:
                                    knb knbVar22 = vg2Var2.N;
                                    if (!knbVar22.edit_name || !knbVar22.edit_bio || !knbVar22.edit_profile_photo || !knbVar22.edit_username) {
                                        vg2Var2.e0(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        knbVar22.edit_username = false;
                                        knbVar22.edit_profile_photo = false;
                                        knbVar22.edit_bio = false;
                                        knbVar22.edit_name = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    knb knbVar322 = vg2Var2.N;
                                    if (!knbVar322.view_gifts || !knbVar322.sell_gifts || !knbVar322.change_gift_settings || !knbVar322.transfer_and_upgrade_gifts || !knbVar322.transfer_stars) {
                                        vg2Var2.e0(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        knbVar322.transfer_stars = false;
                                        knbVar322.transfer_and_upgrade_gifts = false;
                                        knbVar322.change_gift_settings = false;
                                        knbVar322.sell_gifts = false;
                                        knbVar322.view_gifts = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.N.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (vg2Var.U) {
                        aff A6 = aff.A(-11, rf6.M0(2131752736, null));
                        A6.N(vg2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        aff A7 = aff.A(-12, rf6.M0(2131752737, null));
                        A7.N(vg2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        aff A8 = aff.A(-13, rf6.M0(2131752735, null));
                        A8.N(vg2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        aff A9 = aff.A(-14, rf6.M0(2131752733, null));
                        A9.N(vg2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = rf6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    knb knbVar5 = vg2Var.N;
                    sb3.append((knbVar5.view_gifts ? 1 : 0) + (knbVar5.sell_gifts ? 1 : 0) + (knbVar5.change_gift_settings ? 1 : 0) + (knbVar5.transfer_and_upgrade_gifts ? 1 : 0) + (knbVar5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    aff o3 = aff.o(-15, M05, sb3.toString());
                    knb knbVar6 = vg2Var.N;
                    o3.N(knbVar6.view_gifts && knbVar6.sell_gifts && knbVar6.change_gift_settings && knbVar6.transfer_and_upgrade_gifts && knbVar6.transfer_stars);
                    o3.f = !vg2Var.V;
                    final byte b11 = 3;
                    o3.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b11;
                            vg2 vg2Var2 = vg2Var;
                            switch (b72) {
                                case 0:
                                    vg2Var2.Q = null;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 1:
                                    knb knbVar32 = vg2Var2.N;
                                    if (knbVar32.reply && knbVar32.read_messages && knbVar32.delete_received_messages && knbVar32.delete_sent_messages) {
                                        knbVar32.delete_sent_messages = false;
                                        knbVar32.delete_received_messages = false;
                                        knbVar32.read_messages = false;
                                        knbVar32.reply = false;
                                    } else {
                                        knbVar32.delete_sent_messages = true;
                                        knbVar32.delete_received_messages = true;
                                        knbVar32.read_messages = true;
                                        knbVar32.reply = true;
                                    }
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 2:
                                    knb knbVar22 = vg2Var2.N;
                                    if (!knbVar22.edit_name || !knbVar22.edit_bio || !knbVar22.edit_profile_photo || !knbVar22.edit_username) {
                                        vg2Var2.e0(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        knbVar22.edit_username = false;
                                        knbVar22.edit_profile_photo = false;
                                        knbVar22.edit_bio = false;
                                        knbVar22.edit_name = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    knb knbVar322 = vg2Var2.N;
                                    if (!knbVar322.view_gifts || !knbVar322.sell_gifts || !knbVar322.change_gift_settings || !knbVar322.transfer_and_upgrade_gifts || !knbVar322.transfer_stars) {
                                        vg2Var2.e0(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        knbVar322.transfer_stars = false;
                                        knbVar322.transfer_and_upgrade_gifts = false;
                                        knbVar322.change_gift_settings = false;
                                        knbVar322.sell_gifts = false;
                                        knbVar322.view_gifts = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.N.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (vg2Var.V) {
                        aff A10 = aff.A(-16, rf6.M0(2131752745, null));
                        A10.N(vg2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        aff A11 = aff.A(-17, rf6.M0(2131752749, null));
                        A11.N(vg2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        aff A12 = aff.A(-18, rf6.M0(2131752748, null));
                        A12.N(vg2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        aff A13 = aff.A(-19, rf6.M0(2131752747, null));
                        A13.N(vg2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        aff A14 = aff.A(-20, rf6.M0(2131752746, null));
                        A14.N(vg2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    aff o4 = aff.o(-21, rf6.M0(2131752732, null), "");
                    o4.N(vg2Var.N.manage_stories);
                    final byte b12 = 4;
                    o4.E = new View.OnClickListener() { // from class: qg2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b12;
                            vg2 vg2Var2 = vg2Var;
                            switch (b72) {
                                case 0:
                                    vg2Var2.Q = null;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 1:
                                    knb knbVar32 = vg2Var2.N;
                                    if (knbVar32.reply && knbVar32.read_messages && knbVar32.delete_received_messages && knbVar32.delete_sent_messages) {
                                        knbVar32.delete_sent_messages = false;
                                        knbVar32.delete_received_messages = false;
                                        knbVar32.read_messages = false;
                                        knbVar32.reply = false;
                                    } else {
                                        knbVar32.delete_sent_messages = true;
                                        knbVar32.delete_received_messages = true;
                                        knbVar32.read_messages = true;
                                        knbVar32.reply = true;
                                    }
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                                case 2:
                                    knb knbVar22 = vg2Var2.N;
                                    if (!knbVar22.edit_name || !knbVar22.edit_bio || !knbVar22.edit_profile_photo || !knbVar22.edit_username) {
                                        vg2Var2.e0(-14, true, new og2(vg2Var2, (byte) 2));
                                        break;
                                    } else {
                                        knbVar22.edit_username = false;
                                        knbVar22.edit_profile_photo = false;
                                        knbVar22.edit_bio = false;
                                        knbVar22.edit_name = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                    break;
                                case 3:
                                    knb knbVar322 = vg2Var2.N;
                                    if (!knbVar322.view_gifts || !knbVar322.sell_gifts || !knbVar322.change_gift_settings || !knbVar322.transfer_and_upgrade_gifts || !knbVar322.transfer_stars) {
                                        vg2Var2.e0(-17, true, new og2(vg2Var2, (byte) 1));
                                        break;
                                    } else {
                                        knbVar322.transfer_stars = false;
                                        knbVar322.transfer_and_upgrade_gifts = false;
                                        knbVar322.change_gift_settings = false;
                                        knbVar322.sell_gifts = false;
                                        knbVar322.view_gifts = false;
                                        vg2Var2.c.j3.O(true);
                                        vg2Var2.f0(true);
                                        break;
                                    }
                                default:
                                    vg2Var2.N.manage_stories = !r4.manage_stories;
                                    vg2Var2.c.j3.O(true);
                                    vg2Var2.f0(true);
                                    break;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    kgfVar2.U();
                    arrayList4.add(aff.D(-4, null));
                    arrayList4.add(aff.D(-5, null));
                    arrayList4.add(aff.D(-6, null));
                    arrayList4.add(aff.D(-7, null));
                    break;
                }
                break;
            case 6:
                ((oj3) this.b).p(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                break;
            case 7:
                sn2 sn2Var = (sn2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                arrayList5.add(aff.G(0, pm.M(12.0f)));
                arrayList5.add(aff.j(1, sn2Var.T1));
                arrayList5.add(aff.G(2, pm.M(12.0f)));
                arrayList5.add(aff.u(3, rf6.M0(2131751870, null)));
                sn2Var.W1 = arrayList5.size();
                String M06 = rf6.M0(2131751869, null);
                boolean z3 = sn2Var.V1;
                aff z4 = aff.z(ws7.g2, M06, rf6.M0(z3 ? 2131751868 : 2131751867, null));
                z4.N(!sn2Var.S1);
                arrayList5.add(z4);
                aff z5 = aff.z(ws7.f2, rf6.M0(2131751873, null), rf6.M0(z3 ? 2131751872 : 2131751871, null));
                z5.N(sn2Var.S1);
                arrayList5.add(z5);
                arrayList5.add(aff.D(6, rf6.M0(2131751874, null)));
                break;
            case 8:
                ((ArrayList) obj).add(aff.j(0, (ah2) ((ho2) this.b).S1));
                break;
            case 9:
                ((ro2) this.b).w.c((ArrayList) obj);
                break;
            case 10:
                nu2 nu2Var = (nu2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                s8d b22 = nu2Var.getMessagesController().b2(Long.valueOf(nu2Var.L));
                arrayList6.add(aff.k(nu2Var.Z));
                arrayList6.add(aff.k(nu2Var.b));
                arrayList6.add(aff.k(nu2Var.c));
                if (TextUtils.isEmpty(nu2Var.i0())) {
                    arrayList6.add(aff.E(pm.L2(pm.X2(rf6.M0(2131748010, null)), iif.k(b22, true), "%1$s")));
                } else if (nu2Var.O) {
                    arrayList6.add(aff.E(pm.X2(rf6.a0("MobileVisibleInfo", null, 2131748009, iif.k(b22, true)))));
                } else {
                    arrayList6.add(aff.E(null));
                }
                if (nu2Var.M && nu2Var.O) {
                    aff i10 = aff.i(2, rf6.M0(2131754440, null));
                    i10.N(nu2Var.b0);
                    arrayList6.add(i10);
                    arrayList6.add(aff.E(rf6.a0(null, null, 2131754439, iif.k(b22, true))));
                }
                arrayList6.add(aff.k(nu2Var.d));
                arrayList6.add(aff.E(rf6.M0(2131754387, null)));
                if (!nu2Var.M) {
                    t8d c2 = nu2Var.getMessagesController().c2(nu2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(aff.k(nu2Var.J));
                    }
                    arrayList6.add(aff.k(nu2Var.y));
                    arrayList6.add(aff.k(nu2Var.H));
                    if (b22 != null && (q9dVar = b22.photo) != null && q9dVar.personal) {
                        arrayList6.add(aff.k(nu2Var.I));
                    }
                    arrayList6.add(aff.E(null));
                    aff e = aff.e(1, rf6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(aff.E(null));
                if (nu2Var.c0) {
                    pm.h3(new cu2(nu2Var, b22, b6));
                    nu2Var.c0 = false;
                    pm.i3(new du2(nu2Var, b6), 200L);
                    break;
                }
                break;
            case 11:
                ((zw2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                break;
            case 12:
                ww2 ww2Var = (ww2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                yjf yjfVar = (yjf) obj2;
                zw2 zw2Var = ww2Var.a;
                xw2 xw2Var = zw2Var.l;
                if (xw2Var != null) {
                    xw2Var.B1(charSequence, TextUtils.join("", zw2Var.o), yjfVar != null ? new mw1(ww2Var, yjfVar, b4) : null);
                    if (yjfVar == null) {
                        zw2Var.d();
                        break;
                    }
                }
                break;
            case 13:
                zy2 zy2Var = (zy2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ArrayList arrayList8 = zy2Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = pm.M(13.0f) + ((pm.q.y - a.getCurrentActionBarHeight()) - pm.M(68.0f));
                    int M2 = pm.M(88.0f) + zy2Var.f2;
                    arrayList7.add(aff.G(0, M2));
                    int i11 = M - M2;
                    int size = arrayList8.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj3 = arrayList8.get(i12);
                        i12++;
                        for (qjd qjdVar : (List) zy2Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(zy2Var.W1) || q6a.X0(qjdVar, pm.N3(zy2Var.W1).toLowerCase())) {
                                i11 -= pm.M(44.0f);
                                boolean containsKey = zy2Var.d2.containsKey(qjdVar.iso2);
                                int i13 = yy2.b;
                                aff M3 = aff.M(yy2.class);
                                M3.m = qjdVar.iso2;
                                M3.H = qjdVar;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(aff.G(1, Math.max(0, i11)));
                    break;
                }
                break;
            case 14:
                r13 r13Var = (r13) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                arrayList9.add(aff.k(r13Var.R1));
                arrayList9.add(aff.E(null));
                ArrayList arrayList10 = r13Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(aff.v(rf6.M0(2131749131, null)));
                    while (b6 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(b6);
                        l.getClass();
                        s8d b23 = gg7.w1(r13Var.a).b2(l);
                        if (b23 == null) {
                            break;
                        } else {
                            int i14 = a7a.b;
                            aff M4 = aff.M(a7a.class);
                            M4.H = b23;
                            M4.N(r13Var.V1.contains(l));
                            arrayList9.add(M4);
                            b6++;
                        }
                    }
                    break;
                }
                break;
            case 15:
                g23 g23Var = (g23) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                t1 t1Var = g23Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = g23Var.getContext();
                    wue wueVar = g23Var.K0;
                    t1 t1Var3 = new t1((byte) 8, context, false);
                    t1Var3.setOrientation(1);
                    d79 d79Var = new d79(context);
                    d79Var.setAutoRepeat(true);
                    d79Var.f(R.raw.utyan_streaming, ws7.w1, ws7.w1, null);
                    d79Var.d();
                    t1Var3.addView(d79Var, g2i.t(ws7.w1, ws7.w1, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pm.o());
                    textView.setText(rf6.a0(null, null, 2131743851, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    bwe.X(textView, ave.A6, wueVar);
                    t1Var3.addView(textView, g2i.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    bwe.X(textView2, ave.d5, wueVar);
                    textView2.setText(rf6.a0(null, null, 2131742644, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, g2i.t(-2, -2, 1, 28, 0, 28, 17));
                    g23Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(aff.k(t1Var2));
                arrayList11.add(aff.E(null));
                arrayList11.add(aff.v(rf6.M0(2131742839, null)));
                String str3 = g23Var.V1;
                String M07 = rf6.M0(2131742840, null);
                int i15 = f23.b;
                aff M5 = aff.M(f23.class);
                M5.m = str3;
                M5.o = M07;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = g23Var.X1;
                String M08 = rf6.M0(2131742841, null);
                aff M6 = aff.M(f23.class);
                M6.m = spannableStringBuilder;
                M6.o = M08;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                arrayList11.add(aff.E(g23Var.Z1 ? rf6.M0(g23Var.R1 ? 2131742836 : 2131742837, null) : null));
                break;
            case 16:
                b53 b53Var = (b53) this.b;
                dqd dqdVar = (dqd) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (jxbVar2 != null) {
                    dd8.q(jxbVar2.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    break;
                } else {
                    Utilities.d.b(new a53(b53Var, dqdVar, b6));
                    break;
                }
            case 17:
                jl3 jl3Var = (jl3) this.b;
                jl3Var.U1 = (Long) obj;
                jl3Var.A5();
                break;
            case 18:
                ((Runnable) this.b).run();
                break;
            case 19:
                final bm3 bm3Var = (bm3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                int i16 = bm3Var.T;
                ol3 ol3Var = bm3Var.n0;
                am3 am3Var = bm3Var.W;
                ArrayList arrayList13 = bm3Var.Z;
                boolean z6 = bm3Var.V;
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(bm3Var.k0)) {
                    ArrayList arrayList14 = cw6.e0(i16).p1;
                    ArrayList arrayList15 = new ArrayList();
                    if (arrayList14 != null) {
                        for (int i17 = 0; i17 < arrayList14.size(); i17++) {
                            s8d b24 = gg7.w1(i16).b2(Long.valueOf(nth.n(((v1d) arrayList14.get(i17)).peer)));
                            if (b24 != null && b24.bot) {
                                arrayList15.add(b24);
                            }
                        }
                    }
                    bm3Var.d0 = arrayList12.size();
                    if (!arrayList15.isEmpty() && !z6) {
                        if (arrayList15.size() > 5) {
                            arrayList12.add(aff.t(rf6.M0(2131745349, null), rf6.M0(bm3Var.a0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: yl3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b5;
                                    bm3 bm3Var2 = bm3Var;
                                    switch (b13) {
                                        case 0:
                                            bm3Var2.b0 = !bm3Var2.b0;
                                            bm3Var2.O(true);
                                            break;
                                        default:
                                            bm3Var2.a0 = !bm3Var2.a0;
                                            bm3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(aff.s(rf6.M0(2131745349, null)));
                        }
                        for (int i18 = 0; i18 < arrayList15.size() && (i18 < 5 || bm3Var.a0); i18++) {
                            s8d s8dVar3 = (s8d) arrayList15.get(i18);
                            if (!hashSet.contains(Long.valueOf(s8dVar3.id))) {
                                hashSet.add(Long.valueOf(s8dVar3.id));
                                aff x = aff.x(s8dVar3);
                                x.r = true;
                                x.u = true;
                                x.I = ol3Var;
                                arrayList12.add(x);
                            }
                        }
                    }
                    hashSet.clear();
                    bm3Var.e0 = arrayList12.size();
                    ArrayList arrayList16 = am3Var.h;
                    if (!arrayList16.isEmpty()) {
                        if (!z6) {
                            arrayList12.add(aff.s(rf6.M0(2131745348, null)));
                        }
                        boolean z7 = false;
                        while (i4 < arrayList16.size()) {
                            s8d s8dVar4 = (s8d) arrayList16.get(i4);
                            if (!hashSet.contains(Long.valueOf(s8dVar4.id))) {
                                hashSet.add(Long.valueOf(s8dVar4.id));
                                aff x2 = aff.x(s8dVar4);
                                x2.r = true;
                                x2.s = true;
                                x2.u = true;
                                x2.I = ol3Var;
                                arrayList12.add(x2);
                                z7 = true;
                            }
                            i4++;
                            z7 = z7;
                        }
                        if (am3Var.c || !am3Var.e) {
                            arrayList12.add(aff.p(29));
                            arrayList12.add(aff.p(29));
                            arrayList12.add(aff.p(29));
                        }
                        z = z7 ? 1 : 0;
                    } else if (am3Var.c || !am3Var.e) {
                        if (!z6) {
                            arrayList12.add(aff.p(30));
                        }
                        arrayList12.add(aff.p(29));
                        arrayList12.add(aff.p(29));
                        arrayList12.add(aff.p(29));
                        arrayList12.add(aff.p(29));
                    }
                    if (z) {
                        arrayList12.add(aff.E(bm3Var.c0));
                        break;
                    }
                } else {
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.addAll(bm3Var.X);
                    arrayList17.addAll(bm3Var.Y);
                    if (!arrayList17.isEmpty()) {
                        if (arrayList17.size() <= 5 || arrayList13.isEmpty() || z6) {
                            arrayList12.add(aff.s(rf6.M0(2131745351, null)));
                        } else {
                            arrayList12.add(aff.t(rf6.M0(2131745351, null), rf6.M0(bm3Var.b0 ? 2131744863 : 2131744862, null), new View.OnClickListener() { // from class: yl3
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    byte b13 = b6;
                                    bm3 bm3Var2 = bm3Var;
                                    switch (b13) {
                                        case 0:
                                            bm3Var2.b0 = !bm3Var2.b0;
                                            bm3Var2.O(true);
                                            break;
                                        default:
                                            bm3Var2.a0 = !bm3Var2.a0;
                                            bm3Var2.O(true);
                                            break;
                                    }
                                }
                            }));
                        }
                        int size2 = arrayList17.size();
                        if (!bm3Var.b0 && !arrayList13.isEmpty() && !z6) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i19 = 0; i19 < size2; i19++) {
                            aff x3 = aff.x((TLObject) arrayList17.get(i19));
                            x3.u = true;
                            x3.I = ol3Var;
                            arrayList12.add(x3);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z6) {
                        arrayList12.add(aff.s(rf6.M0(2131745285, null)));
                        int size3 = arrayList13.size();
                        while (i3 < size3) {
                            Object obj4 = arrayList13.get(i3);
                            i3++;
                            aff affVar5 = new aff(33);
                            affVar5.H = (z77) obj4;
                            arrayList12.add(affVar5);
                        }
                        if (bm3Var.h0) {
                            arrayList12.add(aff.p(1));
                            break;
                        }
                    }
                }
                break;
            case 20:
                b(obj, obj2);
                break;
            case 21:
                c(obj, obj2);
                break;
            case 22:
                oy3 oy3Var = (oy3) this.b;
                String str4 = (String) obj;
                fz3 fz3Var = oy3Var.r;
                fz3Var.k1 = str4;
                fz3Var.l1 = ((Integer) obj2).intValue();
                oy3Var.c.G(str4);
                break;
            case 23:
                d(obj, obj2);
                break;
            case 24:
                e(obj, obj2);
                break;
            case 25:
                f(obj, obj2);
                break;
            case 26:
                g(obj, obj2);
                break;
            case 27:
                h(obj, obj2);
                break;
            case 28:
                i(obj, obj2);
                break;
            default:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.D0 = !((Boolean) obj2).booleanValue();
                MediaController x4 = MediaController.x();
                boolean z8 = fragmentContextView.c0;
                x7 x7Var = fragmentContextView.L;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x4.k0(z8, (floatValue * 2.8f) + 0.2f);
                break;
        }
    }
}
