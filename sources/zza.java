// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zza extends p7 {
    public final /* synthetic */ s1b a;

    public zza(s1b s1bVar) {
        this.a = s1bVar;
    }

    @Override // p7
    public final void g() {
        this.a.e0.setTranslationX(((View) r2.getParent()).getMeasuredWidth() - r2.getRight());
    }

    @Override // p7
    public final void h() {
        s1b s1bVar = this.a;
        nza nzaVar = s1bVar.A0;
        ImageView imageView = s1bVar.i0;
        s1bVar.M0 = false;
        s1bVar.N0 = null;
        t7 t7Var = s1bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && s1bVar.V(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (nzaVar != null) {
            nzaVar.d.P(new b82((byte) 2));
            nzaVar.h = 0L;
            nzaVar.g(false);
        }
        a0b a0bVar = s1bVar.M;
        if (a0bVar != null) {
            zx1 zx1Var = a0bVar.a;
            ix1 ix1Var = zx1Var.Ed;
            if (ix1Var != null) {
                ix1Var.h();
            }
            zx1Var.L3 = false;
            zx1Var.v0 = false;
            zx1Var.fd(false);
            zx1Var.Jd();
        }
        s1bVar.L0 = false;
        s1bVar.setSearchItemVisibility(0);
        s1bVar.U.G(null, true);
        s1bVar.W.G(null, true);
        s1bVar.V.G(null, true);
        s1bVar.a0.F(null, true);
        e1b e1bVar = s1bVar.L;
        if (e1bVar != null) {
            e1bVar.E(null, null);
        }
        s1bVar.X0(false);
        tj9 tj9Var = s1bVar.j0;
        if (tj9Var != null) {
            tj9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(d93.h).start();
        }
        if (s1bVar.q0) {
            s1bVar.q0 = false;
        } else {
            s1bVar.D1(false);
        }
    }

    @Override // p7
    public final void i() {
        s1b s1bVar = this.a;
        s1bVar.M0 = true;
        nza nzaVar = s1bVar.A0;
        if (nzaVar != null) {
            nzaVar.g((s1bVar.getSelectedTab() == 11 || s1bVar.getSelectedTab() == 12) && nzaVar.a());
        }
        ImageView imageView = s1bVar.i0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = s1bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        s1bVar.setSearchItemVisibility(8);
        s1bVar.X0(true);
        tj9 tj9Var = s1bVar.j0;
        if (tj9Var != null) {
            tj9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(d93.h).start();
        }
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        a0b a0bVar = this.a.M;
        if (a0bVar != null) {
            a0bVar.a.U7();
        }
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        e1b e1bVar;
        String obj = editTextBoldCursor.getText().toString();
        s1b s1bVar = this.a;
        a0b a0bVar = s1bVar.M;
        if (a0bVar != null) {
            zx1 zx1Var = a0bVar.a;
            t7 t7Var = zx1Var.o0;
            if (t7Var != null) {
                zx1Var.M3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && s1bVar.N0 == null) {
                zx1 zx1Var2 = a0bVar.a;
                ix1 ix1Var = zx1Var2.Ed;
                if (ix1Var != null) {
                    ix1Var.h();
                }
                zx1Var2.L3 = false;
                zx1Var2.v0 = false;
                zx1Var2.fd(false);
                zx1Var2.Jd();
            }
        }
        s1bVar.setSearchItemVisibility(8);
        s1bVar.L0 = (obj.length() == 0 && s1bVar.N0 == null) ? false : true;
        s1bVar.post(new yja(this, (byte) 17));
        int i = s1bVar.b0[0].y;
        if (i == 1) {
            p0b p0bVar = s1bVar.U;
            if (p0bVar != null) {
                p0bVar.G(obj, true);
                return;
            }
            return;
        }
        if (i == 3) {
            p0b p0bVar2 = s1bVar.W;
            if (p0bVar2 != null) {
                p0bVar2.G(obj, true);
                return;
            }
            return;
        }
        if (i == 4) {
            p0b p0bVar3 = s1bVar.V;
            if (p0bVar3 != null) {
                p0bVar3.G(obj, true);
                return;
            }
            return;
        }
        if (i == 7) {
            m0b m0bVar = s1bVar.a0;
            if (m0bVar != null) {
                m0bVar.F(obj, true);
                return;
            }
            return;
        }
        if (i != 11 || (e1bVar = s1bVar.L) == null) {
            return;
        }
        e1bVar.E(s1bVar.N0, obj);
    }
}
