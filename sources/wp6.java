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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class wp6 extends hj0 {
    public int H;
    public gma I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public hh7 R;
    public u0c S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final bqd W;
    public boolean X;
    public TLRPC.TL_messageMediaVenue Y;
    public TLRPC.TL_messageMediaVenue Z;
    public boolean a0;
    public final boolean b0;
    public op6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public wp6(Context context, int i, long j, boolean z, bqd bqdVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = aee.w0;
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
        this.W = bqdVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        if (i == 6) {
            if (jq6.f(this.x).h(this.P) == null && this.J == null) {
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
            jq6.d(location, this.e ? 1 : 0, this);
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
                jq6.d(location, this.d ? 2 : 0, this);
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
        jq6.d(location, 0, this);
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
        hh7 hh7Var = this.R;
        if (hh7Var != null) {
            if (i == 1) {
                return hh7Var;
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
        iq6 h = jq6.f(this.x).h(this.P);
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
        long e = aee.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((qp6) this.T.get(i)).a == e || ((qp6) this.T.get(i)).b.out) {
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
            co9 co9Var = (co9) frameLayout.getLayoutParams();
            if (co9Var == null) {
                co9Var = new co9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) co9Var).height = this.H;
            }
            this.g0.setLayoutParams(co9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(gma gmaVar) {
        String str;
        if (gmaVar != null) {
            byte b = this.O;
            if (b == 8) {
                gmaVar.b(oo6.M0(2131745067, null), !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? this.M : this.U ? oo6.M0(2131748418, null) : oo6.M0(2131743326, null));
                gmaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    gmaVar.b(oo6.M0(2131745167, null), oo6.a0(null, null, 2131754688, oo6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    gmaVar.setHasLocation(true);
                    return;
                } else {
                    gmaVar.b(oo6.M0(2131745167, null), this.e0 ? "" : oo6.M0(2131748418, null));
                    gmaVar.setHasLocation(!this.e0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (TextUtils.isEmpty(this.M)) {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = oo6.M0(2131748418, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = oo6.M0(2131748418, null);
                    }
                }
            } else {
                str = this.M;
            }
            if (this.a0) {
                gmaVar.b(oo6.M0(2131753890, null), str);
            } else if (b == 4) {
                gmaVar.b(oo6.M0(2131752135, null), str);
            } else {
                gmaVar.b(oo6.M0(2131745146, null), str);
            }
            gmaVar.setHasLocation(true);
        }
    }

    @Override // un9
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
                iq6 h = jq6.f(this.x).h(this.P);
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

    @Override // un9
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
            iq6 h = (b == 2 || b == 1) ? jq6.f(this.x).h(this.P) : null;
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            co9 co9Var = (co9) view.getLayoutParams();
            if (co9Var == null) {
                co9Var = new co9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) co9Var).height = this.H;
            }
            view.setLayoutParams(co9Var);
            return;
        }
        if (i2 == 1) {
            gma gmaVar = (gma) view;
            gma gmaVar2 = this.I;
            if (gmaVar2 == null || !gmaVar2.isAttachedToWindow()) {
                this.I = gmaVar;
            }
            R(gmaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((mr5) view).setText(oo6.M0(2131748476, null));
            return;
        }
        if (i2 == 6) {
            gma gmaVar3 = (gma) view;
            gmaVar3.setHasLocation(this.J != null);
            int i4 = i + 1;
            gmaVar3.y = i4 < b() && d(i4) == 7;
            gmaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((gma) view).setHasLocation(this.J != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                zp6 zp6Var = (zp6) view;
                if (this.f0) {
                    zp6Var.a(null, 2, i == 1 && this.Z != null, false);
                    return;
                } else if (i == 1) {
                    zp6Var.a(this.Y, 2, this.Z != null, this.X);
                    return;
                } else {
                    zp6Var.a(this.Z, 2, false, this.X);
                    return;
                }
            }
            return;
        }
        n1b n1bVar = (n1b) view;
        if (this.O == 6) {
            n1bVar.b(this.R, this.J, this.e0);
            return;
        }
        u0c u0cVar = this.S;
        long j = this.P;
        if (u0cVar != null) {
            TextView textView = n1bVar.f;
            Location location = n1bVar.y;
            vg0 vg0Var = n1bVar.c;
            n1bVar.I = aee.w0;
            String str = u0cVar.address;
            n1bVar.n = null;
            boolean D = cm3.D(j);
            int i5 = n1bVar.I;
            String str2 = "";
            if (D) {
                TLRPC.User b2 = wp7.w1(i5).b2(Long.valueOf(j));
                if (b2 != null) {
                    n1bVar.n = new je0(0, b2);
                    str2 = nee.r(b2);
                    vg0Var.g(b2, n1bVar.n);
                }
            } else {
                TLRPC.Chat O0 = wp7.w1(i5).O0(Long.valueOf(-j));
                if (O0 != null) {
                    je0 je0Var = new je0(O0);
                    n1bVar.n = je0Var;
                    str2 = O0.title;
                    vg0Var.g(O0, je0Var);
                }
            }
            n1bVar.d.l(str2, false);
            location.setLatitude(u0cVar.geo_point.lat);
            location.setLongitude(u0cVar.geo_point._long);
            n1bVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        hh7 hh7Var = this.R;
        if (hh7Var != null) {
            if (i == 1) {
                n1bVar.b(hh7Var, this.J, this.e0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        iq6 h = jq6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.T.size()) {
            return;
        }
        qp6 qp6Var = (qp6) this.T.get(i6);
        Location location2 = this.J;
        vg0 vg0Var2 = n1bVar.c;
        j4b j4bVar = n1bVar.d;
        Location location3 = n1bVar.y;
        n1bVar.x = qp6Var;
        boolean D2 = cm3.D(qp6Var.a);
        int i7 = n1bVar.I;
        if (D2) {
            TLRPC.User b22 = wp7.w1(i7).b2(Long.valueOf(qp6Var.a));
            if (b22 != null) {
                n1bVar.n.q(b22);
                j4bVar.l(a03.m(0, b22.first_name, b22.last_name), false);
                vg0Var2.g(b22, n1bVar.n);
            }
        } else {
            TLRPC.Chat O02 = wp7.w1(i7).O0(Long.valueOf(-qp6Var.a));
            if (O02 != null) {
                n1bVar.n.p(O02);
                j4bVar.l(O02.title, false);
                vg0Var2.g(O02, n1bVar.n);
            }
        }
        aw5 a = qp6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = qp6Var.b.edit_date;
        String D3 = oo6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = n1bVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + oo6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            bqd bqdVar = this.W;
            if (i == 1) {
                view = new gma(bqdVar, context, false, false);
            } else if (i != 2) {
                long j = this.P;
                switch (i) {
                    case 6:
                        gma gmaVar = new gma(bqdVar, context, true, false);
                        gmaVar.setDialogId(j);
                        view = gmaVar;
                        break;
                    case 7:
                        gma gmaVar2 = new gma(bqdVar, context, true, true);
                        gmaVar2.setDialogId(j);
                        view = gmaVar2;
                        break;
                    case 8:
                        byte b = this.O;
                        view2 = new n1b((b == 4 || b == 5 || b == 3) ? 16 : 54, bqdVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        kq6 kq6Var = new kq6(context, bqdVar);
                        kq6Var.setOnButtonClick(new s75(this, (byte) 26));
                        view2 = kq6Var;
                        view = view2;
                        break;
                    case 10:
                        View iuaVar = new iua(context, (dd9) null);
                        new jr2(new ColorDrawable(fqd.u0(fqd.U6, bqdVar)), fqd.Y0(context, R.drawable.greydivider_bottom, fqd.V6)).x = true;
                        view = iuaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        zp6 zp6Var = new zp6(context, bqdVar);
                        zp6Var.setAllowTextAnimation(true);
                        view = zp6Var;
                        break;
                    case 13:
                        view = this.c0;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new mr5(context, bqdVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new co9(-1, this.H));
            view = frameLayout;
        }
        return new zm9(view);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        if (qo9Var.f == 1) {
            this.I = (gma) qo9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
