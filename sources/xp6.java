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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class xp6 extends e implements a38 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public bu2 F0;
    public lc5 G0;
    public boolean H;
    public boolean H0;
    public mc5 I;
    public sv5 I0;
    public uv5 J;
    public fp6 J0;
    public zv5 K;
    public b2c K0;
    public uv5 L;
    public b2c L0;
    public boolean M;
    public vh7 M0;
    public float N;
    public boolean N0;
    public ti4 O;
    public boolean O0;
    public double P;
    public tp6 P0;
    public boolean Q;
    public final byte Q0;
    public qe9 R;
    public int R0;
    public b6 S;
    public rp6 S0;
    public np6 T;
    public gp6 T0;
    public cw U;
    public qp6 U0;
    public oo9 V;
    public mh5 V0;
    public x72 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public xh6 Y;
    public boolean Y0;
    public u4b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public eo0 c0;
    public u4b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public vx6 h0;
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
    public u4b r;
    public final ArrayList r0;
    public ns5 s;
    public final fv6 s0;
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
    public xp6(int i) {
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
        this.s0 = new fv6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (an.q.x - a.getCurrentActionBarHeight()) - an.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        an.b0();
    }

    public static cw5 H0(cw5 cw5Var, double d, double d2) {
        double d3 = cw5Var.a;
        return new cw5(d3 + Math.toDegrees(d / 6366198.0d), cw5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public static View t0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View t0 = t0(viewGroup.getChildAt(i), cls);
            if (t0 != null) {
                return t0;
            }
        }
        return null;
    }

    public final boolean A0() {
        return (getResourceProvider() == null && ord.I.o()) || an.B(getThemedColor(ord.X5)) < 0.721f;
    }

    public final /* synthetic */ void B0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.W.H(i);
        if (H == null || H.icon == null || this.I == null) {
            return;
        }
        this.N0 = true;
        this.simpleActionBar.y(true);
        boolean equals = "pin".equals(H.icon);
        mc5 mc5Var = this.I;
        if (equals) {
            e = mc5Var.e();
            f = 4.0f;
        } else {
            e = mc5Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        mc5 mc5Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        mc5Var2.b(((yhg) j).newCameraUpdateLatLngZoom(new cw5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        gp6 gp6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (gp6Var = this.T0) == null) {
            return;
        }
        an.i3(gp6Var, 5000L);
    }

    public final /* synthetic */ void D0() {
        this.glassEngine.g();
    }

    public final void E0(int i, TLRPC.User user, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            Q0(i, 0, user);
            return;
        }
        kq6 h = getLocationController().h(this.p0);
        if (h != null) {
            a5d a5dVar = new a5d();
            a5dVar.peer = getMessagesController().n1(h.a);
            a5dVar.id = h.b;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            a5dVar.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = lq6.f(this.currentAccount).s;
            a5dVar.media.geo_point.lat = an.c0(location.getLatitude());
            a5dVar.media.geo_point._long = an.c0(location.getLongitude());
            a5dVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            TLRPC.InputMedia inputMedia = a5dVar.media;
            TLRPC.InputGeoPoint inputGeoPoint = inputMedia.geo_point;
            if (inputGeoPoint.accuracy_radius != 0) {
                inputGeoPoint.flags |= 1;
            }
            int i2 = h.g;
            int i3 = h.f;
            if (i2 != i3) {
                inputMedia.proximity_notification_radius = i3;
                inputMedia.flags |= 8;
            }
            inputMedia.heading = lq6.e(location);
            TLRPC.InputMedia inputMedia2 = a5dVar.media;
            int i4 = inputMedia2.flags;
            inputMedia2.flags = i4 | 4;
            int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i6 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : h.d + i;
            h.d = i6;
            inputMedia2.period = i6;
            if (i != Integer.MAX_VALUE) {
                i5 = h.c + i;
            }
            h.c = i5;
            inputMedia2.flags = i4 | 6;
            vh7 vh7Var = h.h;
            if (vh7Var != null && (message = vh7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().w1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(a5dVar, null);
            e38.e().k(e38.M4, new Object[0]);
        }
    }

    public final /* synthetic */ void F0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void G0() {
        SharedPreferences g1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (g1 = kq7.g1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        g1.edit().putInt("proximityhint", i + 1).commit();
        if (dm3.D(this.p0)) {
            this.s.v(qo6.a0("ProximityTooltioUser", null, 2131746176, zfe.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(qo6.M0(2131746177, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        zv5 zv5Var = this.K;
        if (zv5Var == null || (gLSurfaceView = (GLSurfaceView) ((jq2) zv5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new hc6(this, gLSurfaceView, (byte) 23));
        return true;
    }

    public final void J0(sp6 sp6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (sp6Var == null || (message = sp6Var.b) == null) {
            vh7 vh7Var = this.M0;
            if (vh7Var != null) {
                TLRPC.GeoPoint geoPoint = vh7Var.k.media.geo;
                d = geoPoint.lat;
                d2 = geoPoint._long;
            } else {
                TLRPC.GeoPoint geoPoint2 = this.K0.geo_point;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            }
        } else {
            TLRPC.GeoPoint geoPoint3 = message.media.geo;
            d = geoPoint3.lat;
            d2 = geoPoint3._long;
        }
        boolean z = a41.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || r0() || getParentActivity() == null || this.C0 == null || !o0()) {
            return;
        }
        final TLRPC.User b2 = dm3.D(this.p0) ? getMessagesController().b2(Long.valueOf(this.p0)) : null;
        showDialog(dl.B(getParentActivity(), z, b2, new ts7() { // from class: ip6
            @Override // ts7
            public final void a(int i) {
                boolean z2 = z;
                xp6.this.E0(i, b2, z2);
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
            pga pgaVar = (pga) ((jq2) this.K).b;
            TextureView textureView2 = (TextureView) t0(pgaVar, TextureView.class);
            this.g0 = textureView2;
            vx6 vx6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) t0(pgaVar, SurfaceView.class) : null;
            if (vx6Var.d != surfaceView2) {
                vx6Var.d = surfaceView2;
                vx6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof up6)) {
                    this.g0.setSurfaceTextureListener(new up6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof up6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new up6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        sp6 sp6Var = (sp6) this.s0.f(getUserConfig().e());
        kq6 h = getLocationController().h(this.p0);
        if (sp6Var != null && h != null && sp6Var.b.id == h.b) {
            cw5 cw5Var = new cw5(location.getLatitude(), location.getLongitude());
            sp6Var.e.b(cw5Var);
            lc5 lc5Var = sp6Var.f;
            if (lc5Var != null) {
                lc5Var.b(cw5Var);
            }
            if (this.t0 == sp6Var.a) {
                this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(sp6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            cw5 cw5Var2 = new cw5(location.getLatitude(), location.getLongitude());
            np6 np6Var = this.T;
            if (np6Var != null) {
                np6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(cw5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(cw5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        qe9 qe9Var = this.R;
        if (qe9Var != null) {
            qe9Var.c(true);
        }
        ti4 ti4Var = this.O;
        if (ti4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            fm2 fm2Var = (fm2) ti4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            fm2Var.getClass();
            try {
                iyg iygVar = (iyg) fm2Var.a;
                Parcel R = iygVar.R();
                qsf.b(R, latLng);
                iygVar.V(R, 3);
            } catch (RemoteException e) {
                yaf.j(e);
                return;
            }
        }
        bu2 bu2Var = this.F0;
        if (bu2Var != null) {
            bu2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        eo0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(r1g.m(getResourceProvider()));
        c.s(an.M(23.0f));
        c.r(an.M(6.0f));
        view.setBackground(c);
        m6h.a(view);
    }

    public final void O0(vh7 vh7Var) {
        this.M0 = vh7Var;
        this.p0 = vh7.E0(vh7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(sp6 sp6Var) {
        if (sp6Var.h == null) {
            TLRPC.User user = sp6Var.c;
            TLRPC.Chat chat = sp6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            je0 je0Var = new je0((krd) null);
            if (user != null) {
                je0Var.q(user);
            } else {
                je0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new j04(this, sp6Var, (byte) 23);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, je0Var, null);
            sp6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = an.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = an.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = lq6.e(this.C0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.P0.b(tL_messageMediaGeoLive, this.Q0, true, 0, 0L);
        if (i2 <= 0) {
            finishFragment();
            return;
        }
        this.R.P = true;
        this.c.setImageResource(R.drawable.msg_location_alert2);
        qe9 qe9Var = this.R;
        if (qe9Var != null) {
            qe9Var.a();
        }
        z0().k(0L, 24, Integer.valueOf(i2), user, null, null);
    }

    public final void R0(boolean z, boolean z2) {
        Boolean bool = this.Z0;
        if (bool == null || bool.booleanValue() != z) {
            this.Z0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(d93.h).setDuration(420L).withEndAction(new lfe((byte) 24, this, z)).start();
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
        bu2 bu2Var = this.F0;
        if (bu2Var == null) {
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
                bu2Var = new bu2(new fp6(this, (byte) 3));
                this.F0 = bu2Var;
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        bu2Var.a(this.C0);
        bu2 bu2Var2 = this.F0;
        if (bu2Var2.f) {
            return;
        }
        try {
            if (bu2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                bu2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                bu2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    bu2Var2.d = bu2Var2.b.getDefaultSensor(1);
                    bu2Var2.e = bu2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = bu2Var2.c;
            if (sensor != null) {
                bu2Var2.b.registerListener(bu2Var2, sensor, 1);
            } else {
                Sensor sensor2 = bu2Var2.d;
                if (sensor2 == null || bu2Var2.e == null) {
                    return;
                }
                bu2Var2.b.registerListener(bu2Var2, sensor2, 1);
                bu2Var2.b.registerListener(bu2Var2, bu2Var2.e, 1);
            }
            bu2Var2.f = true;
            bu2Var2.L = 0L;
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            sv5 onCreateLocationRequest = ((t63) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((hc5) onCreateLocationRequest).c();
            ((hc5) this.I0).b();
            ((hc5) this.I0).a();
            this.J0 = new fp6(this, (byte) 2);
        }
        try {
            ((t63) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void U0() {
        bu2 bu2Var = this.F0;
        if (bu2Var == null || !bu2Var.f) {
            return;
        }
        bu2Var.f = false;
        bu2Var.x = false;
        try {
            bu2Var.b.unregisterListener(bu2Var);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        pp9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -an.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            zv5 zv5Var = this.K;
            if (i2 <= 0) {
                if (((pga) ((jq2) zv5Var).b).getVisibility() == 0) {
                    ((pga) ((jq2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((pga) ((jq2) zv5Var).b).getVisibility() == 4) {
                ((pga) ((jq2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((pga) ((jq2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((qz6.z(53.0f, i2 - this.k0, an.M(46.0f) + wi0.h(this.mSystemInsets.b)) - an.M(7.0f)) / an.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - an.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((pga) ((jq2) this.K).b).getLayoutParams()) == null || layoutParams.height == x0()) {
                return;
            }
            layoutParams.height = x0();
            mc5 mc5Var = this.I;
            if (mc5Var != null) {
                mc5Var.n(an.M(70.0f), 0, an.M(70.0f), w0());
            }
            ((pga) ((jq2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        oo9 oo9Var = this.V;
        if (!z) {
            oo9Var.setEmptyView(this.e);
            return;
        }
        oo9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        zv5 zv5Var;
        b6 b6Var;
        vx6 vx6Var = this.h0;
        if (vx6Var == null || (zv5Var = this.K) == null) {
            return;
        }
        pga pgaVar = (pga) ((jq2) zv5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && pgaVar.getParent() != null && pgaVar.getVisibility() == 0;
        if (vx6Var.g != z) {
            vx6Var.g = z;
            if (z) {
                vx6Var.c();
            } else {
                vx6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        bu2 bu2Var = this.F0;
        boolean z2 = bu2Var != null && bu2Var.K;
        try {
            lc5 lc5Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (lc5Var == null) {
                hk3 hk3Var = (hk3) ((yhg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((wy6) hk3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                wy6 wy6Var = (wy6) hk3Var.b;
                wy6Var.r = true;
                wy6Var.e = 0.5f;
                wy6Var.f = 0.5f;
                wy6Var.d = z0g.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(hk3Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                vy6 vy6Var = lc5Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                vy6Var.getClass();
                try {
                    kth kthVar = (kth) vy6Var.a;
                    Parcel R = kthVar.R();
                    qsf.b(R, latLng);
                    kthVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new ku2(e);
                }
            }
            lc5 lc5Var2 = this.G0;
            if (lc5Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    lc5Var2.a.a(z0g.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    public final void Z0() {
        TLRPC.MessageMedia messageMedia;
        int i;
        if (this.b == null) {
            return;
        }
        if (this.u0) {
            R0(false, true);
            u0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.Message message = ((sp6) arrayList.get(i3)).b;
            if (message != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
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
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.h5));
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.Bi));
        hashSet.add(Integer.valueOf(ord.Xi));
        hashSet.add(Integer.valueOf(ord.aj));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.pj));
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x083a, code lost:
    
        if (r32.K0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x083c, code lost:
    
        r0 = r32.K0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x083e, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0840, code lost:
    
        r32.T.S = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0845, code lost:
    
        r0 = r32.M0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0847, code lost:
    
        if (r0 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0849, code lost:
    
        r3 = r32.T;
        r3.R = r0;
        r3.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0836, code lost:
    
        if (r0.O3() != false) goto L128;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x076d  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        vh7 vh7Var;
        vh7 vh7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        np6 np6Var = this.T;
        if (np6Var != null) {
            np6Var.F();
        }
        x72 x72Var = this.W;
        if (x72Var != null) {
            x72Var.F();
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
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new lp6(this));
        t4b E = this.simpleActionBar.E();
        u4b a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, qo6.M0(2131748329, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, qo6.M0(2131745510, null));
        this.d.e(4, R.drawable.msg_hybrid, qo6.M0(2131748917, null));
        this.d.setContentDescription(qo6.M0(2131754834, null));
        b2c b2cVar = this.K0;
        byte b5 = this.Q0;
        if (b2cVar != null) {
            this.simpleActionBar.setTitle(qo6.M0(2131752144, null));
        } else {
            vh7 vh7Var3 = this.M0;
            if (vh7Var3 == null) {
                this.simpleActionBar.setTitle(qo6.M0(2131745012, null));
                if (b5 != 4) {
                    u4b a2 = E.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.H0 = new h40(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(qo6.M0(2131745398, null));
                    this.r.setContentDescription(qo6.M0(2131745398, null));
                }
            } else if (vh7Var3.O3()) {
                this.simpleActionBar.setTitle(qo6.M0(2131753919, null));
                u4b a3 = E.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, qo6.M0(2131750353, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(qo6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(qo6.M0(2131744960, null));
                    }
                }
                if (b5 != 3) {
                    u4b a4 = E.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, qo6.M0(2131747361, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, qo6.M0(2131745168, null));
                    }
                    this.Z.setContentDescription(qo6.M0(2131754834, null));
                }
            }
        }
        FrameLayout vp6Var = new vp6(this, context);
        this.fragmentView = vp6Var;
        int i3 = ord.b5;
        qsd.h(i3, getResourceProvider(), vp6Var);
        this.k0 = an.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 20);
        this.S = b6Var;
        b6Var.setBackgroundDrawable(new wd1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, tzg.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = tzg.e(-1, -2, 83);
        e.bottomMargin = an.M(1.0f) + an.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            qsd.X(textView, ord.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(an.o());
            textView.setGravity(17);
            textView.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
            this.simpleActionBar.addView(textView, tzg.e(-2, 58, 1));
            textView.setText(qo6.M0(2131747360, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: bp6
                public final /* synthetic */ xp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    mc5 mc5Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    xp6 xp6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            xp6Var.t0 = -1L;
                            xp6Var.N0 = true;
                            if (xp6Var.u0()) {
                                xp6Var.u0 = true;
                                xp6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (xp6Var.getParentActivity() != null && xp6Var.C0 != null && xp6Var.o0() && xp6Var.I != null) {
                                ns5 ns5Var = xp6Var.s;
                                if (ns5Var != null) {
                                    ns5Var.f(true);
                                }
                                kq7.g1().edit().putInt("proximityhint", 3).commit();
                                kq6 h = xp6Var.getLocationController().h(xp6Var.p0);
                                if (xp6Var.y) {
                                    xp6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    xp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    ti4 ti4Var = xp6Var.O;
                                    if (ti4Var != null) {
                                        ti4Var.z();
                                        xp6Var.O = null;
                                    }
                                    xp6Var.y = true;
                                    xp6Var.z0().k(0L, 25, 0, null, new gp6(xp6Var, b8), new hc6(xp6Var, h, (byte) 24));
                                    break;
                                } else {
                                    ti4 ti4Var2 = xp6Var.O;
                                    byte b10 = 6;
                                    if (ti4Var2 == null) {
                                        xp6Var.p0(500);
                                    } else {
                                        fm2 fm2Var = (fm2) ti4Var2.b;
                                        fm2Var.getClass();
                                        try {
                                            iyg iygVar = (iyg) fm2Var.a;
                                            Parcel Q = iygVar.Q(iygVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            xp6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            yaf.j(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User b22 = dm3.D(xp6Var.p0) ? xp6Var.getMessagesController().b2(Long.valueOf(xp6Var.p0)) : null;
                                    Activity parentActivity = xp6Var.getParentActivity();
                                    fp6 fp6Var = new fp6(xp6Var, b10);
                                    j04 j04Var = new j04(xp6Var, b22, (byte) 24);
                                    gp6 gp6Var = new gp6(xp6Var, b7);
                                    qe9 qe9Var = new qe9(parentActivity);
                                    qe9Var.a = null;
                                    qe9Var.d = -1;
                                    qe9Var.e = false;
                                    qe9Var.f = false;
                                    qe9Var.h = null;
                                    qe9Var.n = new Rect();
                                    qe9Var.x = true;
                                    qe9Var.J = d93.h;
                                    qe9Var.setWillNotDraw(false);
                                    qe9Var.U = gp6Var;
                                    qe9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    qsd.x(qe9Var, mutate, ord.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    qe9Var.y = i4;
                                    me9 me9Var = new me9(qe9Var.getContext());
                                    qe9Var.w = me9Var;
                                    me9Var.setBackgroundDrawable(mutate);
                                    me9Var.setPadding(i4, (an.M(8.0f) + rect.top) - 1, i4, 0);
                                    me9Var.setVisibility(4);
                                    qe9Var.addView(me9Var, 0, tzg.e(-1, -2, 80));
                                    qo6.l();
                                    qe9Var.S = qo6.g0.booleanValue();
                                    qe9Var.Q = b22;
                                    qe9Var.M = fp6Var;
                                    c68 c68Var = new c68(parentActivity, null);
                                    qe9Var.K = c68Var;
                                    c68Var.setTextOffset(an.M(10.0f));
                                    c68Var.setItemCount(5);
                                    c68 c68Var2 = new c68(parentActivity, null);
                                    qe9Var.L = c68Var2;
                                    c68Var2.setItemCount(5);
                                    c68Var2.setTextOffset(-an.M(10.0f));
                                    ne9 ne9Var = new ne9(qe9Var, parentActivity);
                                    qe9Var.T = ne9Var;
                                    ne9Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    ne9Var.addView(frameLayout2, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(qo6.M0(2131748395, null));
                                    kl4.w(textView2, ord.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new q72((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    ne9Var.addView(linearLayout, tzg.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    qe9Var.O = textView3;
                                    oe9 oe9Var = new oe9(parentActivity);
                                    qe9Var.N = oe9Var;
                                    linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                                    c68Var.setFormatter(new le9(qe9Var, (byte) 0));
                                    c68Var.setMinValue(0);
                                    c68Var.setMaxValue(10);
                                    c68Var.setWrapSelectorWheel(false);
                                    c68Var.setTextOffset(an.M(20.0f));
                                    le9 le9Var = new le9(qe9Var, (byte) 1);
                                    c68Var.setOnValueChangedListener(le9Var);
                                    c68Var2.setMinValue(0);
                                    c68Var2.setMaxValue(10);
                                    c68Var2.setWrapSelectorWheel(false);
                                    c68Var2.setTextOffset(-an.M(20.0f));
                                    linearLayout.addView(c68Var2, tzg.l(0.5f, 0, e38.s4));
                                    c68Var2.setFormatter(new le9(qe9Var, (byte) 2));
                                    c68Var2.setOnValueChangedListener(le9Var);
                                    c68Var.setValue(0);
                                    c68Var2.setValue(6);
                                    ne9Var.addView(frameLayout3, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                                    oe9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                    oe9Var.setGravity(17);
                                    qsd.X(oe9Var, ord.Bi, null);
                                    oe9Var.setTextSize(1, 14.0f);
                                    oe9Var.setMaxLines(2);
                                    oe9Var.setTypeface(an.o());
                                    oe9Var.setBackgroundDrawable(grd.f(ord.xi, 4.0f));
                                    frameLayout3.addView(oe9Var, tzg.c(48.0f, -1));
                                    oe9Var.setOnClickListener(new n69(qe9Var, j04Var, (byte) 2));
                                    textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    qsd.X(textView3, ord.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, tzg.c(48.0f, -1));
                                    me9Var.addView(ne9Var, tzg.e(-1, -2, 51));
                                    xp6Var.R = qe9Var;
                                    ((FrameLayout) xp6Var.fragmentView).addView(qe9Var, tzg.c(-1.0f, -1));
                                    qe9 qe9Var2 = xp6Var.R;
                                    qe9Var2.r = false;
                                    AnimatorSet animatorSet = qe9Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        qe9Var2.s = null;
                                    }
                                    me9 me9Var2 = qe9Var2.w;
                                    Point point = an.q;
                                    me9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qe9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!qe9Var2.r) {
                                        me9Var2.setVisibility(0);
                                        if (qe9Var2.x) {
                                            qe9Var2.setLayerType(2, null);
                                        }
                                        me9Var2.setTranslationY(me9Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        qe9Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(me9Var2, (Property<me9, Float>) View.TRANSLATION_Y, 0.0f));
                                        qe9Var2.s.setDuration(400L);
                                        qe9Var2.s.setStartDelay(20L);
                                        qe9Var2.s.setInterpolator(qe9Var2.J);
                                        qe9Var2.s.addListener(new pe9(qe9Var2, b9));
                                        e38.e().k(101, 512);
                                        qe9Var2.s.start();
                                    }
                                    qe9Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                xp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = xp6Var.Q0;
                            Activity parentActivity2 = xp6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (xp6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xp6Var.getParentActivity());
                                    int i5 = ord.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, xp6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, xp6Var.getResourceProvider());
                                    SpannableStringBuilder X2 = an.X2(qo6.M0(2131746869, null));
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.X = X2;
                                    alertDialog$Builder.g(qo6.M0(2131746865, null), new fp6(xp6Var, b7));
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    xp6Var.showDialog(dfVar);
                                    break;
                                }
                            } else if (xp6Var.o0() || b11 == 3) {
                                if ((xp6Var.M0 != null && b11 != 3) || xp6Var.K0 != null) {
                                    if (xp6Var.C0 != null && (mc5Var = xp6Var.I) != null) {
                                        mc5Var.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude()), xp6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (xp6Var.C0 != null && xp6Var.I != null) {
                                    ImageView imageView = xp6Var.a;
                                    int i6 = ord.ej;
                                    qsd.s(imageView, i6, xp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    xp6Var.a.setTag(Integer.valueOf(i6));
                                    xp6Var.T.L(null);
                                    xp6Var.N0 = false;
                                    xp6Var.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        i5b titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            eo0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(r1g.m(getResourceProvider()));
            c.s(an.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (an.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(an.M(18.0f), max, an.M(18.0f), max);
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
        int i4 = ord.ej;
        krd resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(qo6.M0(2131754826, null));
        this.b0.addView(this.a, tzg.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: bp6
            public final /* synthetic */ xp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mc5 mc5Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                xp6 xp6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        xp6Var.t0 = -1L;
                        xp6Var.N0 = true;
                        if (xp6Var.u0()) {
                            xp6Var.u0 = true;
                            xp6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (xp6Var.getParentActivity() != null && xp6Var.C0 != null && xp6Var.o0() && xp6Var.I != null) {
                            ns5 ns5Var = xp6Var.s;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            kq7.g1().edit().putInt("proximityhint", 3).commit();
                            kq6 h = xp6Var.getLocationController().h(xp6Var.p0);
                            if (xp6Var.y) {
                                xp6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                xp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ti4 ti4Var = xp6Var.O;
                                if (ti4Var != null) {
                                    ti4Var.z();
                                    xp6Var.O = null;
                                }
                                xp6Var.y = true;
                                xp6Var.z0().k(0L, 25, 0, null, new gp6(xp6Var, b8), new hc6(xp6Var, h, (byte) 24));
                                break;
                            } else {
                                ti4 ti4Var2 = xp6Var.O;
                                byte b10 = 6;
                                if (ti4Var2 == null) {
                                    xp6Var.p0(500);
                                } else {
                                    fm2 fm2Var = (fm2) ti4Var2.b;
                                    fm2Var.getClass();
                                    try {
                                        iyg iygVar = (iyg) fm2Var.a;
                                        Parcel Q = iygVar.Q(iygVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        xp6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        yaf.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = dm3.D(xp6Var.p0) ? xp6Var.getMessagesController().b2(Long.valueOf(xp6Var.p0)) : null;
                                Activity parentActivity = xp6Var.getParentActivity();
                                fp6 fp6Var = new fp6(xp6Var, b10);
                                j04 j04Var = new j04(xp6Var, b22, (byte) 24);
                                gp6 gp6Var = new gp6(xp6Var, b7);
                                qe9 qe9Var = new qe9(parentActivity);
                                qe9Var.a = null;
                                qe9Var.d = -1;
                                qe9Var.e = false;
                                qe9Var.f = false;
                                qe9Var.h = null;
                                qe9Var.n = new Rect();
                                qe9Var.x = true;
                                qe9Var.J = d93.h;
                                qe9Var.setWillNotDraw(false);
                                qe9Var.U = gp6Var;
                                qe9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                qsd.x(qe9Var, mutate, ord.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                qe9Var.y = i42;
                                me9 me9Var = new me9(qe9Var.getContext());
                                qe9Var.w = me9Var;
                                me9Var.setBackgroundDrawable(mutate);
                                me9Var.setPadding(i42, (an.M(8.0f) + rect.top) - 1, i42, 0);
                                me9Var.setVisibility(4);
                                qe9Var.addView(me9Var, 0, tzg.e(-1, -2, 80));
                                qo6.l();
                                qe9Var.S = qo6.g0.booleanValue();
                                qe9Var.Q = b22;
                                qe9Var.M = fp6Var;
                                c68 c68Var = new c68(parentActivity, null);
                                qe9Var.K = c68Var;
                                c68Var.setTextOffset(an.M(10.0f));
                                c68Var.setItemCount(5);
                                c68 c68Var2 = new c68(parentActivity, null);
                                qe9Var.L = c68Var2;
                                c68Var2.setItemCount(5);
                                c68Var2.setTextOffset(-an.M(10.0f));
                                ne9 ne9Var = new ne9(qe9Var, parentActivity);
                                qe9Var.T = ne9Var;
                                ne9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                ne9Var.addView(frameLayout2, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(qo6.M0(2131748395, null));
                                kl4.w(textView2, ord.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new q72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ne9Var.addView(linearLayout, tzg.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qe9Var.O = textView3;
                                oe9 oe9Var = new oe9(parentActivity);
                                qe9Var.N = oe9Var;
                                linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                                c68Var.setFormatter(new le9(qe9Var, (byte) 0));
                                c68Var.setMinValue(0);
                                c68Var.setMaxValue(10);
                                c68Var.setWrapSelectorWheel(false);
                                c68Var.setTextOffset(an.M(20.0f));
                                le9 le9Var = new le9(qe9Var, (byte) 1);
                                c68Var.setOnValueChangedListener(le9Var);
                                c68Var2.setMinValue(0);
                                c68Var2.setMaxValue(10);
                                c68Var2.setWrapSelectorWheel(false);
                                c68Var2.setTextOffset(-an.M(20.0f));
                                linearLayout.addView(c68Var2, tzg.l(0.5f, 0, e38.s4));
                                c68Var2.setFormatter(new le9(qe9Var, (byte) 2));
                                c68Var2.setOnValueChangedListener(le9Var);
                                c68Var.setValue(0);
                                c68Var2.setValue(6);
                                ne9Var.addView(frameLayout3, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                                oe9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                oe9Var.setGravity(17);
                                qsd.X(oe9Var, ord.Bi, null);
                                oe9Var.setTextSize(1, 14.0f);
                                oe9Var.setMaxLines(2);
                                oe9Var.setTypeface(an.o());
                                oe9Var.setBackgroundDrawable(grd.f(ord.xi, 4.0f));
                                frameLayout3.addView(oe9Var, tzg.c(48.0f, -1));
                                oe9Var.setOnClickListener(new n69(qe9Var, j04Var, (byte) 2));
                                textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                textView3.setGravity(17);
                                qsd.X(textView3, ord.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, tzg.c(48.0f, -1));
                                me9Var.addView(ne9Var, tzg.e(-1, -2, 51));
                                xp6Var.R = qe9Var;
                                ((FrameLayout) xp6Var.fragmentView).addView(qe9Var, tzg.c(-1.0f, -1));
                                qe9 qe9Var2 = xp6Var.R;
                                qe9Var2.r = false;
                                AnimatorSet animatorSet = qe9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qe9Var2.s = null;
                                }
                                me9 me9Var2 = qe9Var2.w;
                                Point point = an.q;
                                me9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qe9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qe9Var2.r) {
                                    me9Var2.setVisibility(0);
                                    if (qe9Var2.x) {
                                        qe9Var2.setLayerType(2, null);
                                    }
                                    me9Var2.setTranslationY(me9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qe9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(me9Var2, (Property<me9, Float>) View.TRANSLATION_Y, 0.0f));
                                    qe9Var2.s.setDuration(400L);
                                    qe9Var2.s.setStartDelay(20L);
                                    qe9Var2.s.setInterpolator(qe9Var2.J);
                                    qe9Var2.s.addListener(new pe9(qe9Var2, b9));
                                    e38.e().k(101, 512);
                                    qe9Var2.s.start();
                                }
                                qe9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            xp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = xp6Var.Q0;
                        Activity parentActivity2 = xp6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (xp6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xp6Var.getParentActivity());
                                int i5 = ord.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, xp6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, xp6Var.getResourceProvider());
                                SpannableStringBuilder X2 = an.X2(qo6.M0(2131746869, null));
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = X2;
                                alertDialog$Builder.g(qo6.M0(2131746865, null), new fp6(xp6Var, b7));
                                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                xp6Var.showDialog(dfVar);
                                break;
                            }
                        } else if (xp6Var.o0() || b11 == 3) {
                            if ((xp6Var.M0 != null && b11 != 3) || xp6Var.K0 != null) {
                                if (xp6Var.C0 != null && (mc5Var = xp6Var.I) != null) {
                                    mc5Var.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude()), xp6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (xp6Var.C0 != null && xp6Var.I != null) {
                                ImageView imageView4 = xp6Var.a;
                                int i6 = ord.ej;
                                qsd.s(imageView4, i6, xp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                xp6Var.a.setTag(Integer.valueOf(i6));
                                xp6Var.T.L(null);
                                xp6Var.N0 = false;
                                xp6Var.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude())));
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
        qsd.X(this.b, ord.xi, this.resourceProvider);
        this.b.setTypeface(an.o());
        this.b.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.b.setText(qo6.M0(2131748383, null));
        this.b0.addView(this.b, tzg.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: bp6
            public final /* synthetic */ xp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mc5 mc5Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                xp6 xp6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        xp6Var.t0 = -1L;
                        xp6Var.N0 = true;
                        if (xp6Var.u0()) {
                            xp6Var.u0 = true;
                            xp6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (xp6Var.getParentActivity() != null && xp6Var.C0 != null && xp6Var.o0() && xp6Var.I != null) {
                            ns5 ns5Var = xp6Var.s;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            kq7.g1().edit().putInt("proximityhint", 3).commit();
                            kq6 h = xp6Var.getLocationController().h(xp6Var.p0);
                            if (xp6Var.y) {
                                xp6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                xp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ti4 ti4Var = xp6Var.O;
                                if (ti4Var != null) {
                                    ti4Var.z();
                                    xp6Var.O = null;
                                }
                                xp6Var.y = true;
                                xp6Var.z0().k(0L, 25, 0, null, new gp6(xp6Var, b8), new hc6(xp6Var, h, (byte) 24));
                                break;
                            } else {
                                ti4 ti4Var2 = xp6Var.O;
                                byte b10 = 6;
                                if (ti4Var2 == null) {
                                    xp6Var.p0(500);
                                } else {
                                    fm2 fm2Var = (fm2) ti4Var2.b;
                                    fm2Var.getClass();
                                    try {
                                        iyg iygVar = (iyg) fm2Var.a;
                                        Parcel Q = iygVar.Q(iygVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        xp6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        yaf.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = dm3.D(xp6Var.p0) ? xp6Var.getMessagesController().b2(Long.valueOf(xp6Var.p0)) : null;
                                Activity parentActivity = xp6Var.getParentActivity();
                                fp6 fp6Var = new fp6(xp6Var, b10);
                                j04 j04Var = new j04(xp6Var, b22, (byte) 24);
                                gp6 gp6Var = new gp6(xp6Var, b7);
                                qe9 qe9Var = new qe9(parentActivity);
                                qe9Var.a = null;
                                qe9Var.d = -1;
                                qe9Var.e = false;
                                qe9Var.f = false;
                                qe9Var.h = null;
                                qe9Var.n = new Rect();
                                qe9Var.x = true;
                                qe9Var.J = d93.h;
                                qe9Var.setWillNotDraw(false);
                                qe9Var.U = gp6Var;
                                qe9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                qsd.x(qe9Var, mutate, ord.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                qe9Var.y = i42;
                                me9 me9Var = new me9(qe9Var.getContext());
                                qe9Var.w = me9Var;
                                me9Var.setBackgroundDrawable(mutate);
                                me9Var.setPadding(i42, (an.M(8.0f) + rect.top) - 1, i42, 0);
                                me9Var.setVisibility(4);
                                qe9Var.addView(me9Var, 0, tzg.e(-1, -2, 80));
                                qo6.l();
                                qe9Var.S = qo6.g0.booleanValue();
                                qe9Var.Q = b22;
                                qe9Var.M = fp6Var;
                                c68 c68Var = new c68(parentActivity, null);
                                qe9Var.K = c68Var;
                                c68Var.setTextOffset(an.M(10.0f));
                                c68Var.setItemCount(5);
                                c68 c68Var2 = new c68(parentActivity, null);
                                qe9Var.L = c68Var2;
                                c68Var2.setItemCount(5);
                                c68Var2.setTextOffset(-an.M(10.0f));
                                ne9 ne9Var = new ne9(qe9Var, parentActivity);
                                qe9Var.T = ne9Var;
                                ne9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                ne9Var.addView(frameLayout2, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(qo6.M0(2131748395, null));
                                kl4.w(textView22, ord.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ne9Var.addView(linearLayout, tzg.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qe9Var.O = textView3;
                                oe9 oe9Var = new oe9(parentActivity);
                                qe9Var.N = oe9Var;
                                linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                                c68Var.setFormatter(new le9(qe9Var, (byte) 0));
                                c68Var.setMinValue(0);
                                c68Var.setMaxValue(10);
                                c68Var.setWrapSelectorWheel(false);
                                c68Var.setTextOffset(an.M(20.0f));
                                le9 le9Var = new le9(qe9Var, (byte) 1);
                                c68Var.setOnValueChangedListener(le9Var);
                                c68Var2.setMinValue(0);
                                c68Var2.setMaxValue(10);
                                c68Var2.setWrapSelectorWheel(false);
                                c68Var2.setTextOffset(-an.M(20.0f));
                                linearLayout.addView(c68Var2, tzg.l(0.5f, 0, e38.s4));
                                c68Var2.setFormatter(new le9(qe9Var, (byte) 2));
                                c68Var2.setOnValueChangedListener(le9Var);
                                c68Var.setValue(0);
                                c68Var2.setValue(6);
                                ne9Var.addView(frameLayout3, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                                oe9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                oe9Var.setGravity(17);
                                qsd.X(oe9Var, ord.Bi, null);
                                oe9Var.setTextSize(1, 14.0f);
                                oe9Var.setMaxLines(2);
                                oe9Var.setTypeface(an.o());
                                oe9Var.setBackgroundDrawable(grd.f(ord.xi, 4.0f));
                                frameLayout3.addView(oe9Var, tzg.c(48.0f, -1));
                                oe9Var.setOnClickListener(new n69(qe9Var, j04Var, (byte) 2));
                                textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                textView3.setGravity(17);
                                qsd.X(textView3, ord.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, tzg.c(48.0f, -1));
                                me9Var.addView(ne9Var, tzg.e(-1, -2, 51));
                                xp6Var.R = qe9Var;
                                ((FrameLayout) xp6Var.fragmentView).addView(qe9Var, tzg.c(-1.0f, -1));
                                qe9 qe9Var2 = xp6Var.R;
                                qe9Var2.r = false;
                                AnimatorSet animatorSet = qe9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qe9Var2.s = null;
                                }
                                me9 me9Var2 = qe9Var2.w;
                                Point point = an.q;
                                me9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qe9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qe9Var2.r) {
                                    me9Var2.setVisibility(0);
                                    if (qe9Var2.x) {
                                        qe9Var2.setLayerType(2, null);
                                    }
                                    me9Var2.setTranslationY(me9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qe9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(me9Var2, (Property<me9, Float>) View.TRANSLATION_Y, 0.0f));
                                    qe9Var2.s.setDuration(400L);
                                    qe9Var2.s.setStartDelay(20L);
                                    qe9Var2.s.setInterpolator(qe9Var2.J);
                                    qe9Var2.s.addListener(new pe9(qe9Var2, b9));
                                    e38.e().k(101, 512);
                                    qe9Var2.s.start();
                                }
                                qe9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            xp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = xp6Var.Q0;
                        Activity parentActivity2 = xp6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (xp6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xp6Var.getParentActivity());
                                int i5 = ord.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, xp6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, xp6Var.getResourceProvider());
                                SpannableStringBuilder X2 = an.X2(qo6.M0(2131746869, null));
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = X2;
                                alertDialog$Builder.g(qo6.M0(2131746865, null), new fp6(xp6Var, b7));
                                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                xp6Var.showDialog(dfVar);
                                break;
                            }
                        } else if (xp6Var.o0() || b11 == 3) {
                            if ((xp6Var.M0 != null && b11 != 3) || xp6Var.K0 != null) {
                                if (xp6Var.C0 != null && (mc5Var = xp6Var.I) != null) {
                                    mc5Var.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude()), xp6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (xp6Var.C0 != null && xp6Var.I != null) {
                                ImageView imageView4 = xp6Var.a;
                                int i6 = ord.ej;
                                qsd.s(imageView4, i6, xp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                xp6Var.a.setTag(Integer.valueOf(i6));
                                xp6Var.T.L(null);
                                xp6Var.N0 = false;
                                xp6Var.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude())));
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
        qsd.s(this.c, ord.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(qo6.M0(2131754842, null));
        this.a0.addView(this.c, tzg.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: bp6
            public final /* synthetic */ xp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mc5 mc5Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                xp6 xp6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        xp6Var.t0 = -1L;
                        xp6Var.N0 = true;
                        if (xp6Var.u0()) {
                            xp6Var.u0 = true;
                            xp6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (xp6Var.getParentActivity() != null && xp6Var.C0 != null && xp6Var.o0() && xp6Var.I != null) {
                            ns5 ns5Var = xp6Var.s;
                            if (ns5Var != null) {
                                ns5Var.f(true);
                            }
                            kq7.g1().edit().putInt("proximityhint", 3).commit();
                            kq6 h = xp6Var.getLocationController().h(xp6Var.p0);
                            if (xp6Var.y) {
                                xp6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                xp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                ti4 ti4Var = xp6Var.O;
                                if (ti4Var != null) {
                                    ti4Var.z();
                                    xp6Var.O = null;
                                }
                                xp6Var.y = true;
                                xp6Var.z0().k(0L, 25, 0, null, new gp6(xp6Var, b8), new hc6(xp6Var, h, (byte) 24));
                                break;
                            } else {
                                ti4 ti4Var2 = xp6Var.O;
                                byte b10 = 6;
                                if (ti4Var2 == null) {
                                    xp6Var.p0(500);
                                } else {
                                    fm2 fm2Var = (fm2) ti4Var2.b;
                                    fm2Var.getClass();
                                    try {
                                        iyg iygVar = (iyg) fm2Var.a;
                                        Parcel Q = iygVar.Q(iygVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        xp6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        yaf.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = dm3.D(xp6Var.p0) ? xp6Var.getMessagesController().b2(Long.valueOf(xp6Var.p0)) : null;
                                Activity parentActivity = xp6Var.getParentActivity();
                                fp6 fp6Var = new fp6(xp6Var, b10);
                                j04 j04Var = new j04(xp6Var, b22, (byte) 24);
                                gp6 gp6Var = new gp6(xp6Var, b7);
                                qe9 qe9Var = new qe9(parentActivity);
                                qe9Var.a = null;
                                qe9Var.d = -1;
                                qe9Var.e = false;
                                qe9Var.f = false;
                                qe9Var.h = null;
                                qe9Var.n = new Rect();
                                qe9Var.x = true;
                                qe9Var.J = d93.h;
                                qe9Var.setWillNotDraw(false);
                                qe9Var.U = gp6Var;
                                qe9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                qsd.x(qe9Var, mutate, ord.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                qe9Var.y = i42;
                                me9 me9Var = new me9(qe9Var.getContext());
                                qe9Var.w = me9Var;
                                me9Var.setBackgroundDrawable(mutate);
                                me9Var.setPadding(i42, (an.M(8.0f) + rect.top) - 1, i42, 0);
                                me9Var.setVisibility(4);
                                qe9Var.addView(me9Var, 0, tzg.e(-1, -2, 80));
                                qo6.l();
                                qe9Var.S = qo6.g0.booleanValue();
                                qe9Var.Q = b22;
                                qe9Var.M = fp6Var;
                                c68 c68Var = new c68(parentActivity, null);
                                qe9Var.K = c68Var;
                                c68Var.setTextOffset(an.M(10.0f));
                                c68Var.setItemCount(5);
                                c68 c68Var2 = new c68(parentActivity, null);
                                qe9Var.L = c68Var2;
                                c68Var2.setItemCount(5);
                                c68Var2.setTextOffset(-an.M(10.0f));
                                ne9 ne9Var = new ne9(qe9Var, parentActivity);
                                qe9Var.T = ne9Var;
                                ne9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                ne9Var.addView(frameLayout2, tzg.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(qo6.M0(2131748395, null));
                                kl4.w(textView22, ord.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, tzg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new q72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                ne9Var.addView(linearLayout, tzg.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qe9Var.O = textView3;
                                oe9 oe9Var = new oe9(parentActivity);
                                qe9Var.N = oe9Var;
                                linearLayout.addView(c68Var, tzg.l(0.5f, 0, e38.s4));
                                c68Var.setFormatter(new le9(qe9Var, (byte) 0));
                                c68Var.setMinValue(0);
                                c68Var.setMaxValue(10);
                                c68Var.setWrapSelectorWheel(false);
                                c68Var.setTextOffset(an.M(20.0f));
                                le9 le9Var = new le9(qe9Var, (byte) 1);
                                c68Var.setOnValueChangedListener(le9Var);
                                c68Var2.setMinValue(0);
                                c68Var2.setMaxValue(10);
                                c68Var2.setWrapSelectorWheel(false);
                                c68Var2.setTextOffset(-an.M(20.0f));
                                linearLayout.addView(c68Var2, tzg.l(0.5f, 0, e38.s4));
                                c68Var2.setFormatter(new le9(qe9Var, (byte) 2));
                                c68Var2.setOnValueChangedListener(le9Var);
                                c68Var.setValue(0);
                                c68Var2.setValue(6);
                                ne9Var.addView(frameLayout3, tzg.t(-1, 48, 83, 16, 15, 16, 16));
                                oe9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                oe9Var.setGravity(17);
                                qsd.X(oe9Var, ord.Bi, null);
                                oe9Var.setTextSize(1, 14.0f);
                                oe9Var.setMaxLines(2);
                                oe9Var.setTypeface(an.o());
                                oe9Var.setBackgroundDrawable(grd.f(ord.xi, 4.0f));
                                frameLayout3.addView(oe9Var, tzg.c(48.0f, -1));
                                oe9Var.setOnClickListener(new n69(qe9Var, j04Var, (byte) 2));
                                textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                textView3.setGravity(17);
                                qsd.X(textView3, ord.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, tzg.c(48.0f, -1));
                                me9Var.addView(ne9Var, tzg.e(-1, -2, 51));
                                xp6Var.R = qe9Var;
                                ((FrameLayout) xp6Var.fragmentView).addView(qe9Var, tzg.c(-1.0f, -1));
                                qe9 qe9Var2 = xp6Var.R;
                                qe9Var2.r = false;
                                AnimatorSet animatorSet = qe9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qe9Var2.s = null;
                                }
                                me9 me9Var2 = qe9Var2.w;
                                Point point = an.q;
                                me9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qe9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qe9Var2.r) {
                                    me9Var2.setVisibility(0);
                                    if (qe9Var2.x) {
                                        qe9Var2.setLayerType(2, null);
                                    }
                                    me9Var2.setTranslationY(me9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qe9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(me9Var2, (Property<me9, Float>) View.TRANSLATION_Y, 0.0f));
                                    qe9Var2.s.setDuration(400L);
                                    qe9Var2.s.setStartDelay(20L);
                                    qe9Var2.s.setInterpolator(qe9Var2.J);
                                    qe9Var2.s.addListener(new pe9(qe9Var2, b9));
                                    e38.e().k(101, 512);
                                    qe9Var2.s.start();
                                }
                                qe9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            xp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = xp6Var.Q0;
                        Activity parentActivity2 = xp6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (xp6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xp6Var.getParentActivity());
                                int i5 = ord.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, xp6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, xp6Var.getResourceProvider());
                                SpannableStringBuilder X2 = an.X2(qo6.M0(2131746869, null));
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = X2;
                                alertDialog$Builder.g(qo6.M0(2131746865, null), new fp6(xp6Var, b7));
                                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                xp6Var.showDialog(dfVar);
                                break;
                            }
                        } else if (xp6Var.o0() || b11 == 3) {
                            if ((xp6Var.M0 != null && b11 != 3) || xp6Var.K0 != null) {
                                if (xp6Var.C0 != null && (mc5Var = xp6Var.I) != null) {
                                    mc5Var.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude()), xp6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (xp6Var.C0 != null && xp6Var.I != null) {
                                ImageView imageView42 = xp6Var.a;
                                int i6 = ord.ej;
                                qsd.s(imageView42, i6, xp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                xp6Var.a.setTag(Integer.valueOf(i6));
                                xp6Var.T.L(null);
                                xp6Var.N0 = false;
                                xp6Var.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new cw5(xp6Var.C0.getLatitude(), xp6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat O0 = dm3.y(this.p0) ? getMessagesController().O0(Long.valueOf(-this.p0)) : null;
        vh7 vh7Var4 = this.M0;
        if (vh7Var4 != null && vh7Var4.O3()) {
            vh7 vh7Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = vh7Var5.k;
            if (message2.date + vh7.r1(message2).period > currentTime && (!yg2.T(O0) || O0.megagroup)) {
                kq6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (dm3.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ns5 ns5Var = new ns5(context, 1);
                this.s = ns5Var;
                ns5Var.setLayerType(i, null);
                ns5 ns5Var2 = this.s;
                ns5Var2.d = 4000L;
                ns5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, an.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, tzg.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, an.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                vp6Var.addView(this.e, tzg.c(-1.0f, -1));
                this.e.setOnTouchListener(new q72((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                qsd.s(this.f, ord.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, tzg.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = ord.R5;
                qsd.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(an.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(qo6.M0(2131747748, null));
                TextView l = de9.l(this.e, this.h, tzg.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = l;
                qsd.X(l, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
                this.e.addView(this.n, tzg.t(-2, -2, 17, 0, 6, 0, 0));
                this.U = new cw((byte) 26, context, (Object) this);
                eo0 c2 = getBaseSimpleGlass().g.c(this.U, null, false);
                jo0 jo0Var = new jo0(getResourceProvider());
                jo0Var.e = new yz((byte) 23);
                jo0Var.f(-1, 553648127);
                jo0Var.e(0, 0);
                jo0Var.d(372454195, 0);
                float O = an.O(8.0f);
                float f = -an.O(0.6666667f);
                jo0Var.n = O;
                jo0Var.r = f;
                jo0Var.f = an.O(0.55f);
                jo0Var.h = 0.0f;
                c2.q(jo0Var);
                c2.t(an.M(29.0f), an.M(29.0f), 0.0f, 0.0f);
                c2.r(an.M(12.0f));
                this.c0 = c2;
                cw cwVar = this.U;
                np6 np6Var2 = new np6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = np6Var2;
                cwVar.setAdapter(np6Var2);
                cw cwVar2 = this.U;
                xh6 xh6Var = new xh6(1, false);
                this.Y = xh6Var;
                cwVar2.setLayoutManager(xh6Var);
                if (this.W0 == null) {
                    this.V0 = new mh5(context, this.resourceProvider);
                    qp6 qp6Var = new qp6(this, context, new k1b(this), this, new pp6(this), getResourceProvider());
                    this.U0 = qp6Var;
                    qsd.h(i3, getResourceProvider(), qp6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, tzg.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    lh3 lh3Var = new lh3();
                    lh3Var.m = false;
                    lh3Var.C = false;
                    lh3Var.o(d93.h);
                    lh3Var.n(350L);
                    this.U.setItemAnimator(lh3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                vp6Var.addView(this.U, tzg.e(i2, i2, 51));
                vh7Var = this.M0;
                if (vh7Var != null && (message = vh7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    np6 np6Var3 = this.T;
                    np6Var3.L = this.M0.k.media.address;
                    np6Var3.Q();
                }
                this.U.setOnScrollListener(new kp6(this, b2));
                ((lh3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new j04(this, context, (byte) 22));
                this.U.setOnItemClickListener(new co9(this) { // from class: ep6
                    public final /* synthetic */ xp6 b;

                    {
                        this.b = this;
                    }

                    @Override // co9
                    public final void e(int i6, View view) {
                        vh7 vh7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        xp6 xp6Var = this.b;
                        switch (b6) {
                            case 0:
                                xp6Var.t0 = -1L;
                                byte b7 = xp6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (vh7Var6 = xp6Var.M0) != null && (!vh7Var6.O3() || b7 == 6)) {
                                            mc5 mc5Var = xp6Var.I;
                                            if (mc5Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                                                mc5Var.b(((yhg) j).newCameraUpdateLatLngZoom(new cw5(geoPoint.lat, geoPoint._long), xp6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (xp6Var.P0 != null && xp6Var.D0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = an.c0(xp6Var.D0.getLatitude());
                                                tL_messageMediaGeo.geo._long = an.c0(xp6Var.D0.getLongitude());
                                                xp6Var.P0.b(tL_messageMediaGeo, xp6Var.Q0, true, 0, 0L);
                                                xp6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !xp6Var.getLocationController().i(xp6Var.p0) || xp6Var.T.d(i6) != 7) {
                                            if (b7 != 2 || !xp6Var.getLocationController().i(xp6Var.p0) || xp6Var.T.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = xp6Var.T.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof sp6) {
                                                            sp6 sp6Var = (sp6) I;
                                                            xp6Var.t0 = sp6Var.a;
                                                            if (xp6Var.u0) {
                                                                xp6Var.u0 = false;
                                                                xp6Var.Z0();
                                                            }
                                                            xp6Var.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(sp6Var.e.a(), xp6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        xp6Var.P0.b((TLRPC.TL_messageMediaVenue) I, xp6Var.Q0, true, 0, 0L);
                                                        xp6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!xp6Var.getLocationController().i(xp6Var.p0)) {
                                                    xp6Var.K0(false);
                                                    break;
                                                } else {
                                                    xp6Var.getLocationController().k(xp6Var.p0);
                                                    xp6Var.T.f();
                                                    xp6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                xp6Var.K0(xp6Var.getLocationController().h(xp6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            xp6Var.getLocationController().k(xp6Var.p0);
                                            xp6Var.T.f();
                                            xp6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        mc5 mc5Var2 = xp6Var.I;
                                        if (mc5Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = xp6Var.K0.geo_point;
                                            mc5Var2.b(((yhg) j2).newCameraUpdateLatLngZoom(new cw5(geoPoint2.lat, geoPoint2._long), xp6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) xp6Var.T.I(i6)) != null) {
                                    if (xp6Var.p0 != 0) {
                                        df[] dfVarArr = {new df(3, null, xp6Var.getParentActivity())};
                                        kyc kycVar = new kyc();
                                        kycVar.address = tL_messageMediaVenue.address;
                                        kycVar.channel = xp6Var.getMessagesController().j1(-xp6Var.p0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        kycVar.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        dfVarArr[0].setOnCancelListener(new xv0(xp6Var, xp6Var.getConnectionsManager().sendRequest(kycVar, new qi5(xp6Var, dfVarArr, tL_messageMediaVenue, b9)), b8));
                                        xp6Var.showDialog(dfVarArr[0]);
                                        break;
                                    } else {
                                        xp6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        xp6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                xp6Var.B0(i6);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                vp6Var.addView(this.S, vp6Var.indexOfChild(this.U), tzg.e(i2, i2, 51));
                zv5 onCreateMapView = ((yhg) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((pga) ((jq2) onCreateMapView).b).setAlpha(0.0f);
                zv5 zv5Var = this.K;
                jq2 jq2Var = (jq2) zv5Var;
                jq2Var.c = new fp6(this, b);
                jq2Var.d = new fp6(this, b2);
                jq2Var.e = new gp6(this, (byte) 7);
                new Thread(new hp6(this, zv5Var, b2)).start();
                vh7Var2 = this.M0;
                if (vh7Var2 != null) {
                    if (this.K0 == null) {
                        if (O0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, tzg.e(62, 76, 49));
                            vg0 vg0Var = new vg0(context);
                            vg0Var.setRoundRadius(an.M(26.0f));
                            vg0Var.g(O0, new je0(O0));
                            frameLayout2.addView(vg0Var, tzg.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView l2 = kl4.l(context, R.drawable.map_pin2);
                            this.S.addView(l2, tzg.e(28, 48, 49));
                            this.X = l2;
                        }
                        oo9 oo9Var = new oo9(context, null);
                        this.V = oo9Var;
                        byte b6 = 8;
                        oo9Var.setVisibility(8);
                        this.V.setLayoutManager(new xh6(1, false));
                        x72 x72Var2 = new x72(this, context, getResourceProvider(), b5 == 8);
                        this.W = x72Var2;
                        x72Var2.n = new fp6(this, b6);
                        vp6Var.addView(this.V, tzg.e(i2, i2, 51));
                        this.V.setOnScrollListener(new kp6(this, b));
                        this.V.setOnItemClickListener(new co9(this) { // from class: ep6
                            public final /* synthetic */ xp6 b;

                            {
                                this.b = this;
                            }

                            @Override // co9
                            public final void e(int i6, View view) {
                                vh7 vh7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                xp6 xp6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        xp6Var.t0 = -1L;
                                        byte b7 = xp6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (vh7Var6 = xp6Var.M0) != null && (!vh7Var6.O3() || b7 == 6)) {
                                                    mc5 mc5Var = xp6Var.I;
                                                    if (mc5Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                                                        mc5Var.b(((yhg) j).newCameraUpdateLatLngZoom(new cw5(geoPoint.lat, geoPoint._long), xp6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (xp6Var.P0 != null && xp6Var.D0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = an.c0(xp6Var.D0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = an.c0(xp6Var.D0.getLongitude());
                                                        xp6Var.P0.b(tL_messageMediaGeo, xp6Var.Q0, true, 0, 0L);
                                                        xp6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !xp6Var.getLocationController().i(xp6Var.p0) || xp6Var.T.d(i6) != 7) {
                                                    if (b7 != 2 || !xp6Var.getLocationController().i(xp6Var.p0) || xp6Var.T.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = xp6Var.T.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof sp6) {
                                                                    sp6 sp6Var = (sp6) I;
                                                                    xp6Var.t0 = sp6Var.a;
                                                                    if (xp6Var.u0) {
                                                                        xp6Var.u0 = false;
                                                                        xp6Var.Z0();
                                                                    }
                                                                    xp6Var.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(sp6Var.e.a(), xp6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                xp6Var.P0.b((TLRPC.TL_messageMediaVenue) I, xp6Var.Q0, true, 0, 0L);
                                                                xp6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!xp6Var.getLocationController().i(xp6Var.p0)) {
                                                            xp6Var.K0(false);
                                                            break;
                                                        } else {
                                                            xp6Var.getLocationController().k(xp6Var.p0);
                                                            xp6Var.T.f();
                                                            xp6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        xp6Var.K0(xp6Var.getLocationController().h(xp6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    xp6Var.getLocationController().k(xp6Var.p0);
                                                    xp6Var.T.f();
                                                    xp6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                mc5 mc5Var2 = xp6Var.I;
                                                if (mc5Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = xp6Var.K0.geo_point;
                                                    mc5Var2.b(((yhg) j2).newCameraUpdateLatLngZoom(new cw5(geoPoint2.lat, geoPoint2._long), xp6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) xp6Var.T.I(i6)) != null) {
                                            if (xp6Var.p0 != 0) {
                                                df[] dfVarArr = {new df(3, null, xp6Var.getParentActivity())};
                                                kyc kycVar = new kyc();
                                                kycVar.address = tL_messageMediaVenue.address;
                                                kycVar.channel = xp6Var.getMessagesController().j1(-xp6Var.p0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                kycVar.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                dfVarArr[0].setOnCancelListener(new xv0(xp6Var, xp6Var.getConnectionsManager().sendRequest(kycVar, new qi5(xp6Var, dfVarArr, tL_messageMediaVenue, b9)), b8));
                                                xp6Var.showDialog(dfVarArr[0]);
                                                break;
                                            } else {
                                                xp6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                xp6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        xp6Var.B0(i6);
                                        break;
                                }
                            }
                        });
                        vh7 vh7Var6 = this.M0;
                        if (vh7Var6 != null && b5 == 6) {
                            np6 np6Var4 = this.T;
                            np6Var4.R = vh7Var6;
                            np6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(an.M(10.0f));
                            undoViewArr[i6].setTranslationZ(an.M(5.0f));
                            FrameLayout.LayoutParams d = tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = an.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i6], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = ord.dj;
                            qsd.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        wi0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        vp6Var.addView(this.navigationBarFadeView, tzg.e(i2, 0, 80));
                        baseSimpleGlass.k(vp6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new sd0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        oo9 oo9Var2 = this.V;
                        if (oo9Var2 != null) {
                            this.glassEngine.b(oo9Var2);
                        }
                        if (baseSimpleGlass.h != null && pxa.f()) {
                            this.h0 = new vx6(new gp6(this, (byte) 2));
                        }
                        l0();
                        W0();
                        return this.fragmentView;
                    }
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        ns5 ns5Var3 = new ns5(context, 1);
        this.s = ns5Var3;
        ns5Var3.setLayerType(i, null);
        ns5 ns5Var22 = this.s;
        ns5Var22.d = 4000L;
        ns5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, an.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, tzg.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, an.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        vp6Var.addView(this.e, tzg.c(-1.0f, -1));
        this.e.setOnTouchListener(new q72((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        qsd.s(this.f, ord.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, tzg.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = ord.R5;
        qsd.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(an.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(qo6.M0(2131747748, null));
        TextView l3 = de9.l(this.e, this.h, tzg.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = l3;
        qsd.X(l3, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        this.e.addView(this.n, tzg.t(-2, -2, 17, 0, 6, 0, 0));
        this.U = new cw((byte) 26, context, (Object) this);
        eo0 c22 = getBaseSimpleGlass().g.c(this.U, null, false);
        jo0 jo0Var2 = new jo0(getResourceProvider());
        jo0Var2.e = new yz((byte) 23);
        jo0Var2.f(-1, 553648127);
        jo0Var2.e(0, 0);
        jo0Var2.d(372454195, 0);
        float O2 = an.O(8.0f);
        float f2 = -an.O(0.6666667f);
        jo0Var2.n = O2;
        jo0Var2.r = f2;
        jo0Var2.f = an.O(0.55f);
        jo0Var2.h = 0.0f;
        c22.q(jo0Var2);
        c22.t(an.M(29.0f), an.M(29.0f), 0.0f, 0.0f);
        c22.r(an.M(12.0f));
        this.c0 = c22;
        cw cwVar3 = this.U;
        np6 np6Var22 = new np6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = np6Var22;
        cwVar3.setAdapter(np6Var22);
        cw cwVar22 = this.U;
        xh6 xh6Var2 = new xh6(1, false);
        this.Y = xh6Var2;
        cwVar22.setLayoutManager(xh6Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        vp6Var.addView(this.U, tzg.e(i2, i2, 51));
        vh7Var = this.M0;
        if (vh7Var != null) {
            np6 np6Var32 = this.T;
            np6Var32.L = this.M0.k.media.address;
            np6Var32.Q();
        }
        this.U.setOnScrollListener(new kp6(this, b2));
        ((lh3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new j04(this, context, (byte) 22));
        this.U.setOnItemClickListener(new co9(this) { // from class: ep6
            public final /* synthetic */ xp6 b;

            {
                this.b = this;
            }

            @Override // co9
            public final void e(int i62, View view2) {
                vh7 vh7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                xp6 xp6Var = this.b;
                switch (b62) {
                    case 0:
                        xp6Var.t0 = -1L;
                        byte b7 = xp6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (vh7Var62 = xp6Var.M0) != null && (!vh7Var62.O3() || b7 == 6)) {
                                    mc5 mc5Var = xp6Var.I;
                                    if (mc5Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = xp6Var.M0.k.media.geo;
                                        mc5Var.b(((yhg) j).newCameraUpdateLatLngZoom(new cw5(geoPoint.lat, geoPoint._long), xp6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (xp6Var.P0 != null && xp6Var.D0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = an.c0(xp6Var.D0.getLatitude());
                                        tL_messageMediaGeo.geo._long = an.c0(xp6Var.D0.getLongitude());
                                        xp6Var.P0.b(tL_messageMediaGeo, xp6Var.Q0, true, 0, 0L);
                                        xp6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !xp6Var.getLocationController().i(xp6Var.p0) || xp6Var.T.d(i62) != 7) {
                                    if (b7 != 2 || !xp6Var.getLocationController().i(xp6Var.p0) || xp6Var.T.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = xp6Var.T.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof sp6) {
                                                    sp6 sp6Var = (sp6) I;
                                                    xp6Var.t0 = sp6Var.a;
                                                    if (xp6Var.u0) {
                                                        xp6Var.u0 = false;
                                                        xp6Var.Z0();
                                                    }
                                                    xp6Var.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(sp6Var.e.a(), xp6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                xp6Var.P0.b((TLRPC.TL_messageMediaVenue) I, xp6Var.Q0, true, 0, 0L);
                                                xp6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!xp6Var.getLocationController().i(xp6Var.p0)) {
                                            xp6Var.K0(false);
                                            break;
                                        } else {
                                            xp6Var.getLocationController().k(xp6Var.p0);
                                            xp6Var.T.f();
                                            xp6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        xp6Var.K0(xp6Var.getLocationController().h(xp6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    xp6Var.getLocationController().k(xp6Var.p0);
                                    xp6Var.T.f();
                                    xp6Var.finishFragment();
                                    break;
                                }
                            } else {
                                mc5 mc5Var2 = xp6Var.I;
                                if (mc5Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = xp6Var.K0.geo_point;
                                    mc5Var2.b(((yhg) j2).newCameraUpdateLatLngZoom(new cw5(geoPoint2.lat, geoPoint2._long), xp6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) xp6Var.T.I(i62)) != null) {
                            if (xp6Var.p0 != 0) {
                                df[] dfVarArr = {new df(3, null, xp6Var.getParentActivity())};
                                kyc kycVar = new kyc();
                                kycVar.address = tL_messageMediaVenue.address;
                                kycVar.channel = xp6Var.getMessagesController().j1(-xp6Var.p0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                kycVar.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                dfVarArr[0].setOnCancelListener(new xv0(xp6Var, xp6Var.getConnectionsManager().sendRequest(kycVar, new qi5(xp6Var, dfVarArr, tL_messageMediaVenue, b9)), b8));
                                xp6Var.showDialog(dfVarArr[0]);
                                break;
                            } else {
                                xp6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                xp6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        xp6Var.B0(i62);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        vp6Var.addView(this.S, vp6Var.indexOfChild(this.U), tzg.e(i2, i2, 51));
        zv5 onCreateMapView2 = ((yhg) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((pga) ((jq2) onCreateMapView2).b).setAlpha(0.0f);
        zv5 zv5Var2 = this.K;
        jq2 jq2Var2 = (jq2) zv5Var2;
        jq2Var2.c = new fp6(this, b);
        jq2Var2.d = new fp6(this, b2);
        jq2Var2.e = new gp6(this, (byte) 7);
        new Thread(new hp6(this, zv5Var2, b2)).start();
        vh7Var2 = this.M0;
        if (vh7Var2 != null) {
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        np6 np6Var;
        np6 np6Var2;
        if (i == e38.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == e38.E4) {
            this.n0 = false;
            np6 np6Var3 = this.T;
            if (np6Var3 != null) {
                np6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == e38.F4) {
            this.n0 = true;
            np6 np6Var4 = this.T;
            if (np6Var4 != null) {
                np6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == e38.M4) {
            np6 np6Var5 = this.T;
            if (np6Var5 != null) {
                np6Var5.f();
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
                vh7 vh7Var = (vh7) arrayList.get(i3);
                boolean O3 = vh7Var.O3();
                TLRPC.Message message = vh7Var.k;
                if (O3) {
                    k0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && dm3.D(vh7.E0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    ti4 ti4Var = this.O;
                    if (ti4Var != null) {
                        ti4Var.z();
                        this.O = null;
                    }
                }
            }
            if (!z || (np6Var2 = this.T) == null) {
                return;
            }
            np6Var2.N(this.r0);
            return;
        }
        if (i == e38.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                vh7 vh7Var2 = (vh7) arrayList2.get(i4);
                if (vh7Var2.O3()) {
                    TLRPC.Message message2 = vh7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    sp6 sp6Var = (sp6) this.s0.f(peer != null ? vh7.F1(peer) : vh7.E0(message2));
                    if (sp6Var != null) {
                        kq6 h = getLocationController().h(longValue);
                        if (h == null || h.b != vh7Var2.i1()) {
                            TLRPC.Message message3 = vh7Var2.k;
                            sp6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            cw5 cw5Var = new cw5(geoPoint.lat, geoPoint._long);
                            sp6Var.e.b(cw5Var);
                            if (this.t0 == sp6Var.a) {
                                this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(sp6Var.e.a()));
                            }
                            lc5 lc5Var = sp6Var.f;
                            if (lc5Var != null) {
                                lc5Var.a();
                                sp6Var.f.b(cw5Var);
                                int i5 = vh7Var2.k.media.heading;
                                if (i5 != 0) {
                                    sp6Var.f.c(i5);
                                    if (!sp6Var.g) {
                                        sp6Var.f.a.a(z0g.b(R.drawable.map_pin_cone2));
                                        sp6Var.g = true;
                                    }
                                } else if (sp6Var.g) {
                                    sp6Var.f.c(0.0f);
                                    sp6Var.f.a.a(z0g.b(R.drawable.map_pin_circle));
                                    sp6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (np6Var = this.T) != null) {
                np6Var.f();
                qe9 qe9Var = this.R;
                if (qe9Var != null) {
                    qe9Var.c(true);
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
            arrayList.add(new ssd(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.oj));
            i++;
        }
        arrayList.add(new ssd(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b5));
        u4b u4bVar = this.r;
        arrayList.add(new ssd(u4bVar != null ? u4bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.d5));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.bj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.cj));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.hj));
        arrayList.add(new ssd(this.U, 393216, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Wi));
        arrayList.add(new ssd(this.U, 393216, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Zi));
        arrayList.add(new ssd(this.U, 393248, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Vi));
        arrayList.add(new ssd(this.U, 393248, new Class[]{gna.class}, new String[]{"imageView"}, (Drawable[]) null, (rsd) null, ord.Yi));
        arrayList.add(new ssd(this.U, 196608, new Class[]{mq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (rsd) null, ord.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return gr2.h(getThemedColor(ord.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final sp6 k0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = vh7.F1(message.from_id);
        fv6 fv6Var = this.s0;
        sp6 sp6Var = (sp6) fv6Var.f(F1);
        if (sp6Var == null) {
            sp6Var = new sp6();
            sp6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                sp6Var.c = getMessagesController().b2(Long.valueOf(sp6Var.b.from_id.user_id));
                sp6Var.a = sp6Var.b.from_id.user_id;
            } else {
                long E0 = vh7.E0(message);
                if (dm3.D(E0)) {
                    sp6Var.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    sp6Var.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                sp6Var.a = E0;
            }
            P0(sp6Var);
            try {
                hk3 hk3Var = (hk3) ((yhg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                wy6 wy6Var = (wy6) hk3Var.b;
                wy6 wy6Var2 = (wy6) hk3Var.b;
                wy6Var.a = new LatLng(d, d2);
                Bitmap q0 = q0(sp6Var);
                if (q0 != null) {
                    wy6Var2.d = z0g.a(q0);
                    wy6Var2.e = 0.5f;
                    wy6Var2.f = 0.8010882f;
                    sp6Var.e = this.I.a(hk3Var);
                    if (!zfe.D(sp6Var.c)) {
                        hk3 hk3Var2 = (hk3) ((yhg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((wy6) hk3Var2.b).a = new LatLng(d, d2);
                        wy6 wy6Var3 = (wy6) hk3Var2.b;
                        wy6Var3.r = true;
                        wy6Var3.e = 0.5f;
                        wy6Var3.f = 0.5f;
                        lc5 a = this.I.a(hk3Var2);
                        sp6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            sp6Var.f.a.a(z0g.b(R.drawable.map_pin_cone2));
                            sp6Var.g = true;
                        } else {
                            a.c(0.0f);
                            sp6Var.f.a.a(z0g.b(R.drawable.map_pin_circle));
                            sp6Var.g = false;
                        }
                    }
                    this.r0.add(sp6Var);
                    fv6Var.k(sp6Var.a, sp6Var);
                    kq6 h = getLocationController().h(this.p0);
                    if (sp6Var.a == getUserConfig().e() && h != null && sp6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        vy6 vy6Var = sp6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        vy6Var.getClass();
                        try {
                            kth kthVar = (kth) vy6Var.a;
                            Parcel R = kthVar.R();
                            qsf.b(R, latLng);
                            kthVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new ku2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        } else {
            sp6Var.b = message;
            vy6 vy6Var2 = sp6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            vy6Var2.getClass();
            try {
                kth kthVar2 = (kth) vy6Var2.a;
                Parcel R2 = kthVar2.R();
                qsf.b(R2, latLng2);
                kthVar2.V(R2, 3);
                if (this.t0 == sp6Var.a) {
                    this.I.b(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(sp6Var.e.a()));
                }
            } catch (RemoteException e3) {
                yaf.j(e3);
                return null;
            }
        }
        qe9 qe9Var = this.R;
        if (qe9Var != null) {
            qe9Var.c(true);
        }
        Z0();
        return sp6Var;
    }

    public final void l0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        t26 t26Var = this.mSystemInsets;
        int i = t26Var.b;
        int i2 = t26Var.d;
        FrameLayout frameLayout = this.a0;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = wi0.h(i) - an.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.a0.requestLayout();
            }
        }
        this.U.setClipToPadding(false);
        this.U.setPadding(0, 0, 0, i2);
        oo9 oo9Var = this.V;
        if (oo9Var != null) {
            oo9Var.setClipToPadding(false);
            wi0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            v0(false);
        }
    }

    public final void m0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = ord.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        oo9 oo9Var = this.V;
        if (oo9Var != null && oo9Var.getVisibility() == 0) {
            oo9 oo9Var2 = this.V;
            rn0.a(oo9Var2, canvas, rectF, oo9Var2, viewGroup);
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
            zv5 zv5Var = this.K;
            pga pgaVar = zv5Var != null ? (pga) ((jq2) zv5Var).b : null;
            if (pgaVar != null && pgaVar.getParent() == this.S && pgaVar.getVisibility() == 0 && pgaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && ipe.c(this.g0, this.S, rectF2)) {
                    if (pgaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (pgaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(pgaVar.getX(), pgaVar.getY(), pgaVar.getX() + pgaVar.getWidth(), pgaVar.getY() + pgaVar.getHeight());
                    this.h0.a(canvas, rectF2, pgaVar.getAlpha());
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
            int M = an.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(e38.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            cw cwVar = this.U;
            rn0.a(cwVar, canvas2, rectF, cwVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void n0() {
        eo0 eo0Var = this.c0;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        cw cwVar = this.U;
        if (cwVar != null) {
            cwVar.invalidate();
        }
        if (this.I != null) {
            int i = an.B(getThemedColor(ord.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((yhg) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    ti4 ti4Var = this.O;
                    if (ti4Var != null) {
                        ti4Var.C(-1);
                        this.O.A(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                ti4 ti4Var2 = this.O;
                if (ti4Var2 != null) {
                    ti4Var2.C(-16777216);
                    this.O.A(TLObject.FLAG_29);
                }
            }
            L0();
        }
    }

    public final boolean o0() {
        if (r0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = ord.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = qo6.M0(2131749189, null);
                    alertDialog$Builder.j(qo6.M0(2131751729, null), new fp6(this, (byte) 5));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                mk4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        qe9 qe9Var = this.R;
        if (qe9Var == null) {
            zv5 zv5Var = this.K;
            if (zv5Var == null || ((GLSurfaceView) ((jq2) zv5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            qe9Var.a();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, e38.s);
        e38.e().b(this, e38.E4);
        e38.e().b(this, e38.F4);
        e38.e().b(this, e38.M4);
        vh7 vh7Var = this.M0;
        if (vh7Var != null && vh7Var.O3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, e38.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vx6 vx6Var = this.h0;
        if (vx6Var != null) {
            vx6Var.i = true;
            vx6Var.g = false;
            vx6Var.f();
            vx6Var.d = null;
            vx6Var.e = null;
            vx6Var.f = null;
        }
        e38.e().n(this, e38.E4);
        e38.e().n(this, e38.F4);
        e38.e().n(this, e38.M4);
        getNotificationCenter().n(this, e38.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, e38.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((t63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            zv5 zv5Var = this.K;
            if (zv5Var != null) {
                ((jq2) zv5Var).v();
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        np6 np6Var = this.T;
        if (np6Var != null) {
            np6Var.F();
        }
        x72 x72Var = this.W;
        if (x72Var != null) {
            x72Var.F();
        }
        gp6 gp6Var = this.T0;
        if (gp6Var != null) {
            an.r(gp6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sp6 sp6Var = (sp6) arrayList.get(i);
            ImageReceiver imageReceiver = sp6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                sp6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        sh8 sh8Var;
        super.onLowMemory();
        zv5 zv5Var = this.K;
        if (zv5Var == null || !this.A0 || (sh8Var = (sh8) ((iv2) ((pga) ((jq2) zv5Var).b).b).a) == null) {
            return;
        }
        try {
            e8h e8hVar = (e8h) sh8Var.c;
            e8hVar.V(e8hVar.R(), 6);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        zv5 zv5Var = this.K;
        if (zv5Var != null && this.A0) {
            try {
                ((jq2) zv5Var).y();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.B0 = false;
        U0();
        if (this.J0 != null) {
            try {
                ((t63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
        X0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        an.C2(getParentActivity(), this.classGuid);
        zv5 zv5Var = this.K;
        if (zv5Var != null && this.A0) {
            try {
                ((jq2) zv5Var).z();
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
        this.B0 = true;
        S0();
        T0();
        L0();
        v0(true);
        if (r0()) {
            this.w0 = false;
        } else if (this.w0 && (parentActivity = getParentActivity()) != null) {
            this.w0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        gp6 gp6Var = this.T0;
        if (gp6Var != null) {
            an.r(gp6Var);
            an.i3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        try {
            u4b u4bVar = this.r;
            if (u4bVar == null || u4bVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(ord.d5));
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((pga) ((jq2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((pga) ((jq2) this.K).b).getParent()).removeView((pga) ((jq2) this.K).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.S;
        if (b6Var != null) {
            b6Var.addView((pga) ((jq2) this.K).b, 0, tzg.e(-1, x0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((pga) ((jq2) this.K).b, 0, tzg.e(-1, -1, 51));
        }
    }

    public final void p0(int i) {
        c8h iygVar;
        if (this.I == null) {
            return;
        }
        boolean z = false;
        List<gw5> asList = Arrays.asList(new fw5(), new ew5());
        vv5 onCreateCircleOptions = ((yhg) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        hm2 hm2Var = (hm2) ((bl3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        hm2Var.getClass();
        hm2Var.a = latLng;
        double d = i;
        hm2 hm2Var2 = (hm2) ((bl3) onCreateCircleOptions).b;
        hm2Var2.b = d;
        if (A0()) {
            hm2Var2.d = -1771658281;
            hm2Var2.e = 476488663;
        } else {
            hm2Var2.d = -1774024971;
            hm2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (gw5 gw5Var : asList) {
            if (gw5Var instanceof fw5) {
                arrayList.add(new va3(20.0f, (byte) 1));
            } else if (gw5Var instanceof ew5) {
                arrayList.add(new va3(20.0f, (byte) 0));
            }
        }
        hm2Var2.r = arrayList;
        hm2Var2.c = 2.0f;
        mc5 mc5Var = this.I;
        us4 us4Var = mc5Var.a;
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel R = whgVar.R();
            qsf.b(R, hm2Var2);
            Parcel Q = whgVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = s3h.b;
            byte b = 6;
            if (readStrongBinder == null) {
                iygVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                iygVar = queryLocalInterface instanceof c8h ? (c8h) queryLocalInterface : new iyg(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            fm2 fm2Var = new fm2(iygVar);
            ti4 ti4Var = new ti4(mc5Var, fm2Var, z, b);
            mc5Var.c.put(fm2Var, ti4Var);
            this.O = ti4Var;
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final Bitmap q0(sp6 sp6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(an.M(62.0f), an.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, an.M(62.0f), an.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                je0 je0Var = new je0((krd) null);
                TLRPC.User user = sp6Var.c;
                if (user != null) {
                    je0Var.q(user);
                } else {
                    TLRPC.Chat chat = sp6Var.d;
                    if (chat != null) {
                        je0Var.p(chat);
                    }
                }
                canvas.translate(an.M(6.0f), an.M(6.0f));
                je0Var.setBounds(0, 0, an.M(50.0f), an.M(50.0f));
                je0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = sp6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : sp6Var.h.m();
                if (m != null && !m.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(m, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = an.M(50.0f) / m.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(an.M(6.0f), an.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(an.M(6.0f), an.M(6.0f), an.M(56.0f), an.M(56.0f));
                    canvas.drawRoundRect(rectF, an.M(25.0f), an.M(25.0f), paint);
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
                mk4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean r0() {
        return this instanceof yw1;
    }

    public final void s0(ArrayList arrayList) {
        xv5 onCreateLatLngBoundsBuilder = this.q0 ? ((yhg) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((zo4) onCreateLatLngBoundsBuilder).G(new cw5(geoPoint.lat, geoPoint._long));
                }
                k0(message);
                if (this.c.getVisibility() != 8 && vh7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new jo4((Object) this, (byte) 23)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.q0) {
                this.U.C0(0, an.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.O3()) {
                try {
                    zo4 zo4Var = (zo4) onCreateLatLngBoundsBuilder;
                    cw5 a = zo4Var.y().a();
                    cw5 H0 = H0(a, 100.0d, 100.0d);
                    zo4Var.G(H0(a, -100.0d, -100.0d));
                    zo4Var.G(H0);
                    jc5 y = zo4Var.y();
                    if (arrayList.size() > 1) {
                        try {
                            uv5 newCameraUpdateLatLngBounds = ((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(y, an.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean u0() {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i;
        boolean z3 = false;
        if (this.I != null) {
            ArrayList arrayList = new ArrayList();
            int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
            ArrayList arrayList2 = this.r0;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                sp6 sp6Var = (sp6) arrayList2.get(i2);
                lc5 lc5Var = sp6Var.e;
                if (lc5Var != null && (message = sp6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(lc5Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new cw5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    xv5 onCreateLatLngBoundsBuilder = ((yhg) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        cw5 cw5Var = (cw5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((zo4) onCreateLatLngBoundsBuilder).G(cw5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = cw5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = cw5Var.b;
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
                                mk4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            mk4.g(e, z2);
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
                        zo4 zo4Var = (zo4) onCreateLatLngBoundsBuilder;
                        zo4Var.G(new cw5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        zo4Var.G(new cw5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((yhg) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((zo4) onCreateLatLngBoundsBuilder).y(), an.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        if (this.U != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.Q0;
                if (b == 6) {
                    this.R0 = qz6.z(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = qz6.z(73.0f, measuredHeight, i);
                } else {
                    this.R0 = qz6.z(66.0f, measuredHeight, i);
                }
                qp6 qp6Var = this.U0;
                if (qp6Var != null && qp6Var.X(8) > 0) {
                    this.R0 -= an.M(200.0f);
                }
                this.f0 = an.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = an.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((pga) ((jq2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    mc5 mc5Var = this.I;
                    if (mc5Var != null) {
                        mc5Var.n(an.M(70.0f), 0, an.M(70.0f), w0());
                    }
                    ((pga) ((jq2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (!z) {
                    V0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.Y.g1(0, -an.M(i2));
                V0(false);
                this.U.post(new dz1(this, i2, b2));
            }
        }
    }

    public final int w0() {
        return an.M(10.0f) + this.k0 + this.f0;
    }

    public final int x0() {
        return an.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean y0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(vh7.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            s0(arrayList);
        }
        if (dm3.y(this.p0)) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (yg2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        s7d s7dVar = new s7d();
        long E0 = vh7.E0(this.M0.k);
        s7dVar.peer = getMessagesController().n1(E0);
        s7dVar.limit = 100;
        getConnectionsManager().sendRequest(s7dVar, new pz2(this, E0, (byte) 1));
        return arrayList != null;
    }

    public final UndoView z0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.S.removeView(undoViewArr[0]);
            this.S.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }
}
