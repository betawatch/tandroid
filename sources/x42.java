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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x42 extends k12 implements qrb, hq7 {
    public float A0;
    public final gs1 B0;
    public int C0;
    public int D0;
    public p25 E;
    public int E0;
    public am5 F;
    public int F0;
    public vl5 G;
    public float H;
    public boolean I;
    public final View J;
    public final zc K;
    public final ef6 L;
    public final fu M;
    public final ra9 N;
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

    public x42(s12 s12Var, Context context, final trb trbVar, boolean z) {
        super(s12Var, trbVar, context);
        int i;
        this.S = true;
        final byte b = 0;
        this.T = false;
        this.U = false;
        this.V = true;
        this.a0 = new Paint();
        this.c0 = true;
        int currentActionBarHeight = (hl.q.x - a.getCurrentActionBarHeight()) - hl.M(66.0f);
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
        hl.b0();
        s12 s12Var2 = this.b;
        e eVar = s12Var2.Z1;
        final cv1 cv1Var = eVar instanceof cv1 ? (cv1) eVar : null;
        long W0 = s12Var2.W0();
        this.W = W0;
        if (this.b.I1) {
            this.p0 = (byte) 7;
            i = 7;
        } else if (!z || cv1Var == null || cv1Var.h != null || cv1Var.V7() || jfc.D(cv1Var.i())) {
            this.p0 = (byte) 0;
            i = 0;
        } else {
            this.p0 = (byte) 1;
            i = 1;
        }
        lq7.e().b(this, lq7.y4);
        lq7.e().b(this, lq7.z4);
        this.e0 = false;
        this.d0 = false;
        this.f0 = false;
        ef6 ef6Var = this.L;
        if (ef6Var != null) {
            ef6Var.F();
        }
        v42 v42Var = this.O;
        if (v42Var != null) {
            v42Var.F();
        }
        this.U = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        r7 a = this.b.U2.t().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new q10(this, (byte) 3);
        this.x = a;
        this.b.getClass();
        a.setVisibility(0);
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        a.setContentDescription(xd6.M0(2131745556, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = xrb.j5;
        vsb.X(searchField, i2, trbVar);
        vsb.v(searchField, i2, trbVar);
        vsb.D(searchField, xrb.Me, trbVar);
        new FrameLayout.LayoutParams(-1, hl.M(21.0f)).gravity = 83;
        zc zcVar = new zc((byte) 10, context, (Object) this);
        this.K = zcVar;
        zcVar.setWillNotDraw(false);
        View view = new View(context);
        this.J = view;
        view.setBackgroundDrawable(new ab1(xrb.B0().o()));
        r7 r7Var = new r7(context, null, 0, xrb.v0(xrb.lj, this.a), false, trbVar);
        this.r = r7Var;
        r7Var.setClickable(true);
        r7Var.setSubMenuOpenSide(2);
        r7Var.setAdditionalXOffset(hl.M(10.0f));
        r7Var.setAdditionalYOffset(-hl.M(10.0f));
        r7Var.d(2, R.drawable.msg_map, null, xd6.M0(2131748436, null), true, false, trbVar);
        r7Var.d(3, R.drawable.msg_satellite, null, xd6.M0(2131745668, null), true, false, trbVar);
        r7Var.d(4, R.drawable.msg_hybrid, null, xd6.M0(2131749021, null), true, false, trbVar);
        r7Var.setContentDescription(xd6.M0(2131754834, null));
        int M = hl.M(40.0f);
        int i3 = xrb.nj;
        int v0 = xrb.v0(i3, this.a);
        int i4 = xrb.oj;
        hf0 h0 = xrb.h0(M, v0, xrb.v0(i4, this.a));
        c3f.a(r7Var);
        r7Var.setTranslationZ(hl.M(2.0f));
        yi yiVar = xlc.a;
        r7Var.setOutlineProvider(yiVar);
        rsb M2 = vsb.M(i3);
        rsb M3 = vsb.M(i4);
        r7Var.setBackground(h0);
        vsb.j(r7Var, h0, M2, M3, trbVar);
        r7Var.setIcon(R.drawable.msg_map_type);
        zcVar.addView(r7Var, rwe.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        byte b2 = 11;
        r7Var.setOnClickListener(new t81(this, b2));
        r7Var.setDelegate(new o42(this));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        hf0 h02 = xrb.h0(hl.M(40.0f), xrb.v0(i3, this.a), xrb.v0(i4, this.a));
        c3f.a(imageView);
        imageView.setTranslationZ(hl.M(2.0f));
        imageView.setOutlineProvider(yiVar);
        rsb M4 = vsb.M(i3);
        rsb M5 = vsb.M(i4);
        imageView.setBackground(h02);
        vsb.j(imageView, h02, M4, M5, trbVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = xrb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vsb.s(imageView, i5, trbVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(xd6.M0(2131754826, null));
        zcVar.addView(imageView, rwe.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new ub1(this, trbVar, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, hl.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, rwe.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new e02((byte) 2));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        vsb.s(imageView2, xrb.W5, trbVar, mode);
        linearLayout.addView(imageView2, rwe.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = xrb.X5;
        vsb.X(textView, i6, trbVar);
        textView.setGravity(17);
        textView.setTypeface(hl.o());
        ls2.q(17.0f, 1, 2131747902, textView, null);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.w = m;
        vsb.X(m, i6, trbVar);
        m.setGravity(17);
        m.setTextSize(1, 15.0f);
        m.setPadding(hl.M(40.0f), 0, hl.M(40.0f), 0);
        linearLayout.addView(m, rwe.t(-2, -2, 17, 0, 6, 0, 0));
        fu fuVar = new fu(this, context, trbVar, (byte) 9);
        this.M = fuVar;
        setBlur3Capture(fuVar);
        this.d = fuVar;
        this.f = true;
        fuVar.setClipToPadding(false);
        ef6 ef6Var2 = new ef6(context, i, W0, true, trbVar, this.b.I1, false, false);
        this.L = ef6Var2;
        fuVar.setAdapter(ef6Var2);
        s12 s12Var3 = this.b;
        ef6Var2.X = s12Var3 != null && (s12Var3.B1 || s12Var3.J1);
        fuVar.setItemAnimator(null);
        ef6Var2.O(this.U, this.T);
        fuVar.setVerticalScrollBarEnabled(false);
        fuVar.u1();
        v22 v22Var = new v22(this, fuVar);
        this.Q = v22Var;
        fuVar.setLayoutManager(v22Var);
        addView(fuVar, rwe.e(-1, -1, 51));
        fuVar.setOnScrollListener(new u42(this, b));
        fuVar.setOnItemClickListener(new fa9(this) { // from class: p42
            public final /* synthetic */ x42 b;

            {
                this.b = this;
            }

            @Override // fa9
            public final void d(int i7, View view2) {
                byte b3 = b;
                trb trbVar2 = trbVar;
                cv1 cv1Var2 = cv1Var;
                x42 x42Var = this.b;
                switch (b3) {
                    case 0:
                        x42Var.Z(cv1Var2, trbVar2, i7);
                        break;
                    default:
                        x42Var.U(cv1Var2, trbVar2, i7);
                        break;
                }
            }
        });
        ef6Var2.P(this.q0);
        addView(zcVar, indexOfChild(fuVar), rwe.e(-1, -1, 51));
        am5 onCreateMapView = ((o8f) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.F = onCreateMapView;
        km2 km2Var = (km2) onCreateMapView;
        km2Var.c = new o42(this);
        km2Var.d = new i01((Object) this, (Object) trbVar, (byte) 24);
        new Thread(new q42(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.P = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        zcVar.addView(imageView3, rwe.e(28, 48, 49));
        ra9 ra9Var = new ra9(context, trbVar);
        this.N = ra9Var;
        ra9Var.setSections(true);
        ra9Var.setClipToPadding(false);
        ra9Var.setVisibility(8);
        ra9Var.setLayoutManager(new e76(1, false));
        v42 v42Var2 = new v42(this, context, trbVar, this.b.I1);
        this.O = v42Var2;
        v42Var2.n = new o42(this);
        ra9Var.setItemAnimator(null);
        addView(ra9Var, rwe.e(-1, -1, 51));
        final byte b3 = 1;
        ra9Var.setOnScrollListener(new u42(this, b3));
        ra9Var.setOnItemClickListener(new fa9(this) { // from class: p42
            public final /* synthetic */ x42 b;

            {
                this.b = this;
            }

            @Override // fa9
            public final void d(int i7, View view2) {
                byte b32 = b3;
                trb trbVar2 = trbVar;
                cv1 cv1Var2 = cv1Var;
                x42 x42Var = this.b;
                switch (b32) {
                    case 0:
                        x42Var.Z(cv1Var2, trbVar2, i7);
                        break;
                    default:
                        x42Var.U(cv1Var2, trbVar2, i7);
                        break;
                }
            }
        });
        i0();
    }

    private int getBottomInset() {
        R();
        return hl.V1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getDefaultBottomInset() {
        if (!R()) {
            return getMinBottomInset();
        }
        return hl.M(8.0f) + this.e;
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

    private rf6 getLocationController() {
        return this.b.Z1.getLocationController();
    }

    private int getMapContentHeight() {
        return hl.M(10.0f) + this.r0 + this.D0;
    }

    private int getMapExtraTop() {
        return hl.M(8.0f) + hl.m;
    }

    private dm5 getMapTarget() {
        Location location;
        if (this.m0 && (location = this.j0) != null) {
            return new dm5(location.getLatitude(), this.j0.getLongitude());
        }
        Location location2 = this.i0;
        if (location2 != null) {
            return new dm5(location2.getLatitude(), this.i0.getLongitude());
        }
        return null;
    }

    private ef7 getMessagesController() {
        return this.b.Z1.getMessagesController();
    }

    private int getMinBottomInset() {
        return R() ? getDefaultBottomInset() : Math.min(this.e, hl.n);
    }

    private Activity getParentActivity() {
        e eVar;
        s12 s12Var = this.b;
        if (s12Var == null || (eVar = s12Var.Z1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private wec getUserConfig() {
        return this.b.Z1.getUserConfig();
    }

    @Override // k12
    public final void A() {
        am5 am5Var = this.F;
        if (am5Var != null && this.g0) {
            try {
                ((km2) am5Var).z();
            } catch (Exception e) {
                ed4.g(e, true);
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
        if (s12Var.U2.o0 || s12Var.o3.Q() > hl.M(20.0f)) {
            s12Var.r0 = false;
            i3 = 0;
        } else {
            if (!hl.P1()) {
                Point point = hl.q;
                if (point.x > point.y) {
                    i4 = (int) (i2 / 3.5f);
                    i3 = i4 - hl.M(52.0f);
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    s12Var.r0 = true;
                }
            }
            i4 = (i2 / 5) << 1;
            i3 = i4 - hl.M(52.0f);
            if (i3 < 0) {
            }
            s12Var.r0 = true;
        }
        this.M.t1(0, i3, 0, getMinBottomInset());
        this.N.t1(0, 0, 0, this.e);
    }

    @Override // k12
    public final void D() {
        am5 am5Var = this.F;
        if (am5Var != null && this.g0) {
            try {
                ((km2) am5Var).A();
            } catch (Throwable th) {
                ed4.g(th, true);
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
        d0();
    }

    @Override // k12
    public final void H(k12 k12Var) {
        s12 s12Var = this.b;
        s12Var.U2.setTitle(xd6.M0(2131745176, null));
        byte b = 1;
        if (((st) ((km2) this.F).b).getParent() == null) {
            st stVar = (st) ((km2) this.F).b;
            FrameLayout.LayoutParams e = rwe.e(-1, hl.M(10.0f) + this.q0, 51);
            zc zcVar = this.K;
            zcVar.addView(stVar, 0, e);
            zcVar.addView(this.J, 1, rwe.c(-1.0f, -1));
        }
        this.x.setVisibility(0);
        am5 am5Var = this.F;
        if (am5Var != null && this.g0) {
            try {
                ((km2) am5Var).A();
            } catch (Throwable th) {
                ed4.g(th, true);
            }
        }
        this.h0 = true;
        p25 p25Var = this.E;
        if (p25Var != null) {
            try {
                p25Var.k(true);
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
        Q();
        hl.e3(new n42(this, b), s12Var.W3.J() ? 200L : 0L);
        this.Q.g1(0, 0);
        h0();
    }

    @Override // k12
    public final void J() {
        this.M.B0(0);
    }

    public final void O() {
        zc zcVar;
        if (this.F == null || (zcVar = this.K) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zcVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.r0;
            if (i != i2) {
                layoutParams.height = i2;
                zcVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((st) ((km2) this.F).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight()) {
            layoutParams2.height = getMapContentHeight();
            ((st) ((km2) this.F).b).setLayoutParams(layoutParams2);
        }
        this.L.P(this.q0);
        fu fuVar = this.M;
        ub9 L = fuVar.L(0);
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
        h0();
    }

    public final void P() {
        r7 r7Var = this.r;
        if (r7Var != null) {
            r7Var.setIconColor(xrb.v0(xrb.lj, this.a));
            this.r.I(xrb.v0(xrb.G8, this.a));
            this.r.O(xrb.v0(xrb.F8, this.a), true);
            this.r.O(xrb.v0(xrb.E8, this.a), false);
        }
        if (this.E != null) {
            boolean z = xrb.I.o() || hl.B(xrb.v0(xrb.d6, this.a)) < 0.721f;
            boolean z2 = this.R;
            if (z) {
                if (z2) {
                    return;
                }
                this.R = true;
                this.E.i(((o8f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, R.raw.mapstyle_night));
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
        zc zcVar = this.K;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zcVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.r0;
        zcVar.setLayoutParams(layoutParams2);
        ra9 ra9Var = this.N;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) ra9Var.getLayoutParams();
        layoutParams3.topMargin = currentActionBarHeight;
        ra9Var.setLayoutParams(layoutParams3);
        int i = this.q0;
        ef6 ef6Var = this.L;
        ef6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((st) ((km2) this.F).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = hl.M(10.0f) + this.r0;
            ((st) ((km2) this.F).b).setLayoutParams(layoutParams4);
        }
        ef6Var.f();
        h0();
    }

    public final boolean R() {
        p02 p02Var = this.b.u3;
        return (p02Var == null || p02Var.getVisibility() == 8) ? false : true;
    }

    public final void S(p25 p25Var) {
        PackageManager packageManager;
        this.E = p25Var;
        byte b = 4;
        n42 n42Var = new n42(this, b);
        wn4 wn4Var = p25Var.a;
        n25 n25Var = new n25(n42Var, b);
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            byte b2 = 0;
            zdd zddVar = new zdd(n25Var, (char) 0);
            Parcel R = hfeVar.R();
            ypd.c(R, zddVar);
            hfeVar.V(R, 42);
            if (xrb.I.o() || hl.B(xrb.v0(xrb.d6, this.a)) < 0.721f) {
                this.R = true;
                this.E.i(((o8f) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, R.raw.mapstyle_night));
            }
            if (this.E != null) {
                Location location = new Location("network");
                this.j0 = location;
                location.setLatitude(20.659322d);
                this.j0.setLongitude(-11.40625d);
                try {
                    this.E.k(true);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                this.E.g().Z();
                this.E.g().a0();
                this.E.g().Y();
                this.E.l(new o42(this));
                p25 p25Var2 = this.E;
                n42 n42Var2 = new n42(this, (byte) 5);
                wn4 wn4Var2 = p25Var2.a;
                n25 n25Var2 = new n25((Object) n42Var2, (byte) 2);
                wn4Var2.getClass();
                try {
                    hfe hfeVar2 = (hfe) wn4Var2.b;
                    zdd zddVar2 = new zdd(n25Var2, (byte) 0, false);
                    Parcel R2 = hfeVar2.R();
                    ypd.c(R2, zddVar2);
                    hfeVar2.V(R2, 99);
                    p25 p25Var3 = this.E;
                    s42 s42Var = new s42(this, (byte) 1);
                    wn4 wn4Var3 = p25Var3.a;
                    n25 n25Var3 = new n25(s42Var, b2);
                    wn4Var3.getClass();
                    try {
                        hfe hfeVar3 = (hfe) wn4Var3.b;
                        zdd zddVar3 = new zdd(n25Var3);
                        Parcel R3 = hfeVar3.R();
                        ypd.c(R3, zddVar3);
                        hfeVar3.V(R3, 36);
                        this.E.m(new h22((byte) 7));
                        e0();
                        hl.e3(new n42(this, (byte) 6), 200L);
                        if (this.S && getParentActivity() != null) {
                            this.S = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getParentActivity());
                                    int i = xrb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, xrb.v0(i, this.a), null);
                                    alertDialog$Builder.m(i, this.a);
                                    alertDialog$Builder.a.U = xd6.M0(2131749293, null);
                                    alertDialog$Builder.j(xd6.M0(2131751763, null), new o42(this));
                                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                        }
                        h0();
                    } catch (RemoteException e3) {
                        p4d.k(e3);
                    }
                } catch (RemoteException e4) {
                    p4d.k(e4);
                }
            }
        } catch (RemoteException e5) {
            p4d.k(e5);
        }
    }

    public final void T(am5 am5Var) {
        if (this.F == null || getParentActivity() == null) {
            return;
        }
        try {
            ((km2) am5Var).w();
            ((o8f) org.telegram.messenger.a.j()).initializeMaps(org.telegram.messenger.a.b);
            ((km2) this.F).n(new s42(this, (byte) 0));
            this.g0 = true;
            if (this.h0) {
                ((km2) this.F).A();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void U(cv1 cv1Var, trb trbVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.O.H(i);
        if (H != null) {
            byte b = this.p0;
            s12 s12Var = this.b;
            if (b != 7) {
                s12Var.U2.o(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                g0(geoPoint.lat, geoPoint._long);
            } else if (this.o0 != null) {
                if (cv1Var != null && cv1Var.V7()) {
                    jj.J(getParentActivity(), cv1Var.a(), new r42(this, H, (byte) 0), trbVar);
                } else {
                    this.o0.b(H, this.p0, true, 0, 0L);
                    s12Var.a(true);
                }
            }
        }
    }

    public final /* synthetic */ void V(trb trbVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            jj.A(getParentActivity()).show();
            return;
        }
        if (this.i0 == null || this.E == null) {
            return;
        }
        int i = xrb.mj;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.n;
        vsb.s(imageView, i, trbVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.L.L(null);
        this.m0 = false;
        this.E.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new dm5(this.i0.getLatitude(), this.i0.getLongitude())));
    }

    public final /* synthetic */ void W(cv1 cv1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, trb trbVar, Long l) {
        if (cv1Var != null && cv1Var.V7()) {
            jj.J(getParentActivity(), cv1Var.a(), new ie((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), trbVar);
            return;
        }
        this.o0.b(tL_messageMediaGeo, this.p0, true, 0, l.longValue());
        this.b.a(true);
    }

    public final /* synthetic */ void Y(cv1 cv1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, trb trbVar) {
        byte b = 1;
        if (cv1Var != null && cv1Var.V7()) {
            jj.J(getParentActivity(), cv1Var.a(), new r42(this, tL_messageMediaVenue, b), trbVar);
        } else {
            this.o0.b(tL_messageMediaVenue, this.p0, true, 0, 0L);
            this.b.a(true);
        }
    }

    public final void Z(cv1 cv1Var, trb trbVar, int i) {
        x42 x42Var;
        cv1 cv1Var2;
        trb trbVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        ef6 ef6Var = this.L;
        s12 s12Var = this.b;
        byte b = 1;
        byte b2 = this.p0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = ef6Var.V) != null) {
                this.o0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                s12Var.a(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = ef6Var.W) != null) {
                this.o0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                s12Var.a(true);
                return;
            } else {
                x42Var = this;
                cv1Var2 = cv1Var;
                trbVar2 = trbVar;
            }
        } else {
            if (i == 1) {
                if (this.o0 == null || this.j0 == null) {
                    if (this.U) {
                        jj.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = hl.c0(this.j0.getLatitude());
                    tL_messageMediaGeo.geo._long = hl.c0(this.j0.getLongitude());
                    jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + 1, new ku0((Object) this, (Object) cv1Var, (Object) tL_messageMediaGeo, (Object) trbVar, (byte) 4));
                    return;
                }
            }
            x42Var = this;
            cv1Var2 = cv1Var;
            trbVar2 = trbVar;
            if (i == 2 && b2 == 1) {
                rf6 locationController = x42Var.getLocationController();
                long j = x42Var.W;
                if (locationController.i(j)) {
                    x42Var.getLocationController().k(j);
                    s12Var.a(true);
                    return;
                } else if (x42Var.i0 == null && x42Var.U) {
                    jj.A(x42Var.getParentActivity()).show();
                    return;
                } else {
                    if (x42Var.o0 == null || x42Var.getParentActivity() == null || x42Var.i0 == null) {
                        return;
                    }
                    jj.B(x42Var.getParentActivity(), false, ig3.D(j) ? s12Var.Z1.getMessagesController().X1(Long.valueOf(j)) : null, new bf1(x42Var, b), x42Var.a).show();
                    return;
                }
            }
        }
        Object I = ef6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + 1, new ku0((Object) x42Var, (Object) cv1Var2, I, (Object) trbVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void a0(Location location) {
        byte b;
        s12 s12Var = this.b;
        if (s12Var == null || s12Var.Z1 == null) {
            return;
        }
        f0(location);
        ef6 ef6Var = this.L;
        if (ef6Var != null && (((b = this.p0) == 7 || b == 8) && !this.m0)) {
            ef6Var.L(this.j0);
        }
        getLocationController().n(location, this.V);
        this.V = false;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.n5));
        hashSet.add(Integer.valueOf(xrb.a7));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.Ji));
        hashSet.add(Integer.valueOf(xrb.fj));
        hashSet.add(Integer.valueOf(xrb.ij));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
    }

    public final /* synthetic */ void b0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    public final /* synthetic */ void c0() {
        Activity parentActivity;
        if (!this.c0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.c0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        ef6 ef6Var = this.L;
        s12 s12Var = this.b;
        if (checkSelfPermission != 0) {
            String[] strArr = (!s12Var.I1 || s12Var.w4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.T = true;
            if (ef6Var != null) {
                ef6Var.O(this.U, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !s12Var.I1 || s12Var.w4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.T = true;
        if (ef6Var != null) {
            ef6Var.O(this.U, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, lq7.n3);
    }

    public final void d0() {
        zc zcVar;
        fu fuVar;
        dm5 dm5Var;
        if (this.F == null || (zcVar = this.K) == null || (fuVar = this.M) == null) {
            return;
        }
        byte b = 0;
        ub9 L = fuVar.L(0);
        int top = L != null ? L.a.getTop() + fuVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (L == null || top >= getMeasuredHeight()) {
            if (((st) ((km2) this.F).b).getVisibility() == 0) {
                ((st) ((km2) this.F).b).setVisibility(4);
                zcVar.setVisibility(4);
                return;
            }
            return;
        }
        if (((st) ((km2) this.F).b).getVisibility() == 4) {
            ((st) ((km2) this.F).b).setVisibility(0);
            zcVar.setVisibility(0);
        }
        float f = top;
        if (this.v0 < 1.0f) {
            int[] iArr = this.w0;
            getLocationInWindow(iArr);
            f = Math.min(top, hl.V1(this.v0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, L.a.getTop()) + fuVar.getTop()) - max;
        int min = (Math.min(this.t0, fuVar.getMeasuredHeight()) + fuVar.getTop()) - max;
        this.x0 = hl.M(32.0f) + max2;
        this.y0 = min;
        this.z0 = Math.max(0, this.r0 - (getMeasuredHeight() - max));
        float f2 = max;
        zcVar.setTranslationY(f2);
        zcVar.invalidate();
        this.r.setTranslationY(max2);
        this.n.setTranslationY(-Math.max(0, this.r0 - min));
        int top2 = fuVar.getTop();
        int i = min + max;
        float f3 = (top2 + i) / 2.0f;
        float max3 = Math.max(f3, ((fuVar.getPaddingTop() + top2) + i) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.D0) {
            this.D0 = ceil;
            hl.d3(new n42(this, b));
        }
        float x = uv6.x(max + max2 + i, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = x - ceil2;
        ((st) ((km2) this.F).b).setTranslationY(f4 - f2);
        int M = ((int) (x - f2)) - hl.M(48.0f);
        if (M != this.k0) {
            this.k0 = M;
            this.P.setTranslationY(M);
        }
        int measuredHeight = ((st) ((km2) this.F).b).getMeasuredHeight() > 0 ? ((st) ((km2) this.F).b).getMeasuredHeight() : getMapContentHeight();
        int max4 = Math.max(0, (int) (measuredHeight - (i - f4)));
        int i2 = ((ceil2 << 1) - measuredHeight) + max4;
        p25 p25Var = this.E;
        if (p25Var != null) {
            int i3 = this.E0;
            if (i2 == i3 && max4 == this.F0) {
                return;
            }
            if (i3 < 0) {
                dm5Var = getMapTarget();
            } else if (ceil2 != this.C0) {
                p25Var.d();
                dm5Var = (dm5) this.E.d().b;
            } else {
                dm5Var = null;
            }
            this.C0 = ceil2;
            this.E0 = i2;
            this.F0 = max4;
            this.E.n(0, hl.M(6.0f) + i2, 0, hl.M(6.0f) + max4);
            if (dm5Var != null) {
                this.E.h(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(dm5Var));
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.y4;
        ef6 ef6Var = this.L;
        if (i == i3) {
            this.U = false;
            this.T = false;
            e0();
            if (ef6Var != null) {
                ef6Var.O(this.U, this.T);
            }
            p25 p25Var = this.E;
            if (p25Var != null) {
                try {
                    p25Var.k(true);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        } else if (i == lq7.z4) {
            this.U = true;
            this.T = false;
            if (ef6Var != null) {
                ef6Var.O(true, false);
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

    public final void e0() {
        x42 x42Var;
        s12 s12Var = this.b;
        if (!s12Var.I1) {
            Location lastLocation = getLastLocation();
            this.i0 = lastLocation;
            f0(lastLocation);
            return;
        }
        byte b = 2;
        if (s12Var.x4 != null) {
            hl.d3(new n42(this, b));
            return;
        }
        if (this.U) {
            hl.d3(new n42(this, (byte) 8));
            return;
        }
        File file = s12Var.w4;
        boolean z = s12Var.v4;
        if (file != null) {
            if (!z) {
                x42Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    hl.d3(new gy1(x42Var, fArr, (byte) 18));
                    return;
                }
                Location lastLocation2 = x42Var.getLastLocation();
                x42Var.i0 = lastLocation2;
                x42Var.f0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        hl.d3(new sna(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        x42Var = this;
        Location lastLocation22 = x42Var.getLastLocation();
        x42Var.i0 = lastLocation22;
        x42Var.f0(lastLocation22);
    }

    @Override // k12
    public final boolean f() {
        return true;
    }

    public final void f0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.i0 = location2;
            p25 p25Var = this.E;
            ef6 ef6Var = this.L;
            if (p25Var == null) {
                ef6Var.M(location2);
                return;
            }
            dm5 dm5Var = new dm5(location.getLatitude(), location.getLongitude());
            if (ef6Var != null) {
                ef6Var.M(this.i0);
            }
            if (this.m0) {
                return;
            }
            this.j0 = new Location(location);
            if (this.n0) {
                this.E.b(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLng(dm5Var));
                return;
            }
            this.n0 = true;
            this.E.h(((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(dm5Var, this.E.e() - 4.0f));
        }
    }

    public final void g0(double d, double d2) {
        vl5 newCameraUpdateLatLngZoom;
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
            dm5 dm5Var = new dm5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(dm5Var, this.E.f());
            } else {
                newCameraUpdateLatLngZoom = ((o8f) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(dm5Var, this.E.e() - 4.0f);
            }
            this.G = newCameraUpdateLatLngZoom;
            this.E.h(newCameraUpdateLatLngZoom);
            ef6 ef6Var = this.L;
            if (d == 0.0d || d2 == 0.0d) {
                ef6Var.M(this.i0);
            } else {
                ef6Var.L(this.j0);
            }
            ef6Var.H();
            this.M.z0(0, 1, null);
            this.l0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.m0 = true;
        }
    }

    @Override // k12
    public int getButtonsHideOffset() {
        return hl.M(56.0f);
    }

    @Override // k12
    public int getCurrentItemTop() {
        fu fuVar = this.M;
        if (fuVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        ba9 ba9Var = (ba9) fuVar.L(0);
        return hl.M(56.0f) + (ba9Var != null ? Math.max((int) ba9Var.a.getY(), 0) : 0);
    }

    @Override // k12
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
    }

    @Override // k12
    public int getListTopPadding() {
        return this.M.getPaddingTop();
    }

    @Override // k12
    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        t00 t00Var = new t00(this, (byte) 3);
        arrayList.add(new xsb(this.K, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        int i = xrb.A5;
        fu fuVar = this.M;
        arrayList.add(new xsb(fuVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        r7 r7Var = this.x;
        arrayList.add(new xsb(r7Var != null ? r7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.j5));
        int i2 = xrb.nj;
        ImageView imageView = this.n;
        arrayList.add(new xsb(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        int i3 = xrb.oj;
        arrayList.add(new xsb(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        int i4 = xrb.lj;
        r7 r7Var2 = this.r;
        arrayList.add(new xsb(r7Var2, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, i4));
        arrayList.add(new xsb(r7Var2, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(r7Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.jj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.kj));
        arrayList.add(new xsb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.pj));
        arrayList.add(new xsb(fuVar, 393216, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.ej));
        arrayList.add(new xsb(fuVar, 393216, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.hj));
        arrayList.add(new xsb(fuVar, 393248, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.dj));
        arrayList.add(new xsb(fuVar, 393248, new Class[]{t8a.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.gj));
        arrayList.add(new xsb(fuVar, 196608, new Class[]{sf6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wsb) null, xrb.Hi));
        return arrayList;
    }

    public final void h0() {
        zc zcVar;
        if (this.F == null || (zcVar = this.K) == null) {
            return;
        }
        fu fuVar = this.M;
        ub9 L = fuVar.L(0);
        if (L != null) {
            L.a.getTop();
        } else {
            zcVar.getMeasuredHeight();
        }
        int i = this.s0;
        if (i < 0) {
            int M = hl.M(66.0f);
            byte b = this.p0;
            i = (b == 1 || b == 7 || b == 8) ? hl.M(66.0f) + M : M;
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
        d0();
    }

    public final void i0() {
        boolean z = this.d0;
        LinearLayout linearLayout = this.s;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.f0;
        ra9 ra9Var = this.N;
        if (!z2) {
            ra9Var.setEmptyView(linearLayout);
        } else {
            ra9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    @Override // k12
    public final int j() {
        return 1;
    }

    public final void j0() {
        if (this.F == null || this.K == null || getMeasuredHeight() == 0) {
            return;
        }
        fu fuVar = this.M;
        ub9 L = fuVar.L(0);
        if (L != null) {
            View view = L.a;
            int bottom = view.getBottom();
            ef6 ef6Var = this.L;
            int b = ef6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.s0 = bottom - view.getBottom();
                    break;
                }
                if (ef6Var.d(i) != 11) {
                    ub9 L2 = fuVar.L(i);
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
            int M = hl.M(66.0f);
            byte b2 = this.p0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? hl.M(66.0f) + M : M;
        }
        int measuredHeight = (fuVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(hl.M(120.0f), measuredHeight - fuVar.getPaddingTop());
        if (measuredHeight2 == this.r0 && max == this.q0) {
            return;
        }
        this.r0 = measuredHeight2;
        this.q0 = max;
        hl.d3(new n42(this, (byte) 3));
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
        lq7.e().n(this, lq7.y4);
        lq7.e().n(this, lq7.z4);
        this.y = true;
        zc zcVar = this.K;
        if (zcVar != null) {
            zcVar.invalidate();
        }
        try {
            p25 p25Var = this.E;
            if (p25Var != null) {
                p25Var.k(false);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        am5 am5Var = this.F;
        if (am5Var != null) {
            ((st) ((km2) am5Var).b).setTranslationY((-hl.q.y) * 3);
        }
        try {
            am5 am5Var2 = this.F;
            if (am5Var2 != null) {
                ((km2) am5Var2).z();
            }
        } catch (Exception unused) {
        }
        try {
            am5 am5Var3 = this.F;
            if (am5Var3 != null) {
                ((km2) am5Var3).y();
                this.F = null;
            }
        } catch (Exception unused2) {
        }
        ef6 ef6Var = this.L;
        if (ef6Var != null) {
            ef6Var.F();
        }
        v42 v42Var = this.O;
        if (v42Var != null) {
            v42Var.F();
        }
        s12 s12Var = this.b;
        s12Var.U2.o(true);
        s12Var.U2.t().removeView(this.x);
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
        h0();
    }

    @Override // k12
    public final void u() {
        this.x.setVisibility(8);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            P();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        r7 r7Var = this.x;
        if (r7Var != null) {
            try {
                if (r7Var.getSearchField() != null) {
                    r7Var.getSearchField().setCursorColor(xrb.v0(xrb.j5, this.a));
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
        }
    }

    @Override // k12
    public final void y() {
        s12 s12Var = this.b;
        this.L.U = (s12Var == null || s12Var.d) ? false : true;
    }

    @Override // k12
    public final void z(int i, boolean z) {
        if (z) {
            this.L.U = false;
        }
    }
}
