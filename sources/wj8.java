// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wj8 extends k99 {
    public final Context c;
    public final /* synthetic */ yj8 d;

    public wj8(yj8 yj8Var, Context context) {
        this.d = yj8Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i;
        int b = na9Var.b();
        yj8 yj8Var = this.d;
        if (b == yj8Var.j0 || b == yj8Var.v0 || b == yj8Var.w0) {
            return !yj8Var.J;
        }
        if (!yj8Var.J || b < (i = yj8Var.o0) || b >= yj8Var.E + i) {
            if (b != yj8Var.p0 && b != yj8Var.s0 && b != yj8Var.t0 && (yj8Var.O != 0 || b != yj8Var.u0)) {
                return false;
            }
        } else if (b - i < yj8Var.y) {
            return false;
        }
        return true;
    }

    @Override // r99
    public final int b() {
        return this.d.y0;
    }

    @Override // r99
    public final int d(int i) {
        yj8 yj8Var = this.d;
        if (i == yj8Var.i0 || i == yj8Var.n0 || i == yj8Var.r0) {
            return 0;
        }
        if (i == yj8Var.m0) {
            return 1;
        }
        if (i == yj8Var.q0 || i == yj8Var.x0 || i == yj8Var.l0) {
            return 2;
        }
        if (i == yj8Var.p0) {
            return 3;
        }
        if (i == yj8Var.j0) {
            return 4;
        }
        if (i == yj8Var.k0) {
            return 7;
        }
        return (i == yj8Var.s0 || i == yj8Var.t0 || i == yj8Var.u0 || i == yj8Var.v0 || i == yj8Var.w0) ? 6 : 5;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        yj8 yj8Var = this.d;
        byte b = yj8Var.O;
        boolean z = yj8Var.e0;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            kg5 kg5Var = (kg5) view;
            if (i == yj8Var.i0) {
                kg5Var.setText(sc6.M0(z ? yj8Var.A0 != null ? 2131743719 : 2131743699 : 2131746884, null));
                return;
            }
            if (i != yj8Var.n0) {
                if (i == yj8Var.r0) {
                    kg5Var.setText(sc6.M0(2131745215, null));
                    return;
                }
                return;
            } else if (b == 1) {
                kg5Var.setText(sc6.M0(2131746166, null));
                return;
            } else {
                kg5Var.setText(sc6.M0(z ? 2131743717 : 2131754231, null));
                return;
            }
        }
        if (i2 == 6) {
            lnb lnbVar = (lnb) view;
            lnbVar.setEnabled(!yj8Var.J);
            lnbVar.getCheckBox().setAlpha(!yj8Var.J ? 1.0f : 0.6f);
            if (i == yj8Var.v0) {
                lnbVar.f(sc6.M0(2131743738, null), yj8Var.I, true);
                lnbVar.e(null, true);
                return;
            }
            if (i == yj8Var.w0) {
                lnbVar.f(sc6.M0(2131743737, null), yj8Var.K, false);
                lnbVar.e(null, true);
                return;
            }
            if (i == yj8Var.s0) {
                lnbVar.f(sc6.M0(2131746897, null), yj8Var.H, (yj8Var.t0 == -1 && yj8Var.u0 == -1) ? false : true);
                lnbVar.e(null, true);
                return;
            } else if (i == yj8Var.t0) {
                lnbVar.f(sc6.M0(2131746885, null), yj8Var.L, yj8Var.u0 != -1);
                lnbVar.e(null, true);
                return;
            } else {
                if (i == yj8Var.u0) {
                    lnbVar.f(sc6.M0(2131746883, null), yj8Var.M, false);
                    lnbVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                hnb hnbVar = (hnb) view;
                hnbVar.g(-1, pqb.q6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = pqb.N6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                nrb.x(hnbVar, drawable, i3, null, mode);
                nrb.x(hnbVar, drawable2, pqb.k7, null, mode);
                hnbVar.p(sc6.M0(z ? 2131743713 : 2131754464, null), new in2(drawable, drawable2), false);
                return;
            }
            return;
        }
        xnb xnbVar = (xnb) view;
        xnbVar.setFixedSize(0);
        nrb.Z(xnbVar, context, R.drawable.greydivider_bottom, pqb.b7);
        if (i == yj8Var.l0) {
            xnbVar.setText(sc6.M0(2131754465, null));
            return;
        }
        if (i == yj8Var.x0) {
            xnbVar.setFixedSize(12);
            xnbVar.setText(null);
            return;
        }
        int i4 = yj8Var.n - yj8Var.E;
        if (i4 <= 0) {
            xnbVar.setText(sc6.M0(z ? 2131743753 : 2131754462, null));
        } else if (z) {
            xnbVar.setText(sc6.H(',', "TodoNewTaskInfo", i4));
        } else {
            xnbVar.setText(sc6.a0("AddAnOptionInfo", null, 2131754463, sc6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        yj8 yj8Var = this.d;
        boolean z = yj8Var.d0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new efa(context, (ck9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        tj8 tj8Var = new tj8(this, context, z ? 1 : 0);
                        tj8Var.e();
                        nrb.h(pqb.d6, null, tj8Var);
                        tj8Var.c(new qy(this, tj8Var, b2));
                        view = tj8Var;
                    } else if (i == 6) {
                        View lnbVar = new lnb(context);
                        nrb.h(pqb.d6, null, lnbVar);
                        view = lnbVar;
                    } else if (i != 7) {
                        vj8 vj8Var = new vj8(this, context, z ? 1 : 0, new ls7(yj8Var, (byte) 20));
                        nrb.h(pqb.d6, null, vj8Var);
                        vj8Var.c(new qy(this, vj8Var, (byte) 9));
                        vj8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = vj8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, vj8Var, b));
                        textView.setOnKeyListener(new w6(vj8Var, (byte) 5));
                        view = vj8Var;
                    } else {
                        uj8 uj8Var = new uj8(this, context, z ? 1 : 0);
                        uj8Var.e();
                        nrb.h(pqb.d6, null, uj8Var);
                        uj8Var.c(new qy(this, uj8Var, (byte) 8));
                        view = uj8Var;
                    }
                } else {
                    View hnbVar = new hnb(context);
                    nrb.h(pqb.d6, null, hnbVar);
                    view = hnbVar;
                }
            } else {
                view = new xnb(context);
            }
        } else {
            View kg5Var = new kg5(this.c, pqb.L6, 21, 15, false, null);
            nrb.h(pqb.d6, null, kg5Var);
            view = kg5Var;
        }
        return uv6.h(view, view, -1, -2);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        yj8 yj8Var = this.d;
        boolean z = yj8Var.e0;
        int i = na9Var.f;
        View view = na9Var.a;
        if (i == 4) {
            bk8 bk8Var = (bk8) view;
            bk8Var.setTag(1);
            py pyVar = bk8Var.d;
            CharSequence charSequence = yj8Var.F;
            bk8Var.o(charSequence != null ? charSequence : "", sc6.M0(z ? 2131743698 : 2131746167, null), false);
            bk8Var.setTag(null);
            bk8Var.setEnabled(!yj8Var.J);
            pyVar.setEnabled(!yj8Var.J);
            nrb.Y(pyVar, nrb.K(yj8Var.J ? 0.6f : 1.0f, pqb.G6), yj8Var.getResourceProvider());
            yj8Var.r0(na9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                bk8 bk8Var2 = (bk8) view;
                bk8Var2.setTag(1);
                CharSequence charSequence2 = yj8Var.G;
                bk8Var2.o(charSequence2 != null ? charSequence2 : "", sc6.M0(2131754467, null), false);
                bk8Var2.setTag(null);
                yj8Var.r0(na9Var.b(), view);
                return;
            }
            return;
        }
        int b = na9Var.b();
        bk8 bk8Var3 = (bk8) view;
        bk8Var3.setTag(1);
        py pyVar2 = bk8Var3.d;
        int i2 = b - yj8Var.o0;
        boolean z2 = !yj8Var.J || i2 >= yj8Var.y;
        pyVar2.setEnabled(z2);
        nrb.Y(pyVar2, nrb.K(z2 ? 1.0f : 0.6f, pqb.G6), yj8Var.getResourceProvider());
        bk8Var3.o(yj8Var.w[i2], sc6.M0(z ? 2131743700 : 2131747493, null), true);
        bk8Var3.setTag(null);
        ImageView imageView = bk8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = bk8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!yj8Var.g0 && yj8Var.h0 == b) {
            EditTextBoldCursor textView = bk8Var3.getTextView();
            textView.requestFocus();
            gl.F3(textView);
            yj8Var.g0 = false;
            yj8Var.h0 = -1;
        }
        yj8Var.r0(b, view);
    }

    @Override // r99
    public final void z(na9 na9Var) {
        int i = na9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((bk8) na9Var.a).getTextView();
            if (textView.isFocused()) {
                yj8 yj8Var = this.d;
                if (yj8Var.d0) {
                    qhb qhbVar = yj8Var.R;
                    if (qhbVar != null) {
                        qhbVar.f();
                    }
                    yj8Var.k0(true);
                }
                yj8Var.c0 = null;
                textView.clearFocus();
                gl.u1(textView);
            }
        }
    }
}
