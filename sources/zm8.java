// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zm8 extends kc9 {
    public final Context c;
    public final /* synthetic */ bn8 d;

    public zm8(bn8 bn8Var, Context context) {
        this.d = bn8Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i;
        int b = od9Var.b();
        bn8 bn8Var = this.d;
        if (b == bn8Var.j0 || b == bn8Var.v0 || b == bn8Var.w0) {
            return !bn8Var.J;
        }
        if (!bn8Var.J || b < (i = bn8Var.o0) || b >= bn8Var.E + i) {
            if (b != bn8Var.p0 && b != bn8Var.s0 && b != bn8Var.t0 && (bn8Var.O != 0 || b != bn8Var.u0)) {
                return false;
            }
        } else if (b - i < bn8Var.y) {
            return false;
        }
        return true;
    }

    @Override // rc9
    public final int b() {
        return this.d.y0;
    }

    @Override // rc9
    public final int d(int i) {
        bn8 bn8Var = this.d;
        if (i == bn8Var.i0 || i == bn8Var.n0 || i == bn8Var.r0) {
            return 0;
        }
        if (i == bn8Var.m0) {
            return 1;
        }
        if (i == bn8Var.q0 || i == bn8Var.x0 || i == bn8Var.l0) {
            return 2;
        }
        if (i == bn8Var.p0) {
            return 3;
        }
        if (i == bn8Var.j0) {
            return 4;
        }
        if (i == bn8Var.k0) {
            return 7;
        }
        return (i == bn8Var.s0 || i == bn8Var.t0 || i == bn8Var.u0 || i == bn8Var.v0 || i == bn8Var.w0) ? 6 : 5;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        bn8 bn8Var = this.d;
        byte b = bn8Var.O;
        boolean z = bn8Var.e0;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            fj5 fj5Var = (fj5) view;
            if (i == bn8Var.i0) {
                fj5Var.setText(of6.M0(z ? bn8Var.A0 != null ? 2131743713 : 2131743693 : 2131746879, null));
                return;
            }
            if (i != bn8Var.n0) {
                if (i == bn8Var.r0) {
                    fj5Var.setText(of6.M0(2131745210, null));
                    return;
                }
                return;
            } else if (b == 1) {
                fj5Var.setText(of6.M0(2131746161, null));
                return;
            } else {
                fj5Var.setText(of6.M0(z ? 2131743711 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            tqb tqbVar = (tqb) view;
            tqbVar.setEnabled(!bn8Var.J);
            tqbVar.getCheckBox().setAlpha(!bn8Var.J ? 1.0f : 0.6f);
            if (i == bn8Var.v0) {
                tqbVar.f(of6.M0(2131743732, null), bn8Var.I, true);
                tqbVar.e(null, true);
                return;
            }
            if (i == bn8Var.w0) {
                tqbVar.f(of6.M0(2131743731, null), bn8Var.K, false);
                tqbVar.e(null, true);
                return;
            }
            if (i == bn8Var.s0) {
                tqbVar.f(of6.M0(2131746892, null), bn8Var.H, (bn8Var.t0 == -1 && bn8Var.u0 == -1) ? false : true);
                tqbVar.e(null, true);
                return;
            } else if (i == bn8Var.t0) {
                tqbVar.f(of6.M0(2131746880, null), bn8Var.L, bn8Var.u0 != -1);
                tqbVar.e(null, true);
                return;
            } else {
                if (i == bn8Var.u0) {
                    tqbVar.f(of6.M0(2131746878, null), bn8Var.M, false);
                    tqbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                pqb pqbVar = (pqb) view;
                pqbVar.g(-1, wtb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = wtb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                uub.x(pqbVar, drawable, i3, null, mode);
                uub.x(pqbVar, drawable2, wtb.k7, null, mode);
                pqbVar.p(of6.M0(z ? 2131743707 : 2131754464, null), new po2(drawable, drawable2), false);
                return;
            }
            return;
        }
        frb frbVar = (frb) view;
        frbVar.setFixedSize(0);
        uub.Z(frbVar, context, R.drawable.greydivider_bottom, wtb.b7);
        if (i == bn8Var.l0) {
            frbVar.setText(of6.M0(2131754465, null));
            return;
        }
        if (i == bn8Var.x0) {
            frbVar.setFixedSize(12);
            frbVar.setText(null);
            return;
        }
        int i4 = bn8Var.n - bn8Var.E;
        if (i4 <= 0) {
            frbVar.setText(of6.M0(z ? 2131743747 : 2131754462, null));
        } else if (z) {
            frbVar.setText(of6.H(',', "TodoNewTaskInfo", i4));
        } else {
            frbVar.setText(of6.a0("AddAnOptionInfo", null, 2131754463, of6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        bn8 bn8Var = this.d;
        boolean z = bn8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new eia(context, (cn9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        wm8 wm8Var = new wm8(this, context, z ? 1 : 0);
                        wm8Var.e();
                        uub.h(wtb.d6, null, wm8Var);
                        wm8Var.c(new pz(this, wm8Var, b2));
                        view = wm8Var;
                    } else if (i == 6) {
                        View tqbVar = new tqb(context);
                        uub.h(wtb.d6, null, tqbVar);
                        view = tqbVar;
                    } else if (i != 7) {
                        ym8 ym8Var = new ym8(this, context, z ? 1 : 0, new nv7(bn8Var, (byte) 20));
                        uub.h(wtb.d6, null, ym8Var);
                        ym8Var.c(new pz(this, ym8Var, (byte) 9));
                        ym8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = ym8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new pf(this, ym8Var, b));
                        textView.setOnKeyListener(new w6(ym8Var, (byte) 5));
                        view = ym8Var;
                    } else {
                        xm8 xm8Var = new xm8(this, context, z ? 1 : 0);
                        xm8Var.e();
                        uub.h(wtb.d6, null, xm8Var);
                        xm8Var.c(new pz(this, xm8Var, (byte) 8));
                        view = xm8Var;
                    }
                } else {
                    View pqbVar = new pqb(context);
                    uub.h(wtb.d6, null, pqbVar);
                    view = pqbVar;
                }
            } else {
                view = new frb(context);
            }
        } else {
            View fj5Var = new fj5(this.c, wtb.L6, 21, 15, false, null);
            uub.h(wtb.d6, null, fj5Var);
            view = fj5Var;
        }
        return my6.h(view, view, -1, -2);
    }

    @Override // rc9
    public final void y(od9 od9Var) {
        bn8 bn8Var = this.d;
        boolean z = bn8Var.e0;
        int i = od9Var.f;
        View view = od9Var.a;
        if (i == 4) {
            en8 en8Var = (en8) view;
            en8Var.setTag(1);
            oz ozVar = en8Var.d;
            CharSequence charSequence = bn8Var.F;
            en8Var.o(charSequence != null ? charSequence : "", of6.M0(z ? 2131743692 : 2131746162, null), false);
            en8Var.setTag(null);
            en8Var.setEnabled(!bn8Var.J);
            ozVar.setEnabled(!bn8Var.J);
            uub.Y(ozVar, uub.K(bn8Var.J ? 0.6f : 1.0f, wtb.G6), bn8Var.getResourceProvider());
            bn8Var.t0(od9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                en8 en8Var2 = (en8) view;
                en8Var2.setTag(1);
                CharSequence charSequence2 = bn8Var.G;
                en8Var2.o(charSequence2 != null ? charSequence2 : "", of6.M0(2131754467, null), false);
                en8Var2.setTag(null);
                bn8Var.t0(od9Var.b(), view);
                return;
            }
            return;
        }
        int b = od9Var.b();
        en8 en8Var3 = (en8) view;
        en8Var3.setTag(1);
        oz ozVar2 = en8Var3.d;
        int i2 = b - bn8Var.o0;
        boolean z2 = !bn8Var.J || i2 >= bn8Var.y;
        ozVar2.setEnabled(z2);
        uub.Y(ozVar2, uub.K(z2 ? 1.0f : 0.6f, wtb.G6), bn8Var.getResourceProvider());
        en8Var3.o(bn8Var.w[i2], of6.M0(z ? 2131743694 : 2131747488, null), true);
        en8Var3.setTag(null);
        ImageView imageView = en8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = en8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!bn8Var.g0 && bn8Var.h0 == b) {
            EditTextBoldCursor textView = en8Var3.getTextView();
            textView.requestFocus();
            ol.F3(textView);
            bn8Var.g0 = false;
            bn8Var.h0 = -1;
        }
        bn8Var.t0(b, view);
    }

    @Override // rc9
    public final void z(od9 od9Var) {
        int i = od9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((en8) od9Var.a).getTextView();
            if (textView.isFocused()) {
                bn8 bn8Var = this.d;
                if (bn8Var.d0) {
                    vkb vkbVar = bn8Var.R;
                    if (vkbVar != null) {
                        vkbVar.f();
                    }
                    bn8Var.m0(true);
                }
                bn8Var.c0 = null;
                textView.clearFocus();
                ol.u1(textView);
            }
        }
    }
}
