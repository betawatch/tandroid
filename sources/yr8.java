// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yr8 extends bh9 {
    public final Context c;
    public final /* synthetic */ as8 d;

    public yr8(as8 as8Var, Context context) {
        this.d = as8Var;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i;
        int b = ci9Var.b();
        as8 as8Var = this.d;
        if (b == as8Var.m0 || b == as8Var.y0 || b == as8Var.z0) {
            return !as8Var.M;
        }
        if (!as8Var.M || b < (i = as8Var.r0) || b >= as8Var.H + i) {
            if (b != as8Var.s0 && b != as8Var.v0 && b != as8Var.w0 && (as8Var.R != 0 || b != as8Var.x0)) {
                return false;
            }
        } else if (b - i < as8Var.y) {
            return false;
        }
        return true;
    }

    @Override // gh9
    public final int b() {
        return this.d.B0;
    }

    @Override // gh9
    public final int d(int i) {
        as8 as8Var = this.d;
        if (i == as8Var.l0 || i == as8Var.q0 || i == as8Var.u0) {
            return 0;
        }
        if (i == as8Var.p0) {
            return 1;
        }
        if (i == as8Var.t0 || i == as8Var.A0 || i == as8Var.o0) {
            return 2;
        }
        if (i == as8Var.s0) {
            return 3;
        }
        if (i == as8Var.m0) {
            return 4;
        }
        if (i == as8Var.n0) {
            return 7;
        }
        return (i == as8Var.v0 || i == as8Var.w0 || i == as8Var.x0 || i == as8Var.y0 || i == as8Var.z0) ? 6 : 5;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        as8 as8Var = this.d;
        byte b = as8Var.R;
        boolean z = as8Var.h0;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            bm5 bm5Var = (bm5) view;
            if (i == as8Var.l0) {
                bm5Var.setText(fj6.M0(z ? as8Var.D0 != null ? 2131743487 : 2131743467 : 2131746696, null));
                return;
            }
            if (i != as8Var.q0) {
                if (i == as8Var.u0) {
                    bm5Var.setText(fj6.M0(2131745018, null));
                    return;
                }
                return;
            } else if (b == 1) {
                bm5Var.setText(fj6.M0(2131745978, null));
                return;
            } else {
                bm5Var.setText(fj6.M0(z ? 2131743485 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            tie tieVar = (tie) view;
            tieVar.setEnabled(!as8Var.M);
            tieVar.getCheckBox().setAlpha(!as8Var.M ? 1.0f : 0.6f);
            if (i == as8Var.y0) {
                tieVar.f(fj6.M0(2131743506, null), as8Var.L, true);
                tieVar.e(null, true);
                return;
            }
            if (i == as8Var.z0) {
                tieVar.f(fj6.M0(2131743505, null), as8Var.N, false);
                tieVar.e(null, true);
                return;
            }
            if (i == as8Var.v0) {
                tieVar.f(fj6.M0(2131746709, null), as8Var.K, (as8Var.w0 == -1 && as8Var.x0 == -1) ? false : true);
                tieVar.e(null, true);
                return;
            } else if (i == as8Var.w0) {
                tieVar.f(fj6.M0(2131746697, null), as8Var.O, as8Var.x0 != -1);
                tieVar.e(null, true);
                return;
            } else {
                if (i == as8Var.x0) {
                    tieVar.f(fj6.M0(2131746695, null), as8Var.P, false);
                    tieVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                pie pieVar = (pie) view;
                pieVar.g(-1, yle.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = yle.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                ane.x(pieVar, drawable, i3, null, mode);
                ane.x(pieVar, drawable2, yle.e7, null, mode);
                pieVar.p(fj6.M0(z ? 2131743481 : 2131754464, null), new wo2(drawable, drawable2), false);
                return;
            }
            return;
        }
        fje fjeVar = (fje) view;
        fjeVar.setFixedSize(0);
        ane.Z(fjeVar, context, R.drawable.greydivider_bottom, yle.V6);
        if (i == as8Var.o0) {
            fjeVar.setText(fj6.M0(2131754465, null));
            return;
        }
        if (i == as8Var.A0) {
            fjeVar.setFixedSize(12);
            fjeVar.setText(null);
            return;
        }
        int i4 = as8Var.n - as8Var.H;
        if (i4 <= 0) {
            fjeVar.setText(fj6.M0(z ? 2131743521 : 2131754462, null));
        } else if (z) {
            fjeVar.setText(fj6.H(',', "TodoNewTaskInfo", i4));
        } else {
            fjeVar.setText(fj6.a0("AddAnOptionInfo", null, 2131754463, fj6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        as8 as8Var = this.d;
        boolean z = as8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new tma(context, (y69) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        vr8 vr8Var = new vr8(this, context, z ? 1 : 0);
                        vr8Var.e();
                        ane.h(yle.X5, null, vr8Var);
                        vr8Var.d(new q00(this, vr8Var, b2));
                        view = vr8Var;
                    } else if (i == 6) {
                        View tieVar = new tie(context);
                        ane.h(yle.X5, null, tieVar);
                        view = tieVar;
                    } else if (i != 7) {
                        xr8 xr8Var = new xr8(this, context, z ? 1 : 0, new cr6(as8Var, (byte) 27));
                        ane.h(yle.X5, null, xr8Var);
                        xr8Var.d(new q00(this, xr8Var, (byte) 9));
                        xr8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = xr8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new zg(this, xr8Var, b));
                        textView.setOnKeyListener(new x6(xr8Var, (byte) 5));
                        view = xr8Var;
                    } else {
                        wr8 wr8Var = new wr8(this, context, z ? 1 : 0);
                        wr8Var.e();
                        ane.h(yle.X5, null, wr8Var);
                        wr8Var.d(new q00(this, wr8Var, (byte) 8));
                        view = wr8Var;
                    }
                } else {
                    View pieVar = new pie(context);
                    ane.h(yle.X5, null, pieVar);
                    view = pieVar;
                }
            } else {
                view = new fje(context);
            }
        } else {
            View bm5Var = new bm5(this.c, yle.F6, 21, 15, false, null);
            ane.h(yle.X5, null, bm5Var);
            view = bm5Var;
        }
        return zt6.i(view, view, -1, -2);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        as8 as8Var = this.d;
        boolean z = as8Var.h0;
        int i = ci9Var.f;
        View view = ci9Var.a;
        if (i == 4) {
            ds8 ds8Var = (ds8) view;
            ds8Var.setTag(1);
            p00 p00Var = ds8Var.d;
            CharSequence charSequence = as8Var.I;
            ds8Var.o(charSequence != null ? charSequence : "", fj6.M0(z ? 2131743466 : 2131745979, null), false);
            ds8Var.setTag(null);
            ds8Var.setEnabled(!as8Var.M);
            p00Var.setEnabled(!as8Var.M);
            ane.Y(p00Var, ane.K(as8Var.M ? 0.6f : 1.0f, yle.A6), as8Var.getResourceProvider());
            as8Var.B0(ci9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                ds8 ds8Var2 = (ds8) view;
                ds8Var2.setTag(1);
                CharSequence charSequence2 = as8Var.J;
                ds8Var2.o(charSequence2 != null ? charSequence2 : "", fj6.M0(2131754467, null), false);
                ds8Var2.setTag(null);
                as8Var.B0(ci9Var.b(), view);
                return;
            }
            return;
        }
        int b = ci9Var.b();
        ds8 ds8Var3 = (ds8) view;
        ds8Var3.setTag(1);
        p00 p00Var2 = ds8Var3.d;
        int i2 = b - as8Var.r0;
        boolean z2 = !as8Var.M || i2 >= as8Var.y;
        p00Var2.setEnabled(z2);
        ane.Y(p00Var2, ane.K(z2 ? 1.0f : 0.6f, yle.A6), as8Var.getResourceProvider());
        ds8Var3.o(as8Var.w[i2], fj6.M0(z ? 2131743468 : 2131747306, null), true);
        ds8Var3.setTag(null);
        ImageView imageView = ds8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = ds8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!as8Var.j0 && as8Var.k0 == b) {
            EditTextBoldCursor textView = ds8Var3.getTextView();
            textView.requestFocus();
            nm.J3(textView);
            as8Var.j0 = false;
            as8Var.k0 = -1;
        }
        as8Var.B0(b, view);
    }

    @Override // gh9
    public final void z(ci9 ci9Var) {
        int i = ci9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((ds8) ci9Var.a).getTextView();
            if (textView.isFocused()) {
                as8 as8Var = this.d;
                if (as8Var.g0) {
                    mpb mpbVar = as8Var.U;
                    if (mpbVar != null) {
                        mpbVar.f();
                    }
                    as8Var.u0(true);
                }
                as8Var.f0 = null;
                textView.clearFocus();
                nm.x1(textView);
            }
        }
    }
}
