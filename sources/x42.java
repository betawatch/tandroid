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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x42 extends g12 implements tue, ss7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public boolean F0;
    public boolean G0;
    public boolean H0;
    public v42 I0;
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
    public final woa Q;
    public int Q0;
    public boolean R;
    public int R0;
    public lo6 S;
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
    public p55 b0;
    public int b1;
    public gn5 c0;
    public int c1;
    public bn5 d0;
    public int d1;
    public float e0;
    public boolean f0;
    public final View g0;
    public final ke h0;
    public final wg6 i0;
    public final pv j0;
    public final rb9 k0;
    public final u42 l0;
    public final ImageView m0;
    public final u22 n0;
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

    public x42(s12 s12Var, Context context, final wue wueVar, boolean z) {
        super(s12Var, wueVar, context);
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
        int M = pm.M(120.0f);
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
        pm.b0();
        s12 s12Var2 = this.d;
        e eVar = s12Var2.n1;
        final wu1 wu1Var = eVar instanceof wu1 ? (wu1) eVar : null;
        long j0 = s12Var2.j0();
        this.t0 = j0;
        if (this.d.S0) {
            this.J0 = (byte) 7;
            i = 7;
        } else if (!z || wu1Var == null || wu1Var.h != null || wu1Var.f8() || iif.D(wu1Var.h())) {
            this.J0 = (byte) 0;
            i = 0;
        } else {
            this.J0 = (byte) 1;
            i = 1;
        }
        ws7.e().b(this, ws7.E4);
        ws7.e().b(this, ws7.F4);
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        wg6 wg6Var = this.i0;
        if (wg6Var != null) {
            wg6Var.F();
        }
        u42 u42Var = this.l0;
        if (u42Var != null) {
            u42Var.F();
        }
        this.r0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        woa a = this.d.k2.E().a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new n30(this, (byte) 3);
        this.Q = a;
        a.setVisibility(8);
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        a.setContentDescription(rf6.M0(2131745365, null));
        EditTextBoldCursor searchField = a.getSearchField();
        int i2 = ave.d5;
        bwe.X(searchField, i2, wueVar);
        bwe.v(searchField, i2, wueVar);
        bwe.D(searchField, ave.Ge, wueVar);
        new FrameLayout.LayoutParams(-1, pm.M(21.0f)).gravity = 83;
        ke keVar = new ke((byte) 11, context, (Object) this);
        this.h0 = keVar;
        keVar.setWillNotDraw(false);
        View view = new View(context);
        this.g0 = view;
        view.setBackgroundDrawable(new ac1(ave.B0().o()));
        t7 t7Var = new t7(context, null, 0, ave.u0(ave.dj, this.c), false, wueVar);
        this.N = t7Var;
        t7Var.setClickable(true);
        t7Var.setSubMenuOpenSide(2);
        t7Var.setAdditionalXOffset(pm.M(10.0f));
        t7Var.setAdditionalYOffset(-pm.M(10.0f));
        t7Var.d(2, R.drawable.msg_map, null, rf6.M0(2131748296, null), true, false, wueVar);
        t7Var.d(3, R.drawable.msg_satellite, null, rf6.M0(2131745477, null), true, false, wueVar);
        t7Var.d(4, R.drawable.msg_hybrid, null, rf6.M0(2131748917, null), true, false, wueVar);
        t7Var.setContentDescription(rf6.M0(2131754834, null));
        int M2 = pm.M(40.0f);
        int i3 = ave.fj;
        int u0 = ave.u0(i3, this.c);
        int i4 = ave.gj;
        rq9 g0 = ave.g0(M2, u0, ave.u0(i4, this.c));
        u8i.a(t7Var);
        t7Var.setTranslationZ(pm.M(2.0f));
        jk jkVar = yqf.a;
        t7Var.setOutlineProvider(jkVar);
        xve M3 = bwe.M(i3);
        xve M4 = bwe.M(i4);
        t7Var.setBackground(g0);
        bwe.j(t7Var, g0, M3, M4, wueVar);
        t7Var.setIcon(R.drawable.msg_map_type);
        keVar.addView(t7Var, g2i.d(40, 40.0f, 53, 0.0f, 12.0f, 12.0f, 0.0f));
        t7Var.setOnClickListener(new d81(this, (byte) 13));
        t7Var.setDelegate(new m42(this));
        ImageView imageView = new ImageView(context);
        this.M = imageView;
        rq9 g02 = ave.g0(pm.M(40.0f), ave.u0(i3, this.c), ave.u0(i4, this.c));
        u8i.a(imageView);
        imageView.setTranslationZ(pm.M(2.0f));
        imageView.setOutlineProvider(jkVar);
        xve M5 = bwe.M(i3);
        xve M6 = bwe.M(i4);
        imageView.setBackground(g02);
        bwe.j(imageView, g02, M5, M6, wueVar);
        imageView.setImageResource(R.drawable.msg_current_location);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        int i5 = ave.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i5, wueVar, mode);
        imageView.setTag(Integer.valueOf(i5));
        imageView.setContentDescription(rf6.M0(2131754826, null));
        keVar.addView(imageView, g2i.d(40, 40.0f, 85, 0.0f, 0.0f, 12.0f, 12.0f));
        imageView.setOnClickListener(new sc1((Object) this, (Object) wueVar, (byte) 10));
        LinearLayout linearLayout = new LinearLayout(context);
        this.O = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, pm.M(160.0f), 0, 0);
        linearLayout.setVisibility(8);
        addView(linearLayout, g2i.c(-1.0f, -1));
        linearLayout.setOnTouchListener(new n42((byte) 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(R.drawable.location_empty);
        bwe.s(imageView2, ave.Q5, wueVar, mode);
        linearLayout.addView(imageView2, g2i.o(-2, -2));
        TextView textView = new TextView(context);
        int i6 = ave.R5;
        bwe.X(textView, i6, wueVar);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        os2.q(17.0f, 1, 2131747715, textView, null);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.P = l;
        bwe.X(l, i6, wueVar);
        l.setGravity(17);
        l.setTextSize(1, 15.0f);
        l.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        linearLayout.addView(l, g2i.t(-2, -2, 17, 0, 6, 0, 0));
        pv pvVar = new pv(this, context, wueVar, (byte) 9);
        this.j0 = pvVar;
        setBlur3Capture(pvVar);
        this.n = true;
        pvVar.setClipToPadding(false);
        wg6 wg6Var2 = new wg6(context, i, j0, true, wueVar, this.d.S0, false, false);
        this.i0 = wg6Var2;
        pvVar.setAdapter(wg6Var2);
        s12 s12Var3 = this.d;
        wg6Var2.a0 = s12Var3 != null && (s12Var3.L0 || s12Var3.T0);
        pvVar.setItemAnimator(null);
        wg6Var2.O(this.r0, this.q0);
        pvVar.setVerticalScrollBarEnabled(false);
        pvVar.z1();
        u22 u22Var = new u22(this, pvVar);
        this.n0 = u22Var;
        pvVar.setLayoutManager(u22Var);
        addView(pvVar, g2i.e(-1, -1, 51));
        pvVar.setOnScrollListener(new t42(this, b));
        pvVar.setOnItemClickListener(new fb9(this) { // from class: o42
            public final /* synthetic */ x42 b;

            {
                this.b = this;
            }

            @Override // fb9
            public final void f(int i7, View view2) {
                byte b2 = b;
                wue wueVar2 = wueVar;
                wu1 wu1Var2 = wu1Var;
                x42 x42Var = this.b;
                switch (b2) {
                    case 0:
                        x42Var.n0(wu1Var2, wueVar2, i7);
                        break;
                    default:
                        x42Var.j0(wu1Var2, wueVar2, i7);
                        break;
                }
            }
        });
        wg6Var2.P(this.K0);
        addView(keVar, indexOfChild(pvVar), g2i.e(-1, -1, 51));
        gn5 onCreateMapView = ((wii) a.j()).onCreateMapView(context);
        this.c0 = onCreateMapView;
        hm2 hm2Var = (hm2) onCreateMapView;
        hm2Var.c = new m42(this);
        hm2Var.d = new o11((Object) this, (Object) wueVar, (byte) 24);
        new Thread(new p42(this, onCreateMapView, b)).start();
        ImageView imageView3 = new ImageView(context);
        this.m0 = imageView3;
        imageView3.setImageResource(R.drawable.map_pin2);
        keVar.addView(imageView3, g2i.e(28, 48, 49));
        rb9 rb9Var = new rb9(context, wueVar);
        this.k0 = rb9Var;
        rb9Var.setSections(true);
        rb9Var.setClipToPadding(false);
        rb9Var.setVisibility(8);
        rb9Var.setLayoutManager(new l86(1, false));
        u42 u42Var2 = new u42(this, context, wueVar, this.d.S0);
        this.l0 = u42Var2;
        u42Var2.n = new m42(this);
        rb9Var.setItemAnimator(null);
        addView(rb9Var, g2i.e(-1, -1, 51));
        a(rb9Var);
        if (this.d.K4 != null) {
            this.S = new lo6(new l42(this, (byte) 9));
        }
        final byte b2 = 1;
        rb9Var.setOnScrollListener(new t42(this, b2));
        rb9Var.setOnItemClickListener(new fb9(this) { // from class: o42
            public final /* synthetic */ x42 b;

            {
                this.b = this;
            }

            @Override // fb9
            public final void f(int i7, View view2) {
                byte b22 = b2;
                wue wueVar2 = wueVar;
                wu1 wu1Var2 = wu1Var;
                x42 x42Var = this.b;
                switch (b22) {
                    case 0:
                        x42Var.n0(wu1Var2, wueVar2, i7);
                        break;
                    default:
                        x42Var.j0(wu1Var2, wueVar2, i7);
                        break;
                }
            }
        });
        x0();
    }

    private int getBottomInset() {
        g0();
        return pm.Y1(0.0f, getDefaultBottomInset(), getMinBottomInset());
    }

    private int getBottomRoom() {
        return this.f - this.h;
    }

    private int getDefaultBottomInset() {
        if (!g0()) {
            return getMinBottomInset();
        }
        return pm.M(8.0f) + getBottomRoom();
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

    private ih6 getLocationController() {
        return this.d.n1.getLocationController();
    }

    private int getMapContentHeight() {
        return pm.M(10.0f) + this.L0 + this.b1;
    }

    private int getMapExtraTop() {
        return pm.M(8.0f) + this.d.W.c;
    }

    private jn5 getMapTarget() {
        Location location;
        if (this.G0 && (location = this.D0) != null) {
            return new jn5(location.getLatitude(), this.D0.getLongitude());
        }
        Location location2 = this.C0;
        if (location2 != null) {
            return new jn5(location2.getLatitude(), this.C0.getLongitude());
        }
        return null;
    }

    private gg7 getMessagesController() {
        return this.d.n1.getMessagesController();
    }

    private int getMinBottomInset() {
        return g0() ? getDefaultBottomInset() : Math.min(getBottomRoom(), this.d.W.e);
    }

    private Activity getParentActivity() {
        e eVar;
        s12 s12Var = this.d;
        if (s12Var == null || (eVar = s12Var.n1) == null) {
            return null;
        }
        return eVar.getParentActivity();
    }

    private zhf getUserConfig() {
        return this.d.n1.getUserConfig();
    }

    @Override // g12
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

    @Override // g12
    public final void B() {
        this.V = false;
        y0();
    }

    @Override // g12
    public final void G() {
        s12 s12Var = this.d;
        this.i0.X = (s12Var == null || s12Var.J) ? false : true;
    }

    @Override // g12
    public final void H(boolean z) {
        if (z) {
            this.i0.X = false;
        }
    }

    @Override // g12
    public final void K() {
        gn5 gn5Var = this.c0;
        if (gn5Var != null && this.A0) {
            try {
                ((hm2) gn5Var).E();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        this.B0 = false;
        y0();
    }

    @Override // g12
    public final void L(int i, int i2) {
        int i3;
        s12 s12Var = this.d;
        if (s12Var.k2.Q || s12Var.B2.J() > pm.M(20.0f)) {
            s12Var.M = false;
            i3 = 0;
        } else {
            i3 = (s12Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - pm.M(52.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            s12Var.M = true;
        }
        this.j0.y1(0, i3, 0, getMinBottomInset());
        this.k0.y1(0, 0, 0, this.f);
    }

    @Override // g12
    public final void M() {
        gn5 gn5Var = this.c0;
        if (gn5Var != null && this.A0) {
            try {
                ((hm2) gn5Var).G();
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        this.B0 = true;
        y0();
    }

    @Override // g12
    public final void R(uz uzVar) {
        this.O0 = uzVar.v;
        s0();
    }

    @Override // g12
    public final void T(g12 g12Var) {
        setHeaderTitle(rf6.M0(2131744979, null));
        byte b = 1;
        if (((o2a) ((hm2) this.c0).b).getParent() == null) {
            o2a o2aVar = (o2a) ((hm2) this.c0).b;
            FrameLayout.LayoutParams e = g2i.e(-1, pm.M(10.0f) + this.K0, 51);
            ke keVar = this.h0;
            keVar.addView(o2aVar, 0, e);
            keVar.addView(this.g0, 1, g2i.c(-1.0f, -1));
        }
        this.V = true;
        gn5 gn5Var = this.c0;
        if (gn5Var != null && this.A0) {
            try {
                ((hm2) gn5Var).G();
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        this.B0 = true;
        r0();
        y0();
        p55 p55Var = this.b0;
        if (p55Var != null) {
            try {
                p55Var.k(true);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        f0();
        pm.i3(new l42(this, b), this.d.g3.Z() ? 200L : 0L);
        this.n0.g1(0, 0);
        w0();
    }

    @Override // g12
    public final void V() {
        this.j0.E0(0);
    }

    @Override // g12
    public final boolean Z() {
        return false;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.h5));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.Bi));
        hashSet.add(Integer.valueOf(ave.Xi));
        hashSet.add(Integer.valueOf(ave.aj));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
    }

    @Override // g12
    public final void b0(wr wrVar) {
        wrVar.a(this.S0);
        wrVar.d(this.R);
        wrVar.d(this.U);
        TextureView textureView = this.T;
        wrVar.d(textureView != null && textureView.isAttachedToWindow());
    }

    public final void c0(bn5 bn5Var) {
        Object obj = new Object();
        this.Y0 = obj;
        this.X0 = true;
        p55 p55Var = this.b0;
        e17 e17Var = new e17(this, obj, false, (byte) 15);
        nw3 nw3Var = p55Var.a;
        dig digVar = ((m55) bn5Var).a;
        bn3 bn3Var = new bn3((Object) e17Var, (byte) 9);
        nw3Var.getClass();
        try {
            z6i.i(digVar, "CameraUpdate must not be null.");
            mjh mjhVar = (mjh) nw3Var.b;
            jo5 jo5Var = (jo5) digVar.a;
            nig nigVar = new nig(bn3Var);
            Parcel R = mjhVar.R();
            hug.c(R, jo5Var);
            hug.c(R, nigVar);
            mjhVar.V(R, 6);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void d0() {
        ke keVar;
        if (this.c0 == null || (keVar = this.h0) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) keVar.getLayoutParams();
        if (layoutParams != null) {
            int i = layoutParams.height;
            int i2 = this.L0;
            if (i != i2) {
                layoutParams.height = i2;
                keVar.setLayoutParams(layoutParams);
            }
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((o2a) ((hm2) this.c0).b).getLayoutParams();
        if (layoutParams2 != null && layoutParams2.height != getMapContentHeight() - this.Z0) {
            layoutParams2.height = getMapContentHeight() - this.Z0;
            ((o2a) ((hm2) this.c0).b).setLayoutParams(layoutParams2);
        }
        this.i0.P(this.K0);
        pv pvVar = this.j0;
        rc9 N = pvVar.N(0);
        if (N != null) {
            View view = N.a;
            if (view.getLayoutParams() != null && view.getLayoutParams().height != this.K0) {
                view.getLayoutParams().height = this.K0;
                view.requestLayout();
            }
        }
        u22 u22Var = this.n0;
        u22Var.M = 0;
        u22Var.o1();
        pvVar.requestLayout();
        w0();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.E4;
        wg6 wg6Var = this.i0;
        int i4 = 0;
        if (i == i3) {
            this.r0 = false;
            this.q0 = false;
            t0();
            if (wg6Var != null) {
                wg6Var.O(this.r0, this.q0);
            }
            p55 p55Var = this.b0;
            if (p55Var != null) {
                try {
                    p55Var.k(true);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        } else if (i == ws7.F4) {
            this.r0 = true;
            this.q0 = false;
            if (wg6Var != null) {
                wg6Var.O(true, false);
            }
        }
        f0();
        if (this.T0) {
            this.d.getClass();
        } else {
            i4 = 8;
        }
        this.Q.setVisibility(i4);
    }

    public final void e0() {
        t7 t7Var = this.N;
        if (t7Var != null) {
            t7Var.setIconColor(ave.u0(ave.dj, this.c));
            this.N.J(ave.u0(ave.A8, this.c));
            this.N.P(ave.u0(ave.z8, this.c), true);
            this.N.P(ave.u0(ave.y8, this.c), false);
        }
        if (this.b0 != null) {
            boolean z = ave.I.o() || pm.B(ave.u0(ave.X5, this.c)) < 0.721f;
            boolean z2 = this.o0;
            if (z) {
                if (z2) {
                    return;
                }
                this.o0 = true;
                this.b0.i(((wii) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
                return;
            }
            if (z2) {
                this.o0 = false;
                this.b0.i(null);
            }
        }
    }

    @Override // g12
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        h(canvas, rectF, this.O, false);
        ke keVar = this.h0;
        if (keVar != null && keVar.getVisibility() == 0 && keVar.getAlpha() > 0.0f) {
            float x = keVar.getX();
            float y = keVar.getY();
            float measuredWidth = x + keVar.getMeasuredWidth();
            float measuredHeight = (keVar.getMeasuredHeight() + y) - this.S0;
            if (measuredHeight > y && rectF.intersects(x, y, measuredWidth, measuredHeight)) {
                canvas.save();
                canvas.clipRect(x, y, measuredWidth, measuredHeight);
                int u0 = ave.u0(ave.b5, this.c);
                Paint paint = this.W;
                paint.setColor(u0);
                canvas2 = canvas;
                canvas2.drawRect(x, y, measuredWidth, measuredHeight, paint);
                if (!this.R) {
                    gn5 gn5Var = this.c0;
                    o2a o2aVar = gn5Var != null ? (o2a) ((hm2) gn5Var).b : null;
                    if (o2aVar != null && o2aVar.getParent() == keVar && o2aVar.getVisibility() == 0 && o2aVar.getAlpha() > 0.0f) {
                        TextureView textureView = this.T;
                        if ((textureView != null && textureView.isAttachedToWindow()) || this.U) {
                            h(canvas2, rectF, o2aVar, false);
                        } else if (this.S != null) {
                            float x2 = o2aVar.getX() + x;
                            float y2 = o2aVar.getY() + y;
                            float x3 = o2aVar.getX() + x + o2aVar.getWidth();
                            float y3 = o2aVar.getY() + y + o2aVar.getHeight();
                            RectF rectF2 = this.a0;
                            rectF2.set(x2, y2, x3, y3);
                            this.S.a(canvas2, rectF2, o2aVar.getAlpha());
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
        if (getMeasuredHeight() == 0 || this.c0 == null) {
            return;
        }
        int N0 = this.d.N0();
        pv pvVar = this.j0;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pvVar.getLayoutParams();
        layoutParams.topMargin = N0;
        pvVar.setLayoutParams(layoutParams);
        ke keVar = this.h0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) keVar.getLayoutParams();
        layoutParams2.topMargin = 0;
        layoutParams2.height = this.L0;
        keVar.setLayoutParams(layoutParams2);
        rb9 rb9Var = this.k0;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) rb9Var.getLayoutParams();
        layoutParams3.topMargin = N0;
        rb9Var.setLayoutParams(layoutParams3);
        int i = this.K0;
        wg6 wg6Var = this.i0;
        wg6Var.P(i);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ((o2a) ((hm2) this.c0).b).getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = pm.M(10.0f) + this.L0;
            ((o2a) ((hm2) this.c0).b).setLayoutParams(layoutParams4);
        }
        wg6Var.f();
        w0();
    }

    public final boolean g0() {
        p02 p02Var = this.d.E2;
        return (p02Var == null || p02Var.getVisibility() == 8) ? false : true;
    }

    @Override // g12
    public int getButtonsHideOffset() {
        return pm.M(56.0f);
    }

    @Override // g12
    public int getCurrentItemTop() {
        pv pvVar = this.j0;
        if (pvVar.getChildCount() <= 0) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        bb9 bb9Var = (bb9) pvVar.N(0);
        return pm.M(56.0f) + (bb9Var != null ? Math.max((int) bb9Var.a.getY(), 0) : 0);
    }

    @Override // g12
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override // g12
    public int getListTopPadding() {
        return this.j0.getPaddingTop();
    }

    @Override // g12
    public int getSheetTopMoveDelta() {
        return pm.M(11.0f);
    }

    @Override // g12
    public ArrayList<dwe> getThemeDescriptions() {
        ArrayList<dwe> arrayList = new ArrayList<>();
        q20 q20Var = new q20(this, (byte) 3);
        arrayList.add(new dwe(this.h0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        int i = ave.u5;
        pv pvVar = this.j0;
        arrayList.add(new dwe(pvVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        woa woaVar = this.Q;
        arrayList.add(new dwe(woaVar != null ? woaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.d5));
        int i2 = ave.fj;
        ImageView imageView = this.M;
        arrayList.add(new dwe(imageView, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.gj;
        arrayList.add(new dwe(imageView, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        int i4 = ave.dj;
        t7 t7Var = this.N;
        arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, i4));
        arrayList.add(new dwe(t7Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(t7Var, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.bj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.cj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.hj));
        arrayList.add(new dwe(pvVar, 393216, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Wi));
        arrayList.add(new dwe(pvVar, 393216, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Zi));
        arrayList.add(new dwe(pvVar, 393248, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Vi));
        arrayList.add(new dwe(pvVar, 393248, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Yi));
        arrayList.add(new dwe(pvVar, 196608, new Class[]{jh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.zi));
        return arrayList;
    }

    public final void h0(p55 p55Var) {
        PackageManager packageManager;
        this.b0 = p55Var;
        l42 l42Var = new l42(this, (byte) 4);
        nw3 nw3Var = p55Var.a;
        dz4 dz4Var = new dz4((Object) l42Var, (byte) 9);
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            nig nigVar = new nig(dz4Var, (char) 0);
            Parcel R = mjhVar.R();
            hug.c(R, nigVar);
            mjhVar.V(R, 42);
            if (ave.I.o() || pm.B(ave.u0(ave.X5, this.c)) < 0.721f) {
                this.o0 = true;
                this.b0.i(((wii) a.j()).loadRawResourceStyle(a.b, R.raw.mapstyle_night));
            }
            if (this.b0 != null) {
                Location location = new Location("network");
                this.D0 = location;
                location.setLatitude(20.659322d);
                this.D0.setLongitude(-11.40625d);
                try {
                    this.b0.k(true);
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                this.b0.g().E();
                this.b0.g().F();
                this.b0.g().D();
                this.b0.l(new m42(this));
                p55 p55Var2 = this.b0;
                byte b = 5;
                l42 l42Var2 = new l42(this, b);
                nw3 nw3Var2 = p55Var2.a;
                dz4 dz4Var2 = new dz4((Object) l42Var2, (byte) 7);
                nw3Var2.getClass();
                try {
                    mjh mjhVar2 = (mjh) nw3Var2.b;
                    nig nigVar2 = new nig(dz4Var2, (byte) 0, false);
                    Parcel R2 = mjhVar2.R();
                    hug.c(R2, nigVar2);
                    mjhVar2.V(R2, 99);
                    p55 p55Var3 = this.b0;
                    r42 r42Var = new r42(this, (byte) 1);
                    nw3 nw3Var3 = p55Var3.a;
                    dz4 dz4Var3 = new dz4(r42Var, b);
                    nw3Var3.getClass();
                    try {
                        mjh mjhVar3 = (mjh) nw3Var3.b;
                        nig nigVar3 = new nig(dz4Var3, (byte) 0);
                        Parcel R3 = mjhVar3.R();
                        hug.c(R3, nigVar3);
                        mjhVar3.V(R3, 36);
                        this.b0.m(new zw1((byte) 10));
                        t0();
                        pm.i3(new l42(this, (byte) 6), 200L);
                        if (this.p0 && getParentActivity() != null) {
                            this.p0 = false;
                            Activity parentActivity = getParentActivity();
                            if (parentActivity != null && (packageManager = parentActivity.getPackageManager()) != null && !packageManager.hasSystemFeature("android.hardware.location.gps")) {
                                return;
                            }
                            try {
                                if (!((LocationManager) a.b.getSystemService("location")).isProviderEnabled("gps")) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getParentActivity());
                                    int i = ave.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, ave.u0(i, this.c), null);
                                    alertDialog$Builder.m(i, this.c);
                                    alertDialog$Builder.a.X = rf6.M0(2131749189, null);
                                    alertDialog$Builder.j(rf6.M0(2131751729, null), new m42(this));
                                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                    alertDialog$Builder.o();
                                }
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                            }
                        }
                        w0();
                    } catch (RemoteException e3) {
                        scg.j(e3);
                    }
                } catch (RemoteException e4) {
                    scg.j(e4);
                }
            }
        } catch (RemoteException e5) {
            scg.j(e5);
        }
    }

    public final void i0(gn5 gn5Var) {
        if (this.c0 == null || getParentActivity() == null) {
            return;
        }
        try {
            ((hm2) gn5Var).B();
            ((wii) a.j()).initializeMaps(a.b);
            ((hm2) this.c0).t(new r42(this, (byte) 0));
            this.A0 = true;
            if (this.B0) {
                ((hm2) this.c0).G();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // g12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.h0);
        gn5 gn5Var = this.c0;
        arrayList.add(gn5Var != null ? (o2a) ((hm2) gn5Var).b : null);
        arrayList.add(this.g0);
        arrayList.add(this.m0);
        super.j(arrayList);
        arrayList.add(this.k0);
    }

    public final void j0(wu1 wu1Var, wue wueVar, int i) {
        mgc H = this.l0.H(i);
        if (H != null) {
            byte b = this.J0;
            s12 s12Var = this.d;
            if (b != 7) {
                s12Var.k2.y(true);
                lyb lybVar = H.geo;
                v0(lybVar.lat, lybVar._long);
            } else if (this.I0 != null) {
                if (wu1Var != null && wu1Var.f8()) {
                    sk.I(getParentActivity(), wu1Var.a(), new q42(this, H, (byte) 0), wueVar);
                } else {
                    this.I0.c(H, this.J0, true, 0, 0L);
                    s12Var.V(true);
                }
            }
        }
    }

    @Override // g12
    public final boolean k() {
        return true;
    }

    public final /* synthetic */ void k0(wue wueVar) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null && parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
            sk.A(getParentActivity()).show();
            return;
        }
        if (this.C0 == null || this.b0 == null) {
            return;
        }
        int i = ave.ej;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.M;
        bwe.s(imageView, i, wueVar, mode);
        imageView.setTag(Integer.valueOf(i));
        this.i0.L(null);
        this.G0 = false;
        c0(((wii) a.j()).newCameraUpdateLatLng(new jn5(this.C0.getLatitude(), this.C0.getLongitude())));
    }

    @Override // g12
    public final boolean l() {
        return true;
    }

    public final /* synthetic */ void l0(wu1 wu1Var, xfc xfcVar, wue wueVar, Long l) {
        if (wu1Var != null && wu1Var.f8()) {
            sk.I(getParentActivity(), wu1Var.a(), new cg((Object) this, (Object) xfcVar, (Object) l, (byte) 23), wueVar);
            return;
        }
        this.I0.c(xfcVar, this.J0, true, 0, l.longValue());
        this.d.V(true);
    }

    public final /* synthetic */ void m0(wu1 wu1Var, mgc mgcVar, wue wueVar) {
        byte b = 1;
        if (wu1Var != null && wu1Var.f8()) {
            sk.I(getParentActivity(), wu1Var.a(), new q42(this, mgcVar, b), wueVar);
        } else {
            this.I0.c(mgcVar, this.J0, true, 0, 0L);
            this.d.V(true);
        }
    }

    public final void n0(wu1 wu1Var, wue wueVar, int i) {
        x42 x42Var;
        wu1 wu1Var2;
        wue wueVar2;
        mgc mgcVar;
        mgc mgcVar2;
        wg6 wg6Var = this.i0;
        s12 s12Var = this.d;
        byte b = 1;
        byte b2 = this.J0;
        if (b2 == 7) {
            if (i == 1 && (mgcVar2 = wg6Var.Y) != null) {
                this.I0.c(mgcVar2, b2, true, 0, 0L);
                s12Var.V(true);
                return;
            } else if (i == 2 && (mgcVar = wg6Var.Z) != null) {
                this.I0.c(mgcVar, b2, true, 0, 0L);
                s12Var.V(true);
                return;
            } else {
                x42Var = this;
                wu1Var2 = wu1Var;
                wueVar2 = wueVar;
            }
        } else {
            if (i == 1) {
                if (this.I0 == null || this.D0 == null) {
                    if (this.r0) {
                        sk.A(getParentActivity()).show();
                        return;
                    }
                    return;
                } else {
                    xfc xfcVar = new xfc();
                    nyb nybVar = new nyb();
                    xfcVar.geo = nybVar;
                    nybVar.lat = pm.c0(this.D0.getLatitude());
                    xfcVar.geo._long = pm.c0(this.D0.getLongitude());
                    sk.X(s12Var.Q2, s12Var.j0(), s12Var.e0() + 1, new qv0((Object) this, (Object) wu1Var, (Object) xfcVar, (Object) wueVar, (byte) 4));
                    return;
                }
            }
            x42Var = this;
            wu1Var2 = wu1Var;
            wueVar2 = wueVar;
            if (i == 2 && b2 == 1) {
                ih6 locationController = x42Var.getLocationController();
                long j = x42Var.t0;
                if (locationController.i(j)) {
                    x42Var.getLocationController().k(j);
                    s12Var.V(true);
                    return;
                } else if (x42Var.C0 == null && x42Var.r0) {
                    sk.A(x42Var.getParentActivity()).show();
                    return;
                } else {
                    if (x42Var.I0 == null || x42Var.getParentActivity() == null || x42Var.C0 == null) {
                        return;
                    }
                    sk.B(x42Var.getParentActivity(), false, nth.D(j) ? s12Var.n1.getMessagesController().b2(Long.valueOf(j)) : null, new bg1(x42Var, b), x42Var.c).show();
                    return;
                }
            }
        }
        Object I = wg6Var.I(i);
        if (I instanceof mgc) {
            sk.X(s12Var.Q2, s12Var.j0(), s12Var.e0() + 1, new qv0((Object) x42Var, (Object) wu1Var2, I, (Object) wueVar2, (byte) 5));
        }
    }

    public final /* synthetic */ void o0(Location location) {
        byte b;
        s12 s12Var = this.d;
        if (s12Var == null || s12Var.n1 == null) {
            return;
        }
        u0(location);
        wg6 wg6Var = this.i0;
        if (wg6Var != null && (((b = this.J0) == 7 || b == 8) && !this.G0)) {
            wg6Var.L(this.D0);
        }
        getLocationController().n(location, this.s0);
        this.s0 = false;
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
            f0();
        }
    }

    public final /* synthetic */ void p0() {
        if (getParentActivity() != null) {
            try {
                getParentActivity().startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (Exception unused) {
            }
        }
    }

    public final /* synthetic */ void q0() {
        Activity parentActivity;
        if (!this.w0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.w0 = false;
        int checkSelfPermission = parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION");
        wg6 wg6Var = this.i0;
        s12 s12Var = this.d;
        if (checkSelfPermission != 0) {
            String[] strArr = (!s12Var.S0 || s12Var.B4 == null || Build.VERSION.SDK_INT < 29) ? new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"} : new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_MEDIA_LOCATION"};
            this.q0 = true;
            if (wg6Var != null) {
                wg6Var.O(this.r0, true);
            }
            parentActivity.requestPermissions(strArr, 2);
            return;
        }
        if (Build.VERSION.SDK_INT < 29 || !s12Var.S0 || s12Var.B4 == null || parentActivity.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            return;
        }
        this.q0 = true;
        if (wg6Var != null) {
            wg6Var.O(this.r0, true);
        }
        parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_MEDIA_LOCATION"}, ws7.o3);
    }

    @Override // g12
    public final int r() {
        return 1;
    }

    public final void r0() {
        SurfaceView surfaceView;
        gn5 gn5Var;
        if (this.S == null || this.c0 == null || this.U) {
            return;
        }
        TextureView textureView = this.T;
        if ((textureView == null || !textureView.isAttachedToWindow()) && (((surfaceView = this.S.d) == null || !surfaceView.isAttachedToWindow()) && this.S != null && (gn5Var = this.c0) != null)) {
            o2a o2aVar = (o2a) ((hm2) gn5Var).b;
            TextureView textureView2 = (TextureView) lo6.b(o2aVar, TextureView.class);
            this.T = textureView2;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) lo6.b(o2aVar, SurfaceView.class) : null;
            lo6 lo6Var = this.S;
            if (lo6Var.d != surfaceView2) {
                lo6Var.d = surfaceView2;
                lo6Var.c();
            }
            TextureView textureView3 = this.T;
            if (textureView3 != null && textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof w42)) {
                    this.T.setSurfaceTextureListener(new w42(this, surfaceTextureListener));
                }
            }
            if (this.T == null && surfaceView2 == null && this.b0 != null) {
                this.U = true;
                o();
            }
            y0();
        }
        TextureView textureView4 = this.T;
        if (textureView4 == null) {
            this.S.c();
        } else if (textureView4 != null) {
            TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
            if (surfaceTextureListener2 instanceof w42) {
                return;
            }
            this.T.setSurfaceTextureListener(new w42(this, surfaceTextureListener2));
        }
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
    public final void s0() {
        ke keVar;
        pv pvVar;
        int i;
        int M;
        p55 p55Var;
        jn5 jn5Var;
        if (this.c0 == null || (keVar = this.h0) == null || (pvVar = this.j0) == null) {
            return;
        }
        byte b = 0;
        rc9 N = pvVar.N(0);
        int top = N != null ? N.a.getTop() + pvVar.getTop() : ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (N == null || top >= getMeasuredHeight()) {
            if (((o2a) ((hm2) this.c0).b).getVisibility() == 0) {
                ((o2a) ((hm2) this.c0).b).setVisibility(4);
                keVar.setVisibility(4);
                y0();
                return;
            }
            return;
        }
        if (((o2a) ((hm2) this.c0).b).getVisibility() == 4) {
            ((o2a) ((hm2) this.c0).b).setVisibility(0);
            keVar.setVisibility(0);
            y0();
        }
        float f = top;
        if (this.O0 < 1.0f) {
            int[] iArr = this.P0;
            getLocationInWindow(iArr);
            f = Math.min(top, pm.Y1(this.O0, -iArr[1], top));
        }
        int max = (int) Math.max(f, -getMapExtraTop());
        int max2 = (Math.max(0, N.a.getTop()) + pvVar.getTop()) - max;
        int min = (Math.min(this.N0, pvVar.getMeasuredHeight()) + pvVar.getTop()) - max;
        this.Q0 = pm.M(32.0f) + max2;
        this.R0 = min;
        this.S0 = Math.max(0, this.L0 - (getMeasuredHeight() - max));
        float f2 = max;
        keVar.setTranslationY(f2);
        keVar.invalidate();
        this.N.setTranslationY(max2);
        this.M.setTranslationY(-Math.max(0, this.L0 - min));
        int top2 = pvVar.getTop();
        int i2 = min + max;
        float f3 = (top2 + i2) / 2.0f;
        float max3 = Math.max(f3, ((pvVar.getPaddingTop() + top2) + i2) / 2.0f);
        int ceil = (int) Math.ceil(max3 - f3);
        if (ceil != this.b1) {
            this.b1 = ceil;
            pm.h3(new l42(this, b));
        }
        float z = zo6.z(max + max2 + i2, 2.0f, max3, f3);
        int ceil2 = ((int) Math.ceil(max3)) + getMapExtraTop();
        float f4 = z - ceil2;
        if (Build.VERSION.SDK_INT < 24 && this.T == null && !this.U && this.c0 != null) {
            SurfaceView surfaceView = this.a1;
            if (surfaceView == null || surfaceView.getParent() == null) {
                this.a1 = (SurfaceView) lo6.b((o2a) ((hm2) this.c0).b, SurfaceView.class);
            }
            if (this.a1 != null) {
                i = Math.max(0, (int) Math.ceil(((pm.M(12.0f) * this.O0) + f2) - f4));
                if (i != this.Z0) {
                    this.Z0 = i;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((o2a) ((hm2) this.c0).b).getLayoutParams();
                    if (layoutParams != null && layoutParams.height != getMapContentHeight() - i) {
                        layoutParams.height = getMapContentHeight() - i;
                        ((o2a) ((hm2) this.c0).b).setLayoutParams(layoutParams);
                    }
                }
                float f5 = i;
                ((o2a) ((hm2) this.c0).b).setTranslationY((f4 + f5) - f2);
                M = ((int) (z - f2)) - pm.M(48.0f);
                if (M != this.E0) {
                    this.E0 = M;
                    this.m0.setTranslationY(M);
                }
                int mapContentHeight = i <= 0 ? getMapContentHeight() - i : ((o2a) ((hm2) this.c0).b).getMeasuredHeight() > 0 ? ((o2a) ((hm2) this.c0).b).getMeasuredHeight() : getMapContentHeight();
                int max4 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f5)));
                int i3 = (((ceil2 - i) << 1) - mapContentHeight) + max4;
                p55Var = this.b0;
                if (p55Var == null) {
                    int i4 = this.c1;
                    if (i3 == i4 && max4 == this.d1) {
                        return;
                    }
                    if (i4 < 0) {
                        jn5Var = getMapTarget();
                    } else if (ceil2 == this.W0 || this.X0) {
                        jn5Var = null;
                    } else {
                        p55Var.d();
                        jn5Var = (jn5) this.b0.d().b;
                    }
                    this.W0 = ceil2;
                    this.c1 = i3;
                    this.d1 = max4;
                    this.b0.n(0, pm.M(6.0f) + i3, 0, pm.M(6.0f) + max4);
                    if (jn5Var != null) {
                        this.b0.h(((wii) a.j()).newCameraUpdateLatLng(jn5Var));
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
        ((o2a) ((hm2) this.c0).b).setTranslationY((f4 + f52) - f2);
        M = ((int) (z - f2)) - pm.M(48.0f);
        if (M != this.E0) {
        }
        if (i <= 0) {
        }
        int max42 = Math.max(0, (int) (mapContentHeight - ((i2 - f4) - f52)));
        int i32 = (((ceil2 - i) << 1) - mapContentHeight) + max42;
        p55Var = this.b0;
        if (p55Var == null) {
        }
    }

    public void setDelegate(v42 v42Var) {
        this.I0 = v42Var;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        w0();
    }

    public final void t0() {
        x42 x42Var;
        s12 s12Var = this.d;
        if (!s12Var.S0) {
            Location lastLocation = getLastLocation();
            this.C0 = lastLocation;
            u0(lastLocation);
            return;
        }
        byte b = 2;
        if (s12Var.C4 != null) {
            pm.h3(new l42(this, b));
            return;
        }
        if (this.r0) {
            pm.h3(new l42(this, (byte) 8));
            return;
        }
        File file = s12Var.B4;
        boolean z = s12Var.A4;
        if (file != null) {
            if (!z) {
                x42Var = this;
                float[] fArr = new float[2];
                if (new ExifInterface(file.getAbsolutePath()).getLatLong(fArr)) {
                    pm.h3(new ay1(x42Var, fArr, (byte) 19));
                    return;
                }
                Location lastLocation2 = x42Var.getLastLocation();
                x42Var.C0 = lastLocation2;
                x42Var.u0(lastLocation2);
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                if (extractMetadata != null) {
                    Matcher matcher = Pattern.compile("([+\\-][0-9.]+)([+\\-][0-9.]+)").matcher(extractMetadata);
                    if (matcher.find() && matcher.groupCount() == 2) {
                        pm.h3(new mma(this, Double.parseDouble(matcher.group(1)), Double.parseDouble(matcher.group(2)), (byte) 2));
                        return;
                    }
                }
            } catch (NumberFormatException | Exception unused) {
            }
        }
        x42Var = this;
        Location lastLocation22 = x42Var.getLastLocation();
        x42Var.C0 = lastLocation22;
        x42Var.u0(lastLocation22);
    }

    public final void u0(Location location) {
        if (location != null) {
            Location location2 = new Location(location);
            this.C0 = location2;
            p55 p55Var = this.b0;
            wg6 wg6Var = this.i0;
            if (p55Var == null) {
                wg6Var.M(location2);
                return;
            }
            jn5 jn5Var = new jn5(location.getLatitude(), location.getLongitude());
            if (wg6Var != null) {
                wg6Var.M(this.C0);
            }
            if (this.G0) {
                return;
            }
            this.D0 = new Location(location);
            if (this.H0) {
                c0(((wii) a.j()).newCameraUpdateLatLng(jn5Var));
                return;
            }
            this.H0 = true;
            this.b0.h(((wii) a.j()).newCameraUpdateLatLngZoom(jn5Var, this.b0.e() - 4.0f));
        }
    }

    @Override // tue
    public final void updateColors() {
        try {
            e0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        woa woaVar = this.Q;
        if (woaVar != null) {
            try {
                if (woaVar.getSearchField() != null) {
                    woaVar.getSearchField().setCursorColor(ave.u0(ave.d5, this.c));
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    public final void v0(double d, double d2) {
        bn5 newCameraUpdateLatLngZoom;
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
            jn5 jn5Var = new jn5(d, d2);
            if (d == 0.0d || d2 == 0.0d) {
                newCameraUpdateLatLngZoom = ((wii) a.j()).newCameraUpdateLatLngZoom(jn5Var, this.b0.f());
            } else {
                newCameraUpdateLatLngZoom = ((wii) a.j()).newCameraUpdateLatLngZoom(jn5Var, this.b0.e() - 4.0f);
            }
            this.d0 = newCameraUpdateLatLngZoom;
            this.b0.h(newCameraUpdateLatLngZoom);
            wg6 wg6Var = this.i0;
            if (d == 0.0d || d2 == 0.0d) {
                wg6Var.M(this.C0);
            } else {
                wg6Var.L(this.D0);
            }
            wg6Var.H();
            this.j0.C0(0, 1, null);
            this.F0 = true;
            if (d == 0.0d || d2 == 0.0d) {
                return;
            }
            this.G0 = true;
        }
    }

    @Override // g12
    public final void w() {
        ws7.e().n(this, ws7.E4);
        ws7.e().n(this, ws7.F4);
        this.R = true;
        ke keVar = this.h0;
        if (keVar != null) {
            keVar.invalidate();
        }
        lo6 lo6Var = this.S;
        if (lo6Var != null) {
            lo6Var.i = true;
            lo6Var.g = false;
            lo6Var.f();
            lo6Var.d = null;
            lo6Var.e = null;
            lo6Var.f = null;
            this.S = null;
        }
        TextureView textureView = this.T;
        if (textureView != null && (textureView.getSurfaceTextureListener() instanceof w42)) {
            TextureView textureView2 = this.T;
            textureView2.setSurfaceTextureListener(((w42) textureView2.getSurfaceTextureListener()).a);
        }
        this.T = null;
        this.V = false;
        try {
            p55 p55Var = this.b0;
            if (p55Var != null) {
                p55Var.k(false);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        gn5 gn5Var = this.c0;
        s12 s12Var = this.d;
        if (gn5Var != null) {
            ((o2a) ((hm2) gn5Var).b).setTranslationY((-s12Var.b.getHeight()) * 3);
        }
        try {
            gn5 gn5Var2 = this.c0;
            if (gn5Var2 != null) {
                ((hm2) gn5Var2).E();
            }
        } catch (Exception unused) {
        }
        try {
            gn5 gn5Var3 = this.c0;
            if (gn5Var3 != null) {
                ((hm2) gn5Var3).C();
                this.c0 = null;
            }
        } catch (Exception unused2) {
        }
        wg6 wg6Var = this.i0;
        if (wg6Var != null) {
            wg6Var.F();
        }
        u42 u42Var = this.l0;
        if (u42Var != null) {
            u42Var.F();
        }
        s12Var.k2.y(true);
        s12Var.k2.E().removeView(this.Q);
    }

    public final void w0() {
        ke keVar;
        if (this.c0 == null || (keVar = this.h0) == null) {
            return;
        }
        pv pvVar = this.j0;
        rc9 N = pvVar.N(0);
        if (N != null) {
            N.a.getTop();
        } else {
            keVar.getMeasuredHeight();
        }
        int i = this.M0;
        if (i < 0) {
            int M = pm.M(66.0f);
            byte b = this.J0;
            i = (b == 1 || b == 7 || b == 8) ? pm.M(66.0f) + M : M;
        }
        int measuredHeight = (pvVar.getMeasuredHeight() - getBottomInset()) - i;
        this.N0 = measuredHeight;
        if (N != null) {
            int bottom = measuredHeight - N.a.getBottom();
            int childCount = pvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = pvVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    childAt.setTranslationY(bottom);
                }
            }
        }
        s0();
    }

    @Override // g12
    public final boolean x() {
        w();
        return false;
    }

    public final void x0() {
        boolean z = this.x0;
        LinearLayout linearLayout = this.O;
        if (!z) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean z2 = this.z0;
        rb9 rb9Var = this.k0;
        if (!z2) {
            rb9Var.setEmptyView(linearLayout);
        } else {
            rb9Var.setEmptyView(null);
            linearLayout.setVisibility(8);
        }
    }

    public final void y0() {
        gn5 gn5Var;
        ke keVar;
        lo6 lo6Var = this.S;
        if (lo6Var == null || (gn5Var = this.c0) == null) {
            return;
        }
        o2a o2aVar = (o2a) ((hm2) gn5Var).b;
        boolean z = this.T == null && !this.U && this.V && this.B0 && !this.R && (keVar = this.h0) != null && j35.f().a && keVar.getVisibility() == 0 && o2aVar.getParent() != null && o2aVar.getVisibility() == 0;
        if (lo6Var.g != z) {
            lo6Var.g = z;
            if (z) {
                lo6Var.c();
            } else {
                lo6Var.f();
            }
        }
    }

    public final void z0() {
        if (this.c0 == null || this.h0 == null || getMeasuredHeight() == 0) {
            return;
        }
        pv pvVar = this.j0;
        rc9 N = pvVar.N(0);
        if (N != null) {
            View view = N.a;
            int bottom = view.getBottom();
            wg6 wg6Var = this.i0;
            int b = wg6Var.b();
            int i = 1;
            while (true) {
                if (i >= b) {
                    this.M0 = bottom - view.getBottom();
                    break;
                }
                if (wg6Var.d(i) != 11) {
                    rc9 N2 = pvVar.N(i);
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
            int M = pm.M(66.0f);
            byte b2 = this.J0;
            i2 = (b2 == 1 || b2 == 7 || b2 == 8) ? pm.M(66.0f) + M : M;
        }
        int measuredHeight = (pvVar.getMeasuredHeight() - getDefaultBottomInset()) - i2;
        int measuredHeight2 = getMeasuredHeight() + getMapExtraTop();
        int max = Math.max(pm.M(120.0f), measuredHeight - pvVar.getPaddingTop());
        if (measuredHeight2 == this.L0 && max == this.K0) {
            return;
        }
        this.L0 = measuredHeight2;
        this.K0 = max;
        pm.h3(new l42(this, (byte) 3));
    }
}
