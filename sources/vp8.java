// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vp8 extends gf9 {
    public final Context c;
    public final /* synthetic */ xp8 d;

    public vp8(xp8 xp8Var, Context context) {
        this.d = xp8Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i;
        int b = ig9Var.b();
        xp8 xp8Var = this.d;
        if (b == xp8Var.j0 || b == xp8Var.v0 || b == xp8Var.w0) {
            return !xp8Var.J;
        }
        if (!xp8Var.J || b < (i = xp8Var.o0) || b >= xp8Var.E + i) {
            if (b != xp8Var.p0 && b != xp8Var.s0 && b != xp8Var.t0 && (xp8Var.O != 0 || b != xp8Var.u0)) {
                return false;
            }
        } else if (b - i < xp8Var.y) {
            return false;
        }
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.d.y0;
    }

    @Override // mf9
    public final int d(int i) {
        xp8 xp8Var = this.d;
        if (i == xp8Var.i0 || i == xp8Var.n0 || i == xp8Var.r0) {
            return 0;
        }
        if (i == xp8Var.m0) {
            return 1;
        }
        if (i == xp8Var.q0 || i == xp8Var.x0 || i == xp8Var.l0) {
            return 2;
        }
        if (i == xp8Var.p0) {
            return 3;
        }
        if (i == xp8Var.j0) {
            return 4;
        }
        if (i == xp8Var.k0) {
            return 7;
        }
        return (i == xp8Var.s0 || i == xp8Var.t0 || i == xp8Var.u0 || i == xp8Var.v0 || i == xp8Var.w0) ? 6 : 5;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        xp8 xp8Var = this.d;
        byte b = xp8Var.O;
        boolean z = xp8Var.e0;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            zk5 zk5Var = (zk5) view;
            if (i == xp8Var.i0) {
                zk5Var.setText(kh6.M0(z ? xp8Var.A0 != null ? 2131743660 : 2131743640 : 2131746831, null));
                return;
            }
            if (i != xp8Var.n0) {
                if (i == xp8Var.r0) {
                    zk5Var.setText(kh6.M0(2131745159, null));
                    return;
                }
                return;
            } else if (b == 1) {
                zk5Var.setText(kh6.M0(2131746113, null));
                return;
            } else {
                zk5Var.setText(kh6.M0(z ? 2131743658 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            ktb ktbVar = (ktb) view;
            ktbVar.setEnabled(!xp8Var.J);
            ktbVar.getCheckBox().setAlpha(!xp8Var.J ? 1.0f : 0.6f);
            if (i == xp8Var.v0) {
                ktbVar.f(kh6.M0(2131743679, null), xp8Var.I, true);
                ktbVar.e(null, true);
                return;
            }
            if (i == xp8Var.w0) {
                ktbVar.f(kh6.M0(2131743678, null), xp8Var.K, false);
                ktbVar.e(null, true);
                return;
            }
            if (i == xp8Var.s0) {
                ktbVar.f(kh6.M0(2131746844, null), xp8Var.H, (xp8Var.t0 == -1 && xp8Var.u0 == -1) ? false : true);
                ktbVar.e(null, true);
                return;
            } else if (i == xp8Var.t0) {
                ktbVar.f(kh6.M0(2131746832, null), xp8Var.L, xp8Var.u0 != -1);
                ktbVar.e(null, true);
                return;
            } else {
                if (i == xp8Var.u0) {
                    ktbVar.f(kh6.M0(2131746830, null), xp8Var.M, false);
                    ktbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                gtb gtbVar = (gtb) view;
                gtbVar.g(-1, nwb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = nwb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                lxb.x(gtbVar, drawable, i3, null, mode);
                lxb.x(gtbVar, drawable2, nwb.k7, null, mode);
                gtbVar.p(kh6.M0(z ? 2131743654 : 2131754464, null), new zo2(drawable, drawable2), false);
                return;
            }
            return;
        }
        wtb wtbVar = (wtb) view;
        wtbVar.setFixedSize(0);
        lxb.Z(wtbVar, context, R.drawable.greydivider_bottom, nwb.b7);
        if (i == xp8Var.l0) {
            wtbVar.setText(kh6.M0(2131754465, null));
            return;
        }
        if (i == xp8Var.x0) {
            wtbVar.setFixedSize(12);
            wtbVar.setText(null);
            return;
        }
        int i4 = xp8Var.n - xp8Var.E;
        if (i4 <= 0) {
            wtbVar.setText(kh6.M0(z ? 2131743694 : 2131754462, null));
        } else if (z) {
            wtbVar.setText(kh6.H(',', "TodoNewTaskInfo", i4));
        } else {
            wtbVar.setText(kh6.a0("AddAnOptionInfo", null, 2131754463, kh6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        xp8 xp8Var = this.d;
        boolean z = xp8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new ska(context, (op9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        sp8 sp8Var = new sp8(this, context, z ? 1 : 0);
                        sp8Var.e();
                        lxb.h(nwb.d6, null, sp8Var);
                        sp8Var.c(new b00(this, sp8Var, b2));
                        view = sp8Var;
                    } else if (i == 6) {
                        View ktbVar = new ktb(context);
                        lxb.h(nwb.d6, null, ktbVar);
                        view = ktbVar;
                    } else if (i != 7) {
                        up8 up8Var = new up8(this, context, z ? 1 : 0, new sc7(xp8Var, (byte) 23));
                        lxb.h(nwb.d6, null, up8Var);
                        up8Var.c(new b00(this, up8Var, (byte) 9));
                        up8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = up8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, up8Var, b));
                        textView.setOnKeyListener(new y6(up8Var, (byte) 5));
                        view = up8Var;
                    } else {
                        tp8 tp8Var = new tp8(this, context, z ? 1 : 0);
                        tp8Var.e();
                        lxb.h(nwb.d6, null, tp8Var);
                        tp8Var.c(new b00(this, tp8Var, (byte) 8));
                        view = tp8Var;
                    }
                } else {
                    View gtbVar = new gtb(context);
                    lxb.h(nwb.d6, null, gtbVar);
                    view = gtbVar;
                }
            } else {
                view = new wtb(context);
            }
        } else {
            View zk5Var = new zk5(this.c, nwb.L6, 21, 15, false, null);
            lxb.h(nwb.d6, null, zk5Var);
            view = zk5Var;
        }
        return j07.h(view, view, -1, -2);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        xp8 xp8Var = this.d;
        boolean z = xp8Var.e0;
        int i = ig9Var.f;
        View view = ig9Var.a;
        if (i == 4) {
            aq8 aq8Var = (aq8) view;
            aq8Var.setTag(1);
            a00 a00Var = aq8Var.d;
            CharSequence charSequence = xp8Var.F;
            aq8Var.o(charSequence != null ? charSequence : "", kh6.M0(z ? 2131743639 : 2131746114, null), false);
            aq8Var.setTag(null);
            aq8Var.setEnabled(!xp8Var.J);
            a00Var.setEnabled(!xp8Var.J);
            lxb.Y(a00Var, lxb.K(xp8Var.J ? 0.6f : 1.0f, nwb.G6), xp8Var.getResourceProvider());
            xp8Var.t0(ig9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                aq8 aq8Var2 = (aq8) view;
                aq8Var2.setTag(1);
                CharSequence charSequence2 = xp8Var.G;
                aq8Var2.o(charSequence2 != null ? charSequence2 : "", kh6.M0(2131754467, null), false);
                aq8Var2.setTag(null);
                xp8Var.t0(ig9Var.b(), view);
                return;
            }
            return;
        }
        int b = ig9Var.b();
        aq8 aq8Var3 = (aq8) view;
        aq8Var3.setTag(1);
        a00 a00Var2 = aq8Var3.d;
        int i2 = b - xp8Var.o0;
        boolean z2 = !xp8Var.J || i2 >= xp8Var.y;
        a00Var2.setEnabled(z2);
        lxb.Y(a00Var2, lxb.K(z2 ? 1.0f : 0.6f, nwb.G6), xp8Var.getResourceProvider());
        aq8Var3.o(xp8Var.w[i2], kh6.M0(z ? 2131743641 : 2131747440, null), true);
        aq8Var3.setTag(null);
        ImageView imageView = aq8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = aq8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!xp8Var.g0 && xp8Var.h0 == b) {
            EditTextBoldCursor textView = aq8Var3.getTextView();
            textView.requestFocus();
            bm.H3(textView);
            xp8Var.g0 = false;
            xp8Var.h0 = -1;
        }
        xp8Var.t0(b, view);
    }

    @Override // mf9
    public final void z(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((aq8) ig9Var.a).getTextView();
            if (textView.isFocused()) {
                xp8 xp8Var = this.d;
                if (xp8Var.d0) {
                    nnb nnbVar = xp8Var.R;
                    if (nnbVar != null) {
                        nnbVar.f();
                    }
                    xp8Var.m0(true);
                }
                xp8Var.c0 = null;
                textView.clearFocus();
                bm.w1(textView);
            }
        }
    }
}
