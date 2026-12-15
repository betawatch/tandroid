// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zq9 extends lbf {
    public final /* synthetic */ hr9 a;
    public final /* synthetic */ jr9 b;

    public zq9(jr9 jr9Var, hr9 hr9Var) {
        this.b = jr9Var;
        this.a = hr9Var;
    }

    @Override // lbf
    public final void a(boolean z) {
        this.a.n();
        jr9 jr9Var = this.b;
        if (z) {
            xq9 xq9Var = jr9Var.w3;
            jr9Var.y3 = xq9Var.B0;
            jr9Var.z3 = xq9Var.C0;
            jr9Var.A3 = xq9Var.D0;
            jr9Var.setEditTextsLocked(true);
            jr9Var.q3();
            jr9Var.Y2();
            return;
        }
        final int i = jr9Var.y3;
        final int i2 = jr9Var.z3;
        final int i3 = jr9Var.A3;
        jr9Var.y3 = -1;
        jr9Var.z3 = -1;
        jr9Var.A3 = 0;
        boolean z2 = jr9Var.B3;
        final float f = jr9Var.C3;
        final float f2 = jr9Var.D3;
        jr9Var.B3 = false;
        jr9Var.setEditTextsLocked(false);
        jr9Var.Y2();
        if (z2) {
            jr9Var.post(new Runnable() { // from class: yq9
                @Override // java.lang.Runnable
                public final void run() {
                    jr9 jr9Var2 = zq9.this.b;
                    for (int i4 = 0; i4 < jr9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = jr9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof fv9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            fv9 fv9Var = (fv9) childAt;
                            if (jr9.o4(fv9Var.getEditText(), f3, f4)) {
                                return;
                            }
                            if (fv9Var.l() && jr9.o4(fv9Var.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof eo9) {
                            if (jr9.o4(((eo9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof lo9) && jr9.o4(((lo9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        jr9Var2.F4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            jr9Var.post(new tn2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = jr9Var.findFocus();
        if (findFocus instanceof yo9) {
            jr9Var.post(new so9((yo9) findFocus, (byte) 2));
        }
    }
}
