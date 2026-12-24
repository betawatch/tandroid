// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vy8 extends to9 {
    public final Context c;
    public final /* synthetic */ xy8 d;

    public vy8(xy8 xy8Var, Context context) {
        this.d = xy8Var;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i;
        int b = vp9Var.b();
        xy8 xy8Var = this.d;
        if (b == xy8Var.m0 || b == xy8Var.y0 || b == xy8Var.z0) {
            return !xy8Var.M;
        }
        if (!xy8Var.M || b < (i = xy8Var.r0) || b >= xy8Var.H + i) {
            if (b != xy8Var.s0 && b != xy8Var.v0 && b != xy8Var.w0 && (xy8Var.R != 0 || b != xy8Var.x0)) {
                return false;
            }
        } else if (b - i < xy8Var.y) {
            return false;
        }
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.d.B0;
    }

    @Override // zo9
    public final int d(int i) {
        xy8 xy8Var = this.d;
        if (i == xy8Var.l0 || i == xy8Var.q0 || i == xy8Var.u0) {
            return 0;
        }
        if (i == xy8Var.p0) {
            return 1;
        }
        if (i == xy8Var.t0 || i == xy8Var.A0 || i == xy8Var.o0) {
            return 2;
        }
        if (i == xy8Var.s0) {
            return 3;
        }
        if (i == xy8Var.m0) {
            return 4;
        }
        if (i == xy8Var.n0) {
            return 7;
        }
        return (i == xy8Var.v0 || i == xy8Var.w0 || i == xy8Var.x0 || i == xy8Var.y0 || i == xy8Var.z0) ? 6 : 5;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        xy8 xy8Var = this.d;
        byte b = xy8Var.R;
        boolean z = xy8Var.h0;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            xr5 xr5Var = (xr5) view;
            if (i == xy8Var.l0) {
                xr5Var.setText(xo6.M0(z ? xy8Var.D0 != null ? 2131743518 : 2131743498 : 2131746726, null));
                return;
            }
            if (i != xy8Var.q0) {
                if (i == xy8Var.u0) {
                    xr5Var.setText(xo6.M0(2131745048, null));
                    return;
                }
                return;
            } else if (b == 1) {
                xr5Var.setText(xo6.M0(2131746008, null));
                return;
            } else {
                xr5Var.setText(xo6.M0(z ? 2131743516 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            g5c g5cVar = (g5c) view;
            g5cVar.setEnabled(!xy8Var.M);
            g5cVar.getCheckBox().setAlpha(!xy8Var.M ? 1.0f : 0.6f);
            if (i == xy8Var.y0) {
                g5cVar.f(xo6.M0(2131743537, null), xy8Var.L, true);
                g5cVar.e(null, true);
                return;
            }
            if (i == xy8Var.z0) {
                g5cVar.f(xo6.M0(2131743536, null), xy8Var.N, false);
                g5cVar.e(null, true);
                return;
            }
            if (i == xy8Var.v0) {
                g5cVar.f(xo6.M0(2131746739, null), xy8Var.K, (xy8Var.w0 == -1 && xy8Var.x0 == -1) ? false : true);
                g5cVar.e(null, true);
                return;
            } else if (i == xy8Var.w0) {
                g5cVar.f(xo6.M0(2131746727, null), xy8Var.O, xy8Var.x0 != -1);
                g5cVar.e(null, true);
                return;
            } else {
                if (i == xy8Var.x0) {
                    g5cVar.f(xo6.M0(2131746725, null), xy8Var.P, false);
                    g5cVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                c5c c5cVar = (c5c) view;
                c5cVar.g(-1, l8c.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = l8c.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                n9c.x(c5cVar, drawable, i3, null, mode);
                n9c.x(c5cVar, drawable2, l8c.e7, null, mode);
                c5cVar.p(xo6.M0(z ? 2131743512 : 2131754464, null), new sr2(drawable, drawable2), false);
                return;
            }
            return;
        }
        s5c s5cVar = (s5c) view;
        s5cVar.setFixedSize(0);
        n9c.Z(s5cVar, context, R.drawable.greydivider_bottom, l8c.V6);
        if (i == xy8Var.o0) {
            s5cVar.setText(xo6.M0(2131754465, null));
            return;
        }
        if (i == xy8Var.A0) {
            s5cVar.setFixedSize(12);
            s5cVar.setText(null);
            return;
        }
        int i4 = xy8Var.n - xy8Var.H;
        if (i4 <= 0) {
            s5cVar.setText(xo6.M0(z ? 2131743552 : 2131754462, null));
        } else if (z) {
            s5cVar.setText(xo6.H(',', "TodoNewTaskInfo", i4));
        } else {
            s5cVar.setText(xo6.a0("AddAnOptionInfo", null, 2131754463, xo6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        xy8 xy8Var = this.d;
        boolean z = xy8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new qva(context, (dg9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        sy8 sy8Var = new sy8(this, context, z ? 1 : 0);
                        sy8Var.e();
                        n9c.h(l8c.X5, null, sy8Var);
                        sy8Var.d(new h10(this, sy8Var, b2));
                        view = sy8Var;
                    } else if (i == 6) {
                        View g5cVar = new g5c(context);
                        n9c.h(l8c.X5, null, g5cVar);
                        view = g5cVar;
                    } else if (i != 7) {
                        uy8 uy8Var = new uy8(this, context, z ? 1 : 0, new jx6(xy8Var, (byte) 26));
                        n9c.h(l8c.X5, null, uy8Var);
                        uy8Var.d(new h10(this, uy8Var, (byte) 9));
                        uy8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = uy8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dh(this, uy8Var, b));
                        textView.setOnKeyListener(new y6(uy8Var, (byte) 5));
                        view = uy8Var;
                    } else {
                        ty8 ty8Var = new ty8(this, context, z ? 1 : 0);
                        ty8Var.e();
                        n9c.h(l8c.X5, null, ty8Var);
                        ty8Var.d(new h10(this, ty8Var, (byte) 8));
                        view = ty8Var;
                    }
                } else {
                    View c5cVar = new c5c(context);
                    n9c.h(l8c.X5, null, c5cVar);
                    view = c5cVar;
                }
            } else {
                view = new s5c(context);
            }
        } else {
            View xr5Var = new xr5(this.c, l8c.F6, 21, 15, false, null);
            n9c.h(l8c.X5, null, xr5Var);
            view = xr5Var;
        }
        return yz6.g(view, view, -1, -2);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        xy8 xy8Var = this.d;
        boolean z = xy8Var.h0;
        int i = vp9Var.f;
        View view = vp9Var.a;
        if (i == 4) {
            az8 az8Var = (az8) view;
            az8Var.setTag(1);
            g10 g10Var = az8Var.d;
            CharSequence charSequence = xy8Var.I;
            az8Var.o(charSequence != null ? charSequence : "", xo6.M0(z ? 2131743497 : 2131746009, null), false);
            az8Var.setTag(null);
            az8Var.setEnabled(!xy8Var.M);
            g10Var.setEnabled(!xy8Var.M);
            n9c.Y(g10Var, n9c.K(xy8Var.M ? 0.6f : 1.0f, l8c.A6), xy8Var.getResourceProvider());
            xy8Var.B0(vp9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                az8 az8Var2 = (az8) view;
                az8Var2.setTag(1);
                CharSequence charSequence2 = xy8Var.J;
                az8Var2.o(charSequence2 != null ? charSequence2 : "", xo6.M0(2131754467, null), false);
                az8Var2.setTag(null);
                xy8Var.B0(vp9Var.b(), view);
                return;
            }
            return;
        }
        int b = vp9Var.b();
        az8 az8Var3 = (az8) view;
        az8Var3.setTag(1);
        g10 g10Var2 = az8Var3.d;
        int i2 = b - xy8Var.r0;
        boolean z2 = !xy8Var.M || i2 >= xy8Var.y;
        g10Var2.setEnabled(z2);
        n9c.Y(g10Var2, n9c.K(z2 ? 1.0f : 0.6f, l8c.A6), xy8Var.getResourceProvider());
        az8Var3.o(xy8Var.w[i2], xo6.M0(z ? 2131743499 : 2131747336, null), true);
        az8Var3.setTag(null);
        ImageView imageView = az8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = az8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!xy8Var.j0 && xy8Var.k0 == b) {
            EditTextBoldCursor textView = az8Var3.getTextView();
            textView.requestFocus();
            cn.I3(textView);
            xy8Var.j0 = false;
            xy8Var.k0 = -1;
        }
        xy8Var.B0(b, view);
    }

    @Override // zo9
    public final void z(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((az8) vp9Var.a).getTextView();
            if (textView.isFocused()) {
                xy8 xy8Var = this.d;
                if (xy8Var.g0) {
                    izb izbVar = xy8Var.U;
                    if (izbVar != null) {
                        izbVar.f();
                    }
                    xy8Var.t0(true);
                }
                xy8Var.f0 = null;
                textView.clearFocus();
                cn.x1(textView);
            }
        }
    }
}
