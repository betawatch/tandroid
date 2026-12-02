// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class xbb extends dz7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ ohb d;
    public final /* synthetic */ d73 e;
    public final /* synthetic */ ehb f;

    public xbb(ehb ehbVar, Context context, ohb ohbVar, d73 d73Var) {
        this.f = ehbVar;
        this.c = context;
        this.d = ohbVar;
        this.e = d73Var;
    }

    @Override // dz7
    public final void a(lnc lncVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        lncVar.removeView(frameLayout);
        ya8 ya8Var = (ya8) frameLayout.getChildAt(0);
        gl.C2(ya8Var);
        this.f.Q0.add(ya8Var);
    }

    @Override // dz7
    public final int b() {
        ehb ehbVar = this.f;
        ArrayList arrayList = ehbVar.y0;
        return arrayList != null ? arrayList.size() : ehbVar.B0.size();
    }

    @Override // dz7
    public final Object e(lnc lncVar, int i) {
        ya8 wbbVar;
        Context context = this.c;
        ehb ehbVar = this.f;
        ybb ybbVar = new ybb(ehbVar, context);
        ArrayList arrayList = ehbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        ohb ohbVar = this.d;
        if (isEmpty) {
            wbbVar = new wbb(this, this.c, ohbVar, ehbVar.I0, this.e);
        } else {
            wbbVar = (ya8) arrayList.remove(0);
            wbbVar.e1.a.getImageReceiver().v0(true, true);
            if (wbbVar.U1 != null) {
                wbbVar.R1.z1();
                wbbVar.R1.setAlpha(1.0f - wbbVar.T3);
            }
            a99 a99Var = wbbVar.V1;
            if (a99Var != null) {
                a99Var.k();
            }
            a99 a99Var2 = wbbVar.h3;
            if (a99Var2 != null) {
                a99Var2.k();
            }
            r rVar = wbbVar.z2;
            if (rVar != null) {
                gl.C2(rVar);
                wbbVar.z2.m();
                wbbVar.z2 = null;
            }
            wbbVar.setActive(false);
            wbbVar.setIsVisible(false);
            wbbVar.B2 = false;
            wbbVar.E2.e(false, 0.0f);
            wbbVar.b1 = null;
            wbbVar.Y2 = false;
            wbbVar.f0();
        }
        ybbVar.a = wbbVar;
        wbbVar.setAccount(ehbVar.z0);
        wbbVar.setDelegate(ehbVar.C0);
        wbbVar.setLongpressed(ohbVar.a1);
        ybbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = ehbVar.y0;
        if (arrayList2 != null) {
            if (ohbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            ybbVar.c = arrayList3;
            xab xabVar = ohbVar.O0;
            if ((xabVar instanceof sab) || (xabVar instanceof zab)) {
                z77 f = xabVar.f(((Integer) arrayList3.get(0)).intValue());
                ybbVar.b = f == null ? ehbVar.x0 : z77.B0(f.k);
            } else {
                ybbVar.b = ehbVar.x0;
            }
        } else {
            ybbVar.c = null;
            ybbVar.b = ((Long) ehbVar.B0.get(i)).longValue();
        }
        ybbVar.addView(wbbVar);
        wbbVar.requestLayout();
        lncVar.addView(ybbVar);
        return ybbVar;
    }

    @Override // dz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
