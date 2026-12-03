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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class vg6 extends e implements as7 {
    public Location A0;
    public int B0;
    public gr2 C0;
    public g45 D0;
    public boolean E;
    public boolean E0;
    public h45 F;
    public ln5 F0;
    public nn5 G;
    public dg6 G0;
    public sn5 H;
    public TLRPC.TL_channelLocation H0;
    public nn5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public t87 J0;
    public float K;
    public boolean K0;
    public em4 L;
    public boolean L0;
    public double M;
    public rg6 M0;
    public boolean N;
    public final byte N0;
    public l29 O;
    public int O0;
    public b6 P;
    public pg6 P0;
    public lg6 Q;
    public eg6 Q0;
    public ru R;
    public og6 R0;
    public mc9 S;
    public h95 S0;
    public z52 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public v86 V;
    public boolean V0;
    public ira W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public gm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public ira d;
    public TextureView d0;
    public LinearLayout e;
    public jo6 e0;
    public ImageView f;
    public final RectF f0;
    public final Paint g0;
    public TextView h;
    public int h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;
    public long m0;
    public TextView n;
    public boolean n0;
    public final ArrayList o0;
    public final am6 p0;
    public long q0;
    public ira r;
    public boolean r0;
    public fk5 s;
    public AnimatorSet s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public boolean w;
    public boolean w0;
    public final UndoView[] x;
    public boolean x0;
    public boolean y;
    public boolean y0;
    public Location z0;

    /* JADX WARN: Multi-variable type inference failed */
    public vg6(int i) {
        super(null);
        this.x = new UndoView[2];
        this.a0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Paint();
        this.j0 = true;
        this.k0 = false;
        this.l0 = true;
        this.n0 = true;
        this.o0 = new ArrayList();
        this.p0 = new am6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (ol.q.x - a.getCurrentActionBarHeight()) - ol.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        ol.b0();
    }

    public static View l0(View view, Class cls) {
        if (cls.isInstance(view)) {
            return (View) cls.cast(view);
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View l0 = l0(viewGroup.getChildAt(i), cls);
            if (l0 != null) {
                return l0;
            }
        }
        return null;
    }

    public static vn5 z0(vn5 vn5Var, double d, double d2) {
        double d3 = vn5Var.a;
        return new vn5(d3 + Math.toDegrees(d / 6366198.0d), vn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        sn5 sn5Var = this.H;
        if (sn5Var == null || (gLSurfaceView = (GLSurfaceView) ((rn2) sn5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new x96(this, gLSurfaceView, (byte) 9));
        return true;
    }

    public final void B0(qg6 qg6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (qg6Var == null || (message = qg6Var.b) == null) {
            t87 t87Var = this.J0;
            if (t87Var != null) {
                TLRPC.GeoPoint geoPoint = t87Var.k.media.geo;
                d = geoPoint.lat;
                d2 = geoPoint._long;
            } else {
                TLRPC.GeoPoint geoPoint2 = this.H0.geo_point;
                d = geoPoint2.lat;
                d2 = geoPoint2._long;
            }
        } else {
            TLRPC.GeoPoint geoPoint3 = message.media.geo;
            d = geoPoint3.lat;
            d2 = geoPoint3._long;
        }
        boolean z = d21.a;
        org.telegram.messenger.a.q();
        if (this.z0 != null) {
            try {
                getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=%f,%f&daddr=%f,%f", Double.valueOf(this.z0.getLatitude()), Double.valueOf(this.z0.getLongitude()), Double.valueOf(d), Double.valueOf(d2)))));
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        try {
            getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.US, "http://maps.google.com/maps?saddr=&daddr=%f,%f", Double.valueOf(d), Double.valueOf(d2)))));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void C0(final boolean z) {
        if (this.M0 == null || j0() || getParentActivity() == null || this.z0 == null || !g0()) {
            return;
        }
        final TLRPC.User X1 = uh3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(qj.B(getParentActivity(), z, X1, new ij7() { // from class: gg6
            @Override // ij7
            public final void a(int i) {
                boolean z2 = z;
                vg6.this.w0(i, X1, z2);
            }
        }, null));
    }

    public final void D0() {
        SurfaceView surfaceView;
        if (this.e0 == null || this.H == null) {
            return;
        }
        TextureView textureView = this.d0;
        if ((textureView == null || !textureView.isAttachedToWindow()) && ((surfaceView = this.e0.d) == null || !surfaceView.isAttachedToWindow())) {
            eu euVar = (eu) ((rn2) this.H).b;
            TextureView textureView2 = (TextureView) l0(euVar, TextureView.class);
            this.d0 = textureView2;
            jo6 jo6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(euVar, SurfaceView.class) : null;
            if (jo6Var.d != surfaceView2) {
                jo6Var.d = surfaceView2;
                jo6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof sg6)) {
                    this.d0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener));
                }
            }
            P0();
        }
        TextureView textureView4 = this.d0;
        if (textureView4 == null) {
            this.e0.c();
            return;
        }
        TextureView.SurfaceTextureListener surfaceTextureListener2 = textureView4.getSurfaceTextureListener();
        if (surfaceTextureListener2 instanceof sg6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new sg6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        qg6 qg6Var = (qg6) this.p0.f(getUserConfig().e());
        ih6 h = getLocationController().h(this.m0);
        if (qg6Var != null && h != null && qg6Var.b.id == h.b) {
            vn5 vn5Var = new vn5(location.getLatitude(), location.getLongitude());
            qg6Var.e.b(vn5Var);
            g45 g45Var = qg6Var.f;
            if (g45Var != null) {
                g45Var.b(vn5Var);
            }
            if (this.q0 == qg6Var.a) {
                this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            vn5 vn5Var2 = new vn5(location.getLatitude(), location.getLongitude());
            lg6 lg6Var = this.Q;
            if (lg6Var != null) {
                lg6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(vn5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(vn5Var2, this.F.e() - 4.0f));
                }
            }
        } else {
            this.Q.M(this.z0);
        }
        l29 l29Var = this.O;
        if (l29Var != null) {
            l29Var.c(true);
        }
        em4 em4Var = this.L;
        if (em4Var != null) {
            double latitude = this.z0.getLatitude();
            double longitude = this.z0.getLongitude();
            mj2 mj2Var = (mj2) em4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            mj2Var.getClass();
            try {
                wxe wxeVar = (wxe) mj2Var.a;
                Parcel R = wxeVar.R();
                csd.b(R, latLng);
                wxeVar.V(R, 3);
            } catch (RemoteException e) {
                h7d.k(e);
                return;
            }
        }
        gr2 gr2Var = this.C0;
        if (gr2Var != null) {
            gr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        gm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(i0e.l(getResourceProvider()));
        c.s(ol.M(23.0f));
        c.r(ol.M(6.0f));
        view.setBackground(c);
        e5f.a(view);
    }

    public final void G0(t87 t87Var) {
        this.J0 = t87Var;
        this.m0 = t87.B0(t87Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(qg6 qg6Var) {
        if (qg6Var.h == null) {
            TLRPC.User user = qg6Var.c;
            TLRPC.Chat chat = qg6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            oc0 oc0Var = new oc0((stb) null);
            if (user != null) {
                oc0Var.q(user);
            } else {
                oc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new x54(this, qg6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, oc0Var, null);
            qg6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = ol.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = ol.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = jh6.e(this.z0);
        int i3 = tL_messageMediaGeoLive.flags;
        tL_messageMediaGeoLive.period = i;
        tL_messageMediaGeoLive.proximity_notification_radius = i2;
        tL_messageMediaGeoLive.flags = i3 | 9;
        this.M0.b(tL_messageMediaGeoLive, this.N0, true, 0, 0L);
        if (i2 <= 0) {
            finishFragment();
            return;
        }
        this.O.M = true;
        this.c.setImageResource(R.drawable.msg_location_alert2);
        l29 l29Var = this.O;
        if (l29Var != null) {
            l29Var.a();
        }
        r0().k(0L, 24, Integer.valueOf(i2), user, null, null);
    }

    public final void J0(boolean z, boolean z2) {
        Boolean bool = this.W0;
        if (bool == null || bool.booleanValue() != z) {
            this.W0 = Boolean.valueOf(z);
            TextView textView = this.b;
            if (z2) {
                textView.setVisibility(0);
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(j63.h).setDuration(420L).withEndAction(new xgc((byte) 24, this, z)).start();
            } else {
                textView.setVisibility(z ? 0 : 8);
                this.b.setAlpha(z ? 1.0f : 0.0f);
                this.b.setScaleX(z ? 1.0f : 0.7f);
                this.b.setScaleY(z ? 1.0f : 0.7f);
            }
        }
    }

    public final void K0() {
        if (this.F == null || !this.y0) {
            return;
        }
        gr2 gr2Var = this.C0;
        if (gr2Var == null) {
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
                gr2Var = new gr2(new dg6(this, (byte) 3));
                this.C0 = gr2Var;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        gr2Var.a(this.z0);
        gr2 gr2Var2 = this.C0;
        if (gr2Var2.f) {
            return;
        }
        try {
            if (gr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                gr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                gr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    gr2Var2.d = gr2Var2.b.getDefaultSensor(1);
                    gr2Var2.e = gr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = gr2Var2.c;
            if (sensor != null) {
                gr2Var2.b.registerListener(gr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = gr2Var2.d;
                if (sensor2 == null || gr2Var2.e == null) {
                    return;
                }
                gr2Var2.b.registerListener(gr2Var2, sensor2, 1);
                gr2Var2.b.registerListener(gr2Var2, gr2Var2.e, 1);
            }
            gr2Var2.f = true;
            gr2Var2.I = 0L;
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            ln5 onCreateLocationRequest = ((no3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((d45) onCreateLocationRequest).c();
            ((d45) this.F0).b();
            ((d45) this.F0).a();
            this.G0 = new dg6(this, (byte) 2);
        }
        try {
            ((no3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void M0() {
        gr2 gr2Var = this.C0;
        if (gr2Var == null || !gr2Var.f) {
            return;
        }
        gr2Var.f = false;
        gr2Var.x = false;
        try {
            gr2Var.b.unregisterListener(gr2Var);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void N0(boolean z) {
        int i;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        pd9 L = this.R.L(0);
        if (L != null) {
            i = (int) L.a.getY();
            i2 = Math.min(i, 0) + this.O0;
            this.b0 = (this.O0 + i) - this.h0;
        } else {
            i = -this.P.getMeasuredHeight();
            this.b0 = -ol.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            sn5 sn5Var = this.H;
            if (i2 <= 0) {
                if (((eu) ((rn2) sn5Var).b).getVisibility() == 0) {
                    ((eu) ((rn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((eu) ((rn2) sn5Var).b).getVisibility() == 4) {
                ((eu) ((rn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((eu) ((rn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((ny6.x(53.0f, i2 - this.h0, ol.M(46.0f) + ch0.h(this.mSystemInsets.b)) - ol.M(7.0f)) / ol.M(48.0f));
                FrameLayout frameLayout2 = this.X;
                frameLayout2.setAlpha(l);
                frameLayout2.setVisibility(l > 0.0f ? 0 : 4);
                FrameLayout frameLayout3 = this.Y;
                frameLayout3.setAlpha(l);
                frameLayout3.setVisibility(l > 0.0f ? 0 : 4);
                P0();
            }
            View view = this.U;
            if (view != null) {
                int M = ((i2 / 2) + (i3 - ol.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((eu) ((rn2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            h45 h45Var = this.F;
            if (h45Var != null) {
                h45Var.n(ol.M(70.0f), 0, ol.M(70.0f), o0());
            }
            ((eu) ((rn2) this.H).b).setLayoutParams(layoutParams);
        }
    }

    public final void O0() {
        if (!this.u0) {
            this.e.setVisibility(8);
            return;
        }
        boolean z = this.w0;
        mc9 mc9Var = this.S;
        if (!z) {
            mc9Var.setEmptyView(this.e);
            return;
        }
        mc9Var.setEmptyView(null);
        this.e.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void P0() {
        sn5 sn5Var;
        b6 b6Var;
        jo6 jo6Var = this.e0;
        if (jo6Var == null || (sn5Var = this.H) == null) {
            return;
        }
        eu euVar = (eu) ((rn2) sn5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && euVar.getParent() != null && euVar.getVisibility() == 0;
        if (jo6Var.g != z) {
            jo6Var.g = z;
            if (z) {
                jo6Var.c();
            } else {
                jo6Var.f();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        gr2 gr2Var = this.C0;
        boolean z2 = gr2Var != null && gr2Var.H;
        try {
            g45 g45Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (g45Var == null) {
                gj4 gj4Var = (gj4) ((raf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((dp6) gj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                dp6 dp6Var = (dp6) gj4Var.b;
                dp6Var.r = true;
                dp6Var.e = 0.5f;
                dp6Var.f = 0.5f;
                dp6Var.d = xzd.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(gj4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                cp6 cp6Var = g45Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                cp6Var.getClass();
                try {
                    zsf zsfVar = (zsf) cp6Var.a;
                    Parcel R = zsfVar.R();
                    csd.b(R, latLng);
                    zsfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new pr2(e);
                }
            }
            g45 g45Var2 = this.D0;
            if (g45Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    g45Var2.a.a(xzd.b(i));
                    this.E0 = z2;
                }
                this.D0.c(z2 ? this.C0.G : 0.0f);
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void R0() {
        TLRPC.MessageMedia messageMedia;
        int i;
        if (this.b == null) {
            return;
        }
        if (this.r0) {
            J0(false, true);
            m0();
            return;
        }
        int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.Message message = ((qg6) arrayList.get(i3)).b;
            if (message != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                i2++;
            }
        }
        boolean z = this.p0.f(getUserConfig().e()) != null;
        if (this.z0 != null && !z) {
            i2++;
        }
        J0(i2 >= 2, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.A6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.n5));
        hashSet.add(Integer.valueOf(xtb.a7));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.Ji));
        hashSet.add(Integer.valueOf(xtb.fj));
        hashSet.add(Integer.valueOf(xtb.ij));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.yj));
        hashSet.add(Integer.valueOf(xtb.wj));
        hashSet.add(Integer.valueOf(xtb.xj));
    }

    public final qg6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long B1 = t87.B1(message.from_id);
        am6 am6Var = this.p0;
        qg6 qg6Var = (qg6) am6Var.f(B1);
        if (qg6Var == null) {
            qg6Var = new qg6();
            qg6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                qg6Var.c = getMessagesController().X1(Long.valueOf(qg6Var.b.from_id.user_id));
                qg6Var.a = qg6Var.b.from_id.user_id;
            } else {
                long B0 = t87.B0(message);
                if (uh3.D(B0)) {
                    qg6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    qg6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                qg6Var.a = B0;
            }
            H0(qg6Var);
            try {
                gj4 gj4Var = (gj4) ((raf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                dp6 dp6Var = (dp6) gj4Var.b;
                dp6 dp6Var2 = (dp6) gj4Var.b;
                dp6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(qg6Var);
                if (i0 != null) {
                    dp6Var2.d = xzd.a(i0);
                    dp6Var2.e = 0.5f;
                    dp6Var2.f = 0.8010882f;
                    qg6Var.e = this.F.a(gj4Var);
                    if (!mhc.D(qg6Var.c)) {
                        gj4 gj4Var2 = (gj4) ((raf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((dp6) gj4Var2.b).a = new LatLng(d, d2);
                        dp6 dp6Var3 = (dp6) gj4Var2.b;
                        dp6Var3.r = true;
                        dp6Var3.e = 0.5f;
                        dp6Var3.f = 0.5f;
                        g45 a = this.F.a(gj4Var2);
                        qg6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            qg6Var.f.a.a(xzd.b(R.drawable.map_pin_cone2));
                            qg6Var.g = true;
                        } else {
                            a.c(0.0f);
                            qg6Var.f.a.a(xzd.b(R.drawable.map_pin_circle));
                            qg6Var.g = false;
                        }
                    }
                    this.o0.add(qg6Var);
                    am6Var.k(qg6Var.a, qg6Var);
                    ih6 h = getLocationController().h(this.m0);
                    if (qg6Var.a == getUserConfig().e() && h != null && qg6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        cp6 cp6Var = qg6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        cp6Var.getClass();
                        try {
                            zsf zsfVar = (zsf) cp6Var.a;
                            Parcel R = zsfVar.R();
                            csd.b(R, latLng);
                            zsfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new pr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        } else {
            qg6Var.b = message;
            cp6 cp6Var2 = qg6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            cp6Var2.getClass();
            try {
                zsf zsfVar2 = (zsf) cp6Var2.a;
                Parcel R2 = zsfVar2.R();
                csd.b(R2, latLng2);
                zsfVar2.V(R2, 3);
                if (this.q0 == qg6Var.a) {
                    this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
                }
            } catch (RemoteException e3) {
                h7d.k(e3);
                return null;
            }
        }
        l29 l29Var = this.O;
        if (l29Var != null) {
            l29Var.c(true);
        }
        R0();
        return qg6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0841, code lost:
    
        if (r33.H0 == null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0843, code lost:
    
        r0 = r33.H0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0845, code lost:
    
        if (r0 == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0847, code lost:
    
        r33.Q.P = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x084c, code lost:
    
        r0 = r33.J0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x084e, code lost:
    
        if (r0 == null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0850, code lost:
    
        r4 = r33.Q;
        r4.O = r0;
        r4.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x083d, code lost:
    
        if (r0.C3() != false) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x076d  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        boolean z;
        boolean z2;
        t87 t87Var;
        t87 t87Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        lg6 lg6Var = this.Q;
        if (lg6Var != null) {
            lg6Var.F();
        }
        z52 z52Var = this.T;
        if (z52Var != null) {
            z52Var.F();
        }
        if (this.H0 != null) {
            Location location = new Location("network");
            this.A0 = location;
            location.setLatitude(this.H0.geo_point.lat);
            this.A0.setLongitude(this.H0.geo_point._long);
        } else if (this.J0 != null) {
            Location location2 = new Location("network");
            this.A0 = location2;
            location2.setLatitude(this.J0.k.media.geo.lat);
            this.A0.setLongitude(this.J0.k.media.geo._long);
        }
        final byte b3 = 1;
        this.k0 = (getParentActivity() == null || getParentActivity().checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) ? false : true;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ro5 ro5Var = this.parentLayout;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new jg6(this));
        hra E = this.simpleActionBar.E();
        ira a = E.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, pf6.M0(2131748433, null));
        this.d.e(3, R.drawable.msg_satellite, pf6.M0(2131745663, null));
        this.d.e(4, R.drawable.msg_hybrid, pf6.M0(2131749021, null));
        this.d.setContentDescription(pf6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(pf6.M0(2131752177, null));
        } else {
            t87 t87Var3 = this.J0;
            if (t87Var3 == null) {
                this.simpleActionBar.setTitle(pf6.M0(2131745171, null));
                if (b5 != 4) {
                    ira a2 = E.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new o20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(pf6.M0(2131745551, null));
                    this.r.setContentDescription(pf6.M0(2131745551, null));
                }
            } else if (t87Var3.C3()) {
                this.simpleActionBar.setTitle(pf6.M0(2131753951, null));
                ira a3 = E.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, pf6.M0(2131750426, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(pf6.M0(2131752177, null));
                    } else {
                        this.simpleActionBar.setTitle(pf6.M0(2131745119, null));
                    }
                }
                if (b5 != 3) {
                    ira a4 = E.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, pf6.M0(2131747510, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, pf6.M0(2131745327, null));
                    }
                    this.W.setContentDescription(pf6.M0(2131754834, null));
                }
            }
        }
        FrameLayout tg6Var = new tg6(this, context);
        this.fragmentView = tg6Var;
        int i2 = xtb.h5;
        vub.h(i2, getResourceProvider(), tg6Var);
        this.h0 = ol.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new yb1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, tye.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = tye.e(-1, -2, 83);
        e.bottomMargin = ol.M(1.0f) + ol.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            vub.X(textView, xtb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(ol.o());
            textView.setGravity(17);
            textView.setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
            this.simpleActionBar.addView(textView, tye.e(-2, 58, 1));
            textView.setText(pf6.M0(2131747509, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: zf6
                public final /* synthetic */ vg6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h45 h45Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    vg6 vg6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            vg6Var.q0 = -1L;
                            vg6Var.K0 = true;
                            if (vg6Var.m0()) {
                                vg6Var.r0 = true;
                                vg6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (vg6Var.getParentActivity() != null && vg6Var.z0 != null && vg6Var.g0() && vg6Var.F != null) {
                                fk5 fk5Var = vg6Var.s;
                                if (fk5Var != null) {
                                    fk5Var.f(true);
                                }
                                zg7.e1().edit().putInt("proximityhint", 3).commit();
                                ih6 h = vg6Var.getLocationController().h(vg6Var.m0);
                                if (vg6Var.y) {
                                    vg6Var.x[0].d(1, true);
                                }
                                byte b10 = 10;
                                if (h != null && h.f > 0) {
                                    vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    em4 em4Var = vg6Var.L;
                                    if (em4Var != null) {
                                        em4Var.A();
                                        vg6Var.L = null;
                                    }
                                    vg6Var.y = true;
                                    vg6Var.r0().k(0L, 25, 0, null, new eg6(vg6Var, b8), new x96(vg6Var, h, b10));
                                    break;
                                } else {
                                    em4 em4Var2 = vg6Var.L;
                                    byte b11 = 6;
                                    if (em4Var2 == null) {
                                        vg6Var.h0(500);
                                    } else {
                                        mj2 mj2Var = (mj2) em4Var2.b;
                                        mj2Var.getClass();
                                        try {
                                            wxe wxeVar = (wxe) mj2Var.a;
                                            Parcel Q = wxeVar.Q(wxeVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            vg6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            h7d.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = uh3.D(vg6Var.m0) ? vg6Var.getMessagesController().X1(Long.valueOf(vg6Var.m0)) : null;
                                    Activity parentActivity = vg6Var.getParentActivity();
                                    dg6 dg6Var = new dg6(vg6Var, b11);
                                    x54 x54Var = new x54(vg6Var, X1, (byte) 20);
                                    eg6 eg6Var = new eg6(vg6Var, b7);
                                    l29 l29Var = new l29(parentActivity);
                                    l29Var.a = null;
                                    l29Var.d = -1;
                                    l29Var.e = false;
                                    l29Var.f = false;
                                    l29Var.h = null;
                                    l29Var.n = new Rect();
                                    l29Var.x = true;
                                    l29Var.G = j63.h;
                                    l29Var.setWillNotDraw(false);
                                    l29Var.R = eg6Var;
                                    l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    vub.x(l29Var, mutate, xtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    l29Var.y = i3;
                                    h29 h29Var = new h29(l29Var.getContext());
                                    l29Var.w = h29Var;
                                    h29Var.setBackgroundDrawable(mutate);
                                    h29Var.setPadding(i3, (ol.M(8.0f) + rect.top) - 1, i3, 0);
                                    h29Var.setVisibility(4);
                                    l29Var.addView(h29Var, 0, tye.e(-1, -2, 80));
                                    pf6.l();
                                    l29Var.P = pf6.g0.booleanValue();
                                    l29Var.N = X1;
                                    l29Var.J = dg6Var;
                                    fv7 fv7Var = new fv7(parentActivity, null);
                                    l29Var.H = fv7Var;
                                    fv7Var.setTextOffset(ol.M(10.0f));
                                    fv7Var.setItemCount(5);
                                    fv7 fv7Var2 = new fv7(parentActivity, null);
                                    l29Var.I = fv7Var2;
                                    fv7Var2.setItemCount(5);
                                    fv7Var2.setTextOffset(-ol.M(10.0f));
                                    i29 i29Var = new i29(l29Var, parentActivity);
                                    l29Var.Q = i29Var;
                                    i29Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    i29Var.addView(frameLayout2, tye.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(pf6.M0(2131748499, null));
                                    jg4.w(textView2, xtb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new d12((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    i29Var.addView(linearLayout, tye.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    l29Var.L = textView3;
                                    j29 j29Var = new j29(parentActivity);
                                    l29Var.K = j29Var;
                                    linearLayout.addView(fv7Var, tye.l(0.5f, 0, es7.s4));
                                    fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                    fv7Var.setMinValue(0);
                                    fv7Var.setMaxValue(10);
                                    fv7Var.setWrapSelectorWheel(false);
                                    fv7Var.setTextOffset(ol.M(20.0f));
                                    g29 g29Var = new g29(l29Var, (byte) 1);
                                    fv7Var.setOnValueChangedListener(g29Var);
                                    fv7Var2.setMinValue(0);
                                    fv7Var2.setMaxValue(10);
                                    fv7Var2.setWrapSelectorWheel(false);
                                    fv7Var2.setTextOffset(-ol.M(20.0f));
                                    linearLayout.addView(fv7Var2, tye.l(0.5f, 0, es7.s4));
                                    fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                    fv7Var2.setOnValueChangedListener(g29Var);
                                    fv7Var.setValue(0);
                                    fv7Var2.setValue(6);
                                    i29Var.addView(frameLayout3, tye.t(-1, 48, 83, 16, 15, 16, 16));
                                    j29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                    j29Var.setGravity(17);
                                    vub.X(j29Var, xtb.Ji, null);
                                    j29Var.setTextSize(1, 14.0f);
                                    j29Var.setMaxLines(2);
                                    j29Var.setTypeface(ol.o());
                                    j29Var.setBackgroundDrawable(otb.f(xtb.Fi, 4.0f));
                                    frameLayout3.addView(j29Var, tye.c(48.0f, -1));
                                    j29Var.setOnClickListener(new rz5(l29Var, x54Var, (byte) 29));
                                    textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    vub.X(textView3, xtb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, tye.c(48.0f, -1));
                                    h29Var.addView(i29Var, tye.e(-1, -2, 51));
                                    vg6Var.O = l29Var;
                                    ((FrameLayout) vg6Var.fragmentView).addView(l29Var, tye.c(-1.0f, -1));
                                    l29 l29Var2 = vg6Var.O;
                                    l29Var2.r = false;
                                    AnimatorSet animatorSet = l29Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        l29Var2.s = null;
                                    }
                                    h29 h29Var2 = l29Var2.w;
                                    Point point = ol.q;
                                    h29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (l29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                    if (!l29Var2.r) {
                                        h29Var2.setVisibility(0);
                                        if (l29Var2.x) {
                                            l29Var2.setLayerType(2, null);
                                        }
                                        h29Var2.setTranslationY(h29Var2.getMeasuredHeight());
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        l29Var2.s = animatorSet2;
                                        animatorSet2.playTogether(ObjectAnimator.ofFloat(h29Var2, (Property<h29, Float>) View.TRANSLATION_Y, 0.0f));
                                        l29Var2.s.setDuration(400L);
                                        l29Var2.s.setStartDelay(20L);
                                        l29Var2.s.setInterpolator(l29Var2.G);
                                        l29Var2.s.addListener(new k29(l29Var2, b9));
                                        es7.e().k(99, 512);
                                        l29Var2.s.start();
                                    }
                                    l29Var2.c(true);
                                    break;
                                }
                            }
                            break;
                        case 2:
                            try {
                                TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                ve4.g(e3, true);
                                return;
                            }
                        default:
                            byte b12 = vg6Var.N0;
                            Activity parentActivity2 = vg6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (vg6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                    int i4 = xtb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                    SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747018, null));
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.U = T2;
                                    alertDialog$Builder.g(pf6.M0(2131747014, null), new dg6(vg6Var, b7));
                                    alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                    vg6Var.showDialog(pdVar);
                                    break;
                                }
                            } else if (vg6Var.g0() || b12 == 3) {
                                if ((vg6Var.J0 != null && b12 != 3) || vg6Var.H0 != null) {
                                    if (vg6Var.z0 != null && (h45Var = vg6Var.F) != null) {
                                        h45Var.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude()), vg6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (vg6Var.z0 != null && vg6Var.F != null) {
                                    ImageView imageView = vg6Var.a;
                                    int i5 = xtb.mj;
                                    vub.s(imageView, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    vg6Var.a.setTag(Integer.valueOf(i5));
                                    vg6Var.Q.L(null);
                                    vg6Var.K0 = false;
                                    vg6Var.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude())));
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        ura titleTextView = this.simpleActionBar.getTitleTextView();
        if (titleTextView != null) {
            gm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(i0e.l(getResourceProvider()));
            c.s(ol.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (ol.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(ol.M(18.0f), max, ol.M(18.0f), max);
        } else {
            i = 2;
        }
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        F0(imageView);
        this.a.setImageResource(R.drawable.msg_current_location);
        ImageView imageView2 = this.a;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView2.setScaleType(scaleType);
        ImageView imageView3 = this.a;
        int i3 = xtb.mj;
        stb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(pf6.M0(2131754826, null));
        this.Y.addView(this.a, tye.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: zf6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h45 h45Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                vg6 vg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        vg6Var.q0 = -1L;
                        vg6Var.K0 = true;
                        if (vg6Var.m0()) {
                            vg6Var.r0 = true;
                            vg6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vg6Var.getParentActivity() != null && vg6Var.z0 != null && vg6Var.g0() && vg6Var.F != null) {
                            fk5 fk5Var = vg6Var.s;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            zg7.e1().edit().putInt("proximityhint", 3).commit();
                            ih6 h = vg6Var.getLocationController().h(vg6Var.m0);
                            if (vg6Var.y) {
                                vg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                em4 em4Var = vg6Var.L;
                                if (em4Var != null) {
                                    em4Var.A();
                                    vg6Var.L = null;
                                }
                                vg6Var.y = true;
                                vg6Var.r0().k(0L, 25, 0, null, new eg6(vg6Var, b8), new x96(vg6Var, h, b10));
                                break;
                            } else {
                                em4 em4Var2 = vg6Var.L;
                                byte b11 = 6;
                                if (em4Var2 == null) {
                                    vg6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) em4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        wxe wxeVar = (wxe) mj2Var.a;
                                        Parcel Q = wxeVar.Q(wxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        h7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(vg6Var.m0) ? vg6Var.getMessagesController().X1(Long.valueOf(vg6Var.m0)) : null;
                                Activity parentActivity = vg6Var.getParentActivity();
                                dg6 dg6Var = new dg6(vg6Var, b11);
                                x54 x54Var = new x54(vg6Var, X1, (byte) 20);
                                eg6 eg6Var = new eg6(vg6Var, b7);
                                l29 l29Var = new l29(parentActivity);
                                l29Var.a = null;
                                l29Var.d = -1;
                                l29Var.e = false;
                                l29Var.f = false;
                                l29Var.h = null;
                                l29Var.n = new Rect();
                                l29Var.x = true;
                                l29Var.G = j63.h;
                                l29Var.setWillNotDraw(false);
                                l29Var.R = eg6Var;
                                l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                vub.x(l29Var, mutate, xtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                l29Var.y = i32;
                                h29 h29Var = new h29(l29Var.getContext());
                                l29Var.w = h29Var;
                                h29Var.setBackgroundDrawable(mutate);
                                h29Var.setPadding(i32, (ol.M(8.0f) + rect.top) - 1, i32, 0);
                                h29Var.setVisibility(4);
                                l29Var.addView(h29Var, 0, tye.e(-1, -2, 80));
                                pf6.l();
                                l29Var.P = pf6.g0.booleanValue();
                                l29Var.N = X1;
                                l29Var.J = dg6Var;
                                fv7 fv7Var = new fv7(parentActivity, null);
                                l29Var.H = fv7Var;
                                fv7Var.setTextOffset(ol.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(parentActivity, null);
                                l29Var.I = fv7Var2;
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-ol.M(10.0f));
                                i29 i29Var = new i29(l29Var, parentActivity);
                                l29Var.Q = i29Var;
                                i29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                i29Var.addView(frameLayout2, tye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(pf6.M0(2131748499, null));
                                jg4.w(textView2, xtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                i29Var.addView(linearLayout, tye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                l29Var.L = textView3;
                                j29 j29Var = new j29(parentActivity);
                                l29Var.K = j29Var;
                                linearLayout.addView(fv7Var, tye.l(0.5f, 0, es7.s4));
                                fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                fv7Var.setMinValue(0);
                                fv7Var.setMaxValue(10);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setTextOffset(ol.M(20.0f));
                                g29 g29Var = new g29(l29Var, (byte) 1);
                                fv7Var.setOnValueChangedListener(g29Var);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(10);
                                fv7Var2.setWrapSelectorWheel(false);
                                fv7Var2.setTextOffset(-ol.M(20.0f));
                                linearLayout.addView(fv7Var2, tye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                fv7Var2.setOnValueChangedListener(g29Var);
                                fv7Var.setValue(0);
                                fv7Var2.setValue(6);
                                i29Var.addView(frameLayout3, tye.t(-1, 48, 83, 16, 15, 16, 16));
                                j29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                j29Var.setGravity(17);
                                vub.X(j29Var, xtb.Ji, null);
                                j29Var.setTextSize(1, 14.0f);
                                j29Var.setMaxLines(2);
                                j29Var.setTypeface(ol.o());
                                j29Var.setBackgroundDrawable(otb.f(xtb.Fi, 4.0f));
                                frameLayout3.addView(j29Var, tye.c(48.0f, -1));
                                j29Var.setOnClickListener(new rz5(l29Var, x54Var, (byte) 29));
                                textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                textView3.setGravity(17);
                                vub.X(textView3, xtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, tye.c(48.0f, -1));
                                h29Var.addView(i29Var, tye.e(-1, -2, 51));
                                vg6Var.O = l29Var;
                                ((FrameLayout) vg6Var.fragmentView).addView(l29Var, tye.c(-1.0f, -1));
                                l29 l29Var2 = vg6Var.O;
                                l29Var2.r = false;
                                AnimatorSet animatorSet = l29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    l29Var2.s = null;
                                }
                                h29 h29Var2 = l29Var2.w;
                                Point point = ol.q;
                                h29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (l29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!l29Var2.r) {
                                    h29Var2.setVisibility(0);
                                    if (l29Var2.x) {
                                        l29Var2.setLayerType(2, null);
                                    }
                                    h29Var2.setTranslationY(h29Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    l29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(h29Var2, (Property<h29, Float>) View.TRANSLATION_Y, 0.0f));
                                    l29Var2.s.setDuration(400L);
                                    l29Var2.s.setStartDelay(20L);
                                    l29Var2.s.setInterpolator(l29Var2.G);
                                    l29Var2.s.addListener(new k29(l29Var2, b9));
                                    es7.e().k(99, 512);
                                    l29Var2.s.start();
                                }
                                l29Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = vg6Var.N0;
                        Activity parentActivity2 = vg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                int i4 = xtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747018, null));
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.U = T2;
                                alertDialog$Builder.g(pf6.M0(2131747014, null), new dg6(vg6Var, b7));
                                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                vg6Var.showDialog(pdVar);
                                break;
                            }
                        } else if (vg6Var.g0() || b12 == 3) {
                            if ((vg6Var.J0 != null && b12 != 3) || vg6Var.H0 != null) {
                                if (vg6Var.z0 != null && (h45Var = vg6Var.F) != null) {
                                    h45Var.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude()), vg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (vg6Var.z0 != null && vg6Var.F != null) {
                                ImageView imageView4 = vg6Var.a;
                                int i5 = xtb.mj;
                                vub.s(imageView4, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vg6Var.a.setTag(Integer.valueOf(i5));
                                vg6Var.Q.L(null);
                                vg6Var.K0 = false;
                                vg6Var.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        this.b = textView2;
        F0(textView2);
        this.b.setGravity(17);
        this.b.setTextSize(1, 15.0f);
        vub.X(this.b, xtb.Fi, this.resourceProvider);
        this.b.setTypeface(ol.o());
        this.b.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        this.b.setText(pf6.M0(2131748487, null));
        this.Y.addView(this.b, tye.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: zf6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h45 h45Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                vg6 vg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        vg6Var.q0 = -1L;
                        vg6Var.K0 = true;
                        if (vg6Var.m0()) {
                            vg6Var.r0 = true;
                            vg6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vg6Var.getParentActivity() != null && vg6Var.z0 != null && vg6Var.g0() && vg6Var.F != null) {
                            fk5 fk5Var = vg6Var.s;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            zg7.e1().edit().putInt("proximityhint", 3).commit();
                            ih6 h = vg6Var.getLocationController().h(vg6Var.m0);
                            if (vg6Var.y) {
                                vg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                em4 em4Var = vg6Var.L;
                                if (em4Var != null) {
                                    em4Var.A();
                                    vg6Var.L = null;
                                }
                                vg6Var.y = true;
                                vg6Var.r0().k(0L, 25, 0, null, new eg6(vg6Var, b8), new x96(vg6Var, h, b10));
                                break;
                            } else {
                                em4 em4Var2 = vg6Var.L;
                                byte b11 = 6;
                                if (em4Var2 == null) {
                                    vg6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) em4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        wxe wxeVar = (wxe) mj2Var.a;
                                        Parcel Q = wxeVar.Q(wxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        h7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(vg6Var.m0) ? vg6Var.getMessagesController().X1(Long.valueOf(vg6Var.m0)) : null;
                                Activity parentActivity = vg6Var.getParentActivity();
                                dg6 dg6Var = new dg6(vg6Var, b11);
                                x54 x54Var = new x54(vg6Var, X1, (byte) 20);
                                eg6 eg6Var = new eg6(vg6Var, b7);
                                l29 l29Var = new l29(parentActivity);
                                l29Var.a = null;
                                l29Var.d = -1;
                                l29Var.e = false;
                                l29Var.f = false;
                                l29Var.h = null;
                                l29Var.n = new Rect();
                                l29Var.x = true;
                                l29Var.G = j63.h;
                                l29Var.setWillNotDraw(false);
                                l29Var.R = eg6Var;
                                l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                vub.x(l29Var, mutate, xtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                l29Var.y = i32;
                                h29 h29Var = new h29(l29Var.getContext());
                                l29Var.w = h29Var;
                                h29Var.setBackgroundDrawable(mutate);
                                h29Var.setPadding(i32, (ol.M(8.0f) + rect.top) - 1, i32, 0);
                                h29Var.setVisibility(4);
                                l29Var.addView(h29Var, 0, tye.e(-1, -2, 80));
                                pf6.l();
                                l29Var.P = pf6.g0.booleanValue();
                                l29Var.N = X1;
                                l29Var.J = dg6Var;
                                fv7 fv7Var = new fv7(parentActivity, null);
                                l29Var.H = fv7Var;
                                fv7Var.setTextOffset(ol.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(parentActivity, null);
                                l29Var.I = fv7Var2;
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-ol.M(10.0f));
                                i29 i29Var = new i29(l29Var, parentActivity);
                                l29Var.Q = i29Var;
                                i29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                i29Var.addView(frameLayout2, tye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(pf6.M0(2131748499, null));
                                jg4.w(textView22, xtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                i29Var.addView(linearLayout, tye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                l29Var.L = textView3;
                                j29 j29Var = new j29(parentActivity);
                                l29Var.K = j29Var;
                                linearLayout.addView(fv7Var, tye.l(0.5f, 0, es7.s4));
                                fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                fv7Var.setMinValue(0);
                                fv7Var.setMaxValue(10);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setTextOffset(ol.M(20.0f));
                                g29 g29Var = new g29(l29Var, (byte) 1);
                                fv7Var.setOnValueChangedListener(g29Var);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(10);
                                fv7Var2.setWrapSelectorWheel(false);
                                fv7Var2.setTextOffset(-ol.M(20.0f));
                                linearLayout.addView(fv7Var2, tye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                fv7Var2.setOnValueChangedListener(g29Var);
                                fv7Var.setValue(0);
                                fv7Var2.setValue(6);
                                i29Var.addView(frameLayout3, tye.t(-1, 48, 83, 16, 15, 16, 16));
                                j29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                j29Var.setGravity(17);
                                vub.X(j29Var, xtb.Ji, null);
                                j29Var.setTextSize(1, 14.0f);
                                j29Var.setMaxLines(2);
                                j29Var.setTypeface(ol.o());
                                j29Var.setBackgroundDrawable(otb.f(xtb.Fi, 4.0f));
                                frameLayout3.addView(j29Var, tye.c(48.0f, -1));
                                j29Var.setOnClickListener(new rz5(l29Var, x54Var, (byte) 29));
                                textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                textView3.setGravity(17);
                                vub.X(textView3, xtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, tye.c(48.0f, -1));
                                h29Var.addView(i29Var, tye.e(-1, -2, 51));
                                vg6Var.O = l29Var;
                                ((FrameLayout) vg6Var.fragmentView).addView(l29Var, tye.c(-1.0f, -1));
                                l29 l29Var2 = vg6Var.O;
                                l29Var2.r = false;
                                AnimatorSet animatorSet = l29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    l29Var2.s = null;
                                }
                                h29 h29Var2 = l29Var2.w;
                                Point point = ol.q;
                                h29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (l29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!l29Var2.r) {
                                    h29Var2.setVisibility(0);
                                    if (l29Var2.x) {
                                        l29Var2.setLayerType(2, null);
                                    }
                                    h29Var2.setTranslationY(h29Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    l29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(h29Var2, (Property<h29, Float>) View.TRANSLATION_Y, 0.0f));
                                    l29Var2.s.setDuration(400L);
                                    l29Var2.s.setStartDelay(20L);
                                    l29Var2.s.setInterpolator(l29Var2.G);
                                    l29Var2.s.addListener(new k29(l29Var2, b9));
                                    es7.e().k(99, 512);
                                    l29Var2.s.start();
                                }
                                l29Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = vg6Var.N0;
                        Activity parentActivity2 = vg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                int i4 = xtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747018, null));
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.U = T2;
                                alertDialog$Builder.g(pf6.M0(2131747014, null), new dg6(vg6Var, b7));
                                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                vg6Var.showDialog(pdVar);
                                break;
                            }
                        } else if (vg6Var.g0() || b12 == 3) {
                            if ((vg6Var.J0 != null && b12 != 3) || vg6Var.H0 != null) {
                                if (vg6Var.z0 != null && (h45Var = vg6Var.F) != null) {
                                    h45Var.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude()), vg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (vg6Var.z0 != null && vg6Var.F != null) {
                                ImageView imageView4 = vg6Var.a;
                                int i5 = xtb.mj;
                                vub.s(imageView4, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vg6Var.a.setTag(Integer.valueOf(i5));
                                vg6Var.Q.L(null);
                                vg6Var.K0 = false;
                                vg6Var.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        J0(false, false);
        ImageView imageView4 = new ImageView(context);
        this.c = imageView4;
        F0(imageView4);
        vub.s(this.c, xtb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(pf6.M0(2131754842, null));
        this.X.addView(this.c, tye.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: zf6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h45 h45Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                vg6 vg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        vg6Var.q0 = -1L;
                        vg6Var.K0 = true;
                        if (vg6Var.m0()) {
                            vg6Var.r0 = true;
                            vg6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (vg6Var.getParentActivity() != null && vg6Var.z0 != null && vg6Var.g0() && vg6Var.F != null) {
                            fk5 fk5Var = vg6Var.s;
                            if (fk5Var != null) {
                                fk5Var.f(true);
                            }
                            zg7.e1().edit().putInt("proximityhint", 3).commit();
                            ih6 h = vg6Var.getLocationController().h(vg6Var.m0);
                            if (vg6Var.y) {
                                vg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                vg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                em4 em4Var = vg6Var.L;
                                if (em4Var != null) {
                                    em4Var.A();
                                    vg6Var.L = null;
                                }
                                vg6Var.y = true;
                                vg6Var.r0().k(0L, 25, 0, null, new eg6(vg6Var, b8), new x96(vg6Var, h, b10));
                                break;
                            } else {
                                em4 em4Var2 = vg6Var.L;
                                byte b11 = 6;
                                if (em4Var2 == null) {
                                    vg6Var.h0(500);
                                } else {
                                    mj2 mj2Var = (mj2) em4Var2.b;
                                    mj2Var.getClass();
                                    try {
                                        wxe wxeVar = (wxe) mj2Var.a;
                                        Parcel Q = wxeVar.Q(wxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        vg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        h7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = uh3.D(vg6Var.m0) ? vg6Var.getMessagesController().X1(Long.valueOf(vg6Var.m0)) : null;
                                Activity parentActivity = vg6Var.getParentActivity();
                                dg6 dg6Var = new dg6(vg6Var, b11);
                                x54 x54Var = new x54(vg6Var, X1, (byte) 20);
                                eg6 eg6Var = new eg6(vg6Var, b7);
                                l29 l29Var = new l29(parentActivity);
                                l29Var.a = null;
                                l29Var.d = -1;
                                l29Var.e = false;
                                l29Var.f = false;
                                l29Var.h = null;
                                l29Var.n = new Rect();
                                l29Var.x = true;
                                l29Var.G = j63.h;
                                l29Var.setWillNotDraw(false);
                                l29Var.R = eg6Var;
                                l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                vub.x(l29Var, mutate, xtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                l29Var.y = i32;
                                h29 h29Var = new h29(l29Var.getContext());
                                l29Var.w = h29Var;
                                h29Var.setBackgroundDrawable(mutate);
                                h29Var.setPadding(i32, (ol.M(8.0f) + rect.top) - 1, i32, 0);
                                h29Var.setVisibility(4);
                                l29Var.addView(h29Var, 0, tye.e(-1, -2, 80));
                                pf6.l();
                                l29Var.P = pf6.g0.booleanValue();
                                l29Var.N = X1;
                                l29Var.J = dg6Var;
                                fv7 fv7Var = new fv7(parentActivity, null);
                                l29Var.H = fv7Var;
                                fv7Var.setTextOffset(ol.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(parentActivity, null);
                                l29Var.I = fv7Var2;
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-ol.M(10.0f));
                                i29 i29Var = new i29(l29Var, parentActivity);
                                l29Var.Q = i29Var;
                                i29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                i29Var.addView(frameLayout2, tye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(pf6.M0(2131748499, null));
                                jg4.w(textView22, xtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, tye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new d12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                i29Var.addView(linearLayout, tye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                l29Var.L = textView3;
                                j29 j29Var = new j29(parentActivity);
                                l29Var.K = j29Var;
                                linearLayout.addView(fv7Var, tye.l(0.5f, 0, es7.s4));
                                fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                fv7Var.setMinValue(0);
                                fv7Var.setMaxValue(10);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setTextOffset(ol.M(20.0f));
                                g29 g29Var = new g29(l29Var, (byte) 1);
                                fv7Var.setOnValueChangedListener(g29Var);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(10);
                                fv7Var2.setWrapSelectorWheel(false);
                                fv7Var2.setTextOffset(-ol.M(20.0f));
                                linearLayout.addView(fv7Var2, tye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                fv7Var2.setOnValueChangedListener(g29Var);
                                fv7Var.setValue(0);
                                fv7Var2.setValue(6);
                                i29Var.addView(frameLayout3, tye.t(-1, 48, 83, 16, 15, 16, 16));
                                j29Var.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                j29Var.setGravity(17);
                                vub.X(j29Var, xtb.Ji, null);
                                j29Var.setTextSize(1, 14.0f);
                                j29Var.setMaxLines(2);
                                j29Var.setTypeface(ol.o());
                                j29Var.setBackgroundDrawable(otb.f(xtb.Fi, 4.0f));
                                frameLayout3.addView(j29Var, tye.c(48.0f, -1));
                                j29Var.setOnClickListener(new rz5(l29Var, x54Var, (byte) 29));
                                textView3.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                                textView3.setGravity(17);
                                vub.X(textView3, xtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, tye.c(48.0f, -1));
                                h29Var.addView(i29Var, tye.e(-1, -2, 51));
                                vg6Var.O = l29Var;
                                ((FrameLayout) vg6Var.fragmentView).addView(l29Var, tye.c(-1.0f, -1));
                                l29 l29Var2 = vg6Var.O;
                                l29Var2.r = false;
                                AnimatorSet animatorSet = l29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    l29Var2.s = null;
                                }
                                h29 h29Var2 = l29Var2.w;
                                Point point = ol.q;
                                h29Var2.measure(View.MeasureSpec.makeMeasureSpec(point.x + (l29Var2.y << 1), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
                                if (!l29Var2.r) {
                                    h29Var2.setVisibility(0);
                                    if (l29Var2.x) {
                                        l29Var2.setLayerType(2, null);
                                    }
                                    h29Var2.setTranslationY(h29Var2.getMeasuredHeight());
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    l29Var2.s = animatorSet2;
                                    animatorSet2.playTogether(ObjectAnimator.ofFloat(h29Var2, (Property<h29, Float>) View.TRANSLATION_Y, 0.0f));
                                    l29Var2.s.setDuration(400L);
                                    l29Var2.s.setStartDelay(20L);
                                    l29Var2.s.setInterpolator(l29Var2.G);
                                    l29Var2.s.addListener(new k29(l29Var2, b9));
                                    es7.e().k(99, 512);
                                    l29Var2.s.start();
                                }
                                l29Var2.c(true);
                                break;
                            }
                        }
                        break;
                    case 2:
                        try {
                            TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            vg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = vg6Var.N0;
                        Activity parentActivity2 = vg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (vg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vg6Var.getParentActivity());
                                int i4 = xtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, vg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, vg6Var.getResourceProvider());
                                SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747018, null));
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.U = T2;
                                alertDialog$Builder.g(pf6.M0(2131747014, null), new dg6(vg6Var, b7));
                                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                                vg6Var.showDialog(pdVar);
                                break;
                            }
                        } else if (vg6Var.g0() || b12 == 3) {
                            if ((vg6Var.J0 != null && b12 != 3) || vg6Var.H0 != null) {
                                if (vg6Var.z0 != null && (h45Var = vg6Var.F) != null) {
                                    h45Var.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude()), vg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (vg6Var.z0 != null && vg6Var.F != null) {
                                ImageView imageView42 = vg6Var.a;
                                int i5 = xtb.mj;
                                vub.s(imageView42, i5, vg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                vg6Var.a.setTag(Integer.valueOf(i5));
                                vg6Var.Q.L(null);
                                vg6Var.K0 = false;
                                vg6Var.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new vn5(vg6Var.z0.getLatitude(), vg6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = uh3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        t87 t87Var4 = this.J0;
        if (t87Var4 != null && t87Var4.C3()) {
            t87 t87Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = t87Var5.k;
            if (message2.date + t87.n1(message2).period > currentTime && (!ne2.T(M0) || M0.megagroup)) {
                ih6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (uh3.D(this.m0) && this.J0.Z0() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                fk5 fk5Var = new fk5(context, 1);
                this.s = fk5Var;
                fk5Var.setLayerType(i, null);
                fk5 fk5Var2 = this.s;
                fk5Var2.d = 4000L;
                fk5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, ol.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, tye.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, ol.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                tg6Var.addView(this.e, tye.c(-1.0f, -1));
                this.e.setOnTouchListener(new d12((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                vub.s(this.f, xtb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, tye.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = xtb.X5;
                vub.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(ol.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(pf6.M0(2131747897, null));
                TextView m = op8.m(this.e, this.h, tye.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                vub.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
                this.e.addView(this.n, tye.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new ru((byte) 25, context, (Object) this);
                gm0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                lm0 lm0Var = new lm0(getResourceProvider());
                lm0Var.e = new v00((byte) 21);
                lm0Var.f(-1, 553648127);
                lm0Var.e(0, 0);
                lm0Var.d(372454195, 0);
                float O = ol.O(8.0f);
                float f = -ol.O(0.6666667f);
                lm0Var.n = O;
                lm0Var.r = f;
                lm0Var.f = ol.O(0.55f);
                lm0Var.h = 0.0f;
                c2.q(lm0Var);
                c2.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
                c2.r(ol.M(12.0f));
                this.Z = c2;
                ru ruVar = this.R;
                long j = this.m0;
                stb resourceProvider2 = getResourceProvider();
                boolean z3 = this.w;
                if (b5 != 8) {
                    z = z3;
                    z2 = true;
                } else {
                    z = z3;
                    z2 = false;
                }
                lg6 lg6Var2 = new lg6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = lg6Var2;
                ruVar.setAdapter(lg6Var2);
                ru ruVar2 = this.R;
                v86 v86Var = new v86(1, false);
                this.V = v86Var;
                ruVar2.setLayoutManager(v86Var);
                if (this.T0 != null) {
                    this.S0 = new h95(context, this.resourceProvider);
                    og6 og6Var = new og6(this, context, new moa(this), this, new ng6(this), getResourceProvider());
                    this.R0 = og6Var;
                    vub.h(i2, getResourceProvider(), og6Var);
                    this.R0.addView(this.S0, tye.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    yd3 yd3Var = new yd3();
                    yd3Var.m = false;
                    yd3Var.C = false;
                    yd3Var.o(j63.h);
                    yd3Var.n(350L);
                    this.R.setItemAnimator(yd3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                tg6Var.addView(this.R, tye.e(-1, -1, 51));
                t87Var = this.J0;
                if (t87Var != null && (message = t87Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    lg6 lg6Var3 = this.Q;
                    lg6Var3.I = this.J0.k.media.address;
                    lg6Var3.Q();
                }
                this.R.setOnScrollListener(new ig6(this, b3));
                ((yd3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new x54(this, context, (byte) 18));
                this.R.setOnItemClickListener(new ac9(this) { // from class: cg6
                    public final /* synthetic */ vg6 b;

                    {
                        this.b = this;
                    }

                    @Override // ac9
                    public final void c(int i5, View view) {
                        t87 t87Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        vg6 vg6Var = this.b;
                        switch (b7) {
                            case 0:
                                vg6Var.q0 = -1L;
                                byte b8 = vg6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (t87Var6 = vg6Var.J0) != null && (!t87Var6.C3() || b8 == 6)) {
                                            h45 h45Var = vg6Var.F;
                                            if (h45Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                                                h45Var.b(((raf) j2).newCameraUpdateLatLngZoom(new vn5(geoPoint.lat, geoPoint._long), vg6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (vg6Var.M0 != null && vg6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = ol.c0(vg6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = ol.c0(vg6Var.A0.getLongitude());
                                                vg6Var.M0.b(tL_messageMediaGeo, vg6Var.N0, true, 0, 0L);
                                                vg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !vg6Var.getLocationController().i(vg6Var.m0) || vg6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !vg6Var.getLocationController().i(vg6Var.m0) || vg6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = vg6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof qg6) {
                                                            qg6 qg6Var = (qg6) I;
                                                            vg6Var.q0 = qg6Var.a;
                                                            if (vg6Var.r0) {
                                                                vg6Var.r0 = false;
                                                                vg6Var.R0();
                                                            }
                                                            vg6Var.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), vg6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        vg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, vg6Var.N0, true, 0, 0L);
                                                        vg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!vg6Var.getLocationController().i(vg6Var.m0)) {
                                                    vg6Var.C0(false);
                                                    break;
                                                } else {
                                                    vg6Var.getLocationController().k(vg6Var.m0);
                                                    vg6Var.Q.f();
                                                    vg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                vg6Var.C0(vg6Var.getLocationController().h(vg6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            vg6Var.getLocationController().k(vg6Var.m0);
                                            vg6Var.Q.f();
                                            vg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        h45 h45Var2 = vg6Var.F;
                                        if (h45Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = vg6Var.H0.geo_point;
                                            h45Var2.b(((raf) j3).newCameraUpdateLatLngZoom(new vn5(geoPoint2.lat, geoPoint2._long), vg6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vg6Var.Q.I(i5)) != null) {
                                    if (vg6Var.m0 != 0) {
                                        pd[] pdVarArr = {new pd(3, null, vg6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = vg6Var.getMessagesController().h1(-vg6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        pdVarArr[0].setOnCancelListener(new eu0(vg6Var, vg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new fa5(vg6Var, pdVarArr, tL_messageMediaVenue, b10)), b9));
                                        vg6Var.showDialog(pdVarArr[0]);
                                        break;
                                    } else {
                                        vg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        vg6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                vg6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                tg6Var.addView(this.P, tg6Var.indexOfChild(this.R), tye.e(-1, -1, 51));
                sn5 onCreateMapView = ((raf) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((eu) ((rn2) onCreateMapView).b).setAlpha(0.0f);
                sn5 sn5Var = this.H;
                rn2 rn2Var = (rn2) sn5Var;
                rn2Var.c = new dg6(this, b2);
                rn2Var.d = new dg6(this, b3);
                rn2Var.e = new eg6(this, (byte) 7);
                new Thread(new fg6(this, sn5Var, b3)).start();
                t87Var2 = this.J0;
                if (t87Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, tye.e(62, 76, 49));
                            af0 af0Var = new af0(context);
                            af0Var.setRoundRadius(ol.M(26.0f));
                            af0Var.g(M0, new oc0(M0));
                            frameLayout2.addView(af0Var, tye.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = jg4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, tye.e(28, 48, 49));
                            this.U = k;
                        }
                        mc9 mc9Var = new mc9(context, null);
                        this.S = mc9Var;
                        byte b7 = 8;
                        mc9Var.setVisibility(8);
                        this.S.setLayoutManager(new v86(1, false));
                        z52 z52Var2 = new z52(this, context, getResourceProvider(), b == 8);
                        this.T = z52Var2;
                        z52Var2.n = new dg6(this, b7);
                        tg6Var.addView(this.S, tye.e(-1, -1, 51));
                        this.S.setOnScrollListener(new ig6(this, b2));
                        this.S.setOnItemClickListener(new ac9(this) { // from class: cg6
                            public final /* synthetic */ vg6 b;

                            {
                                this.b = this;
                            }

                            @Override // ac9
                            public final void c(int i5, View view) {
                                t87 t87Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                vg6 vg6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        vg6Var.q0 = -1L;
                                        byte b8 = vg6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (t87Var6 = vg6Var.J0) != null && (!t87Var6.C3() || b8 == 6)) {
                                                    h45 h45Var = vg6Var.F;
                                                    if (h45Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                                                        h45Var.b(((raf) j2).newCameraUpdateLatLngZoom(new vn5(geoPoint.lat, geoPoint._long), vg6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (vg6Var.M0 != null && vg6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = ol.c0(vg6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = ol.c0(vg6Var.A0.getLongitude());
                                                        vg6Var.M0.b(tL_messageMediaGeo, vg6Var.N0, true, 0, 0L);
                                                        vg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !vg6Var.getLocationController().i(vg6Var.m0) || vg6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !vg6Var.getLocationController().i(vg6Var.m0) || vg6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = vg6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof qg6) {
                                                                    qg6 qg6Var = (qg6) I;
                                                                    vg6Var.q0 = qg6Var.a;
                                                                    if (vg6Var.r0) {
                                                                        vg6Var.r0 = false;
                                                                        vg6Var.R0();
                                                                    }
                                                                    vg6Var.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), vg6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                vg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, vg6Var.N0, true, 0, 0L);
                                                                vg6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!vg6Var.getLocationController().i(vg6Var.m0)) {
                                                            vg6Var.C0(false);
                                                            break;
                                                        } else {
                                                            vg6Var.getLocationController().k(vg6Var.m0);
                                                            vg6Var.Q.f();
                                                            vg6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        vg6Var.C0(vg6Var.getLocationController().h(vg6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    vg6Var.getLocationController().k(vg6Var.m0);
                                                    vg6Var.Q.f();
                                                    vg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                h45 h45Var2 = vg6Var.F;
                                                if (h45Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = vg6Var.H0.geo_point;
                                                    h45Var2.b(((raf) j3).newCameraUpdateLatLngZoom(new vn5(geoPoint2.lat, geoPoint2._long), vg6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vg6Var.Q.I(i5)) != null) {
                                            if (vg6Var.m0 != 0) {
                                                pd[] pdVarArr = {new pd(3, null, vg6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = vg6Var.getMessagesController().h1(-vg6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                pdVarArr[0].setOnCancelListener(new eu0(vg6Var, vg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new fa5(vg6Var, pdVarArr, tL_messageMediaVenue, b10)), b9));
                                                vg6Var.showDialog(pdVarArr[0]);
                                                break;
                                            } else {
                                                vg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                vg6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        vg6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        t87 t87Var6 = this.J0;
                        if (t87Var6 != null && b == 6) {
                            lg6 lg6Var4 = this.Q;
                            lg6Var4.O = t87Var6;
                            lg6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(ol.M(10.0f));
                            undoViewArr[i5].setTranslationZ(ol.M(5.0f));
                            FrameLayout.LayoutParams d = tye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = ol.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = xtb.lj;
                            vub.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        ch0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        tg6Var.addView(this.navigationBarFadeView, tye.e(-1, 0, 80));
                        baseSimpleGlass.k(tg6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new js0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        mc9 mc9Var2 = this.S;
                        if (mc9Var2 != null) {
                            this.glassEngine.b(mc9Var2);
                        }
                        if (baseSimpleGlass.g != null && mka.f()) {
                            this.e0 = new jo6(new eg6(this, (byte) 2));
                        }
                        d0();
                        O0();
                        return this.fragmentView;
                    }
                    b = b5;
                }
            }
        }
        this.c.setVisibility(8);
        this.c.setImageResource(R.drawable.msg_location_alert);
        fk5 fk5Var3 = new fk5(context, 1);
        this.s = fk5Var3;
        fk5Var3.setLayerType(i, null);
        fk5 fk5Var22 = this.s;
        fk5Var22.d = 4000L;
        fk5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, ol.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, tye.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, ol.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        tg6Var.addView(this.e, tye.c(-1.0f, -1));
        this.e.setOnTouchListener(new d12((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        vub.s(this.f, xtb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, tye.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = xtb.X5;
        vub.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(ol.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(pf6.M0(2131747897, null));
        TextView m2 = op8.m(this.e, this.h, tye.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        vub.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
        this.e.addView(this.n, tye.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new ru((byte) 25, context, (Object) this);
        gm0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        lm0 lm0Var2 = new lm0(getResourceProvider());
        lm0Var2.e = new v00((byte) 21);
        lm0Var2.f(-1, 553648127);
        lm0Var2.e(0, 0);
        lm0Var2.d(372454195, 0);
        float O2 = ol.O(8.0f);
        float f2 = -ol.O(0.6666667f);
        lm0Var2.n = O2;
        lm0Var2.r = f2;
        lm0Var2.f = ol.O(0.55f);
        lm0Var2.h = 0.0f;
        c22.q(lm0Var2);
        c22.t(ol.M(29.0f), ol.M(29.0f), 0.0f, 0.0f);
        c22.r(ol.M(12.0f));
        this.Z = c22;
        ru ruVar3 = this.R;
        long j2 = this.m0;
        stb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        lg6 lg6Var22 = new lg6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = lg6Var22;
        ruVar3.setAdapter(lg6Var22);
        ru ruVar22 = this.R;
        v86 v86Var2 = new v86(1, false);
        this.V = v86Var2;
        ruVar22.setLayoutManager(v86Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        tg6Var.addView(this.R, tye.e(-1, -1, 51));
        t87Var = this.J0;
        if (t87Var != null) {
            lg6 lg6Var32 = this.Q;
            lg6Var32.I = this.J0.k.media.address;
            lg6Var32.Q();
        }
        this.R.setOnScrollListener(new ig6(this, b3));
        ((yd3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new x54(this, context, (byte) 18));
        this.R.setOnItemClickListener(new ac9(this) { // from class: cg6
            public final /* synthetic */ vg6 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i52, View view2) {
                t87 t87Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                vg6 vg6Var = this.b;
                switch (b72) {
                    case 0:
                        vg6Var.q0 = -1L;
                        byte b8 = vg6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (t87Var62 = vg6Var.J0) != null && (!t87Var62.C3() || b8 == 6)) {
                                    h45 h45Var = vg6Var.F;
                                    if (h45Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = vg6Var.J0.k.media.geo;
                                        h45Var.b(((raf) j22).newCameraUpdateLatLngZoom(new vn5(geoPoint.lat, geoPoint._long), vg6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (vg6Var.M0 != null && vg6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = ol.c0(vg6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = ol.c0(vg6Var.A0.getLongitude());
                                        vg6Var.M0.b(tL_messageMediaGeo, vg6Var.N0, true, 0, 0L);
                                        vg6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !vg6Var.getLocationController().i(vg6Var.m0) || vg6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !vg6Var.getLocationController().i(vg6Var.m0) || vg6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = vg6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof qg6) {
                                                    qg6 qg6Var = (qg6) I;
                                                    vg6Var.q0 = qg6Var.a;
                                                    if (vg6Var.r0) {
                                                        vg6Var.r0 = false;
                                                        vg6Var.R0();
                                                    }
                                                    vg6Var.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(qg6Var.e.a(), vg6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                vg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, vg6Var.N0, true, 0, 0L);
                                                vg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!vg6Var.getLocationController().i(vg6Var.m0)) {
                                            vg6Var.C0(false);
                                            break;
                                        } else {
                                            vg6Var.getLocationController().k(vg6Var.m0);
                                            vg6Var.Q.f();
                                            vg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        vg6Var.C0(vg6Var.getLocationController().h(vg6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    vg6Var.getLocationController().k(vg6Var.m0);
                                    vg6Var.Q.f();
                                    vg6Var.finishFragment();
                                    break;
                                }
                            } else {
                                h45 h45Var2 = vg6Var.F;
                                if (h45Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = vg6Var.H0.geo_point;
                                    h45Var2.b(((raf) j3).newCameraUpdateLatLngZoom(new vn5(geoPoint2.lat, geoPoint2._long), vg6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) vg6Var.Q.I(i52)) != null) {
                            if (vg6Var.m0 != 0) {
                                pd[] pdVarArr = {new pd(3, null, vg6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = vg6Var.getMessagesController().h1(-vg6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                pdVarArr[0].setOnCancelListener(new eu0(vg6Var, vg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new fa5(vg6Var, pdVarArr, tL_messageMediaVenue, b10)), b9));
                                vg6Var.showDialog(pdVarArr[0]);
                                break;
                            } else {
                                vg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                vg6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        vg6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        tg6Var.addView(this.P, tg6Var.indexOfChild(this.R), tye.e(-1, -1, 51));
        sn5 onCreateMapView2 = ((raf) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((eu) ((rn2) onCreateMapView2).b).setAlpha(0.0f);
        sn5 sn5Var2 = this.H;
        rn2 rn2Var2 = (rn2) sn5Var2;
        rn2Var2.c = new dg6(this, b2);
        rn2Var2.d = new dg6(this, b3);
        rn2Var2.e = new eg6(this, (byte) 7);
        new Thread(new fg6(this, sn5Var2, b3)).start();
        t87Var2 = this.J0;
        if (t87Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        fu5 fu5Var = this.mSystemInsets;
        int i = fu5Var.b;
        int i2 = fu5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = ch0.h(i) - ol.M(6.0f);
            if (layoutParams.topMargin != h) {
                layoutParams.topMargin = h;
                this.X.requestLayout();
            }
        }
        this.R.setClipToPadding(false);
        this.R.setPadding(0, 0, 0, i2);
        mc9 mc9Var = this.S;
        if (mc9Var != null) {
            mc9Var.setClipToPadding(false);
            ch0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lg6 lg6Var;
        lg6 lg6Var2;
        if (i == es7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == es7.y4) {
            this.k0 = false;
            lg6 lg6Var3 = this.Q;
            if (lg6Var3 != null) {
                lg6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == es7.z4) {
            this.k0 = true;
            lg6 lg6Var4 = this.Q;
            if (lg6Var4 != null) {
                lg6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == es7.G4) {
            lg6 lg6Var5 = this.Q;
            if (lg6Var5 != null) {
                lg6Var5.f();
            }
            R0();
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue() || ((Long) objArr[0]).longValue() != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList = (ArrayList) objArr[1];
            boolean z = false;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                t87 t87Var = (t87) arrayList.get(i3);
                boolean C3 = t87Var.C3();
                TLRPC.Message message = t87Var.k;
                if (C3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && uh3.D(t87.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    em4 em4Var = this.L;
                    if (em4Var != null) {
                        em4Var.A();
                        this.L = null;
                    }
                }
            }
            if (!z || (lg6Var2 = this.Q) == null) {
                return;
            }
            lg6Var2.N(this.o0);
            return;
        }
        if (i == es7.m0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (longValue != this.m0 || this.J0 == null) {
                return;
            }
            ArrayList arrayList2 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                t87 t87Var2 = (t87) arrayList2.get(i4);
                if (t87Var2.C3()) {
                    TLRPC.Message message2 = t87Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    qg6 qg6Var = (qg6) this.p0.f(peer != null ? t87.B1(peer) : t87.B0(message2));
                    if (qg6Var != null) {
                        ih6 h = getLocationController().h(longValue);
                        if (h == null || h.b != t87Var2.e1()) {
                            TLRPC.Message message3 = t87Var2.k;
                            qg6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            vn5 vn5Var = new vn5(geoPoint.lat, geoPoint._long);
                            qg6Var.e.b(vn5Var);
                            if (this.q0 == qg6Var.a) {
                                this.F.b(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(qg6Var.e.a()));
                            }
                            g45 g45Var = qg6Var.f;
                            if (g45Var != null) {
                                g45Var.a();
                                qg6Var.f.b(vn5Var);
                                int i5 = t87Var2.k.media.heading;
                                if (i5 != 0) {
                                    qg6Var.f.c(i5);
                                    if (!qg6Var.g) {
                                        qg6Var.f.a.a(xzd.b(R.drawable.map_pin_cone2));
                                        qg6Var.g = true;
                                    }
                                } else if (qg6Var.g) {
                                    qg6Var.f.c(0.0f);
                                    qg6Var.f.a.a(xzd.b(R.drawable.map_pin_circle));
                                    qg6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (lg6Var = this.Q) != null) {
                lg6Var.f();
                l29 l29Var = this.O;
                if (l29Var != null) {
                    l29Var.c(true);
                }
            }
            if (z2) {
                R0();
            }
        }
    }

    public final void e0(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        int i = xtb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        mc9 mc9Var = this.S;
        if (mc9Var != null && mc9Var.getVisibility() == 0) {
            mc9 mc9Var2 = this.S;
            rl0.a(mc9Var2, canvas, rectF, mc9Var2, viewGroup);
            return;
        }
        if (this.P.getVisibility() == 0) {
            canvas.save();
            canvas.translate(this.P.getX(), this.P.getY());
            canvas.clipRect(0.0f, 0.0f, this.P.getWidth(), viewGroup.getHeight() - this.P.getY());
            Drawable background = this.P.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            sn5 sn5Var = this.H;
            eu euVar = sn5Var != null ? (eu) ((rn2) sn5Var).b : null;
            if (euVar != null && euVar.getParent() == this.P && euVar.getVisibility() == 0 && euVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && zoc.c(this.d0, this.P, rectF2)) {
                    if (euVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (euVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(euVar.getX(), euVar.getY(), euVar.getX() + euVar.getWidth(), euVar.getY() + euVar.getHeight());
                    this.e0.a(canvas, rectF2, euVar.getAlpha());
                }
            }
            View view = this.U;
            if (view != null && view.getParent() != null && view.getVisibility() == 0 && view.getAlpha() > 0.0f) {
                canvas.save();
                canvas.translate(view.getX(), view.getY());
                view.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        if (this.R.getVisibility() == 0) {
            int M = ol.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            float f = M;
            if (rectF.top >= f) {
                return;
            }
            canvas.save();
            canvas.clipRect(0.0f, Math.min(rectF.top, f), viewGroup.getWidth(), f);
            if (this.b0 < M) {
                paint.setColor(getThemedColor(i));
                paint.setAlpha(es7.i3);
                canvas2 = canvas;
                canvas2.drawRect(0.0f, Math.max(this.b0, rectF.top), viewGroup.getWidth(), f, paint);
            } else {
                canvas2 = canvas;
            }
            ru ruVar = this.R;
            rl0.a(ruVar, canvas2, rectF, ruVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        gm0 gm0Var = this.Z;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        ru ruVar = this.R;
        if (ruVar != null) {
            ruVar.invalidate();
        }
        if (this.F != null) {
            int i = ol.B(getThemedColor(xtb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((raf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
                    em4 em4Var = this.L;
                    if (em4Var != null) {
                        em4Var.E(-1);
                        this.L.B(553648127);
                    }
                }
            } else if (z) {
                this.i0 = false;
                this.F.i(null);
                em4 em4Var2 = this.L;
                if (em4Var2 != null) {
                    em4Var2.E(-16777216);
                    this.L.B(TLObject.FLAG_29);
                }
            }
            D0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean finishFragment(boolean z) {
        if (A0()) {
            return false;
        }
        return super.finishFragment(z);
    }

    public final boolean g0() {
        if (j0()) {
            return false;
        }
        if (getParentActivity().getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
            try {
                if (!((LocationManager) org.telegram.messenger.a.b.getSystemService("location")).isProviderEnabled("gps")) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    int i = xtb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = pf6.M0(2131749293, null);
                    alertDialog$Builder.j(pf6.M0(2131751763, null), new dg6(this, (byte) 5));
                    alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                    showDialog(alertDialog$Builder.a);
                    return false;
                }
            } catch (Exception e) {
                ve4.g(e, true);
                return true;
            }
        }
        return true;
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
            arrayList.add(new xub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.wj));
            i++;
        }
        arrayList.add(new xub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h5));
        ira iraVar = this.r;
        arrayList.add(new xub(iraVar != null ? iraVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.j5));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.jj));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.kj));
        arrayList.add(new xub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.pj));
        arrayList.add(new xub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.ej));
        arrayList.add(new xub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.hj));
        arrayList.add(new xub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.dj));
        arrayList.add(new xub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.gj));
        arrayList.add(new xub(this.R, 196608, new Class[]{kh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (wub) null, xtb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        q7f wxeVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<zn5> asList = Arrays.asList(new yn5(), new xn5());
        on5 onCreateCircleOptions = ((raf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        oj2 oj2Var = (oj2) ((zo3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        oj2Var.getClass();
        oj2Var.a = latLng;
        double d = i;
        oj2 oj2Var2 = (oj2) ((zo3) onCreateCircleOptions).b;
        oj2Var2.b = d;
        if (s0()) {
            oj2Var2.d = -1771658281;
            oj2Var2.e = 476488663;
        } else {
            oj2Var2.d = -1774024971;
            oj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (zn5 zn5Var : asList) {
            if (zn5Var instanceof yn5) {
                arrayList.add(new x73(20.0f, (byte) 1));
            } else if (zn5Var instanceof xn5) {
                arrayList.add(new x73(20.0f, (byte) 0));
            }
        }
        oj2Var2.r = arrayList;
        oj2Var2.c = 2.0f;
        h45 h45Var = this.F;
        tp4 tp4Var = h45Var.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.b(R, oj2Var2);
            Parcel Q = jheVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = g3f.b;
            if (readStrongBinder == null) {
                wxeVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                wxeVar = queryLocalInterface instanceof q7f ? (q7f) queryLocalInterface : new wxe(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            mj2 mj2Var = new mj2(wxeVar);
            em4 em4Var = new em4(h45Var, mj2Var, z, (byte) 4);
            h45Var.c.put(mj2Var, em4Var);
            this.L = em4Var;
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final Bitmap i0(qg6 qg6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(ol.M(62.0f), ol.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, ol.M(62.0f), ol.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                oc0 oc0Var = new oc0((stb) null);
                TLRPC.User user = qg6Var.c;
                if (user != null) {
                    oc0Var.q(user);
                } else {
                    TLRPC.Chat chat = qg6Var.d;
                    if (chat != null) {
                        oc0Var.p(chat);
                    }
                }
                canvas.translate(ol.M(6.0f), ol.M(6.0f));
                oc0Var.setBounds(0, 0, ol.M(50.0f), ol.M(50.0f));
                oc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = qg6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : qg6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = ol.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(ol.M(6.0f), ol.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(ol.M(6.0f), ol.M(6.0f), ol.M(56.0f), ol.M(56.0f));
                    canvas.drawRoundRect(rectF, ol.M(25.0f), ol.M(25.0f), paint);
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
                ve4.g(th, true);
                return bitmap;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lo2.h(getThemedColor(xtb.d6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    public boolean j0() {
        return this instanceof iv1;
    }

    public final void k0(ArrayList arrayList) {
        qn5 onCreateLatLngBoundsBuilder = this.n0 ? ((raf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((nz3) onCreateLatLngBoundsBuilder).C(new vn5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && t87.B1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new ae5((Object) this, (byte) 14)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, ol.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.C3()) {
                try {
                    nz3 nz3Var = (nz3) onCreateLatLngBoundsBuilder;
                    vn5 a = nz3Var.z().a();
                    vn5 z0 = z0(a, 100.0d, 100.0d);
                    nz3Var.C(z0(a, -100.0d, -100.0d));
                    nz3Var.C(z0);
                    f45 z = nz3Var.z();
                    if (arrayList.size() > 1) {
                        try {
                            nn5 newCameraUpdateLatLngBounds = ((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(z, ol.M(113.0f));
                            this.G = newCameraUpdateLatLngBounds;
                            this.F.h(newCameraUpdateLatLngBounds);
                            this.G = null;
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean m0() {
        boolean z;
        boolean z2;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        int i;
        boolean z3 = false;
        if (this.F != null) {
            ArrayList arrayList = new ArrayList();
            int currentTime = getConnectionsManager() != null ? getConnectionsManager().getCurrentTime() : 0;
            ArrayList arrayList2 = this.o0;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                qg6 qg6Var = (qg6) arrayList2.get(i2);
                g45 g45Var = qg6Var.e;
                if (g45Var != null && (message = qg6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(g45Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new vn5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    qn5 onCreateLatLngBoundsBuilder = ((raf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        vn5 vn5Var = (vn5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((nz3) onCreateLatLngBoundsBuilder).C(vn5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = vn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = vn5Var.b;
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
                                ve4.g(e, z2);
                                return z;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            z2 = true;
                            ve4.g(e, z2);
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
                        nz3 nz3Var = (nz3) onCreateLatLngBoundsBuilder;
                        nz3Var.C(new vn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        nz3Var.C(new vn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((raf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((nz3) onCreateLatLngBoundsBuilder).z(), ol.M(60.0f)));
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    z = z3;
                }
            }
        }
        return false;
    }

    public final void n0(boolean z) {
        if (this.R != null) {
            int i = this.mSystemInsets.d;
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            if (measuredHeight != 0) {
                byte b = this.N0;
                if (b == 6) {
                    this.O0 = ny6.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = ny6.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = ny6.x(66.0f, measuredHeight, i);
                }
                og6 og6Var = this.R0;
                if (og6Var != null && og6Var.W(8) > 0) {
                    this.O0 -= ol.M(200.0f);
                }
                this.c0 = ol.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = ol.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((eu) ((rn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    h45 h45Var = this.F;
                    if (h45Var != null) {
                        h45Var.n(ol.M(70.0f), 0, ol.M(70.0f), o0());
                    }
                    ((eu) ((rn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -ol.M(i2));
                N0(false);
                this.R.post(new ix1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return ol.M(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        l29 l29Var = this.O;
        if (l29Var == null) {
            sn5 sn5Var = this.H;
            if (sn5Var == null || ((GLSurfaceView) ((rn2) sn5Var).f) == null || this.J) {
                return super.onBackPressed(z);
            }
            if (z) {
                A0();
            }
        } else if (z) {
            l29Var.a();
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
        getNotificationCenter().b(this, es7.s);
        es7.e().b(this, es7.y4);
        es7.e().b(this, es7.z4);
        es7.e().b(this, es7.G4);
        t87 t87Var = this.J0;
        if (t87Var != null && t87Var.C3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, es7.m0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jo6 jo6Var = this.e0;
        if (jo6Var != null) {
            jo6Var.i = true;
            jo6Var.g = false;
            jo6Var.f();
            jo6Var.d = null;
            jo6Var.e = null;
            jo6Var.f = null;
        }
        es7.e().n(this, es7.y4);
        es7.e().n(this, es7.z4);
        es7.e().n(this, es7.G4);
        getNotificationCenter().n(this, es7.s);
        getNotificationCenter().n(this, 1);
        getNotificationCenter().n(this, es7.m0);
        M0();
        if (this.G0 != null) {
            try {
                ((no3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            sn5 sn5Var = this.H;
            if (sn5Var != null) {
                ((rn2) sn5Var).y();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        lg6 lg6Var = this.Q;
        if (lg6Var != null) {
            lg6Var.F();
        }
        z52 z52Var = this.T;
        if (z52Var != null) {
            z52Var.F();
        }
        eg6 eg6Var = this.Q0;
        if (eg6Var != null) {
            ol.r(eg6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qg6 qg6Var = (qg6) arrayList.get(i);
            ImageReceiver imageReceiver = qg6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                qg6Var.h = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onLowMemory() {
        ys9 ys9Var;
        super.onLowMemory();
        sn5 sn5Var = this.H;
        if (sn5Var == null || !this.x0 || (ys9Var = (ys9) ((o3c) ((eu) ((rn2) sn5Var).b).b).b) == null) {
            return;
        }
        try {
            s7f s7fVar = (s7f) ys9Var.c;
            s7fVar.V(s7fVar.R(), 6);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        sn5 sn5Var = this.H;
        if (sn5Var != null && this.x0) {
            try {
                ((rn2) sn5Var).z();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.y0 = false;
        M0();
        if (this.G0 != null) {
            try {
                ((no3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        P0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        Activity parentActivity;
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
        ol.z2(getParentActivity(), this.classGuid);
        sn5 sn5Var = this.H;
        if (sn5Var != null && this.x0) {
            try {
                ((rn2) sn5Var).A();
            } catch (Throwable th) {
                ve4.g(th, true);
            }
        }
        this.y0 = true;
        K0();
        L0();
        D0();
        n0(true);
        if (j0()) {
            this.t0 = false;
        } else if (this.t0 && (parentActivity = getParentActivity()) != null) {
            this.t0 = false;
            if (parentActivity.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                parentActivity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
            }
        }
        eg6 eg6Var = this.Q0;
        if (eg6Var != null) {
            ol.r(eg6Var);
            ol.e3(this.Q0, 5000L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            ira iraVar = this.r;
            if (iraVar == null || iraVar.getSearchField() == null) {
                return;
            }
            this.r.getSearchField().setCursorColor(getThemedColor(xtb.j5));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        try {
            if (((eu) ((rn2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((eu) ((rn2) this.H).b).getParent()).removeView((eu) ((rn2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((eu) ((rn2) this.H).b, 0, tye.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((eu) ((rn2) this.H).b, 0, tye.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return ol.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(t87.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            k0(arrayList);
        }
        if (uh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (ne2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = t87.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new vw2(this, B0, (byte) 1));
        return arrayList != null;
    }

    public final UndoView r0() {
        UndoView[] undoViewArr = this.x;
        if (undoViewArr[0].getVisibility() == 0) {
            UndoView undoView = undoViewArr[0];
            undoViewArr[0] = undoViewArr[1];
            undoViewArr[1] = undoView;
            undoView.d(2, true);
            this.P.removeView(undoViewArr[0]);
            this.P.addView(undoViewArr[0]);
        }
        return undoViewArr[0];
    }

    public final boolean s0() {
        return (getResourceProvider() == null && xtb.I.o()) || ol.B(getThemedColor(xtb.d6)) < 0.721f;
    }

    public final /* synthetic */ void t0(int i) {
        float e;
        float f;
        TLRPC.TL_messageMediaVenue H = this.T.H(i);
        if (H == null || H.icon == null || this.F == null) {
            return;
        }
        this.K0 = true;
        this.simpleActionBar.w(true);
        boolean equals = "pin".equals(H.icon);
        h45 h45Var = this.F;
        if (equals) {
            e = h45Var.e();
            f = 4.0f;
        } else {
            e = h45Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        h45 h45Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        h45Var2.b(((raf) j).newCameraUpdateLatLngZoom(new vn5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        eg6 eg6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (eg6Var = this.Q0) == null) {
            return;
        }
        ol.e3(eg6Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final /* synthetic */ void v0() {
        this.glassEngine.g();
    }

    public final void w0(int i, TLRPC.User user, boolean z) {
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        if (!z) {
            I0(i, 0, user);
            return;
        }
        ih6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = jh6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = ol.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = ol.c0(location.getLongitude());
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
            inputMedia.heading = jh6.e(location);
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
            t87 t87Var = h.h;
            if (t87Var != null && (message = t87Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().s1(h.h.k, null, null, true);
            }
            getConnectionsManager().sendRequest(tL_messages_editMessage, null);
            es7.e().k(es7.G4, new Object[0]);
        }
    }

    public final /* synthetic */ void x0() {
        this.glassEngine.g();
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void y0() {
        SharedPreferences e1;
        int i;
        ImageView imageView = this.c;
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = zg7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (uh3.D(this.m0)) {
            this.s.u(pf6.a0("ProximityTooltioUser", null, 2131746326, mhc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(pf6.M0(2131746327, null));
        }
        this.s.w();
    }
}
