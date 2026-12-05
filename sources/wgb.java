// default package

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class wgb extends la {
    public final Context d;
    public final hvb e;
    public final ugb f;
    public td9 h;
    public final /* synthetic */ ahb n;

    public wgb(ahb ahbVar, Context context, hvb hvbVar, ugb ugbVar, kc8 kc8Var) {
        this.n = ahbVar;
        this.d = context;
        this.e = hvbVar;
        this.f = ugbVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return (i == 3 && this.n.a0.v1) || i == 7 || i == 9 || i == 10;
    }

    @Override // yd9
    public final int b() {
        ArrayList arrayList = this.n.M;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // yd9
    public final int d(int i) {
        ArrayList arrayList = this.n.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return -1;
        }
        return ((qgb) arrayList.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        ahb ahbVar = this.n;
        fhb fhbVar = ahbVar.a0;
        ArrayList arrayList = ahbVar.M;
        if (arrayList == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        qgb qgbVar = (qgb) arrayList.get(i);
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        boolean z = true;
        int i5 = i + 1;
        qgb qgbVar2 = i5 < arrayList.size() ? (qgb) arrayList.get(i5) : null;
        boolean z2 = qgbVar2 != null && ((i3 = qgbVar2.a) == i4 || (i3 == 9 && qgbVar2.q == 1));
        if (i4 == 3) {
            ehb ehbVar = (ehb) view;
            boolean z3 = qgbVar.n;
            ehbVar.d(z3, !z3);
            byte b = qgbVar.i;
            float f = 1.0f;
            if (b > 0) {
                ehbVar.e(b, qgbVar.j, qgbVar.g);
                ehbVar.b(false, 1.0f);
            } else {
                TLRPC.User user = qgbVar.g;
                if (user != null) {
                    ehbVar.setUser(user);
                    if (qgbVar.l && !qgbVar.k) {
                        f = 0.5f;
                    }
                    ehbVar.b(false, f);
                } else {
                    TLRPC.Chat chat = qgbVar.h;
                    if (chat != null) {
                        int i6 = fhb.T1;
                        ehbVar.a(fhbVar.E0(chat), chat);
                    }
                }
            }
            if (!qgbVar.k && !qgbVar.l) {
                z = false;
            }
            ehbVar.c(z, false);
            ehbVar.setDivider(z2);
            ehbVar.setRedCheckbox(qgbVar.m);
            ehbVar.w = fhbVar.v1;
            return;
        }
        if (i4 != 2) {
            if (i4 == 0) {
                view.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                return;
            }
            if (i4 == -1) {
                if (qgbVar.o > 0) {
                    td9 td9Var = this.h;
                    i2 = Math.max(((td9Var == null || td9Var.getMeasuredHeight() <= 0) ? pl.q.y : this.h.getMeasuredHeight() + ahbVar.U) - qgbVar.o, pl.M(120.0f));
                    view.setTag(33);
                } else {
                    i2 = qgbVar.p;
                    if (i2 >= 0) {
                        view.setTag(null);
                    } else {
                        i2 = (int) (pl.q.y * 0.3f);
                        view.setTag(33);
                    }
                }
                view.setLayoutParams(new ge9(-1, i2));
                return;
            }
            if (i4 == 1) {
                view.setLayoutParams(new ge9(-1, Math.min(pl.M(150.0f), this.f.L)));
                return;
            }
            if (i4 == 4) {
                pgb pgbVar = (pgb) view;
                CharSequence charSequence = qgbVar.e;
                CharSequence charSequence2 = qgbVar.f;
                pgbVar.a.setText(charSequence);
                pgbVar.b.setText(charSequence2);
                return;
            }
            if (i4 == 11) {
                pgb pgbVar2 = (pgb) view;
                pgbVar2.a.setText(qgbVar.e);
                pgbVar2.b.setText((CharSequence) null);
                return;
            }
            if (i4 == 5) {
                try {
                    ((gab) view).b.getImageReceiver().w0(false);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (i4 == 6) {
                tsb tsbVar = (tsb) view;
                if (qgbVar.e == null) {
                    tsbVar.setFixedSize(12);
                    tsbVar.setText(null);
                    return;
                } else {
                    tsbVar.setFixedSize(0);
                    tsbVar.setText(qgbVar.e);
                    return;
                }
            }
            if (i4 == 7) {
                byte b2 = qgbVar.c;
                if (b2 == 0) {
                    ((dsb) view).l(qgbVar.e, fhbVar.s1, z2);
                    return;
                } else if (b2 == 1) {
                    ((dsb) view).l(qgbVar.e, fhbVar.t1, z2);
                    return;
                } else {
                    if (b2 == 2) {
                        ((dsb) view).l(qgbVar.e, fhbVar.r1, z2);
                        return;
                    }
                    return;
                }
            }
            if (i4 == 9) {
                BitmapDrawable bitmapDrawable = qgbVar.d;
                if (bitmapDrawable != null) {
                    ((dsb) view).v(qgbVar.e, bitmapDrawable, z2);
                    return;
                } else {
                    ((dsb) view).q(qgbVar.e, qgbVar.f, false, z2);
                    return;
                }
            }
            if (i4 == 8) {
                ((pj5) view).setText(qgbVar.e);
                return;
            }
            if (i4 == 10) {
                int i7 = fhb.T1;
                int f2 = (int) kh7.s1(fhbVar.a).n4.S1.f();
                int[] a = gua.a(new int[]{0, 1, 10, 50, 100, rt7.d3, rt7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, f2);
                int j = Utilities.j(fhbVar.x1, f2, 0);
                rla rlaVar = new rla((byte) 18);
                fua fuaVar = new fua();
                fuaVar.c = a;
                fuaVar.d = (byte) 20;
                fuaVar.e = rlaVar;
                ((gua) view).d(j, fuaVar, new pw9(this, (byte) 16));
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View dsbVar;
        View view;
        Context context = this.d;
        if (i == -1) {
            view = new zgb(context);
        } else if (i == 0) {
            View view2 = new View(context);
            view2.setTag(35);
            view = view2;
        } else if (i == 1) {
            View view3 = new View(context);
            view3.setTag(34);
            view = view3;
        } else {
            hvb hvbVar = this.e;
            if (i == 3) {
                view = new ehb(context, hvbVar);
            } else if (i == 4) {
                view = new pgb(hvbVar, context, true);
            } else if (i == 11) {
                view = new pgb(hvbVar, context, false);
            } else if (i == 8) {
                View pj5Var = new pj5(context, hvbVar);
                jwb.h(lvb.h5, hvbVar, pj5Var);
                view = pj5Var;
            } else if (i == 5) {
                gab gabVar = new gab(context, null, 1, hvbVar);
                gabVar.d.setText(ag6.M0(2131747845, null));
                gabVar.e.setText(ag6.M0(2131745479, null));
                gabVar.a.setTranslationY(pl.M(24.0f));
                view = gabVar;
            } else if (i == 6) {
                View tsbVar = new tsb(context, hvbVar);
                tsbVar.setBackgroundColor(-15921907);
                view = tsbVar;
            } else {
                if (i == 7) {
                    dsbVar = new dsb(23, this.e, this.d, true, true);
                } else if (i == 9) {
                    dsbVar = new dsb(23, this.e, this.d, true, false);
                } else {
                    view = i == 10 ? new gua(context, hvbVar) : new h82(context, (byte) 26);
                }
                view = dsbVar;
            }
        }
        return new dd9(view);
    }
}
