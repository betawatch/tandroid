// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class wg6 extends ii0 {
    public int H;
    public u8a I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public z77 R;
    public ypb S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final wue W;
    public boolean X;
    public mgc Y;
    public mgc Z;
    public boolean a0;
    public final boolean b0;
    public og6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public wg6(Context context, int i, long j, boolean z, wue wueVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = zhf.w0;
        this.Q = -1;
        this.T = new ArrayList();
        this.X = true;
        this.e0 = false;
        this.f0 = false;
        this.b0 = z3;
        this.y = context;
        this.O = i;
        this.P = j;
        this.V = z;
        this.W = wueVar;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i == 6) {
            if (ih6.f(this.x).h(this.P) == null && this.J == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.K;
        byte b = this.O;
        if (b == 8) {
            if (location == null && (location = this.J) == null) {
                return;
            }
            this.U = true;
            Q();
            ih6.d(location, this.e ? 1 : 0, this);
            return;
        }
        if (b != 4) {
            if (location != null) {
                Location location2 = this.N;
                if (location2 == null || location2.distanceTo(location) > 20.0f) {
                    this.M = null;
                }
                this.U = true;
                Q();
                ih6.d(location, this.d ? 2 : 0, this);
                return;
            }
            return;
        }
        if (location == null && (location = this.J) == null) {
            return;
        }
        Location location3 = this.N;
        if (location3 == null || location3.distanceTo(location) > 100.0f) {
            this.M = null;
        }
        this.U = true;
        Q();
        ih6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.O;
        if (b == 4) {
            if (this.M == null) {
                return null;
            }
            mgc mgcVar = new mgc();
            mgcVar.address = this.M;
            nyb nybVar = new nyb();
            mgcVar.geo = nybVar;
            Location location = this.K;
            if (location != null) {
                nybVar.lat = location.getLatitude();
                mgcVar.geo._long = this.K.getLongitude();
                return mgcVar;
            }
            Location location2 = this.J;
            if (location2 != null) {
                nybVar.lat = location2.getLatitude();
                mgcVar.geo._long = this.J.getLongitude();
            }
            return mgcVar;
        }
        z77 z77Var = this.R;
        if (z77Var != null) {
            if (i == 1) {
                return z77Var;
            }
            if (i <= 4 || i >= this.T.size() + 5) {
                return null;
            }
            return this.T.get(i - 5);
        }
        int i2 = 2;
        if (b != 2) {
            return null;
        }
        hh6 h = ih6.f(this.x).h(this.P);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.T.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, mgc mgcVar, mgc mgcVar2, Location location) {
        this.U = false;
        this.N = location;
        byte b = this.O;
        if (b == 8) {
            this.M = str2;
        } else {
            this.M = str;
        }
        if (b == 7 && this.f0) {
            this.Y = null;
            this.Z = null;
        }
        boolean z = this.Z != null;
        if (b != 7) {
            Q();
            return;
        }
        this.Y = mgcVar;
        this.Z = mgcVar2;
        if (z != (mgcVar2 == null)) {
            m(1, 2);
            return;
        }
        g(1);
        if (this.Z == null) {
            s(2);
        } else {
            i(2);
        }
    }

    public final void L(Location location) {
        this.K = location;
        H();
        Q();
    }

    public final void M(Location location) {
        int i;
        boolean z = this.J == null;
        this.J = location;
        if (this.K == null) {
            H();
        }
        if (z && (i = this.Q) > 0) {
            g(i);
        }
        if (this.R != null) {
            h(1, new Object());
            if (this.T.isEmpty()) {
                return;
            }
            n(2, this.T.size(), new Object());
            return;
        }
        if (this.O != 2) {
            Q();
        } else {
            if (this.T.isEmpty()) {
                return;
            }
            n(2, this.T.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.T = new ArrayList(arrayList);
        long e = zhf.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((qg6) this.T.get(i)).a == e || ((qg6) this.T.get(i)).b.out) {
                this.T.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.e0 == z && this.f0 == z2) {
            return;
        }
        this.e0 = z;
        this.f0 = z2;
        if (z2) {
            this.Y = null;
            this.Z = null;
        }
        f();
    }

    public final void P(int i) {
        this.H = i;
        FrameLayout frameLayout = this.g0;
        if (frameLayout != null) {
            dc9 dc9Var = (dc9) frameLayout.getLayoutParams();
            if (dc9Var == null) {
                dc9Var = new dc9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) dc9Var).height = this.H;
            }
            this.g0.setLayoutParams(dc9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(u8a u8aVar) {
        String str;
        if (u8aVar != null) {
            byte b = this.O;
            if (b == 8) {
                u8aVar.b(rf6.M0(2131745034, null), !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? this.M : this.U ? rf6.M0(2131748415, null) : rf6.M0(2131743290, null));
                u8aVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    u8aVar.b(rf6.M0(2131745134, null), rf6.a0(null, null, 2131754688, rf6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    u8aVar.setHasLocation(true);
                    return;
                } else {
                    u8aVar.b(rf6.M0(2131745134, null), this.e0 ? "" : rf6.M0(2131748415, null));
                    u8aVar.setHasLocation(!this.e0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (TextUtils.isEmpty(this.M)) {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = rf6.M0(2131748415, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = rf6.M0(2131748415, null);
                    }
                }
            } else {
                str = this.M;
            }
            if (this.a0) {
                u8aVar.b(rf6.M0(2131753890, null), str);
            } else if (b == 4) {
                u8aVar.b(rf6.M0(2131752135, null), str);
            } else {
                u8aVar.b(rf6.M0(2131745113, null), str);
            }
            u8aVar.setHasLocation(true);
        }
    }

    @Override // vb9
    public final int b() {
        byte b = this.O;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.V;
            if (b == 7) {
                r2 = (this.Z != null ? 1 : 0) + 2 + (z ? 1 : 0);
            } else if (this.R != null) {
                if (!this.T.isEmpty()) {
                    r5 = this.T.size() + 3;
                } else if (!this.b0) {
                    r5 = 1;
                }
                r2 = 2 + r5;
            } else if (b == 2) {
                hh6 h = ih6.f(this.x).h(this.P);
                int size = this.T.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    r5 = 1;
                }
                r2 = size + r5;
            } else {
                r2 = (b == 1 ? 3 : 2) + (z ? 1 : 0);
            }
        }
        return (this.c0 == null || !this.d0) ? r2 : r2 + 1;
    }

    @Override // vb9
    public final int d(int i) {
        if (i == b() - 1 && this.c0 != null && this.d0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.O;
        if (b == 6) {
            return 8;
        }
        if (this.V && i == b() - 1) {
            return 11;
        }
        if (b == 5) {
            return 8;
        }
        if (b != 4) {
            hh6 h = (b == 2 || b == 1) ? ih6.f(this.x).h(this.P) : null;
            if (this.R != null) {
                if (this.T.isEmpty()) {
                    return i == 2 ? 9 : 8;
                }
                if (i == 2) {
                    return 10;
                }
                if (i == 3) {
                    return 2;
                }
                if (i != 4) {
                    return 8;
                }
                this.Q = i;
                return 6;
            }
            if (b == 2) {
                if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                    if (i != 1) {
                        return 8;
                    }
                    if (h == null || h.d != Integer.MAX_VALUE) {
                        this.Q = i;
                        return 6;
                    }
                }
                return 7;
            }
            if (b == 1 && i == 2) {
                if (h != null) {
                    this.Q = -1;
                    return 7;
                }
                this.Q = i;
                return 6;
            }
            if (b == 7) {
                return 12;
            }
        }
        return 1;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            dc9 dc9Var = (dc9) view.getLayoutParams();
            if (dc9Var == null) {
                dc9Var = new dc9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) dc9Var).height = this.H;
            }
            view.setLayoutParams(dc9Var);
            return;
        }
        if (i2 == 1) {
            u8a u8aVar = (u8a) view;
            u8a u8aVar2 = this.I;
            if (u8aVar2 == null || !u8aVar2.isAttachedToWindow()) {
                this.I = u8aVar;
            }
            R(u8aVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((xi5) view).setText(rf6.M0(2131748473, null));
            return;
        }
        if (i2 == 6) {
            u8a u8aVar3 = (u8a) view;
            u8aVar3.setHasLocation(this.J != null);
            int i4 = i + 1;
            u8aVar3.y = i4 < b() && d(i4) == 7;
            u8aVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((u8a) view).setHasLocation(this.J != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                yg6 yg6Var = (yg6) view;
                if (this.f0) {
                    yg6Var.a(null, 2, i == 1 && this.Z != null, false);
                    return;
                } else if (i == 1) {
                    yg6Var.a(this.Y, 2, this.Z != null, this.X);
                    return;
                } else {
                    yg6Var.a(this.Z, 2, false, this.X);
                    return;
                }
            }
            return;
        }
        nma nmaVar = (nma) view;
        if (this.O == 6) {
            nmaVar.b(this.R, this.J, this.e0);
            return;
        }
        ypb ypbVar = this.S;
        long j = this.P;
        if (ypbVar != null) {
            TextView textView = nmaVar.f;
            Location location = nmaVar.y;
            wf0 wf0Var = nmaVar.c;
            nmaVar.I = zhf.w0;
            String str = ypbVar.address;
            nmaVar.n = null;
            boolean D = nth.D(j);
            int i5 = nmaVar.I;
            String str2 = "";
            if (D) {
                s8d b2 = gg7.w1(i5).b2(Long.valueOf(j));
                if (b2 != null) {
                    nmaVar.n = new nd0(0, b2);
                    str2 = iif.r(b2);
                    wf0Var.g(b2, nmaVar.n);
                }
            } else {
                iqb O0 = gg7.w1(i5).O0(Long.valueOf(-j));
                if (O0 != null) {
                    nd0 nd0Var = new nd0(O0);
                    nmaVar.n = nd0Var;
                    str2 = O0.title;
                    wf0Var.g(O0, nd0Var);
                }
            }
            nmaVar.d.l(str2, false);
            location.setLatitude(ypbVar.geo_point.lat);
            location.setLongitude(ypbVar.geo_point._long);
            nmaVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        z77 z77Var = this.R;
        if (z77Var != null) {
            if (i == 1) {
                nmaVar.b(z77Var, this.J, this.e0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        hh6 h = ih6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.T.size()) {
            return;
        }
        qg6 qg6Var = (qg6) this.T.get(i6);
        Location location2 = this.J;
        wf0 wf0Var2 = nmaVar.c;
        kpa kpaVar = nmaVar.d;
        Location location3 = nmaVar.y;
        nmaVar.x = qg6Var;
        boolean D2 = nth.D(qg6Var.a);
        int i7 = nmaVar.I;
        if (D2) {
            s8d b22 = gg7.w1(i7).b2(Long.valueOf(qg6Var.a));
            if (b22 != null) {
                nmaVar.n.p(b22);
                kpaVar.l(uv2.m(0, b22.first_name, b22.last_name), false);
                wf0Var2.g(b22, nmaVar.n);
            }
        } else {
            iqb O02 = gg7.w1(i7).O0(Long.valueOf(-qg6Var.a));
            if (O02 != null) {
                nmaVar.n.o(O02);
                kpaVar.l(O02.title, false);
                wf0Var2.g(O02, nmaVar.n);
            }
        }
        jn5 a = qg6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = qg6Var.b.edit_date;
        String D3 = rf6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = nmaVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + rf6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            wue wueVar = this.W;
            if (i == 1) {
                view = new u8a(wueVar, context, false, false);
            } else if (i != 2) {
                long j = this.P;
                switch (i) {
                    case 6:
                        u8a u8aVar = new u8a(wueVar, context, true, false);
                        u8aVar.setDialogId(j);
                        view = u8aVar;
                        break;
                    case 7:
                        u8a u8aVar2 = new u8a(wueVar, context, true, true);
                        u8aVar2.setDialogId(j);
                        view = u8aVar2;
                        break;
                    case 8:
                        byte b = this.O;
                        view2 = new nma((b == 4 || b == 5 || b == 3) ? 16 : 54, wueVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        jh6 jh6Var = new jh6(context, wueVar);
                        jh6Var.setOnButtonClick(new c15(this, (byte) 26));
                        view2 = jh6Var;
                        view = view2;
                        break;
                    case 10:
                        View igaVar = new iga(context, (dd8) null);
                        new in2(new ColorDrawable(ave.u0(ave.U6, wueVar)), ave.Y0(context, R.drawable.greydivider_bottom, ave.V6)).x = true;
                        view = igaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        yg6 yg6Var = new yg6(context, wueVar);
                        yg6Var.setAllowTextAnimation(true);
                        view = yg6Var;
                        break;
                    case 13:
                        view = this.c0;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new xi5(context, wueVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new dc9(-1, this.H));
            view = frameLayout;
        }
        return new bb9(view);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        if (rc9Var.f == 1) {
            this.I = (u8a) rc9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
