// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class vhb extends na {
    public final Context d;
    public final ewb e;
    public final thb f;
    public ye9 h;
    public final /* synthetic */ zhb n;

    public vhb(zhb zhbVar, Context context, ewb ewbVar, thb thbVar, nd8 nd8Var) {
        this.n = zhbVar;
        this.d = context;
        this.e = ewbVar;
        this.f = thbVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // df9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // df9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((phb) arrayList.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        zhb zhbVar = this.n;
        eib eibVar = zhbVar.a0;
        ArrayList arrayList = zhbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        phb phbVar = (phb) arrayList.get(i);
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = true;
        int i5 = i + 1;
        phb phbVar2 = i5 < arrayList.size() ? (phb) arrayList.get(i5) : null;
        boolean z2 = phbVar2 != null && ((i3 = phbVar2.a) == i4 || (i3 == 9 && phbVar2.q == 1));
        if (i4 == 3) {
            dib dibVar = (dib) view;
            boolean z3 = phbVar.n;
            dibVar.d(z3, !z3);
            byte b = phbVar.i;
            float f = 1.0f;
            if (b > 0) {
                dibVar.e(b, phbVar.j, phbVar.g);
                dibVar.b(false, 1.0f);
            } else {
                TLRPC.User user = phbVar.g;
                if (user != null) {
                    dibVar.setUser(user);
                    if (phbVar.l && !phbVar.k) {
                        f = 0.5f;
                    }
                    dibVar.b(false, f);
                } else {
                    TLRPC.Chat chat = phbVar.h;
                    if (chat != null) {
                        int i6 = eib.T1;
                        dibVar.a(eibVar.E0(chat), chat);
                    }
                }
            }
            if (!phbVar.k && !phbVar.l) {
                z = false;
            }
            dibVar.c(z, false);
            dibVar.setDivider(z2);
            dibVar.setRedCheckbox(phbVar.m);
            dibVar.w = eibVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new lf9(-1, am.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (phbVar.o > 0) {
                    ye9 ye9Var = this.h;
                    i2 = Math.max(((ye9Var == null || ye9Var.getMeasuredHeight() <= 0) ? am.q.y : this.h.getMeasuredHeight() + zhbVar.U) - phbVar.o, am.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = phbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (am.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new lf9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new lf9(-1, Math.min(am.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                ohb ohbVar = (ohb) view;
                CharSequence charSequence = phbVar.e;
                CharSequence charSequence2 = phbVar.f;
                ohbVar.a.setText(charSequence);
                ohbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                ohb ohbVar2 = (ohb) view;
                ohbVar2.a.setText(phbVar.e);
                ohbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((gbb) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                rtb rtbVar = (rtb) view;
                if (phbVar.e == null) {
                    rtbVar.setFixedSize(12);
                    rtbVar.setText(null);
                    return;
                } else {
                    rtbVar.setFixedSize(0);
                    rtbVar.setText(phbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = phbVar.c;
                if (b2 == 0) {
                    ((btb) view).l(phbVar.e, eibVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((btb) view).l(phbVar.e, eibVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((btb) view).l(phbVar.e, eibVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = phbVar.d;
                if (bitmapDrawable != null) {
                    ((btb) view).v(phbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((btb) view).q(phbVar.e, phbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((yk5) view).setText(phbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = eib.T1;
                int f2 = (int) li7.s1(eibVar.a).n4.R1.f();
                int[] a = gva.a(new int[]{0, 1, 10, 50, 100, ru7.d3, ru7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(eibVar.x1, f2, 0);
                sma smaVar = new sma((byte) 18);
                fva fvaVar = new fva();
                fvaVar.c = a;
                fvaVar.d = (byte) 20;
                fvaVar.e = smaVar;
                ((gva) view).d(j, fvaVar, new ox9(this, (byte) 17));
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View btbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new yhb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            ewb ewbVar = this.e;
            if (i == 3) {
                view = new dib(context, ewbVar);
            } else if (i == 4) {
                view = new ohb(ewbVar, context, true);
            } else if (i == 11) {
                view = new ohb(ewbVar, context, false);
            } else if (i == 8) {
                View yk5Var = new yk5(context, ewbVar);
                hxb.h(jwb.h5, ewbVar, yk5Var);
                view = yk5Var;
            } else if (i == 5) {
                gbb gbbVar = new gbb(context, null, 1, ewbVar);
                gbbVar.d.setText(jh6.M0(2131747829, null));
                gbbVar.e.setText(jh6.M0(2131745463, null));
                gbbVar.a.setTranslationY(am.M(24.0f));
                view = gbbVar;
            } else if (i == 6) {
                View rtbVar = new rtb(context, ewbVar);
                rtbVar.setBackgroundColor(-15921907);
                view = rtbVar;
            } else {
                if (i == 7) {
                    btbVar = new btb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    btbVar = new btb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new gva(context, ewbVar) : new n82(context, (byte) 26);
                }
                view = btbVar;
            }
        }
        return new ie9(view);
    }
}
