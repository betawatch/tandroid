// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class wbb extends cz7 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ nhb d;
    public final /* synthetic */ d73 e;
    public final /* synthetic */ dhb f;

    public wbb(dhb dhbVar, Context context, nhb nhbVar, d73 d73Var) {
        this.f = dhbVar;
        this.c = context;
        this.d = nhbVar;
        this.e = d73Var;
    }

    @Override // cz7
    public final void a(hnc hncVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        hncVar.removeView(frameLayout);
        xa8 xa8Var = (xa8) frameLayout.getChildAt(0);
        gl.C2(xa8Var);
        this.f.Q0.add(xa8Var);
    }

    @Override // cz7
    public final int b() {
        dhb dhbVar = this.f;
        ArrayList arrayList = dhbVar.y0;
        return arrayList != null ? arrayList.size() : dhbVar.B0.size();
    }

    @Override // cz7
    public final Object e(hnc hncVar, int i) {
        xa8 vbbVar;
        Context context = this.c;
        dhb dhbVar = this.f;
        xbb xbbVar = new xbb(dhbVar, context);
        ArrayList arrayList = dhbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        nhb nhbVar = this.d;
        if (isEmpty) {
            vbbVar = new vbb(this, this.c, nhbVar, dhbVar.I0, this.e);
        } else {
            vbbVar = (xa8) arrayList.remove(0);
            vbbVar.e1.a.getImageReceiver().v0(true, true);
            if (vbbVar.U1 != null) {
                vbbVar.R1.z1();
                vbbVar.R1.setAlpha(1.0f - vbbVar.T3);
            }
            y89 y89Var = vbbVar.V1;
            if (y89Var != null) {
                y89Var.k();
            }
            y89 y89Var2 = vbbVar.h3;
            if (y89Var2 != null) {
                y89Var2.k();
            }
            r rVar = vbbVar.z2;
            if (rVar != null) {
                gl.C2(rVar);
                vbbVar.z2.m();
                vbbVar.z2 = null;
            }
            vbbVar.setActive(false);
            vbbVar.setIsVisible(false);
            vbbVar.B2 = false;
            vbbVar.E2.e(false, 0.0f);
            vbbVar.b1 = null;
            vbbVar.Y2 = false;
            vbbVar.f0();
        }
        xbbVar.a = vbbVar;
        vbbVar.setAccount(dhbVar.z0);
        vbbVar.setDelegate(dhbVar.C0);
        vbbVar.setLongpressed(nhbVar.a1);
        xbbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = dhbVar.y0;
        if (arrayList2 != null) {
            if (nhbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            xbbVar.c = arrayList3;
            wab wabVar = nhbVar.O0;
            if ((wabVar instanceof rab) || (wabVar instanceof yab)) {
                a87 f = wabVar.f(((Integer) arrayList3.get(0)).intValue());
                xbbVar.b = f == null ? dhbVar.x0 : a87.B0(f.k);
            } else {
                xbbVar.b = dhbVar.x0;
            }
        } else {
            xbbVar.c = null;
            xbbVar.b = ((Long) dhbVar.B0.get(i)).longValue();
        }
        xbbVar.addView(vbbVar);
        vbbVar.requestLayout();
        hncVar.addView(xbbVar);
        return xbbVar;
    }

    @Override // cz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
