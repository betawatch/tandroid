// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class vg6 extends e implements ss7 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public xp2 F0;
    public o55 G0;
    public boolean H;
    public boolean H0;
    public p55 I;
    public zm5 I0;
    public bn5 J;
    public gg6 J0;
    public gn5 K;
    public ypb K0;
    public bn5 L;
    public ypb L0;
    public boolean M;
    public z77 M0;
    public float N;
    public boolean N0;
    public oj3 O;
    public boolean O0;
    public double P;
    public rg6 P0;
    public boolean Q;
    public final byte Q0;
    public a29 R;
    public int R0;
    public c6 S;
    public pg6 S0;
    public ng6 T;
    public hg6 T0;
    public pv U;
    public og6 U0;
    public rb9 V;
    public qa5 V0;
    public u42 W;
    public r9c W0;
    public View X;
    public boolean X0;
    public l86 Y;
    public boolean Y0;
    public woa Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public cn0 c0;
    public woa d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public lo6 h0;
    public final RectF i0;
    public final Paint j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public TextView n;
    public boolean n0;
    public boolean o0;
    public long p0;
    public boolean q0;
    public woa r;
    public final ArrayList r0;
    public wj5 s;
    public final bm6 s0;
    public long t0;
    public boolean u0;
    public AnimatorSet v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    public vg6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.d0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Paint();
        this.m0 = true;
        this.n0 = false;
        this.o0 = true;
        this.q0 = true;
        this.r0 = new ArrayList();
        this.s0 = new bm6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (pm.q.x - a.getCurrentActionBarHeight()) - pm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        pm.b0();
    }

    public static jn5 H0(jn5 jn5Var, double d, double d2) {
        double d3 = jn5Var.a;
        return new jn5(d3 + Math.toDegrees(d / 6366198.0d), jn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View s0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View s0 = s0(viewGroup.getChildAt(i), cls);
            if (s0 != null) {
                return s0;
            }
        }
        return null;
    }

    public final /* synthetic */ void A0(int i) {
        float e;
        float f;
        mgc H = this.W.H(i);
        if (H == null || H.icon == null || this.I == null) {
            return;
        }
        this.N0 = true;
        this.simpleActionBar.y(true);
        boolean equals = "pin".equals(H.icon);
        p55 p55Var = this.I;
        if (equals) {
            e = p55Var.e();
            f = 4.0f;
        } else {
            e = p55Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        p55 p55Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        lyb lybVar = H.geo;
        p55Var2.b(((wii) j).newCameraUpdateLatLngZoom(new jn5(lybVar.lat, lybVar._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void B0() {
        hg6 hg6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (hg6Var = this.T0) == null) {
            return;
        }
        pm.i3(hg6Var, 5000L);
    }

    public final /* synthetic */ void C0() {
        this.glassEngine.g();
    }

    public final void D0(int i, s8d s8dVar, boolean z) {
        fac facVar;
        mfc mfcVar;
        if (!z) {
            Q0(i, 0, s8dVar);
            return;
        }
        hh6 h = getLocationController().h(this.p0);
        if (h != null) {
            y8e y8eVar = new y8e();
            y8eVar.peer = getMessagesController().n1(h.a);
            y8eVar.id = h.b;
            w2c w2cVar = new w2c((byte) 1);
            y8eVar.media = w2cVar;
            w2cVar.stopped = false;
            w2cVar.geo_point = new b2c((byte) 0);
            Location location = ih6.f(this.currentAccount).s;
            y8eVar.media.geo_point.lat = pm.c0(location.getLatitude());
            y8eVar.media.geo_point._long = pm.c0(location.getLongitude());
            y8eVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            v2c v2cVar = y8eVar.media;
            a2c a2cVar = v2cVar.geo_point;
            if (a2cVar.accuracy_radius != 0) {
                a2cVar.flags |= 1;
            }
            int i2 = h.g;
            int i3 = h.f;
            if (i2 != i3) {
                v2cVar.proximity_notification_radius = i3;
                v2cVar.flags |= 8;
            }
            v2cVar.heading = ih6.e(location);
            v2c v2cVar2 = y8eVar.media;
            int i4 = v2cVar2.flags;
            v2cVar2.flags = i4 | 4;
            int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i6 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : h.d + i;
            h.d = i6;
            v2cVar2.period = i6;
            if (i != Integer.MAX_VALUE) {
                i5 = h.c + i;
            }
            h.c = i5;
            v2cVar2.flags = i4 | 6;
            z77 z77Var = h.h;
            if (z77Var != null && (facVar = z77Var.k) != null && (mfcVar = facVar.media) != null) {
                mfcVar.period = i6;
                getMessagesStorage().x1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(y8eVar, null);
            ws7.e().k(ws7.M4, new Object[0]);
        }
    }

    public final /* synthetic */ void E0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void F0() {
        SharedPreferences g1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (g1 = gg7.g1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        g1.edit().putInt("proximityhint", i + 1).commit();
        if (nth.D(this.p0)) {
            this.s.v(rf6.a0("ProximityTooltioUser", null, 2131746143, iif.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(rf6.M0(2131746144, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        gn5 gn5Var = this.K;
        if (gn5Var == null || (gLSurfaceView = (GLSurfaceView) ((hm2) gn5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new b36(this, gLSurfaceView, (byte) 25));
        return true;
    }

    public final void J0(qg6 qg6Var) {
        double d;
        double d2;
        fac facVar;
        if (qg6Var == null || (facVar = qg6Var.b) == null) {
            z77 z77Var = this.M0;
            if (z77Var != null) {
                lyb lybVar = z77Var.k.media.geo;
                d = lybVar.lat;
                d2 = lybVar._long;
            } else {
                lyb lybVar2 = this.K0.geo_point;
                d = lybVar2.lat;
                d2 = lybVar2._long;
            }
        } else {
            lyb lybVar3 = facVar.media.geo;
            d = lybVar3.lat;
            d2 = lybVar3._long;
        }
        boolean z = n21.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || q0() || getParentActivity() == null || this.C0 == null || !n0()) {
            return;
        }
        final s8d b2 = nth.D(this.p0) ? getMessagesController().b2(Long.valueOf(this.p0)) : null;
        showDialog(sk.B(getParentActivity(), z, b2, new pi7() { // from class: jg6
            @Override // pi7
            public final void a(int i) {
                boolean z2 = z;
                vg6.this.D0(i, b2, z2);
            }
        }, null));
    }

    public final void L0() {
        SurfaceView surfaceView;
        if (this.h0 == null || this.K == null) {
            return;
        }
        TextureView textureView = this.g0;
        if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.h0.d) == null || !surfaceView.isAttachedToWindow())) {
            o2a o2aVar = (o2a) ((hm2) this.K).b;
            TextureView textureView2 = (TextureView) s0(o2aVar, TextureView.class);
            this.g0 = textureView2;
            lo6 lo6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) s0(o2aVar, SurfaceView.class) : null;
            if (lo6Var.d != surfaceView2) {
                lo6Var.d = surfaceView2;
                lo6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof sg6)) {
                    this.g0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener));
                }
            }
            X0();
        }
        TextureView textureView4 = this.g0;
        if (textureView4 == null) {
            this.h0.c();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof sg6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        qg6 qg6Var = (qg6) this.s0.f(getUserConfig().e());
        hh6 h = getLocationController().h(this.p0);
        if (qg6Var != null && h != null && qg6Var.b.id == h.b) {
            jn5 jn5Var = new jn5(location.getLatitude(), location.getLongitude());
            qg6Var.e.b(jn5Var);
            o55 o55Var = qg6Var.f;
            if (o55Var != null) {
                o55Var.b(jn5Var);
            }
            if (this.t0 == qg6Var.a) {
                this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            jn5 jn5Var2 = new jn5(location.getLatitude(), location.getLongitude());
            ng6 ng6Var = this.T;
            if (ng6Var != null) {
                ng6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(jn5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(jn5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        a29 a29Var = this.R;
        if (a29Var != null) {
            a29Var.c(true);
        }
        oj3 oj3Var = this.O;
        if (oj3Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            gi2 gi2Var = (gi2) oj3Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            gi2Var.getClass();
            try {
                xzh xzhVar = (xzh) gi2Var.a;
                Parcel R = xzhVar.R();
                hug.b(R, latLng);
                xzhVar.V(R, 3);
            } catch (RemoteException e) {
                scg.j(e);
                return;
            }
        }
        xp2 xp2Var = this.F0;
        if (xp2Var != null) {
            xp2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        cn0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(u3h.m(getResourceProvider()));
        c.s(pm.M(23.0f));
        c.r(pm.M(6.0f));
        view.setBackground(c);
        u8i.a(view);
    }

    public final void O0(z77 z77Var) {
        this.M0 = z77Var;
        this.p0 = z77.E0(z77Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(qg6 qg6Var) {
        if (qg6Var.h == null) {
            s8d s8dVar = qg6Var.c;
            iqb iqbVar = qg6Var.d;
            if (s8dVar == null && iqbVar == 0) {
                return;
            }
            nd0 nd0Var = new nd0((wue) null);
            if (s8dVar != null) {
                nd0Var.p(s8dVar);
            } else {
                nd0Var.o(iqbVar);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new sv3(this, qg6Var, (byte) 24);
            imageReceiver.H();
            if (s8dVar == null) {
                s8dVar = iqbVar;
            }
            imageReceiver.S(s8dVar, nd0Var, null);
            qg6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, s8d s8dVar) {
        yfc yfcVar = new yfc();
        nyb nybVar = new nyb();
        yfcVar.geo = nybVar;
        nybVar.lat = pm.c0(this.C0.getLatitude());
        yfcVar.geo._long = pm.c0(this.C0.getLongitude());
        yfcVar.heading = ih6.e(this.C0);
        int i3 = yfcVar.flags;
        yfcVar.period = i;
        yfcVar.proximity_notification_radius = i2;
        yfcVar.flags = i3 | 9;
        this.P0.c(yfcVar, this.Q0, true, 0, 0L);
        if (i2 <= 0) {
            finishFragment();
            return;
        }
        this.R.P = true;
        this.c.setImageResource(R.drawable.msg_location_alert2);
        a29 a29Var = this.R;
        if (a29Var != null) {
            a29Var.a();
        }
        y0().k(0L, 24, Integer.valueOf(i2), s8dVar, null, null);
    }

    public final void R0(boolean z, boolean z2) {
        Boolean bool = this.Z0;
        if (bool == null || bool.booleanValue() != z) {
            this.Z0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(t43.h).setDuration(420L).withEndAction(new yhf(this, z, (byte) 25)).start();
            } else {
                textView.setVisibility(z ? 0 : 8);
                this.b.setAlpha(z ? 1.0f : 0.0f);
                this.b.setScaleX(z ? 1.0f : 0.7f);
                this.b.setScaleY(z ? 1.0f : 0.7f);
            }
        }
    }

    public final void S0() {
        if (this.I == null || !this.B0) {
            return;
        }
        xp2 xp2Var = this.F0;
        if (xp2Var == null) {
            try {
                SensorManager sensorManager = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                if (sensorManager == null) {
                    return;
                }
                if (sensorManager.getDefaultSensor(11) == null) {
                    if (sensorManager.getDefaultSensor(2) == null) {
                        return;
                    }
                    if (sensorManager.getDefaultSensor(1) == null) {
                        return;
                    }
                }
                xp2Var = new xp2(new gg6(this, (byte) 3));
                this.F0 = xp2Var;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        xp2Var.a(this.C0);
        xp2 xp2Var2 = this.F0;
        if (xp2Var2.f) {
            return;
        }
        try {
            if (xp2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                xp2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                xp2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    xp2Var2.d = xp2Var2.b.getDefaultSensor(1);
                    xp2Var2.e = xp2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = xp2Var2.c;
            if (sensor != null) {
                xp2Var2.b.registerListener(xp2Var2, sensor, 1);
            } else {
                Sensor sensor2 = xp2Var2.d;
                if (sensor2 == null || xp2Var2.e == null) {
                    return;
                }
                xp2Var2.b.registerListener(xp2Var2, sensor2, 1);
                xp2Var2.b.registerListener(xp2Var2, xp2Var2.e, 1);
            }
            xp2Var2.f = true;
            xp2Var2.L = 0L;
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            zm5 onCreateLocationRequest = ((oh2) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((l55) onCreateLocationRequest).c();
            ((l55) this.I0).b();
            ((l55) this.I0).a();
            this.J0 = new gg6(this, (byte) 2);
        }
        try {
            ((oh2) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void U0() {
        xp2 xp2Var = this.F0;
        if (xp2Var == null || !xp2Var.f) {
            return;
        }
        xp2Var.f = false;
        xp2Var.x = false;
        try {
            xp2Var.b.unregisterListener(xp2Var);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        rc9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -pm.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            gn5 gn5Var = this.K;
            if (i2 <= 0) {
                if (((o2a) ((hm2) gn5Var).b).getVisibility() == 0) {
                    ((o2a) ((hm2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((o2a) ((hm2) gn5Var).b).getVisibility() == 4) {
                ((o2a) ((hm2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((o2a) ((hm2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((zo6.A(53.0f, i2 - this.k0, pm.M(46.0f) + xh0.h(this.mSystemInsets.b)) - pm.M(7.0f)) / pm.M(48.0f));
                FrameLayout frameLayout2 = this.a0;
                frameLayout2.setAlpha(l);
                frameLayout2.setVisibility(l > 0.0f ? 0 : 4);
                FrameLayout frameLayout3 = this.b0;
                frameLayout3.setAlpha(l);
                frameLayout3.setVisibility(l > 0.0f ? 0 : 4);
                X0();
            }
            View view = this.X;
            if (view != null) {
                int M = ((i2 / 2) + (i3 - pm.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((o2a) ((hm2) this.K).b).getLayoutParams()) == null || layoutParams.height == w0()) {
                return;
            }
            layoutParams.height = w0();
            p55 p55Var = this.I;
            if (p55Var != null) {
                p55Var.n(pm.M(70.0f), 0, pm.M(70.0f), v0());
            }
            ((o2a) ((hm2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        rb9 rb9Var = this.V;
        if (!z) {
            rb9Var.setEmptyView(this.e);
            return;
        }
        rb9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        gn5 gn5Var;
        c6 c6Var;
        lo6 lo6Var = this.h0;
        if (lo6Var == null || (gn5Var = this.K) == null) {
            return;
        }
        o2a o2aVar = (o2a) ((hm2) gn5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (c6Var = this.S) != null && c6Var.getVisibility() == 0 && o2aVar.getParent() != null && o2aVar.getVisibility() == 0;
        if (lo6Var.g != z) {
            lo6Var.g = z;
            if (z) {
                lo6Var.c();
            } else {
                lo6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        xp2 xp2Var = this.F0;
        boolean z2 = xp2Var != null && xp2Var.K;
        try {
            o55 o55Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (o55Var == null) {
                lh3 lh3Var = (lh3) ((wii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((kp6) lh3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                kp6 kp6Var = (kp6) lh3Var.b;
                kp6Var.r = true;
                kp6Var.e = 0.5f;
                kp6Var.f = 0.5f;
                kp6Var.d = n3h.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(lh3Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                jp6 jp6Var = o55Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                jp6Var.getClass();
                try {
                    wui wuiVar = (wui) jp6Var.a;
                    Parcel R = wuiVar.R();
                    hug.b(R, latLng);
                    wuiVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new gq2(e);
                }
            }
            o55 o55Var2 = this.G0;
            if (o55Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    o55Var2.a.a(n3h.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    public final void Z0() {
        mfc mfcVar;
        int i;
        if (this.b == null) {
            return;
        }
        if (this.u0) {
            R0(false, true);
            t0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            fac facVar = ((qg6) arrayList.get(i3)).b;
            if (facVar != null && (mfcVar = facVar.media) != null && ((i = mfcVar.period) == Integer.MAX_VALUE || facVar.date + i > currentTime)) {
                i2++;
            }
        }
        boolean z = this.s0.f(getUserConfig().e()) != null;
        if (this.C0 != null && !z) {
            i2++;
        }
        R0(i2 >= 2, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.h5));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.V6));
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
        hashSet.add(Integer.valueOf(ave.qj));
        hashSet.add(Integer.valueOf(ave.oj));
        hashSet.add(Integer.valueOf(ave.pj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0837, code lost:
    
        if (r32.K0 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0839, code lost:
    
        r0 = r32.K0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x083b, code lost:
    
        if (r0 == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x083d, code lost:
    
        r32.T.S = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0842, code lost:
    
        r0 = r32.M0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0844, code lost:
    
        if (r0 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0846, code lost:
    
        r3 = r32.T;
        r3.R = r0;
        r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0833, code lost:
    
        if (r0.Q3() != false) goto L127;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0649  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0768  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        iqb iqbVar;
        z77 z77Var;
        z77 z77Var2;
        fac facVar;
        mfc mfcVar;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        ng6 ng6Var = this.T;
        if (ng6Var != null) {
            ng6Var.F();
        }
        u42 u42Var = this.W;
        if (u42Var != null) {
            u42Var.F();
        }
        if (this.K0 != null) {
            Location location = new Location("network");
            this.D0 = location;
            location.setLatitude(this.K0.geo_point.lat);
            this.D0.setLongitude(this.K0.geo_point._long);
        } else if (this.M0 != null) {
            Location location2 = new Location("network");
            this.D0 = location2;
            location2.setLatitude(this.M0.k.media.geo.lat);
            this.D0.setLongitude(this.M0.k.media.geo._long);
        }
        final byte b2 = 1;
        this.n0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 5));
        voa E = this.simpleActionBar.E();
        woa a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, rf6.M0(2131748296, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, rf6.M0(2131745477, null));
        this.d.e(4, R.drawable.msg_hybrid, rf6.M0(2131748917, null));
        this.d.setContentDescription(rf6.M0(2131754834, null));
        ypb ypbVar = this.K0;
        byte b5 = this.Q0;
        if (ypbVar != null) {
            this.simpleActionBar.setTitle(rf6.M0(2131752144, null));
        } else {
            z77 z77Var3 = this.M0;
            if (z77Var3 == null) {
                this.simpleActionBar.setTitle(rf6.M0(2131744979, null));
                if (b5 != 4) {
                    woa a2 = E.a(0, R.drawable.outline_header_search);
                    a2.O();
                    a2.H0 = new n30(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(rf6.M0(2131745365, null));
                    this.r.setContentDescription(rf6.M0(2131745365, null));
                }
            } else if (z77Var3.Q3()) {
                this.simpleActionBar.setTitle(rf6.M0(2131753919, null));
                woa a3 = E.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, rf6.M0(2131750353, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(rf6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(rf6.M0(2131744927, null));
                    }
                }
                if (b5 != 3) {
                    woa a4 = E.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, rf6.M0(2131747328, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, rf6.M0(2131745135, null));
                    }
                    this.Z.setContentDescription(rf6.M0(2131754834, null));
                }
            }
        }
        FrameLayout tg6Var = new tg6(this, context);
        this.fragmentView = tg6Var;
        int i2 = ave.b5;
        bwe.h(i2, getResourceProvider(), tg6Var);
        this.k0 = pm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        c6 c6Var = new c6(context, (byte) 23);
        this.S = c6Var;
        c6Var.setBackgroundDrawable(new ac1(z0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, g2i.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = g2i.e(-1, -2, 83);
        e.bottomMargin = pm.M(1.0f) + pm.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            bwe.X(textView, ave.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pm.o());
            textView.setGravity(17);
            textView.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, g2i.e(-2, 58, 1));
            textView.setText(rf6.M0(2131747327, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: cg6
                public final /* synthetic */ vg6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z;
                    p55 p55Var;
                    byte b6 = b3;
                    byte b7 = 3;
                    byte b8 = 4;
                    vg6 vg6Var = this.b;
                    switch (b6) {
                        case 0:
                            vg6Var.t0 = -1L;
                            vg6Var.N0 = true;
                            if (vg6Var.t0()) {
                                vg6Var.u0 = true;
                                vg6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (vg6Var.getParentActivity() != null && vg6Var.C0 != null && vg6Var.n0() && vg6Var.I != null) {
                                wj5 wj5Var = vg6Var.s;
                                if (wj5Var != null) {
                                    wj5Var.f(true);
                                }
                                gg7.g1().edit().putInt("proximityhint", 3).commit();
                                hh6 h = vg6Var.getLocationController().h(vg6Var.p0);
                                if (vg6Var.y) {
                                    vg6Var.x[0].d(true, 1);
                                }
                                if (h != null && h.f > 0) {
                                    vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    oj3 oj3Var = vg6Var.O;
                                    if (oj3Var != null) {
                                        oj3Var.t();
                                        vg6Var.O = null;
                                    }
                                    vg6Var.y = true;
                                    vg6Var.y0().k(0L, 25, 0, null, new hg6(vg6Var, b7), new b36(vg6Var, h, (byte) 26));
                                    break;
                                } else {
                                    oj3 oj3Var2 = vg6Var.O;
                                    byte b9 = 6;
                                    if (oj3Var2 == null) {
                                        vg6Var.o0(500);
                                    } else {
                                        gi2 gi2Var = (gi2) oj3Var2.b;
                                        gi2Var.getClass();
                                        try {
                                            xzh xzhVar = (xzh) gi2Var.a;
                                            Parcel Q = xzhVar.Q(xzhVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            vg6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            scg.j(e2);
                                            return;
                                        }
                                    }
                                    s8d b22 = nth.D(vg6Var.p0) ? vg6Var.getMessagesController().b2(Long.valueOf(vg6Var.p0)) : null;
                                    Activity parentActivity = vg6Var.getParentActivity();
                                    gg6 gg6Var = new gg6(vg6Var, b9);
                                    sv3 sv3Var = new sv3(vg6Var, b22, (byte) 25);
                                    hg6 hg6Var = new hg6(vg6Var, b8);
                                    a29 a29Var = new a29(parentActivity);
                                    a29Var.a = null;
                                    a29Var.d = -1;
                                    a29Var.e = false;
                                    a29Var.f = false;
                                    a29Var.h = null;
                                    a29Var.n = new Rect();
                                    a29Var.x = true;
                                    a29Var.J = t43.h;
                                    a29Var.setWillNotDraw(false);
                                    a29Var.U = hg6Var;
                                    a29Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    bwe.x(a29Var, mutate, ave.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    a29Var.y = i3;
                                    yi8 yi8Var = new yi8(a29Var.getContext(), (byte) 6);
                                    a29Var.w = yi8Var;
                                    yi8Var.setBackgroundDrawable(mutate);
                                    yi8Var.setPadding(i3, (pm.M(8.0f) + rect.top) - 1, i3, 0);
                                    yi8Var.setVisibility(4);
                                    a29Var.addView(yi8Var, 0, g2i.e(-1, -2, 80));
                                    rf6.l();
                                    a29Var.S = rf6.g0.booleanValue();
                                    a29Var.Q = b22;
                                    a29Var.M = gg6Var;
                                    vv7 vv7Var = new vv7(parentActivity, null);
                                    a29Var.K = vv7Var;
                                    vv7Var.setTextOffset(pm.M(10.0f));
                                    vv7Var.setItemCount(5);
                                    vv7 vv7Var2 = new vv7(parentActivity, null);
                                    a29Var.L = vv7Var2;
                                    vv7Var2.setItemCount(5);
                                    vv7Var2.setTextOffset(-pm.M(10.0f));
                                    dk dkVar = new dk(a29Var, parentActivity);
                                    a29Var.T = dkVar;
                                    dkVar.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    dkVar.addView(frameLayout2, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(rf6.M0(2131748362, null));
                                    of4.x(textView2, ave.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new n42((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    dkVar.addView(linearLayout, g2i.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    a29Var.O = textView3;
                                    s47 s47Var = new s47(parentActivity, (byte) 4);
                                    a29Var.N = s47Var;
                                    linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
                                    vv7Var.setFormatter(new y19(a29Var, (byte) 0));
                                    vv7Var.setMinValue(0);
                                    vv7Var.setMaxValue(10);
                                    vv7Var.setWrapSelectorWheel(false);
                                    vv7Var.setTextOffset(pm.M(20.0f));
                                    y19 y19Var = new y19(a29Var, (byte) 1);
                                    vv7Var.setOnValueChangedListener(y19Var);
                                    vv7Var2.setMinValue(0);
                                    vv7Var2.setMaxValue(10);
                                    vv7Var2.setWrapSelectorWheel(false);
                                    vv7Var2.setTextOffset(-pm.M(20.0f));
                                    linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, ws7.s4));
                                    vv7Var2.setFormatter(new y19(a29Var, (byte) 2));
                                    vv7Var2.setOnValueChangedListener(y19Var);
                                    vv7Var.setValue(0);
                                    vv7Var2.setValue(6);
                                    dkVar.addView(frameLayout3, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                                    s47Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    s47Var.setGravity(17);
                                    bwe.X(s47Var, ave.Bi, null);
                                    s47Var.setTextSize(1, 14.0f);
                                    s47Var.setMaxLines(2);
                                    s47Var.setTypeface(pm.o());
                                    s47Var.setBackgroundDrawable(sue.f(ave.xi, 4.0f));
                                    frameLayout3.addView(s47Var, g2i.c(48.0f, -1));
                                    s47Var.setOnClickListener(new su8(a29Var, sv3Var, (byte) 1));
                                    textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    bwe.X(textView3, ave.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, g2i.c(48.0f, -1));
                                    yi8Var.addView(dkVar, g2i.e(-1, -2, 51));
                                    vg6Var.R = a29Var;
                                    ((FrameLayout) vg6Var.fragmentView).addView(a29Var, g2i.c(-1.0f, -1));
                                    a29 a29Var2 = vg6Var.R;
                                    a29Var2.r = false;
                                    AnimatorSet animatorSet = a29Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        a29Var2.s = null;
                                    }
                                    yi8 yi8Var2 = a29Var2.w;
                                    Point point = pm.q;
                                    yi8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (a29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (a29Var2.r) {
                                        z = true;
                                    } else {
                                        yi8Var2.setVisibility(0);
                                        if (a29Var2.x) {
                                            a29Var2.setLayerType(2, null);
                                        }
                                        yi8Var2.setTranslationY(yi8Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        a29Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yi8Var2, (Property<yi8, Float>) View.TRANSLATION_Y, 0.0f));
                                        a29Var2.s.setDuration(400L);
                                        a29Var2.s.setStartDelay(20L);
                                        a29Var2.s.setInterpolator(a29Var2.J);
                                        z = true;
                                        a29Var2.s.addListener(new z19(a29Var2, 1 == true ? 1 : 0));
                                        ws7.e().k(101, 512);
                                        a29Var2.s.start();
                                    }
                                    a29Var2.c(z);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                lyb lybVar = vg6Var.M0.k.media.geo;
                                double d = lybVar.lat;
                                double d2 = lybVar._long;
                                vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                                return;
                            }
                        default:
                            byte b10 = vg6Var.Q0;
                            Activity parentActivity2 = vg6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (vg6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                    int i4 = ave.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                    SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746836, null));
                                    bf bfVar = alertDialog$Builder.a;
                                    bfVar.X = X2;
                                    alertDialog$Builder.g(rf6.M0(2131746832, null), new gg6(vg6Var, b8));
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    vg6Var.showDialog(bfVar);
                                    break;
                                }
                            } else if (vg6Var.n0() || b10 == 3) {
                                if ((vg6Var.M0 != null && b10 != 3) || vg6Var.K0 != null) {
                                    if (vg6Var.C0 != null && (p55Var = vg6Var.I) != null) {
                                        p55Var.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude()), vg6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (vg6Var.C0 != null && vg6Var.I != null) {
                                    ImageView imageView = vg6Var.a;
                                    int i5 = ave.ej;
                                    bwe.s(imageView, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    vg6Var.a.setTag(Integer.valueOf(i5));
                                    vg6Var.T.L(null);
                                    vg6Var.N0 = false;
                                    vg6Var.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        kpa titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            cn0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(u3h.m(getResourceProvider()));
            c.s(pm.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (pm.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(pm.M(18.0f), max, pm.M(18.0f), max);
        } else {
            i = 2;
        }
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        N0(imageView);
        this.a.setImageResource(R.drawable.msg_current_location);
        ImageView imageView2 = this.a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.a;
        int i3 = ave.ej;
        wue resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(rf6.M0(2131754826, null));
        this.b0.addView(this.a, g2i.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: cg6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                p55 p55Var;
                byte b6 = b4;
                byte b7 = 3;
                byte b8 = 4;
                vg6 vg6Var = this.b;
                switch (b6) {
                    case 0:
                        vg6Var.t0 = -1L;
                        vg6Var.N0 = true;
                        if (vg6Var.t0()) {
                            vg6Var.u0 = true;
                            vg6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vg6Var.getParentActivity() != null && vg6Var.C0 != null && vg6Var.n0() && vg6Var.I != null) {
                            wj5 wj5Var = vg6Var.s;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            gg7.g1().edit().putInt("proximityhint", 3).commit();
                            hh6 h = vg6Var.getLocationController().h(vg6Var.p0);
                            if (vg6Var.y) {
                                vg6Var.x[0].d(true, 1);
                            }
                            if (h != null && h.f > 0) {
                                vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                oj3 oj3Var = vg6Var.O;
                                if (oj3Var != null) {
                                    oj3Var.t();
                                    vg6Var.O = null;
                                }
                                vg6Var.y = true;
                                vg6Var.y0().k(0L, 25, 0, null, new hg6(vg6Var, b7), new b36(vg6Var, h, (byte) 26));
                                break;
                            } else {
                                oj3 oj3Var2 = vg6Var.O;
                                byte b9 = 6;
                                if (oj3Var2 == null) {
                                    vg6Var.o0(500);
                                } else {
                                    gi2 gi2Var = (gi2) oj3Var2.b;
                                    gi2Var.getClass();
                                    try {
                                        xzh xzhVar = (xzh) gi2Var.a;
                                        Parcel Q = xzhVar.Q(xzhVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vg6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        scg.j(e2);
                                        return;
                                    }
                                }
                                s8d b22 = nth.D(vg6Var.p0) ? vg6Var.getMessagesController().b2(Long.valueOf(vg6Var.p0)) : null;
                                Activity parentActivity = vg6Var.getParentActivity();
                                gg6 gg6Var = new gg6(vg6Var, b9);
                                sv3 sv3Var = new sv3(vg6Var, b22, (byte) 25);
                                hg6 hg6Var = new hg6(vg6Var, b8);
                                a29 a29Var = new a29(parentActivity);
                                a29Var.a = null;
                                a29Var.d = -1;
                                a29Var.e = false;
                                a29Var.f = false;
                                a29Var.h = null;
                                a29Var.n = new Rect();
                                a29Var.x = true;
                                a29Var.J = t43.h;
                                a29Var.setWillNotDraw(false);
                                a29Var.U = hg6Var;
                                a29Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                bwe.x(a29Var, mutate, ave.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                a29Var.y = i32;
                                yi8 yi8Var = new yi8(a29Var.getContext(), (byte) 6);
                                a29Var.w = yi8Var;
                                yi8Var.setBackgroundDrawable(mutate);
                                yi8Var.setPadding(i32, (pm.M(8.0f) + rect.top) - 1, i32, 0);
                                yi8Var.setVisibility(4);
                                a29Var.addView(yi8Var, 0, g2i.e(-1, -2, 80));
                                rf6.l();
                                a29Var.S = rf6.g0.booleanValue();
                                a29Var.Q = b22;
                                a29Var.M = gg6Var;
                                vv7 vv7Var = new vv7(parentActivity, null);
                                a29Var.K = vv7Var;
                                vv7Var.setTextOffset(pm.M(10.0f));
                                vv7Var.setItemCount(5);
                                vv7 vv7Var2 = new vv7(parentActivity, null);
                                a29Var.L = vv7Var2;
                                vv7Var2.setItemCount(5);
                                vv7Var2.setTextOffset(-pm.M(10.0f));
                                dk dkVar = new dk(a29Var, parentActivity);
                                a29Var.T = dkVar;
                                dkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                dkVar.addView(frameLayout2, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(rf6.M0(2131748362, null));
                                of4.x(textView2, ave.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new n42((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                dkVar.addView(linearLayout, g2i.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                a29Var.O = textView3;
                                s47 s47Var = new s47(parentActivity, (byte) 4);
                                a29Var.N = s47Var;
                                linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
                                vv7Var.setFormatter(new y19(a29Var, (byte) 0));
                                vv7Var.setMinValue(0);
                                vv7Var.setMaxValue(10);
                                vv7Var.setWrapSelectorWheel(false);
                                vv7Var.setTextOffset(pm.M(20.0f));
                                y19 y19Var = new y19(a29Var, (byte) 1);
                                vv7Var.setOnValueChangedListener(y19Var);
                                vv7Var2.setMinValue(0);
                                vv7Var2.setMaxValue(10);
                                vv7Var2.setWrapSelectorWheel(false);
                                vv7Var2.setTextOffset(-pm.M(20.0f));
                                linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, ws7.s4));
                                vv7Var2.setFormatter(new y19(a29Var, (byte) 2));
                                vv7Var2.setOnValueChangedListener(y19Var);
                                vv7Var.setValue(0);
                                vv7Var2.setValue(6);
                                dkVar.addView(frameLayout3, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                                s47Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                s47Var.setGravity(17);
                                bwe.X(s47Var, ave.Bi, null);
                                s47Var.setTextSize(1, 14.0f);
                                s47Var.setMaxLines(2);
                                s47Var.setTypeface(pm.o());
                                s47Var.setBackgroundDrawable(sue.f(ave.xi, 4.0f));
                                frameLayout3.addView(s47Var, g2i.c(48.0f, -1));
                                s47Var.setOnClickListener(new su8(a29Var, sv3Var, (byte) 1));
                                textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                textView3.setGravity(17);
                                bwe.X(textView3, ave.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, g2i.c(48.0f, -1));
                                yi8Var.addView(dkVar, g2i.e(-1, -2, 51));
                                vg6Var.R = a29Var;
                                ((FrameLayout) vg6Var.fragmentView).addView(a29Var, g2i.c(-1.0f, -1));
                                a29 a29Var2 = vg6Var.R;
                                a29Var2.r = false;
                                AnimatorSet animatorSet = a29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    a29Var2.s = null;
                                }
                                yi8 yi8Var2 = a29Var2.w;
                                Point point = pm.q;
                                yi8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (a29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (a29Var2.r) {
                                    z = true;
                                } else {
                                    yi8Var2.setVisibility(0);
                                    if (a29Var2.x) {
                                        a29Var2.setLayerType(2, null);
                                    }
                                    yi8Var2.setTranslationY(yi8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    a29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(yi8Var2, (Property<yi8, Float>) View.TRANSLATION_Y, 0.0f));
                                    a29Var2.s.setDuration(400L);
                                    a29Var2.s.setStartDelay(20L);
                                    a29Var2.s.setInterpolator(a29Var2.J);
                                    z = true;
                                    a29Var2.s.addListener(new z19(a29Var2, 1 == true ? 1 : 0));
                                    ws7.e().k(101, 512);
                                    a29Var2.s.start();
                                }
                                a29Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            lyb lybVar = vg6Var.M0.k.media.geo;
                            double d = lybVar.lat;
                            double d2 = lybVar._long;
                            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = vg6Var.Q0;
                        Activity parentActivity2 = vg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                int i4 = ave.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746836, null));
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = X2;
                                alertDialog$Builder.g(rf6.M0(2131746832, null), new gg6(vg6Var, b8));
                                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                vg6Var.showDialog(bfVar);
                                break;
                            }
                        } else if (vg6Var.n0() || b10 == 3) {
                            if ((vg6Var.M0 != null && b10 != 3) || vg6Var.K0 != null) {
                                if (vg6Var.C0 != null && (p55Var = vg6Var.I) != null) {
                                    p55Var.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude()), vg6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vg6Var.C0 != null && vg6Var.I != null) {
                                ImageView imageView4 = vg6Var.a;
                                int i5 = ave.ej;
                                bwe.s(imageView4, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vg6Var.a.setTag(Integer.valueOf(i5));
                                vg6Var.T.L(null);
                                vg6Var.N0 = false;
                                vg6Var.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        this.b = textView2;
        N0(textView2);
        this.b.setGravity(17);
        this.b.setTextSize(1, 15.0f);
        bwe.X(this.b, ave.xi, this.resourceProvider);
        this.b.setTypeface(pm.o());
        this.b.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        this.b.setText(rf6.M0(2131748350, null));
        this.b0.addView(this.b, g2i.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: cg6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                p55 p55Var;
                byte b6 = b;
                byte b7 = 3;
                byte b8 = 4;
                vg6 vg6Var = this.b;
                switch (b6) {
                    case 0:
                        vg6Var.t0 = -1L;
                        vg6Var.N0 = true;
                        if (vg6Var.t0()) {
                            vg6Var.u0 = true;
                            vg6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vg6Var.getParentActivity() != null && vg6Var.C0 != null && vg6Var.n0() && vg6Var.I != null) {
                            wj5 wj5Var = vg6Var.s;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            gg7.g1().edit().putInt("proximityhint", 3).commit();
                            hh6 h = vg6Var.getLocationController().h(vg6Var.p0);
                            if (vg6Var.y) {
                                vg6Var.x[0].d(true, 1);
                            }
                            if (h != null && h.f > 0) {
                                vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                oj3 oj3Var = vg6Var.O;
                                if (oj3Var != null) {
                                    oj3Var.t();
                                    vg6Var.O = null;
                                }
                                vg6Var.y = true;
                                vg6Var.y0().k(0L, 25, 0, null, new hg6(vg6Var, b7), new b36(vg6Var, h, (byte) 26));
                                break;
                            } else {
                                oj3 oj3Var2 = vg6Var.O;
                                byte b9 = 6;
                                if (oj3Var2 == null) {
                                    vg6Var.o0(500);
                                } else {
                                    gi2 gi2Var = (gi2) oj3Var2.b;
                                    gi2Var.getClass();
                                    try {
                                        xzh xzhVar = (xzh) gi2Var.a;
                                        Parcel Q = xzhVar.Q(xzhVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vg6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        scg.j(e2);
                                        return;
                                    }
                                }
                                s8d b22 = nth.D(vg6Var.p0) ? vg6Var.getMessagesController().b2(Long.valueOf(vg6Var.p0)) : null;
                                Activity parentActivity = vg6Var.getParentActivity();
                                gg6 gg6Var = new gg6(vg6Var, b9);
                                sv3 sv3Var = new sv3(vg6Var, b22, (byte) 25);
                                hg6 hg6Var = new hg6(vg6Var, b8);
                                a29 a29Var = new a29(parentActivity);
                                a29Var.a = null;
                                a29Var.d = -1;
                                a29Var.e = false;
                                a29Var.f = false;
                                a29Var.h = null;
                                a29Var.n = new Rect();
                                a29Var.x = true;
                                a29Var.J = t43.h;
                                a29Var.setWillNotDraw(false);
                                a29Var.U = hg6Var;
                                a29Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                bwe.x(a29Var, mutate, ave.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                a29Var.y = i32;
                                yi8 yi8Var = new yi8(a29Var.getContext(), (byte) 6);
                                a29Var.w = yi8Var;
                                yi8Var.setBackgroundDrawable(mutate);
                                yi8Var.setPadding(i32, (pm.M(8.0f) + rect.top) - 1, i32, 0);
                                yi8Var.setVisibility(4);
                                a29Var.addView(yi8Var, 0, g2i.e(-1, -2, 80));
                                rf6.l();
                                a29Var.S = rf6.g0.booleanValue();
                                a29Var.Q = b22;
                                a29Var.M = gg6Var;
                                vv7 vv7Var = new vv7(parentActivity, null);
                                a29Var.K = vv7Var;
                                vv7Var.setTextOffset(pm.M(10.0f));
                                vv7Var.setItemCount(5);
                                vv7 vv7Var2 = new vv7(parentActivity, null);
                                a29Var.L = vv7Var2;
                                vv7Var2.setItemCount(5);
                                vv7Var2.setTextOffset(-pm.M(10.0f));
                                dk dkVar = new dk(a29Var, parentActivity);
                                a29Var.T = dkVar;
                                dkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                dkVar.addView(frameLayout2, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(rf6.M0(2131748362, null));
                                of4.x(textView22, ave.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new n42((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                dkVar.addView(linearLayout, g2i.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                a29Var.O = textView3;
                                s47 s47Var = new s47(parentActivity, (byte) 4);
                                a29Var.N = s47Var;
                                linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
                                vv7Var.setFormatter(new y19(a29Var, (byte) 0));
                                vv7Var.setMinValue(0);
                                vv7Var.setMaxValue(10);
                                vv7Var.setWrapSelectorWheel(false);
                                vv7Var.setTextOffset(pm.M(20.0f));
                                y19 y19Var = new y19(a29Var, (byte) 1);
                                vv7Var.setOnValueChangedListener(y19Var);
                                vv7Var2.setMinValue(0);
                                vv7Var2.setMaxValue(10);
                                vv7Var2.setWrapSelectorWheel(false);
                                vv7Var2.setTextOffset(-pm.M(20.0f));
                                linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, ws7.s4));
                                vv7Var2.setFormatter(new y19(a29Var, (byte) 2));
                                vv7Var2.setOnValueChangedListener(y19Var);
                                vv7Var.setValue(0);
                                vv7Var2.setValue(6);
                                dkVar.addView(frameLayout3, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                                s47Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                s47Var.setGravity(17);
                                bwe.X(s47Var, ave.Bi, null);
                                s47Var.setTextSize(1, 14.0f);
                                s47Var.setMaxLines(2);
                                s47Var.setTypeface(pm.o());
                                s47Var.setBackgroundDrawable(sue.f(ave.xi, 4.0f));
                                frameLayout3.addView(s47Var, g2i.c(48.0f, -1));
                                s47Var.setOnClickListener(new su8(a29Var, sv3Var, (byte) 1));
                                textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                textView3.setGravity(17);
                                bwe.X(textView3, ave.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, g2i.c(48.0f, -1));
                                yi8Var.addView(dkVar, g2i.e(-1, -2, 51));
                                vg6Var.R = a29Var;
                                ((FrameLayout) vg6Var.fragmentView).addView(a29Var, g2i.c(-1.0f, -1));
                                a29 a29Var2 = vg6Var.R;
                                a29Var2.r = false;
                                AnimatorSet animatorSet = a29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    a29Var2.s = null;
                                }
                                yi8 yi8Var2 = a29Var2.w;
                                Point point = pm.q;
                                yi8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (a29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (a29Var2.r) {
                                    z = true;
                                } else {
                                    yi8Var2.setVisibility(0);
                                    if (a29Var2.x) {
                                        a29Var2.setLayerType(2, null);
                                    }
                                    yi8Var2.setTranslationY(yi8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    a29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(yi8Var2, (Property<yi8, Float>) View.TRANSLATION_Y, 0.0f));
                                    a29Var2.s.setDuration(400L);
                                    a29Var2.s.setStartDelay(20L);
                                    a29Var2.s.setInterpolator(a29Var2.J);
                                    z = true;
                                    a29Var2.s.addListener(new z19(a29Var2, 1 == true ? 1 : 0));
                                    ws7.e().k(101, 512);
                                    a29Var2.s.start();
                                }
                                a29Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            lyb lybVar = vg6Var.M0.k.media.geo;
                            double d = lybVar.lat;
                            double d2 = lybVar._long;
                            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = vg6Var.Q0;
                        Activity parentActivity2 = vg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                int i4 = ave.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746836, null));
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = X2;
                                alertDialog$Builder.g(rf6.M0(2131746832, null), new gg6(vg6Var, b8));
                                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                vg6Var.showDialog(bfVar);
                                break;
                            }
                        } else if (vg6Var.n0() || b10 == 3) {
                            if ((vg6Var.M0 != null && b10 != 3) || vg6Var.K0 != null) {
                                if (vg6Var.C0 != null && (p55Var = vg6Var.I) != null) {
                                    p55Var.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude()), vg6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vg6Var.C0 != null && vg6Var.I != null) {
                                ImageView imageView4 = vg6Var.a;
                                int i5 = ave.ej;
                                bwe.s(imageView4, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vg6Var.a.setTag(Integer.valueOf(i5));
                                vg6Var.T.L(null);
                                vg6Var.N0 = false;
                                vg6Var.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        R0(false, false);
        ImageView imageView4 = new ImageView(context);
        this.c = imageView4;
        N0(imageView4);
        bwe.s(this.c, ave.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(rf6.M0(2131754842, null));
        this.a0.addView(this.c, g2i.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: cg6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                p55 p55Var;
                byte b6 = b2;
                byte b7 = 3;
                byte b8 = 4;
                vg6 vg6Var = this.b;
                switch (b6) {
                    case 0:
                        vg6Var.t0 = -1L;
                        vg6Var.N0 = true;
                        if (vg6Var.t0()) {
                            vg6Var.u0 = true;
                            vg6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vg6Var.getParentActivity() != null && vg6Var.C0 != null && vg6Var.n0() && vg6Var.I != null) {
                            wj5 wj5Var = vg6Var.s;
                            if (wj5Var != null) {
                                wj5Var.f(true);
                            }
                            gg7.g1().edit().putInt("proximityhint", 3).commit();
                            hh6 h = vg6Var.getLocationController().h(vg6Var.p0);
                            if (vg6Var.y) {
                                vg6Var.x[0].d(true, 1);
                            }
                            if (h != null && h.f > 0) {
                                vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                oj3 oj3Var = vg6Var.O;
                                if (oj3Var != null) {
                                    oj3Var.t();
                                    vg6Var.O = null;
                                }
                                vg6Var.y = true;
                                vg6Var.y0().k(0L, 25, 0, null, new hg6(vg6Var, b7), new b36(vg6Var, h, (byte) 26));
                                break;
                            } else {
                                oj3 oj3Var2 = vg6Var.O;
                                byte b9 = 6;
                                if (oj3Var2 == null) {
                                    vg6Var.o0(500);
                                } else {
                                    gi2 gi2Var = (gi2) oj3Var2.b;
                                    gi2Var.getClass();
                                    try {
                                        xzh xzhVar = (xzh) gi2Var.a;
                                        Parcel Q = xzhVar.Q(xzhVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vg6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        scg.j(e2);
                                        return;
                                    }
                                }
                                s8d b22 = nth.D(vg6Var.p0) ? vg6Var.getMessagesController().b2(Long.valueOf(vg6Var.p0)) : null;
                                Activity parentActivity = vg6Var.getParentActivity();
                                gg6 gg6Var = new gg6(vg6Var, b9);
                                sv3 sv3Var = new sv3(vg6Var, b22, (byte) 25);
                                hg6 hg6Var = new hg6(vg6Var, b8);
                                a29 a29Var = new a29(parentActivity);
                                a29Var.a = null;
                                a29Var.d = -1;
                                a29Var.e = false;
                                a29Var.f = false;
                                a29Var.h = null;
                                a29Var.n = new Rect();
                                a29Var.x = true;
                                a29Var.J = t43.h;
                                a29Var.setWillNotDraw(false);
                                a29Var.U = hg6Var;
                                a29Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                bwe.x(a29Var, mutate, ave.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                a29Var.y = i32;
                                yi8 yi8Var = new yi8(a29Var.getContext(), (byte) 6);
                                a29Var.w = yi8Var;
                                yi8Var.setBackgroundDrawable(mutate);
                                yi8Var.setPadding(i32, (pm.M(8.0f) + rect.top) - 1, i32, 0);
                                yi8Var.setVisibility(4);
                                a29Var.addView(yi8Var, 0, g2i.e(-1, -2, 80));
                                rf6.l();
                                a29Var.S = rf6.g0.booleanValue();
                                a29Var.Q = b22;
                                a29Var.M = gg6Var;
                                vv7 vv7Var = new vv7(parentActivity, null);
                                a29Var.K = vv7Var;
                                vv7Var.setTextOffset(pm.M(10.0f));
                                vv7Var.setItemCount(5);
                                vv7 vv7Var2 = new vv7(parentActivity, null);
                                a29Var.L = vv7Var2;
                                vv7Var2.setItemCount(5);
                                vv7Var2.setTextOffset(-pm.M(10.0f));
                                dk dkVar = new dk(a29Var, parentActivity);
                                a29Var.T = dkVar;
                                dkVar.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                dkVar.addView(frameLayout2, g2i.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(rf6.M0(2131748362, null));
                                of4.x(textView22, ave.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, g2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new n42((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                dkVar.addView(linearLayout, g2i.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                a29Var.O = textView3;
                                s47 s47Var = new s47(parentActivity, (byte) 4);
                                a29Var.N = s47Var;
                                linearLayout.addView(vv7Var, g2i.l(0.5f, 0, ws7.s4));
                                vv7Var.setFormatter(new y19(a29Var, (byte) 0));
                                vv7Var.setMinValue(0);
                                vv7Var.setMaxValue(10);
                                vv7Var.setWrapSelectorWheel(false);
                                vv7Var.setTextOffset(pm.M(20.0f));
                                y19 y19Var = new y19(a29Var, (byte) 1);
                                vv7Var.setOnValueChangedListener(y19Var);
                                vv7Var2.setMinValue(0);
                                vv7Var2.setMaxValue(10);
                                vv7Var2.setWrapSelectorWheel(false);
                                vv7Var2.setTextOffset(-pm.M(20.0f));
                                linearLayout.addView(vv7Var2, g2i.l(0.5f, 0, ws7.s4));
                                vv7Var2.setFormatter(new y19(a29Var, (byte) 2));
                                vv7Var2.setOnValueChangedListener(y19Var);
                                vv7Var.setValue(0);
                                vv7Var2.setValue(6);
                                dkVar.addView(frameLayout3, g2i.t(-1, 48, 83, 16, 15, 16, 16));
                                s47Var.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                s47Var.setGravity(17);
                                bwe.X(s47Var, ave.Bi, null);
                                s47Var.setTextSize(1, 14.0f);
                                s47Var.setMaxLines(2);
                                s47Var.setTypeface(pm.o());
                                s47Var.setBackgroundDrawable(sue.f(ave.xi, 4.0f));
                                frameLayout3.addView(s47Var, g2i.c(48.0f, -1));
                                s47Var.setOnClickListener(new su8(a29Var, sv3Var, (byte) 1));
                                textView3.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                                textView3.setGravity(17);
                                bwe.X(textView3, ave.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, g2i.c(48.0f, -1));
                                yi8Var.addView(dkVar, g2i.e(-1, -2, 51));
                                vg6Var.R = a29Var;
                                ((FrameLayout) vg6Var.fragmentView).addView(a29Var, g2i.c(-1.0f, -1));
                                a29 a29Var2 = vg6Var.R;
                                a29Var2.r = false;
                                AnimatorSet animatorSet = a29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    a29Var2.s = null;
                                }
                                yi8 yi8Var2 = a29Var2.w;
                                Point point = pm.q;
                                yi8Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (a29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (a29Var2.r) {
                                    z = true;
                                } else {
                                    yi8Var2.setVisibility(0);
                                    if (a29Var2.x) {
                                        a29Var2.setLayerType(2, null);
                                    }
                                    yi8Var2.setTranslationY(yi8Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    a29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(yi8Var2, (Property<yi8, Float>) View.TRANSLATION_Y, 0.0f));
                                    a29Var2.s.setDuration(400L);
                                    a29Var2.s.setStartDelay(20L);
                                    a29Var2.s.setInterpolator(a29Var2.J);
                                    z = true;
                                    a29Var2.s.addListener(new z19(a29Var2, 1 == true ? 1 : 0));
                                    ws7.e().k(101, 512);
                                    a29Var2.s.start();
                                }
                                a29Var2.c(z);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            lyb lybVar = vg6Var.M0.k.media.geo;
                            double d = lybVar.lat;
                            double d2 = lybVar._long;
                            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            qe4.g(e3, true);
                            return;
                        }
                    default:
                        byte b10 = vg6Var.Q0;
                        Activity parentActivity2 = vg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                int i4 = ave.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746836, null));
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.X = X2;
                                alertDialog$Builder.g(rf6.M0(2131746832, null), new gg6(vg6Var, b8));
                                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                vg6Var.showDialog(bfVar);
                                break;
                            }
                        } else if (vg6Var.n0() || b10 == 3) {
                            if ((vg6Var.M0 != null && b10 != 3) || vg6Var.K0 != null) {
                                if (vg6Var.C0 != null && (p55Var = vg6Var.I) != null) {
                                    p55Var.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude()), vg6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vg6Var.C0 != null && vg6Var.I != null) {
                                ImageView imageView42 = vg6Var.a;
                                int i5 = ave.ej;
                                bwe.s(imageView42, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vg6Var.a.setTag(Integer.valueOf(i5));
                                vg6Var.T.L(null);
                                vg6Var.N0 = false;
                                vg6Var.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new jn5(vg6Var.C0.getLatitude(), vg6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        iqb O0 = nth.y(this.p0) ? getMessagesController().O0(Long.valueOf(-this.p0)) : null;
        z77 z77Var4 = this.M0;
        if (z77Var4 != null && z77Var4.Q3()) {
            z77 z77Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            fac facVar2 = z77Var5.k;
            if (facVar2.date + z77.s1(facVar2).period > currentTime && (!gd2.T(O0) || O0.megagroup)) {
                iqbVar = O0;
                hh6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (nth.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                wj5 wj5Var = new wj5(context, 1);
                this.s = wj5Var;
                wj5Var.setLayerType(i, null);
                wj5 wj5Var2 = this.s;
                wj5Var2.d = 4000L;
                wj5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, pm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, g2i.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, pm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                tg6Var.addView(this.e, g2i.c(-1.0f, -1));
                this.e.setOnTouchListener(new n42((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                bwe.s(this.f, ave.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, g2i.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = ave.R5;
                bwe.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(pm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(rf6.M0(2131747715, null));
                TextView l = dd8.l(this.e, this.h, g2i.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = l;
                bwe.X(l, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
                this.e.addView(this.n, g2i.t(-2, -2, 17, 0, 6, 0, 0));
                this.U = new pv((byte) 28, context, (Object) this);
                cn0 c2 = getBaseSimpleGlass().g.c(this.U, null, false);
                hn0 hn0Var = new hn0(getResourceProvider());
                hn0Var.e = new fz((byte) 23);
                hn0Var.f(-1, 553648127);
                hn0Var.e(0, 0);
                hn0Var.d(372454195, 0);
                float O = pm.O(8.0f);
                float f = -pm.O(0.6666667f);
                hn0Var.n = O;
                hn0Var.r = f;
                hn0Var.f = pm.O(0.55f);
                hn0Var.h = 0.0f;
                c2.q(hn0Var);
                c2.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
                c2.r(pm.M(12.0f));
                this.c0 = c2;
                pv pvVar = this.U;
                ng6 ng6Var2 = new ng6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = ng6Var2;
                pvVar.setAdapter(ng6Var2);
                pv pvVar2 = this.U;
                l86 l86Var = new l86(1, false);
                this.Y = l86Var;
                pvVar2.setLayoutManager(l86Var);
                if (this.W0 != null) {
                    this.V0 = new qa5(context, this.resourceProvider);
                    og6 og6Var = new og6(this, context, new nla(this), this, new bn3((Object) this, (byte) 17), getResourceProvider());
                    this.U0 = og6Var;
                    bwe.h(i2, getResourceProvider(), og6Var);
                    this.U0.addView(this.V0, g2i.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    ad3 ad3Var = new ad3();
                    ad3Var.m = false;
                    ad3Var.C = false;
                    ad3Var.o(t43.h);
                    ad3Var.n(350L);
                    this.U.setItemAnimator(ad3Var);
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                tg6Var.addView(this.U, g2i.e(-1, -1, 51));
                z77Var = this.M0;
                if (z77Var != null && (facVar = z77Var.k) != null && (mfcVar = facVar.media) != null && !TextUtils.isEmpty(mfcVar.address)) {
                    ng6 ng6Var3 = this.T;
                    ng6Var3.L = this.M0.k.media.address;
                    ng6Var3.Q();
                }
                this.U.setOnScrollListener(new lg6(this, b2));
                ((ad3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new sv3(this, context, (byte) 23));
                this.U.setOnItemClickListener(new fb9(this) { // from class: fg6
                    public final /* synthetic */ vg6 b;

                    {
                        this.b = this;
                    }

                    @Override // fb9
                    public final void f(int i5, View view) {
                        z77 z77Var6;
                        mgc mgcVar;
                        byte b6 = b;
                        vg6 vg6Var = this.b;
                        switch (b6) {
                            case 0:
                                vg6Var.t0 = -1L;
                                byte b7 = vg6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i5 == 1 && (z77Var6 = vg6Var.M0) != null && (!z77Var6.Q3() || b7 == 6)) {
                                            p55 p55Var = vg6Var.I;
                                            if (p55Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                lyb lybVar = vg6Var.M0.k.media.geo;
                                                p55Var.b(((wii) j).newCameraUpdateLatLngZoom(new jn5(lybVar.lat, lybVar._long), vg6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b7 != 2) {
                                            if (vg6Var.P0 != null && vg6Var.D0 != null) {
                                                xfc xfcVar = new xfc();
                                                nyb nybVar = new nyb();
                                                xfcVar.geo = nybVar;
                                                nybVar.lat = pm.c0(vg6Var.D0.getLatitude());
                                                xfcVar.geo._long = pm.c0(vg6Var.D0.getLongitude());
                                                vg6Var.P0.c(xfcVar, vg6Var.Q0, true, 0, 0L);
                                                vg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !vg6Var.getLocationController().i(vg6Var.p0) || vg6Var.T.d(i5) != 7) {
                                            if (b7 != 2 || !vg6Var.getLocationController().i(vg6Var.p0) || vg6Var.T.d(i5) != 6) {
                                                if ((i5 != 2 || b7 != 1) && ((i5 != 1 || b7 != 2) && (i5 != 3 || b7 != 3))) {
                                                    Object I = vg6Var.T.I(i5);
                                                    if (!(I instanceof mgc)) {
                                                        if (I instanceof qg6) {
                                                            qg6 qg6Var = (qg6) I;
                                                            vg6Var.t0 = qg6Var.a;
                                                            if (vg6Var.u0) {
                                                                vg6Var.u0 = false;
                                                                vg6Var.Z0();
                                                            }
                                                            vg6Var.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), vg6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        vg6Var.P0.c((mgc) I, vg6Var.Q0, true, 0, 0L);
                                                        vg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!vg6Var.getLocationController().i(vg6Var.p0)) {
                                                    vg6Var.K0(false);
                                                    break;
                                                } else {
                                                    vg6Var.getLocationController().k(vg6Var.p0);
                                                    vg6Var.T.f();
                                                    vg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                vg6Var.K0(vg6Var.getLocationController().h(vg6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            vg6Var.getLocationController().k(vg6Var.p0);
                                            vg6Var.T.f();
                                            vg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        p55 p55Var2 = vg6Var.I;
                                        if (p55Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            lyb lybVar2 = vg6Var.K0.geo_point;
                                            p55Var2.b(((wii) j2).newCameraUpdateLatLngZoom(new jn5(lybVar2.lat, lybVar2._long), vg6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (mgcVar = (mgc) vg6Var.T.I(i5)) != null) {
                                    if (vg6Var.p0 != 0) {
                                        bf[] bfVarArr = {new bf(3, null, vg6Var.getParentActivity())};
                                        k2e k2eVar = new k2e();
                                        k2eVar.address = mgcVar.address;
                                        k2eVar.channel = vg6Var.getMessagesController().j1(-vg6Var.p0);
                                        b2c b2cVar = new b2c((byte) 0);
                                        k2eVar.geo_point = b2cVar;
                                        lyb lybVar3 = mgcVar.geo;
                                        b2cVar.lat = lybVar3.lat;
                                        b2cVar._long = lybVar3._long;
                                        bfVarArr[0].setOnCancelListener(new mu0(vg6Var, vg6Var.getConnectionsManager().sendRequest(k2eVar, new ub5(vg6Var, bfVarArr, mgcVar, b9)), b8));
                                        vg6Var.showDialog(bfVarArr[0]);
                                        break;
                                    } else {
                                        vg6Var.P0.c(mgcVar, 4, true, 0, 0L);
                                        vg6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                vg6Var.A0(i5);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                tg6Var.addView(this.S, tg6Var.indexOfChild(this.U), g2i.e(-1, -1, 51));
                gn5 onCreateMapView = ((wii) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((o2a) ((hm2) onCreateMapView).b).setAlpha(0.0f);
                gn5 gn5Var = this.K;
                hm2 hm2Var = (hm2) gn5Var;
                hm2Var.c = new gg6(this, b);
                hm2Var.d = new gg6(this, b2);
                hm2Var.e = new hg6(this, (byte) 7);
                new Thread(new ig6(this, gn5Var, b2)).start();
                z77Var2 = this.M0;
                if (z77Var2 != null) {
                    if (this.K0 == null) {
                        if (iqbVar != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, g2i.e(62, 76, 49));
                            wf0 wf0Var = new wf0(context);
                            wf0Var.setRoundRadius(pm.M(26.0f));
                            iqb iqbVar2 = iqbVar;
                            wf0Var.g(iqbVar2, new nd0(iqbVar2));
                            frameLayout2.addView(wf0Var, g2i.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView m = of4.m(context, R.drawable.map_pin2);
                            this.S.addView(m, g2i.e(28, 48, 49));
                            this.X = m;
                        }
                        rb9 rb9Var = new rb9(context, null);
                        this.V = rb9Var;
                        byte b6 = 8;
                        rb9Var.setVisibility(8);
                        this.V.setLayoutManager(new l86(1, false));
                        u42 u42Var2 = new u42(this, context, getResourceProvider(), b5 == 8);
                        this.W = u42Var2;
                        u42Var2.n = new gg6(this, b6);
                        tg6Var.addView(this.V, g2i.e(-1, -1, 51));
                        this.V.setOnScrollListener(new lg6(this, b));
                        this.V.setOnItemClickListener(new fb9(this) { // from class: fg6
                            public final /* synthetic */ vg6 b;

                            {
                                this.b = this;
                            }

                            @Override // fb9
                            public final void f(int i5, View view) {
                                z77 z77Var6;
                                mgc mgcVar;
                                byte b62 = b2;
                                vg6 vg6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        vg6Var.t0 = -1L;
                                        byte b7 = vg6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i5 == 1 && (z77Var6 = vg6Var.M0) != null && (!z77Var6.Q3() || b7 == 6)) {
                                                    p55 p55Var = vg6Var.I;
                                                    if (p55Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        lyb lybVar = vg6Var.M0.k.media.geo;
                                                        p55Var.b(((wii) j).newCameraUpdateLatLngZoom(new jn5(lybVar.lat, lybVar._long), vg6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b7 != 2) {
                                                    if (vg6Var.P0 != null && vg6Var.D0 != null) {
                                                        xfc xfcVar = new xfc();
                                                        nyb nybVar = new nyb();
                                                        xfcVar.geo = nybVar;
                                                        nybVar.lat = pm.c0(vg6Var.D0.getLatitude());
                                                        xfcVar.geo._long = pm.c0(vg6Var.D0.getLongitude());
                                                        vg6Var.P0.c(xfcVar, vg6Var.Q0, true, 0, 0L);
                                                        vg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !vg6Var.getLocationController().i(vg6Var.p0) || vg6Var.T.d(i5) != 7) {
                                                    if (b7 != 2 || !vg6Var.getLocationController().i(vg6Var.p0) || vg6Var.T.d(i5) != 6) {
                                                        if ((i5 != 2 || b7 != 1) && ((i5 != 1 || b7 != 2) && (i5 != 3 || b7 != 3))) {
                                                            Object I = vg6Var.T.I(i5);
                                                            if (!(I instanceof mgc)) {
                                                                if (I instanceof qg6) {
                                                                    qg6 qg6Var = (qg6) I;
                                                                    vg6Var.t0 = qg6Var.a;
                                                                    if (vg6Var.u0) {
                                                                        vg6Var.u0 = false;
                                                                        vg6Var.Z0();
                                                                    }
                                                                    vg6Var.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), vg6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                vg6Var.P0.c((mgc) I, vg6Var.Q0, true, 0, 0L);
                                                                vg6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!vg6Var.getLocationController().i(vg6Var.p0)) {
                                                            vg6Var.K0(false);
                                                            break;
                                                        } else {
                                                            vg6Var.getLocationController().k(vg6Var.p0);
                                                            vg6Var.T.f();
                                                            vg6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        vg6Var.K0(vg6Var.getLocationController().h(vg6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    vg6Var.getLocationController().k(vg6Var.p0);
                                                    vg6Var.T.f();
                                                    vg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                p55 p55Var2 = vg6Var.I;
                                                if (p55Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    lyb lybVar2 = vg6Var.K0.geo_point;
                                                    p55Var2.b(((wii) j2).newCameraUpdateLatLngZoom(new jn5(lybVar2.lat, lybVar2._long), vg6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (mgcVar = (mgc) vg6Var.T.I(i5)) != null) {
                                            if (vg6Var.p0 != 0) {
                                                bf[] bfVarArr = {new bf(3, null, vg6Var.getParentActivity())};
                                                k2e k2eVar = new k2e();
                                                k2eVar.address = mgcVar.address;
                                                k2eVar.channel = vg6Var.getMessagesController().j1(-vg6Var.p0);
                                                b2c b2cVar = new b2c((byte) 0);
                                                k2eVar.geo_point = b2cVar;
                                                lyb lybVar3 = mgcVar.geo;
                                                b2cVar.lat = lybVar3.lat;
                                                b2cVar._long = lybVar3._long;
                                                bfVarArr[0].setOnCancelListener(new mu0(vg6Var, vg6Var.getConnectionsManager().sendRequest(k2eVar, new ub5(vg6Var, bfVarArr, mgcVar, b9)), b8));
                                                vg6Var.showDialog(bfVarArr[0]);
                                                break;
                                            } else {
                                                vg6Var.P0.c(mgcVar, 4, true, 0, 0L);
                                                vg6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        vg6Var.A0(i5);
                                        break;
                                }
                            }
                        });
                        z77 z77Var6 = this.M0;
                        if (z77Var6 != null && b5 == 6) {
                            ng6 ng6Var4 = this.T;
                            ng6Var4.R = z77Var6;
                            ng6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(pm.M(10.0f));
                            undoViewArr[i5].setTranslationZ(pm.M(5.0f));
                            FrameLayout.LayoutParams d = g2i.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = pm.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i5], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = ave.dj;
                            bwe.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        xh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        tg6Var.addView(this.navigationBarFadeView, g2i.e(-1, 0, 80));
                        baseSimpleGlass.k(tg6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new xc0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        rb9 rb9Var2 = this.V;
                        if (rb9Var2 != null) {
                            this.glassEngine.b(rb9Var2);
                        }
                        if (baseSimpleGlass.h != null && oia.f()) {
                            this.h0 = new lo6(new hg6(this, (byte) 2));
                        }
                        k0();
                        W0();
                        return this.fragmentView;
                    }
                }
            }
        }
        iqbVar = O0;
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        wj5 wj5Var3 = new wj5(context, 1);
        this.s = wj5Var3;
        wj5Var3.setLayerType(i, null);
        wj5 wj5Var22 = this.s;
        wj5Var22.d = 4000L;
        wj5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, pm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, g2i.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, pm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        tg6Var.addView(this.e, g2i.c(-1.0f, -1));
        this.e.setOnTouchListener(new n42((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        bwe.s(this.f, ave.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, g2i.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = ave.R5;
        bwe.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(pm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(rf6.M0(2131747715, null));
        TextView l2 = dd8.l(this.e, this.h, g2i.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = l2;
        bwe.X(l2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pm.M(40.0f), 0, pm.M(40.0f), 0);
        this.e.addView(this.n, g2i.t(-2, -2, 17, 0, 6, 0, 0));
        this.U = new pv((byte) 28, context, (Object) this);
        cn0 c22 = getBaseSimpleGlass().g.c(this.U, null, false);
        hn0 hn0Var2 = new hn0(getResourceProvider());
        hn0Var2.e = new fz((byte) 23);
        hn0Var2.f(-1, 553648127);
        hn0Var2.e(0, 0);
        hn0Var2.d(372454195, 0);
        float O2 = pm.O(8.0f);
        float f2 = -pm.O(0.6666667f);
        hn0Var2.n = O2;
        hn0Var2.r = f2;
        hn0Var2.f = pm.O(0.55f);
        hn0Var2.h = 0.0f;
        c22.q(hn0Var2);
        c22.t(pm.M(29.0f), pm.M(29.0f), 0.0f, 0.0f);
        c22.r(pm.M(12.0f));
        this.c0 = c22;
        pv pvVar3 = this.U;
        ng6 ng6Var22 = new ng6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = ng6Var22;
        pvVar3.setAdapter(ng6Var22);
        pv pvVar22 = this.U;
        l86 l86Var2 = new l86(1, false);
        this.Y = l86Var2;
        pvVar22.setLayoutManager(l86Var2);
        if (this.W0 != null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        tg6Var.addView(this.U, g2i.e(-1, -1, 51));
        z77Var = this.M0;
        if (z77Var != null) {
            ng6 ng6Var32 = this.T;
            ng6Var32.L = this.M0.k.media.address;
            ng6Var32.Q();
        }
        this.U.setOnScrollListener(new lg6(this, b2));
        ((ad3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new sv3(this, context, (byte) 23));
        this.U.setOnItemClickListener(new fb9(this) { // from class: fg6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // fb9
            public final void f(int i52, View view2) {
                z77 z77Var62;
                mgc mgcVar;
                byte b62 = b;
                vg6 vg6Var = this.b;
                switch (b62) {
                    case 0:
                        vg6Var.t0 = -1L;
                        byte b7 = vg6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i52 == 1 && (z77Var62 = vg6Var.M0) != null && (!z77Var62.Q3() || b7 == 6)) {
                                    p55 p55Var = vg6Var.I;
                                    if (p55Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        lyb lybVar = vg6Var.M0.k.media.geo;
                                        p55Var.b(((wii) j).newCameraUpdateLatLngZoom(new jn5(lybVar.lat, lybVar._long), vg6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b7 != 2) {
                                    if (vg6Var.P0 != null && vg6Var.D0 != null) {
                                        xfc xfcVar = new xfc();
                                        nyb nybVar = new nyb();
                                        xfcVar.geo = nybVar;
                                        nybVar.lat = pm.c0(vg6Var.D0.getLatitude());
                                        xfcVar.geo._long = pm.c0(vg6Var.D0.getLongitude());
                                        vg6Var.P0.c(xfcVar, vg6Var.Q0, true, 0, 0L);
                                        vg6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !vg6Var.getLocationController().i(vg6Var.p0) || vg6Var.T.d(i52) != 7) {
                                    if (b7 != 2 || !vg6Var.getLocationController().i(vg6Var.p0) || vg6Var.T.d(i52) != 6) {
                                        if ((i52 != 2 || b7 != 1) && ((i52 != 1 || b7 != 2) && (i52 != 3 || b7 != 3))) {
                                            Object I = vg6Var.T.I(i52);
                                            if (!(I instanceof mgc)) {
                                                if (I instanceof qg6) {
                                                    qg6 qg6Var = (qg6) I;
                                                    vg6Var.t0 = qg6Var.a;
                                                    if (vg6Var.u0) {
                                                        vg6Var.u0 = false;
                                                        vg6Var.Z0();
                                                    }
                                                    vg6Var.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), vg6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                vg6Var.P0.c((mgc) I, vg6Var.Q0, true, 0, 0L);
                                                vg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!vg6Var.getLocationController().i(vg6Var.p0)) {
                                            vg6Var.K0(false);
                                            break;
                                        } else {
                                            vg6Var.getLocationController().k(vg6Var.p0);
                                            vg6Var.T.f();
                                            vg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        vg6Var.K0(vg6Var.getLocationController().h(vg6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    vg6Var.getLocationController().k(vg6Var.p0);
                                    vg6Var.T.f();
                                    vg6Var.finishFragment();
                                    break;
                                }
                            } else {
                                p55 p55Var2 = vg6Var.I;
                                if (p55Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    lyb lybVar2 = vg6Var.K0.geo_point;
                                    p55Var2.b(((wii) j2).newCameraUpdateLatLngZoom(new jn5(lybVar2.lat, lybVar2._long), vg6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (mgcVar = (mgc) vg6Var.T.I(i52)) != null) {
                            if (vg6Var.p0 != 0) {
                                bf[] bfVarArr = {new bf(3, null, vg6Var.getParentActivity())};
                                k2e k2eVar = new k2e();
                                k2eVar.address = mgcVar.address;
                                k2eVar.channel = vg6Var.getMessagesController().j1(-vg6Var.p0);
                                b2c b2cVar = new b2c((byte) 0);
                                k2eVar.geo_point = b2cVar;
                                lyb lybVar3 = mgcVar.geo;
                                b2cVar.lat = lybVar3.lat;
                                b2cVar._long = lybVar3._long;
                                bfVarArr[0].setOnCancelListener(new mu0(vg6Var, vg6Var.getConnectionsManager().sendRequest(k2eVar, new ub5(vg6Var, bfVarArr, mgcVar, b9)), b8));
                                vg6Var.showDialog(bfVarArr[0]);
                                break;
                            } else {
                                vg6Var.P0.c(mgcVar, 4, true, 0, 0L);
                                vg6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        vg6Var.A0(i52);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        tg6Var.addView(this.S, tg6Var.indexOfChild(this.U), g2i.e(-1, -1, 51));
        gn5 onCreateMapView2 = ((wii) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((o2a) ((hm2) onCreateMapView2).b).setAlpha(0.0f);
        gn5 gn5Var2 = this.K;
        hm2 hm2Var2 = (hm2) gn5Var2;
        hm2Var2.c = new gg6(this, b);
        hm2Var2.d = new gg6(this, b2);
        hm2Var2.e = new hg6(this, (byte) 7);
        new Thread(new ig6(this, gn5Var2, b2)).start();
        z77Var2 = this.M0;
        if (z77Var2 != null) {
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ng6 ng6Var;
        ng6 ng6Var2;
        if (i == ws7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == ws7.E4) {
            this.n0 = false;
            ng6 ng6Var3 = this.T;
            if (ng6Var3 != null) {
                ng6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == ws7.F4) {
            this.n0 = true;
            ng6 ng6Var4 = this.T;
            if (ng6Var4 != null) {
                ng6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == ws7.M4) {
            ng6 ng6Var5 = this.T;
            if (ng6Var5 != null) {
                ng6Var5.f();
            }
            Z0();
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            boolean z = false;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                z77 z77Var = (z77) arrayList.get(i3);
                boolean Q3 = z77Var.Q3();
                fac facVar = z77Var.k;
                if (Q3) {
                    j0(facVar);
                    z = true;
                } else if ((facVar.action instanceof lbc) && nth.D(z77.E0(facVar))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    oj3 oj3Var = this.O;
                    if (oj3Var != null) {
                        oj3Var.t();
                        this.O = null;
                    }
                }
            }
            if (!z || (ng6Var2 = this.T) == null) {
                return;
            }
            ng6Var2.N(this.r0);
            return;
        }
        if (i == ws7.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                z77 z77Var2 = (z77) arrayList2.get(i4);
                if (z77Var2.Q3()) {
                    fac facVar2 = z77Var2.k;
                    bnc bncVar = facVar2.from_id;
                    qg6 qg6Var = (qg6) this.s0.f(bncVar != null ? z77.G1(bncVar) : z77.E0(facVar2));
                    if (qg6Var != null) {
                        hh6 h = getLocationController().h(longValue);
                        if (h == null || h.b != z77Var2.j1()) {
                            fac facVar3 = z77Var2.k;
                            qg6Var.b = facVar3;
                            lyb lybVar = facVar3.media.geo;
                            jn5 jn5Var = new jn5(lybVar.lat, lybVar._long);
                            qg6Var.e.b(jn5Var);
                            if (this.t0 == qg6Var.a) {
                                this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
                            }
                            o55 o55Var = qg6Var.f;
                            if (o55Var != null) {
                                o55Var.a();
                                qg6Var.f.b(jn5Var);
                                int i5 = z77Var2.k.media.heading;
                                if (i5 != 0) {
                                    qg6Var.f.c(i5);
                                    if (!qg6Var.g) {
                                        qg6Var.f.a.a(n3h.b(R.drawable.map_pin_cone2));
                                        qg6Var.g = true;
                                    }
                                } else if (qg6Var.g) {
                                    qg6Var.f.c(0.0f);
                                    qg6Var.f.a.a(n3h.b(R.drawable.map_pin_circle));
                                    qg6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (ng6Var = this.T) != null) {
                ng6Var.f();
                a29 a29Var = this.R;
                if (a29Var != null) {
                    a29Var.c(true);
                }
            }
            if (z2) {
                Z0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean finishFragment(boolean z) {
        if (I0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            UndoView[] undoViewArr = this.x;
            if (i >= undoViewArr.length) {
                break;
            }
            arrayList.add(new dwe(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.oj));
            i++;
        }
        arrayList.add(new dwe(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.b5));
        woa woaVar = this.r;
        arrayList.add(new dwe(woaVar != null ? woaVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.d5));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.bj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.cj));
        arrayList.add(new dwe((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.hj));
        arrayList.add(new dwe(this.U, 393216, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Wi));
        arrayList.add(new dwe(this.U, 393216, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Zi));
        arrayList.add(new dwe(this.U, 393248, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Vi));
        arrayList.add(new dwe(this.U, 393248, new Class[]{u8a.class}, new String[]{"imageView"}, (Drawable[]) null, (cwe) null, ave.Yi));
        arrayList.add(new dwe(this.U, 196608, new Class[]{jh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (cwe) null, ave.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(getThemedColor(ave.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final qg6 j0(fac facVar) {
        Location location;
        lyb lybVar = facVar.media.geo;
        double d = lybVar.lat;
        double d2 = lybVar._long;
        long G1 = z77.G1(facVar.from_id);
        bm6 bm6Var = this.s0;
        qg6 qg6Var = (qg6) bm6Var.f(G1);
        if (qg6Var == null) {
            qg6Var = new qg6();
            qg6Var.b = facVar;
            if (facVar.from_id instanceof wnc) {
                qg6Var.c = getMessagesController().b2(Long.valueOf(qg6Var.b.from_id.user_id));
                qg6Var.a = qg6Var.b.from_id.user_id;
            } else {
                long E0 = z77.E0(facVar);
                if (nth.D(E0)) {
                    qg6Var.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    qg6Var.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                qg6Var.a = E0;
            }
            P0(qg6Var);
            try {
                lh3 lh3Var = (lh3) ((wii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                kp6 kp6Var = (kp6) lh3Var.b;
                kp6 kp6Var2 = (kp6) lh3Var.b;
                kp6Var.a = new LatLng(d, d2);
                Bitmap p0 = p0(qg6Var);
                if (p0 != null) {
                    kp6Var2.d = n3h.a(p0);
                    kp6Var2.e = 0.5f;
                    kp6Var2.f = 0.8010882f;
                    qg6Var.e = this.I.a(lh3Var);
                    if (!iif.D(qg6Var.c)) {
                        lh3 lh3Var2 = (lh3) ((wii) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((kp6) lh3Var2.b).a = new LatLng(d, d2);
                        kp6 kp6Var3 = (kp6) lh3Var2.b;
                        kp6Var3.r = true;
                        kp6Var3.e = 0.5f;
                        kp6Var3.f = 0.5f;
                        o55 a = this.I.a(lh3Var2);
                        qg6Var.f = a;
                        int i = facVar.media.heading;
                        if (i != 0) {
                            a.c(i);
                            qg6Var.f.a.a(n3h.b(R.drawable.map_pin_cone2));
                            qg6Var.g = true;
                        } else {
                            a.c(0.0f);
                            qg6Var.f.a.a(n3h.b(R.drawable.map_pin_circle));
                            qg6Var.g = false;
                        }
                    }
                    this.r0.add(qg6Var);
                    bm6Var.k(qg6Var.a, qg6Var);
                    hh6 h = getLocationController().h(this.p0);
                    if (qg6Var.a == getUserConfig().e() && h != null && qg6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        jp6 jp6Var = qg6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        jp6Var.getClass();
                        try {
                            wui wuiVar = (wui) jp6Var.a;
                            Parcel R = wuiVar.R();
                            hug.b(R, latLng);
                            wuiVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new gq2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        } else {
            qg6Var.b = facVar;
            jp6 jp6Var2 = qg6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            jp6Var2.getClass();
            try {
                wui wuiVar2 = (wui) jp6Var2.a;
                Parcel R2 = wuiVar2.R();
                hug.b(R2, latLng2);
                wuiVar2.V(R2, 3);
                if (this.t0 == qg6Var.a) {
                    this.I.b(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
                }
            } catch (RemoteException e3) {
                scg.j(e3);
                return null;
            }
        }
        a29 a29Var = this.R;
        if (a29Var != null) {
            a29Var.c(true);
        }
        Z0();
        return qg6Var;
    }

    public final void k0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        ut5 ut5Var = this.mSystemInsets;
        int i = ut5Var.b;
        int i2 = ut5Var.d;
        FrameLayout frameLayout = this.a0;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = xh0.h(i) - pm.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.a0.requestLayout();
            }
        }
        this.U.setClipToPadding(false);
        this.U.setPadding(0, 0, 0, i2);
        rb9 rb9Var = this.V;
        if (rb9Var != null) {
            rb9Var.setClipToPadding(false);
            xh0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            u0(false);
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = ave.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        rb9 rb9Var = this.V;
        if (rb9Var != null && rb9Var.getVisibility() == 0) {
            rb9 rb9Var2 = this.V;
            pm0.a(rb9Var2, canvas, rectF, rb9Var2, viewGroup);
            return;
        }
        if (this.S.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.S.getX(), this.S.getY());
            canvas.clipRect(0.0f, 0.0f, this.S.getWidth(), viewGroup.getHeight() - this.S.getY());
            Drawable background = this.S.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            gn5 gn5Var = this.K;
            o2a o2aVar = gn5Var != null ? (o2a) ((hm2) gn5Var).b : null;
            if (o2aVar != null && o2aVar.getParent() == this.S && o2aVar.getVisibility() == 0 && o2aVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && xrf.c(this.g0, this.S, rectF2)) {
                    if (o2aVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (o2aVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(o2aVar.getX(), o2aVar.getY(), o2aVar.getX() + o2aVar.getWidth(), o2aVar.getY() + o2aVar.getHeight());
                    this.h0.a(canvas, rectF2, o2aVar.getAlpha());
                }
            }
            View view = this.X;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.U.getVisibility() == 0) {
            int M = pm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(ws7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            pv pvVar = this.U;
            pm0.a(pvVar, canvas2, rectF, pvVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        cn0 cn0Var = this.c0;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        pv pvVar = this.U;
        if (pvVar != null) {
            pvVar.invalidate();
        }
        if (this.I != null) {
            int i = pm.B(getThemedColor(ave.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((wii) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    oj3 oj3Var = this.O;
                    if (oj3Var != null) {
                        oj3Var.B(-1);
                        this.O.x(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                oj3 oj3Var2 = this.O;
                if (oj3Var2 != null) {
                    oj3Var2.B(-16777216);
                    this.O.x(TLObject.FLAG_29);
                }
            }
            L0();
        }
    }

    public final boolean n0() {
        if (q0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = ave.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = rf6.M0(2131749189, null);
                    alertDialog$Builder.j(rf6.M0(2131751729, null), new gg6(this, (byte) 5));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        r9i xzhVar;
        if (this.I == null) {
            return;
        }
        List<nn5> asList = Arrays.asList(new mn5(), new ln5());
        cn5 onCreateCircleOptions = ((wii) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        ii2 ii2Var = (ii2) ((b93) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        ii2Var.getClass();
        ii2Var.a = latLng;
        double d = i;
        ii2 ii2Var2 = (ii2) ((b93) onCreateCircleOptions).a;
        ii2Var2.b = d;
        if (z0()) {
            ii2Var2.d = -1771658281;
            ii2Var2.e = 476488663;
        } else {
            ii2Var2.d = -1774024971;
            ii2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (nn5 nn5Var : asList) {
            if (nn5Var instanceof mn5) {
                arrayList.add(new k63(20.0f, (byte) 1));
            } else if (nn5Var instanceof ln5) {
                arrayList.add(new k63(20.0f, (byte) 0));
            }
        }
        ii2Var2.r = arrayList;
        ii2Var2.c = 2.0f;
        p55 p55Var = this.I;
        nw3 nw3Var = p55Var.a;
        nw3Var.getClass();
        try {
            mjh mjhVar = (mjh) nw3Var.b;
            Parcel R = mjhVar.R();
            hug.b(R, ii2Var2);
            Parcel Q = mjhVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = h5i.b;
            if (readStrongBinder == null) {
                xzhVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                xzhVar = queryLocalInterface instanceof r9i ? (r9i) queryLocalInterface : new xzh(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            gi2 gi2Var = new gi2(xzhVar);
            oj3 oj3Var = new oj3(p55Var, gi2Var, (byte) 12);
            p55Var.c.put(gi2Var, oj3Var);
            this.O = oj3Var;
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a29 a29Var = this.R;
        if (a29Var == null) {
            gn5 gn5Var = this.K;
            if (gn5Var == null || ((GLSurfaceView) ((hm2) gn5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            a29Var.a();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ws7.s);
        ws7.e().b(this, ws7.E4);
        ws7.e().b(this, ws7.F4);
        ws7.e().b(this, ws7.M4);
        z77 z77Var = this.M0;
        if (z77Var != null && z77Var.Q3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, ws7.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lo6 lo6Var = this.h0;
        if (lo6Var != null) {
            lo6Var.i = true;
            lo6Var.g = false;
            lo6Var.f();
            lo6Var.d = null;
            lo6Var.e = null;
            lo6Var.f = null;
        }
        ws7.e().n(this, ws7.E4);
        ws7.e().n(this, ws7.F4);
        ws7.e().n(this, ws7.M4);
        getNotificationCenter().n(this, ws7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, ws7.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((oh2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            gn5 gn5Var = this.K;
            if (gn5Var != null) {
                ((hm2) gn5Var).C();
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        ng6 ng6Var = this.T;
        if (ng6Var != null) {
            ng6Var.F();
        }
        u42 u42Var = this.W;
        if (u42Var != null) {
            u42Var.F();
        }
        hg6 hg6Var = this.T0;
        if (hg6Var != null) {
            pm.r(hg6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qg6 qg6Var = (qg6) arrayList.get(i);
            ImageReceiver imageReceiver = qg6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                qg6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        qqf qqfVar;
        super.onLowMemory();
        gn5 gn5Var = this.K;
        if (gn5Var == null || !this.A0 || (qqfVar = (qqf) ((er2) ((o2a) ((hm2) gn5Var).b).b).a) == null) {
            return;
        }
        try {
            t9i t9iVar = (t9i) qqfVar.c;
            t9iVar.V(t9iVar.R(), 6);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gn5 gn5Var = this.K;
        if (gn5Var != null && this.A0) {
            try {
                ((hm2) gn5Var).E();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(true, 0);
        }
        this.B0 = false;
        U0();
        if (this.J0 != null) {
            try {
                ((oh2) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
        X0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        pm.C2(getParentActivity(), this.classGuid);
        gn5 gn5Var = this.K;
        if (gn5Var != null && this.A0) {
            try {
                ((hm2) gn5Var).G();
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        u0(true);
        if (q0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        hg6 hg6Var = this.T0;
        if (hg6Var != null) {
            pm.r(hg6Var);
            pm.i3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            woa woaVar = this.r;
            if (woaVar == null || woaVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(ave.d5));
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((o2a) ((hm2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((o2a) ((hm2) this.K).b).getParent()).removeView((o2a) ((hm2) this.K).b);
            }
        } catch (Exception unused) {
        }
        c6 c6Var = this.S;
        if (c6Var != null) {
            c6Var.addView((o2a) ((hm2) this.K).b, 0, g2i.e(-1, w0(), 51));
            V0(false);
            F0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((o2a) ((hm2) this.K).b, 0, g2i.e(-1, -1, 51));
        }
    }

    public final Bitmap p0(qg6 qg6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pm.M(62.0f), pm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, pm.M(62.0f), pm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                nd0 nd0Var = new nd0((wue) null);
                s8d s8dVar = qg6Var.c;
                if (s8dVar != null) {
                    nd0Var.p(s8dVar);
                } else {
                    iqb iqbVar = qg6Var.d;
                    if (iqbVar != null) {
                        nd0Var.o(iqbVar);
                    }
                }
                canvas.translate(pm.M(6.0f), pm.M(6.0f));
                nd0Var.setBounds(0, 0, pm.M(50.0f), pm.M(50.0f));
                nd0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = qg6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : qg6Var.h.m();
                if (m != null && !m.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(m, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = pm.M(50.0f) / m.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(pm.M(6.0f), pm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(pm.M(6.0f), pm.M(6.0f), pm.M(56.0f), pm.M(56.0f));
                    canvas.drawRoundRect(rectF, pm.M(25.0f), pm.M(25.0f), paint);
                }
                canvas.restore();
                try {
                    canvas.setBitmap(null);
                    return createBitmap;
                } catch (Exception unused) {
                    return createBitmap;
                }
            } catch (Throwable th) {
                th = th;
                bitmap = createBitmap;
                qe4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof gu1;
    }

    public final void r0(ArrayList arrayList) {
        en5 onCreateLatLngBoundsBuilder = this.q0 ? ((wii) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            fac facVar = (fac) arrayList.get(i);
            int i2 = facVar.date;
            mfc mfcVar = facVar.media;
            int i3 = mfcVar.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    lyb lybVar = mfcVar.geo;
                    ((ej4) onCreateLatLngBoundsBuilder).D1(new jn5(lybVar.lat, lybVar._long));
                }
                j0(facVar);
                if (this.c.getVisibility() != 8 && z77.G1(facVar.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new qg4((Object) this, (byte) 24)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.q0) {
                this.U.C0(0, pm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.Q3()) {
                try {
                    ej4 ej4Var = (ej4) onCreateLatLngBoundsBuilder;
                    jn5 a = ej4Var.E().a();
                    jn5 H0 = H0(a, 100.0d, 100.0d);
                    ej4Var.D1(H0(a, -100.0d, -100.0d));
                    ej4Var.D1(H0);
                    n55 E = ej4Var.E();
                    if (arrayList.size() > 1) {
                        try {
                            bn5 newCameraUpdateLatLngBounds = ((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(E, pm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            qe4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean t0() {
        boolean z;
        boolean z2;
        fac facVar;
        mfc mfcVar;
        int i;
        boolean z3 = false;
        if (this.I != null) {
            ArrayList arrayList = new ArrayList();
            int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
            ArrayList arrayList2 = this.r0;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                qg6 qg6Var = (qg6) arrayList2.get(i2);
                o55 o55Var = qg6Var.e;
                if (o55Var != null && (facVar = qg6Var.b) != null && (mfcVar = facVar.media) != null && ((i = mfcVar.period) == Integer.MAX_VALUE || facVar.date + i > currentTime)) {
                    arrayList.add(o55Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new jn5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    en5 onCreateLatLngBoundsBuilder = ((wii) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        jn5 jn5Var = (jn5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((ej4) onCreateLatLngBoundsBuilder).D1(jn5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = jn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = jn5Var.b;
                                if (d6 < d3) {
                                    d3 = d6;
                                }
                                if (d6 > d4) {
                                    d4 = d6;
                                }
                                i3++;
                                z3 = z;
                                size2 = i4;
                            } catch (Exception e) {
                                e = e;
                                qe4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            qe4.g(e, z2);
                            return z;
                        }
                    }
                    z = z3;
                    z2 = true;
                    double d7 = (d2 + d) / 2.0d;
                    double d8 = (d3 + d4) / 2.0d;
                    double radians = Math.toRadians(d - d2) * 6366198.0d;
                    double radians2 = Math.toRadians(d4 - d3) * 6366198.0d * Math.cos(Math.toRadians(d7));
                    if (radians < 30.0d || radians2 < 30.0d) {
                        ej4 ej4Var = (ej4) onCreateLatLngBoundsBuilder;
                        ej4Var.D1(new jn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        ej4Var.D1(new jn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((wii) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((ej4) onCreateLatLngBoundsBuilder).E(), pm.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    public final void u0(boolean z) {
        if (this.U != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.Q0;
                if (b == 6) {
                    this.R0 = zo6.A(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = zo6.A(73.0f, measuredHeight, i);
                } else {
                    this.R0 = zo6.A(66.0f, measuredHeight, i);
                }
                og6 og6Var = this.U0;
                if (og6Var != null && og6Var.Y(8) > 0) {
                    this.R0 -= pm.M(200.0f);
                }
                this.f0 = pm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = pm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((o2a) ((hm2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = w0();
                    p55 p55Var = this.I;
                    if (p55Var != null) {
                        p55Var.n(pm.M(70.0f), 0, pm.M(70.0f), v0());
                    }
                    ((o2a) ((hm2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (!z) {
                    V0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.Y.g1(0, -pm.M(i2));
                V0(false);
                this.U.post(new hw1(this, i2, b2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final int v0() {
        return pm.M(10.0f) + this.k0 + this.f0;
    }

    public final int w0() {
        return pm.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean x0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(z77.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            r0(arrayList);
        }
        if (nth.y(this.p0)) {
            iqb O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (gd2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        obe obeVar = new obe();
        long E0 = z77.E0(this.M0.k);
        obeVar.peer = getMessagesController().n1(E0);
        obeVar.limit = 100;
        getConnectionsManager().sendRequest(obeVar, new hv2(this, E0, (byte) 2));
        return arrayList != null;
    }

    public final UndoView y0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(true, 2);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final boolean z0() {
        return (getResourceProvider() == null && ave.I.o()) || pm.B(getThemedColor(ave.X5)) < 0.721f;
    }
}
