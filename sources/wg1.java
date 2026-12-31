// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wg1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ wue d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ wg1(int i, sy0 sy0Var, wue wueVar, LinearLayout linearLayout, long j, Context context, iub iubVar) {
        this.b = i;
        this.c = sy0Var;
        this.d = wueVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = iubVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                iub iubVar = (iub) obj3;
                sy0 sy0Var = (sy0) obj2;
                ic7 ic7Var = (ic7) obj;
                if (!iubVar.revoked) {
                    ic7Var.run();
                    break;
                } else {
                    int i = this.b;
                    s8d b2 = gg7.w1(i).b2(Long.valueOf(iubVar.bot_id));
                    if (b2 != null) {
                        gg7.w1(i).i3(b2, 0, true, new xg1(sy0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                sy0 sy0Var2 = (sy0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                iub iubVar2 = (iub) obj3;
                int i2 = this.b;
                qu0 g = qu0.g(i2);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, zhf.h(i2).f());
                ViewGroup viewGroup = sy0Var2.b;
                wue wueVar = this.d;
                wx5 wx5Var = new wx5(viewGroup, wueVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof s8d) {
                        j = ((s8d) tLObject).id;
                    } else {
                        if (tLObject instanceof iqb) {
                            iqb iqbVar = (iqb) tLObject;
                            if (gd2.V(iqbVar)) {
                                j = -iqbVar.id;
                            }
                        }
                        i3 = i4;
                    }
                    wue wueVar2 = wueVar;
                    iub iubVar3 = iubVar2;
                    wueVar = wueVar2;
                    wx5Var.f(tLObject, j == this.e, new yi(i2, j, sy0Var2, iubVar3, wueVar2, this.f));
                    iubVar2 = iubVar3;
                    i3 = i4;
                }
                wx5Var.t = false;
                wx5Var.s = (short) 0;
                wx5Var.Y(5);
                wx5Var.d0(pm.M(24.0f), 0.0f);
                wx5Var.c0();
                break;
            default:
                ga7 ga7Var = (ga7) obj3;
                yjf yjfVar = (yjf) obj;
                if (((wu1) obj2) != null && ga7Var.q1.h0) {
                    int i5 = this.b;
                    if (!gg7.w1(i5).B2()) {
                        l0b v = l0b.v(i5, false);
                        wk m = v.e ? wk.m(v.m()) : null;
                        if (!ga7Var.l1 && (m == null || m.b < ga7Var.u1.b)) {
                            long a = ga7Var.u1.a();
                            long j2 = this.e;
                            new c2b(this.f, this.d, a, 13, xq4.h(i5, j2), null, j2).show();
                            break;
                        } else {
                            yjfVar.a(new ha7(ga7Var.u1, ga7Var.v1));
                            ga7Var.dismiss();
                            break;
                        }
                    } else {
                        rzg.b(i5);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wg1(ga7 ga7Var, wu1 wu1Var, int i, Context context, wue wueVar, long j, yjf yjfVar) {
        this.h = ga7Var;
        this.c = wu1Var;
        this.b = i;
        this.f = context;
        this.d = wueVar;
        this.e = j;
        this.n = yjfVar;
    }

    public /* synthetic */ wg1(iub iubVar, int i, sy0 sy0Var, Context context, long j, wue wueVar, ic7 ic7Var) {
        this.h = iubVar;
        this.b = i;
        this.c = sy0Var;
        this.f = context;
        this.e = j;
        this.d = wueVar;
        this.n = ic7Var;
    }
}
