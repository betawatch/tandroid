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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class wo6 extends ki0 {
    public int H;
    public xla I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public ug7 R;
    public TLRPC.TL_channelLocation S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final f6c W;
    public boolean X;
    public TLRPC.TL_messageMediaVenue Y;
    public TLRPC.TL_messageMediaVenue Z;
    public boolean a0;
    public final boolean b0;
    public oo6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public wo6(Context context, int i, long j, boolean z, f6c f6cVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = ztc.w0;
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
        this.W = f6cVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i == 6) {
            if (jp6.f(this.x).h(this.P) == null && this.J == null) {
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
            jp6.d(location, this.e ? 1 : 0, this);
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
                jp6.d(location, this.d ? 2 : 0, this);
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
        jp6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.O;
        if (b == 4) {
            if (this.M == null) {
                return null;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
            tL_messageMediaVenue.address = this.M;
            TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
            tL_messageMediaVenue.geo = tL_geoPoint;
            Location location = this.K;
            if (location != null) {
                tL_geoPoint.lat = location.getLatitude();
                tL_messageMediaVenue.geo._long = this.K.getLongitude();
                return tL_messageMediaVenue;
            }
            Location location2 = this.J;
            if (location2 != null) {
                tL_geoPoint.lat = location2.getLatitude();
                tL_messageMediaVenue.geo._long = this.J.getLongitude();
            }
            return tL_messageMediaVenue;
        }
        ug7 ug7Var = this.R;
        if (ug7Var != null) {
            if (i == 1) {
                return ug7Var;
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
        ip6 h = jp6.f(this.x).h(this.P);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.T.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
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
        this.Y = tL_messageMediaVenue;
        this.Z = tL_messageMediaVenue2;
        if (z != (tL_messageMediaVenue2 == null)) {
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
        long e = ztc.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((qo6) this.T.get(i)).a == e || ((qo6) this.T.get(i)).b.out) {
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
            on9 on9Var = (on9) frameLayout.getLayoutParams();
            if (on9Var == null) {
                on9Var = new on9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) on9Var).height = this.H;
            }
            this.g0.setLayoutParams(on9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(xla xlaVar) {
        String str;
        if (xlaVar != null) {
            byte b = this.O;
            if (b == 8) {
                xlaVar.b(on6.M0(2131745109, null), !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? this.M : this.U ? on6.M0(2131748461, null) : on6.M0(2131743399, null));
                xlaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    xlaVar.b(on6.M0(2131745209, null), on6.a0(null, null, 2131754688, on6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    xlaVar.setHasLocation(true);
                    return;
                } else {
                    xlaVar.b(on6.M0(2131745209, null), this.e0 ? "" : on6.M0(2131748461, null));
                    xlaVar.setHasLocation(!this.e0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (TextUtils.isEmpty(this.M)) {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = on6.M0(2131748461, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = on6.M0(2131748461, null);
                    }
                }
            } else {
                str = this.M;
            }
            if (this.a0) {
                xlaVar.b(on6.M0(2131753922, null), str);
            } else if (b == 4) {
                xlaVar.b(on6.M0(2131752170, null), str);
            } else {
                xlaVar.b(on6.M0(2131745188, null), str);
            }
            xlaVar.setHasLocation(true);
        }
    }

    @Override // gn9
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
                ip6 h = jp6.f(this.x).h(this.P);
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

    @Override // gn9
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
            ip6 h = (b == 2 || b == 1) ? jp6.f(this.x).h(this.P) : null;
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

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            on9 on9Var = (on9) view.getLayoutParams();
            if (on9Var == null) {
                on9Var = new on9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) on9Var).height = this.H;
            }
            view.setLayoutParams(on9Var);
            return;
        }
        if (i2 == 1) {
            xla xlaVar = (xla) view;
            xla xlaVar2 = this.I;
            if (xlaVar2 == null || !xlaVar2.isAttachedToWindow()) {
                this.I = xlaVar;
            }
            R(xlaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((qq5) view).setText(on6.M0(2131748519, null));
            return;
        }
        if (i2 == 6) {
            xla xlaVar3 = (xla) view;
            xlaVar3.setHasLocation(this.J != null);
            int i4 = i + 1;
            xlaVar3.y = i4 < b() && d(i4) == 7;
            xlaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((xla) view).setHasLocation(this.J != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                zo6 zo6Var = (zo6) view;
                if (this.f0) {
                    zo6Var.a(null, 2, i == 1 && this.Z != null, false);
                    return;
                } else if (i == 1) {
                    zo6Var.a(this.Y, 2, this.Z != null, this.X);
                    return;
                } else {
                    zo6Var.a(this.Z, 2, false, this.X);
                    return;
                }
            }
            return;
        }
        g1b g1bVar = (g1b) view;
        if (this.O == 6) {
            g1bVar.b(this.R, this.J, this.e0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.S;
        long j = this.P;
        if (tL_channelLocation != null) {
            TextView textView = g1bVar.f;
            Location location = g1bVar.y;
            xf0 xf0Var = g1bVar.c;
            g1bVar.I = ztc.w0;
            String str = tL_channelLocation.address;
            g1bVar.n = null;
            boolean D = gl3.D(j);
            int i5 = g1bVar.I;
            String str2 = "";
            if (D) {
                TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(j));
                if (X1 != null) {
                    g1bVar.n = new ld0(0, X1);
                    str2 = muc.r(X1);
                    xf0Var.g(X1, g1bVar.n);
                }
            } else {
                TLRPC.Chat M0 = ep7.s1(i5).M0(Long.valueOf(-j));
                if (M0 != null) {
                    ld0 ld0Var = new ld0(M0);
                    g1bVar.n = ld0Var;
                    str2 = M0.title;
                    xf0Var.g(M0, ld0Var);
                }
            }
            g1bVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            g1bVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        ug7 ug7Var = this.R;
        if (ug7Var != null) {
            if (i == 1) {
                g1bVar.b(ug7Var, this.J, this.e0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        ip6 h = jp6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.T.size()) {
            return;
        }
        qo6 qo6Var = (qo6) this.T.get(i6);
        Location location2 = this.J;
        xf0 xf0Var2 = g1bVar.c;
        t3b t3bVar = g1bVar.d;
        Location location3 = g1bVar.y;
        g1bVar.x = qo6Var;
        boolean D2 = gl3.D(qo6Var.a);
        int i7 = g1bVar.I;
        if (D2) {
            TLRPC.User X12 = ep7.s1(i7).X1(Long.valueOf(qo6Var.a));
            if (X12 != null) {
                g1bVar.n.q(X12);
                t3bVar.l(gz2.m(0, X12.first_name, X12.last_name), false);
                xf0Var2.g(X12, g1bVar.n);
            }
        } else {
            TLRPC.Chat M02 = ep7.s1(i7).M0(Long.valueOf(-qo6Var.a));
            if (M02 != null) {
                g1bVar.n.p(M02);
                t3bVar.l(M02.title, false);
                xf0Var2.g(M02, g1bVar.n);
            }
        }
        ev5 a = qo6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = qo6Var.b.edit_date;
        String D3 = on6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = g1bVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + on6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            f6c f6cVar = this.W;
            if (i == 1) {
                view = new xla(f6cVar, context, false, false);
            } else if (i != 2) {
                long j = this.P;
                switch (i) {
                    case 6:
                        xla xlaVar = new xla(f6cVar, context, true, false);
                        xlaVar.setDialogId(j);
                        view = xlaVar;
                        break;
                    case 7:
                        xla xlaVar2 = new xla(f6cVar, context, true, true);
                        xlaVar2.setDialogId(j);
                        view = xlaVar2;
                        break;
                    case 8:
                        byte b = this.O;
                        view2 = new g1b((b == 4 || b == 5 || b == 3) ? 16 : 54, f6cVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        kp6 kp6Var = new kp6(context, f6cVar);
                        kp6Var.setOnButtonClick(new ck5(this, (byte) 24));
                        view2 = kp6Var;
                        view = view2;
                        break;
                    case 10:
                        View auaVar = new aua(context, (le9) null);
                        new pq2(new ColorDrawable(j6c.u0(j6c.U6, f6cVar)), j6c.W0(context, R.drawable.greydivider_bottom, j6c.V6)).x = true;
                        view = auaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        zo6 zo6Var = new zo6(context, f6cVar);
                        zo6Var.setAllowTextAnimation(true);
                        view = zo6Var;
                        break;
                    case 13:
                        view = this.c0;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new qq5(context, f6cVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new on9(-1, this.H));
            view = frameLayout;
        }
        return new lm9(view);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        if (co9Var.f == 1) {
            this.I = (xla) co9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
