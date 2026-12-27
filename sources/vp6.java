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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class vp6 extends e implements m28 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public au2 F0;
    public kc5 G0;
    public boolean H;
    public boolean H0;
    public lc5 I;
    public qv5 I0;
    public sv5 J;
    public dp6 J0;
    public xv5 K;
    public u0c K0;
    public sv5 L;
    public u0c L0;
    public boolean M;
    public hh7 M0;
    public float N;
    public boolean N0;
    public si4 O;
    public boolean O0;
    public double P;
    public rp6 P0;
    public boolean Q;
    public final byte Q0;
    public qd9 R;
    public int R0;
    public b6 S;
    public pp6 S0;
    public lp6 T;
    public ep6 T0;
    public cw U;
    public op6 U0;
    public pn9 V;
    public kh5 V0;
    public w72 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public vh6 Y;
    public boolean Y0;
    public v3b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public eo0 c0;
    public v3b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public ox6 h0;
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
    public v3b r;
    public final ArrayList r0;
    public ls5 s;
    public final dv6 s0;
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
    public vp6(int i) {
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
        this.s0 = new dv6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (an.q.x - a.getCurrentActionBarHeight()) - an.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        an.b0();
    }

    public static aw5 H0(aw5 aw5Var, double d, double d2) {
        double d3 = aw5Var.a;
        return new aw5(d3 + Math.toDegrees(d / 6366198.0d), aw5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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
        return (getResourceProvider() == null && fqd.I.o()) || an.B(getThemedColor(fqd.X5)) < 0.721f;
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
        lc5 lc5Var = this.I;
        if (equals) {
            e = lc5Var.e();
            f = 4.0f;
        } else {
            e = lc5Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        lc5 lc5Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        lc5Var2.b(((jgg) j).newCameraUpdateLatLngZoom(new aw5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        ep6 ep6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (ep6Var = this.T0) == null) {
            return;
        }
        an.i3(ep6Var, 5000L);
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
        iq6 h = getLocationController().h(this.p0);
        if (h != null) {
            s3d s3dVar = new s3d();
            s3dVar.peer = getMessagesController().n1(h.a);
            s3dVar.id = h.b;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            s3dVar.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = jq6.f(this.currentAccount).s;
            s3dVar.media.geo_point.lat = an.c0(location.getLatitude());
            s3dVar.media.geo_point._long = an.c0(location.getLongitude());
            s3dVar.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            TLRPC.InputMedia inputMedia = s3dVar.media;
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
            inputMedia.heading = jq6.e(location);
            TLRPC.InputMedia inputMedia2 = s3dVar.media;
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
            hh7 hh7Var = h.h;
            if (hh7Var != null && (message = hh7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().w1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(s3dVar, null);
            q28.e().k(q28.M4, new Object[0]);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (g1 = wp7.g1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        g1.edit().putInt("proximityhint", i + 1).commit();
        if (cm3.D(this.p0)) {
            this.s.v(oo6.a0("ProximityTooltioUser", null, 2131746176, nee.k(getMessagesController().b2(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(oo6.M0(2131746177, null));
        }
        this.s.y();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        xv5 xv5Var = this.K;
        if (xv5Var == null || (gLSurfaceView = (GLSurfaceView) ((iq2) xv5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new fc6(this, gLSurfaceView, (byte) 23));
        return true;
    }

    public final void J0(qp6 qp6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (qp6Var == null || (message = qp6Var.b) == null) {
            hh7 hh7Var = this.M0;
            if (hh7Var != null) {
                TLRPC.GeoPoint geoPoint = hh7Var.k.media.geo;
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
        boolean z = z31.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || r0() || getParentActivity() == null || this.C0 == null || !o0()) {
            return;
        }
        final TLRPC.User b2 = cm3.D(this.p0) ? getMessagesController().b2(Long.valueOf(this.p0)) : null;
        showDialog(dl.B(getParentActivity(), z, b2, new fs7() { // from class: gp6
            @Override // fs7
            public final void a(int i) {
                boolean z2 = z;
                vp6.this.E0(i, b2, z2);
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
            qfa qfaVar = (qfa) ((iq2) this.K).b;
            TextureView textureView2 = (TextureView) t0(qfaVar, TextureView.class);
            this.g0 = textureView2;
            ox6 ox6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) t0(qfaVar, SurfaceView.class) : null;
            if (ox6Var.d != surfaceView2) {
                ox6Var.d = surfaceView2;
                ox6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof sp6)) {
                    this.g0.setSurfaceTextureListener(new sp6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof sp6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new sp6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        qp6 qp6Var = (qp6) this.s0.f(getUserConfig().e());
        iq6 h = getLocationController().h(this.p0);
        if (qp6Var != null && h != null && qp6Var.b.id == h.b) {
            aw5 aw5Var = new aw5(location.getLatitude(), location.getLongitude());
            qp6Var.e.b(aw5Var);
            kc5 kc5Var = qp6Var.f;
            if (kc5Var != null) {
                kc5Var.b(aw5Var);
            }
            if (this.t0 == qp6Var.a) {
                this.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qp6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            aw5 aw5Var2 = new aw5(location.getLatitude(), location.getLongitude());
            lp6 lp6Var = this.T;
            if (lp6Var != null) {
                lp6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(aw5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(aw5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        qd9 qd9Var = this.R;
        if (qd9Var != null) {
            qd9Var.c(true);
        }
        si4 si4Var = this.O;
        if (si4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            em2 em2Var = (em2) si4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            em2Var.getClass();
            try {
                twg twgVar = (twg) em2Var.a;
                Parcel R = twgVar.R();
                brf.b(R, latLng);
                twgVar.V(R, 3);
            } catch (RemoteException e) {
                j9f.j(e);
                return;
            }
        }
        au2 au2Var = this.F0;
        if (au2Var != null) {
            au2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        eo0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(d0g.m(getResourceProvider()));
        c.s(an.M(23.0f));
        c.r(an.M(6.0f));
        view.setBackground(c);
        y4h.a(view);
    }

    public final void O0(hh7 hh7Var) {
        this.M0 = hh7Var;
        this.p0 = hh7.E0(hh7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(qp6 qp6Var) {
        if (qp6Var.h == null) {
            TLRPC.User user = qp6Var.c;
            TLRPC.Chat chat = qp6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            je0 je0Var = new je0((bqd) null);
            if (user != null) {
                je0Var.q(user);
            } else {
                je0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new i04(this, qp6Var, (byte) 23);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, je0Var, null);
            qp6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = an.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = an.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = jq6.e(this.C0);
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
        qd9 qd9Var = this.R;
        if (qd9Var != null) {
            qd9Var.a();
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(c93.h).setDuration(420L).withEndAction(new zde((byte) 24, this, z)).start();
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
        au2 au2Var = this.F0;
        if (au2Var == null) {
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
                au2Var = new au2(new dp6(this, (byte) 3));
                this.F0 = au2Var;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        au2Var.a(this.C0);
        au2 au2Var2 = this.F0;
        if (au2Var2.f) {
            return;
        }
        try {
            if (au2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                au2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                au2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    au2Var2.d = au2Var2.b.getDefaultSensor(1);
                    au2Var2.e = au2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = au2Var2.c;
            if (sensor != null) {
                au2Var2.b.registerListener(au2Var2, sensor, 1);
            } else {
                Sensor sensor2 = au2Var2.d;
                if (sensor2 == null || au2Var2.e == null) {
                    return;
                }
                au2Var2.b.registerListener(au2Var2, sensor2, 1);
                au2Var2.b.registerListener(au2Var2, au2Var2.e, 1);
            }
            au2Var2.f = true;
            au2Var2.L = 0L;
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            qv5 onCreateLocationRequest = ((s63) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((gc5) onCreateLocationRequest).c();
            ((gc5) this.I0).b();
            ((gc5) this.I0).a();
            this.J0 = new dp6(this, (byte) 2);
        }
        try {
            ((s63) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void U0() {
        au2 au2Var = this.F0;
        if (au2Var == null || !au2Var.f) {
            return;
        }
        au2Var.f = false;
        au2Var.x = false;
        try {
            au2Var.b.unregisterListener(au2Var);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        qo9 N = this.U.N(0);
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
            xv5 xv5Var = this.K;
            if (i2 <= 0) {
                if (((qfa) ((iq2) xv5Var).b).getVisibility() == 0) {
                    ((qfa) ((iq2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((qfa) ((iq2) xv5Var).b).getVisibility() == 4) {
                ((qfa) ((iq2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((qfa) ((iq2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((cz6.z(53.0f, i2 - this.k0, an.M(46.0f) + wi0.h(this.mSystemInsets.b)) - an.M(7.0f)) / an.M(48.0f));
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
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((qfa) ((iq2) this.K).b).getLayoutParams()) == null || layoutParams.height == x0()) {
                return;
            }
            layoutParams.height = x0();
            lc5 lc5Var = this.I;
            if (lc5Var != null) {
                lc5Var.n(an.M(70.0f), 0, an.M(70.0f), w0());
            }
            ((qfa) ((iq2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        pn9 pn9Var = this.V;
        if (!z) {
            pn9Var.setEmptyView(this.e);
            return;
        }
        pn9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        xv5 xv5Var;
        b6 b6Var;
        ox6 ox6Var = this.h0;
        if (ox6Var == null || (xv5Var = this.K) == null) {
            return;
        }
        qfa qfaVar = (qfa) ((iq2) xv5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && qfaVar.getParent() != null && qfaVar.getVisibility() == 0;
        if (ox6Var.g != z) {
            ox6Var.g = z;
            if (z) {
                ox6Var.c();
            } else {
                ox6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        au2 au2Var = this.F0;
        boolean z2 = au2Var != null && au2Var.K;
        try {
            kc5 kc5Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (kc5Var == null) {
                gk3 gk3Var = (gk3) ((jgg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((iy6) gk3Var.b).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                iy6 iy6Var = (iy6) gk3Var.b;
                iy6Var.r = true;
                iy6Var.e = 0.5f;
                iy6Var.f = 0.5f;
                iy6Var.d = pzf.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(gk3Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                hy6 hy6Var = kc5Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                hy6Var.getClass();
                try {
                    vrh vrhVar = (vrh) hy6Var.a;
                    Parcel R = vrhVar.R();
                    brf.b(R, latLng);
                    vrhVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new ju2(e);
                }
            }
            kc5 kc5Var2 = this.G0;
            if (kc5Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    kc5Var2.a.a(pzf.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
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
            TLRPC.Message message = ((qp6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.h5));
        hashSet.add(Integer.valueOf(fqd.U6));
        hashSet.add(Integer.valueOf(fqd.V6));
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
        hashSet.add(Integer.valueOf(fqd.qj));
        hashSet.add(Integer.valueOf(fqd.oj));
        hashSet.add(Integer.valueOf(fqd.pj));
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
        hh7 hh7Var;
        hh7 hh7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        lp6 lp6Var = this.T;
        if (lp6Var != null) {
            lp6Var.F();
        }
        w72 w72Var = this.W;
        if (w72Var != null) {
            w72Var.F();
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
        ww5 ww5Var = this.parentLayout;
        if (ww5Var != null && ((ActionBarLayout) ww5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp6(this));
        u3b E = this.simpleActionBar.E();
        v3b a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, oo6.M0(2131748329, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, oo6.M0(2131745510, null));
        this.d.e(4, R.drawable.msg_hybrid, oo6.M0(2131748917, null));
        this.d.setContentDescription(oo6.M0(2131754834, null));
        u0c u0cVar = this.K0;
        byte b5 = this.Q0;
        if (u0cVar != null) {
            this.simpleActionBar.setTitle(oo6.M0(2131752144, null));
        } else {
            hh7 hh7Var3 = this.M0;
            if (hh7Var3 == null) {
                this.simpleActionBar.setTitle(oo6.M0(2131745012, null));
                if (b5 != 4) {
                    v3b a2 = E.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.H0 = new h40(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(oo6.M0(2131745398, null));
                    this.r.setContentDescription(oo6.M0(2131745398, null));
                }
            } else if (hh7Var3.O3()) {
                this.simpleActionBar.setTitle(oo6.M0(2131753919, null));
                v3b a3 = E.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, oo6.M0(2131750353, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(oo6.M0(2131752144, null));
                    } else {
                        this.simpleActionBar.setTitle(oo6.M0(2131744960, null));
                    }
                }
                if (b5 != 3) {
                    v3b a4 = E.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, oo6.M0(2131747361, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, oo6.M0(2131745168, null));
                    }
                    this.Z.setContentDescription(oo6.M0(2131754834, null));
                }
            }
        }
        FrameLayout tp6Var = new tp6(this, context);
        this.fragmentView = tp6Var;
        int i3 = fqd.b5;
        hrd.h(i3, getResourceProvider(), tp6Var);
        this.k0 = an.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 20);
        this.S = b6Var;
        b6Var.setBackgroundDrawable(new vd1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, hyg.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = hyg.e(-1, -2, 83);
        e.bottomMargin = an.M(1.0f) + an.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            hrd.X(textView, fqd.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(an.o());
            textView.setGravity(17);
            textView.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
            this.simpleActionBar.addView(textView, hyg.e(-2, 58, 1));
            textView.setText(oo6.M0(2131747360, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: zo6
                public final /* synthetic */ vp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lc5 lc5Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    vp6 vp6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            vp6Var.t0 = -1L;
                            vp6Var.N0 = true;
                            if (vp6Var.u0()) {
                                vp6Var.u0 = true;
                                vp6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (vp6Var.getParentActivity() != null && vp6Var.C0 != null && vp6Var.o0() && vp6Var.I != null) {
                                ls5 ls5Var = vp6Var.s;
                                if (ls5Var != null) {
                                    ls5Var.f(true);
                                }
                                wp7.g1().edit().putInt("proximityhint", 3).commit();
                                iq6 h = vp6Var.getLocationController().h(vp6Var.p0);
                                if (vp6Var.y) {
                                    vp6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    vp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    si4 si4Var = vp6Var.O;
                                    if (si4Var != null) {
                                        si4Var.z();
                                        vp6Var.O = null;
                                    }
                                    vp6Var.y = true;
                                    vp6Var.z0().k(0L, 25, 0, null, new ep6(vp6Var, b8), new fc6(vp6Var, h, (byte) 24));
                                    break;
                                } else {
                                    si4 si4Var2 = vp6Var.O;
                                    byte b10 = 6;
                                    if (si4Var2 == null) {
                                        vp6Var.p0(500);
                                    } else {
                                        em2 em2Var = (em2) si4Var2.b;
                                        em2Var.getClass();
                                        try {
                                            twg twgVar = (twg) em2Var.a;
                                            Parcel Q = twgVar.Q(twgVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            vp6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            j9f.j(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User b22 = cm3.D(vp6Var.p0) ? vp6Var.getMessagesController().b2(Long.valueOf(vp6Var.p0)) : null;
                                    Activity parentActivity = vp6Var.getParentActivity();
                                    dp6 dp6Var = new dp6(vp6Var, b10);
                                    i04 i04Var = new i04(vp6Var, b22, (byte) 24);
                                    ep6 ep6Var = new ep6(vp6Var, b7);
                                    qd9 qd9Var = new qd9(parentActivity);
                                    qd9Var.a = null;
                                    qd9Var.d = -1;
                                    qd9Var.e = false;
                                    qd9Var.f = false;
                                    qd9Var.h = null;
                                    qd9Var.n = new Rect();
                                    qd9Var.x = true;
                                    qd9Var.J = c93.h;
                                    qd9Var.setWillNotDraw(false);
                                    qd9Var.U = ep6Var;
                                    qd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    hrd.x(qd9Var, mutate, fqd.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    qd9Var.y = i4;
                                    md9 md9Var = new md9(qd9Var.getContext());
                                    qd9Var.w = md9Var;
                                    md9Var.setBackgroundDrawable(mutate);
                                    md9Var.setPadding(i4, (an.M(8.0f) + rect.top) - 1, i4, 0);
                                    md9Var.setVisibility(4);
                                    qd9Var.addView(md9Var, 0, hyg.e(-1, -2, 80));
                                    oo6.l();
                                    qd9Var.S = oo6.g0.booleanValue();
                                    qd9Var.Q = b22;
                                    qd9Var.M = dp6Var;
                                    o58 o58Var = new o58(parentActivity, null);
                                    qd9Var.K = o58Var;
                                    o58Var.setTextOffset(an.M(10.0f));
                                    o58Var.setItemCount(5);
                                    o58 o58Var2 = new o58(parentActivity, null);
                                    qd9Var.L = o58Var2;
                                    o58Var2.setItemCount(5);
                                    o58Var2.setTextOffset(-an.M(10.0f));
                                    nd9 nd9Var = new nd9(qd9Var, parentActivity);
                                    qd9Var.T = nd9Var;
                                    nd9Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    nd9Var.addView(frameLayout2, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(oo6.M0(2131748395, null));
                                    jl4.w(textView2, fqd.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new p72((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    nd9Var.addView(linearLayout, hyg.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    qd9Var.O = textView3;
                                    od9 od9Var = new od9(parentActivity);
                                    qd9Var.N = od9Var;
                                    linearLayout.addView(o58Var, hyg.l(0.5f, 0, q28.s4));
                                    o58Var.setFormatter(new ld9(qd9Var, (byte) 0));
                                    o58Var.setMinValue(0);
                                    o58Var.setMaxValue(10);
                                    o58Var.setWrapSelectorWheel(false);
                                    o58Var.setTextOffset(an.M(20.0f));
                                    ld9 ld9Var = new ld9(qd9Var, (byte) 1);
                                    o58Var.setOnValueChangedListener(ld9Var);
                                    o58Var2.setMinValue(0);
                                    o58Var2.setMaxValue(10);
                                    o58Var2.setWrapSelectorWheel(false);
                                    o58Var2.setTextOffset(-an.M(20.0f));
                                    linearLayout.addView(o58Var2, hyg.l(0.5f, 0, q28.s4));
                                    o58Var2.setFormatter(new ld9(qd9Var, (byte) 2));
                                    o58Var2.setOnValueChangedListener(ld9Var);
                                    o58Var.setValue(0);
                                    o58Var2.setValue(6);
                                    nd9Var.addView(frameLayout3, hyg.t(-1, 48, 83, 16, 15, 16, 16));
                                    od9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                    od9Var.setGravity(17);
                                    hrd.X(od9Var, fqd.Bi, null);
                                    od9Var.setTextSize(1, 14.0f);
                                    od9Var.setMaxLines(2);
                                    od9Var.setTypeface(an.o());
                                    od9Var.setBackgroundDrawable(xpd.f(fqd.xi, 4.0f));
                                    frameLayout3.addView(od9Var, hyg.c(48.0f, -1));
                                    od9Var.setOnClickListener(new o59(qd9Var, i04Var, (byte) 2));
                                    textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    hrd.X(textView3, fqd.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, hyg.c(48.0f, -1));
                                    md9Var.addView(nd9Var, hyg.e(-1, -2, 51));
                                    vp6Var.R = qd9Var;
                                    ((FrameLayout) vp6Var.fragmentView).addView(qd9Var, hyg.c(-1.0f, -1));
                                    qd9 qd9Var2 = vp6Var.R;
                                    qd9Var2.r = false;
                                    AnimatorSet animatorSet = qd9Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        qd9Var2.s = null;
                                    }
                                    md9 md9Var2 = qd9Var2.w;
                                    Point point = an.q;
                                    md9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!qd9Var2.r) {
                                        md9Var2.setVisibility(0);
                                        if (qd9Var2.x) {
                                            qd9Var2.setLayerType(2, null);
                                        }
                                        md9Var2.setTranslationY(md9Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        qd9Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(md9Var2, (Property<md9, Float>) View.TRANSLATION_Y, 0.0f));
                                        qd9Var2.s.setDuration(400L);
                                        qd9Var2.s.setStartDelay(20L);
                                        qd9Var2.s.setInterpolator(qd9Var2.J);
                                        qd9Var2.s.addListener(new pd9(qd9Var2, b9));
                                        q28.e().k(101, 512);
                                        qd9Var2.s.start();
                                    }
                                    qd9Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                vp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = vp6Var.Q0;
                            Activity parentActivity2 = vp6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (vp6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vp6Var.getParentActivity());
                                    int i5 = fqd.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, vp6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, vp6Var.getResourceProvider());
                                    SpannableStringBuilder X2 = an.X2(oo6.M0(2131746869, null));
                                    df dfVar = alertDialog$Builder.a;
                                    dfVar.X = X2;
                                    alertDialog$Builder.g(oo6.M0(2131746865, null), new dp6(vp6Var, b7));
                                    alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                    vp6Var.showDialog(dfVar);
                                    break;
                                }
                            } else if (vp6Var.o0() || b11 == 3) {
                                if ((vp6Var.M0 != null && b11 != 3) || vp6Var.K0 != null) {
                                    if (vp6Var.C0 != null && (lc5Var = vp6Var.I) != null) {
                                        lc5Var.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude()), vp6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (vp6Var.C0 != null && vp6Var.I != null) {
                                    ImageView imageView = vp6Var.a;
                                    int i6 = fqd.ej;
                                    hrd.s(imageView, i6, vp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    vp6Var.a.setTag(Integer.valueOf(i6));
                                    vp6Var.T.L(null);
                                    vp6Var.N0 = false;
                                    vp6Var.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        j4b titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            eo0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(d0g.m(getResourceProvider()));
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
        int i4 = fqd.ej;
        bqd resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(oo6.M0(2131754826, null));
        this.b0.addView(this.a, hyg.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: zo6
            public final /* synthetic */ vp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lc5 lc5Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                vp6 vp6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        vp6Var.t0 = -1L;
                        vp6Var.N0 = true;
                        if (vp6Var.u0()) {
                            vp6Var.u0 = true;
                            vp6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vp6Var.getParentActivity() != null && vp6Var.C0 != null && vp6Var.o0() && vp6Var.I != null) {
                            ls5 ls5Var = vp6Var.s;
                            if (ls5Var != null) {
                                ls5Var.f(true);
                            }
                            wp7.g1().edit().putInt("proximityhint", 3).commit();
                            iq6 h = vp6Var.getLocationController().h(vp6Var.p0);
                            if (vp6Var.y) {
                                vp6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                vp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                si4 si4Var = vp6Var.O;
                                if (si4Var != null) {
                                    si4Var.z();
                                    vp6Var.O = null;
                                }
                                vp6Var.y = true;
                                vp6Var.z0().k(0L, 25, 0, null, new ep6(vp6Var, b8), new fc6(vp6Var, h, (byte) 24));
                                break;
                            } else {
                                si4 si4Var2 = vp6Var.O;
                                byte b10 = 6;
                                if (si4Var2 == null) {
                                    vp6Var.p0(500);
                                } else {
                                    em2 em2Var = (em2) si4Var2.b;
                                    em2Var.getClass();
                                    try {
                                        twg twgVar = (twg) em2Var.a;
                                        Parcel Q = twgVar.Q(twgVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vp6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        j9f.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = cm3.D(vp6Var.p0) ? vp6Var.getMessagesController().b2(Long.valueOf(vp6Var.p0)) : null;
                                Activity parentActivity = vp6Var.getParentActivity();
                                dp6 dp6Var = new dp6(vp6Var, b10);
                                i04 i04Var = new i04(vp6Var, b22, (byte) 24);
                                ep6 ep6Var = new ep6(vp6Var, b7);
                                qd9 qd9Var = new qd9(parentActivity);
                                qd9Var.a = null;
                                qd9Var.d = -1;
                                qd9Var.e = false;
                                qd9Var.f = false;
                                qd9Var.h = null;
                                qd9Var.n = new Rect();
                                qd9Var.x = true;
                                qd9Var.J = c93.h;
                                qd9Var.setWillNotDraw(false);
                                qd9Var.U = ep6Var;
                                qd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                hrd.x(qd9Var, mutate, fqd.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                qd9Var.y = i42;
                                md9 md9Var = new md9(qd9Var.getContext());
                                qd9Var.w = md9Var;
                                md9Var.setBackgroundDrawable(mutate);
                                md9Var.setPadding(i42, (an.M(8.0f) + rect.top) - 1, i42, 0);
                                md9Var.setVisibility(4);
                                qd9Var.addView(md9Var, 0, hyg.e(-1, -2, 80));
                                oo6.l();
                                qd9Var.S = oo6.g0.booleanValue();
                                qd9Var.Q = b22;
                                qd9Var.M = dp6Var;
                                o58 o58Var = new o58(parentActivity, null);
                                qd9Var.K = o58Var;
                                o58Var.setTextOffset(an.M(10.0f));
                                o58Var.setItemCount(5);
                                o58 o58Var2 = new o58(parentActivity, null);
                                qd9Var.L = o58Var2;
                                o58Var2.setItemCount(5);
                                o58Var2.setTextOffset(-an.M(10.0f));
                                nd9 nd9Var = new nd9(qd9Var, parentActivity);
                                qd9Var.T = nd9Var;
                                nd9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                nd9Var.addView(frameLayout2, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(oo6.M0(2131748395, null));
                                jl4.w(textView2, fqd.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new p72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                nd9Var.addView(linearLayout, hyg.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qd9Var.O = textView3;
                                od9 od9Var = new od9(parentActivity);
                                qd9Var.N = od9Var;
                                linearLayout.addView(o58Var, hyg.l(0.5f, 0, q28.s4));
                                o58Var.setFormatter(new ld9(qd9Var, (byte) 0));
                                o58Var.setMinValue(0);
                                o58Var.setMaxValue(10);
                                o58Var.setWrapSelectorWheel(false);
                                o58Var.setTextOffset(an.M(20.0f));
                                ld9 ld9Var = new ld9(qd9Var, (byte) 1);
                                o58Var.setOnValueChangedListener(ld9Var);
                                o58Var2.setMinValue(0);
                                o58Var2.setMaxValue(10);
                                o58Var2.setWrapSelectorWheel(false);
                                o58Var2.setTextOffset(-an.M(20.0f));
                                linearLayout.addView(o58Var2, hyg.l(0.5f, 0, q28.s4));
                                o58Var2.setFormatter(new ld9(qd9Var, (byte) 2));
                                o58Var2.setOnValueChangedListener(ld9Var);
                                o58Var.setValue(0);
                                o58Var2.setValue(6);
                                nd9Var.addView(frameLayout3, hyg.t(-1, 48, 83, 16, 15, 16, 16));
                                od9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                od9Var.setGravity(17);
                                hrd.X(od9Var, fqd.Bi, null);
                                od9Var.setTextSize(1, 14.0f);
                                od9Var.setMaxLines(2);
                                od9Var.setTypeface(an.o());
                                od9Var.setBackgroundDrawable(xpd.f(fqd.xi, 4.0f));
                                frameLayout3.addView(od9Var, hyg.c(48.0f, -1));
                                od9Var.setOnClickListener(new o59(qd9Var, i04Var, (byte) 2));
                                textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                textView3.setGravity(17);
                                hrd.X(textView3, fqd.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, hyg.c(48.0f, -1));
                                md9Var.addView(nd9Var, hyg.e(-1, -2, 51));
                                vp6Var.R = qd9Var;
                                ((FrameLayout) vp6Var.fragmentView).addView(qd9Var, hyg.c(-1.0f, -1));
                                qd9 qd9Var2 = vp6Var.R;
                                qd9Var2.r = false;
                                AnimatorSet animatorSet = qd9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qd9Var2.s = null;
                                }
                                md9 md9Var2 = qd9Var2.w;
                                Point point = an.q;
                                md9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qd9Var2.r) {
                                    md9Var2.setVisibility(0);
                                    if (qd9Var2.x) {
                                        qd9Var2.setLayerType(2, null);
                                    }
                                    md9Var2.setTranslationY(md9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qd9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(md9Var2, (Property<md9, Float>) View.TRANSLATION_Y, 0.0f));
                                    qd9Var2.s.setDuration(400L);
                                    qd9Var2.s.setStartDelay(20L);
                                    qd9Var2.s.setInterpolator(qd9Var2.J);
                                    qd9Var2.s.addListener(new pd9(qd9Var2, b9));
                                    q28.e().k(101, 512);
                                    qd9Var2.s.start();
                                }
                                qd9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = vp6Var.Q0;
                        Activity parentActivity2 = vp6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vp6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vp6Var.getParentActivity());
                                int i5 = fqd.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vp6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, vp6Var.getResourceProvider());
                                SpannableStringBuilder X2 = an.X2(oo6.M0(2131746869, null));
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = X2;
                                alertDialog$Builder.g(oo6.M0(2131746865, null), new dp6(vp6Var, b7));
                                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                vp6Var.showDialog(dfVar);
                                break;
                            }
                        } else if (vp6Var.o0() || b11 == 3) {
                            if ((vp6Var.M0 != null && b11 != 3) || vp6Var.K0 != null) {
                                if (vp6Var.C0 != null && (lc5Var = vp6Var.I) != null) {
                                    lc5Var.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude()), vp6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vp6Var.C0 != null && vp6Var.I != null) {
                                ImageView imageView4 = vp6Var.a;
                                int i6 = fqd.ej;
                                hrd.s(imageView4, i6, vp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vp6Var.a.setTag(Integer.valueOf(i6));
                                vp6Var.T.L(null);
                                vp6Var.N0 = false;
                                vp6Var.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude())));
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
        hrd.X(this.b, fqd.xi, this.resourceProvider);
        this.b.setTypeface(an.o());
        this.b.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.b.setText(oo6.M0(2131748383, null));
        this.b0.addView(this.b, hyg.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: zo6
            public final /* synthetic */ vp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lc5 lc5Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                vp6 vp6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        vp6Var.t0 = -1L;
                        vp6Var.N0 = true;
                        if (vp6Var.u0()) {
                            vp6Var.u0 = true;
                            vp6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vp6Var.getParentActivity() != null && vp6Var.C0 != null && vp6Var.o0() && vp6Var.I != null) {
                            ls5 ls5Var = vp6Var.s;
                            if (ls5Var != null) {
                                ls5Var.f(true);
                            }
                            wp7.g1().edit().putInt("proximityhint", 3).commit();
                            iq6 h = vp6Var.getLocationController().h(vp6Var.p0);
                            if (vp6Var.y) {
                                vp6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                vp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                si4 si4Var = vp6Var.O;
                                if (si4Var != null) {
                                    si4Var.z();
                                    vp6Var.O = null;
                                }
                                vp6Var.y = true;
                                vp6Var.z0().k(0L, 25, 0, null, new ep6(vp6Var, b8), new fc6(vp6Var, h, (byte) 24));
                                break;
                            } else {
                                si4 si4Var2 = vp6Var.O;
                                byte b10 = 6;
                                if (si4Var2 == null) {
                                    vp6Var.p0(500);
                                } else {
                                    em2 em2Var = (em2) si4Var2.b;
                                    em2Var.getClass();
                                    try {
                                        twg twgVar = (twg) em2Var.a;
                                        Parcel Q = twgVar.Q(twgVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vp6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        j9f.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = cm3.D(vp6Var.p0) ? vp6Var.getMessagesController().b2(Long.valueOf(vp6Var.p0)) : null;
                                Activity parentActivity = vp6Var.getParentActivity();
                                dp6 dp6Var = new dp6(vp6Var, b10);
                                i04 i04Var = new i04(vp6Var, b22, (byte) 24);
                                ep6 ep6Var = new ep6(vp6Var, b7);
                                qd9 qd9Var = new qd9(parentActivity);
                                qd9Var.a = null;
                                qd9Var.d = -1;
                                qd9Var.e = false;
                                qd9Var.f = false;
                                qd9Var.h = null;
                                qd9Var.n = new Rect();
                                qd9Var.x = true;
                                qd9Var.J = c93.h;
                                qd9Var.setWillNotDraw(false);
                                qd9Var.U = ep6Var;
                                qd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                hrd.x(qd9Var, mutate, fqd.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                qd9Var.y = i42;
                                md9 md9Var = new md9(qd9Var.getContext());
                                qd9Var.w = md9Var;
                                md9Var.setBackgroundDrawable(mutate);
                                md9Var.setPadding(i42, (an.M(8.0f) + rect.top) - 1, i42, 0);
                                md9Var.setVisibility(4);
                                qd9Var.addView(md9Var, 0, hyg.e(-1, -2, 80));
                                oo6.l();
                                qd9Var.S = oo6.g0.booleanValue();
                                qd9Var.Q = b22;
                                qd9Var.M = dp6Var;
                                o58 o58Var = new o58(parentActivity, null);
                                qd9Var.K = o58Var;
                                o58Var.setTextOffset(an.M(10.0f));
                                o58Var.setItemCount(5);
                                o58 o58Var2 = new o58(parentActivity, null);
                                qd9Var.L = o58Var2;
                                o58Var2.setItemCount(5);
                                o58Var2.setTextOffset(-an.M(10.0f));
                                nd9 nd9Var = new nd9(qd9Var, parentActivity);
                                qd9Var.T = nd9Var;
                                nd9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                nd9Var.addView(frameLayout2, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(oo6.M0(2131748395, null));
                                jl4.w(textView22, fqd.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new p72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                nd9Var.addView(linearLayout, hyg.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qd9Var.O = textView3;
                                od9 od9Var = new od9(parentActivity);
                                qd9Var.N = od9Var;
                                linearLayout.addView(o58Var, hyg.l(0.5f, 0, q28.s4));
                                o58Var.setFormatter(new ld9(qd9Var, (byte) 0));
                                o58Var.setMinValue(0);
                                o58Var.setMaxValue(10);
                                o58Var.setWrapSelectorWheel(false);
                                o58Var.setTextOffset(an.M(20.0f));
                                ld9 ld9Var = new ld9(qd9Var, (byte) 1);
                                o58Var.setOnValueChangedListener(ld9Var);
                                o58Var2.setMinValue(0);
                                o58Var2.setMaxValue(10);
                                o58Var2.setWrapSelectorWheel(false);
                                o58Var2.setTextOffset(-an.M(20.0f));
                                linearLayout.addView(o58Var2, hyg.l(0.5f, 0, q28.s4));
                                o58Var2.setFormatter(new ld9(qd9Var, (byte) 2));
                                o58Var2.setOnValueChangedListener(ld9Var);
                                o58Var.setValue(0);
                                o58Var2.setValue(6);
                                nd9Var.addView(frameLayout3, hyg.t(-1, 48, 83, 16, 15, 16, 16));
                                od9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                od9Var.setGravity(17);
                                hrd.X(od9Var, fqd.Bi, null);
                                od9Var.setTextSize(1, 14.0f);
                                od9Var.setMaxLines(2);
                                od9Var.setTypeface(an.o());
                                od9Var.setBackgroundDrawable(xpd.f(fqd.xi, 4.0f));
                                frameLayout3.addView(od9Var, hyg.c(48.0f, -1));
                                od9Var.setOnClickListener(new o59(qd9Var, i04Var, (byte) 2));
                                textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                textView3.setGravity(17);
                                hrd.X(textView3, fqd.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, hyg.c(48.0f, -1));
                                md9Var.addView(nd9Var, hyg.e(-1, -2, 51));
                                vp6Var.R = qd9Var;
                                ((FrameLayout) vp6Var.fragmentView).addView(qd9Var, hyg.c(-1.0f, -1));
                                qd9 qd9Var2 = vp6Var.R;
                                qd9Var2.r = false;
                                AnimatorSet animatorSet = qd9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qd9Var2.s = null;
                                }
                                md9 md9Var2 = qd9Var2.w;
                                Point point = an.q;
                                md9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qd9Var2.r) {
                                    md9Var2.setVisibility(0);
                                    if (qd9Var2.x) {
                                        qd9Var2.setLayerType(2, null);
                                    }
                                    md9Var2.setTranslationY(md9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qd9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(md9Var2, (Property<md9, Float>) View.TRANSLATION_Y, 0.0f));
                                    qd9Var2.s.setDuration(400L);
                                    qd9Var2.s.setStartDelay(20L);
                                    qd9Var2.s.setInterpolator(qd9Var2.J);
                                    qd9Var2.s.addListener(new pd9(qd9Var2, b9));
                                    q28.e().k(101, 512);
                                    qd9Var2.s.start();
                                }
                                qd9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = vp6Var.Q0;
                        Activity parentActivity2 = vp6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vp6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vp6Var.getParentActivity());
                                int i5 = fqd.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vp6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, vp6Var.getResourceProvider());
                                SpannableStringBuilder X2 = an.X2(oo6.M0(2131746869, null));
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = X2;
                                alertDialog$Builder.g(oo6.M0(2131746865, null), new dp6(vp6Var, b7));
                                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                vp6Var.showDialog(dfVar);
                                break;
                            }
                        } else if (vp6Var.o0() || b11 == 3) {
                            if ((vp6Var.M0 != null && b11 != 3) || vp6Var.K0 != null) {
                                if (vp6Var.C0 != null && (lc5Var = vp6Var.I) != null) {
                                    lc5Var.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude()), vp6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vp6Var.C0 != null && vp6Var.I != null) {
                                ImageView imageView4 = vp6Var.a;
                                int i6 = fqd.ej;
                                hrd.s(imageView4, i6, vp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vp6Var.a.setTag(Integer.valueOf(i6));
                                vp6Var.T.L(null);
                                vp6Var.N0 = false;
                                vp6Var.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude())));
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
        hrd.s(this.c, fqd.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(oo6.M0(2131754842, null));
        this.a0.addView(this.c, hyg.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: zo6
            public final /* synthetic */ vp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lc5 lc5Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                vp6 vp6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        vp6Var.t0 = -1L;
                        vp6Var.N0 = true;
                        if (vp6Var.u0()) {
                            vp6Var.u0 = true;
                            vp6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vp6Var.getParentActivity() != null && vp6Var.C0 != null && vp6Var.o0() && vp6Var.I != null) {
                            ls5 ls5Var = vp6Var.s;
                            if (ls5Var != null) {
                                ls5Var.f(true);
                            }
                            wp7.g1().edit().putInt("proximityhint", 3).commit();
                            iq6 h = vp6Var.getLocationController().h(vp6Var.p0);
                            if (vp6Var.y) {
                                vp6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                vp6Var.c.setImageResource(R.drawable.msg_location_alert);
                                si4 si4Var = vp6Var.O;
                                if (si4Var != null) {
                                    si4Var.z();
                                    vp6Var.O = null;
                                }
                                vp6Var.y = true;
                                vp6Var.z0().k(0L, 25, 0, null, new ep6(vp6Var, b8), new fc6(vp6Var, h, (byte) 24));
                                break;
                            } else {
                                si4 si4Var2 = vp6Var.O;
                                byte b10 = 6;
                                if (si4Var2 == null) {
                                    vp6Var.p0(500);
                                } else {
                                    em2 em2Var = (em2) si4Var2.b;
                                    em2Var.getClass();
                                    try {
                                        twg twgVar = (twg) em2Var.a;
                                        Parcel Q = twgVar.Q(twgVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vp6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        j9f.j(e2);
                                        return;
                                    }
                                }
                                TLRPC.User b22 = cm3.D(vp6Var.p0) ? vp6Var.getMessagesController().b2(Long.valueOf(vp6Var.p0)) : null;
                                Activity parentActivity = vp6Var.getParentActivity();
                                dp6 dp6Var = new dp6(vp6Var, b10);
                                i04 i04Var = new i04(vp6Var, b22, (byte) 24);
                                ep6 ep6Var = new ep6(vp6Var, b7);
                                qd9 qd9Var = new qd9(parentActivity);
                                qd9Var.a = null;
                                qd9Var.d = -1;
                                qd9Var.e = false;
                                qd9Var.f = false;
                                qd9Var.h = null;
                                qd9Var.n = new Rect();
                                qd9Var.x = true;
                                qd9Var.J = c93.h;
                                qd9Var.setWillNotDraw(false);
                                qd9Var.U = ep6Var;
                                qd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                hrd.x(qd9Var, mutate, fqd.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                qd9Var.y = i42;
                                md9 md9Var = new md9(qd9Var.getContext());
                                qd9Var.w = md9Var;
                                md9Var.setBackgroundDrawable(mutate);
                                md9Var.setPadding(i42, (an.M(8.0f) + rect.top) - 1, i42, 0);
                                md9Var.setVisibility(4);
                                qd9Var.addView(md9Var, 0, hyg.e(-1, -2, 80));
                                oo6.l();
                                qd9Var.S = oo6.g0.booleanValue();
                                qd9Var.Q = b22;
                                qd9Var.M = dp6Var;
                                o58 o58Var = new o58(parentActivity, null);
                                qd9Var.K = o58Var;
                                o58Var.setTextOffset(an.M(10.0f));
                                o58Var.setItemCount(5);
                                o58 o58Var2 = new o58(parentActivity, null);
                                qd9Var.L = o58Var2;
                                o58Var2.setItemCount(5);
                                o58Var2.setTextOffset(-an.M(10.0f));
                                nd9 nd9Var = new nd9(qd9Var, parentActivity);
                                qd9Var.T = nd9Var;
                                nd9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                nd9Var.addView(frameLayout2, hyg.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(oo6.M0(2131748395, null));
                                jl4.w(textView22, fqd.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, hyg.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new p72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                nd9Var.addView(linearLayout, hyg.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                qd9Var.O = textView3;
                                od9 od9Var = new od9(parentActivity);
                                qd9Var.N = od9Var;
                                linearLayout.addView(o58Var, hyg.l(0.5f, 0, q28.s4));
                                o58Var.setFormatter(new ld9(qd9Var, (byte) 0));
                                o58Var.setMinValue(0);
                                o58Var.setMaxValue(10);
                                o58Var.setWrapSelectorWheel(false);
                                o58Var.setTextOffset(an.M(20.0f));
                                ld9 ld9Var = new ld9(qd9Var, (byte) 1);
                                o58Var.setOnValueChangedListener(ld9Var);
                                o58Var2.setMinValue(0);
                                o58Var2.setMaxValue(10);
                                o58Var2.setWrapSelectorWheel(false);
                                o58Var2.setTextOffset(-an.M(20.0f));
                                linearLayout.addView(o58Var2, hyg.l(0.5f, 0, q28.s4));
                                o58Var2.setFormatter(new ld9(qd9Var, (byte) 2));
                                o58Var2.setOnValueChangedListener(ld9Var);
                                o58Var.setValue(0);
                                o58Var2.setValue(6);
                                nd9Var.addView(frameLayout3, hyg.t(-1, 48, 83, 16, 15, 16, 16));
                                od9Var.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                od9Var.setGravity(17);
                                hrd.X(od9Var, fqd.Bi, null);
                                od9Var.setTextSize(1, 14.0f);
                                od9Var.setMaxLines(2);
                                od9Var.setTypeface(an.o());
                                od9Var.setBackgroundDrawable(xpd.f(fqd.xi, 4.0f));
                                frameLayout3.addView(od9Var, hyg.c(48.0f, -1));
                                od9Var.setOnClickListener(new o59(qd9Var, i04Var, (byte) 2));
                                textView3.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                                textView3.setGravity(17);
                                hrd.X(textView3, fqd.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, hyg.c(48.0f, -1));
                                md9Var.addView(nd9Var, hyg.e(-1, -2, 51));
                                vp6Var.R = qd9Var;
                                ((FrameLayout) vp6Var.fragmentView).addView(qd9Var, hyg.c(-1.0f, -1));
                                qd9 qd9Var2 = vp6Var.R;
                                qd9Var2.r = false;
                                AnimatorSet animatorSet = qd9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    qd9Var2.s = null;
                                }
                                md9 md9Var2 = qd9Var2.w;
                                Point point = an.q;
                                md9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (qd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!qd9Var2.r) {
                                    md9Var2.setVisibility(0);
                                    if (qd9Var2.x) {
                                        qd9Var2.setLayerType(2, null);
                                    }
                                    md9Var2.setTranslationY(md9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    qd9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(md9Var2, (Property<md9, Float>) View.TRANSLATION_Y, 0.0f));
                                    qd9Var2.s.setDuration(400L);
                                    qd9Var2.s.setStartDelay(20L);
                                    qd9Var2.s.setInterpolator(qd9Var2.J);
                                    qd9Var2.s.addListener(new pd9(qd9Var2, b9));
                                    q28.e().k(101, 512);
                                    qd9Var2.s.start();
                                }
                                qd9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vp6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = vp6Var.Q0;
                        Activity parentActivity2 = vp6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vp6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vp6Var.getParentActivity());
                                int i5 = fqd.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vp6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, vp6Var.getResourceProvider());
                                SpannableStringBuilder X2 = an.X2(oo6.M0(2131746869, null));
                                df dfVar = alertDialog$Builder.a;
                                dfVar.X = X2;
                                alertDialog$Builder.g(oo6.M0(2131746865, null), new dp6(vp6Var, b7));
                                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                vp6Var.showDialog(dfVar);
                                break;
                            }
                        } else if (vp6Var.o0() || b11 == 3) {
                            if ((vp6Var.M0 != null && b11 != 3) || vp6Var.K0 != null) {
                                if (vp6Var.C0 != null && (lc5Var = vp6Var.I) != null) {
                                    lc5Var.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude()), vp6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vp6Var.C0 != null && vp6Var.I != null) {
                                ImageView imageView42 = vp6Var.a;
                                int i6 = fqd.ej;
                                hrd.s(imageView42, i6, vp6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vp6Var.a.setTag(Integer.valueOf(i6));
                                vp6Var.T.L(null);
                                vp6Var.N0 = false;
                                vp6Var.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new aw5(vp6Var.C0.getLatitude(), vp6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat O0 = cm3.y(this.p0) ? getMessagesController().O0(Long.valueOf(-this.p0)) : null;
        hh7 hh7Var4 = this.M0;
        if (hh7Var4 != null && hh7Var4.O3()) {
            hh7 hh7Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = hh7Var5.k;
            if (message2.date + hh7.r1(message2).period > currentTime && (!xg2.T(O0) || O0.megagroup)) {
                iq6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (cm3.D(this.p0) && this.M0.d1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                ls5 ls5Var = new ls5(context, 1);
                this.s = ls5Var;
                ls5Var.setLayerType(i, null);
                ls5 ls5Var2 = this.s;
                ls5Var2.d = 4000L;
                ls5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, an.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, hyg.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, an.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                tp6Var.addView(this.e, hyg.c(-1.0f, -1));
                this.e.setOnTouchListener(new p72((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                hrd.s(this.f, fqd.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, hyg.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = fqd.R5;
                hrd.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(an.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(oo6.M0(2131747748, null));
                TextView l = dd9.l(this.e, this.h, hyg.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = l;
                hrd.X(l, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
                this.e.addView(this.n, hyg.t(-2, -2, 17, 0, 6, 0, 0));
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
                lp6 lp6Var2 = new lp6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = lp6Var2;
                cwVar.setAdapter(lp6Var2);
                cw cwVar2 = this.U;
                vh6 vh6Var = new vh6(1, false);
                this.Y = vh6Var;
                cwVar2.setLayoutManager(vh6Var);
                if (this.W0 == null) {
                    this.V0 = new kh5(context, this.resourceProvider);
                    op6 op6Var = new op6(this, context, new l0b(this), this, new np6(this), getResourceProvider());
                    this.U0 = op6Var;
                    hrd.h(i3, getResourceProvider(), op6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, hyg.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    kh3 kh3Var = new kh3();
                    kh3Var.m = false;
                    kh3Var.C = false;
                    kh3Var.o(c93.h);
                    kh3Var.n(350L);
                    this.U.setItemAnimator(kh3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                tp6Var.addView(this.U, hyg.e(i2, i2, 51));
                hh7Var = this.M0;
                if (hh7Var != null && (message = hh7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    lp6 lp6Var3 = this.T;
                    lp6Var3.L = this.M0.k.media.address;
                    lp6Var3.Q();
                }
                this.U.setOnScrollListener(new ip6(this, b2));
                ((kh3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new i04(this, context, (byte) 22));
                this.U.setOnItemClickListener(new dn9(this) { // from class: cp6
                    public final /* synthetic */ vp6 b;

                    {
                        this.b = this;
                    }

                    @Override // dn9
                    public final void e(int i6, View view) {
                        hh7 hh7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        vp6 vp6Var = this.b;
                        switch (b6) {
                            case 0:
                                vp6Var.t0 = -1L;
                                byte b7 = vp6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (hh7Var6 = vp6Var.M0) != null && (!hh7Var6.O3() || b7 == 6)) {
                                            lc5 lc5Var = vp6Var.I;
                                            if (lc5Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
                                                lc5Var.b(((jgg) j).newCameraUpdateLatLngZoom(new aw5(geoPoint.lat, geoPoint._long), vp6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (vp6Var.P0 != null && vp6Var.D0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = an.c0(vp6Var.D0.getLatitude());
                                                tL_messageMediaGeo.geo._long = an.c0(vp6Var.D0.getLongitude());
                                                vp6Var.P0.b(tL_messageMediaGeo, vp6Var.Q0, true, 0, 0L);
                                                vp6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !vp6Var.getLocationController().i(vp6Var.p0) || vp6Var.T.d(i6) != 7) {
                                            if (b7 != 2 || !vp6Var.getLocationController().i(vp6Var.p0) || vp6Var.T.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = vp6Var.T.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof qp6) {
                                                            qp6 qp6Var = (qp6) I;
                                                            vp6Var.t0 = qp6Var.a;
                                                            if (vp6Var.u0) {
                                                                vp6Var.u0 = false;
                                                                vp6Var.Z0();
                                                            }
                                                            vp6Var.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qp6Var.e.a(), vp6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        vp6Var.P0.b((TLRPC.TL_messageMediaVenue) I, vp6Var.Q0, true, 0, 0L);
                                                        vp6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!vp6Var.getLocationController().i(vp6Var.p0)) {
                                                    vp6Var.K0(false);
                                                    break;
                                                } else {
                                                    vp6Var.getLocationController().k(vp6Var.p0);
                                                    vp6Var.T.f();
                                                    vp6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                vp6Var.K0(vp6Var.getLocationController().h(vp6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            vp6Var.getLocationController().k(vp6Var.p0);
                                            vp6Var.T.f();
                                            vp6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        lc5 lc5Var2 = vp6Var.I;
                                        if (lc5Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = vp6Var.K0.geo_point;
                                            lc5Var2.b(((jgg) j2).newCameraUpdateLatLngZoom(new aw5(geoPoint2.lat, geoPoint2._long), vp6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vp6Var.T.I(i6)) != null) {
                                    if (vp6Var.p0 != 0) {
                                        df[] dfVarArr = {new df(3, null, vp6Var.getParentActivity())};
                                        cxc cxcVar = new cxc();
                                        cxcVar.address = tL_messageMediaVenue.address;
                                        cxcVar.channel = vp6Var.getMessagesController().j1(-vp6Var.p0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        cxcVar.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        dfVarArr[0].setOnCancelListener(new xv0(vp6Var, vp6Var.getConnectionsManager().sendRequest(cxcVar, new oi5(vp6Var, dfVarArr, tL_messageMediaVenue, b9)), b8));
                                        vp6Var.showDialog(dfVarArr[0]);
                                        break;
                                    } else {
                                        vp6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        vp6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                vp6Var.B0(i6);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                tp6Var.addView(this.S, tp6Var.indexOfChild(this.U), hyg.e(i2, i2, 51));
                xv5 onCreateMapView = ((jgg) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((qfa) ((iq2) onCreateMapView).b).setAlpha(0.0f);
                xv5 xv5Var = this.K;
                iq2 iq2Var = (iq2) xv5Var;
                iq2Var.c = new dp6(this, b);
                iq2Var.d = new dp6(this, b2);
                iq2Var.e = new ep6(this, (byte) 7);
                new Thread(new fp6(this, xv5Var, b2)).start();
                hh7Var2 = this.M0;
                if (hh7Var2 != null) {
                    if (this.K0 == null) {
                        if (O0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, hyg.e(62, 76, 49));
                            vg0 vg0Var = new vg0(context);
                            vg0Var.setRoundRadius(an.M(26.0f));
                            vg0Var.g(O0, new je0(O0));
                            frameLayout2.addView(vg0Var, hyg.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView l2 = jl4.l(context, R.drawable.map_pin2);
                            this.S.addView(l2, hyg.e(28, 48, 49));
                            this.X = l2;
                        }
                        pn9 pn9Var = new pn9(context, null);
                        this.V = pn9Var;
                        byte b6 = 8;
                        pn9Var.setVisibility(8);
                        this.V.setLayoutManager(new vh6(1, false));
                        w72 w72Var2 = new w72(this, context, getResourceProvider(), b5 == 8);
                        this.W = w72Var2;
                        w72Var2.n = new dp6(this, b6);
                        tp6Var.addView(this.V, hyg.e(i2, i2, 51));
                        this.V.setOnScrollListener(new ip6(this, b));
                        this.V.setOnItemClickListener(new dn9(this) { // from class: cp6
                            public final /* synthetic */ vp6 b;

                            {
                                this.b = this;
                            }

                            @Override // dn9
                            public final void e(int i6, View view) {
                                hh7 hh7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                vp6 vp6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        vp6Var.t0 = -1L;
                                        byte b7 = vp6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (hh7Var6 = vp6Var.M0) != null && (!hh7Var6.O3() || b7 == 6)) {
                                                    lc5 lc5Var = vp6Var.I;
                                                    if (lc5Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
                                                        lc5Var.b(((jgg) j).newCameraUpdateLatLngZoom(new aw5(geoPoint.lat, geoPoint._long), vp6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (vp6Var.P0 != null && vp6Var.D0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = an.c0(vp6Var.D0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = an.c0(vp6Var.D0.getLongitude());
                                                        vp6Var.P0.b(tL_messageMediaGeo, vp6Var.Q0, true, 0, 0L);
                                                        vp6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !vp6Var.getLocationController().i(vp6Var.p0) || vp6Var.T.d(i6) != 7) {
                                                    if (b7 != 2 || !vp6Var.getLocationController().i(vp6Var.p0) || vp6Var.T.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = vp6Var.T.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof qp6) {
                                                                    qp6 qp6Var = (qp6) I;
                                                                    vp6Var.t0 = qp6Var.a;
                                                                    if (vp6Var.u0) {
                                                                        vp6Var.u0 = false;
                                                                        vp6Var.Z0();
                                                                    }
                                                                    vp6Var.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qp6Var.e.a(), vp6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                vp6Var.P0.b((TLRPC.TL_messageMediaVenue) I, vp6Var.Q0, true, 0, 0L);
                                                                vp6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!vp6Var.getLocationController().i(vp6Var.p0)) {
                                                            vp6Var.K0(false);
                                                            break;
                                                        } else {
                                                            vp6Var.getLocationController().k(vp6Var.p0);
                                                            vp6Var.T.f();
                                                            vp6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        vp6Var.K0(vp6Var.getLocationController().h(vp6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    vp6Var.getLocationController().k(vp6Var.p0);
                                                    vp6Var.T.f();
                                                    vp6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                lc5 lc5Var2 = vp6Var.I;
                                                if (lc5Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = vp6Var.K0.geo_point;
                                                    lc5Var2.b(((jgg) j2).newCameraUpdateLatLngZoom(new aw5(geoPoint2.lat, geoPoint2._long), vp6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vp6Var.T.I(i6)) != null) {
                                            if (vp6Var.p0 != 0) {
                                                df[] dfVarArr = {new df(3, null, vp6Var.getParentActivity())};
                                                cxc cxcVar = new cxc();
                                                cxcVar.address = tL_messageMediaVenue.address;
                                                cxcVar.channel = vp6Var.getMessagesController().j1(-vp6Var.p0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                cxcVar.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                dfVarArr[0].setOnCancelListener(new xv0(vp6Var, vp6Var.getConnectionsManager().sendRequest(cxcVar, new oi5(vp6Var, dfVarArr, tL_messageMediaVenue, b9)), b8));
                                                vp6Var.showDialog(dfVarArr[0]);
                                                break;
                                            } else {
                                                vp6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                vp6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        vp6Var.B0(i6);
                                        break;
                                }
                            }
                        });
                        hh7 hh7Var6 = this.M0;
                        if (hh7Var6 != null && b5 == 6) {
                            lp6 lp6Var4 = this.T;
                            lp6Var4.R = hh7Var6;
                            lp6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(an.M(10.0f));
                            undoViewArr[i6].setTranslationZ(an.M(5.0f));
                            FrameLayout.LayoutParams d = hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = an.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i6], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = fqd.dj;
                            hrd.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        wi0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        tp6Var.addView(this.navigationBarFadeView, hyg.e(i2, 0, 80));
                        baseSimpleGlass.k(tp6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new sd0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        pn9 pn9Var2 = this.V;
                        if (pn9Var2 != null) {
                            this.glassEngine.b(pn9Var2);
                        }
                        if (baseSimpleGlass.h != null && pwa.f()) {
                            this.h0 = new ox6(new ep6(this, (byte) 2));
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
        ls5 ls5Var3 = new ls5(context, 1);
        this.s = ls5Var3;
        ls5Var3.setLayerType(i, null);
        ls5 ls5Var22 = this.s;
        ls5Var22.d = 4000L;
        ls5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, an.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, hyg.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, an.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        tp6Var.addView(this.e, hyg.c(-1.0f, -1));
        this.e.setOnTouchListener(new p72((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        hrd.s(this.f, fqd.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, hyg.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = fqd.R5;
        hrd.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(an.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(oo6.M0(2131747748, null));
        TextView l3 = dd9.l(this.e, this.h, hyg.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = l3;
        hrd.X(l3, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(an.M(40.0f), 0, an.M(40.0f), 0);
        this.e.addView(this.n, hyg.t(-2, -2, 17, 0, 6, 0, 0));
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
        lp6 lp6Var22 = new lp6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = lp6Var22;
        cwVar3.setAdapter(lp6Var22);
        cw cwVar22 = this.U;
        vh6 vh6Var2 = new vh6(1, false);
        this.Y = vh6Var2;
        cwVar22.setLayoutManager(vh6Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        tp6Var.addView(this.U, hyg.e(i2, i2, 51));
        hh7Var = this.M0;
        if (hh7Var != null) {
            lp6 lp6Var32 = this.T;
            lp6Var32.L = this.M0.k.media.address;
            lp6Var32.Q();
        }
        this.U.setOnScrollListener(new ip6(this, b2));
        ((kh3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new i04(this, context, (byte) 22));
        this.U.setOnItemClickListener(new dn9(this) { // from class: cp6
            public final /* synthetic */ vp6 b;

            {
                this.b = this;
            }

            @Override // dn9
            public final void e(int i62, View view2) {
                hh7 hh7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                vp6 vp6Var = this.b;
                switch (b62) {
                    case 0:
                        vp6Var.t0 = -1L;
                        byte b7 = vp6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (hh7Var62 = vp6Var.M0) != null && (!hh7Var62.O3() || b7 == 6)) {
                                    lc5 lc5Var = vp6Var.I;
                                    if (lc5Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = vp6Var.M0.k.media.geo;
                                        lc5Var.b(((jgg) j).newCameraUpdateLatLngZoom(new aw5(geoPoint.lat, geoPoint._long), vp6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (vp6Var.P0 != null && vp6Var.D0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = an.c0(vp6Var.D0.getLatitude());
                                        tL_messageMediaGeo.geo._long = an.c0(vp6Var.D0.getLongitude());
                                        vp6Var.P0.b(tL_messageMediaGeo, vp6Var.Q0, true, 0, 0L);
                                        vp6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !vp6Var.getLocationController().i(vp6Var.p0) || vp6Var.T.d(i62) != 7) {
                                    if (b7 != 2 || !vp6Var.getLocationController().i(vp6Var.p0) || vp6Var.T.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = vp6Var.T.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof qp6) {
                                                    qp6 qp6Var = (qp6) I;
                                                    vp6Var.t0 = qp6Var.a;
                                                    if (vp6Var.u0) {
                                                        vp6Var.u0 = false;
                                                        vp6Var.Z0();
                                                    }
                                                    vp6Var.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qp6Var.e.a(), vp6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                vp6Var.P0.b((TLRPC.TL_messageMediaVenue) I, vp6Var.Q0, true, 0, 0L);
                                                vp6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!vp6Var.getLocationController().i(vp6Var.p0)) {
                                            vp6Var.K0(false);
                                            break;
                                        } else {
                                            vp6Var.getLocationController().k(vp6Var.p0);
                                            vp6Var.T.f();
                                            vp6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        vp6Var.K0(vp6Var.getLocationController().h(vp6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    vp6Var.getLocationController().k(vp6Var.p0);
                                    vp6Var.T.f();
                                    vp6Var.finishFragment();
                                    break;
                                }
                            } else {
                                lc5 lc5Var2 = vp6Var.I;
                                if (lc5Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = vp6Var.K0.geo_point;
                                    lc5Var2.b(((jgg) j2).newCameraUpdateLatLngZoom(new aw5(geoPoint2.lat, geoPoint2._long), vp6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vp6Var.T.I(i62)) != null) {
                            if (vp6Var.p0 != 0) {
                                df[] dfVarArr = {new df(3, null, vp6Var.getParentActivity())};
                                cxc cxcVar = new cxc();
                                cxcVar.address = tL_messageMediaVenue.address;
                                cxcVar.channel = vp6Var.getMessagesController().j1(-vp6Var.p0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                cxcVar.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                dfVarArr[0].setOnCancelListener(new xv0(vp6Var, vp6Var.getConnectionsManager().sendRequest(cxcVar, new oi5(vp6Var, dfVarArr, tL_messageMediaVenue, b9)), b8));
                                vp6Var.showDialog(dfVarArr[0]);
                                break;
                            } else {
                                vp6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                vp6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        vp6Var.B0(i62);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        tp6Var.addView(this.S, tp6Var.indexOfChild(this.U), hyg.e(i2, i2, 51));
        xv5 onCreateMapView2 = ((jgg) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((qfa) ((iq2) onCreateMapView2).b).setAlpha(0.0f);
        xv5 xv5Var2 = this.K;
        iq2 iq2Var2 = (iq2) xv5Var2;
        iq2Var2.c = new dp6(this, b);
        iq2Var2.d = new dp6(this, b2);
        iq2Var2.e = new ep6(this, (byte) 7);
        new Thread(new fp6(this, xv5Var2, b2)).start();
        hh7Var2 = this.M0;
        if (hh7Var2 != null) {
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lp6 lp6Var;
        lp6 lp6Var2;
        if (i == q28.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == q28.E4) {
            this.n0 = false;
            lp6 lp6Var3 = this.T;
            if (lp6Var3 != null) {
                lp6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == q28.F4) {
            this.n0 = true;
            lp6 lp6Var4 = this.T;
            if (lp6Var4 != null) {
                lp6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == q28.M4) {
            lp6 lp6Var5 = this.T;
            if (lp6Var5 != null) {
                lp6Var5.f();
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
                hh7 hh7Var = (hh7) arrayList.get(i3);
                boolean O3 = hh7Var.O3();
                TLRPC.Message message = hh7Var.k;
                if (O3) {
                    k0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && cm3.D(hh7.E0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    si4 si4Var = this.O;
                    if (si4Var != null) {
                        si4Var.z();
                        this.O = null;
                    }
                }
            }
            if (!z || (lp6Var2 = this.T) == null) {
                return;
            }
            lp6Var2.N(this.r0);
            return;
        }
        if (i == q28.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                hh7 hh7Var2 = (hh7) arrayList2.get(i4);
                if (hh7Var2.O3()) {
                    TLRPC.Message message2 = hh7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    qp6 qp6Var = (qp6) this.s0.f(peer != null ? hh7.F1(peer) : hh7.E0(message2));
                    if (qp6Var != null) {
                        iq6 h = getLocationController().h(longValue);
                        if (h == null || h.b != hh7Var2.i1()) {
                            TLRPC.Message message3 = hh7Var2.k;
                            qp6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            aw5 aw5Var = new aw5(geoPoint.lat, geoPoint._long);
                            qp6Var.e.b(aw5Var);
                            if (this.t0 == qp6Var.a) {
                                this.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qp6Var.e.a()));
                            }
                            kc5 kc5Var = qp6Var.f;
                            if (kc5Var != null) {
                                kc5Var.a();
                                qp6Var.f.b(aw5Var);
                                int i5 = hh7Var2.k.media.heading;
                                if (i5 != 0) {
                                    qp6Var.f.c(i5);
                                    if (!qp6Var.g) {
                                        qp6Var.f.a.a(pzf.b(R.drawable.map_pin_cone2));
                                        qp6Var.g = true;
                                    }
                                } else if (qp6Var.g) {
                                    qp6Var.f.c(0.0f);
                                    qp6Var.f.a.a(pzf.b(R.drawable.map_pin_circle));
                                    qp6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (lp6Var = this.T) != null) {
                lp6Var.f();
                qd9 qd9Var = this.R;
                if (qd9Var != null) {
                    qd9Var.c(true);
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
            arrayList.add(new jrd(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.oj));
            i++;
        }
        arrayList.add(new jrd(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b5));
        v3b v3bVar = this.r;
        arrayList.add(new jrd(v3bVar != null ? v3bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.d5));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.bj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.cj));
        arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.hj));
        arrayList.add(new jrd(this.U, 393216, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Wi));
        arrayList.add(new jrd(this.U, 393216, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Zi));
        arrayList.add(new jrd(this.U, 393248, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Vi));
        arrayList.add(new jrd(this.U, 393248, new Class[]{gma.class}, new String[]{"imageView"}, (Drawable[]) null, (ird) null, fqd.Yi));
        arrayList.add(new jrd(this.U, 196608, new Class[]{kq6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (ird) null, fqd.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fr2.h(getThemedColor(fqd.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final qp6 k0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long F1 = hh7.F1(message.from_id);
        dv6 dv6Var = this.s0;
        qp6 qp6Var = (qp6) dv6Var.f(F1);
        if (qp6Var == null) {
            qp6Var = new qp6();
            qp6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                qp6Var.c = getMessagesController().b2(Long.valueOf(qp6Var.b.from_id.user_id));
                qp6Var.a = qp6Var.b.from_id.user_id;
            } else {
                long E0 = hh7.E0(message);
                if (cm3.D(E0)) {
                    qp6Var.c = getMessagesController().b2(Long.valueOf(E0));
                } else {
                    qp6Var.d = getMessagesController().O0(Long.valueOf(-E0));
                }
                qp6Var.a = E0;
            }
            P0(qp6Var);
            try {
                gk3 gk3Var = (gk3) ((jgg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                iy6 iy6Var = (iy6) gk3Var.b;
                iy6 iy6Var2 = (iy6) gk3Var.b;
                iy6Var.a = new LatLng(d, d2);
                Bitmap q0 = q0(qp6Var);
                if (q0 != null) {
                    iy6Var2.d = pzf.a(q0);
                    iy6Var2.e = 0.5f;
                    iy6Var2.f = 0.8010882f;
                    qp6Var.e = this.I.a(gk3Var);
                    if (!nee.D(qp6Var.c)) {
                        gk3 gk3Var2 = (gk3) ((jgg) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((iy6) gk3Var2.b).a = new LatLng(d, d2);
                        iy6 iy6Var3 = (iy6) gk3Var2.b;
                        iy6Var3.r = true;
                        iy6Var3.e = 0.5f;
                        iy6Var3.f = 0.5f;
                        kc5 a = this.I.a(gk3Var2);
                        qp6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            qp6Var.f.a.a(pzf.b(R.drawable.map_pin_cone2));
                            qp6Var.g = true;
                        } else {
                            a.c(0.0f);
                            qp6Var.f.a.a(pzf.b(R.drawable.map_pin_circle));
                            qp6Var.g = false;
                        }
                    }
                    this.r0.add(qp6Var);
                    dv6Var.k(qp6Var.a, qp6Var);
                    iq6 h = getLocationController().h(this.p0);
                    if (qp6Var.a == getUserConfig().e() && h != null && qp6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        hy6 hy6Var = qp6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        hy6Var.getClass();
                        try {
                            vrh vrhVar = (vrh) hy6Var.a;
                            Parcel R = vrhVar.R();
                            brf.b(R, latLng);
                            vrhVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new ju2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        } else {
            qp6Var.b = message;
            hy6 hy6Var2 = qp6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            hy6Var2.getClass();
            try {
                vrh vrhVar2 = (vrh) hy6Var2.a;
                Parcel R2 = vrhVar2.R();
                brf.b(R2, latLng2);
                vrhVar2.V(R2, 3);
                if (this.t0 == qp6Var.a) {
                    this.I.b(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qp6Var.e.a()));
                }
            } catch (RemoteException e3) {
                j9f.j(e3);
                return null;
            }
        }
        qd9 qd9Var = this.R;
        if (qd9Var != null) {
            qd9Var.c(true);
        }
        Z0();
        return qp6Var;
    }

    public final void l0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        r26 r26Var = this.mSystemInsets;
        int i = r26Var.b;
        int i2 = r26Var.d;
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
        pn9 pn9Var = this.V;
        if (pn9Var != null) {
            pn9Var.setClipToPadding(false);
            wi0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            v0(false);
        }
    }

    public final void m0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = fqd.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        pn9 pn9Var = this.V;
        if (pn9Var != null && pn9Var.getVisibility() == 0) {
            pn9 pn9Var2 = this.V;
            rn0.a(pn9Var2, canvas, rectF, pn9Var2, viewGroup);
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
            xv5 xv5Var = this.K;
            qfa qfaVar = xv5Var != null ? (qfa) ((iq2) xv5Var).b : null;
            if (qfaVar != null && qfaVar.getParent() == this.S && qfaVar.getVisibility() == 0 && qfaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && tne.c(this.g0, this.S, rectF2)) {
                    if (qfaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (qfaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(qfaVar.getX(), qfaVar.getY(), qfaVar.getX() + qfaVar.getWidth(), qfaVar.getY() + qfaVar.getHeight());
                    this.h0.a(canvas, rectF2, qfaVar.getAlpha());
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
                paint.setAlpha(q28.i3);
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
            int i = an.B(getThemedColor(fqd.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((jgg) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    si4 si4Var = this.O;
                    if (si4Var != null) {
                        si4Var.C(-1);
                        this.O.A(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                si4 si4Var2 = this.O;
                if (si4Var2 != null) {
                    si4Var2.C(-16777216);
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
                    int i = fqd.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = oo6.M0(2131749189, null);
                    alertDialog$Builder.j(oo6.M0(2131751729, null), new dp6(this, (byte) 5));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                lk4.g(e, true);
                return true;
            }
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        qd9 qd9Var = this.R;
        if (qd9Var == null) {
            xv5 xv5Var = this.K;
            if (xv5Var == null || ((GLSurfaceView) ((iq2) xv5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            qd9Var.a();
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
        getNotificationCenter().b(this, q28.s);
        q28.e().b(this, q28.E4);
        q28.e().b(this, q28.F4);
        q28.e().b(this, q28.M4);
        hh7 hh7Var = this.M0;
        if (hh7Var != null && hh7Var.O3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, q28.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ox6 ox6Var = this.h0;
        if (ox6Var != null) {
            ox6Var.i = true;
            ox6Var.g = false;
            ox6Var.f();
            ox6Var.d = null;
            ox6Var.e = null;
            ox6Var.f = null;
        }
        q28.e().n(this, q28.E4);
        q28.e().n(this, q28.F4);
        q28.e().n(this, q28.M4);
        getNotificationCenter().n(this, q28.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, q28.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((s63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            xv5 xv5Var = this.K;
            if (xv5Var != null) {
                ((iq2) xv5Var).v();
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        lp6 lp6Var = this.T;
        if (lp6Var != null) {
            lp6Var.F();
        }
        w72 w72Var = this.W;
        if (w72Var != null) {
            w72Var.F();
        }
        ep6 ep6Var = this.T0;
        if (ep6Var != null) {
            an.r(ep6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qp6 qp6Var = (qp6) arrayList.get(i);
            ImageReceiver imageReceiver = qp6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                qp6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        sg8 sg8Var;
        super.onLowMemory();
        xv5 xv5Var = this.K;
        if (xv5Var == null || !this.A0 || (sg8Var = (sg8) ((hv2) ((qfa) ((iq2) xv5Var).b).b).a) == null) {
            return;
        }
        try {
            p6h p6hVar = (p6h) sg8Var.c;
            p6hVar.V(p6hVar.R(), 6);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        xv5 xv5Var = this.K;
        if (xv5Var != null && this.A0) {
            try {
                ((iq2) xv5Var).y();
            } catch (Exception e) {
                lk4.g(e, true);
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
                ((s63) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                lk4.g(e2, true);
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
        xv5 xv5Var = this.K;
        if (xv5Var != null && this.A0) {
            try {
                ((iq2) xv5Var).z();
            } catch (Throwable th) {
                lk4.g(th, true);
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
        ep6 ep6Var = this.T0;
        if (ep6Var != null) {
            an.r(ep6Var);
            an.i3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            v3b v3bVar = this.r;
            if (v3bVar == null || v3bVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(fqd.d5));
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((qfa) ((iq2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((qfa) ((iq2) this.K).b).getParent()).removeView((qfa) ((iq2) this.K).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.S;
        if (b6Var != null) {
            b6Var.addView((qfa) ((iq2) this.K).b, 0, hyg.e(-1, x0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((qfa) ((iq2) this.K).b, 0, hyg.e(-1, -1, 51));
        }
    }

    public final void p0(int i) {
        n6h twgVar;
        if (this.I == null) {
            return;
        }
        boolean z = false;
        List<ew5> asList = Arrays.asList(new dw5(), new cw5());
        tv5 onCreateCircleOptions = ((jgg) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        gm2 gm2Var = (gm2) ((al3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        gm2Var.getClass();
        gm2Var.a = latLng;
        double d = i;
        gm2 gm2Var2 = (gm2) ((al3) onCreateCircleOptions).b;
        gm2Var2.b = d;
        if (A0()) {
            gm2Var2.d = -1771658281;
            gm2Var2.e = 476488663;
        } else {
            gm2Var2.d = -1774024971;
            gm2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (ew5 ew5Var : asList) {
            if (ew5Var instanceof dw5) {
                arrayList.add(new ua3(20.0f, (byte) 1));
            } else if (ew5Var instanceof cw5) {
                arrayList.add(new ua3(20.0f, (byte) 0));
            }
        }
        gm2Var2.r = arrayList;
        gm2Var2.c = 2.0f;
        lc5 lc5Var = this.I;
        ts4 ts4Var = lc5Var.a;
        ts4Var.getClass();
        try {
            hgg hggVar = (hgg) ts4Var.b;
            Parcel R = hggVar.R();
            brf.b(R, gm2Var2);
            Parcel Q = hggVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = d2h.b;
            byte b = 6;
            if (readStrongBinder == null) {
                twgVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                twgVar = queryLocalInterface instanceof n6h ? (n6h) queryLocalInterface : new twg(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            em2 em2Var = new em2(twgVar);
            si4 si4Var = new si4(lc5Var, em2Var, z, b);
            lc5Var.c.put(em2Var, si4Var);
            this.O = si4Var;
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final Bitmap q0(qp6 qp6Var) {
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
                je0 je0Var = new je0((bqd) null);
                TLRPC.User user = qp6Var.c;
                if (user != null) {
                    je0Var.q(user);
                } else {
                    TLRPC.Chat chat = qp6Var.d;
                    if (chat != null) {
                        je0Var.p(chat);
                    }
                }
                canvas.translate(an.M(6.0f), an.M(6.0f));
                je0Var.setBounds(0, 0, an.M(50.0f), an.M(50.0f));
                je0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = qp6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : qp6Var.h.m();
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
                lk4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean r0() {
        return this instanceof xw1;
    }

    public final void s0(ArrayList arrayList) {
        vv5 onCreateLatLngBoundsBuilder = this.q0 ? ((jgg) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((yo4) onCreateLatLngBoundsBuilder).G(new aw5(geoPoint.lat, geoPoint._long));
                }
                k0(message);
                if (this.c.getVisibility() != 8 && hh7.F1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new io4((Object) this, (byte) 23)).start();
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
                    yo4 yo4Var = (yo4) onCreateLatLngBoundsBuilder;
                    aw5 a = yo4Var.y().a();
                    aw5 H0 = H0(a, 100.0d, 100.0d);
                    yo4Var.G(H0(a, -100.0d, -100.0d));
                    yo4Var.G(H0);
                    ic5 y = yo4Var.y();
                    if (arrayList.size() > 1) {
                        try {
                            sv5 newCameraUpdateLatLngBounds = ((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(y, an.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            lk4.g(e, true);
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
                qp6 qp6Var = (qp6) arrayList2.get(i2);
                kc5 kc5Var = qp6Var.e;
                if (kc5Var != null && (message = qp6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(kc5Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new aw5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    vv5 onCreateLatLngBoundsBuilder = ((jgg) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        aw5 aw5Var = (aw5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((yo4) onCreateLatLngBoundsBuilder).G(aw5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = aw5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = aw5Var.b;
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
                                lk4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            lk4.g(e, z2);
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
                        yo4 yo4Var = (yo4) onCreateLatLngBoundsBuilder;
                        yo4Var.G(new aw5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        yo4Var.G(new aw5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((jgg) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((yo4) onCreateLatLngBoundsBuilder).y(), an.M(60.0f)));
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
                    this.R0 = cz6.z(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = cz6.z(73.0f, measuredHeight, i);
                } else {
                    this.R0 = cz6.z(66.0f, measuredHeight, i);
                }
                op6 op6Var = this.U0;
                if (op6Var != null && op6Var.X(8) > 0) {
                    this.R0 -= an.M(200.0f);
                }
                this.f0 = an.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = an.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((qfa) ((iq2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = x0();
                    lc5 lc5Var = this.I;
                    if (lc5Var != null) {
                        lc5Var.n(an.M(70.0f), 0, an.M(70.0f), w0());
                    }
                    ((qfa) ((iq2) this.K).b).setLayoutParams(layoutParams2);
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
                this.U.post(new cz1(this, i2, b2));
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
        ArrayList arrayList = (ArrayList) getLocationController().c.f(hh7.E0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            s0(arrayList);
        }
        if (cm3.y(this.p0)) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.p0));
            if (xg2.T(O0) && !O0.megagroup) {
                return false;
            }
        }
        i6d i6dVar = new i6d();
        long E0 = hh7.E0(this.M0.k);
        i6dVar.peer = getMessagesController().n1(E0);
        i6dVar.limit = 100;
        getConnectionsManager().sendRequest(i6dVar, new oz2(this, E0, (byte) 1));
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
