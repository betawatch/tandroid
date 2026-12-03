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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class xg6 extends nh0 {
    public int E;
    public maa F;
    public Location G;
    public Location H;
    public String I;
    public String J;
    public Location K;
    public final byte L;
    public final long M;
    public int N;
    public u87 O;
    public TLRPC.TL_channelLocation P;
    public ArrayList Q;
    public boolean R;
    public final boolean S;
    public final stb T;
    public boolean U;
    public TLRPC.TL_messageMediaVenue V;
    public TLRPC.TL_messageMediaVenue W;
    public boolean X;
    public final boolean Y;
    public pg6 Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public FrameLayout d0;
    public final int x;
    public final Context y;

    /* JADX WARN: Multi-variable type inference failed */
    public xg6(Context context, int i, long j, boolean z, stb stbVar, boolean z2, boolean z3, boolean z4) {
        super(z2, z4);
        this.x = ygc.t0;
        this.N = -1;
        this.Q = new ArrayList();
        this.U = true;
        this.b0 = false;
        this.c0 = false;
        this.Y = z3;
        this.y = context;
        this.L = i;
        this.M = j;
        this.S = z;
        this.T = stbVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        if (i == 6) {
            if (kh6.f(this.x).h(this.M) == null && this.G == null) {
                return false;
            }
        } else if (i != 1 && i != 8 && i != 12 && i != 7) {
            return false;
        }
        return true;
    }

    public final void H() {
        Location location = this.H;
        byte b = this.L;
        if (b == 8) {
            if (location == null && (location = this.G) == null) {
                return;
            }
            this.R = true;
            Q();
            kh6.d(location, this.e ? 1 : 0, this);
            return;
        }
        if (b != 4) {
            if (location != null) {
                Location location2 = this.K;
                if (location2 == null || location2.distanceTo(location) > 20.0f) {
                    this.J = null;
                }
                this.R = true;
                Q();
                kh6.d(location, this.d ? 2 : 0, this);
                return;
            }
            return;
        }
        if (location == null && (location = this.G) == null) {
            return;
        }
        Location location3 = this.K;
        if (location3 == null || location3.distanceTo(location) > 100.0f) {
            this.J = null;
        }
        this.R = true;
        Q();
        kh6.d(location, 0, this);
    }

    public final Object I(int i) {
        byte b = this.L;
        if (b == 4) {
            if (this.J == null) {
                return null;
            }
            TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
            tL_messageMediaVenue.address = this.J;
            TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
            tL_messageMediaVenue.geo = tL_geoPoint;
            Location location = this.H;
            if (location != null) {
                tL_geoPoint.lat = location.getLatitude();
                tL_messageMediaVenue.geo._long = this.H.getLongitude();
                return tL_messageMediaVenue;
            }
            Location location2 = this.G;
            if (location2 != null) {
                tL_geoPoint.lat = location2.getLatitude();
                tL_messageMediaVenue.geo._long = this.G.getLongitude();
            }
            return tL_messageMediaVenue;
        }
        u87 u87Var = this.O;
        if (u87Var != null) {
            if (i == 1) {
                return u87Var;
            }
            if (i <= 4 || i >= this.Q.size() + 5) {
                return null;
            }
            return this.Q.get(i - 5);
        }
        int i2 = 2;
        if (b != 2) {
            return null;
        }
        jh6 h = kh6.f(this.x).h(this.M);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i2 = 3;
        }
        if (i >= i2) {
            return this.Q.get(i - i2);
        }
        return null;
    }

    public final void K(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        this.R = false;
        this.K = location;
        byte b = this.L;
        if (b == 8) {
            this.J = str2;
        } else {
            this.J = str;
        }
        if (b == 7 && this.c0) {
            this.V = null;
            this.W = null;
        }
        boolean z = this.W != null;
        if (b != 7) {
            Q();
            return;
        }
        this.V = tL_messageMediaVenue;
        this.W = tL_messageMediaVenue2;
        if (z != (tL_messageMediaVenue2 == null)) {
            m(1, 2);
            return;
        }
        g(1);
        if (this.W == null) {
            s(2);
        } else {
            i(2);
        }
    }

    public final void L(Location location) {
        this.H = location;
        H();
        Q();
    }

    public final void M(Location location) {
        int i;
        boolean z = this.G == null;
        this.G = location;
        if (this.H == null) {
            H();
        }
        if (z && (i = this.N) > 0) {
            g(i);
        }
        if (this.O != null) {
            h(1, new Object());
            if (this.Q.isEmpty()) {
                return;
            }
            n(2, this.Q.size(), new Object());
            return;
        }
        if (this.L != 2) {
            Q();
        } else {
            if (this.Q.isEmpty()) {
                return;
            }
            n(2, this.Q.size(), new Object());
        }
    }

    public void N(ArrayList arrayList) {
        this.Q = new ArrayList(arrayList);
        long e = ygc.h(this.x).e();
        for (int i = 0; i < this.Q.size(); i++) {
            if (((rg6) this.Q.get(i)).a == e || ((rg6) this.Q.get(i)).b.out) {
                this.Q.remove(i);
                break;
            }
        }
        f();
    }

    public final void O(boolean z, boolean z2) {
        if (this.b0 == z && this.c0 == z2) {
            return;
        }
        this.b0 = z;
        this.c0 = z2;
        if (z2) {
            this.V = null;
            this.W = null;
        }
        f();
    }

    public final void P(int i) {
        this.E = i;
        FrameLayout frameLayout = this.d0;
        if (frameLayout != null) {
            bd9 bd9Var = (bd9) frameLayout.getLayoutParams();
            if (bd9Var == null) {
                bd9Var = new bd9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) bd9Var).height = this.E;
            }
            this.d0.setLayoutParams(bd9Var);
            this.d0.forceLayout();
        }
    }

    public final void Q() {
        R(this.F);
    }

    public final void R(maa maaVar) {
        String str;
        if (maaVar != null) {
            byte b = this.L;
            if (b == 8) {
                maaVar.b(qf6.M0(2131745223, null), !TextUtils.isEmpty(this.I) ? this.I : !TextUtils.isEmpty(this.J) ? this.J : this.R ? qf6.M0(2131748522, null) : qf6.M0(2131743515, null));
                maaVar.setHasLocation(true);
                return;
            }
            str = "";
            if (b != 4 && this.H == null) {
                if (this.G != null) {
                    maaVar.b(qf6.M0(2131745323, null), qf6.a0(null, null, 2131754688, qf6.G((int) this.G.getAccuracy(), "Meters", new Object[0])));
                    maaVar.setHasLocation(true);
                    return;
                } else {
                    maaVar.b(qf6.M0(2131745323, null), this.b0 ? "" : qf6.M0(2131748522, null));
                    maaVar.setHasLocation(!this.b0);
                    return;
                }
            }
            if (!TextUtils.isEmpty(this.I)) {
                str = this.I;
            } else if (TextUtils.isEmpty(this.J)) {
                Location location = this.H;
                if ((location == null && this.G == null) || this.R) {
                    str = qf6.M0(2131748522, null);
                } else if (location != null) {
                    str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location.getLatitude()), Double.valueOf(this.H.getLongitude()));
                } else {
                    Location location2 = this.G;
                    if (location2 != null) {
                        str = String.format(Locale.US, "(%f,%f)", Double.valueOf(location2.getLatitude()), Double.valueOf(this.G.getLongitude()));
                    } else if (!this.b0) {
                        str = qf6.M0(2131748522, null);
                    }
                }
            } else {
                str = this.J;
            }
            if (this.X) {
                maaVar.b(qf6.M0(2131753922, null), str);
            } else if (b == 4) {
                maaVar.b(qf6.M0(2131752168, null), str);
            } else {
                maaVar.b(qf6.M0(2131745302, null), str);
            }
            maaVar.setHasLocation(true);
        }
    }

    @Override // sc9
    public final int b() {
        byte b = this.L;
        if (b != 6 && b != 5 && b != 4 && !this.e) {
            boolean z = this.S;
            if (b == 7) {
                r2 = (this.W != null ? 1 : 0) + 2 + (z ? 1 : 0);
            } else if (this.O != null) {
                if (!this.Q.isEmpty()) {
                    r5 = this.Q.size() + 3;
                } else if (!this.Y) {
                    r5 = 1;
                }
                r2 = 2 + r5;
            } else if (b == 2) {
                jh6 h = kh6.f(this.x).h(this.M);
                int size = this.Q.size() + 2;
                if (h != null && h.d != Integer.MAX_VALUE) {
                    r5 = 1;
                }
                r2 = size + r5;
            } else {
                r2 = (b == 1 ? 3 : 2) + (z ? 1 : 0);
            }
        }
        return (this.Z == null || !this.a0) ? r2 : r2 + 1;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == b() - 1 && this.Z != null && this.a0) {
            return 13;
        }
        if (i == 0) {
            return 0;
        }
        byte b = this.L;
        if (b == 6) {
            return 8;
        }
        if (this.S && i == b() - 1) {
            return 11;
        }
        if (b == 5) {
            return 8;
        }
        if (b != 4) {
            jh6 h = (b == 2 || b == 1) ? kh6.f(this.x).h(this.M) : null;
            if (this.O != null) {
                if (this.Q.isEmpty()) {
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
                this.N = i;
                return 6;
            }
            if (b == 2) {
                if (i != 2 || h == null || h.d == Integer.MAX_VALUE) {
                    if (i != 1) {
                        return 8;
                    }
                    if (h == null || h.d != Integer.MAX_VALUE) {
                        this.N = i;
                        return 6;
                    }
                }
                return 7;
            }
            if (b == 1 && i == 2) {
                if (h != null) {
                    this.N = -1;
                    return 7;
                }
                this.N = i;
                return 6;
            }
            if (b == 7) {
                return 12;
            }
        }
        return 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            bd9 bd9Var = (bd9) view.getLayoutParams();
            if (bd9Var == null) {
                bd9Var = new bd9(-1, this.E);
            } else {
                ((ViewGroup.MarginLayoutParams) bd9Var).height = this.E;
            }
            view.setLayoutParams(bd9Var);
            return;
        }
        if (i2 == 1) {
            maa maaVar = (maa) view;
            maa maaVar2 = this.F;
            if (maaVar2 == null || !maaVar2.isAttachedToWindow()) {
                this.F = maaVar;
            }
            R(maaVar);
            return;
        }
        int i3 = 2;
        if (i2 == 2) {
            ((hj5) view).setText(qf6.M0(2131748580, null));
            return;
        }
        if (i2 == 6) {
            maa maaVar3 = (maa) view;
            maaVar3.setHasLocation(this.G != null);
            int i4 = i + 1;
            maaVar3.y = i4 < b() && d(i4) == 7;
            maaVar3.invalidate();
            return;
        }
        if (i2 == 7) {
            ((maa) view).setHasLocation(this.G != null);
            return;
        }
        if (i2 != 8) {
            if (i2 == 12) {
                ah6 ah6Var = (ah6) view;
                if (this.c0) {
                    ah6Var.a(null, 2, i == 1 && this.W != null, false);
                    return;
                } else if (i == 1) {
                    ah6Var.a(this.V, 2, this.W != null, this.U);
                    return;
                } else {
                    ah6Var.a(this.W, 2, false, this.U);
                    return;
                }
            }
            return;
        }
        qpa qpaVar = (qpa) view;
        if (this.L == 6) {
            qpaVar.b(this.O, this.G, this.b0);
            return;
        }
        TLRPC.TL_channelLocation tL_channelLocation = this.P;
        long j = this.M;
        if (tL_channelLocation != null) {
            TextView textView = qpaVar.f;
            Location location = qpaVar.y;
            bf0 bf0Var = qpaVar.c;
            qpaVar.F = ygc.t0;
            String str = tL_channelLocation.address;
            qpaVar.n = null;
            boolean D = vh3.D(j);
            int i5 = qpaVar.F;
            String str2 = "";
            if (D) {
                TLRPC.User X1 = ah7.s1(i5).X1(Long.valueOf(j));
                if (X1 != null) {
                    qpaVar.n = new pc0(0, X1);
                    str2 = mhc.r(X1);
                    bf0Var.g(X1, qpaVar.n);
                }
            } else {
                TLRPC.Chat M0 = ah7.s1(i5).M0(Long.valueOf(-j));
                if (M0 != null) {
                    pc0 pc0Var = new pc0(M0);
                    qpaVar.n = pc0Var;
                    str2 = M0.title;
                    bf0Var.g(M0, pc0Var);
                }
            }
            qpaVar.d.l(str2, false);
            location.setLatitude(tL_channelLocation.geo_point.lat);
            location.setLongitude(tL_channelLocation.geo_point._long);
            qpaVar.h = true;
            textView.setSingleLine(true);
            textView.setText(str);
            return;
        }
        u87 u87Var = this.O;
        if (u87Var != null) {
            if (i == 1) {
                qpaVar.b(u87Var, this.G, this.b0);
                return;
            }
            i3 = 5;
        }
        int i6 = i - i3;
        jh6 h = kh6.f(this.x).h(j);
        if (h != null && h.d != Integer.MAX_VALUE) {
            i6--;
        }
        if (i6 < 0 || i6 >= this.Q.size()) {
            return;
        }
        rg6 rg6Var = (rg6) this.Q.get(i6);
        Location location2 = this.G;
        bf0 bf0Var2 = qpaVar.c;
        ura uraVar = qpaVar.d;
        Location location3 = qpaVar.y;
        qpaVar.x = rg6Var;
        boolean D2 = vh3.D(rg6Var.a);
        int i7 = qpaVar.F;
        if (D2) {
            TLRPC.User X12 = ah7.s1(i7).X1(Long.valueOf(rg6Var.a));
            if (X12 != null) {
                qpaVar.n.q(X12);
                uraVar.l(jx2.m(0, X12.first_name, X12.last_name), false);
                bf0Var2.g(X12, qpaVar.n);
            }
        } else {
            TLRPC.Chat M02 = ah7.s1(i7).M0(Long.valueOf(-rg6Var.a));
            if (M02 != null) {
                qpaVar.n.p(M02);
                uraVar.l(M02.title, false);
                bf0Var2.g(M02, qpaVar.n);
            }
        }
        wn5 a = rg6Var.e.a();
        location3.setLatitude(a.a);
        location3.setLongitude(a.b);
        int i8 = rg6Var.b.edit_date;
        String D3 = qf6.D(i8 != 0 ? i8 : r12.date);
        TextView textView2 = qpaVar.f;
        if (location2 == null) {
            textView2.setText(D3);
            return;
        }
        textView2.setText(D3 + " - " + qf6.y(location3.distanceTo(location2), 0, null));
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = this.y;
        if (i != 0) {
            stb stbVar = this.T;
            if (i == 1) {
                view = new maa(stbVar, context, false, false);
            } else if (i != 2) {
                long j = this.M;
                switch (i) {
                    case 6:
                        maa maaVar = new maa(stbVar, context, true, false);
                        maaVar.setDialogId(j);
                        view = maaVar;
                        break;
                    case 7:
                        maa maaVar2 = new maa(stbVar, context, true, true);
                        maaVar2.setDialogId(j);
                        view = maaVar2;
                        break;
                    case 8:
                        byte b = this.L;
                        view2 = new qpa((b == 4 || b == 5 || b == 3) ? 16 : 54, stbVar, context, true);
                        view = view2;
                        break;
                    case 9:
                        lh6 lh6Var = new lh6(context, stbVar);
                        lh6Var.setOnButtonClick(new oe5(this, (byte) 20));
                        view2 = lh6Var;
                        view = view2;
                        break;
                    case 10:
                        View fiaVar = new fia(context, (ep9) null);
                        new qo2(new ColorDrawable(wtb.v0(wtb.a7, stbVar)), wtb.W0(context, R.drawable.greydivider_bottom, wtb.b7)).x = true;
                        view = fiaVar;
                        break;
                    case 11:
                        View view3 = new View(context);
                        view3.setTag(-33024);
                        view = view3;
                        break;
                    case 12:
                        ah6 ah6Var = new ah6(context, stbVar);
                        ah6Var.setAllowTextAnimation(true);
                        view = ah6Var;
                        break;
                    case 13:
                        view = this.Z;
                        break;
                    default:
                        view = new View(context);
                        break;
                }
            } else {
                view = new hj5(context, stbVar);
            }
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            frameLayout.setTag(-33024);
            this.d0.setLayoutParams(new bd9(-1, this.E));
            view = frameLayout;
        }
        return new wb9(view);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        if (pd9Var.f == 1) {
            this.F = (maa) pd9Var.a;
            Q();
        }
    }

    public void J() {
    }
}
