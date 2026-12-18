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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class vo6 extends e implements r18 {
    public boolean A0;
    public boolean B0;
    public Location C0;
    public Location D0;
    public int E0;
    public gt2 F0;
    public ib5 G0;
    public boolean H;
    public boolean H0;
    public jb5 I;
    public uu5 I0;
    public wu5 J;
    public do6 J0;
    public bv5 K;
    public TLRPC.TL_channelLocation K0;
    public wu5 L;
    public TLRPC.TL_channelLocation L0;
    public boolean M;
    public ug7 M0;
    public float N;
    public boolean N0;
    public bb4 O;
    public boolean O0;
    public double P;
    public ro6 P0;
    public boolean Q;
    public final byte Q0;
    public bd9 R;
    public int R0;
    public b6 S;
    public po6 S0;
    public lo6 T;
    public eo6 T0;
    public ev U;
    public oo6 U0;
    public bn9 V;
    public og5 V0;
    public h72 W;
    public TL_stories.MediaArea W0;
    public View X;
    public boolean X0;
    public ug6 Y;
    public boolean Y0;
    public g3b Z;
    public Boolean Z0;
    public ImageView a;
    public FrameLayout a0;
    public TextView b;
    public FrameLayout b0;
    public ImageView c;
    public hn0 c0;
    public g3b d;
    public final RectF d0;
    public LinearLayout e;
    public int e0;
    public ImageView f;
    public int f0;
    public TextureView g0;
    public TextView h;
    public rw6 h0;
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
    public g3b r;
    public final ArrayList r0;
    public pr5 s;
    public final cu6 s0;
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
    public vo6(int i) {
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
        this.s0 = new cu6();
        this.t0 = -1L;
        this.w0 = true;
        this.R0 = (cm.q.x - a.getCurrentActionBarHeight()) - cm.M(66.0f);
        this.Y0 = true;
        this.Q0 = i;
        cm.b0();
    }

    public static ev5 H0(ev5 ev5Var, double d, double d2) {
        double d3 = ev5Var.a;
        return new ev5(d3 + Math.toDegrees(d / 6366198.0d), ev5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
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

    public final boolean A0() {
        return (getResourceProvider() == null && j6c.I.o()) || cm.B(getThemedColor(j6c.X5)) < 0.721f;
    }

    public final /* synthetic */ void B0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.W.H(i);
        if (H == null || H.icon == null || this.I == null) {
            return;
        }
        this.N0 = true;
        this.simpleActionBar.w(true);
        boolean equals = "pin".equals(H.icon);
        jb5 jb5Var = this.I;
        if (equals) {
            e = jb5Var.e();
            f = 4.0f;
        } else {
            e = jb5Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        jb5 jb5Var2 = this.I;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        jb5Var2.b(((ewe) j).newCameraUpdateLatLngZoom(new ev5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.D0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.D0.setLongitude(H.geo._long);
        }
        this.T.L(this.D0);
    }

    public final /* synthetic */ void C0() {
        eo6 eo6Var;
        getLocationController().j(this.p0);
        if (this.isPaused || (eo6Var = this.T0) == null) {
            return;
        }
        cm.g3(eo6Var, 5000L);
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
        ip6 h = getLocationController().h(this.p0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = jp6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = cm.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = cm.c0(location.getLongitude());
            tL_messages_editMessage.media.geo_point.accuracy_radius = (int) location.getAccuracy();
            TLRPC.InputMedia inputMedia = tL_messages_editMessage.media;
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
            inputMedia.heading = jp6.e(location);
            TLRPC.InputMedia inputMedia2 = tL_messages_editMessage.media;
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
            ug7 ug7Var = h.h;
            if (ug7Var != null && (message = ug7Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().v1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            v18.e().k(v18.I4, new Object[0]);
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
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.H || (i = (e1 = ep7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (gl3.D(this.p0)) {
            this.s.v(on6.a0("ProximityTooltioUser", null, 2131746218, muc.k(getMessagesController().X1(Long.valueOf(this.p0)), true)));
        } else {
            this.s.v(on6.M0(2131746219, null));
        }
        this.s.x();
    }

    public final boolean I0() {
        GLSurfaceView gLSurfaceView;
        bv5 bv5Var = this.K;
        if (bv5Var == null || (gLSurfaceView = (GLSurfaceView) ((pp2) bv5Var).f) == null || this.M) {
            return false;
        }
        gLSurfaceView.queueEvent(new xb6(this, gLSurfaceView, (byte) 21));
        return true;
    }

    public final void J0(qo6 qo6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (qo6Var == null || (message = qo6Var.b) == null) {
            ug7 ug7Var = this.M0;
            if (ug7Var != null) {
                TLRPC.GeoPoint geoPoint = ug7Var.k.media.geo;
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
        boolean z = g31.a;
        org.telegram.messenger.a.q();
        if (this.C0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.C0.getLatitude()), Double.valueOf(this.C0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final void K0(final boolean z) {
        if (this.P0 == null || q0() || getParentActivity() == null || this.C0 == null || !n0()) {
            return;
        }
        final TLRPC.User X1 = gl3.D(this.p0) ? getMessagesController().X1(Long.valueOf(this.p0)) : null;
        showDialog(ek.B(getParentActivity(), z, X1, new lr7() { // from class: go6
            @Override // lr7
            public final void a(int i) {
                boolean z2 = z;
                vo6.this.E0(i, X1, z2);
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
            gfa gfaVar = (gfa) ((pp2) this.K).b;
            TextureView textureView2 = (TextureView) s0(gfaVar, TextureView.class);
            this.g0 = textureView2;
            rw6 rw6Var = this.h0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) s0(gfaVar, SurfaceView.class) : null;
            if (rw6Var.d != surfaceView2) {
                rw6Var.d = surfaceView2;
                rw6Var.c();
            }
            TextureView textureView3 = this.g0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof so6)) {
                    this.g0.setSurfaceTextureListener(new so6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof so6) {
            return;
        }
        this.g0.setSurfaceTextureListener(new so6(this, surfaceTextureListener2));
    }

    public final void M0(Location location) {
        if (location == null) {
            return;
        }
        this.C0 = new Location(location);
        qo6 qo6Var = (qo6) this.s0.f(getUserConfig().e());
        ip6 h = getLocationController().h(this.p0);
        if (qo6Var != null && h != null && qo6Var.b.id == h.b) {
            ev5 ev5Var = new ev5(location.getLatitude(), location.getLongitude());
            qo6Var.e.b(ev5Var);
            ib5 ib5Var = qo6Var.f;
            if (ib5Var != null) {
                ib5Var.b(ev5Var);
            }
            if (this.t0 == qo6Var.a) {
                this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qo6Var.e.a()));
            }
        }
        if (this.M0 == null && this.K0 == null && this.I != null) {
            ev5 ev5Var2 = new ev5(location.getLatitude(), location.getLongitude());
            lo6 lo6Var = this.T;
            if (lo6Var != null) {
                lo6Var.M(this.C0);
            }
            if (!this.N0) {
                this.D0 = new Location(location);
                if (this.O0) {
                    this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(ev5Var2));
                } else {
                    this.O0 = true;
                    this.I.h(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(ev5Var2, this.I.e() - 4.0f));
                }
            }
        } else {
            this.T.M(this.C0);
        }
        bd9 bd9Var = this.R;
        if (bd9Var != null) {
            bd9Var.c(true);
        }
        bb4 bb4Var = this.O;
        if (bb4Var != null) {
            double latitude = this.C0.getLatitude();
            double longitude = this.C0.getLongitude();
            kl2 kl2Var = (kl2) bb4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            kl2Var.getClass();
            try {
                pcf pcfVar = (pcf) kl2Var.a;
                Parcel R = pcfVar.R();
                u6e.b(R, latLng);
                pcfVar.V(R, 3);
            } catch (RemoteException e) {
                hpd.i(e);
                return;
            }
        }
        gt2 gt2Var = this.F0;
        if (gt2Var != null) {
            gt2Var.a(this.C0);
        }
        Y0(true);
        Z0();
    }

    public final void N0(View view) {
        hn0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(pfe.l(getResourceProvider()));
        c.s(cm.M(23.0f));
        c.r(cm.M(6.0f));
        view.setBackground(c);
        nkf.a(view);
    }

    public final void O0(ug7 ug7Var) {
        this.M0 = ug7Var;
        this.p0 = ug7.B0(ug7Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0(qo6 qo6Var) {
        if (qo6Var.h == null) {
            TLRPC.User user = qo6Var.c;
            TLRPC.Chat chat = qo6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            ld0 ld0Var = new ld0((f6c) null);
            if (user != null) {
                ld0Var.q(user);
            } else {
                ld0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.k1 = new p34(this, qo6Var, (byte) 22);
            imageReceiver.H();
            if (user == null) {
                user = chat;
            }
            imageReceiver.T(user, ld0Var, null);
            qo6Var.h = imageReceiver;
        }
    }

    public final void Q0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = cm.c0(this.C0.getLatitude());
        tL_messageMediaGeoLive.geo._long = cm.c0(this.C0.getLongitude());
        tL_messageMediaGeoLive.heading = jp6.e(this.C0);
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
        bd9 bd9Var = this.R;
        if (bd9Var != null) {
            bd9Var.a();
        }
        y0().k(0L, 24, Integer.valueOf(i2), user, null, null);
    }

    public final void R0(boolean z, boolean z2) {
        Boolean bool = this.Z0;
        if (bool == null || bool.booleanValue() != z) {
            this.Z0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(i83.h).setDuration(420L).withEndAction(new ytc((byte) 24, this, z)).start();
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
        gt2 gt2Var = this.F0;
        if (gt2Var == null) {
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
                gt2Var = new gt2(new do6(this, (byte) 3));
                this.F0 = gt2Var;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        gt2Var.a(this.C0);
        gt2 gt2Var2 = this.F0;
        if (gt2Var2.f) {
            return;
        }
        try {
            if (gt2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                gt2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                gt2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    gt2Var2.d = gt2Var2.b.getDefaultSensor(1);
                    gt2Var2.e = gt2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = gt2Var2.c;
            if (sensor != null) {
                gt2Var2.b.registerListener(gt2Var2, sensor, 1);
            } else {
                Sensor sensor2 = gt2Var2.d;
                if (sensor2 == null || gt2Var2.e == null) {
                    return;
                }
                gt2Var2.b.registerListener(gt2Var2, sensor2, 1);
                gt2Var2.b.registerListener(gt2Var2, gt2Var2.e, 1);
            }
            gt2Var2.f = true;
            gt2Var2.L = 0L;
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final void T0() {
        if (!this.B0 || this.n0) {
            return;
        }
        if (this.J0 == null) {
            uu5 onCreateLocationRequest = ((re3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.I0 = onCreateLocationRequest;
            ((fb5) onCreateLocationRequest).c();
            ((fb5) this.I0).b();
            ((fb5) this.I0).a();
            this.J0 = new do6(this, (byte) 2);
        }
        try {
            ((re3) org.telegram.messenger.a.i()).requestLocationUpdates(this.I0, this.J0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void U0() {
        gt2 gt2Var = this.F0;
        if (gt2Var == null || !gt2Var.f) {
            return;
        }
        gt2Var.f = false;
        gt2Var.x = false;
        try {
            gt2Var.b.unregisterListener(gt2Var);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void V0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        co9 N = this.U.N(0);
        if (N != null) {
            i = (int) N.a.getY();
            i2 = Math.min(i, 0) + this.R0;
            this.e0 = (this.R0 + i) - this.k0;
        } else {
            i = -this.S.getMeasuredHeight();
            this.e0 = -cm.M(41.0f);
            i2 = 0;
        }
        this.U.invalidate();
        if (((FrameLayout.LayoutParams) this.S.getLayoutParams()) != null) {
            bv5 bv5Var = this.K;
            if (i2 <= 0) {
                if (((gfa) ((pp2) bv5Var).b).getVisibility() == 0) {
                    ((gfa) ((pp2) this.K).b).setVisibility(4);
                    this.S.setVisibility(4);
                }
            } else if (((gfa) ((pp2) bv5Var).b).getVisibility() == 4) {
                ((gfa) ((pp2) this.K).b).setVisibility(0);
                this.S.setVisibility(0);
            }
            this.S.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((gfa) ((pp2) this.K).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.a0;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ny6.y(53.0f, i2 - this.k0, cm.M(46.0f) + zh0.h(this.mSystemInsets.b)) - cm.M(7.0f)) / cm.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - cm.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.k0 / 2);
                this.E0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((gfa) ((pp2) this.K).b).getLayoutParams()) == null || layoutParams.height == w0()) {
                return;
            }
            layoutParams.height = w0();
            jb5 jb5Var = this.I;
            if (jb5Var != null) {
                jb5Var.n(cm.M(70.0f), 0, cm.M(70.0f), v0());
            }
            ((gfa) ((pp2) this.K).b).setLayoutParams(layoutParams);
        }
    }

    public final void W0() {
        if (!this.x0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.z0;
        bn9 bn9Var = this.V;
        if (!z) {
            bn9Var.setEmptyView(this.e);
            return;
        }
        bn9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.V.setVisibility(8);
    }

    public final void X0() {
        bv5 bv5Var;
        b6 b6Var;
        rw6 rw6Var = this.h0;
        if (rw6Var == null || (bv5Var = this.K) == null) {
            return;
        }
        gfa gfaVar = (gfa) ((pp2) bv5Var).b;
        boolean z = this.g0 == null && this.B0 && !isFinishing() && (b6Var = this.S) != null && b6Var.getVisibility() == 0 && gfaVar.getParent() != null && gfaVar.getVisibility() == 0;
        if (rw6Var.g != z) {
            rw6Var.g = z;
            if (z) {
                rw6Var.c();
            } else {
                rw6Var.f();
            }
        }
    }

    public final void Y0(boolean z) {
        Location location;
        if (this.I == null || (location = this.C0) == null) {
            return;
        }
        gt2 gt2Var = this.F0;
        boolean z2 = gt2Var != null && gt2Var.K;
        try {
            ib5 ib5Var = this.G0;
            int i = R.drawable.map_pin_circle;
            if (ib5Var == null) {
                kn4 kn4Var = (kn4) ((ewe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((tx6) kn4Var.a).a = new LatLng(this.C0.getLatitude(), this.C0.getLongitude());
                tx6 tx6Var = (tx6) kn4Var.a;
                tx6Var.r = true;
                tx6Var.e = 0.5f;
                tx6Var.f = 0.5f;
                tx6Var.d = zee.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.G0 = this.I.a(kn4Var);
                this.H0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.C0.getLongitude();
                sx6 sx6Var = ib5Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                sx6Var.getClass();
                try {
                    r7g r7gVar = (r7g) sx6Var.a;
                    Parcel R = r7gVar.R();
                    u6e.b(R, latLng);
                    r7gVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new pt2(e);
                }
            }
            ib5 ib5Var2 = this.G0;
            if (ib5Var2 != null) {
                if (z2 != this.H0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    ib5Var2.a.a(zee.b(i));
                    this.H0 = z2;
                }
                this.G0.c(z2 ? this.F0.J : 0.0f);
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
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
            t0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.Message message = ((qo6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.h5));
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.Bi));
        hashSet.add(Integer.valueOf(j6c.Xi));
        hashSet.add(Integer.valueOf(j6c.aj));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.pj));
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
    
        if (r0.H3() != false) goto L128;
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
        ug7 ug7Var;
        ug7 ug7Var2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b = 0;
        this.y0 = false;
        this.x0 = false;
        this.z0 = false;
        lo6 lo6Var = this.T;
        if (lo6Var != null) {
            lo6Var.F();
        }
        h72 h72Var = this.W;
        if (h72Var != null) {
            h72Var.F();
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
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new jo6(this));
        f3b C = this.simpleActionBar.C();
        g3b a = C.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b3 = 2;
        a.e(2, R.drawable.msg_map, on6.M0(2131748372, null));
        final byte b4 = 3;
        this.d.e(3, R.drawable.msg_satellite, on6.M0(2131745552, null));
        this.d.e(4, R.drawable.msg_hybrid, on6.M0(2131748960, null));
        this.d.setContentDescription(on6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.K0;
        byte b5 = this.Q0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(on6.M0(2131752179, null));
        } else {
            ug7 ug7Var3 = this.M0;
            if (ug7Var3 == null) {
                this.simpleActionBar.setTitle(on6.M0(2131745054, null));
                if (b5 != 4) {
                    g3b a2 = C.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.H0 = new i30(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(on6.M0(2131745440, null));
                    this.r.setContentDescription(on6.M0(2131745440, null));
                }
            } else if (ug7Var3.H3()) {
                this.simpleActionBar.setTitle(on6.M0(2131753951, null));
                g3b a3 = C.a(0, R.drawable.ic_ab_other);
                this.Z = a3;
                a3.e(6, R.drawable.filled_directions, on6.M0(2131750400, null));
            } else {
                if (b5 != 3) {
                    String str = this.M0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(on6.M0(2131752179, null));
                    } else {
                        this.simpleActionBar.setTitle(on6.M0(2131745002, null));
                    }
                }
                if (b5 != 3) {
                    g3b a4 = C.a(0, R.drawable.ic_ab_other);
                    this.Z = a4;
                    a4.e(1, R.drawable.msg_openin, on6.M0(2131747402, null));
                    if (!getLocationController().i(this.p0) && this.Y0) {
                        this.Z.e(5, R.drawable.msg_location, on6.M0(2131745210, null));
                    }
                    this.Z.setContentDescription(on6.M0(2131754834, null));
                }
            }
        }
        FrameLayout to6Var = new to6(this, context);
        this.fragmentView = to6Var;
        int i3 = j6c.b5;
        m7c.h(i3, getResourceProvider(), to6Var);
        this.k0 = cm.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.S = b6Var;
        b6Var.setBackgroundDrawable(new dd1(A0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.a0 = frameLayout;
        this.S.addView(frameLayout, zdf.e(-1, -2, 51));
        this.b0 = new FrameLayout(context);
        FrameLayout.LayoutParams e = zdf.e(-1, -2, 83);
        e.bottomMargin = cm.M(1.0f) + cm.M(29.0f) + this.k0;
        this.S.addView(this.b0, e);
        if (this.M0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            N0(textView);
            m7c.X(textView, j6c.ej, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(cm.o());
            textView.setGravity(17);
            textView.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
            this.simpleActionBar.addView(textView, zdf.e(-2, 58, 1));
            textView.setText(on6.M0(2131747401, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
                public final /* synthetic */ vo6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    jb5 jb5Var;
                    byte b6 = b3;
                    byte b7 = 4;
                    byte b8 = 3;
                    vo6 vo6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            vo6Var.t0 = -1L;
                            vo6Var.N0 = true;
                            if (vo6Var.t0()) {
                                vo6Var.u0 = true;
                                vo6Var.R0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (vo6Var.getParentActivity() != null && vo6Var.C0 != null && vo6Var.n0() && vo6Var.I != null) {
                                pr5 pr5Var = vo6Var.s;
                                if (pr5Var != null) {
                                    pr5Var.f(true);
                                }
                                ep7.e1().edit().putInt("proximityhint", 3).commit();
                                ip6 h = vo6Var.getLocationController().h(vo6Var.p0);
                                if (vo6Var.y) {
                                    vo6Var.x[0].d(1, true);
                                }
                                if (h != null && h.f > 0) {
                                    vo6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    bb4 bb4Var = vo6Var.O;
                                    if (bb4Var != null) {
                                        bb4Var.A();
                                        vo6Var.O = null;
                                    }
                                    vo6Var.y = true;
                                    vo6Var.y0().k(0L, 25, 0, null, new eo6(vo6Var, b8), new xb6(vo6Var, h, (byte) 22));
                                    break;
                                } else {
                                    bb4 bb4Var2 = vo6Var.O;
                                    byte b10 = 6;
                                    if (bb4Var2 == null) {
                                        vo6Var.o0(500);
                                    } else {
                                        kl2 kl2Var = (kl2) bb4Var2.b;
                                        kl2Var.getClass();
                                        try {
                                            pcf pcfVar = (pcf) kl2Var.a;
                                            Parcel Q = pcfVar.Q(pcfVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            vo6Var.P = readDouble;
                                        } catch (RemoteException e2) {
                                            hpd.i(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = gl3.D(vo6Var.p0) ? vo6Var.getMessagesController().X1(Long.valueOf(vo6Var.p0)) : null;
                                    Activity parentActivity = vo6Var.getParentActivity();
                                    do6 do6Var = new do6(vo6Var, b10);
                                    p34 p34Var = new p34(vo6Var, X1, (byte) 23);
                                    eo6 eo6Var = new eo6(vo6Var, b7);
                                    bd9 bd9Var = new bd9(parentActivity);
                                    bd9Var.a = null;
                                    bd9Var.d = -1;
                                    bd9Var.e = false;
                                    bd9Var.f = false;
                                    bd9Var.h = null;
                                    bd9Var.n = new Rect();
                                    bd9Var.x = true;
                                    bd9Var.J = i83.h;
                                    bd9Var.setWillNotDraw(false);
                                    bd9Var.U = eo6Var;
                                    bd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    m7c.x(bd9Var, mutate, j6c.b5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i4 = rect.left;
                                    bd9Var.y = i4;
                                    xc9 xc9Var = new xc9(bd9Var.getContext());
                                    bd9Var.w = xc9Var;
                                    xc9Var.setBackgroundDrawable(mutate);
                                    xc9Var.setPadding(i4, (cm.M(8.0f) + rect.top) - 1, i4, 0);
                                    xc9Var.setVisibility(4);
                                    bd9Var.addView(xc9Var, 0, zdf.e(-1, -2, 80));
                                    on6.l();
                                    bd9Var.S = on6.g0.booleanValue();
                                    bd9Var.Q = X1;
                                    bd9Var.M = do6Var;
                                    s48 s48Var = new s48(parentActivity, null);
                                    bd9Var.K = s48Var;
                                    s48Var.setTextOffset(cm.M(10.0f));
                                    s48Var.setItemCount(5);
                                    s48 s48Var2 = new s48(parentActivity, null);
                                    bd9Var.L = s48Var2;
                                    s48Var2.setItemCount(5);
                                    s48Var2.setTextOffset(-cm.M(10.0f));
                                    yc9 yc9Var = new yc9(bd9Var, parentActivity);
                                    bd9Var.T = yc9Var;
                                    yc9Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    yc9Var.addView(frameLayout2, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(on6.M0(2131748438, null));
                                    nk4.w(textView2, j6c.d5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new a72((byte) 18));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    yc9Var.addView(linearLayout, zdf.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    bd9Var.O = textView3;
                                    zc9 zc9Var = new zc9(parentActivity);
                                    bd9Var.N = zc9Var;
                                    linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
                                    s48Var.setFormatter(new wc9(bd9Var, (byte) 0));
                                    s48Var.setMinValue(0);
                                    s48Var.setMaxValue(10);
                                    s48Var.setWrapSelectorWheel(false);
                                    s48Var.setTextOffset(cm.M(20.0f));
                                    wc9 wc9Var = new wc9(bd9Var, (byte) 1);
                                    s48Var.setOnValueChangedListener(wc9Var);
                                    s48Var2.setMinValue(0);
                                    s48Var2.setMaxValue(10);
                                    s48Var2.setWrapSelectorWheel(false);
                                    s48Var2.setTextOffset(-cm.M(20.0f));
                                    linearLayout.addView(s48Var2, zdf.l(0.5f, 0, v18.s4));
                                    s48Var2.setFormatter(new wc9(bd9Var, (byte) 2));
                                    s48Var2.setOnValueChangedListener(wc9Var);
                                    s48Var.setValue(0);
                                    s48Var2.setValue(6);
                                    yc9Var.addView(frameLayout3, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                                    zc9Var.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                    zc9Var.setGravity(17);
                                    m7c.X(zc9Var, j6c.Bi, null);
                                    zc9Var.setTextSize(1, 14.0f);
                                    zc9Var.setMaxLines(2);
                                    zc9Var.setTypeface(cm.o());
                                    zc9Var.setBackgroundDrawable(b6c.f(j6c.xi, 4.0f));
                                    frameLayout3.addView(zc9Var, zdf.c(48.0f, -1));
                                    zc9Var.setOnClickListener(new g59(bd9Var, p34Var, (byte) 2));
                                    textView3.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    m7c.X(textView3, j6c.k5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, zdf.c(48.0f, -1));
                                    xc9Var.addView(yc9Var, zdf.e(-1, -2, 51));
                                    vo6Var.R = bd9Var;
                                    ((FrameLayout) vo6Var.fragmentView).addView(bd9Var, zdf.c(-1.0f, -1));
                                    bd9 bd9Var2 = vo6Var.R;
                                    bd9Var2.r = false;
                                    AnimatorSet animatorSet = bd9Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        bd9Var2.s = null;
                                    }
                                    xc9 xc9Var2 = bd9Var2.w;
                                    Point point = cm.q;
                                    xc9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (bd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!bd9Var2.r) {
                                        xc9Var2.setVisibility(0);
                                        if (bd9Var2.x) {
                                            bd9Var2.setLayerType(2, null);
                                        }
                                        xc9Var2.setTranslationY(xc9Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        bd9Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xc9Var2, (Property<xc9, Float>) View.TRANSLATION_Y, 0.0f));
                                        bd9Var2.s.setDuration(400L);
                                        bd9Var2.s.setStartDelay(20L);
                                        bd9Var2.s.setInterpolator(bd9Var2.J);
                                        bd9Var2.s.addListener(new ad9(bd9Var2, b9));
                                        v18.e().k(101, 512);
                                        bd9Var2.s.start();
                                    }
                                    bd9Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                vo6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                pj4.g(e3, true);
                                return;
                            }
                        default:
                            byte b11 = vo6Var.Q0;
                            Activity parentActivity2 = vo6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (vo6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vo6Var.getParentActivity());
                                    int i5 = j6c.F5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, vo6Var.getThemedColor(i5), null);
                                    alertDialog$Builder.m(i5, vo6Var.getResourceProvider());
                                    SpannableStringBuilder V2 = cm.V2(on6.M0(2131746910, null));
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.X = V2;
                                    alertDialog$Builder.g(on6.M0(2131746906, null), new do6(vo6Var, b7));
                                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                    vo6Var.showDialog(eeVar);
                                    break;
                                }
                            } else if (vo6Var.n0() || b11 == 3) {
                                if ((vo6Var.M0 != null && b11 != 3) || vo6Var.K0 != null) {
                                    if (vo6Var.C0 != null && (jb5Var = vo6Var.I) != null) {
                                        jb5Var.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude()), vo6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (vo6Var.C0 != null && vo6Var.I != null) {
                                    ImageView imageView = vo6Var.a;
                                    int i6 = j6c.ej;
                                    m7c.s(imageView, i6, vo6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    vo6Var.a.setTag(Integer.valueOf(i6));
                                    vo6Var.T.L(null);
                                    vo6Var.N0 = false;
                                    vo6Var.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        t3b titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            hn0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(pfe.l(getResourceProvider()));
            c.s(cm.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (cm.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(cm.M(18.0f), max, cm.M(18.0f), max);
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
        int i4 = j6c.ej;
        f6c resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView3, i4, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i4));
        this.a.setContentDescription(on6.M0(2131754826, null));
        this.b0.addView(this.a, zdf.e(58, 58, 85));
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
            public final /* synthetic */ vo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jb5 jb5Var;
                byte b6 = b4;
                byte b7 = 4;
                byte b8 = 3;
                vo6 vo6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        vo6Var.t0 = -1L;
                        vo6Var.N0 = true;
                        if (vo6Var.t0()) {
                            vo6Var.u0 = true;
                            vo6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vo6Var.getParentActivity() != null && vo6Var.C0 != null && vo6Var.n0() && vo6Var.I != null) {
                            pr5 pr5Var = vo6Var.s;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            ep7.e1().edit().putInt("proximityhint", 3).commit();
                            ip6 h = vo6Var.getLocationController().h(vo6Var.p0);
                            if (vo6Var.y) {
                                vo6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                vo6Var.c.setImageResource(R.drawable.msg_location_alert);
                                bb4 bb4Var = vo6Var.O;
                                if (bb4Var != null) {
                                    bb4Var.A();
                                    vo6Var.O = null;
                                }
                                vo6Var.y = true;
                                vo6Var.y0().k(0L, 25, 0, null, new eo6(vo6Var, b8), new xb6(vo6Var, h, (byte) 22));
                                break;
                            } else {
                                bb4 bb4Var2 = vo6Var.O;
                                byte b10 = 6;
                                if (bb4Var2 == null) {
                                    vo6Var.o0(500);
                                } else {
                                    kl2 kl2Var = (kl2) bb4Var2.b;
                                    kl2Var.getClass();
                                    try {
                                        pcf pcfVar = (pcf) kl2Var.a;
                                        Parcel Q = pcfVar.Q(pcfVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vo6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        hpd.i(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = gl3.D(vo6Var.p0) ? vo6Var.getMessagesController().X1(Long.valueOf(vo6Var.p0)) : null;
                                Activity parentActivity = vo6Var.getParentActivity();
                                do6 do6Var = new do6(vo6Var, b10);
                                p34 p34Var = new p34(vo6Var, X1, (byte) 23);
                                eo6 eo6Var = new eo6(vo6Var, b7);
                                bd9 bd9Var = new bd9(parentActivity);
                                bd9Var.a = null;
                                bd9Var.d = -1;
                                bd9Var.e = false;
                                bd9Var.f = false;
                                bd9Var.h = null;
                                bd9Var.n = new Rect();
                                bd9Var.x = true;
                                bd9Var.J = i83.h;
                                bd9Var.setWillNotDraw(false);
                                bd9Var.U = eo6Var;
                                bd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                m7c.x(bd9Var, mutate, j6c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                bd9Var.y = i42;
                                xc9 xc9Var = new xc9(bd9Var.getContext());
                                bd9Var.w = xc9Var;
                                xc9Var.setBackgroundDrawable(mutate);
                                xc9Var.setPadding(i42, (cm.M(8.0f) + rect.top) - 1, i42, 0);
                                xc9Var.setVisibility(4);
                                bd9Var.addView(xc9Var, 0, zdf.e(-1, -2, 80));
                                on6.l();
                                bd9Var.S = on6.g0.booleanValue();
                                bd9Var.Q = X1;
                                bd9Var.M = do6Var;
                                s48 s48Var = new s48(parentActivity, null);
                                bd9Var.K = s48Var;
                                s48Var.setTextOffset(cm.M(10.0f));
                                s48Var.setItemCount(5);
                                s48 s48Var2 = new s48(parentActivity, null);
                                bd9Var.L = s48Var2;
                                s48Var2.setItemCount(5);
                                s48Var2.setTextOffset(-cm.M(10.0f));
                                yc9 yc9Var = new yc9(bd9Var, parentActivity);
                                bd9Var.T = yc9Var;
                                yc9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                yc9Var.addView(frameLayout2, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(on6.M0(2131748438, null));
                                nk4.w(textView2, j6c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new a72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                yc9Var.addView(linearLayout, zdf.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                bd9Var.O = textView3;
                                zc9 zc9Var = new zc9(parentActivity);
                                bd9Var.N = zc9Var;
                                linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
                                s48Var.setFormatter(new wc9(bd9Var, (byte) 0));
                                s48Var.setMinValue(0);
                                s48Var.setMaxValue(10);
                                s48Var.setWrapSelectorWheel(false);
                                s48Var.setTextOffset(cm.M(20.0f));
                                wc9 wc9Var = new wc9(bd9Var, (byte) 1);
                                s48Var.setOnValueChangedListener(wc9Var);
                                s48Var2.setMinValue(0);
                                s48Var2.setMaxValue(10);
                                s48Var2.setWrapSelectorWheel(false);
                                s48Var2.setTextOffset(-cm.M(20.0f));
                                linearLayout.addView(s48Var2, zdf.l(0.5f, 0, v18.s4));
                                s48Var2.setFormatter(new wc9(bd9Var, (byte) 2));
                                s48Var2.setOnValueChangedListener(wc9Var);
                                s48Var.setValue(0);
                                s48Var2.setValue(6);
                                yc9Var.addView(frameLayout3, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                                zc9Var.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                zc9Var.setGravity(17);
                                m7c.X(zc9Var, j6c.Bi, null);
                                zc9Var.setTextSize(1, 14.0f);
                                zc9Var.setMaxLines(2);
                                zc9Var.setTypeface(cm.o());
                                zc9Var.setBackgroundDrawable(b6c.f(j6c.xi, 4.0f));
                                frameLayout3.addView(zc9Var, zdf.c(48.0f, -1));
                                zc9Var.setOnClickListener(new g59(bd9Var, p34Var, (byte) 2));
                                textView3.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                textView3.setGravity(17);
                                m7c.X(textView3, j6c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, zdf.c(48.0f, -1));
                                xc9Var.addView(yc9Var, zdf.e(-1, -2, 51));
                                vo6Var.R = bd9Var;
                                ((FrameLayout) vo6Var.fragmentView).addView(bd9Var, zdf.c(-1.0f, -1));
                                bd9 bd9Var2 = vo6Var.R;
                                bd9Var2.r = false;
                                AnimatorSet animatorSet = bd9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    bd9Var2.s = null;
                                }
                                xc9 xc9Var2 = bd9Var2.w;
                                Point point = cm.q;
                                xc9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (bd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!bd9Var2.r) {
                                    xc9Var2.setVisibility(0);
                                    if (bd9Var2.x) {
                                        bd9Var2.setLayerType(2, null);
                                    }
                                    xc9Var2.setTranslationY(xc9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    bd9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(xc9Var2, (Property<xc9, Float>) View.TRANSLATION_Y, 0.0f));
                                    bd9Var2.s.setDuration(400L);
                                    bd9Var2.s.setStartDelay(20L);
                                    bd9Var2.s.setInterpolator(bd9Var2.J);
                                    bd9Var2.s.addListener(new ad9(bd9Var2, b9));
                                    v18.e().k(101, 512);
                                    bd9Var2.s.start();
                                }
                                bd9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vo6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = vo6Var.Q0;
                        Activity parentActivity2 = vo6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vo6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vo6Var.getParentActivity());
                                int i5 = j6c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vo6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, vo6Var.getResourceProvider());
                                SpannableStringBuilder V2 = cm.V2(on6.M0(2131746910, null));
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.X = V2;
                                alertDialog$Builder.g(on6.M0(2131746906, null), new do6(vo6Var, b7));
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                vo6Var.showDialog(eeVar);
                                break;
                            }
                        } else if (vo6Var.n0() || b11 == 3) {
                            if ((vo6Var.M0 != null && b11 != 3) || vo6Var.K0 != null) {
                                if (vo6Var.C0 != null && (jb5Var = vo6Var.I) != null) {
                                    jb5Var.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude()), vo6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vo6Var.C0 != null && vo6Var.I != null) {
                                ImageView imageView4 = vo6Var.a;
                                int i6 = j6c.ej;
                                m7c.s(imageView4, i6, vo6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vo6Var.a.setTag(Integer.valueOf(i6));
                                vo6Var.T.L(null);
                                vo6Var.N0 = false;
                                vo6Var.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude())));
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
        m7c.X(this.b, j6c.xi, this.resourceProvider);
        this.b.setTypeface(cm.o());
        this.b.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
        this.b.setText(on6.M0(2131748426, null));
        this.b0.addView(this.b, zdf.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
            public final /* synthetic */ vo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jb5 jb5Var;
                byte b6 = b;
                byte b7 = 4;
                byte b8 = 3;
                vo6 vo6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        vo6Var.t0 = -1L;
                        vo6Var.N0 = true;
                        if (vo6Var.t0()) {
                            vo6Var.u0 = true;
                            vo6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vo6Var.getParentActivity() != null && vo6Var.C0 != null && vo6Var.n0() && vo6Var.I != null) {
                            pr5 pr5Var = vo6Var.s;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            ep7.e1().edit().putInt("proximityhint", 3).commit();
                            ip6 h = vo6Var.getLocationController().h(vo6Var.p0);
                            if (vo6Var.y) {
                                vo6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                vo6Var.c.setImageResource(R.drawable.msg_location_alert);
                                bb4 bb4Var = vo6Var.O;
                                if (bb4Var != null) {
                                    bb4Var.A();
                                    vo6Var.O = null;
                                }
                                vo6Var.y = true;
                                vo6Var.y0().k(0L, 25, 0, null, new eo6(vo6Var, b8), new xb6(vo6Var, h, (byte) 22));
                                break;
                            } else {
                                bb4 bb4Var2 = vo6Var.O;
                                byte b10 = 6;
                                if (bb4Var2 == null) {
                                    vo6Var.o0(500);
                                } else {
                                    kl2 kl2Var = (kl2) bb4Var2.b;
                                    kl2Var.getClass();
                                    try {
                                        pcf pcfVar = (pcf) kl2Var.a;
                                        Parcel Q = pcfVar.Q(pcfVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vo6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        hpd.i(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = gl3.D(vo6Var.p0) ? vo6Var.getMessagesController().X1(Long.valueOf(vo6Var.p0)) : null;
                                Activity parentActivity = vo6Var.getParentActivity();
                                do6 do6Var = new do6(vo6Var, b10);
                                p34 p34Var = new p34(vo6Var, X1, (byte) 23);
                                eo6 eo6Var = new eo6(vo6Var, b7);
                                bd9 bd9Var = new bd9(parentActivity);
                                bd9Var.a = null;
                                bd9Var.d = -1;
                                bd9Var.e = false;
                                bd9Var.f = false;
                                bd9Var.h = null;
                                bd9Var.n = new Rect();
                                bd9Var.x = true;
                                bd9Var.J = i83.h;
                                bd9Var.setWillNotDraw(false);
                                bd9Var.U = eo6Var;
                                bd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                m7c.x(bd9Var, mutate, j6c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                bd9Var.y = i42;
                                xc9 xc9Var = new xc9(bd9Var.getContext());
                                bd9Var.w = xc9Var;
                                xc9Var.setBackgroundDrawable(mutate);
                                xc9Var.setPadding(i42, (cm.M(8.0f) + rect.top) - 1, i42, 0);
                                xc9Var.setVisibility(4);
                                bd9Var.addView(xc9Var, 0, zdf.e(-1, -2, 80));
                                on6.l();
                                bd9Var.S = on6.g0.booleanValue();
                                bd9Var.Q = X1;
                                bd9Var.M = do6Var;
                                s48 s48Var = new s48(parentActivity, null);
                                bd9Var.K = s48Var;
                                s48Var.setTextOffset(cm.M(10.0f));
                                s48Var.setItemCount(5);
                                s48 s48Var2 = new s48(parentActivity, null);
                                bd9Var.L = s48Var2;
                                s48Var2.setItemCount(5);
                                s48Var2.setTextOffset(-cm.M(10.0f));
                                yc9 yc9Var = new yc9(bd9Var, parentActivity);
                                bd9Var.T = yc9Var;
                                yc9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                yc9Var.addView(frameLayout2, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(on6.M0(2131748438, null));
                                nk4.w(textView22, j6c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new a72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                yc9Var.addView(linearLayout, zdf.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                bd9Var.O = textView3;
                                zc9 zc9Var = new zc9(parentActivity);
                                bd9Var.N = zc9Var;
                                linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
                                s48Var.setFormatter(new wc9(bd9Var, (byte) 0));
                                s48Var.setMinValue(0);
                                s48Var.setMaxValue(10);
                                s48Var.setWrapSelectorWheel(false);
                                s48Var.setTextOffset(cm.M(20.0f));
                                wc9 wc9Var = new wc9(bd9Var, (byte) 1);
                                s48Var.setOnValueChangedListener(wc9Var);
                                s48Var2.setMinValue(0);
                                s48Var2.setMaxValue(10);
                                s48Var2.setWrapSelectorWheel(false);
                                s48Var2.setTextOffset(-cm.M(20.0f));
                                linearLayout.addView(s48Var2, zdf.l(0.5f, 0, v18.s4));
                                s48Var2.setFormatter(new wc9(bd9Var, (byte) 2));
                                s48Var2.setOnValueChangedListener(wc9Var);
                                s48Var.setValue(0);
                                s48Var2.setValue(6);
                                yc9Var.addView(frameLayout3, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                                zc9Var.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                zc9Var.setGravity(17);
                                m7c.X(zc9Var, j6c.Bi, null);
                                zc9Var.setTextSize(1, 14.0f);
                                zc9Var.setMaxLines(2);
                                zc9Var.setTypeface(cm.o());
                                zc9Var.setBackgroundDrawable(b6c.f(j6c.xi, 4.0f));
                                frameLayout3.addView(zc9Var, zdf.c(48.0f, -1));
                                zc9Var.setOnClickListener(new g59(bd9Var, p34Var, (byte) 2));
                                textView3.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                textView3.setGravity(17);
                                m7c.X(textView3, j6c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, zdf.c(48.0f, -1));
                                xc9Var.addView(yc9Var, zdf.e(-1, -2, 51));
                                vo6Var.R = bd9Var;
                                ((FrameLayout) vo6Var.fragmentView).addView(bd9Var, zdf.c(-1.0f, -1));
                                bd9 bd9Var2 = vo6Var.R;
                                bd9Var2.r = false;
                                AnimatorSet animatorSet = bd9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    bd9Var2.s = null;
                                }
                                xc9 xc9Var2 = bd9Var2.w;
                                Point point = cm.q;
                                xc9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (bd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!bd9Var2.r) {
                                    xc9Var2.setVisibility(0);
                                    if (bd9Var2.x) {
                                        bd9Var2.setLayerType(2, null);
                                    }
                                    xc9Var2.setTranslationY(xc9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    bd9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(xc9Var2, (Property<xc9, Float>) View.TRANSLATION_Y, 0.0f));
                                    bd9Var2.s.setDuration(400L);
                                    bd9Var2.s.setStartDelay(20L);
                                    bd9Var2.s.setInterpolator(bd9Var2.J);
                                    bd9Var2.s.addListener(new ad9(bd9Var2, b9));
                                    v18.e().k(101, 512);
                                    bd9Var2.s.start();
                                }
                                bd9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vo6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = vo6Var.Q0;
                        Activity parentActivity2 = vo6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vo6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vo6Var.getParentActivity());
                                int i5 = j6c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vo6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, vo6Var.getResourceProvider());
                                SpannableStringBuilder V2 = cm.V2(on6.M0(2131746910, null));
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.X = V2;
                                alertDialog$Builder.g(on6.M0(2131746906, null), new do6(vo6Var, b7));
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                vo6Var.showDialog(eeVar);
                                break;
                            }
                        } else if (vo6Var.n0() || b11 == 3) {
                            if ((vo6Var.M0 != null && b11 != 3) || vo6Var.K0 != null) {
                                if (vo6Var.C0 != null && (jb5Var = vo6Var.I) != null) {
                                    jb5Var.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude()), vo6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vo6Var.C0 != null && vo6Var.I != null) {
                                ImageView imageView4 = vo6Var.a;
                                int i6 = j6c.ej;
                                m7c.s(imageView4, i6, vo6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vo6Var.a.setTag(Integer.valueOf(i6));
                                vo6Var.T.L(null);
                                vo6Var.N0 = false;
                                vo6Var.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude())));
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
        m7c.s(this.c, j6c.dj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(on6.M0(2131754842, null));
        this.a0.addView(this.c, zdf.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
            public final /* synthetic */ vo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                jb5 jb5Var;
                byte b6 = b2;
                byte b7 = 4;
                byte b8 = 3;
                vo6 vo6Var = this.b;
                byte b9 = 1;
                switch (b6) {
                    case 0:
                        vo6Var.t0 = -1L;
                        vo6Var.N0 = true;
                        if (vo6Var.t0()) {
                            vo6Var.u0 = true;
                            vo6Var.R0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vo6Var.getParentActivity() != null && vo6Var.C0 != null && vo6Var.n0() && vo6Var.I != null) {
                            pr5 pr5Var = vo6Var.s;
                            if (pr5Var != null) {
                                pr5Var.f(true);
                            }
                            ep7.e1().edit().putInt("proximityhint", 3).commit();
                            ip6 h = vo6Var.getLocationController().h(vo6Var.p0);
                            if (vo6Var.y) {
                                vo6Var.x[0].d(1, true);
                            }
                            if (h != null && h.f > 0) {
                                vo6Var.c.setImageResource(R.drawable.msg_location_alert);
                                bb4 bb4Var = vo6Var.O;
                                if (bb4Var != null) {
                                    bb4Var.A();
                                    vo6Var.O = null;
                                }
                                vo6Var.y = true;
                                vo6Var.y0().k(0L, 25, 0, null, new eo6(vo6Var, b8), new xb6(vo6Var, h, (byte) 22));
                                break;
                            } else {
                                bb4 bb4Var2 = vo6Var.O;
                                byte b10 = 6;
                                if (bb4Var2 == null) {
                                    vo6Var.o0(500);
                                } else {
                                    kl2 kl2Var = (kl2) bb4Var2.b;
                                    kl2Var.getClass();
                                    try {
                                        pcf pcfVar = (pcf) kl2Var.a;
                                        Parcel Q = pcfVar.Q(pcfVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vo6Var.P = readDouble;
                                    } catch (RemoteException e2) {
                                        hpd.i(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = gl3.D(vo6Var.p0) ? vo6Var.getMessagesController().X1(Long.valueOf(vo6Var.p0)) : null;
                                Activity parentActivity = vo6Var.getParentActivity();
                                do6 do6Var = new do6(vo6Var, b10);
                                p34 p34Var = new p34(vo6Var, X1, (byte) 23);
                                eo6 eo6Var = new eo6(vo6Var, b7);
                                bd9 bd9Var = new bd9(parentActivity);
                                bd9Var.a = null;
                                bd9Var.d = -1;
                                bd9Var.e = false;
                                bd9Var.f = false;
                                bd9Var.h = null;
                                bd9Var.n = new Rect();
                                bd9Var.x = true;
                                bd9Var.J = i83.h;
                                bd9Var.setWillNotDraw(false);
                                bd9Var.U = eo6Var;
                                bd9Var.H = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                m7c.x(bd9Var, mutate, j6c.b5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i42 = rect.left;
                                bd9Var.y = i42;
                                xc9 xc9Var = new xc9(bd9Var.getContext());
                                bd9Var.w = xc9Var;
                                xc9Var.setBackgroundDrawable(mutate);
                                xc9Var.setPadding(i42, (cm.M(8.0f) + rect.top) - 1, i42, 0);
                                xc9Var.setVisibility(4);
                                bd9Var.addView(xc9Var, 0, zdf.e(-1, -2, 80));
                                on6.l();
                                bd9Var.S = on6.g0.booleanValue();
                                bd9Var.Q = X1;
                                bd9Var.M = do6Var;
                                s48 s48Var = new s48(parentActivity, null);
                                bd9Var.K = s48Var;
                                s48Var.setTextOffset(cm.M(10.0f));
                                s48Var.setItemCount(5);
                                s48 s48Var2 = new s48(parentActivity, null);
                                bd9Var.L = s48Var2;
                                s48Var2.setItemCount(5);
                                s48Var2.setTextOffset(-cm.M(10.0f));
                                yc9 yc9Var = new yc9(bd9Var, parentActivity);
                                bd9Var.T = yc9Var;
                                yc9Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                yc9Var.addView(frameLayout2, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(on6.M0(2131748438, null));
                                nk4.w(textView22, j6c.d5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new a72((byte) 18));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                yc9Var.addView(linearLayout, zdf.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                bd9Var.O = textView3;
                                zc9 zc9Var = new zc9(parentActivity);
                                bd9Var.N = zc9Var;
                                linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
                                s48Var.setFormatter(new wc9(bd9Var, (byte) 0));
                                s48Var.setMinValue(0);
                                s48Var.setMaxValue(10);
                                s48Var.setWrapSelectorWheel(false);
                                s48Var.setTextOffset(cm.M(20.0f));
                                wc9 wc9Var = new wc9(bd9Var, (byte) 1);
                                s48Var.setOnValueChangedListener(wc9Var);
                                s48Var2.setMinValue(0);
                                s48Var2.setMaxValue(10);
                                s48Var2.setWrapSelectorWheel(false);
                                s48Var2.setTextOffset(-cm.M(20.0f));
                                linearLayout.addView(s48Var2, zdf.l(0.5f, 0, v18.s4));
                                s48Var2.setFormatter(new wc9(bd9Var, (byte) 2));
                                s48Var2.setOnValueChangedListener(wc9Var);
                                s48Var.setValue(0);
                                s48Var2.setValue(6);
                                yc9Var.addView(frameLayout3, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                                zc9Var.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                zc9Var.setGravity(17);
                                m7c.X(zc9Var, j6c.Bi, null);
                                zc9Var.setTextSize(1, 14.0f);
                                zc9Var.setMaxLines(2);
                                zc9Var.setTypeface(cm.o());
                                zc9Var.setBackgroundDrawable(b6c.f(j6c.xi, 4.0f));
                                frameLayout3.addView(zc9Var, zdf.c(48.0f, -1));
                                zc9Var.setOnClickListener(new g59(bd9Var, p34Var, (byte) 2));
                                textView3.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                                textView3.setGravity(17);
                                m7c.X(textView3, j6c.k5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, zdf.c(48.0f, -1));
                                xc9Var.addView(yc9Var, zdf.e(-1, -2, 51));
                                vo6Var.R = bd9Var;
                                ((FrameLayout) vo6Var.fragmentView).addView(bd9Var, zdf.c(-1.0f, -1));
                                bd9 bd9Var2 = vo6Var.R;
                                bd9Var2.r = false;
                                AnimatorSet animatorSet = bd9Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    bd9Var2.s = null;
                                }
                                xc9 xc9Var2 = bd9Var2.w;
                                Point point = cm.q;
                                xc9Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (bd9Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!bd9Var2.r) {
                                    xc9Var2.setVisibility(0);
                                    if (bd9Var2.x) {
                                        bd9Var2.setLayerType(2, null);
                                    }
                                    xc9Var2.setTranslationY(xc9Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    bd9Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(xc9Var2, (Property<xc9, Float>) View.TRANSLATION_Y, 0.0f));
                                    bd9Var2.s.setDuration(400L);
                                    bd9Var2.s.setStartDelay(20L);
                                    bd9Var2.s.setInterpolator(bd9Var2.J);
                                    bd9Var2.s.addListener(new ad9(bd9Var2, b9));
                                    v18.e().k(101, 512);
                                    bd9Var2.s.start();
                                }
                                bd9Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vo6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                            return;
                        }
                    default:
                        byte b11 = vo6Var.Q0;
                        Activity parentActivity2 = vo6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vo6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vo6Var.getParentActivity());
                                int i5 = j6c.F5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vo6Var.getThemedColor(i5), null);
                                alertDialog$Builder.m(i5, vo6Var.getResourceProvider());
                                SpannableStringBuilder V2 = cm.V2(on6.M0(2131746910, null));
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.X = V2;
                                alertDialog$Builder.g(on6.M0(2131746906, null), new do6(vo6Var, b7));
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                vo6Var.showDialog(eeVar);
                                break;
                            }
                        } else if (vo6Var.n0() || b11 == 3) {
                            if ((vo6Var.M0 != null && b11 != 3) || vo6Var.K0 != null) {
                                if (vo6Var.C0 != null && (jb5Var = vo6Var.I) != null) {
                                    jb5Var.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude()), vo6Var.I.e() - 4.0f));
                                    break;
                                }
                            } else if (vo6Var.C0 != null && vo6Var.I != null) {
                                ImageView imageView42 = vo6Var.a;
                                int i6 = j6c.ej;
                                m7c.s(imageView42, i6, vo6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vo6Var.a.setTag(Integer.valueOf(i6));
                                vo6Var.T.L(null);
                                vo6Var.N0 = false;
                                vo6Var.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new ev5(vo6Var.C0.getLatitude(), vo6Var.C0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = gl3.y(this.p0) ? getMessagesController().M0(Long.valueOf(-this.p0)) : null;
        ug7 ug7Var4 = this.M0;
        if (ug7Var4 != null && ug7Var4.H3()) {
            ug7 ug7Var5 = this.M0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = ug7Var5.k;
            if (message2.date + ug7.o1(message2).period > currentTime && (!dg2.T(M0) || M0.megagroup)) {
                ip6 h = getLocationController().h(this.p0);
                if (h == null || h.f <= 0) {
                    if (gl3.D(this.p0) && this.M0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                pr5 pr5Var = new pr5(context, 1);
                this.s = pr5Var;
                pr5Var.setLayerType(i, null);
                pr5 pr5Var2 = this.s;
                pr5Var2.d = 4000L;
                pr5Var2.p(1.0f, -21.0f);
                this.s.setPadding(0, cm.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c, null);
                this.a0.addView(this.s, zdf.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, cm.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                to6Var.addView(this.e, zdf.c(-1.0f, -1));
                this.e.setOnTouchListener(new a72((byte) 9));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                m7c.s(this.f, j6c.Q5, getResourceProvider(), mode);
                this.e.addView(this.f, zdf.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i5 = j6c.R5;
                m7c.X(textView3, i5, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(cm.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(on6.M0(2131747789, null));
                TextView m = wz8.m(this.e, this.h, zdf.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                m7c.X(m, i5, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
                this.e.addView(this.n, zdf.t(-2, -2, 17, 0, 6, 0, 0));
                this.U = new ev((byte) 26, context, (Object) this);
                hn0 c2 = getBaseSimpleGlass().g.c(this.U, null, false);
                nn0 nn0Var = new nn0(getResourceProvider());
                nn0Var.e = new xz((byte) 23);
                nn0Var.d(-1, 553648127);
                nn0Var.c(0, 0);
                nn0Var.b(372454195, 0);
                float O = cm.O(8.0f);
                float f = -cm.O(0.6666667f);
                nn0Var.n = O;
                nn0Var.r = f;
                nn0Var.f = cm.O(0.55f);
                nn0Var.h = 0.0f;
                c2.q(nn0Var);
                c2.t(cm.M(29.0f), cm.M(29.0f), 0.0f, 0.0f);
                c2.r(cm.M(12.0f));
                this.c0 = c2;
                ev evVar = this.U;
                lo6 lo6Var2 = new lo6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
                this.T = lo6Var2;
                evVar.setAdapter(lo6Var2);
                ev evVar2 = this.U;
                ug6 ug6Var = new ug6(1, false);
                this.Y = ug6Var;
                evVar2.setLayoutManager(ug6Var);
                if (this.W0 == null) {
                    this.V0 = new og5(context, this.resourceProvider);
                    oo6 oo6Var = new oo6(this, context, new e0b(this), this, new no6(this), getResourceProvider());
                    this.U0 = oo6Var;
                    m7c.h(i3, getResourceProvider(), oo6Var);
                    i2 = -1;
                    this.U0.addView(this.V0, zdf.e(-1, 32, 55));
                    this.T.c0 = this.U0;
                    this.U.setOverScrollMode(2);
                    pg3 pg3Var = new pg3();
                    pg3Var.m = false;
                    pg3Var.C = false;
                    pg3Var.o(i83.h);
                    pg3Var.n(350L);
                    this.U.setItemAnimator(pg3Var);
                } else {
                    i2 = -1;
                }
                this.T.O(this.n0, false);
                this.T.getClass();
                this.U.setVerticalScrollBarEnabled(false);
                to6Var.addView(this.U, zdf.e(i2, i2, 51));
                ug7Var = this.M0;
                if (ug7Var != null && (message = ug7Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    lo6 lo6Var3 = this.T;
                    lo6Var3.L = this.M0.k.media.address;
                    lo6Var3.Q();
                }
                this.U.setOnScrollListener(new io6(this, b2));
                ((pg3) this.U.getItemAnimator()).C = false;
                this.U.setOnItemLongClickListener(new p34(this, context, (byte) 21));
                this.U.setOnItemClickListener(new pm9(this) { // from class: co6
                    public final /* synthetic */ vo6 b;

                    {
                        this.b = this;
                    }

                    @Override // pm9
                    public final void d(int i6, View view) {
                        ug7 ug7Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b6 = b;
                        vo6 vo6Var = this.b;
                        switch (b6) {
                            case 0:
                                vo6Var.t0 = -1L;
                                byte b7 = vo6Var.Q0;
                                byte b8 = 7;
                                byte b9 = 6;
                                if (b7 != 4) {
                                    if (b7 != 5) {
                                        if (i6 == 1 && (ug7Var6 = vo6Var.M0) != null && (!ug7Var6.H3() || b7 == 6)) {
                                            jb5 jb5Var = vo6Var.I;
                                            if (jb5Var != null) {
                                                IMapsProvider j = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                                                jb5Var.b(((ewe) j).newCameraUpdateLatLngZoom(new ev5(geoPoint.lat, geoPoint._long), vo6Var.I.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i6 == 1 && b7 != 2) {
                                            if (vo6Var.P0 != null && vo6Var.D0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = cm.c0(vo6Var.D0.getLatitude());
                                                tL_messageMediaGeo.geo._long = cm.c0(vo6Var.D0.getLongitude());
                                                vo6Var.P0.b(tL_messageMediaGeo, vo6Var.Q0, true, 0, 0L);
                                                vo6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b7 != 2 || !vo6Var.getLocationController().i(vo6Var.p0) || vo6Var.T.d(i6) != 7) {
                                            if (b7 != 2 || !vo6Var.getLocationController().i(vo6Var.p0) || vo6Var.T.d(i6) != 6) {
                                                if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                    Object I = vo6Var.T.I(i6);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof qo6) {
                                                            qo6 qo6Var = (qo6) I;
                                                            vo6Var.t0 = qo6Var.a;
                                                            if (vo6Var.u0) {
                                                                vo6Var.u0 = false;
                                                                vo6Var.Z0();
                                                            }
                                                            vo6Var.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qo6Var.e.a(), vo6Var.I.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        vo6Var.P0.b((TLRPC.TL_messageMediaVenue) I, vo6Var.Q0, true, 0, 0L);
                                                        vo6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!vo6Var.getLocationController().i(vo6Var.p0)) {
                                                    vo6Var.K0(false);
                                                    break;
                                                } else {
                                                    vo6Var.getLocationController().k(vo6Var.p0);
                                                    vo6Var.T.f();
                                                    vo6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                vo6Var.K0(vo6Var.getLocationController().h(vo6Var.p0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            vo6Var.getLocationController().k(vo6Var.p0);
                                            vo6Var.T.f();
                                            vo6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        jb5 jb5Var2 = vo6Var.I;
                                        if (jb5Var2 != null) {
                                            IMapsProvider j2 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = vo6Var.K0.geo_point;
                                            jb5Var2.b(((ewe) j2).newCameraUpdateLatLngZoom(new ev5(geoPoint2.lat, geoPoint2._long), vo6Var.I.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vo6Var.T.I(i6)) != null) {
                                    if (vo6Var.p0 != 0) {
                                        ee[] eeVarArr = {new ee(3, null, vo6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = vo6Var.getMessagesController().h1(-vo6Var.p0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        eeVarArr[0].setOnCancelListener(new dv0(vo6Var, vo6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new sh5(vo6Var, eeVarArr, tL_messageMediaVenue, b9)), b8));
                                        vo6Var.showDialog(eeVarArr[0]);
                                        break;
                                    } else {
                                        vo6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        vo6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                vo6Var.B0(i6);
                                break;
                        }
                    }
                });
                this.T.P(this.R0);
                to6Var.addView(this.S, to6Var.indexOfChild(this.U), zdf.e(i2, i2, 51));
                bv5 onCreateMapView = ((ewe) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.K = onCreateMapView;
                ((gfa) ((pp2) onCreateMapView).b).setAlpha(0.0f);
                bv5 bv5Var = this.K;
                pp2 pp2Var = (pp2) bv5Var;
                pp2Var.c = new do6(this, b);
                pp2Var.d = new do6(this, b2);
                pp2Var.e = new eo6(this, (byte) 7);
                new Thread(new fo6(this, bv5Var, b2)).start();
                ug7Var2 = this.M0;
                if (ug7Var2 != null) {
                    if (this.K0 == null) {
                        if (M0 != null && b5 == 4 && this.p0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.S.addView(frameLayout2, zdf.e(62, 76, 49));
                            xf0 xf0Var = new xf0(context);
                            xf0Var.setRoundRadius(cm.M(26.0f));
                            xf0Var.g(M0, new ld0(M0));
                            frameLayout2.addView(xf0Var, zdf.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.X = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.X == null) {
                            ImageView l = nk4.l(context, R.drawable.map_pin2);
                            this.S.addView(l, zdf.e(28, 48, 49));
                            this.X = l;
                        }
                        bn9 bn9Var = new bn9(context, null);
                        this.V = bn9Var;
                        byte b6 = 8;
                        bn9Var.setVisibility(8);
                        this.V.setLayoutManager(new ug6(1, false));
                        h72 h72Var2 = new h72(this, context, getResourceProvider(), b5 == 8);
                        this.W = h72Var2;
                        h72Var2.n = new do6(this, b6);
                        to6Var.addView(this.V, zdf.e(i2, i2, 51));
                        this.V.setOnScrollListener(new io6(this, b));
                        this.V.setOnItemClickListener(new pm9(this) { // from class: co6
                            public final /* synthetic */ vo6 b;

                            {
                                this.b = this;
                            }

                            @Override // pm9
                            public final void d(int i6, View view) {
                                ug7 ug7Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b62 = b2;
                                vo6 vo6Var = this.b;
                                switch (b62) {
                                    case 0:
                                        vo6Var.t0 = -1L;
                                        byte b7 = vo6Var.Q0;
                                        byte b8 = 7;
                                        byte b9 = 6;
                                        if (b7 != 4) {
                                            if (b7 != 5) {
                                                if (i6 == 1 && (ug7Var6 = vo6Var.M0) != null && (!ug7Var6.H3() || b7 == 6)) {
                                                    jb5 jb5Var = vo6Var.I;
                                                    if (jb5Var != null) {
                                                        IMapsProvider j = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                                                        jb5Var.b(((ewe) j).newCameraUpdateLatLngZoom(new ev5(geoPoint.lat, geoPoint._long), vo6Var.I.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i6 == 1 && b7 != 2) {
                                                    if (vo6Var.P0 != null && vo6Var.D0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = cm.c0(vo6Var.D0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = cm.c0(vo6Var.D0.getLongitude());
                                                        vo6Var.P0.b(tL_messageMediaGeo, vo6Var.Q0, true, 0, 0L);
                                                        vo6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b7 != 2 || !vo6Var.getLocationController().i(vo6Var.p0) || vo6Var.T.d(i6) != 7) {
                                                    if (b7 != 2 || !vo6Var.getLocationController().i(vo6Var.p0) || vo6Var.T.d(i6) != 6) {
                                                        if ((i6 != 2 || b7 != 1) && ((i6 != 1 || b7 != 2) && (i6 != 3 || b7 != 3))) {
                                                            Object I = vo6Var.T.I(i6);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof qo6) {
                                                                    qo6 qo6Var = (qo6) I;
                                                                    vo6Var.t0 = qo6Var.a;
                                                                    if (vo6Var.u0) {
                                                                        vo6Var.u0 = false;
                                                                        vo6Var.Z0();
                                                                    }
                                                                    vo6Var.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qo6Var.e.a(), vo6Var.I.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                vo6Var.P0.b((TLRPC.TL_messageMediaVenue) I, vo6Var.Q0, true, 0, 0L);
                                                                vo6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!vo6Var.getLocationController().i(vo6Var.p0)) {
                                                            vo6Var.K0(false);
                                                            break;
                                                        } else {
                                                            vo6Var.getLocationController().k(vo6Var.p0);
                                                            vo6Var.T.f();
                                                            vo6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        vo6Var.K0(vo6Var.getLocationController().h(vo6Var.p0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    vo6Var.getLocationController().k(vo6Var.p0);
                                                    vo6Var.T.f();
                                                    vo6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                jb5 jb5Var2 = vo6Var.I;
                                                if (jb5Var2 != null) {
                                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = vo6Var.K0.geo_point;
                                                    jb5Var2.b(((ewe) j2).newCameraUpdateLatLngZoom(new ev5(geoPoint2.lat, geoPoint2._long), vo6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i6 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vo6Var.T.I(i6)) != null) {
                                            if (vo6Var.p0 != 0) {
                                                ee[] eeVarArr = {new ee(3, null, vo6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = vo6Var.getMessagesController().h1(-vo6Var.p0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                eeVarArr[0].setOnCancelListener(new dv0(vo6Var, vo6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new sh5(vo6Var, eeVarArr, tL_messageMediaVenue, b9)), b8));
                                                vo6Var.showDialog(eeVarArr[0]);
                                                break;
                                            } else {
                                                vo6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                vo6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        vo6Var.B0(i6);
                                        break;
                                }
                            }
                        });
                        ug7 ug7Var6 = this.M0;
                        if (ug7Var6 != null && b5 == 6) {
                            lo6 lo6Var4 = this.T;
                            lo6Var4.R = ug7Var6;
                            lo6Var4.f();
                        }
                        for (int i6 = 0; i6 < 2; i6++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i6] = undoView;
                            undoView.setAdditionalTranslationY(cm.M(10.0f));
                            undoViewArr[i6].setTranslationZ(cm.M(5.0f));
                            FrameLayout.LayoutParams d = zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = cm.M(29.0f) + this.k0 + d.bottomMargin;
                            this.S.addView(undoViewArr[i6], d);
                        }
                        if (this.M0 == null && this.K0 == null && this.L0 != null) {
                            this.N0 = true;
                            ImageView imageView6 = this.a;
                            int i7 = j6c.dj;
                            m7c.s(imageView6, i7, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i7));
                        }
                        zh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        to6Var.addView(this.navigationBarFadeView, zdf.e(i2, 0, 80));
                        baseSimpleGlass.k(to6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.p = new uc0(this, (byte) 6);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.U);
                        bn9 bn9Var2 = this.V;
                        if (bn9Var2 != null) {
                            this.glassEngine.b(bn9Var2);
                        }
                        if (baseSimpleGlass.h != null && hwa.f()) {
                            this.h0 = new rw6(new eo6(this, (byte) 2));
                        }
                        k0();
                        W0();
                        return this.fragmentView;
                    }
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        pr5 pr5Var3 = new pr5(context, 1);
        this.s = pr5Var3;
        pr5Var3.setLayerType(i, null);
        pr5 pr5Var22 = this.s;
        pr5Var22.d = 4000L;
        pr5Var22.p(1.0f, -21.0f);
        this.s.setPadding(0, cm.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c, null);
        this.a0.addView(this.s, zdf.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, cm.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        to6Var.addView(this.e, zdf.c(-1.0f, -1));
        this.e.setOnTouchListener(new a72((byte) 9));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        m7c.s(this.f, j6c.Q5, getResourceProvider(), mode);
        this.e.addView(this.f, zdf.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i52 = j6c.R5;
        m7c.X(textView32, i52, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(cm.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(on6.M0(2131747789, null));
        TextView m2 = wz8.m(this.e, this.h, zdf.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        m7c.X(m2, i52, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(cm.M(40.0f), 0, cm.M(40.0f), 0);
        this.e.addView(this.n, zdf.t(-2, -2, 17, 0, 6, 0, 0));
        this.U = new ev((byte) 26, context, (Object) this);
        hn0 c22 = getBaseSimpleGlass().g.c(this.U, null, false);
        nn0 nn0Var2 = new nn0(getResourceProvider());
        nn0Var2.e = new xz((byte) 23);
        nn0Var2.d(-1, 553648127);
        nn0Var2.c(0, 0);
        nn0Var2.b(372454195, 0);
        float O2 = cm.O(8.0f);
        float f2 = -cm.O(0.6666667f);
        nn0Var2.n = O2;
        nn0Var2.r = f2;
        nn0Var2.f = cm.O(0.55f);
        nn0Var2.h = 0.0f;
        c22.q(nn0Var2);
        c22.t(cm.M(29.0f), cm.M(29.0f), 0.0f, 0.0f);
        c22.r(cm.M(12.0f));
        this.c0 = c22;
        ev evVar3 = this.U;
        lo6 lo6Var22 = new lo6(this, context, this.Q0, this.p0, getResourceProvider(), this.w, b5 != 8);
        this.T = lo6Var22;
        evVar3.setAdapter(lo6Var22);
        ev evVar22 = this.U;
        ug6 ug6Var2 = new ug6(1, false);
        this.Y = ug6Var2;
        evVar22.setLayoutManager(ug6Var2);
        if (this.W0 == null) {
        }
        this.T.O(this.n0, false);
        this.T.getClass();
        this.U.setVerticalScrollBarEnabled(false);
        to6Var.addView(this.U, zdf.e(i2, i2, 51));
        ug7Var = this.M0;
        if (ug7Var != null) {
            lo6 lo6Var32 = this.T;
            lo6Var32.L = this.M0.k.media.address;
            lo6Var32.Q();
        }
        this.U.setOnScrollListener(new io6(this, b2));
        ((pg3) this.U.getItemAnimator()).C = false;
        this.U.setOnItemLongClickListener(new p34(this, context, (byte) 21));
        this.U.setOnItemClickListener(new pm9(this) { // from class: co6
            public final /* synthetic */ vo6 b;

            {
                this.b = this;
            }

            @Override // pm9
            public final void d(int i62, View view2) {
                ug7 ug7Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b62 = b;
                vo6 vo6Var = this.b;
                switch (b62) {
                    case 0:
                        vo6Var.t0 = -1L;
                        byte b7 = vo6Var.Q0;
                        byte b8 = 7;
                        byte b9 = 6;
                        if (b7 != 4) {
                            if (b7 != 5) {
                                if (i62 == 1 && (ug7Var62 = vo6Var.M0) != null && (!ug7Var62.H3() || b7 == 6)) {
                                    jb5 jb5Var = vo6Var.I;
                                    if (jb5Var != null) {
                                        IMapsProvider j = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = vo6Var.M0.k.media.geo;
                                        jb5Var.b(((ewe) j).newCameraUpdateLatLngZoom(new ev5(geoPoint.lat, geoPoint._long), vo6Var.I.e() - 4.0f));
                                        break;
                                    }
                                } else if (i62 == 1 && b7 != 2) {
                                    if (vo6Var.P0 != null && vo6Var.D0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = cm.c0(vo6Var.D0.getLatitude());
                                        tL_messageMediaGeo.geo._long = cm.c0(vo6Var.D0.getLongitude());
                                        vo6Var.P0.b(tL_messageMediaGeo, vo6Var.Q0, true, 0, 0L);
                                        vo6Var.finishFragment();
                                        break;
                                    }
                                } else if (b7 != 2 || !vo6Var.getLocationController().i(vo6Var.p0) || vo6Var.T.d(i62) != 7) {
                                    if (b7 != 2 || !vo6Var.getLocationController().i(vo6Var.p0) || vo6Var.T.d(i62) != 6) {
                                        if ((i62 != 2 || b7 != 1) && ((i62 != 1 || b7 != 2) && (i62 != 3 || b7 != 3))) {
                                            Object I = vo6Var.T.I(i62);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof qo6) {
                                                    qo6 qo6Var = (qo6) I;
                                                    vo6Var.t0 = qo6Var.a;
                                                    if (vo6Var.u0) {
                                                        vo6Var.u0 = false;
                                                        vo6Var.Z0();
                                                    }
                                                    vo6Var.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qo6Var.e.a(), vo6Var.I.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                vo6Var.P0.b((TLRPC.TL_messageMediaVenue) I, vo6Var.Q0, true, 0, 0L);
                                                vo6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!vo6Var.getLocationController().i(vo6Var.p0)) {
                                            vo6Var.K0(false);
                                            break;
                                        } else {
                                            vo6Var.getLocationController().k(vo6Var.p0);
                                            vo6Var.T.f();
                                            vo6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        vo6Var.K0(vo6Var.getLocationController().h(vo6Var.p0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    vo6Var.getLocationController().k(vo6Var.p0);
                                    vo6Var.T.f();
                                    vo6Var.finishFragment();
                                    break;
                                }
                            } else {
                                jb5 jb5Var2 = vo6Var.I;
                                if (jb5Var2 != null) {
                                    IMapsProvider j2 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = vo6Var.K0.geo_point;
                                    jb5Var2.b(((ewe) j2).newCameraUpdateLatLngZoom(new ev5(geoPoint2.lat, geoPoint2._long), vo6Var.I.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i62 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vo6Var.T.I(i62)) != null) {
                            if (vo6Var.p0 != 0) {
                                ee[] eeVarArr = {new ee(3, null, vo6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = vo6Var.getMessagesController().h1(-vo6Var.p0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                eeVarArr[0].setOnCancelListener(new dv0(vo6Var, vo6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new sh5(vo6Var, eeVarArr, tL_messageMediaVenue, b9)), b8));
                                vo6Var.showDialog(eeVarArr[0]);
                                break;
                            } else {
                                vo6Var.P0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                vo6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        vo6Var.B0(i62);
                        break;
                }
            }
        });
        this.T.P(this.R0);
        to6Var.addView(this.S, to6Var.indexOfChild(this.U), zdf.e(i2, i2, 51));
        bv5 onCreateMapView2 = ((ewe) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.K = onCreateMapView2;
        ((gfa) ((pp2) onCreateMapView2).b).setAlpha(0.0f);
        bv5 bv5Var2 = this.K;
        pp2 pp2Var2 = (pp2) bv5Var2;
        pp2Var2.c = new do6(this, b);
        pp2Var2.d = new do6(this, b2);
        pp2Var2.e = new eo6(this, (byte) 7);
        new Thread(new fo6(this, bv5Var2, b2)).start();
        ug7Var2 = this.M0;
        if (ug7Var2 != null) {
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lo6 lo6Var;
        lo6 lo6Var2;
        if (i == v18.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == v18.A4) {
            this.n0 = false;
            lo6 lo6Var3 = this.T;
            if (lo6Var3 != null) {
                lo6Var3.O(false, false);
            }
            T0();
            return;
        }
        if (i == v18.B4) {
            this.n0 = true;
            lo6 lo6Var4 = this.T;
            if (lo6Var4 != null) {
                lo6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == v18.I4) {
            lo6 lo6Var5 = this.T;
            if (lo6Var5 != null) {
                lo6Var5.f();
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
                ug7 ug7Var = (ug7) arrayList.get(i3);
                boolean H3 = ug7Var.H3();
                TLRPC.Message message = ug7Var.k;
                if (H3) {
                    j0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && gl3.D(ug7.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    bb4 bb4Var = this.O;
                    if (bb4Var != null) {
                        bb4Var.A();
                        this.O = null;
                    }
                }
            }
            if (!z || (lo6Var2 = this.T) == null) {
                return;
            }
            lo6Var2.N(this.r0);
            return;
        }
        if (i == v18.o0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.p0 || this.M0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                ug7 ug7Var2 = (ug7) arrayList2.get(i4);
                if (ug7Var2.H3()) {
                    TLRPC.Message message2 = ug7Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    qo6 qo6Var = (qo6) this.s0.f(peer != null ? ug7.C1(peer) : ug7.B0(message2));
                    if (qo6Var != null) {
                        ip6 h = getLocationController().h(longValue);
                        if (h == null || h.b != ug7Var2.f1()) {
                            TLRPC.Message message3 = ug7Var2.k;
                            qo6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            ev5 ev5Var = new ev5(geoPoint.lat, geoPoint._long);
                            qo6Var.e.b(ev5Var);
                            if (this.t0 == qo6Var.a) {
                                this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qo6Var.e.a()));
                            }
                            ib5 ib5Var = qo6Var.f;
                            if (ib5Var != null) {
                                ib5Var.a();
                                qo6Var.f.b(ev5Var);
                                int i5 = ug7Var2.k.media.heading;
                                if (i5 != 0) {
                                    qo6Var.f.c(i5);
                                    if (!qo6Var.g) {
                                        qo6Var.f.a.a(zee.b(R.drawable.map_pin_cone2));
                                        qo6Var.g = true;
                                    }
                                } else if (qo6Var.g) {
                                    qo6Var.f.c(0.0f);
                                    qo6Var.f.a.a(zee.b(R.drawable.map_pin_circle));
                                    qo6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (lo6Var = this.T) != null) {
                lo6Var.f();
                bd9 bd9Var = this.R;
                if (bd9Var != null) {
                    bd9Var.c(true);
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
            arrayList.add(new o7c(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.oj));
            i++;
        }
        arrayList.add(new o7c(this.U, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        g3b g3bVar = this.r;
        arrayList.add(new o7c(g3bVar != null ? g3bVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.d5));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.bj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.cj));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hj));
        arrayList.add(new o7c(this.U, 393216, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Wi));
        arrayList.add(new o7c(this.U, 393216, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Zi));
        arrayList.add(new o7c(this.U, 393248, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Vi));
        arrayList.add(new o7c(this.U, 393248, new Class[]{xla.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, j6c.Yi));
        arrayList.add(new o7c(this.U, 196608, new Class[]{kp6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (n7c) null, j6c.zi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lq2.h(getThemedColor(j6c.X5)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public final qo6 j0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = ug7.C1(message.from_id);
        cu6 cu6Var = this.s0;
        qo6 qo6Var = (qo6) cu6Var.f(C1);
        if (qo6Var == null) {
            qo6Var = new qo6();
            qo6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                qo6Var.c = getMessagesController().X1(Long.valueOf(qo6Var.b.from_id.user_id));
                qo6Var.a = qo6Var.b.from_id.user_id;
            } else {
                long B0 = ug7.B0(message);
                if (gl3.D(B0)) {
                    qo6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    qo6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                qo6Var.a = B0;
            }
            P0(qo6Var);
            try {
                kn4 kn4Var = (kn4) ((ewe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                tx6 tx6Var = (tx6) kn4Var.a;
                tx6 tx6Var2 = (tx6) kn4Var.a;
                tx6Var.a = new LatLng(d, d2);
                Bitmap p0 = p0(qo6Var);
                if (p0 != null) {
                    tx6Var2.d = zee.a(p0);
                    tx6Var2.e = 0.5f;
                    tx6Var2.f = 0.8010882f;
                    qo6Var.e = this.I.a(kn4Var);
                    if (!muc.D(qo6Var.c)) {
                        kn4 kn4Var2 = (kn4) ((ewe) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((tx6) kn4Var2.a).a = new LatLng(d, d2);
                        tx6 tx6Var3 = (tx6) kn4Var2.a;
                        tx6Var3.r = true;
                        tx6Var3.e = 0.5f;
                        tx6Var3.f = 0.5f;
                        ib5 a = this.I.a(kn4Var2);
                        qo6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            qo6Var.f.a.a(zee.b(R.drawable.map_pin_cone2));
                            qo6Var.g = true;
                        } else {
                            a.c(0.0f);
                            qo6Var.f.a.a(zee.b(R.drawable.map_pin_circle));
                            qo6Var.g = false;
                        }
                    }
                    this.r0.add(qo6Var);
                    cu6Var.k(qo6Var.a, qo6Var);
                    ip6 h = getLocationController().h(this.p0);
                    if (qo6Var.a == getUserConfig().e() && h != null && qo6Var.b.id == h.b && (location = this.C0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.C0.getLongitude();
                        sx6 sx6Var = qo6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        sx6Var.getClass();
                        try {
                            r7g r7gVar = (r7g) sx6Var.a;
                            Parcel R = r7gVar.R();
                            u6e.b(R, latLng);
                            r7gVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new pt2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        } else {
            qo6Var.b = message;
            sx6 sx6Var2 = qo6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            sx6Var2.getClass();
            try {
                r7g r7gVar2 = (r7g) sx6Var2.a;
                Parcel R2 = r7gVar2.R();
                u6e.b(R2, latLng2);
                r7gVar2.V(R2, 3);
                if (this.t0 == qo6Var.a) {
                    this.I.b(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qo6Var.e.a()));
                }
            } catch (RemoteException e3) {
                hpd.i(e3);
                return null;
            }
        }
        bd9 bd9Var = this.R;
        if (bd9Var != null) {
            bd9Var.c(true);
        }
        Z0();
        return qo6Var;
    }

    public final void k0() {
        if (this.fragmentView == null || this.U == null) {
            return;
        }
        u16 u16Var = this.mSystemInsets;
        int i = u16Var.b;
        int i2 = u16Var.d;
        FrameLayout frameLayout = this.a0;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = zh0.h(i) - cm.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.a0.requestLayout();
            }
        }
        this.U.setClipToPadding(false);
        this.U.setPadding(0, 0, 0, i2);
        bn9 bn9Var = this.V;
        if (bn9Var != null) {
            bn9Var.setClipToPadding(false);
            zh0.i(this.V, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            u0(false);
        }
    }

    public final void l0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = j6c.b5;
        int themedColor = getThemedColor(i);
        Paint paint = this.j0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        bn9 bn9Var = this.V;
        if (bn9Var != null && bn9Var.getVisibility() == 0) {
            bn9 bn9Var2 = this.V;
            um0.a(bn9Var2, canvas, rectF, bn9Var2, viewGroup);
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
            bv5 bv5Var = this.K;
            gfa gfaVar = bv5Var != null ? (gfa) ((pp2) bv5Var).b : null;
            if (gfaVar != null && gfaVar.getParent() == this.S && gfaVar.getVisibility() == 0 && gfaVar.getAlpha() > 0.0f) {
                TextureView textureView = this.g0;
                RectF rectF2 = this.i0;
                if (textureView != null && textureView.isAttachedToWindow() && s3d.c(this.g0, this.S, rectF2)) {
                    if (gfaVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (gfaVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.g0.draw(canvas);
                    canvas.restore();
                } else if (this.h0 != null) {
                    rectF2.set(gfaVar.getX(), gfaVar.getY(), gfaVar.getX() + gfaVar.getWidth(), gfaVar.getY() + gfaVar.getHeight());
                    this.h0.a(canvas, rectF2, gfaVar.getAlpha());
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
            int M = cm.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.e0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(v18.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.e0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            ev evVar = this.U;
            um0.a(evVar, canvas2, rectF, evVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void m0() {
        hn0 hn0Var = this.c0;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        ev evVar = this.U;
        if (evVar != null) {
            evVar.invalidate();
        }
        if (this.I != null) {
            int i = cm.B(getThemedColor(j6c.X5)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.l0;
            if (i != 0) {
                if (!z) {
                    this.l0 = true;
                    this.I.i(((ewe) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    bb4 bb4Var = this.O;
                    if (bb4Var != null) {
                        bb4Var.H(-1);
                        this.O.B(553648127);
                    }
                }
            } else if (z) {
                this.l0 = false;
                this.I.i(null);
                bb4 bb4Var2 = this.O;
                if (bb4Var2 != null) {
                    bb4Var2.H(-16777216);
                    this.O.B(TLObject.FLAG_29);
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
                    int i = j6c.F5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.X = on6.M0(2131749232, null);
                    alertDialog$Builder.j(on6.M0(2131751765, null), new do6(this, (byte) 5));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                pj4.g(e, true);
                return true;
            }
        }
        return true;
    }

    public final void o0(int i) {
        imf pcfVar;
        if (this.I == null) {
            return;
        }
        boolean z = false;
        List<iv5> asList = Arrays.asList(new hv5(), new gv5());
        xu5 onCreateCircleOptions = ((ewe) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.C0.getLatitude();
        double longitude = this.C0.getLongitude();
        ml2 ml2Var = (ml2) ((ah3) onCreateCircleOptions).a;
        LatLng latLng = new LatLng(latitude, longitude);
        ml2Var.getClass();
        ml2Var.a = latLng;
        double d = i;
        ml2 ml2Var2 = (ml2) ((ah3) onCreateCircleOptions).a;
        ml2Var2.b = d;
        if (A0()) {
            ml2Var2.d = -1771658281;
            ml2Var2.e = 476488663;
        } else {
            ml2Var2.d = -1774024971;
            ml2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (iv5 iv5Var : asList) {
            if (iv5Var instanceof hv5) {
                arrayList.add(new z93(20.0f, (byte) 1));
            } else if (iv5Var instanceof gv5) {
                arrayList.add(new z93(20.0f, (byte) 0));
            }
        }
        ml2Var2.r = arrayList;
        ml2Var2.c = 2.0f;
        jb5 jb5Var = this.I;
        lu4 lu4Var = jb5Var.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            u6e.b(R, ml2Var2);
            Parcel Q = cweVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = zhf.b;
            if (readStrongBinder == null) {
                pcfVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                pcfVar = queryLocalInterface instanceof imf ? (imf) queryLocalInterface : new pcf(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            kl2 kl2Var = new kl2(pcfVar);
            bb4 bb4Var = new bb4(jb5Var, kl2Var, z, (byte) 7);
            jb5Var.c.put(kl2Var, bb4Var);
            this.O = bb4Var;
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        bd9 bd9Var = this.R;
        if (bd9Var == null) {
            bv5 bv5Var = this.K;
            if (bv5Var == null || ((GLSurfaceView) ((pp2) bv5Var).f) == null || this.M) {
                return super.onBackPressed(z);
            }
            if (z) {
                I0();
            }
        } else if (z) {
            bd9Var.a();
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
        getNotificationCenter().b(this, v18.s);
        v18.e().b(this, v18.A4);
        v18.e().b(this, v18.B4);
        v18.e().b(this, v18.I4);
        ug7 ug7Var = this.M0;
        if (ug7Var != null && ug7Var.H3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, v18.o0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rw6 rw6Var = this.h0;
        if (rw6Var != null) {
            rw6Var.i = true;
            rw6Var.g = false;
            rw6Var.f();
            rw6Var.d = null;
            rw6Var.e = null;
            rw6Var.f = null;
        }
        v18.e().n(this, v18.A4);
        v18.e().n(this, v18.B4);
        v18.e().n(this, v18.I4);
        getNotificationCenter().n(this, v18.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, v18.o0);
        U0();
        if (this.J0 != null) {
            try {
                ((re3) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        this.F0 = null;
        this.G0 = null;
        try {
            bv5 bv5Var = this.K;
            if (bv5Var != null) {
                ((pp2) bv5Var).y();
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        lo6 lo6Var = this.T;
        if (lo6Var != null) {
            lo6Var.F();
        }
        h72 h72Var = this.W;
        if (h72Var != null) {
            h72Var.F();
        }
        eo6 eo6Var = this.T0;
        if (eo6Var != null) {
            cm.r(eo6Var);
            this.T0 = null;
        }
        ArrayList arrayList = this.r0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qo6 qo6Var = (qo6) arrayList.get(i);
            ImageReceiver imageReceiver = qo6Var.h;
            if (imageReceiver != null) {
                imageReceiver.J();
                qo6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        e29 e29Var;
        super.onLowMemory();
        bv5 bv5Var = this.K;
        if (bv5Var == null || !this.A0 || (e29Var = (e29) ((igc) ((gfa) ((pp2) bv5Var).b).b).b) == null) {
            return;
        }
        try {
            kmf kmfVar = (kmf) e29Var.c;
            kmfVar.V(kmfVar.R(), 6);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bv5 bv5Var = this.K;
        if (bv5Var != null && this.A0) {
            try {
                ((pp2) bv5Var).A();
            } catch (Exception e) {
                pj4.g(e, true);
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
                ((re3) org.telegram.messenger.a.i()).removeLocationUpdates(this.J0);
            } catch (Exception e2) {
                pj4.g(e2, true);
            }
        }
        X0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        cm.Y2(getParentActivity(), this.classGuid);
        cm.B2(getParentActivity(), this.classGuid);
        bv5 bv5Var = this.K;
        if (bv5Var != null && this.A0) {
            try {
                ((pp2) bv5Var).B();
            } catch (Throwable th) {
                pj4.g(th, true);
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
        eo6 eo6Var = this.T0;
        if (eo6Var != null) {
            cm.r(eo6Var);
            cm.g3(this.T0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            g3b g3bVar = this.r;
            if (g3bVar == null || g3bVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(j6c.d5));
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((gfa) ((pp2) this.K).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((gfa) ((pp2) this.K).b).getParent()).removeView((gfa) ((pp2) this.K).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.S;
        if (b6Var != null) {
            b6Var.addView((gfa) ((pp2) this.K).b, 0, zdf.e(-1, w0(), 51));
            V0(false);
            G0();
            L0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((gfa) ((pp2) this.K).b, 0, zdf.e(-1, -1, 51));
        }
    }

    public final Bitmap p0(qo6 qo6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(cm.M(62.0f), cm.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, cm.M(62.0f), cm.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                ld0 ld0Var = new ld0((f6c) null);
                TLRPC.User user = qo6Var.c;
                if (user != null) {
                    ld0Var.q(user);
                } else {
                    TLRPC.Chat chat = qo6Var.d;
                    if (chat != null) {
                        ld0Var.p(chat);
                    }
                }
                canvas.translate(cm.M(6.0f), cm.M(6.0f));
                ld0Var.setBounds(0, 0, cm.M(50.0f), cm.M(50.0f));
                ld0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = qo6Var.h;
                Bitmap m = (imageReceiver == null || !imageReceiver.B()) ? null : qo6Var.h.m();
                if (m != null && !m.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(m, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = cm.M(50.0f) / m.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(cm.M(6.0f), cm.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(cm.M(6.0f), cm.M(6.0f), cm.M(56.0f), cm.M(56.0f));
                    canvas.drawRoundRect(rectF, cm.M(25.0f), cm.M(25.0f), paint);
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
                pj4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean q0() {
        return this instanceof gw1;
    }

    public final void r0(ArrayList arrayList) {
        zu5 onCreateLatLngBoundsBuilder = this.q0 ? ((ewe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((br4) onCreateLatLngBoundsBuilder).B(new ev5(geoPoint.lat, geoPoint._long));
                }
                j0(message);
                if (this.c.getVisibility() != 8 && ug7.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.H = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new g15((Object) this, (byte) 21)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.q0) {
                this.U.C0(0, cm.M(99.0f), null);
            }
            this.q0 = false;
            this.T.N(this.r0);
            if (this.M0.H3()) {
                try {
                    br4 br4Var = (br4) onCreateLatLngBoundsBuilder;
                    ev5 a = br4Var.d().a();
                    ev5 H0 = H0(a, 100.0d, 100.0d);
                    br4Var.B(H0(a, -100.0d, -100.0d));
                    br4Var.B(H0);
                    hb5 d = br4Var.d();
                    if (arrayList.size() > 1) {
                        try {
                            wu5 newCameraUpdateLatLngBounds = ((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(d, cm.M(113.0f));
                            this.J = newCameraUpdateLatLngBounds;
                            this.I.h(newCameraUpdateLatLngBounds);
                            this.J = null;
                        } catch (Exception e) {
                            pj4.g(e, true);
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
                qo6 qo6Var = (qo6) arrayList2.get(i2);
                ib5 ib5Var = qo6Var.e;
                if (ib5Var != null && (message = qo6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(ib5Var.a());
                }
            }
            boolean z4 = this.s0.f(getUserConfig().e()) != null;
            Location location = this.C0;
            if (location != null && !z4) {
                arrayList.add(new ev5(location.getLatitude(), this.C0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    zu5 onCreateLatLngBoundsBuilder = ((ewe) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        ev5 ev5Var = (ev5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((br4) onCreateLatLngBoundsBuilder).B(ev5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = ev5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = ev5Var.b;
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
                                pj4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            pj4.g(e, z2);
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
                        br4 br4Var = (br4) onCreateLatLngBoundsBuilder;
                        br4Var.B(new ev5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        br4Var.B(new ev5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.I.c(((ewe) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((br4) onCreateLatLngBoundsBuilder).d(), cm.M(60.0f)));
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
                    this.R0 = ny6.y(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.R0 = ny6.y(73.0f, measuredHeight, i);
                } else {
                    this.R0 = ny6.y(66.0f, measuredHeight, i);
                }
                oo6 oo6Var = this.U0;
                if (oo6Var != null && oo6Var.W(8) > 0) {
                    this.R0 -= cm.M(200.0f);
                }
                this.f0 = cm.M(100.0f) + (measuredHeight - this.R0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.S.getLayoutParams();
                layoutParams.height = cm.M(29.0f) + this.R0;
                this.S.setLayoutParams(layoutParams);
                this.T.P(this.R0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((gfa) ((pp2) this.K).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = w0();
                    jb5 jb5Var = this.I;
                    if (jb5Var != null) {
                        jb5Var.n(cm.M(70.0f), 0, cm.M(70.0f), v0());
                    }
                    ((gfa) ((pp2) this.K).b).setLayoutParams(layoutParams2);
                }
                this.T.f();
                if (!z) {
                    V0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.Y.g1(0, -cm.M(i2));
                V0(false);
                this.U.post(new jy1(this, i2, b2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final int v0() {
        return cm.M(10.0f) + this.k0 + this.f0;
    }

    public final int w0() {
        return cm.M(10.0f) + this.R0 + this.f0;
    }

    public final boolean x0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(ug7.B0(this.M0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            r0(arrayList);
        }
        if (gl3.y(this.p0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.p0));
            if (dg2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = ug7.B0(this.M0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new uy2(this, B0, (byte) 1));
        return arrayList != null;
    }

    public final UndoView y0() {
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
