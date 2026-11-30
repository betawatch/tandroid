// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x42 extends k12 implements hqb, ap7 {
    public float A0;
    public final gs1 B0;
    public int C0;
    public int D0;
    public u15 E;
    public int E0;
    public wk5 F;
    public int F0;
    public rk5 G;
    public float H;
    public boolean I;
    public final View J;
    public final yc K;
    public final zd6 L;
    public final fu M;
    public final l99 N;
    public final v42 O;
    public final ImageView P;
    public final v22 Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public final long W;
    public final Paint a0;
    public AnimatorSet b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public Location i0;
    public Location j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public final ImageView n;
    public boolean n0;
    public w42 o0;
    public final byte p0;
    public int q0;
    public final r7 r;
    public int r0;
    public final LinearLayout s;
    public int s0;
    public int t0;
    public float u0;
    public float v0;
    public final TextView w;
    public final int[] w0;
    public final r7 x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    public x42(s12 s12Var, Context context, final kqb kqbVar, boolean z) {
        super(s12Var, kqbVar, context);
        int i;
        this.S = true;
        final byte b = 0;
        this.T = false;
        this.U = false;
        this.V = true;
        this.a0 = new Paint();
        this.c0 = true;
        int currentActionBarHeight = (gl.q.x - a.getCurrentActionBarHeight()) - gl.M(66.0f);
        this.q0 = currentActionBarHeight;
        this.r0 = currentActionBarHeight;
        this.s0 = -1;
        this.t0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.u0 = Float.NaN;
        this.v0 = 1.0f;
        this.w0 = new int[2];
        this.y0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.A0 = -1.0f;
        this.B0 = new gs1(this, (byte) 1);
        this.E0 = -1;
        this.F0 = -1;
        gl.b0();
        s12 s12Var2 = this.b;
        e eVar = s12Var2.Z1;
        final cv1 cv1Var = eVar instanceof cv1 ? (cv1) eVar : null;
        long W0 = s12Var2.W0();
        this.W = W0;
        if (this.b.I1) {
            this.p0 = (byte) 7;
            i = 7;
        } else if (!z || cv1Var == null || cv1Var.h != null || cv1Var.W7() || cec.D(cv1Var.h())) {
            this.p0 = (byte) 0;
            i = 0;
        } else {
            this.p0 = (byte) 1;
            i = 1;
        }
        ep7.e().b(this, ep7.y4);
        ep7.e().b(this, ep7.z4);
        this.e0 = false;
        this.d0 = false;
        this.f0 = false;
        zd6 zd6Var = this.L;
        if (zd6Var != null) {
            zd6Var.F();
        }
        v42 v42Var = this.O;
        if (v42Var != null) {
            v42Var.F();
        }
        this.U = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        r7 a = this.b.U2.u().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, (byte) 3);
        this.x = a;
        this.b.getClass();
        a.setVisibility(0);
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        a.setContentDescription(sc6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = pqb.j5;
        nrb.X(searchField, i2, kqbVar);
        nrb.v(searchField, i2, kqbVar);
        nrb.D(searchField, pqb.Me, kqbVar);
        new FrameLayout.LayoutParams(-1, gl.M(21.0f)).gravity = 83;
        yc ycVar = new yc((byte) 10, context, (Object) this);
        this.K = ycVar;
        ycVar.setWillNotDraw(false);
        View view = new View(context);
        this.J = view;
        view.setBackgroundDrawable(new ab1(pqb.B0().o()));
        r7 r7Var = new r7(context, null, 0, pqb.v0(pqb.lj, this.a), false, kqbVar);
        this.r = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(gl.M(10.0f));
        r7Var.setAdditionalYOffset(-gl.M(10.0f));
        r7Var.d(2, R.drawable.msg_map, null, sc6.M0(2131748436, null), true, false, kqbVar);
        r7Var.d(3, R.drawable.msg_satellite, null, sc6.M0(2131745668, null), true, false, kqbVar);
        r7Var.d(4, R.drawable.msg_hybrid, null, sc6.M0(2131749021, null), true, false, kqbVar);
        r7Var.setContentDescription(sc6.M0(2131754834, null));
        int M = gl.M(40.0f);
        int i3 = pqb.nj;
        int v0 = pqb.v0(i3, this.a);
        int i4 = pqb.oj;
        hf0 h0 = pqb.h0(M, v0, pqb.v0(i4, this.a));
        g1f.a(r7Var);
        r7Var.setTranslationZ(gl.M(2.0f));
        xi xiVar = pkc.a;
        r7Var.setOutlineProvider(xiVar);
        jrb M2 = nrb.M(i3);
        jrb M3 = nrb.M(i4);
        r7Var.setBackground(h0);
        nrb.j(r7Var, h0, M2, M3, kqbVar);
        r7Var.setIcon(R.drawable.msg_map_type);
        ycVar.addView(r7Var, que.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        byte b2 = 11;
        r7Var.setOnClickListener(new t81(this, b2));
        r7Var.setDelegate(new o42(this));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        hf0 h02 = pqb.h0(gl.M(40.0f), pqb.v0(i3, this.a), pqb.v0(i4, this.a));
        g1f.a(imageView);
        imageView.setTranslationZ(gl.M(2.0f));
        imageView.setOutlineProvider(xiVar);
        jrb M4 = nrb.M(i3);
        jrb M5 = nrb.M(i4);
        imageView.setBackground(h02);
        nrb.j(imageView, h02, M4, M5, kqbVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = pqb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i5, kqbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(sc6.M0(2131754826, null));
        ycVar.addView(imageView, que.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new ub1(this, kqbVar, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, gl.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, que.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new e02((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        nrb.s(imageView2, pqb.W5, kqbVar, mode);
        linearLayout.addView(imageView2, que.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = pqb.X5;
        nrb.X(textView, i6, kqbVar);
        textView.setGravity(17);
        textView.setTypeface(gl.o());
        ks2.r(17.0f, 1, 2131747902, textView, null);
        TextView m = km8.m(linearLayout, textView, que.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.w = m;
        nrb.X(m, i6, kqbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(gl.M(40.0f), 0, gl.M(40.0f), 0);
        linearLayout.addView(m, que.t(-2, -2, 17, 0, 6, 0, 0));
        fu fuVar = new fu(this, context, kqbVar, (byte) 9);
        this.M = fuVar;
        setBlur3Capture(fuVar);
        this.d = fuVar;
        this.f = true;
        fuVar.setClipToPadding(false);
        zd6 zd6Var2 = new zd6(context, i, W0, true, kqbVar, this.b.I1, false, false);
        this.L = zd6Var2;
        fuVar.setAdapter(zd6Var2);
        s12 s12Var3 = this.b;
        zd6Var2.X = s12Var3 != null && (s12Var3.B1 || s12Var3.J1);
        fuVar.setItemAnimator(null);
        zd6Var2.O(this.U, this.T);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.u1();
        v22 v22Var = new v22(this, fuVar);
        this.Q = v22Var;
        fuVar.setLayoutManager(v22Var);
        addView(fuVar, que.e(-1, -1, 51));
        fuVar.setOnScrollListener(new u42(this, b));
        fuVar.setOnItemClickListener(new z89(this) { // from class: p42
            public final /* synthetic */ x42 b;

            {
                this.b = this;
            }

            @Override // z89
            public final void e(int i7, View view2) {
                byte b3 = b;
                kqb kqbVar2 = kqbVar;
                cv1 cv1Var2 = cv1Var;
                x42 x42Var = this.b;
                switch (b3) {
                    case 0:
                        x42Var.Y(cv1Var2, kqbVar2, i7);
                        break;
                    default:
                        x42Var.U(cv1Var2, kqbVar2, i7);
                        break;
                }
            }
        });
        zd6Var2.P(this.q0);
        addView(ycVar, indexOfChild(fuVar), que.e(-1, -1, 51));
        wk5 onCreateMapView = ((w6f) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.F = onCreateMapView;
        jm2 jm2Var = (jm2) onCreateMapView;
        jm2Var.c = new o42(this);
        jm2Var.d = new i01((Object) this, (Object) kqbVar, (byte) 24);
        new Thread(new q42(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.P = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        ycVar.addView(imageView3, que.e(28, 48, 49));
        l99 l99Var = new l99(context, kqbVar);
        this.N = l99Var;
        l99Var.setSections(true);
        l99Var.setClipToPadding(false);
        l99Var.setVisibility(8);
        l99Var.setLayoutManager(new a66(1, false));
        v42 v42Var2 = new v42(this, context, kqbVar, this.b.I1);
        this.O = v42Var2;
        v42Var2.n = new o42(this);
        l99Var.setItemAnimator(null);
        addView(l99Var, que.e(-1, -1, 51));
        final byte b3 = 1;
        l99Var.setOnScrollListener(new u42(this, b3));
        l99Var.setOnItemClickListener(new z89(this) { // from class: p42
            public final /* synthetic */ x42 b;

            {
                this.b = this;
            }

            @Override // z89
            public final void e(int i7, View view2) {
                byte b32 = b3;
                kqb kqbVar2 = kqbVar;
                cv1 cv1Var2 = cv1Var;
                x42 x42Var = this.b;
                switch (b32) {
                    case 0:
                        x42Var.Y(cv1Var2, kqbVar2, i7);
                        break;
                    default:
                        x42Var.U(cv1Var2, kqbVar2, i7);
                        break;
                }
            }
        });
        h0();
    }

    private int getBottomInset() {
        R();
        return gl.V1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getDefaultBottomInset() {
        if (!R()) {
            return getMinBottomInset();
        }
        return gl.M(8.0f) + this.e;
    }

    private Location getLastLocation() {
        LocationManager locationManager = (LocationManager) org.telegram.messenger.a.b.getSystemService("location");
        List<String> providers = locationManager.getProviders(true);
        Location location = null;
        for (int size = providers.size() - 1; size >= 0; size--) {
            location = locationManager.getLastKnownLocation(providers.get(size));
            if (location != null) {
                return location;
            }
        }
        return location;
    }

    private me6 getLocationController() {
        return this.b.Z1.getLocationController();
    }

    private int getMapContentHeight() {
        return gl.M(10.0f) + this.r0 + this.D0;
    }

    private int getMapExtraTop() {
        return gl.M(8.0f) + gl.m;
    }

    private zk5 getMapTarget() {
        Location location;
        if (this.m0 && (location = this.j0) != null) {
            return new zk5(location.getLatitude(), this.j0.getLongitude());
        }
        Location location2 = this.i0;
        if (location2 != null) {
            return new zk5(location2.getLatitude(), this.i0.getLongitude());
        }
        return null;
    }

    private ce7 getMessagesController() {
        return this.b.Z1.getMessagesController();
    }

    private int getMinBottomInset() {
        return R() ? getDefaultBottomInset() : Math.min(this.e, gl.n);
    }

    private Activity getParentActivity() {
        e eVar;
        s12 s12Var = this.b;
        if (s12Var == null || (eVar = s12Var.Z1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private pdc getUserConfig() {
        return this.b.Z1.getUserConfig();
    }

    @Override // k12
    public final void A(int i, boolean z) {
        if (z) {
            this.L.U = false;
        }
    }

    @Override // k12
    public final void B() {
        wk5 wk5Var = this.F;
        if (wk5Var != null && this.g0) {
            try {
                ((jm2) wk5Var).A();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        this.h0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    @Override // k12
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int i4;
        s12 s12Var = this.b;
        if (s12Var.U2.o0 || s12Var.o3.Q() > gl.M(20.0f)) {
            s12Var.r0 = false;
            i3 = 0;
        } else {
            if (!gl.P1()) {
                Point point = gl.q;
                if (point.x > point.y) {
                    i4 = (int) (i2 / 3.5f);
                    i3 = i4 - gl.M(52.0f);
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    s12Var.r0 = true;
                }
            }
            i4 = (i2 / 5) << 1;
            i3 = i4 - gl.M(52.0f);
            if (i3 < 0) {
            }
            s12Var.r0 = true;
        }
        this.M.t1(0, i3, 0, getMinBottomInset());
        this.N.t1(0, 0, 0, this.e);
    }

    @Override // k12
    public final void D() {
        wk5 wk5Var = this.F;
        if (wk5Var != null && this.g0) {
            try {
                ((jm2) wk5Var).B();
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        this.h0 = true;
    }

    @Override // k12
    public final void F(float f, float f2) {
        if (this.u0 == f && this.v0 == f2) {
            return;
        }
        this.u0 = f;
        this.v0 = f2;
        c0();
    }

    @Override // k12
    public final void H(k12 k12Var) {
        s12 s12Var = this.b;
        s12Var.U2.setTitle(sc6.M0(2131745176, null));
        byte b = 1;
        if (((st) ((jm2) this.F).b).getParent() == null) {
            st stVar = (st) ((jm2) this.F).b;
            FrameLayout.LayoutParams e = que.e(-1, gl.M(10.0f) + this.q0, 51);
            yc ycVar = this.K;
            ycVar.addView(stVar, 0, e);
            ycVar.addView(this.J, 1, que.c(-1.0f, -1));
        }
        this.x.setVisibility(0);
        wk5 wk5Var = this.F;
        if (wk5Var != null && this.g0) {
            try {
                ((jm2) wk5Var).B();
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        this.h0 = true;
        u15 u15Var = this.E;
        if (u15Var != null) {
            try {
                u15Var.k(true);
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
        }
        Q();
        gl.e3(new n42(this, b), s12Var.W3.o() ? 200L : 0L);
        this.Q.g1(0, 0);
        g0();
    }

    @Override // k12
    public final void J() {
        this.M.B0(0);
    }

    public final void O() {
        yc ycVar;
        if (this.F == null || (ycVar = this.K) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ycVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.r0;
            if (i != i2) {
                layoutParams.height = i2;
                ycVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((st) ((jm2) this.F).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight()) {
            layoutParams2.height = getMapContentHeight();
            ((st) ((jm2) this.F).b).setLayoutParams(layoutParams2);
        }
        this.L.P(this.q0);
        fu fuVar = this.M;
        na9 L = fuVar.L(0);
        if (L != null) {
            View view = L.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.q0) {
                view.getLayoutParams().height = this.q0;
                view.requestLayout();
            }
        }
        v22 v22Var = this.Q;
        v22Var.M = 0;
        v22Var.o1();
        fuVar.requestLayout();
        g0();
    }

    public final void P() {
        r7 r7Var = this.r;
        if (r7Var != null) {
            r7Var.setIconColor(pqb.v0(pqb.lj, this.a));
            this.r.I(pqb.v0(pqb.G8, this.a));
            this.r.O(pqb.v0(pqb.F8, this.a), true);
            this.r.O(pqb.v0(pqb.E8, this.a), false);
        }
        if (this.E != null) {
            boolean z = pqb.I.o() || gl.B(pqb.v0(pqb.d6, this.a)) < 0.721f;
            boolean z2 = this.R;
            if (z) {
                if (z2) {
                    return;
                }
                this.R = true;
                this.E.i(((w6f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.R = false;
                this.E.i(null);
            }
        }
    }

    public final void Q() {
        if (getMeasuredHeight() == 0 || this.F == null) {
            return;
        }
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        fu fuVar = this.M;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fuVar.getLayoutParams();
        layoutParams.topMargin = currentActionBarHeight;
        fuVar.setLayoutParams(layoutParams);
        yc ycVar = this.K;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ycVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.r0;
        ycVar.setLayoutParams(layoutParams2);
        l99 l99Var = this.N;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) l99Var.getLayoutParams();
        layoutParams3.topMargin = currentActionBarHeight;
        l99Var.setLayoutParams(layoutParams3);
        int i = this.q0;
        zd6 zd6Var = this.L;
        zd6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((st) ((jm2) this.F).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = gl.M(10.0f) + this.r0;
            ((st) ((jm2) this.F).b).setLayoutParams(layoutParams4);
        }
        zd6Var.f();
        g0();
    }

    public final boolean R() {
        p02 p02Var = this.b.u3;
        return (p02Var == null || p02Var.getVisibility() == 8) ? false : true;
    }

    public final void S(u15 u15Var) {
        PackageManager packageManager;
        this.E = u15Var;
        n42 n42Var = new n42(this, (byte) 4);
        rn4 rn4Var = u15Var.a;
        byte b = 5;
        b15 b15Var = new b15(n42Var, b);
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            hcd hcdVar = new hcd(b15Var, (char) 0);
            Parcel R = ndeVar.R();
            god.c(R, hcdVar);
            ndeVar.V(R, 42);
            byte b2 = 1;
            if (pqb.I.o() || gl.B(pqb.v0(pqb.d6, this.a)) < 0.721f) {
                this.R = true;
                this.E.i(((w6f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, R.raw.mapstyle_night));
            }
            if (this.E != null) {
                Location location = new Location("network");
                this.j0 = location;
                location.setLatitude(20.659322d);
                this.j0.setLongitude(-11.40625d);
                try {
                    this.E.k(true);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                this.E.g().g0();
                this.E.g().h0();
                this.E.g().f0();
                this.E.l(new o42(this));
                u15 u15Var2 = this.E;
                n42 n42Var2 = new n42(this, b);
                rn4 rn4Var2 = u15Var2.a;
                b15 b15Var2 = new b15((Object) n42Var2, (byte) 3);
                rn4Var2.getClass();
                try {
                    nde ndeVar2 = (nde) rn4Var2.b;
                    hcd hcdVar2 = new hcd(b15Var2, (byte) 0, false);
                    Parcel R2 = ndeVar2.R();
                    god.c(R2, hcdVar2);
                    ndeVar2.V(R2, 99);
                    u15 u15Var3 = this.E;
                    s42 s42Var = new s42(this, (byte) 1);
                    rn4 rn4Var3 = u15Var3.a;
                    b15 b15Var3 = new b15(s42Var, b2);
                    rn4Var3.getClass();
                    try {
                        nde ndeVar3 = (nde) rn4Var3.b;
                        hcd hcdVar3 = new hcd(b15Var3, (byte) 0);
                        Parcel R3 = ndeVar3.R();
                        god.c(R3, hcdVar3);
                        ndeVar3.V(R3, 36);
                        this.E.m(new h22((byte) 6));
                        d0();
                        gl.e3(new n42(this, (byte) 6), 200L);
                        if (this.S && getParentActivity() != null) {
                            this.S = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getParentActivity());
                                    int i = pqb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, pqb.v0(i, this.a), null);
                                    alertDialog$Builder.m(i, this.a);
                                    alertDialog$Builder.a.U = sc6.M0(2131749293, null);
                                    alertDialog$Builder.j(sc6.M0(2131751763, null), new o42(this));
                                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                            }
                        }
                        g0();
                    } catch (RemoteException e3) {
                        m6d.i(e3);
                    }
                } catch (RemoteException e4) {
                    m6d.i(e4);
                }
            }
        } catch (RemoteException e5) {
            m6d.i(e5);
        }
    }

    public final void T(wk5 wk5Var) {
        if (this.F == null || getParentActivity() == null) {
            return;
        }
        try {
            ((jm2) wk5Var).y();
            ((w6f) org.telegram.messenger.a.j()).initializeMaps(org.telegram.messenger.a.b);
            ((jm2) this.F).n(new s42(this, (byte) 0));
            this.g0 = true;
            if (this.h0) {
                ((jm2) this.F).B();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void U(cv1 cv1Var, kqb kqbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.O.H(i);
        if (H != null) {
            byte b = this.p0;
            s12 s12Var = this.b;
            if (b != 7) {
                s12Var.U2.o(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                f0(geoPoint.lat, geoPoint._long);
            } else if (this.o0 != null) {
                if (cv1Var != null && cv1Var.W7()) {
                    ij.J(getParentActivity(), cv1Var.a(), new r42(this, H, (byte) 0), kqbVar);
                } else {
                    this.o0.b(H, this.p0, true, 0, 0L);
                    s12Var.a(true);
                }
            }
        }
    }

    public final /* synthetic */ void V(kqb kqbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            ij.A(getParentActivity()).show();
            return;
        }
        if (this.i0 == null || this.E == null) {
            return;
        }
        int i = pqb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.n;
        nrb.s(imageView, i, kqbVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.L.L(null);
        this.m0 = false;
        this.E.b(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new zk5(this.i0.getLatitude(), this.i0.getLongitude())));
    }

    public final /* synthetic */ void W(cv1 cv1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, kqb kqbVar, Long l) {
        if (cv1Var != null && cv1Var.W7()) {
            ij.J(getParentActivity(), cv1Var.a(), new he((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), kqbVar);
            return;
        }
        this.o0.b(tL_messageMediaGeo, this.p0, true, 0, l.longValue());
        this.b.a(true);
    }

    public final /* synthetic */ void X(cv1 cv1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, kqb kqbVar) {
        byte b = 1;
        if (cv1Var != null && cv1Var.W7()) {
            ij.J(getParentActivity(), cv1Var.a(), new r42(this, tL_messageMediaVenue, b), kqbVar);
        } else {
            this.o0.b(tL_messageMediaVenue, this.p0, true, 0, 0L);
            this.b.a(true);
        }
    }

    public final void Y(cv1 cv1Var, kqb kqbVar, int i) {
        x42 x42Var;
        cv1 cv1Var2;
        kqb kqbVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        zd6 zd6Var = this.L;
        s12 s12Var = this.b;
        byte b = 1;
        byte b2 = this.p0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = zd6Var.V) != null) {
                this.o0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                s12Var.a(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = zd6Var.W) != null) {
                this.o0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                s12Var.a(true);
                return;
            } else {
                x42Var = this;
                cv1Var2 = cv1Var;
                kqbVar2 = kqbVar;
            }
        } else {
            if (i == 1) {
                if (this.o0 == null || this.j0 == null) {
                    if (this.U) {
                        ij.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = gl.c0(this.j0.getLatitude());
                    tL_messageMediaGeo.geo._long = gl.c0(this.j0.getLongitude());
                    ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + 1, new ku0((Object) this, (Object) cv1Var, (Object) tL_messageMediaGeo, (Object) kqbVar, (byte) 4));
                    return;
                }
            }
            x42Var = this;
            cv1Var2 = cv1Var;
            kqbVar2 = kqbVar;
            if (i == 2 && b2 == 1) {
                me6 locationController = x42Var.getLocationController();
                long j = x42Var.W;
                if (locationController.i(j)) {
                    x42Var.getLocationController().k(j);
                    s12Var.a(true);
                    return;
                } else if (x42Var.i0 == null && x42Var.U) {
                    ij.A(x42Var.getParentActivity()).show();
                    return;
                } else {
                    if (x42Var.o0 == null || x42Var.getParentActivity() == null || x42Var.i0 == null) {
                        return;
                    }
                    ij.B(x42Var.getParentActivity(), false, fg3.D(j) ? s12Var.Z1.getMessagesController().X1(Long.valueOf(j)) : null, new bf1(x42Var, b), x42Var.a).show();
                    return;
                }
            }
        }
        Object I = zd6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + 1, new ku0((Object) x42Var, (Object) cv1Var2, I, (Object) kqbVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void Z(Location location) {
        byte b;
        s12 s12Var = this.b;
        if (s12Var == null || s12Var.Z1 == null) {
            return;
        }
        e0(location);
        zd6 zd6Var = this.L;
        if (zd6Var != null && (((b = this.p0) == 7 || b == 8) && !this.m0)) {
            zd6Var.L(this.j0);
        }
        getLocationController().n(location, this.V);
        this.V = false;
    }

    public final /* synthetic */ void a0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.n5));
        hashSet.add(Integer.valueOf(pqb.a7));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.Fi));
        hashSet.add(Integer.valueOf(pqb.Ji));
        hashSet.add(Integer.valueOf(pqb.fj));
        hashSet.add(Integer.valueOf(pqb.ij));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
    }

    public final /* synthetic */ void b0() {
        Activity parentActivity;
        if (!this.c0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.c0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        zd6 zd6Var = this.L;
        s12 s12Var = this.b;
        if (checkSelfPermission != 0) {
            String[] strArr = (!s12Var.I1 || s12Var.w4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.T = true;
            if (zd6Var != null) {
                zd6Var.O(this.U, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !s12Var.I1 || s12Var.w4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.T = true;
        if (zd6Var != null) {
            zd6Var.O(this.U, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, 211);
    }

    public final void c0() {
        yc ycVar;
        fu fuVar;
        zk5 zk5Var;
        if (this.F == null || (ycVar = this.K) == null || (fuVar = this.M) == null) {
            return;
        }
        byte b = 0;
        na9 L = fuVar.L(0);
        int top = L != null ? L.a.getTop() + fuVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (L == null || top >= getMeasuredHeight()) {
            if (((st) ((jm2) this.F).b).getVisibility() == 0) {
                ((st) ((jm2) this.F).b).setVisibility(4);
                ycVar.setVisibility(4);
                return;
            }
            return;
        }
        if (((st) ((jm2) this.F).b).getVisibility() == 4) {
            ((st) ((jm2) this.F).b).setVisibility(0);
            ycVar.setVisibility(0);
        }
        float f = top;
        if (this.v0 < 1.0f) {
            int[] iArr = this.w0;
            getLocationInWindow(iArr);
            f = Math.min(top, gl.V1(this.v0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, L.a.getTop()) + fuVar.getTop()) - max;
        int min = (Math.min(this.t0, fuVar.getMeasuredHeight()) + fuVar.getTop()) - max;
        this.x0 = gl.M(32.0f) + max2;
        this.y0 = min;
        this.z0 = Math.max(0, this.r0 - (getMeasuredHeight() - max));
        float f2 = max;
        ycVar.setTranslationY(f2);
        ycVar.invalidate();
        this.r.setTranslationY(max2);
        this.n.setTranslationY(-Math.max(0, this.r0 - min));
        int top2 = fuVar.getTop();
        int i = min + max;
        float f3 = (top2 + i) / 2.0f;
        float max3 = Math.max(f3, ((fuVar.getPaddingTop() + top2) + i) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.D0) {
            this.D0 = ceil;
            gl.d3(new n42(this, b));
        }
        float w = uv6.w(max + max2 + i, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = w - ceil2;
        ((st) ((jm2) this.F).b).setTranslationY(f4 - f2);
        int M = ((int) (w - f2)) - gl.M(48.0f);
        if (M != this.k0) {
            this.k0 = M;
            this.P.setTranslationY(M);
        }
        int measuredHeight = ((st) ((jm2) this.F).b).getMeasuredHeight() > 0 ? ((st) ((jm2) this.F).b).getMeasuredHeight() : getMapContentHeight();
        int max4 = Math.max(0, (int) (measuredHeight - (i - f4)));
        int i2 = ((ceil2 << 1) - measuredHeight) + max4;
        u15 u15Var = this.E;
        if (u15Var != null) {
            int i3 = this.E0;
            if (i2 == i3 && max4 == this.F0) {
                return;
            }
            if (i3 < 0) {
                zk5Var = getMapTarget();
            } else if (ceil2 != this.C0) {
                u15Var.d();
                zk5Var = (zk5) this.E.d().b;
            } else {
                zk5Var = null;
            }
            this.C0 = ceil2;
            this.E0 = i2;
            this.F0 = max4;
            this.E.n(0, gl.M(6.0f) + i2, 0, gl.M(6.0f) + max4);
            if (zk5Var != null) {
                this.E.h(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zk5Var));
            }
        }
    }

    public final void d0() {
        x42 x42Var;
        s12 s12Var = this.b;
        if (!s12Var.I1) {
            Location lastLocation = getLastLocation();
            this.i0 = lastLocation;
            e0(lastLocation);
            return;
        }
        byte b = 2;
        if (s12Var.x4 != null) {
            gl.d3(new n42(this, b));
            return;
        }
        if (this.U) {
            gl.d3(new n42(this, (byte) 8));
            return;
        }
        File file = s12Var.w4;
        boolean z = s12Var.v4;
        if (file != null) {
            if (!z) {
                x42Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    gl.d3(new gy1(x42Var, fArr, (byte) 18));
                    return;
                }
                Location lastLocation2 = x42Var.getLastLocation();
                x42Var.i0 = lastLocation2;
                x42Var.e0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        gl.d3(new lma(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        x42Var = this;
        Location lastLocation22 = x42Var.getLastLocation();
        x42Var.i0 = lastLocation22;
        x42Var.e0(lastLocation22);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.y4;
        zd6 zd6Var = this.L;
        if (i == i3) {
            this.U = false;
            this.T = false;
            d0();
            if (zd6Var != null) {
                zd6Var.O(this.U, this.T);
            }
            u15 u15Var = this.E;
            if (u15Var != null) {
                try {
                    u15Var.k(true);
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        } else if (i == ep7.z4) {
            this.U = true;
            this.T = false;
            if (zd6Var != null) {
                zd6Var.O(true, false);
            }
        }
        Q();
        this.b.getClass();
        this.x.setVisibility(0);
    }

    @Override // k12
    public final boolean e() {
        return !R();
    }

    public final void e0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.i0 = location2;
            u15 u15Var = this.E;
            zd6 zd6Var = this.L;
            if (u15Var == null) {
                zd6Var.M(location2);
                return;
            }
            zk5 zk5Var = new zk5(location.getLatitude(), location.getLongitude());
            if (zd6Var != null) {
                zd6Var.M(this.i0);
            }
            if (this.m0) {
                return;
            }
            this.j0 = new Location(location);
            if (this.n0) {
                this.E.b(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(zk5Var));
                return;
            }
            this.n0 = true;
            this.E.h(((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(zk5Var, this.E.e() - 4.0f));
        }
    }

    @Override // k12
    public final boolean f() {
        return true;
    }

    public final void f0(double d, double d2) {
        rk5 newCameraUpdateLatLngZoom;
        if (this.E != null) {
            if (d == 0.0d || d2 == 0.0d) {
                Location location = new Location("");
                this.i0 = location;
                location.reset();
                this.i0.setLatitude(d);
                this.i0.setLongitude(d2);
            } else {
                Location location2 = new Location("");
                this.j0 = location2;
                location2.reset();
                this.j0.setLatitude(d);
                this.j0.setLongitude(d2);
            }
            zk5 zk5Var = new zk5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(zk5Var, this.E.f());
            } else {
                newCameraUpdateLatLngZoom = ((w6f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(zk5Var, this.E.e() - 4.0f);
            }
            this.G = newCameraUpdateLatLngZoom;
            this.E.h(newCameraUpdateLatLngZoom);
            zd6 zd6Var = this.L;
            if (d == 0.0d || d2 == 0.0d) {
                zd6Var.M(this.i0);
            } else {
                zd6Var.L(this.j0);
            }
            zd6Var.H();
            this.M.z0(0, 1, null);
            this.l0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.m0 = true;
        }
    }

    public final void g0() {
        yc ycVar;
        if (this.F == null || (ycVar = this.K) == null) {
            return;
        }
        fu fuVar = this.M;
        na9 L = fuVar.L(0);
        if (L != null) {
            L.a.getTop();
        } else {
            ycVar.getMeasuredHeight();
        }
        int i = this.s0;
        if (i < 0) {
            int M = gl.M(66.0f);
            byte b = this.p0;
            i = (b == 1 || b == 7 || b == 8) ? gl.M(66.0f) + M : M;
        }
        int measuredHeight = (fuVar.getMeasuredHeight() - getBottomInset()) - i;
        this.t0 = measuredHeight;
        if (L != null) {
            int bottom = measuredHeight - L.a.getBottom();
            int childCount = fuVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = fuVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        c0();
    }

    @Override // k12
    public int getButtonsHideOffset() {
        return gl.M(56.0f);
    }

    @Override // k12
    public int getCurrentItemTop() {
        fu fuVar = this.M;
        if (fuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        v89 v89Var = (v89) fuVar.L(0);
        return gl.M(56.0f) + (v89Var != null ? Math.max((int) v89Var.a.getY(), 0) : 0);
    }

    @Override // k12
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override // k12
    public ArrayList<prb> getThemeDescriptions() {
        ArrayList<prb> arrayList = new ArrayList<>();
        t00 t00Var = new t00(this, (byte) 3);
        arrayList.add(new prb(this.K, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h5));
        int i = pqb.A5;
        fu fuVar = this.M;
        arrayList.add(new prb(fuVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        r7 r7Var = this.x;
        arrayList.add(new prb(r7Var != null ? r7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.j5));
        int i2 = pqb.nj;
        ImageView imageView = this.n;
        arrayList.add(new prb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        int i3 = pqb.oj;
        arrayList.add(new prb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        int i4 = pqb.lj;
        r7 r7Var2 = this.r;
        arrayList.add(new prb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new prb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(r7Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.jj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.kj));
        arrayList.add(new prb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.pj));
        arrayList.add(new prb(fuVar, 393216, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.ej));
        arrayList.add(new prb(fuVar, 393216, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.hj));
        arrayList.add(new prb(fuVar, 393248, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.dj));
        arrayList.add(new prb(fuVar, 393248, new Class[]{m7a.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.gj));
        arrayList.add(new prb(fuVar, 196608, new Class[]{ne6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (orb) null, pqb.Hi));
        return arrayList;
    }

    public final void h0() {
        boolean z = this.d0;
        LinearLayout linearLayout = this.s;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.f0;
        l99 l99Var = this.N;
        if (!z2) {
            l99Var.setEmptyView(linearLayout);
        } else {
            l99Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void i0() {
        if (this.F == null || this.K == null || getMeasuredHeight() == 0) {
            return;
        }
        fu fuVar = this.M;
        na9 L = fuVar.L(0);
        if (L != null) {
            View view = L.a;
            int bottom = view.getBottom();
            zd6 zd6Var = this.L;
            int b = zd6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.s0 = bottom - view.getBottom();
                    break;
                }
                if (zd6Var.d(i) != 11) {
                    na9 L2 = fuVar.L(i);
                    if (L2 == null) {
                        break;
                    } else {
                        bottom = Math.max(bottom, L2.a.getBottom());
                    }
                }
                i++;
            }
        }
        int i2 = this.s0;
        if (i2 < 0) {
            int M = gl.M(66.0f);
            byte b2 = this.p0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? gl.M(66.0f) + M : M;
        }
        int measuredHeight = (fuVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(gl.M(120.0f), measuredHeight - fuVar.getPaddingTop());
        if (measuredHeight2 == this.r0 && max == this.q0) {
            return;
        }
        this.r0 = measuredHeight2;
        this.q0 = max;
        gl.d3(new n42(this, (byte) 3));
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.B0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.B0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            Q();
        }
    }

    @Override // k12
    public final void p() {
        ep7.e().n(this, ep7.y4);
        ep7.e().n(this, ep7.z4);
        this.y = true;
        yc ycVar = this.K;
        if (ycVar != null) {
            ycVar.invalidate();
        }
        try {
            u15 u15Var = this.E;
            if (u15Var != null) {
                u15Var.k(false);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        wk5 wk5Var = this.F;
        if (wk5Var != null) {
            ((st) ((jm2) wk5Var).b).setTranslationY((-gl.q.y) * 3);
        }
        try {
            wk5 wk5Var2 = this.F;
            if (wk5Var2 != null) {
                ((jm2) wk5Var2).A();
            }
        } catch (Exception unused) {
        }
        try {
            wk5 wk5Var3 = this.F;
            if (wk5Var3 != null) {
                ((jm2) wk5Var3).z();
                this.F = null;
            }
        } catch (Exception unused2) {
        }
        zd6 zd6Var = this.L;
        if (zd6Var != null) {
            zd6Var.F();
        }
        v42 v42Var = this.O;
        if (v42Var != null) {
            v42Var.F();
        }
        s12 s12Var = this.b;
        s12Var.U2.o(true);
        s12Var.U2.u().removeView(this.x);
    }

    @Override // k12
    public final boolean q() {
        p();
        return false;
    }

    public void setDelegate(w42 w42Var) {
        this.o0 = w42Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        g0();
    }

    @Override // hqb
    public final void updateColors() {
        try {
            P();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        r7 r7Var = this.x;
        if (r7Var != null) {
            try {
                if (r7Var.getSearchField() != null) {
                    r7Var.getSearchField().setCursorColor(pqb.v0(pqb.j5, this.a));
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
        }
    }

    @Override // k12
    public final void v() {
        this.x.setVisibility(8);
    }

    @Override // k12
    public final void z() {
        s12 s12Var = this.b;
        this.L.U = (s12Var == null || s12Var.d) ? false : true;
    }
}
