// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.SurfaceView;
import android.view.TextureView;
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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z72 extends g42 implements ypd, m28 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public x72 I0;
    public final byte J0;
    public int K0;
    public int L0;
    public final ImageView M;
    public int M0;
    public final t7 N;
    public int N0;
    public final LinearLayout O;
    public float O0;
    public final TextView P;
    public final int[] P0;
    public final v3b Q;
    public int Q0;
    public boolean R;
    public int R0;
    public ox6 S;
    public int S0;
    public TextureView T;
    public boolean T0;
    public boolean U;
    public float U0;
    public boolean V;
    public final gc V0;
    public final Paint W;
    public int W0;
    public boolean X0;
    public Object Y0;
    public int Z0;
    public final RectF a0;
    public SurfaceView a1;
    public lc5 b0;
    public int b1;
    public xv5 c0;
    public int c1;
    public sv5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final me h0;
    public final wp6 i0;
    public final cw j0;
    public final pn9 k0;
    public final w72 l0;
    public final ImageView m0;
    public final u52 n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public final long t0;
    public final Paint u0;
    public AnimatorSet v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public z72(s42 s42Var, Context context, final bqd bqdVar, boolean z) {
        super(s42Var, bqdVar, context);
        int i;
        this.W = new Paint();
        this.a0 = new RectF();
        this.p0 = true;
        final byte b = 0;
        this.q0 = false;
        this.r0 = false;
        this.s0 = true;
        this.u0 = new Paint();
        this.w0 = true;
        int M = an.M(120.0f);
        this.K0 = M;
        this.L0 = M;
        this.M0 = -1;
        this.N0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.O0 = 1.0f;
        this.P0 = new int[2];
        this.R0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.U0 = -1.0f;
        this.V0 = new gc(this, (byte) 6);
        this.c1 = -1;
        this.d1 = -1;
        an.b0();
        s42 s42Var2 = this.d;
        e eVar = s42Var2.n1;
        final qx1 qx1Var = eVar instanceof qx1 ? (qx1) eVar : null;
        long k0 = s42Var2.k0();
        this.t0 = k0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (!z || qx1Var == null || qx1Var.h != null || qx1Var.f8() || nee.D(qx1Var.j())) {
            this.J0 = (byte) 0;
            i = 0;
        } else {
            this.J0 = (byte) 1;
            i = 1;
        }
        q28.e().b(this, q28.E4);
        q28.e().b(this, q28.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        wp6 wp6Var = this.i0;
        if (wp6Var != null) {
            wp6Var.F();
        }
        w72 w72Var = this.l0;
        if (w72Var != null) {
            w72Var.F();
        }
        this.r0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        v3b a = this.d.k2.E().a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new h40(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        a.setContentDescription(oo6.M0(2131745398, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = fqd.d5;
        hrd.X(searchField, i2, bqdVar);
        hrd.v(searchField, i2, bqdVar);
        hrd.D(searchField, fqd.Ge, bqdVar);
        new FrameLayout.LayoutParams(-1, an.M(21.0f)).gravity = 83;
        me meVar = new me((byte) 10, context, (Object) this);
        this.h0 = meVar;
        meVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new vd1(fqd.B0().o()));
        t7 t7Var = new t7(context, null, 0, fqd.u0(fqd.dj, this.c), false, bqdVar);
        this.N = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(an.M(10.0f));
        t7Var.setAdditionalYOffset(-an.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, oo6.M0(2131748329, null), true, false, bqdVar);
        t7Var.d(3, R.drawable.msg_satellite, null, oo6.M0(2131745510, null), true, false, bqdVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, oo6.M0(2131748917, null), true, false, bqdVar);
        t7Var.setContentDescription(oo6.M0(2131754834, null));
        int M2 = an.M(40.0f);
        int i3 = fqd.fj;
        int u0 = fqd.u0(i3, this.c);
        int i4 = fqd.gj;
        f3a g0 = fqd.g0(M2, u0, fqd.u0(i4, this.c));
        y4h.a(t7Var);
        t7Var.setTranslationZ(an.M(2.0f));
        sk skVar = ume.a;
        t7Var.setOutlineProvider(skVar);
        drd M3 = hrd.M(i3);
        drd M4 = hrd.M(i4);
        t7Var.setBackground(g0);
        hrd.j(t7Var, g0, M3, M4, bqdVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        meVar.addView(t7Var, hyg.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new s91(this, (byte) 13));
        t7Var.setDelegate(new o72(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        f3a g02 = fqd.g0(an.M(40.0f), fqd.u0(i3, this.c), fqd.u0(i4, this.c));
        y4h.a(imageView);
        imageView.setTranslationZ(an.M(2.0f));
        imageView.setOutlineProvider(skVar);
        drd M5 = hrd.M(i3);
        drd M6 = hrd.M(i4);
        imageView.setBackground(g02);
        hrd.j(imageView, g02, M5, M6, bqdVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = fqd.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i5, bqdVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(oo6.M0(2131754826, null));
        meVar.addView(imageView, hyg.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new oe1((Object) this, (Object) bqdVar, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, an.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, hyg.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new p72((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        hrd.s(imageView2, fqd.Q5, bqdVar, mode);
        linearLayout.addView(imageView2, hyg.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = fqd.R5;
        hrd.X(textView, i6, bqdVar);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        rw2.q(17.0f, 1, 2131747748, textView, null);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = l;
        hrd.X(l, i6, bqdVar);
        l.setGravity(17);
        l.setTextSize(1, 15.0f);
        l.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        linearLayout.addView(l, hyg.t(-2, -2, 17, 0, 6, 0, 0));
        cw cwVar = new cw(this, context, bqdVar, (byte) 9);
        this.j0 = cwVar;
        setBlur3Capture(cwVar);
        this.n = true;
        cwVar.setClipToPadding(false);
        wp6 wp6Var2 = new wp6(context, i, k0, true, bqdVar, this.d.S0, false, false);
        this.i0 = wp6Var2;
        cwVar.setAdapter(wp6Var2);
        s42 s42Var3 = this.d;
        wp6Var2.a0 = s42Var3 != null && (s42Var3.L0 || s42Var3.T0);
        cwVar.setItemAnimator(null);
        wp6Var2.O(this.r0, this.q0);
        cwVar.setVerticalScrollBarEnabled(false);
        cwVar.z1();
        u52 u52Var = new u52(this, cwVar);
        this.n0 = u52Var;
        cwVar.setLayoutManager(u52Var);
        addView(cwVar, hyg.e(-1, -1, 51));
        cwVar.setOnScrollListener(new v72(this, b));
        cwVar.setOnItemClickListener(new dn9(this) { // from class: q72
            public final /* synthetic */ z72 b;

            {
                this.b = this;
            }

            @Override // dn9
            public final void e(int i7, View view2) {
                byte b2 = b;
                bqd bqdVar2 = bqdVar;
                qx1 qx1Var2 = qx1Var;
                z72 z72Var = this.b;
                switch (b2) {
                    case 0:
                        z72Var.o0(qx1Var2, bqdVar2, i7);
                        break;
                    default:
                        z72Var.k0(qx1Var2, bqdVar2, i7);
                        break;
                }
            }
        });
        wp6Var2.P(this.K0);
        addView(meVar, indexOfChild(cwVar), hyg.e(-1, -1, 51));
        xv5 onCreateMapView = ((jgg) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        iq2 iq2Var = (iq2) onCreateMapView;
        iq2Var.c = new o72(this);
        iq2Var.d = new z21((Object) this, (Object) bqdVar, (byte) 24);
        new Thread(new r72(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        meVar.addView(imageView3, hyg.e(28, 48, 49));
        pn9 pn9Var = new pn9(context, bqdVar);
        this.k0 = pn9Var;
        pn9Var.setSections(true);
        pn9Var.setClipToPadding(false);
        pn9Var.setVisibility(8);
        pn9Var.setLayoutManager(new vh6(1, false));
        w72 w72Var2 = new w72(this, context, bqdVar, this.d.S0);
        this.l0 = w72Var2;
        w72Var2.n = new o72(this);
        pn9Var.setItemAnimator(null);
        addView(pn9Var, hyg.e(-1, -1, 51));
        a(pn9Var);
        if (this.d.K4 != null) {
            this.S = new ox6(new n72(this, (byte) 9));
        }
        final byte b2 = 1;
        pn9Var.setOnScrollListener(new v72(this, b2));
        pn9Var.setOnItemClickListener(new dn9(this) { // from class: q72
            public final /* synthetic */ z72 b;

            {
                this.b = this;
            }

            @Override // dn9
            public final void e(int i7, View view2) {
                byte b22 = b2;
                bqd bqdVar2 = bqdVar;
                qx1 qx1Var2 = qx1Var;
                z72 z72Var = this.b;
                switch (b22) {
                    case 0:
                        z72Var.o0(qx1Var2, bqdVar2, i7);
                        break;
                    default:
                        z72Var.k0(qx1Var2, bqdVar2, i7);
                        break;
                }
            }
        });
        y0();
    }

    private int getBottomInset() {
        h0();
        return an.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!h0()) {
            return getMinBottomInset();
        }
        return an.M(8.0f) + getBottomRoom();
    }

    private Location getLastLocation() {
        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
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

    private jq6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return an.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return an.M(8.0f) + this.d.W.c;
    }

    private aw5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new aw5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new aw5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private wp7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        return h0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        s42 s42Var = this.d;
        if (s42Var == null || (eVar = s42Var.n1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private aee getUserConfig() {
        return this.d.n1.getUserConfig();
    }

    @Override // g42
    public final void A(boolean z) {
        int i;
        this.T0 = z;
        if (z) {
            this.d.getClass();
            i = 0;
        } else {
            i = 8;
        }
        this.Q.setVisibility(i);
    }

    public final void A0() {
        if (this.c0 == null || this.h0 == null || getMeasuredHeight() == 0) {
            return;
        }
        cw cwVar = this.j0;
        qo9 N = cwVar.N(0);
        if (N != null) {
            View view = N.a;
            int bottom = view.getBottom();
            wp6 wp6Var = this.i0;
            int b = wp6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.M0 = bottom - view.getBottom();
                    break;
                }
                if (wp6Var.d(i) != 11) {
                    qo9 N2 = cwVar.N(i);
                    if (N2 == null) {
                        break;
                    } else {
                        bottom = Math.max(bottom, N2.a.getBottom());
                    }
                }
                i++;
            }
        }
        int i2 = this.M0;
        if (i2 < 0) {
            int M = an.M(66.0f);
            byte b2 = this.J0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? an.M(66.0f) + M : M;
        }
        int measuredHeight = (cwVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(an.M(120.0f), measuredHeight - cwVar.getPaddingTop());
        if (measuredHeight2 == this.L0 && max == this.K0) {
            return;
        }
        this.L0 = measuredHeight2;
        this.K0 = max;
        an.h3(new n72(this, (byte) 3));
    }

    @Override // g42
    public final void B() {
        this.V = false;
        z0();
    }

    @Override // g42
    public final void G() {
        s42 s42Var = this.d;
        this.i0.X = (s42Var == null || s42Var.J) ? false : true;
    }

    @Override // g42
    public final void H(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override // g42
    public final void K() {
        xv5 xv5Var = this.c0;
        if (xv5Var != null && this.A0) {
            try {
                ((iq2) xv5Var).y();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        this.B0 = false;
        z0();
    }

    @Override // g42
    public final void L(int i, int i2) {
        int i3;
        s42 s42Var = this.d;
        if (s42Var.k2.Q || s42Var.B2.J() > an.M(20.0f)) {
            s42Var.M = false;
            i3 = 0;
        } else {
            i3 = (s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            s42Var.M = true;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override // g42
    public final void M() {
        xv5 xv5Var = this.c0;
        if (xv5Var != null && this.A0) {
            try {
                ((iq2) xv5Var).z();
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        this.B0 = true;
        z0();
    }

    @Override // g42
    public final void R(n00 n00Var) {
        this.O0 = n00Var.v;
        t0();
    }

    @Override // g42
    public final void T(g42 g42Var) {
        setHeaderTitle(oo6.M0(2131745012, null));
        byte b = 1;
        if (((qfa) ((iq2) this.c0).b).getParent() == null) {
            qfa qfaVar = (qfa) ((iq2) this.c0).b;
            FrameLayout.LayoutParams e = hyg.e(-1, an.M(10.0f) + this.K0, 51);
            me meVar = this.h0;
            meVar.addView(qfaVar, 0, e);
            meVar.addView(this.g0, 1, hyg.c(-1.0f, -1));
        }
        this.V = true;
        xv5 xv5Var = this.c0;
        if (xv5Var != null && this.A0) {
            try {
                ((iq2) xv5Var).z();
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        this.B0 = true;
        s0();
        z0();
        lc5 lc5Var = this.b0;
        if (lc5Var != null) {
            try {
                lc5Var.k(true);
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
        g0();
        an.i3(new n72(this, b), this.d.g3.I() ? 200L : 0L);
        this.n0.g1(0, 0);
        x0();
    }

    @Override // g42
    public final void V() {
        this.j0.E0(0);
    }

    @Override // g42
    public final boolean Z() {
        return false;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.h5));
        hashSet.add(Integer.valueOf(fqd.U6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.Bi));
        hashSet.add(Integer.valueOf(fqd.Xi));
        hashSet.add(Integer.valueOf(fqd.aj));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
    }

    @Override // g42
    public final void b0(hs hsVar) {
        hsVar.a(this.S0);
        hsVar.d(this.R);
        hsVar.d(this.U);
        TextureView textureView = this.T;
        hsVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(sv5 sv5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        lc5 lc5Var = this.b0;
        rl2 rl2Var = new rl2(this, obj, (byte) 14);
        ts4 ts4Var = lc5Var.a;
        mm0 mm0Var = ((hc5) sv5Var).a;
        jc5 jc5Var = new jc5(rl2Var, (byte) 0);
        ts4Var.getClass();
        try {
            t2h.i(mm0Var, "CameraUpdate must not be null.");
            hgg hggVar = (hgg) ts4Var.b;
            ax5 ax5Var = mm0Var.a;
            iff iffVar = new iff(jc5Var);
            Parcel R = hggVar.R();
            brf.c(R, ax5Var);
            brf.c(R, iffVar);
            hggVar.V(R, 6);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void d0() {
        me meVar;
        if (this.c0 == null || (meVar = this.h0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) meVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.L0;
            if (i != i2) {
                layoutParams.height = i2;
                meVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((qfa) ((iq2) this.c0).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
            layoutParams2.height = getMapContentHeight() - this.Z0;
            ((qfa) ((iq2) this.c0).b).setLayoutParams(layoutParams2);
        }
        this.i0.P(this.K0);
        cw cwVar = this.j0;
        qo9 N = cwVar.N(0);
        if (N != null) {
            View view = N.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                view.getLayoutParams().height = this.K0;
                view.requestLayout();
            }
        }
        u52 u52Var = this.n0;
        u52Var.M = 0;
        u52Var.o1();
        cwVar.requestLayout();
        x0();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.E4;
        wp6 wp6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            u0();
            if (wp6Var != null) {
                wp6Var.O(this.r0, this.q0);
            }
            lc5 lc5Var = this.b0;
            if (lc5Var != null) {
                try {
                    lc5Var.k(true);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        } else if (i == q28.F4) {
            this.r0 = true;
            this.q0 = false;
            if (wp6Var != null) {
                wp6Var.O(true, false);
            }
        }
        g0();
        if (this.T0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
    }

    @Override // g42
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.O, false);
        me meVar = this.h0;
        if (meVar != null && meVar.getVisibility() == 0 && meVar.getAlpha() > 0.0f) {
            float x = meVar.getX();
            float y = meVar.getY();
            float measuredWidth = x + meVar.getMeasuredWidth();
            float measuredHeight = (meVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = fqd.u0(fqd.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    xv5 xv5Var = this.c0;
                    qfa qfaVar = xv5Var != null ? (qfa) ((iq2) xv5Var).b : null;
                    if (qfaVar != null && qfaVar.getParent() == meVar && qfaVar.getVisibility() == 0 && qfaVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, qfaVar, false);
                        } else if (this.S != null) {
                            float x2 = qfaVar.getX() + x;
                            float y2 = qfaVar.getY() + y;
                            float x3 = qfaVar.getX() + x + qfaVar.getWidth();
                            float y3 = qfaVar.getY() + y + qfaVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, qfaVar.getAlpha());
                        }
                    }
                    h(canvas2, rectF, this.g0, false);
                    h(canvas2, rectF, this.m0, false);
                }
                canvas2.restore();
                h(canvas2, rectF, this.j0, false);
                h(canvas2, rectF, this.k0, false);
            }
        }
        canvas2 = canvas;
        h(canvas2, rectF, this.j0, false);
        h(canvas2, rectF, this.k0, false);
    }

    public final void f0() {
        t7 t7Var = this.N;
        if (t7Var != null) {
            t7Var.setIconColor(fqd.u0(fqd.dj, this.c));
            this.N.I(fqd.u0(fqd.A8, this.c));
            this.N.O(fqd.u0(fqd.z8, this.c), true);
            this.N.O(fqd.u0(fqd.y8, this.c), false);
        }
        if (this.b0 != null) {
            boolean z = fqd.I.o() || an.B(fqd.u0(fqd.X5, this.c)) < 0.721f;
            boolean z2 = this.o0;
            if (z) {
                if (z2) {
                    return;
                }
                this.o0 = true;
                this.b0.i(((jgg) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    public final void g0() {
        if (getMeasuredHeight() == 0 || this.c0 == null) {
            return;
        }
        int N0 = this.d.N0();
        cw cwVar = this.j0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cwVar.getLayoutParams();
        layoutParams.topMargin = N0;
        cwVar.setLayoutParams(layoutParams);
        me meVar = this.h0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) meVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.L0;
        meVar.setLayoutParams(layoutParams2);
        pn9 pn9Var = this.k0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) pn9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        pn9Var.setLayoutParams(layoutParams3);
        int i = this.K0;
        wp6 wp6Var = this.i0;
        wp6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((qfa) ((iq2) this.c0).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = an.M(10.0f) + this.L0;
            ((qfa) ((iq2) this.c0).b).setLayoutParams(layoutParams4);
        }
        wp6Var.f();
        x0();
    }

    @Override // g42
    public int getButtonsHideOffset() {
        return an.M(56.0f);
    }

    @Override // g42
    public int getCurrentItemTop() {
        cw cwVar = this.j0;
        if (cwVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        zm9 zm9Var = (zm9) cwVar.N(0);
        return an.M(56.0f) + (zm9Var != null ? Math.max((int) zm9Var.a.getY(), 0) : 0);
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override // g42
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override // g42
    public int getSheetTopMoveDelta() {
        return an.M(11.0f);
    }

    @Override // g42
    public ArrayList<jrd> getThemeDescriptions() {
        ArrayList<jrd> arrayList = new ArrayList<>();
        k30 k30Var = new k30(this, (byte) 3);
        arrayList.add(new jrd(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b5));
        int i = fqd.u5;
        cw cwVar = this.j0;
        arrayList.add(new jrd(cwVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        v3b v3bVar = this.Q;
        arrayList.add(new jrd(v3bVar != null ? v3bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.d5));
        int i2 = fqd.fj;
        ImageView imageView = this.M;
        arrayList.add(new jrd(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        int i3 = fqd.gj;
        arrayList.add(new jrd(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i3));
        int i4 = fqd.dj;
        t7 t7Var = this.N;
        arrayList.add(new jrd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, i4));
        arrayList.add(new jrd(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i3));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.bj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.cj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.hj));
        arrayList.add(new jrd(cwVar, 393216, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Wi));
        arrayList.add(new jrd(cwVar, 393216, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Zi));
        arrayList.add(new jrd(cwVar, 393248, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Vi));
        arrayList.add(new jrd(cwVar, 393248, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Yi));
        arrayList.add(new jrd(cwVar, 196608, new Class[]{kq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ird) null, fqd.zi));
        return arrayList;
    }

    public final boolean h0() {
        m32 m32Var = this.d.E2;
        return (m32Var == null || m32Var.getVisibility() == 8) ? false : true;
    }

    public final void i0(lc5 lc5Var) {
        PackageManager packageManager;
        this.b0 = lc5Var;
        n72 n72Var = new n72(this, (byte) 4);
        ts4 ts4Var = lc5Var.a;
        s55 s55Var = new s55((Object) n72Var, (byte) 9);
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            iff iffVar = new iff(s55Var, (char) 0);
            Parcel R = hggVar.R();
            brf.c(R, iffVar);
            hggVar.V(R, 42);
            if (fqd.I.o() || an.B(fqd.u0(fqd.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((jgg) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                this.b0.g().b0();
                this.b0.g().c0();
                this.b0.g().Z();
                this.b0.l(new o72(this));
                lc5 lc5Var2 = this.b0;
                byte b = 5;
                n72 n72Var2 = new n72(this, b);
                ts4 ts4Var2 = lc5Var2.a;
                s55 s55Var2 = new s55((Object) n72Var2, (byte) 7);
                ts4Var2.getClass();
                try {
                    hgg hggVar2 = (hgg) ts4Var2.b;
                    iff iffVar2 = new iff(s55Var2, (byte) 0, false);
                    Parcel R2 = hggVar2.R();
                    brf.c(R2, iffVar2);
                    hggVar2.V(R2, 99);
                    lc5 lc5Var3 = this.b0;
                    t72 t72Var = new t72(this, (byte) 1);
                    ts4 ts4Var3 = lc5Var3.a;
                    s55 s55Var3 = new s55(t72Var, b);
                    ts4Var3.getClass();
                    try {
                        hgg hggVar3 = (hgg) ts4Var3.b;
                        iff iffVar3 = new iff(s55Var3, (byte) 0);
                        Parcel R3 = hggVar3.R();
                        brf.c(R3, iffVar3);
                        hggVar3.V(R3, 36);
                        this.b0.m(new tz1((byte) 10));
                        u0();
                        an.i3(new n72(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = fqd.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, fqd.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.X = oo6.M0(2131749189, null);
                                    alertDialog$Builder.j(oo6.M0(2131751729, null), new o72(this));
                                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                            }
                        }
                        x0();
                    } catch (RemoteException e3) {
                        j9f.j(e3);
                    }
                } catch (RemoteException e4) {
                    j9f.j(e4);
                }
            }
        } catch (RemoteException e5) {
            j9f.j(e5);
        }
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.h0);
        xv5 xv5Var = this.c0;
        arrayList.add(xv5Var != null ? (qfa) ((iq2) xv5Var).b : null);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(xv5 xv5Var) {
        if (this.c0 == null || getParentActivity() == null) {
            return;
        }
        try {
            ((iq2) xv5Var).t();
            ((jgg) a.j()).initializeMaps(a.b);
            ((iq2) this.c0).l(new t72(this, (byte) 0));
            this.A0 = true;
            if (this.B0) {
                ((iq2) this.c0).z();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // g42
    public final boolean k() {
        return true;
    }

    public final void k0(qx1 qx1Var, bqd bqdVar, int i) {
        TLRPC.TL_messageMediaVenue H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            s42 s42Var = this.d;
            if (b != 7) {
                s42Var.k2.y(true);
                TLRPC.GeoPoint geoPoint = H.geo;
                w0(geoPoint.lat, geoPoint._long);
            } else if (this.I0 != null) {
                if (qx1Var != null && qx1Var.f8()) {
                    dl.I(getParentActivity(), qx1Var.a(), new s72(this, H, (byte) 0), bqdVar);
                } else {
                    this.I0.b(H, this.J0, true, 0, 0L);
                    s42Var.V(true);
                }
            }
        }
    }

    @Override // g42
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(bqd bqdVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            dl.A(getParentActivity()).show();
            return;
        }
        if (this.C0 == null || this.b0 == null) {
            return;
        }
        int i = fqd.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.M;
        hrd.s(imageView, i, bqdVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.i0.L(null);
        this.G0 = false;
        c0(((jgg) a.j()).newCameraUpdateLatLng(new aw5(this.C0.getLatitude(), this.C0.getLongitude())));
    }

    public final /* synthetic */ void m0(qx1 qx1Var, TLRPC.TL_messageMediaGeo tL_messageMediaGeo, bqd bqdVar, Long l) {
        if (qx1Var != null && qx1Var.f8()) {
            dl.I(getParentActivity(), qx1Var.a(), new dg((Object) this, (Object) tL_messageMediaGeo, (Object) l, (byte) 23), bqdVar);
            return;
        }
        this.I0.b(tL_messageMediaGeo, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final /* synthetic */ void n0(qx1 qx1Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, bqd bqdVar) {
        byte b = 1;
        if (qx1Var != null && qx1Var.f8()) {
            dl.I(getParentActivity(), qx1Var.a(), new s72(this, tL_messageMediaVenue, b), bqdVar);
        } else {
            this.I0.b(tL_messageMediaVenue, this.J0, true, 0, 0L);
            this.d.V(true);
        }
    }

    public final void o0(qx1 qx1Var, bqd bqdVar, int i) {
        z72 z72Var;
        qx1 qx1Var2;
        bqd bqdVar2;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
        TLRPC.TL_messageMediaVenue tL_messageMediaVenue2;
        wp6 wp6Var = this.i0;
        s42 s42Var = this.d;
        byte b = 1;
        byte b2 = this.J0;
        if (b2 == 7) {
            if (i == 1 && (tL_messageMediaVenue2 = wp6Var.Y) != null) {
                this.I0.b(tL_messageMediaVenue2, b2, true, 0, 0L);
                s42Var.V(true);
                return;
            } else if (i == 2 && (tL_messageMediaVenue = wp6Var.Z) != null) {
                this.I0.b(tL_messageMediaVenue, b2, true, 0, 0L);
                s42Var.V(true);
                return;
            } else {
                z72Var = this;
                qx1Var2 = qx1Var;
                bqdVar2 = bqdVar;
            }
        } else {
            if (i == 1) {
                if (this.I0 == null || this.D0 == null) {
                    if (this.r0) {
                        dl.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                    tL_messageMediaGeo.geo = tL_geoPoint;
                    tL_geoPoint.lat = an.c0(this.D0.getLatitude());
                    tL_messageMediaGeo.geo._long = an.c0(this.D0.getLongitude());
                    dl.X(s42Var.Q2, s42Var.k0(), s42Var.f0() + 1, new bx0((Object) this, (Object) qx1Var, (Object) tL_messageMediaGeo, (Object) bqdVar, (byte) 4));
                    return;
                }
            }
            z72Var = this;
            qx1Var2 = qx1Var;
            bqdVar2 = bqdVar;
            if (i == 2 && b2 == 1) {
                jq6 locationController = z72Var.getLocationController();
                long j = z72Var.t0;
                if (locationController.i(j)) {
                    z72Var.getLocationController().k(j);
                    s42Var.V(true);
                    return;
                } else if (z72Var.C0 == null && z72Var.r0) {
                    dl.A(z72Var.getParentActivity()).show();
                    return;
                } else {
                    if (z72Var.I0 == null || z72Var.getParentActivity() == null || z72Var.C0 == null) {
                        return;
                    }
                    dl.B(z72Var.getParentActivity(), false, cm3.D(j) ? s42Var.n1.getMessagesController().b2(Long.valueOf(j)) : null, new xh1(z72Var, b), z72Var.c).show();
                    return;
                }
            }
        }
        Object I = wp6Var.I(i);
        if (I instanceof TLRPC.TL_messageMediaVenue) {
            dl.X(s42Var.Q2, s42Var.k0(), s42Var.f0() + 1, new bx0((Object) z72Var, (Object) qx1Var2, I, (Object) bqdVar2, (byte) 5));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.V0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.V0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            g0();
        }
    }

    public final /* synthetic */ void p0(Location location) {
        byte b;
        s42 s42Var = this.d;
        if (s42Var == null || s42Var.n1 == null) {
            return;
        }
        v0(location);
        wp6 wp6Var = this.i0;
        if (wp6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
            wp6Var.L(this.D0);
        }
        getLocationController().n(location, this.s0);
        this.s0 = false;
    }

    public final /* synthetic */ void q0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    @Override // g42
    public final int r() {
        return 1;
    }

    public final /* synthetic */ void r0() {
        Activity parentActivity;
        if (!this.w0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.w0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        wp6 wp6Var = this.i0;
        s42 s42Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!s42Var.S0 || s42Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.q0 = true;
            if (wp6Var != null) {
                wp6Var.O(this.r0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !s42Var.S0 || s42Var.B4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.q0 = true;
        if (wp6Var != null) {
            wp6Var.O(this.r0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, q28.o3);
    }

    public final void s0() {
        SurfaceView surfaceView;
        xv5 xv5Var;
        if (this.S == null || this.c0 == null || this.U) {
            return;
        }
        TextureView textureView = this.T;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (xv5Var = this.c0) != null)) {
            qfa qfaVar = (qfa) ((iq2) xv5Var).b;
            TextureView textureView2 = (TextureView) ox6.b(qfaVar, TextureView.class);
            this.T = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) ox6.b(qfaVar, SurfaceView.class) : null;
            ox6 ox6Var = this.S;
            if (ox6Var.d != surfaceView2) {
                ox6Var.d = surfaceView2;
                ox6Var.c();
            }
            TextureView textureView3 = this.T;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof y72)) {
                    this.T.setSurfaceTextureListener(new y72(this, surfaceTextureListener));
                }
            }
            if (this.T == null && surfaceView2 == null && this.b0 != null) {
                this.U = true;
                o();
            }
            z0();
        }
        TextureView textureView4 = this.T;
        if (textureView4 == null) {
            this.S.c();
        } else if (textureView4 != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (surfaceTextureListener2 instanceof y72) {
                return;
            }
            this.T.setSurfaceTextureListener(new y72(this, surfaceTextureListener2));
        }
    }

    public void setDelegate(x72 x72Var) {
        this.I0 = x72Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        x0();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0() {
        me meVar;
        cw cwVar;
        int i;
        int M;
        lc5 lc5Var;
        aw5 aw5Var;
        if (this.c0 == null || (meVar = this.h0) == null || (cwVar = this.j0) == null) {
            return;
        }
        byte b = 0;
        qo9 N = cwVar.N(0);
        int top = N != null ? N.a.getTop() + cwVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (N == null || top >= getMeasuredHeight()) {
            if (((qfa) ((iq2) this.c0).b).getVisibility() == 0) {
                ((qfa) ((iq2) this.c0).b).setVisibility(4);
                meVar.setVisibility(4);
                z0();
                return;
            }
            return;
        }
        if (((qfa) ((iq2) this.c0).b).getVisibility() == 4) {
            ((qfa) ((iq2) this.c0).b).setVisibility(0);
            meVar.setVisibility(0);
            z0();
        }
        float f = top;
        if (this.O0 < 1.0f) {
            int[] iArr = this.P0;
            getLocationInWindow(iArr);
            f = Math.min(top, an.Y1(this.O0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, N.a.getTop()) + cwVar.getTop()) - max;
        int min = (Math.min(this.N0, cwVar.getMeasuredHeight()) + cwVar.getTop()) - max;
        this.Q0 = an.M(32.0f) + max2;
        this.R0 = min;
        this.S0 = Math.max(0, this.L0 - (getMeasuredHeight() - max));
        float f2 = max;
        meVar.setTranslationY(f2);
        meVar.invalidate();
        this.N.setTranslationY(max2);
        this.M.setTranslationY(-Math.max(0, this.L0 - min));
        int top2 = cwVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((cwVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.b1) {
            this.b1 = ceil;
            an.h3(new n72(this, b));
        }
        float y = cz6.y(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = y - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.T == null && !this.U && this.c0 != null) {
            SurfaceView surfaceView = this.a1;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.a1 = (SurfaceView) ox6.b((qfa) ((iq2) this.c0).b, SurfaceView.class);
            }
            if (this.a1 != null) {
                i = Math.max(0, (int) Math.ceil(((an.M(12.0f) * this.O0) + f2) - f4));
                if (i != this.Z0) {
                    this.Z0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((qfa) ((iq2) this.c0).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((qfa) ((iq2) this.c0).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((qfa) ((iq2) this.c0).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (y - f2)) - an.M(48.0f);
                if (M != this.E0) {
                    this.E0 = M;
                    this.m0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((qfa) ((iq2) this.c0).b).getMeasuredHeight() > 0 ? ((qfa) ((iq2) this.c0).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                lc5Var = this.b0;
                if (lc5Var == null) {
                    int i4 = this.c1;
                    if (i3 == i4 && max4 == this.d1) {
                        return;
                    }
                    if (i4 < 0) {
                        aw5Var = getMapTarget();
                    } else if (ceil2 == this.W0 || this.X0) {
                        aw5Var = null;
                    } else {
                        lc5Var.d();
                        aw5Var = (aw5) this.b0.d().b;
                    }
                    this.W0 = ceil2;
                    this.c1 = i3;
                    this.d1 = max4;
                    this.b0.n(0, an.M(6.0f) + i3, 0, an.M(6.0f) + max4);
                    if (aw5Var != null) {
                        this.b0.h(((jgg) a.j()).newCameraUpdateLatLng(aw5Var));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        i = 0;
        if (i != this.Z0) {
        }
        float f52 = i;
        ((qfa) ((iq2) this.c0).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (y - f2)) - an.M(48.0f);
        if (M != this.E0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        lc5Var = this.b0;
        if (lc5Var == null) {
        }
    }

    public final void u0() {
        z72 z72Var;
        s42 s42Var = this.d;
        if (!s42Var.S0) {
            Location lastLocation = getLastLocation();
            this.C0 = lastLocation;
            v0(lastLocation);
            return;
        }
        byte b = 2;
        if (s42Var.C4 != null) {
            an.h3(new n72(this, b));
            return;
        }
        if (this.r0) {
            an.h3(new n72(this, (byte) 8));
            return;
        }
        File file = s42Var.B4;
        boolean z = s42Var.A4;
        if (file != null) {
            if (!z) {
                z72Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    an.h3(new u02(z72Var, fArr, (byte) 19));
                    return;
                }
                Location lastLocation2 = z72Var.getLastLocation();
                z72Var.C0 = lastLocation2;
                z72Var.v0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        an.h3(new m1b(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        z72Var = this;
        Location lastLocation22 = z72Var.getLastLocation();
        z72Var.C0 = lastLocation22;
        z72Var.v0(lastLocation22);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            f0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        v3b v3bVar = this.Q;
        if (v3bVar != null) {
            try {
                if (v3bVar.getSearchField() != null) {
                    v3bVar.getSearchField().setCursorColor(fqd.u0(fqd.d5, this.c));
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
    }

    public final void v0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            lc5 lc5Var = this.b0;
            wp6 wp6Var = this.i0;
            if (lc5Var == null) {
                wp6Var.M(location2);
                return;
            }
            aw5 aw5Var = new aw5(location.getLatitude(), location.getLongitude());
            if (wp6Var != null) {
                wp6Var.M(this.C0);
            }
            if (this.G0) {
                return;
            }
            this.D0 = new Location(location);
            if (this.H0) {
                c0(((jgg) a.j()).newCameraUpdateLatLng(aw5Var));
                return;
            }
            this.H0 = true;
            this.b0.h(((jgg) a.j()).newCameraUpdateLatLngZoom(aw5Var, this.b0.e() - 4.0f));
        }
    }

    @Override // g42
    public final void w() {
        q28.e().n(this, q28.E4);
        q28.e().n(this, q28.F4);
        this.R = true;
        me meVar = this.h0;
        if (meVar != null) {
            meVar.invalidate();
        }
        ox6 ox6Var = this.S;
        if (ox6Var != null) {
            ox6Var.i = true;
            ox6Var.g = false;
            ox6Var.f();
            ox6Var.d = null;
            ox6Var.e = null;
            ox6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof y72)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((y72) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            lc5 lc5Var = this.b0;
            if (lc5Var != null) {
                lc5Var.k(false);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        xv5 xv5Var = this.c0;
        s42 s42Var = this.d;
        if (xv5Var != null) {
            ((qfa) ((iq2) xv5Var).b).setTranslationY((-s42Var.b.getHeight()) * 3);
        }
        try {
            xv5 xv5Var2 = this.c0;
            if (xv5Var2 != null) {
                ((iq2) xv5Var2).y();
            }
        } catch (Exception unused) {
        }
        try {
            xv5 xv5Var3 = this.c0;
            if (xv5Var3 != null) {
                ((iq2) xv5Var3).v();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        wp6 wp6Var = this.i0;
        if (wp6Var != null) {
            wp6Var.F();
        }
        w72 w72Var = this.l0;
        if (w72Var != null) {
            w72Var.F();
        }
        s42Var.k2.y(true);
        s42Var.k2.E().removeView(this.Q);
    }

    public final void w0(double d, double d2) {
        sv5 newCameraUpdateLatLngZoom;
        if (this.b0 != null) {
            if (d == 0.0d || d2 == 0.0d) {
                Location location = new Location("");
                this.C0 = location;
                location.reset();
                this.C0.setLatitude(d);
                this.C0.setLongitude(d2);
            } else {
                Location location2 = new Location("");
                this.D0 = location2;
                location2.reset();
                this.D0.setLatitude(d);
                this.D0.setLongitude(d2);
            }
            aw5 aw5Var = new aw5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((jgg) a.j()).newCameraUpdateLatLngZoom(aw5Var, this.b0.f());
            } else {
                newCameraUpdateLatLngZoom = ((jgg) a.j()).newCameraUpdateLatLngZoom(aw5Var, this.b0.e() - 4.0f);
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            wp6 wp6Var = this.i0;
            if (d == 0.0d || d2 == 0.0d) {
                wp6Var.M(this.C0);
            } else {
                wp6Var.L(this.D0);
            }
            wp6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.G0 = true;
        }
    }

    @Override // g42
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        me meVar;
        if (this.c0 == null || (meVar = this.h0) == null) {
            return;
        }
        cw cwVar = this.j0;
        qo9 N = cwVar.N(0);
        if (N != null) {
            N.a.getTop();
        } else {
            meVar.getMeasuredHeight();
        }
        int i = this.M0;
        if (i < 0) {
            int M = an.M(66.0f);
            byte b = this.J0;
            i = (b == 1 || b == 7 || b == 8) ? an.M(66.0f) + M : M;
        }
        int measuredHeight = (cwVar.getMeasuredHeight() - getBottomInset()) - i;
        this.N0 = measuredHeight;
        if (N != null) {
            int bottom = measuredHeight - N.a.getBottom();
            int childCount = cwVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cwVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        t0();
    }

    public final void y0() {
        boolean z = this.x0;
        LinearLayout linearLayout = this.O;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.z0;
        pn9 pn9Var = this.k0;
        if (!z2) {
            pn9Var.setEmptyView(linearLayout);
        } else {
            pn9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void z0() {
        xv5 xv5Var;
        me meVar;
        ox6 ox6Var = this.S;
        if (ox6Var == null || (xv5Var = this.c0) == null) {
            return;
        }
        qfa qfaVar = (qfa) ((iq2) xv5Var).b;
        boolean z = this.T == null && !this.U && this.V && this.B0 && !this.R && (meVar = this.h0) != null && da5.f().a && meVar.getVisibility() == 0 && qfaVar.getParent() != null && qfaVar.getVisibility() == 0;
        if (ox6Var.g != z) {
            ox6Var.g = z;
            if (z) {
                ox6Var.c();
            } else {
                ox6Var.f();
            }
        }
    }
}
