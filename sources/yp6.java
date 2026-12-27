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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class yp6 extends hj0 {
    public int H;
    public gna I;
    public Location J;
    public Location K;
    public String L;
    public String M;
    public Location N;
    public final byte O;
    public final long P;
    public int Q;
    public vh7 R;
    public b2c S;
    public ArrayList T;
    public boolean U;
    public final boolean V;
    public final krd W;
    public boolean X;
    public TLRPC.TL_messageMediaVenue Y;
    public TLRPC.TL_messageMediaVenue Z;
    public boolean a0;
    public final boolean b0;
    public qp6 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public FrameLayout g0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public yp6(Context context, int i, long j, boolean z, krd krdVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = mfe.w0;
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
        this.W = krdVar;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i == 6) {
            if (lq6.f(this.x).h(this.P) == null && this.J == null) {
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
            lq6.d(location, this.e ? 1 : 0, this);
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
                lq6.d(location, this.d ? 2 : 0, this);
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
        lq6.d(location, 0, this);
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
        vh7 vh7Var = this.R;
        if (vh7Var != null) {
            if (i == 1) {
                return vh7Var;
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
        kq6 h = lq6.f(this.x).h(this.P);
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
        long e = mfe.h(this.x).e();
        for (int i = 0; i < this.T.size(); i++) {
            if (((sp6) this.T.get(i)).a == e || ((sp6) this.T.get(i)).b.out) {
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
            bp9 bp9Var = (bp9) frameLayout.getLayoutParams();
            if (bp9Var == null) {
                bp9Var = new bp9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) bp9Var).height = this.H;
            }
            this.g0.setLayoutParams(bp9Var);
            this.g0.forceLayout();
        }
    }

    public final void Q() {
        R(this.I);
    }

    public final void R(gna gnaVar) {
        String str;
        if (gnaVar != null) {
            byte b = this.O;
            if (b == 8) {
                gnaVar.b(qo6.M0(2131745067, null), !TextUtils.isEmpty(this.L) ? this.L : !TextUtils.isEmpty(this.M) ? this.M : this.U ? qo6.M0(2131748418, null) : qo6.M0(2131743326, null));
                gnaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.K == null) {
                if (this.J != null) {
                    gnaVar.b(qo6.M0(2131745167, null), qo6.a0(null, null, 2131754688, qo6.G((int) this.J.getAccuracy(), "Meters", new Object[0])));
                    gnaVar.setHasLocation(true);
                    return;
                } else {
                    gnaVar.b(qo6.M0(2131745167, null), this.e0 ? "" : qo6.M0(2131748418, null));
                    gnaVar.setHasLocation(!this.e0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.L)) {
                str = this.L;
            } else if (TextUtils.isEmpty(this.M)) {
                Location location = this.K;
                if ((location == null && this.J == null) || this.U) {
                    str = qo6.M0(2131748418, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.K.getLongitude()));
                } else {
                    Location location2 = this.J;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.J.getLongitude()));
                    } else if (!this.e0) {
                        str = qo6.M0(2131748418, null);
                    }
                }
            } else {
                str = this.M;
            }
            if (this.a0) {
                gnaVar.b(qo6.M0(2131753890, null), str);
            } else if (b == 4) {
                gnaVar.b(qo6.M0(2131752135, null), str);
            } else {
                gnaVar.b(qo6.M0(2131745146, null), str);
            }
            gnaVar.setHasLocation(true);
        }
    }

    @Override // to9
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
                kq6 h = lq6.f(this.x).h(this.P);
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

    @Override // to9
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
            kq6 h = (b == 2 || b == 1) ? lq6.f(this.x).h(this.P) : null;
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            bp9 bp9Var = (bp9) view.getLayoutParams();
            if (bp9Var == null) {
                bp9Var = new bp9(-1, this.H);
            } else {
                ((ViewGroup.MarginLayoutParams) bp9Var).height = this.H;
            }
            view.setLayoutParams(bp9Var);
            return;
        }
        if (i2 == 1) {
            gna gnaVar = (gna) view;
            gna gnaVar2 = this.I;
            if (gnaVar2 == null || !gnaVar2.isAttachedToWindow()) {
                this.I = gnaVar;
            }
            R(gnaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((or5) view).setText(qo6.M0(2131748476, null));
            return;
        }
        if (i2 == 6) {
            gna gnaVar3 = (gna) view;
            gnaVar3.setHasLocation(this.J != null);
            int i4 = i + 1;
            gnaVar3.y = i4 < b() && d(i4) == 7;
            gnaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((gna) view).setHasLocation(this.J != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                bq6 bq6Var = (bq6) view;
                if (this.f0) {
                    bq6Var.a(null, 2, i == 1 && this.Z != null, false);
                    return;
                } else if (i == 1) {
                    bq6Var.a(this.Y, 2, this.Z != null, this.X);
                    return;
                } else {
                    bq6Var.a(this.Z, 2, false, this.X);
                    return;
                }
            }
            return;
        }
        m2b m2bVar = (m2b) view;
        if (this.O == 6) {
            m2bVar.b(this.R, this.J, this.e0);
            return;
        }
        b2c b2cVar = this.S;
        long j = this.P;
        if (b2cVar != null) {
            TextView textView = m2bVar.f;
            Location location = m2bVar.y;
            vg0 vg0Var = m2bVar.c;
            m2bVar.I = mfe.w0;
            String str = b2cVar.address;
            m2bVar.n = null;
            boolean D = dm3.D(j);
            int i5 = m2bVar.I;
            String str2 = "";
            if (D) {
                TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(j));
                if (b2 != null) {
                    m2bVar.n = new je0(0, b2);
                    str2 = zfe.r(b2);
                    vg0Var.g(b2, m2bVar.n);
                }
            } else {
                TLRPC.Chat O0 = kq7.w1(i5).O0(Long.valueOf(-j));
                if (O0 != null) {
                    je0 je0Var = new je0(O0);
                    m2bVar.n = je0Var;
                    str2 = O0.title;
                    vg0Var.g(O0, je0Var);
                }
            }
            m2bVar.d.l(str2, false);
            location.setLatitude(b2cVar.geo_point.lat);
            location.setLongitude(b2cVar.geo_point._long);
            m2bVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        vh7 vh7Var = this.R;
        if (vh7Var != null) {
            if (i == 1) {
                m2bVar.b(vh7Var, this.J, this.e0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        kq6 h = lq6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.T.size()) {
            return;
        }
        sp6 sp6Var = (sp6) this.T.get(i6);
        Location location2 = this.J;
        vg0 vg0Var2 = m2bVar.c;
        i5b i5bVar = m2bVar.d;
        Location location3 = m2bVar.y;
        m2bVar.x = sp6Var;
        boolean D2 = dm3.D(sp6Var.a);
        int i7 = m2bVar.I;
        if (D2) {
            TLRPC.User b22 = kq7.w1(i7).b2(Long.valueOf(sp6Var.a));
            if (b22 != null) {
                m2bVar.n.q(b22);
                i5bVar.l(b03.m(0, b22.first_name, b22.last_name), false);
                vg0Var2.g(b22, m2bVar.n);
            }
        } else {
            TLRPC.Chat O02 = kq7.w1(i7).O0(Long.valueOf(-sp6Var.a));
            if (O02 != null) {
                m2bVar.n.p(O02);
                i5bVar.l(O02.title, false);
                vg0Var2.g(O02, m2bVar.n);
            }
        }
        cw5 a = sp6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = sp6Var.b.edit_date;
        String D3 = qo6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = m2bVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + qo6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            krd krdVar = this.W;
            if (i == 1) {
                view = new gna(krdVar, context, false, false);
            } else if (i != 2) {
                long j = this.P;
                switch (i) {
                    case 6:
                        gna gnaVar = new gna(krdVar, context, true, false);
                        gnaVar.setDialogId(j);
                        view = gnaVar;
                        break;
                    case 7:
                        gna gnaVar2 = new gna(krdVar, context, true, true);
                        gnaVar2.setDialogId(j);
                        view = gnaVar2;
                        break;
                    case 8:
                        byte b = this.O;
                        view2 = new m2b((b == 4 || b == 5 || b == 3) ? 16 : 54, krdVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        mq6 mq6Var = new mq6(context, krdVar);
                        mq6Var.setOnButtonClick(new t75(this, (byte) 26));
                        view2 = mq6Var;
                        view = view2;
                        break;
                    case 10:
                        View ivaVar = new iva(context, (de9) null);
                        new kr2(new ColorDrawable(ord.u0(ord.U6, krdVar)), ord.Y0(context, R.drawable.greydivider_bottom, ord.V6)).x = true;
                        view = ivaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        bq6 bq6Var = new bq6(context, krdVar);
                        bq6Var.setAllowTextAnimation(true);
                        view = bq6Var;
                        break;
                    case 13:
                        view = this.c0;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new or5(context, krdVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.g0 = frameLayout;
            frameLayout.setTag(-33024);
            this.g0.setLayoutParams(new bp9(-1, this.H));
            view = frameLayout;
        }
        return new yn9(view);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        if (pp9Var.f == 1) {
            this.I = (gna) pp9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
