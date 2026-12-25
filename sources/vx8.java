// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vx8 extends tn9 {
    public final Context c;
    public final /* synthetic */ xx8 d;

    public vx8(xx8 xx8Var, Context context) {
        this.d = xx8Var;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i;
        int b = vo9Var.b();
        xx8 xx8Var = this.d;
        if (b == xx8Var.m0 || b == xx8Var.y0 || b == xx8Var.z0) {
            return !xx8Var.M;
        }
        if (!xx8Var.M || b < (i = xx8Var.r0) || b >= xx8Var.H + i) {
            if (b != xx8Var.s0 && b != xx8Var.v0 && b != xx8Var.w0 && (xx8Var.R != 0 || b != xx8Var.x0)) {
                return false;
            }
        } else if (b - i < xx8Var.y) {
            return false;
        }
        return true;
    }

    @Override // zn9
    public final int b() {
        return this.d.B0;
    }

    @Override // zn9
    public final int d(int i) {
        xx8 xx8Var = this.d;
        if (i == xx8Var.l0 || i == xx8Var.q0 || i == xx8Var.u0) {
            return 0;
        }
        if (i == xx8Var.p0) {
            return 1;
        }
        if (i == xx8Var.t0 || i == xx8Var.A0 || i == xx8Var.o0) {
            return 2;
        }
        if (i == xx8Var.s0) {
            return 3;
        }
        if (i == xx8Var.m0) {
            return 4;
        }
        if (i == xx8Var.n0) {
            return 7;
        }
        return (i == xx8Var.v0 || i == xx8Var.w0 || i == xx8Var.x0 || i == xx8Var.y0 || i == xx8Var.z0) ? 6 : 5;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        xx8 xx8Var = this.d;
        byte b = xx8Var.R;
        boolean z = xx8Var.h0;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            tr5 tr5Var = (tr5) view;
            if (i == xx8Var.l0) {
                tr5Var.setText(uo6.M0(z ? xx8Var.D0 != null ? 2131743521 : 2131743501 : 2131746729, null));
                return;
            }
            if (i != xx8Var.q0) {
                if (i == xx8Var.u0) {
                    tr5Var.setText(uo6.M0(2131745051, null));
                    return;
                }
                return;
            } else if (b == 1) {
                tr5Var.setText(uo6.M0(2131746011, null));
                return;
            } else {
                tr5Var.setText(uo6.M0(z ? 2131743519 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            a4c a4cVar = (a4c) view;
            a4cVar.setEnabled(!xx8Var.M);
            a4cVar.getCheckBox().setAlpha(!xx8Var.M ? 1.0f : 0.6f);
            if (i == xx8Var.y0) {
                a4cVar.f(uo6.M0(2131743540, null), xx8Var.L, true);
                a4cVar.e(null, true);
                return;
            }
            if (i == xx8Var.z0) {
                a4cVar.f(uo6.M0(2131743539, null), xx8Var.N, false);
                a4cVar.e(null, true);
                return;
            }
            if (i == xx8Var.v0) {
                a4cVar.f(uo6.M0(2131746742, null), xx8Var.K, (xx8Var.w0 == -1 && xx8Var.x0 == -1) ? false : true);
                a4cVar.e(null, true);
                return;
            } else if (i == xx8Var.w0) {
                a4cVar.f(uo6.M0(2131746730, null), xx8Var.O, xx8Var.x0 != -1);
                a4cVar.e(null, true);
                return;
            } else {
                if (i == xx8Var.x0) {
                    a4cVar.f(uo6.M0(2131746728, null), xx8Var.P, false);
                    a4cVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                w3c w3cVar = (w3c) view;
                w3cVar.g(-1, d7c.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = d7c.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                f8c.x(w3cVar, drawable, i3, null, mode);
                f8c.x(w3cVar, drawable2, d7c.e7, null, mode);
                w3cVar.p(uo6.M0(z ? 2131743515 : 2131754464, null), new qr2(drawable, drawable2), false);
                return;
            }
            return;
        }
        m4c m4cVar = (m4c) view;
        m4cVar.setFixedSize(0);
        f8c.Z(m4cVar, context, R.drawable.greydivider_bottom, d7c.V6);
        if (i == xx8Var.o0) {
            m4cVar.setText(uo6.M0(2131754465, null));
            return;
        }
        if (i == xx8Var.A0) {
            m4cVar.setFixedSize(12);
            m4cVar.setText(null);
            return;
        }
        int i4 = xx8Var.n - xx8Var.H;
        if (i4 <= 0) {
            m4cVar.setText(uo6.M0(z ? 2131743555 : 2131754462, null));
        } else if (z) {
            m4cVar.setText(uo6.H(',', "TodoNewTaskInfo", i4));
        } else {
            m4cVar.setText(uo6.a0("AddAnOptionInfo", null, 2131754463, uo6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        xx8 xx8Var = this.d;
        boolean z = xx8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new qua(context, (hd9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        sx8 sx8Var = new sx8(this, context, z ? 1 : 0);
                        sx8Var.e();
                        f8c.h(d7c.X5, null, sx8Var);
                        sx8Var.d(new h10(this, sx8Var, b2));
                        view = sx8Var;
                    } else if (i == 6) {
                        View a4cVar = new a4c(context);
                        f8c.h(d7c.X5, null, a4cVar);
                        view = a4cVar;
                    } else if (i != 7) {
                        ux8 ux8Var = new ux8(this, context, z ? 1 : 0, new tw6(xx8Var, (byte) 27));
                        f8c.h(d7c.X5, null, ux8Var);
                        ux8Var.d(new h10(this, ux8Var, (byte) 9));
                        ux8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = ux8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dh(this, ux8Var, b));
                        textView.setOnKeyListener(new y6(ux8Var, (byte) 5));
                        view = ux8Var;
                    } else {
                        tx8 tx8Var = new tx8(this, context, z ? 1 : 0);
                        tx8Var.e();
                        f8c.h(d7c.X5, null, tx8Var);
                        tx8Var.d(new h10(this, tx8Var, (byte) 8));
                        view = tx8Var;
                    }
                } else {
                    View w3cVar = new w3c(context);
                    f8c.h(d7c.X5, null, w3cVar);
                    view = w3cVar;
                }
            } else {
                view = new m4c(context);
            }
        } else {
            View tr5Var = new tr5(this.c, d7c.F6, 21, 15, false, null);
            f8c.h(d7c.X5, null, tr5Var);
            view = tr5Var;
        }
        return jz6.h(view, view, -1, -2);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        xx8 xx8Var = this.d;
        boolean z = xx8Var.h0;
        int i = vo9Var.f;
        View view = vo9Var.a;
        if (i == 4) {
            ay8 ay8Var = (ay8) view;
            ay8Var.setTag(1);
            g10 g10Var = ay8Var.d;
            CharSequence charSequence = xx8Var.I;
            ay8Var.o(charSequence != null ? charSequence : "", uo6.M0(z ? 2131743500 : 2131746012, null), false);
            ay8Var.setTag(null);
            ay8Var.setEnabled(!xx8Var.M);
            g10Var.setEnabled(!xx8Var.M);
            f8c.Y(g10Var, f8c.K(xx8Var.M ? 0.6f : 1.0f, d7c.A6), xx8Var.getResourceProvider());
            xx8Var.B0(vo9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                ay8 ay8Var2 = (ay8) view;
                ay8Var2.setTag(1);
                CharSequence charSequence2 = xx8Var.J;
                ay8Var2.o(charSequence2 != null ? charSequence2 : "", uo6.M0(2131754467, null), false);
                ay8Var2.setTag(null);
                xx8Var.B0(vo9Var.b(), view);
                return;
            }
            return;
        }
        int b = vo9Var.b();
        ay8 ay8Var3 = (ay8) view;
        ay8Var3.setTag(1);
        g10 g10Var2 = ay8Var3.d;
        int i2 = b - xx8Var.r0;
        boolean z2 = !xx8Var.M || i2 >= xx8Var.y;
        g10Var2.setEnabled(z2);
        f8c.Y(g10Var2, f8c.K(z2 ? 1.0f : 0.6f, d7c.A6), xx8Var.getResourceProvider());
        ay8Var3.o(xx8Var.w[i2], uo6.M0(z ? 2131743502 : 2131747339, null), true);
        ay8Var3.setTag(null);
        ImageView imageView = ay8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = ay8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!xx8Var.j0 && xx8Var.k0 == b) {
            EditTextBoldCursor textView = ay8Var3.getTextView();
            textView.requestFocus();
            cn.I3(textView);
            xx8Var.j0 = false;
            xx8Var.k0 = -1;
        }
        xx8Var.B0(b, view);
    }

    @Override // zn9
    public final void z(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((ay8) vo9Var.a).getTextView();
            if (textView.isFocused()) {
                xx8 xx8Var = this.d;
                if (xx8Var.g0) {
                    cyb cybVar = xx8Var.U;
                    if (cybVar != null) {
                        cybVar.f();
                    }
                    xx8Var.t0(true);
                }
                xx8Var.f0 = null;
                textView.clearFocus();
                cn.x1(textView);
            }
        }
    }
}
