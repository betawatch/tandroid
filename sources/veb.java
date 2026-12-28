// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class veb extends p38 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ qkb d;
    public final /* synthetic */ x73 e;
    public final /* synthetic */ gkb f;

    public veb(gkb gkbVar, Context context, qkb qkbVar, x73 x73Var) {
        this.f = gkbVar;
        this.c = context;
        this.d = qkbVar;
        this.e = x73Var;
    }

    @Override // p38
    public final void a(dff dffVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        dffVar.removeView(frameLayout);
        bf8 bf8Var = (bf8) frameLayout.getChildAt(0);
        nm.F2(bf8Var);
        this.f.T0.add(bf8Var);
    }

    @Override // p38
    public final int b() {
        gkb gkbVar = this.f;
        ArrayList arrayList = gkbVar.B0;
        return arrayList != null ? arrayList.size() : gkbVar.E0.size();
    }

    @Override // p38
    public final Object e(dff dffVar, int i) {
        bf8 uebVar;
        Context context = this.c;
        gkb gkbVar = this.f;
        web webVar = new web(gkbVar, context);
        ArrayList arrayList = gkbVar.T0;
        boolean isEmpty = arrayList.isEmpty();
        qkb qkbVar = this.d;
        if (isEmpty) {
            uebVar = new ueb(this, this.c, qkbVar, gkbVar.L0, this.e);
        } else {
            uebVar = (bf8) arrayList.remove(0);
            uebVar.S0.a.getImageReceiver().t0(true, true);
            if (uebVar.I1 != null) {
                uebVar.F1.F1();
                uebVar.F1.setAlpha(1.0f - uebVar.H3);
            }
            vc9 vc9Var = uebVar.J1;
            if (vc9Var != null) {
                vc9Var.k();
            }
            vc9 vc9Var2 = uebVar.V2;
            if (vc9Var2 != null) {
                vc9Var2.k();
            }
            s sVar = uebVar.n2;
            if (sVar != null) {
                nm.F2(sVar);
                uebVar.n2.v();
                uebVar.n2 = null;
            }
            uebVar.setActive(false);
            uebVar.setIsVisible(false);
            uebVar.p2 = false;
            uebVar.s2.f(false, 0.0f);
            uebVar.P0 = null;
            uebVar.M2 = false;
            uebVar.Z();
        }
        webVar.a = uebVar;
        uebVar.setAccount(gkbVar.C0);
        uebVar.setDelegate(gkbVar.F0);
        uebVar.setLongpressed(qkbVar.d1);
        webVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = gkbVar.B0;
        if (arrayList2 != null) {
            if (qkbVar.U0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            webVar.c = arrayList3;
            wdb wdbVar = qkbVar.R0;
            if ((wdbVar instanceof rdb) || (wdbVar instanceof ydb)) {
                xa7 f = wdbVar.f(((Integer) arrayList3.get(0)).intValue());
                webVar.b = f == null ? gkbVar.A0 : xa7.E0(f.k);
            } else {
                webVar.b = gkbVar.A0;
            }
        } else {
            webVar.c = null;
            webVar.b = ((Long) gkbVar.E0.get(i)).longValue();
        }
        webVar.addView(uebVar);
        uebVar.requestLayout();
        dffVar.addView(webVar);
        return webVar;
    }

    @Override // p38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
