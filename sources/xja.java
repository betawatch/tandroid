// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xja extends n7 {
    public final /* synthetic */ sla a;

    public xja(sla slaVar) {
        this.a = slaVar;
    }

    @Override // n7
    public final void g() {
        this.a.q0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
    }

    @Override // n7
    public final void h() {
        sla slaVar = this.a;
        mja mjaVar = slaVar.M0;
        ImageView imageView = slaVar.u0;
        slaVar.Y0 = false;
        slaVar.Z0 = null;
        r7 r7Var = slaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && slaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (mjaVar != null) {
            mjaVar.d.N(new y42((byte) 2));
            mjaVar.h = 0L;
            mjaVar.g(false);
        }
        aka akaVar = slaVar.W;
        if (akaVar != null) {
            jv1 jv1Var = akaVar.a;
            tu1 tu1Var = jv1Var.kd;
            if (tu1Var != null) {
                tu1Var.h();
            }
            jv1Var.H3 = false;
            jv1Var.r0 = false;
            jv1Var.Oc(false);
            jv1Var.pd();
        }
        slaVar.X0 = false;
        slaVar.setSearchItemVisibility(0);
        slaVar.j0.G(null, true);
        slaVar.l0.G(null, true);
        slaVar.k0.G(null, true);
        slaVar.m0.F(null, true);
        ela elaVar = slaVar.V;
        if (elaVar != null) {
            elaVar.E(null, null);
        }
        slaVar.R0(false);
        m49 m49Var = slaVar.v0;
        if (m49Var != null) {
            m49Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(t43.h).start();
        }
        if (slaVar.C0) {
            slaVar.C0 = false;
        } else {
            slaVar.z1(false);
        }
    }

    @Override // n7
    public final void i() {
        sla slaVar = this.a;
        slaVar.Y0 = true;
        mja mjaVar = slaVar.M0;
        if (mjaVar != null) {
            mjaVar.g((slaVar.getSelectedTab() == 11 || slaVar.getSelectedTab() == 12) && mjaVar.a());
        }
        ImageView imageView = slaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = slaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        slaVar.setSearchItemVisibility(8);
        slaVar.R0(true);
        m49 m49Var = slaVar.v0;
        if (m49Var != null) {
            m49Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(t43.h).start();
        }
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        aka akaVar = this.a.W;
        if (akaVar != null) {
            akaVar.a.L7();
        }
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ela elaVar;
        String obj = editTextBoldCursor.getText().toString();
        sla slaVar = this.a;
        aka akaVar = slaVar.W;
        if (akaVar != null) {
            jv1 jv1Var = akaVar.a;
            r7 r7Var = jv1Var.k0;
            if (r7Var != null) {
                jv1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && slaVar.Z0 == null) {
                jv1 jv1Var2 = akaVar.a;
                tu1 tu1Var = jv1Var2.kd;
                if (tu1Var != null) {
                    tu1Var.h();
                }
                jv1Var2.H3 = false;
                jv1Var2.r0 = false;
                jv1Var2.Oc(false);
                jv1Var2.pd();
            }
        }
        slaVar.setSearchItemVisibility(8);
        slaVar.X0 = (obj.length() == 0 && slaVar.Z0 == null) ? false : true;
        slaVar.post(new jz9(this, (byte) 23));
        int i = slaVar.n0[0].F;
        if (i == 1) {
            pka pkaVar = slaVar.j0;
            if (pkaVar != null) {
                pkaVar.G(obj, true);
                return;
            }
            return;
        }
        if (i == 3) {
            pka pkaVar2 = slaVar.l0;
            if (pkaVar2 != null) {
                pkaVar2.G(obj, true);
                return;
            }
            return;
        }
        if (i == 4) {
            pka pkaVar3 = slaVar.k0;
            if (pkaVar3 != null) {
                pkaVar3.G(obj, true);
                return;
            }
            return;
        }
        if (i == 7) {
            lka lkaVar = slaVar.m0;
            if (lkaVar != null) {
                lkaVar.F(obj, true);
                return;
            }
            return;
        }
        if (i != 11 || (elaVar = slaVar.V) == null) {
            return;
        }
        elaVar.E(slaVar.Z0, obj);
    }
}
