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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class wg6 extends e implements as7 {
    public Location A0;
    public int B0;
    public hr2 C0;
    public h45 D0;
    public boolean E;
    public boolean E0;
    public i45 F;
    public mn5 F0;
    public on5 G;
    public eg6 G0;
    public tn5 H;
    public TLRPC.TL_channelLocation H0;
    public on5 I;
    public TLRPC.TL_channelLocation I0;
    public boolean J;
    public u87 J0;
    public float K;
    public boolean K0;
    public em4 L;
    public boolean L0;
    public double M;
    public sg6 M0;
    public boolean N;
    public final byte N0;
    public l29 O;
    public int O0;
    public b6 P;
    public qg6 P0;
    public mg6 Q;
    public fg6 Q0;
    public su R;
    public pg6 R0;
    public mc9 S;
    public i95 S0;
    public a62 T;
    public TL_stories.MediaArea T0;
    public View U;
    public boolean U0;
    public w86 V;
    public boolean V0;
    public ira W;
    public Boolean W0;
    public FrameLayout X;
    public FrameLayout Y;
    public hm0 Z;
    public ImageView a;
    public final RectF a0;
    public TextView b;
    public int b0;
    public ImageView c;
    public int c0;
    public ira d;
    public TextureView d0;
    public LinearLayout e;
    public ko6 e0;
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
    public final bm6 p0;
    public long q0;
    public ira r;
    public boolean r0;
    public gk5 s;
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
    public wg6(int i) {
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
        this.p0 = new bm6();
        this.q0 = -1L;
        this.t0 = true;
        this.O0 = (pl.q.x - a.getCurrentActionBarHeight()) - pl.M(66.0f);
        this.V0 = true;
        this.N0 = i;
        pl.b0();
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

    public static wn5 z0(wn5 wn5Var, double d, double d2) {
        double d3 = wn5Var.a;
        return new wn5(d3 + Math.toDegrees(d / 6366198.0d), wn5Var.b + Math.toDegrees(d2 / (Math.cos(Math.toRadians(d3)) * 6366198.0d)));
    }

    public final boolean A0() {
        GLSurfaceView gLSurfaceView;
        tn5 tn5Var = this.H;
        if (tn5Var == null || (gLSurfaceView = (GLSurfaceView) ((sn2) tn5Var).f) == null || this.J) {
            return false;
        }
        gLSurfaceView.queueEvent(new y96(this, gLSurfaceView, (byte) 9));
        return true;
    }

    public final void B0(rg6 rg6Var) {
        double d;
        double d2;
        TLRPC.Message message;
        if (rg6Var == null || (message = rg6Var.b) == null) {
            u87 u87Var = this.J0;
            if (u87Var != null) {
                TLRPC.GeoPoint geoPoint = u87Var.k.media.geo;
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
        boolean z = e21.a;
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
        final TLRPC.User X1 = vh3.D(this.m0) ? getMessagesController().X1(Long.valueOf(this.m0)) : null;
        showDialog(rj.B(getParentActivity(), z, X1, new ij7() { // from class: hg6
            @Override // ij7
            public final void a(int i) {
                boolean z2 = z;
                wg6.this.w0(i, X1, z2);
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
            fu fuVar = (fu) ((sn2) this.H).b;
            TextureView textureView2 = (TextureView) l0(fuVar, TextureView.class);
            this.d0 = textureView2;
            ko6 ko6Var = this.e0;
            SurfaceView surfaceView2 = textureView2 == null ? (SurfaceView) l0(fuVar, SurfaceView.class) : null;
            if (ko6Var.d != surfaceView2) {
                ko6Var.d = surfaceView2;
                ko6Var.c();
            }
            TextureView textureView3 = this.d0;
            if (textureView3 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView3.getSurfaceTextureListener();
                if (!(surfaceTextureListener instanceof tg6)) {
                    this.d0.setSurfaceTextureListener(new tg6(this, surfaceTextureListener));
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
        if (surfaceTextureListener2 instanceof tg6) {
            return;
        }
        this.d0.setSurfaceTextureListener(new tg6(this, surfaceTextureListener2));
    }

    public final void E0(Location location) {
        if (location == null) {
            return;
        }
        this.z0 = new Location(location);
        rg6 rg6Var = (rg6) this.p0.f(getUserConfig().e());
        jh6 h = getLocationController().h(this.m0);
        if (rg6Var != null && h != null && rg6Var.b.id == h.b) {
            wn5 wn5Var = new wn5(location.getLatitude(), location.getLongitude());
            rg6Var.e.b(wn5Var);
            h45 h45Var = rg6Var.f;
            if (h45Var != null) {
                h45Var.b(wn5Var);
            }
            if (this.q0 == rg6Var.a) {
                this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(rg6Var.e.a()));
            }
        }
        if (this.J0 == null && this.H0 == null && this.F != null) {
            wn5 wn5Var2 = new wn5(location.getLatitude(), location.getLongitude());
            mg6 mg6Var = this.Q;
            if (mg6Var != null) {
                mg6Var.M(this.z0);
            }
            if (!this.K0) {
                this.A0 = new Location(location);
                if (this.L0) {
                    this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(wn5Var2));
                } else {
                    this.L0 = true;
                    this.F.h(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(wn5Var2, this.F.e() - 4.0f));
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
            nj2 nj2Var = (nj2) em4Var.b;
            LatLng latLng = new LatLng(latitude, longitude);
            nj2Var.getClass();
            try {
                vxe vxeVar = (vxe) nj2Var.a;
                Parcel R = vxeVar.R();
                bsd.b(R, latLng);
                vxeVar.V(R, 3);
            } catch (RemoteException e) {
                h7d.k(e);
                return;
            }
        }
        hr2 hr2Var = this.C0;
        if (hr2Var != null) {
            hr2Var.a(this.z0);
        }
        Q0(true);
        R0();
    }

    public final void F0(View view) {
        hm0 c = getBaseSimpleGlass().c.c(view, null, false);
        c.q(h0e.l(getResourceProvider()));
        c.s(pl.M(23.0f));
        c.r(pl.M(6.0f));
        view.setBackground(c);
        d5f.a(view);
    }

    public final void G0(u87 u87Var) {
        this.J0 = u87Var;
        this.m0 = u87.B0(u87Var.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(rg6 rg6Var) {
        if (rg6Var.h == null) {
            TLRPC.User user = rg6Var.c;
            TLRPC.Chat chat = rg6Var.d;
            if (user == null && chat == 0) {
                return;
            }
            pc0 pc0Var = new pc0((stb) null);
            if (user != null) {
                pc0Var.q(user);
            } else {
                pc0Var.p(chat);
            }
            ImageReceiver imageReceiver = new ImageReceiver(null);
            imageReceiver.d = this.currentAccount;
            imageReceiver.h1 = new y54(this, rg6Var, (byte) 19);
            imageReceiver.I();
            if (user == null) {
                user = chat;
            }
            imageReceiver.U(user, pc0Var, null);
            rg6Var.h = imageReceiver;
        }
    }

    public final void I0(int i, int i2, TLRPC.User user) {
        TLRPC.TL_messageMediaGeoLive tL_messageMediaGeoLive = new TLRPC.TL_messageMediaGeoLive();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeoLive.geo = tL_geoPoint;
        tL_geoPoint.lat = pl.c0(this.z0.getLatitude());
        tL_messageMediaGeoLive.geo._long = pl.c0(this.z0.getLongitude());
        tL_messageMediaGeoLive.heading = kh6.e(this.z0);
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
                this.b.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).setInterpolator(k63.h).setDuration(420L).withEndAction(new xgc((byte) 24, this, z)).start();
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
        hr2 hr2Var = this.C0;
        if (hr2Var == null) {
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
                hr2Var = new hr2(new eg6(this, (byte) 3));
                this.C0 = hr2Var;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        hr2Var.a(this.z0);
        hr2 hr2Var2 = this.C0;
        if (hr2Var2.f) {
            return;
        }
        try {
            if (hr2Var2.b == null) {
                SensorManager sensorManager2 = (SensorManager) org.telegram.messenger.a.b.getSystemService("sensor");
                hr2Var2.b = sensorManager2;
                if (sensorManager2 == null) {
                    return;
                }
                Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
                hr2Var2.c = defaultSensor;
                if (defaultSensor == null) {
                    hr2Var2.d = hr2Var2.b.getDefaultSensor(1);
                    hr2Var2.e = hr2Var2.b.getDefaultSensor(2);
                }
            }
            Sensor sensor = hr2Var2.c;
            if (sensor != null) {
                hr2Var2.b.registerListener(hr2Var2, sensor, 1);
            } else {
                Sensor sensor2 = hr2Var2.d;
                if (sensor2 == null || hr2Var2.e == null) {
                    return;
                }
                hr2Var2.b.registerListener(hr2Var2, sensor2, 1);
                hr2Var2.b.registerListener(hr2Var2, hr2Var2.e, 1);
            }
            hr2Var2.f = true;
            hr2Var2.I = 0L;
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }

    public final void L0() {
        if (!this.y0 || this.k0) {
            return;
        }
        if (this.G0 == null) {
            mn5 onCreateLocationRequest = ((oo3) org.telegram.messenger.a.i()).onCreateLocationRequest();
            this.F0 = onCreateLocationRequest;
            ((e45) onCreateLocationRequest).c();
            ((e45) this.F0).b();
            ((e45) this.F0).a();
            this.G0 = new eg6(this, (byte) 2);
        }
        try {
            ((oo3) org.telegram.messenger.a.i()).requestLocationUpdates(this.F0, this.G0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void M0() {
        hr2 hr2Var = this.C0;
        if (hr2Var == null || !hr2Var.f) {
            return;
        }
        hr2Var.f = false;
        hr2Var.x = false;
        try {
            hr2Var.b.unregisterListener(hr2Var);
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
            this.b0 = -pl.M(41.0f);
            i2 = 0;
        }
        this.R.invalidate();
        if (((FrameLayout.LayoutParams) this.P.getLayoutParams()) != null) {
            tn5 tn5Var = this.H;
            if (i2 <= 0) {
                if (((fu) ((sn2) tn5Var).b).getVisibility() == 0) {
                    ((fu) ((sn2) this.H).b).setVisibility(4);
                    this.P.setVisibility(4);
                }
            } else if (((fu) ((sn2) tn5Var).b).getVisibility() == 4) {
                ((fu) ((sn2) this.H).b).setVisibility(0);
                this.P.setVisibility(0);
            }
            this.P.setTranslationY(Math.min(0, i));
            int i3 = -i;
            ((fu) ((sn2) this.H).b).setTranslationY(Math.max(0, i3 / 2));
            FrameLayout frameLayout = this.X;
            if (frameLayout != null) {
                frameLayout.setTranslationY(-Math.min(0, i));
                float l = Utilities.l((x07.x(53.0f, i2 - this.h0, pl.M(46.0f) + dh0.h(this.mSystemInsets.b)) - pl.M(7.0f)) / pl.M(48.0f));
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
                int M = ((i2 / 2) + (i3 - pl.M(view.getTag() != null ? 69.0f : 48.0f))) - (this.h0 / 2);
                this.B0 = M;
                view.setTranslationY(M);
            }
            if (z || (layoutParams = (FrameLayout.LayoutParams) ((fu) ((sn2) this.H).b).getLayoutParams()) == null || layoutParams.height == p0()) {
                return;
            }
            layoutParams.height = p0();
            i45 i45Var = this.F;
            if (i45Var != null) {
                i45Var.n(pl.M(70.0f), 0, pl.M(70.0f), o0());
            }
            ((fu) ((sn2) this.H).b).setLayoutParams(layoutParams);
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
        tn5 tn5Var;
        b6 b6Var;
        ko6 ko6Var = this.e0;
        if (ko6Var == null || (tn5Var = this.H) == null) {
            return;
        }
        fu fuVar = (fu) ((sn2) tn5Var).b;
        boolean z = this.d0 == null && this.y0 && !isFinishing() && (b6Var = this.P) != null && b6Var.getVisibility() == 0 && fuVar.getParent() != null && fuVar.getVisibility() == 0;
        if (ko6Var.g != z) {
            ko6Var.g = z;
            if (z) {
                ko6Var.c();
            } else {
                ko6Var.f();
            }
        }
    }

    public final void Q0(boolean z) {
        Location location;
        if (this.F == null || (location = this.z0) == null) {
            return;
        }
        hr2 hr2Var = this.C0;
        boolean z2 = hr2Var != null && hr2Var.H;
        try {
            h45 h45Var = this.D0;
            int i = R.drawable.map_pin_circle;
            if (h45Var == null) {
                gj4 gj4Var = (gj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ((ep6) gj4Var.b).a = new LatLng(this.z0.getLatitude(), this.z0.getLongitude());
                ep6 ep6Var = (ep6) gj4Var.b;
                ep6Var.r = true;
                ep6Var.e = 0.5f;
                ep6Var.f = 0.5f;
                ep6Var.d = wzd.b(z2 ? R.drawable.map_pin_cone2 : R.drawable.map_pin_circle);
                this.D0 = this.F.a(gj4Var);
                this.E0 = z2;
            } else if (z) {
                double latitude = location.getLatitude();
                double longitude = this.z0.getLongitude();
                dp6 dp6Var = h45Var.a;
                LatLng latLng = new LatLng(latitude, longitude);
                dp6Var.getClass();
                try {
                    ysf ysfVar = (ysf) dp6Var.a;
                    Parcel R = ysfVar.R();
                    bsd.b(R, latLng);
                    ysfVar.V(R, 3);
                } catch (RemoteException e) {
                    throw new qr2(e);
                }
            }
            h45 h45Var2 = this.D0;
            if (h45Var2 != null) {
                if (z2 != this.E0) {
                    if (z2) {
                        i = R.drawable.map_pin_cone2;
                    }
                    h45Var2.a.a(wzd.b(i));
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
            TLRPC.Message message = ((rg6) arrayList.get(i3)).b;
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
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.n5));
        hashSet.add(Integer.valueOf(wtb.a7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.Ji));
        hashSet.add(Integer.valueOf(wtb.fj));
        hashSet.add(Integer.valueOf(wtb.ij));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.yj));
        hashSet.add(Integer.valueOf(wtb.wj));
        hashSet.add(Integer.valueOf(wtb.xj));
    }

    public final rg6 c0(TLRPC.Message message) {
        Location location;
        TLRPC.GeoPoint geoPoint = message.media.geo;
        double d = geoPoint.lat;
        double d2 = geoPoint._long;
        long C1 = u87.C1(message.from_id);
        bm6 bm6Var = this.p0;
        rg6 rg6Var = (rg6) bm6Var.f(C1);
        if (rg6Var == null) {
            rg6Var = new rg6();
            rg6Var.b = message;
            if (message.from_id instanceof TLRPC.TL_peerUser) {
                rg6Var.c = getMessagesController().X1(Long.valueOf(rg6Var.b.from_id.user_id));
                rg6Var.a = rg6Var.b.from_id.user_id;
            } else {
                long B0 = u87.B0(message);
                if (vh3.D(B0)) {
                    rg6Var.c = getMessagesController().X1(Long.valueOf(B0));
                } else {
                    rg6Var.d = getMessagesController().M0(Long.valueOf(-B0));
                }
                rg6Var.a = B0;
            }
            H0(rg6Var);
            try {
                gj4 gj4Var = (gj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                ep6 ep6Var = (ep6) gj4Var.b;
                ep6 ep6Var2 = (ep6) gj4Var.b;
                ep6Var.a = new LatLng(d, d2);
                Bitmap i0 = i0(rg6Var);
                if (i0 != null) {
                    ep6Var2.d = wzd.a(i0);
                    ep6Var2.e = 0.5f;
                    ep6Var2.f = 0.8010882f;
                    rg6Var.e = this.F.a(gj4Var);
                    if (!mhc.D(rg6Var.c)) {
                        gj4 gj4Var2 = (gj4) ((qaf) org.telegram.messenger.a.j()).onCreateMarkerOptions();
                        ((ep6) gj4Var2.b).a = new LatLng(d, d2);
                        ep6 ep6Var3 = (ep6) gj4Var2.b;
                        ep6Var3.r = true;
                        ep6Var3.e = 0.5f;
                        ep6Var3.f = 0.5f;
                        h45 a = this.F.a(gj4Var2);
                        rg6Var.f = a;
                        int i = message.media.heading;
                        if (i != 0) {
                            a.c(i);
                            rg6Var.f.a.a(wzd.b(R.drawable.map_pin_cone2));
                            rg6Var.g = true;
                        } else {
                            a.c(0.0f);
                            rg6Var.f.a.a(wzd.b(R.drawable.map_pin_circle));
                            rg6Var.g = false;
                        }
                    }
                    this.o0.add(rg6Var);
                    bm6Var.k(rg6Var.a, rg6Var);
                    jh6 h = getLocationController().h(this.m0);
                    if (rg6Var.a == getUserConfig().e() && h != null && rg6Var.b.id == h.b && (location = this.z0) != null) {
                        double latitude = location.getLatitude();
                        double longitude = this.z0.getLongitude();
                        dp6 dp6Var = rg6Var.e.a;
                        LatLng latLng = new LatLng(latitude, longitude);
                        dp6Var.getClass();
                        try {
                            ysf ysfVar = (ysf) dp6Var.a;
                            Parcel R = ysfVar.R();
                            bsd.b(R, latLng);
                            ysfVar.V(R, 3);
                        } catch (RemoteException e) {
                            throw new qr2(e);
                        }
                    }
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        } else {
            rg6Var.b = message;
            dp6 dp6Var2 = rg6Var.e.a;
            LatLng latLng2 = new LatLng(d, d2);
            dp6Var2.getClass();
            try {
                ysf ysfVar2 = (ysf) dp6Var2.a;
                Parcel R2 = ysfVar2.R();
                bsd.b(R2, latLng2);
                ysfVar2.V(R2, 3);
                if (this.q0 == rg6Var.a) {
                    this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(rg6Var.e.a()));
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
        return rg6Var;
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
    
        if (r0.D3() != false) goto L129;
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
        u87 u87Var;
        u87 u87Var2;
        byte b;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        final byte b2 = 0;
        this.v0 = false;
        this.u0 = false;
        this.w0 = false;
        mg6 mg6Var = this.Q;
        if (mg6Var != null) {
            mg6Var.F();
        }
        a62 a62Var = this.T;
        if (a62Var != null) {
            a62Var.F();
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
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new kg6(this));
        hra C = this.simpleActionBar.C();
        ira a = C.a(0, R.drawable.msg_map_type);
        this.d = a;
        final byte b4 = 2;
        a.e(2, R.drawable.msg_map, qf6.M0(2131748433, null));
        this.d.e(3, R.drawable.msg_satellite, qf6.M0(2131745660, null));
        this.d.e(4, R.drawable.msg_hybrid, qf6.M0(2131749021, null));
        this.d.setContentDescription(qf6.M0(2131754834, null));
        TLRPC.TL_channelLocation tL_channelLocation = this.H0;
        byte b5 = this.N0;
        if (tL_channelLocation != null) {
            this.simpleActionBar.setTitle(qf6.M0(2131752177, null));
        } else {
            u87 u87Var3 = this.J0;
            if (u87Var3 == null) {
                this.simpleActionBar.setTitle(qf6.M0(2131745168, null));
                if (b5 != 4) {
                    ira a2 = C.a(0, R.drawable.outline_header_search);
                    a2.N();
                    a2.E0 = new p20(this, (byte) 15);
                    this.r = a2;
                    a2.setSearchFieldHint(qf6.M0(2131745548, null));
                    this.r.setContentDescription(qf6.M0(2131745548, null));
                }
            } else if (u87Var3.D3()) {
                this.simpleActionBar.setTitle(qf6.M0(2131753951, null));
                ira a3 = C.a(0, R.drawable.ic_ab_other);
                this.W = a3;
                a3.e(6, R.drawable.filled_directions, qf6.M0(2131750426, null));
            } else {
                if (b5 != 3) {
                    String str = this.J0.k.media.title;
                    if (str == null || str.length() <= 0) {
                        this.simpleActionBar.setTitle(qf6.M0(2131752177, null));
                    } else {
                        this.simpleActionBar.setTitle(qf6.M0(2131745116, null));
                    }
                }
                if (b5 != 3) {
                    ira a4 = C.a(0, R.drawable.ic_ab_other);
                    this.W = a4;
                    a4.e(1, R.drawable.msg_openin, qf6.M0(2131747510, null));
                    if (!getLocationController().i(this.m0) && this.V0) {
                        this.W.e(5, R.drawable.msg_location, qf6.M0(2131745324, null));
                    }
                    this.W.setContentDescription(qf6.M0(2131754834, null));
                }
            }
        }
        FrameLayout ug6Var = new ug6(this, context);
        this.fragmentView = ug6Var;
        int i2 = wtb.h5;
        uub.h(i2, getResourceProvider(), ug6Var);
        this.h0 = pl.M((b5 == 0 || b5 == 1) ? 26.0f : 16.0f);
        b6 b6Var = new b6(context, (byte) 19);
        this.P = b6Var;
        b6Var.setBackgroundDrawable(new zb1(s0()));
        FrameLayout frameLayout = new FrameLayout(context);
        this.X = frameLayout;
        this.P.addView(frameLayout, sye.e(-1, -2, 51));
        this.Y = new FrameLayout(context);
        FrameLayout.LayoutParams e = sye.e(-1, -2, 83);
        e.bottomMargin = pl.M(1.0f) + pl.M(29.0f) + this.h0;
        this.P.addView(this.Y, e);
        if (this.J0 != null && b5 == 3) {
            TextView textView = new TextView(context);
            F0(textView);
            uub.X(textView, wtb.mj, getResourceProvider());
            textView.setTextSize(1, 14.0f);
            textView.setTypeface(pl.o());
            textView.setGravity(17);
            textView.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
            this.simpleActionBar.addView(textView, sye.e(-2, 58, 1));
            textView.setText(qf6.M0(2131747509, null));
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: ag6
                public final /* synthetic */ wg6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i45 i45Var;
                    byte b6 = b4;
                    byte b7 = 4;
                    byte b8 = 3;
                    wg6 wg6Var = this.b;
                    byte b9 = 1;
                    switch (b6) {
                        case 0:
                            wg6Var.q0 = -1L;
                            wg6Var.K0 = true;
                            if (wg6Var.m0()) {
                                wg6Var.r0 = true;
                                wg6Var.J0(false, true);
                                break;
                            }
                            break;
                        case 1:
                            if (wg6Var.getParentActivity() != null && wg6Var.z0 != null && wg6Var.g0() && wg6Var.F != null) {
                                gk5 gk5Var = wg6Var.s;
                                if (gk5Var != null) {
                                    gk5Var.f(true);
                                }
                                ah7.e1().edit().putInt("proximityhint", 3).commit();
                                jh6 h = wg6Var.getLocationController().h(wg6Var.m0);
                                if (wg6Var.y) {
                                    wg6Var.x[0].d(1, true);
                                }
                                byte b10 = 10;
                                if (h != null && h.f > 0) {
                                    wg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                    em4 em4Var = wg6Var.L;
                                    if (em4Var != null) {
                                        em4Var.A();
                                        wg6Var.L = null;
                                    }
                                    wg6Var.y = true;
                                    wg6Var.r0().k(0L, 25, 0, null, new fg6(wg6Var, b8), new y96(wg6Var, h, b10));
                                    break;
                                } else {
                                    em4 em4Var2 = wg6Var.L;
                                    byte b11 = 6;
                                    if (em4Var2 == null) {
                                        wg6Var.h0(500);
                                    } else {
                                        nj2 nj2Var = (nj2) em4Var2.b;
                                        nj2Var.getClass();
                                        try {
                                            vxe vxeVar = (vxe) nj2Var.a;
                                            Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                            double readDouble = Q.readDouble();
                                            Q.recycle();
                                            wg6Var.M = readDouble;
                                        } catch (RemoteException e2) {
                                            h7d.k(e2);
                                            return;
                                        }
                                    }
                                    TLRPC.User X1 = vh3.D(wg6Var.m0) ? wg6Var.getMessagesController().X1(Long.valueOf(wg6Var.m0)) : null;
                                    Activity parentActivity = wg6Var.getParentActivity();
                                    eg6 eg6Var = new eg6(wg6Var, b11);
                                    y54 y54Var = new y54(wg6Var, X1, (byte) 20);
                                    fg6 fg6Var = new fg6(wg6Var, b7);
                                    l29 l29Var = new l29(parentActivity);
                                    l29Var.a = null;
                                    l29Var.d = -1;
                                    l29Var.e = false;
                                    l29Var.f = false;
                                    l29Var.h = null;
                                    l29Var.n = new Rect();
                                    l29Var.x = true;
                                    l29Var.G = k63.h;
                                    l29Var.setWillNotDraw(false);
                                    l29Var.R = fg6Var;
                                    l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                    Rect rect = new Rect();
                                    Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                    uub.x(l29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                    mutate.getPadding(rect);
                                    int i3 = rect.left;
                                    l29Var.y = i3;
                                    h29 h29Var = new h29(l29Var.getContext());
                                    l29Var.w = h29Var;
                                    h29Var.setBackgroundDrawable(mutate);
                                    h29Var.setPadding(i3, (pl.M(8.0f) + rect.top) - 1, i3, 0);
                                    h29Var.setVisibility(4);
                                    l29Var.addView(h29Var, 0, sye.e(-1, -2, 80));
                                    qf6.l();
                                    l29Var.P = qf6.g0.booleanValue();
                                    l29Var.N = X1;
                                    l29Var.J = eg6Var;
                                    fv7 fv7Var = new fv7(parentActivity, null);
                                    l29Var.H = fv7Var;
                                    fv7Var.setTextOffset(pl.M(10.0f));
                                    fv7Var.setItemCount(5);
                                    fv7 fv7Var2 = new fv7(parentActivity, null);
                                    l29Var.I = fv7Var2;
                                    fv7Var2.setItemCount(5);
                                    fv7Var2.setTextOffset(-pl.M(10.0f));
                                    i29 i29Var = new i29(l29Var, parentActivity);
                                    l29Var.Q = i29Var;
                                    i29Var.setOrientation(1);
                                    FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                    i29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                    TextView textView2 = new TextView(parentActivity);
                                    textView2.setText(qf6.M0(2131748499, null));
                                    zt2.t(textView2, wtb.j5, null, 1, 20.0f);
                                    frameLayout2.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                    textView2.setOnTouchListener(new e12((byte) 22));
                                    LinearLayout linearLayout = new LinearLayout(parentActivity);
                                    linearLayout.setOrientation(0);
                                    linearLayout.setWeightSum(1.0f);
                                    i29Var.addView(linearLayout, sye.o(-1, -2));
                                    System.currentTimeMillis();
                                    FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                    TextView textView3 = new TextView(parentActivity);
                                    l29Var.L = textView3;
                                    j29 j29Var = new j29(parentActivity);
                                    l29Var.K = j29Var;
                                    linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
                                    fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                    fv7Var.setMinValue(0);
                                    fv7Var.setMaxValue(10);
                                    fv7Var.setWrapSelectorWheel(false);
                                    fv7Var.setTextOffset(pl.M(20.0f));
                                    g29 g29Var = new g29(l29Var, (byte) 1);
                                    fv7Var.setOnValueChangedListener(g29Var);
                                    fv7Var2.setMinValue(0);
                                    fv7Var2.setMaxValue(10);
                                    fv7Var2.setWrapSelectorWheel(false);
                                    fv7Var2.setTextOffset(-pl.M(20.0f));
                                    linearLayout.addView(fv7Var2, sye.l(0.5f, 0, es7.s4));
                                    fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                    fv7Var2.setOnValueChangedListener(g29Var);
                                    fv7Var.setValue(0);
                                    fv7Var2.setValue(6);
                                    i29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                    j29Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                    j29Var.setGravity(17);
                                    uub.X(j29Var, wtb.Ji, null);
                                    j29Var.setTextSize(1, 14.0f);
                                    j29Var.setMaxLines(2);
                                    j29Var.setTypeface(pl.o());
                                    j29Var.setBackgroundDrawable(otb.f(wtb.Fi, 4.0f));
                                    frameLayout3.addView(j29Var, sye.c(48.0f, -1));
                                    j29Var.setOnClickListener(new sz5(l29Var, y54Var, (byte) 29));
                                    textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                    textView3.setGravity(17);
                                    uub.X(textView3, wtb.q5, null);
                                    textView3.setTextSize(1, 14.0f);
                                    textView3.setAlpha(0.0f);
                                    textView3.setScaleX(0.5f);
                                    textView3.setScaleY(0.5f);
                                    frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                    h29Var.addView(i29Var, sye.e(-1, -2, 51));
                                    wg6Var.O = l29Var;
                                    ((FrameLayout) wg6Var.fragmentView).addView(l29Var, sye.c(-1.0f, -1));
                                    l29 l29Var2 = wg6Var.O;
                                    l29Var2.r = false;
                                    AnimatorSet animatorSet = l29Var2.s;
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        l29Var2.s = null;
                                    }
                                    h29 h29Var2 = l29Var2.w;
                                    Point point = pl.q;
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
                                TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                                double d = geoPoint.lat;
                                double d2 = geoPoint._long;
                                wg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                                break;
                            } catch (Exception e3) {
                                ve4.g(e3, true);
                                return;
                            }
                        default:
                            byte b12 = wg6Var.N0;
                            Activity parentActivity2 = wg6Var.getParentActivity();
                            if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                                if (wg6Var.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg6Var.getParentActivity());
                                    int i4 = wtb.L5;
                                    alertDialog$Builder.l(R.raw.permission_request_location, 72, wg6Var.getThemedColor(i4), null);
                                    alertDialog$Builder.m(i4, wg6Var.getResourceProvider());
                                    SpannableStringBuilder U2 = pl.U2(qf6.M0(2131747018, null));
                                    qd qdVar = alertDialog$Builder.a;
                                    qdVar.U = U2;
                                    alertDialog$Builder.g(qf6.M0(2131747014, null), new eg6(wg6Var, b7));
                                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                    wg6Var.showDialog(qdVar);
                                    break;
                                }
                            } else if (wg6Var.g0() || b12 == 3) {
                                if ((wg6Var.J0 != null && b12 != 3) || wg6Var.H0 != null) {
                                    if (wg6Var.z0 != null && (i45Var = wg6Var.F) != null) {
                                        i45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude()), wg6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (wg6Var.z0 != null && wg6Var.F != null) {
                                    ImageView imageView = wg6Var.a;
                                    int i5 = wtb.mj;
                                    uub.s(imageView, i5, wg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                    wg6Var.a.setTag(Integer.valueOf(i5));
                                    wg6Var.Q.L(null);
                                    wg6Var.K0 = false;
                                    wg6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude())));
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
            hm0 c = getBaseSimpleGlass().c.c(titleTextView, null, false);
            c.q(h0e.l(getResourceProvider()));
            c.s(pl.M(23.0f));
            titleTextView.setBackground(c);
            Paint.FontMetricsInt fontMetricsInt = titleTextView.getTextPaint().getFontMetricsInt();
            i = 2;
            int max = Math.max(0, (pl.M(46.0f) - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
            titleTextView.setPadding(pl.M(18.0f), max, pl.M(18.0f), max);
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
        int i3 = wtb.mj;
        stb resourceProvider = getResourceProvider();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView3, i3, resourceProvider, mode);
        this.a.setTag(Integer.valueOf(i3));
        this.a.setContentDescription(qf6.M0(2131754826, null));
        this.Y.addView(this.a, sye.e(58, 58, 85));
        final byte b6 = 3;
        this.a.setOnClickListener(new View.OnClickListener(this) { // from class: ag6
            public final /* synthetic */ wg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i45 i45Var;
                byte b62 = b6;
                byte b7 = 4;
                byte b8 = 3;
                wg6 wg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        wg6Var.q0 = -1L;
                        wg6Var.K0 = true;
                        if (wg6Var.m0()) {
                            wg6Var.r0 = true;
                            wg6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (wg6Var.getParentActivity() != null && wg6Var.z0 != null && wg6Var.g0() && wg6Var.F != null) {
                            gk5 gk5Var = wg6Var.s;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            ah7.e1().edit().putInt("proximityhint", 3).commit();
                            jh6 h = wg6Var.getLocationController().h(wg6Var.m0);
                            if (wg6Var.y) {
                                wg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                wg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                em4 em4Var = wg6Var.L;
                                if (em4Var != null) {
                                    em4Var.A();
                                    wg6Var.L = null;
                                }
                                wg6Var.y = true;
                                wg6Var.r0().k(0L, 25, 0, null, new fg6(wg6Var, b8), new y96(wg6Var, h, b10));
                                break;
                            } else {
                                em4 em4Var2 = wg6Var.L;
                                byte b11 = 6;
                                if (em4Var2 == null) {
                                    wg6Var.h0(500);
                                } else {
                                    nj2 nj2Var = (nj2) em4Var2.b;
                                    nj2Var.getClass();
                                    try {
                                        vxe vxeVar = (vxe) nj2Var.a;
                                        Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        wg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        h7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = vh3.D(wg6Var.m0) ? wg6Var.getMessagesController().X1(Long.valueOf(wg6Var.m0)) : null;
                                Activity parentActivity = wg6Var.getParentActivity();
                                eg6 eg6Var = new eg6(wg6Var, b11);
                                y54 y54Var = new y54(wg6Var, X1, (byte) 20);
                                fg6 fg6Var = new fg6(wg6Var, b7);
                                l29 l29Var = new l29(parentActivity);
                                l29Var.a = null;
                                l29Var.d = -1;
                                l29Var.e = false;
                                l29Var.f = false;
                                l29Var.h = null;
                                l29Var.n = new Rect();
                                l29Var.x = true;
                                l29Var.G = k63.h;
                                l29Var.setWillNotDraw(false);
                                l29Var.R = fg6Var;
                                l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                uub.x(l29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                l29Var.y = i32;
                                h29 h29Var = new h29(l29Var.getContext());
                                l29Var.w = h29Var;
                                h29Var.setBackgroundDrawable(mutate);
                                h29Var.setPadding(i32, (pl.M(8.0f) + rect.top) - 1, i32, 0);
                                h29Var.setVisibility(4);
                                l29Var.addView(h29Var, 0, sye.e(-1, -2, 80));
                                qf6.l();
                                l29Var.P = qf6.g0.booleanValue();
                                l29Var.N = X1;
                                l29Var.J = eg6Var;
                                fv7 fv7Var = new fv7(parentActivity, null);
                                l29Var.H = fv7Var;
                                fv7Var.setTextOffset(pl.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(parentActivity, null);
                                l29Var.I = fv7Var2;
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-pl.M(10.0f));
                                i29 i29Var = new i29(l29Var, parentActivity);
                                l29Var.Q = i29Var;
                                i29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                i29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView2 = new TextView(parentActivity);
                                textView2.setText(qf6.M0(2131748499, null));
                                zt2.t(textView2, wtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView2.setOnTouchListener(new e12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                i29Var.addView(linearLayout, sye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                l29Var.L = textView3;
                                j29 j29Var = new j29(parentActivity);
                                l29Var.K = j29Var;
                                linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
                                fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                fv7Var.setMinValue(0);
                                fv7Var.setMaxValue(10);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setTextOffset(pl.M(20.0f));
                                g29 g29Var = new g29(l29Var, (byte) 1);
                                fv7Var.setOnValueChangedListener(g29Var);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(10);
                                fv7Var2.setWrapSelectorWheel(false);
                                fv7Var2.setTextOffset(-pl.M(20.0f));
                                linearLayout.addView(fv7Var2, sye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                fv7Var2.setOnValueChangedListener(g29Var);
                                fv7Var.setValue(0);
                                fv7Var2.setValue(6);
                                i29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                j29Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                j29Var.setGravity(17);
                                uub.X(j29Var, wtb.Ji, null);
                                j29Var.setTextSize(1, 14.0f);
                                j29Var.setMaxLines(2);
                                j29Var.setTypeface(pl.o());
                                j29Var.setBackgroundDrawable(otb.f(wtb.Fi, 4.0f));
                                frameLayout3.addView(j29Var, sye.c(48.0f, -1));
                                j29Var.setOnClickListener(new sz5(l29Var, y54Var, (byte) 29));
                                textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                textView3.setGravity(17);
                                uub.X(textView3, wtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                h29Var.addView(i29Var, sye.e(-1, -2, 51));
                                wg6Var.O = l29Var;
                                ((FrameLayout) wg6Var.fragmentView).addView(l29Var, sye.c(-1.0f, -1));
                                l29 l29Var2 = wg6Var.O;
                                l29Var2.r = false;
                                AnimatorSet animatorSet = l29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    l29Var2.s = null;
                                }
                                h29 h29Var2 = l29Var2.w;
                                Point point = pl.q;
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
                            TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            wg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = wg6Var.N0;
                        Activity parentActivity2 = wg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (wg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg6Var.getParentActivity());
                                int i4 = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, wg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, wg6Var.getResourceProvider());
                                SpannableStringBuilder U2 = pl.U2(qf6.M0(2131747018, null));
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.U = U2;
                                alertDialog$Builder.g(qf6.M0(2131747014, null), new eg6(wg6Var, b7));
                                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                wg6Var.showDialog(qdVar);
                                break;
                            }
                        } else if (wg6Var.g0() || b12 == 3) {
                            if ((wg6Var.J0 != null && b12 != 3) || wg6Var.H0 != null) {
                                if (wg6Var.z0 != null && (i45Var = wg6Var.F) != null) {
                                    i45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude()), wg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (wg6Var.z0 != null && wg6Var.F != null) {
                                ImageView imageView4 = wg6Var.a;
                                int i5 = wtb.mj;
                                uub.s(imageView4, i5, wg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                wg6Var.a.setTag(Integer.valueOf(i5));
                                wg6Var.Q.L(null);
                                wg6Var.K0 = false;
                                wg6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude())));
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
        uub.X(this.b, wtb.Fi, this.resourceProvider);
        this.b.setTypeface(pl.o());
        this.b.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        this.b.setText(qf6.M0(2131748487, null));
        this.Y.addView(this.b, sye.e(-2, 58, 81));
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: ag6
            public final /* synthetic */ wg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i45 i45Var;
                byte b62 = b2;
                byte b7 = 4;
                byte b8 = 3;
                wg6 wg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        wg6Var.q0 = -1L;
                        wg6Var.K0 = true;
                        if (wg6Var.m0()) {
                            wg6Var.r0 = true;
                            wg6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (wg6Var.getParentActivity() != null && wg6Var.z0 != null && wg6Var.g0() && wg6Var.F != null) {
                            gk5 gk5Var = wg6Var.s;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            ah7.e1().edit().putInt("proximityhint", 3).commit();
                            jh6 h = wg6Var.getLocationController().h(wg6Var.m0);
                            if (wg6Var.y) {
                                wg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                wg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                em4 em4Var = wg6Var.L;
                                if (em4Var != null) {
                                    em4Var.A();
                                    wg6Var.L = null;
                                }
                                wg6Var.y = true;
                                wg6Var.r0().k(0L, 25, 0, null, new fg6(wg6Var, b8), new y96(wg6Var, h, b10));
                                break;
                            } else {
                                em4 em4Var2 = wg6Var.L;
                                byte b11 = 6;
                                if (em4Var2 == null) {
                                    wg6Var.h0(500);
                                } else {
                                    nj2 nj2Var = (nj2) em4Var2.b;
                                    nj2Var.getClass();
                                    try {
                                        vxe vxeVar = (vxe) nj2Var.a;
                                        Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        wg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        h7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = vh3.D(wg6Var.m0) ? wg6Var.getMessagesController().X1(Long.valueOf(wg6Var.m0)) : null;
                                Activity parentActivity = wg6Var.getParentActivity();
                                eg6 eg6Var = new eg6(wg6Var, b11);
                                y54 y54Var = new y54(wg6Var, X1, (byte) 20);
                                fg6 fg6Var = new fg6(wg6Var, b7);
                                l29 l29Var = new l29(parentActivity);
                                l29Var.a = null;
                                l29Var.d = -1;
                                l29Var.e = false;
                                l29Var.f = false;
                                l29Var.h = null;
                                l29Var.n = new Rect();
                                l29Var.x = true;
                                l29Var.G = k63.h;
                                l29Var.setWillNotDraw(false);
                                l29Var.R = fg6Var;
                                l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                uub.x(l29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                l29Var.y = i32;
                                h29 h29Var = new h29(l29Var.getContext());
                                l29Var.w = h29Var;
                                h29Var.setBackgroundDrawable(mutate);
                                h29Var.setPadding(i32, (pl.M(8.0f) + rect.top) - 1, i32, 0);
                                h29Var.setVisibility(4);
                                l29Var.addView(h29Var, 0, sye.e(-1, -2, 80));
                                qf6.l();
                                l29Var.P = qf6.g0.booleanValue();
                                l29Var.N = X1;
                                l29Var.J = eg6Var;
                                fv7 fv7Var = new fv7(parentActivity, null);
                                l29Var.H = fv7Var;
                                fv7Var.setTextOffset(pl.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(parentActivity, null);
                                l29Var.I = fv7Var2;
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-pl.M(10.0f));
                                i29 i29Var = new i29(l29Var, parentActivity);
                                l29Var.Q = i29Var;
                                i29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                i29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(qf6.M0(2131748499, null));
                                zt2.t(textView22, wtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new e12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                i29Var.addView(linearLayout, sye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                l29Var.L = textView3;
                                j29 j29Var = new j29(parentActivity);
                                l29Var.K = j29Var;
                                linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
                                fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                fv7Var.setMinValue(0);
                                fv7Var.setMaxValue(10);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setTextOffset(pl.M(20.0f));
                                g29 g29Var = new g29(l29Var, (byte) 1);
                                fv7Var.setOnValueChangedListener(g29Var);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(10);
                                fv7Var2.setWrapSelectorWheel(false);
                                fv7Var2.setTextOffset(-pl.M(20.0f));
                                linearLayout.addView(fv7Var2, sye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                fv7Var2.setOnValueChangedListener(g29Var);
                                fv7Var.setValue(0);
                                fv7Var2.setValue(6);
                                i29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                j29Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                j29Var.setGravity(17);
                                uub.X(j29Var, wtb.Ji, null);
                                j29Var.setTextSize(1, 14.0f);
                                j29Var.setMaxLines(2);
                                j29Var.setTypeface(pl.o());
                                j29Var.setBackgroundDrawable(otb.f(wtb.Fi, 4.0f));
                                frameLayout3.addView(j29Var, sye.c(48.0f, -1));
                                j29Var.setOnClickListener(new sz5(l29Var, y54Var, (byte) 29));
                                textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                textView3.setGravity(17);
                                uub.X(textView3, wtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                h29Var.addView(i29Var, sye.e(-1, -2, 51));
                                wg6Var.O = l29Var;
                                ((FrameLayout) wg6Var.fragmentView).addView(l29Var, sye.c(-1.0f, -1));
                                l29 l29Var2 = wg6Var.O;
                                l29Var2.r = false;
                                AnimatorSet animatorSet = l29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    l29Var2.s = null;
                                }
                                h29 h29Var2 = l29Var2.w;
                                Point point = pl.q;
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
                            TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            wg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = wg6Var.N0;
                        Activity parentActivity2 = wg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (wg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg6Var.getParentActivity());
                                int i4 = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, wg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, wg6Var.getResourceProvider());
                                SpannableStringBuilder U2 = pl.U2(qf6.M0(2131747018, null));
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.U = U2;
                                alertDialog$Builder.g(qf6.M0(2131747014, null), new eg6(wg6Var, b7));
                                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                wg6Var.showDialog(qdVar);
                                break;
                            }
                        } else if (wg6Var.g0() || b12 == 3) {
                            if ((wg6Var.J0 != null && b12 != 3) || wg6Var.H0 != null) {
                                if (wg6Var.z0 != null && (i45Var = wg6Var.F) != null) {
                                    i45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude()), wg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (wg6Var.z0 != null && wg6Var.F != null) {
                                ImageView imageView4 = wg6Var.a;
                                int i5 = wtb.mj;
                                uub.s(imageView4, i5, wg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                wg6Var.a.setTag(Integer.valueOf(i5));
                                wg6Var.Q.L(null);
                                wg6Var.K0 = false;
                                wg6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude())));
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
        uub.s(this.c, wtb.lj, getResourceProvider(), mode);
        this.c.setScaleType(scaleType);
        this.c.setContentDescription(qf6.M0(2131754842, null));
        this.X.addView(this.c, sye.e(58, 58, 53));
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: ag6
            public final /* synthetic */ wg6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i45 i45Var;
                byte b62 = b3;
                byte b7 = 4;
                byte b8 = 3;
                wg6 wg6Var = this.b;
                byte b9 = 1;
                switch (b62) {
                    case 0:
                        wg6Var.q0 = -1L;
                        wg6Var.K0 = true;
                        if (wg6Var.m0()) {
                            wg6Var.r0 = true;
                            wg6Var.J0(false, true);
                            break;
                        }
                        break;
                    case 1:
                        if (wg6Var.getParentActivity() != null && wg6Var.z0 != null && wg6Var.g0() && wg6Var.F != null) {
                            gk5 gk5Var = wg6Var.s;
                            if (gk5Var != null) {
                                gk5Var.f(true);
                            }
                            ah7.e1().edit().putInt("proximityhint", 3).commit();
                            jh6 h = wg6Var.getLocationController().h(wg6Var.m0);
                            if (wg6Var.y) {
                                wg6Var.x[0].d(1, true);
                            }
                            byte b10 = 10;
                            if (h != null && h.f > 0) {
                                wg6Var.c.setImageResource(R.drawable.msg_location_alert);
                                em4 em4Var = wg6Var.L;
                                if (em4Var != null) {
                                    em4Var.A();
                                    wg6Var.L = null;
                                }
                                wg6Var.y = true;
                                wg6Var.r0().k(0L, 25, 0, null, new fg6(wg6Var, b8), new y96(wg6Var, h, b10));
                                break;
                            } else {
                                em4 em4Var2 = wg6Var.L;
                                byte b11 = 6;
                                if (em4Var2 == null) {
                                    wg6Var.h0(500);
                                } else {
                                    nj2 nj2Var = (nj2) em4Var2.b;
                                    nj2Var.getClass();
                                    try {
                                        vxe vxeVar = (vxe) nj2Var.a;
                                        Parcel Q = vxeVar.Q(vxeVar.R(), 6);
                                        double readDouble = Q.readDouble();
                                        Q.recycle();
                                        wg6Var.M = readDouble;
                                    } catch (RemoteException e2) {
                                        h7d.k(e2);
                                        return;
                                    }
                                }
                                TLRPC.User X1 = vh3.D(wg6Var.m0) ? wg6Var.getMessagesController().X1(Long.valueOf(wg6Var.m0)) : null;
                                Activity parentActivity = wg6Var.getParentActivity();
                                eg6 eg6Var = new eg6(wg6Var, b11);
                                y54 y54Var = new y54(wg6Var, X1, (byte) 20);
                                fg6 fg6Var = new fg6(wg6Var, b7);
                                l29 l29Var = new l29(parentActivity);
                                l29Var.a = null;
                                l29Var.d = -1;
                                l29Var.e = false;
                                l29Var.f = false;
                                l29Var.h = null;
                                l29Var.n = new Rect();
                                l29Var.x = true;
                                l29Var.G = k63.h;
                                l29Var.setWillNotDraw(false);
                                l29Var.R = fg6Var;
                                l29Var.E = ViewConfiguration.get(parentActivity).getScaledTouchSlop();
                                Rect rect = new Rect();
                                Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.sheet_shadow_round).mutate();
                                uub.x(l29Var, mutate, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                                mutate.getPadding(rect);
                                int i32 = rect.left;
                                l29Var.y = i32;
                                h29 h29Var = new h29(l29Var.getContext());
                                l29Var.w = h29Var;
                                h29Var.setBackgroundDrawable(mutate);
                                h29Var.setPadding(i32, (pl.M(8.0f) + rect.top) - 1, i32, 0);
                                h29Var.setVisibility(4);
                                l29Var.addView(h29Var, 0, sye.e(-1, -2, 80));
                                qf6.l();
                                l29Var.P = qf6.g0.booleanValue();
                                l29Var.N = X1;
                                l29Var.J = eg6Var;
                                fv7 fv7Var = new fv7(parentActivity, null);
                                l29Var.H = fv7Var;
                                fv7Var.setTextOffset(pl.M(10.0f));
                                fv7Var.setItemCount(5);
                                fv7 fv7Var2 = new fv7(parentActivity, null);
                                l29Var.I = fv7Var2;
                                fv7Var2.setItemCount(5);
                                fv7Var2.setTextOffset(-pl.M(10.0f));
                                i29 i29Var = new i29(l29Var, parentActivity);
                                l29Var.Q = i29Var;
                                i29Var.setOrientation(1);
                                FrameLayout frameLayout2 = new FrameLayout(parentActivity);
                                i29Var.addView(frameLayout2, sye.t(-1, -2, 51, 22, 0, 0, 4));
                                TextView textView22 = new TextView(parentActivity);
                                textView22.setText(qf6.M0(2131748499, null));
                                zt2.t(textView22, wtb.j5, null, 1, 20.0f);
                                frameLayout2.addView(textView22, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                                textView22.setOnTouchListener(new e12((byte) 22));
                                LinearLayout linearLayout = new LinearLayout(parentActivity);
                                linearLayout.setOrientation(0);
                                linearLayout.setWeightSum(1.0f);
                                i29Var.addView(linearLayout, sye.o(-1, -2));
                                System.currentTimeMillis();
                                FrameLayout frameLayout3 = new FrameLayout(parentActivity);
                                TextView textView3 = new TextView(parentActivity);
                                l29Var.L = textView3;
                                j29 j29Var = new j29(parentActivity);
                                l29Var.K = j29Var;
                                linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
                                fv7Var.setFormatter(new g29(l29Var, (byte) 0));
                                fv7Var.setMinValue(0);
                                fv7Var.setMaxValue(10);
                                fv7Var.setWrapSelectorWheel(false);
                                fv7Var.setTextOffset(pl.M(20.0f));
                                g29 g29Var = new g29(l29Var, (byte) 1);
                                fv7Var.setOnValueChangedListener(g29Var);
                                fv7Var2.setMinValue(0);
                                fv7Var2.setMaxValue(10);
                                fv7Var2.setWrapSelectorWheel(false);
                                fv7Var2.setTextOffset(-pl.M(20.0f));
                                linearLayout.addView(fv7Var2, sye.l(0.5f, 0, es7.s4));
                                fv7Var2.setFormatter(new g29(l29Var, (byte) 2));
                                fv7Var2.setOnValueChangedListener(g29Var);
                                fv7Var.setValue(0);
                                fv7Var2.setValue(6);
                                i29Var.addView(frameLayout3, sye.t(-1, 48, 83, 16, 15, 16, 16));
                                j29Var.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                j29Var.setGravity(17);
                                uub.X(j29Var, wtb.Ji, null);
                                j29Var.setTextSize(1, 14.0f);
                                j29Var.setMaxLines(2);
                                j29Var.setTypeface(pl.o());
                                j29Var.setBackgroundDrawable(otb.f(wtb.Fi, 4.0f));
                                frameLayout3.addView(j29Var, sye.c(48.0f, -1));
                                j29Var.setOnClickListener(new sz5(l29Var, y54Var, (byte) 29));
                                textView3.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                                textView3.setGravity(17);
                                uub.X(textView3, wtb.q5, null);
                                textView3.setTextSize(1, 14.0f);
                                textView3.setAlpha(0.0f);
                                textView3.setScaleX(0.5f);
                                textView3.setScaleY(0.5f);
                                frameLayout3.addView(textView3, sye.c(48.0f, -1));
                                h29Var.addView(i29Var, sye.e(-1, -2, 51));
                                wg6Var.O = l29Var;
                                ((FrameLayout) wg6Var.fragmentView).addView(l29Var, sye.c(-1.0f, -1));
                                l29 l29Var2 = wg6Var.O;
                                l29Var2.r = false;
                                AnimatorSet animatorSet = l29Var2.s;
                                if (animatorSet != null) {
                                    animatorSet.cancel();
                                    l29Var2.s = null;
                                }
                                h29 h29Var2 = l29Var2.w;
                                Point point = pl.q;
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
                            TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                            double d = geoPoint.lat;
                            double d2 = geoPoint._long;
                            wg6Var.getParentActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
                            break;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                    default:
                        byte b12 = wg6Var.N0;
                        Activity parentActivity2 = wg6Var.getParentActivity();
                        if (parentActivity2 != null && parentActivity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            if (wg6Var.getParentActivity() != null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wg6Var.getParentActivity());
                                int i4 = wtb.L5;
                                alertDialog$Builder.l(R.raw.permission_request_location, 72, wg6Var.getThemedColor(i4), null);
                                alertDialog$Builder.m(i4, wg6Var.getResourceProvider());
                                SpannableStringBuilder U2 = pl.U2(qf6.M0(2131747018, null));
                                qd qdVar = alertDialog$Builder.a;
                                qdVar.U = U2;
                                alertDialog$Builder.g(qf6.M0(2131747014, null), new eg6(wg6Var, b7));
                                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                wg6Var.showDialog(qdVar);
                                break;
                            }
                        } else if (wg6Var.g0() || b12 == 3) {
                            if ((wg6Var.J0 != null && b12 != 3) || wg6Var.H0 != null) {
                                if (wg6Var.z0 != null && (i45Var = wg6Var.F) != null) {
                                    i45Var.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude()), wg6Var.F.e() - 4.0f));
                                    break;
                                }
                            } else if (wg6Var.z0 != null && wg6Var.F != null) {
                                ImageView imageView42 = wg6Var.a;
                                int i5 = wtb.mj;
                                uub.s(imageView42, i5, wg6Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                                wg6Var.a.setTag(Integer.valueOf(i5));
                                wg6Var.Q.L(null);
                                wg6Var.K0 = false;
                                wg6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(new wn5(wg6Var.z0.getLatitude(), wg6Var.z0.getLongitude())));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        TLRPC.Chat M0 = vh3.y(this.m0) ? getMessagesController().M0(Long.valueOf(-this.m0)) : null;
        u87 u87Var4 = this.J0;
        if (u87Var4 != null && u87Var4.D3()) {
            u87 u87Var5 = this.J0;
            int currentTime = getConnectionsManager().getCurrentTime();
            TLRPC.Message message2 = u87Var5.k;
            if (message2.date + u87.o1(message2).period > currentTime && (!oe2.T(M0) || M0.megagroup)) {
                jh6 h = getLocationController().h(this.m0);
                if (h == null || h.f <= 0) {
                    if (vh3.D(this.m0) && this.J0.a1() == getUserConfig().e()) {
                        this.c.setVisibility(4);
                        this.c.setAlpha(0.0f);
                        this.c.setScaleX(0.4f);
                        this.c.setScaleY(0.4f);
                    }
                    this.c.setImageResource(R.drawable.msg_location_alert);
                } else {
                    this.c.setImageResource(R.drawable.msg_location_alert2);
                }
                gk5 gk5Var = new gk5(context, 1);
                this.s = gk5Var;
                gk5Var.setLayerType(i, null);
                gk5 gk5Var2 = this.s;
                gk5Var2.d = 4000L;
                gk5Var2.o(1.0f, -21.0f);
                this.s.setPadding(0, pl.M(4.0f), 0, 0);
                this.s.l(getBaseSimpleGlass().c);
                this.X.addView(this.s, sye.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.e = linearLayout;
                linearLayout.setOrientation(1);
                this.e.setGravity(1);
                this.e.setPadding(0, pl.M(160.0f), 0, 0);
                this.e.setVisibility(8);
                ug6Var.addView(this.e, sye.c(-1.0f, -1));
                this.e.setOnTouchListener(new e12((byte) 13));
                ImageView imageView5 = new ImageView(context);
                this.f = imageView5;
                imageView5.setImageResource(R.drawable.location_empty);
                uub.s(this.f, wtb.W5, getResourceProvider(), mode);
                this.e.addView(this.f, sye.o(-2, -2));
                TextView textView3 = new TextView(context);
                this.h = textView3;
                int i4 = wtb.X5;
                uub.X(textView3, i4, getResourceProvider());
                this.h.setGravity(17);
                this.h.setTypeface(pl.o());
                this.h.setTextSize(1, 17.0f);
                this.h.setText(qf6.M0(2131747897, null));
                TextView m = op8.m(this.e, this.h, sye.t(-2, -2, 17, 0, 11, 0, 0), context);
                this.n = m;
                uub.X(m, i4, getResourceProvider());
                this.n.setGravity(17);
                this.n.setTextSize(1, 15.0f);
                this.n.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
                this.e.addView(this.n, sye.t(-2, -2, 17, 0, 6, 0, 0));
                this.R = new su((byte) 25, context, (Object) this);
                hm0 c2 = getBaseSimpleGlass().f.c(this.R, null, false);
                mm0 mm0Var = new mm0(getResourceProvider());
                mm0Var.e = new w00((byte) 21);
                mm0Var.f(-1, 553648127);
                mm0Var.e(0, 0);
                mm0Var.d(372454195, 0);
                float O = pl.O(8.0f);
                float f = -pl.O(0.6666667f);
                mm0Var.n = O;
                mm0Var.r = f;
                mm0Var.f = pl.O(0.55f);
                mm0Var.h = 0.0f;
                c2.q(mm0Var);
                c2.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
                c2.r(pl.M(12.0f));
                this.Z = c2;
                su suVar = this.R;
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
                mg6 mg6Var2 = new mg6(this, context, this.N0, j, resourceProvider2, z, z2);
                this.Q = mg6Var2;
                suVar.setAdapter(mg6Var2);
                su suVar2 = this.R;
                w86 w86Var = new w86(1, false);
                this.V = w86Var;
                suVar2.setLayoutManager(w86Var);
                if (this.T0 != null) {
                    this.S0 = new i95(context, this.resourceProvider);
                    pg6 pg6Var = new pg6(this, context, new moa(this), this, new og6(this), getResourceProvider());
                    this.R0 = pg6Var;
                    uub.h(i2, getResourceProvider(), pg6Var);
                    this.R0.addView(this.S0, sye.e(-1, 32, 55));
                    this.Q.Z = this.R0;
                    this.R.setOverScrollMode(2);
                    zd3 zd3Var = new zd3();
                    zd3Var.m = false;
                    zd3Var.C = false;
                    zd3Var.o(k63.h);
                    zd3Var.n(350L);
                    this.R.setItemAnimator(zd3Var);
                }
                this.Q.O(this.k0, false);
                this.Q.getClass();
                this.R.setVerticalScrollBarEnabled(false);
                ug6Var.addView(this.R, sye.e(-1, -1, 51));
                u87Var = this.J0;
                if (u87Var != null && (message = u87Var.k) != null && (messageMedia = message.media) != null && !TextUtils.isEmpty(messageMedia.address)) {
                    mg6 mg6Var3 = this.Q;
                    mg6Var3.I = this.J0.k.media.address;
                    mg6Var3.Q();
                }
                this.R.setOnScrollListener(new jg6(this, b3));
                ((zd3) this.R.getItemAnimator()).C = false;
                this.R.setOnItemLongClickListener(new y54(this, context, (byte) 18));
                this.R.setOnItemClickListener(new ac9(this) { // from class: dg6
                    public final /* synthetic */ wg6 b;

                    {
                        this.b = this;
                    }

                    @Override // ac9
                    public final void c(int i5, View view) {
                        u87 u87Var6;
                        TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                        byte b7 = b2;
                        wg6 wg6Var = this.b;
                        switch (b7) {
                            case 0:
                                wg6Var.q0 = -1L;
                                byte b8 = wg6Var.N0;
                                byte b9 = 7;
                                byte b10 = 6;
                                if (b8 != 4) {
                                    if (b8 != 5) {
                                        if (i5 == 1 && (u87Var6 = wg6Var.J0) != null && (!u87Var6.D3() || b8 == 6)) {
                                            i45 i45Var = wg6Var.F;
                                            if (i45Var != null) {
                                                IMapsProvider j2 = org.telegram.messenger.a.j();
                                                TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                                                i45Var.b(((qaf) j2).newCameraUpdateLatLngZoom(new wn5(geoPoint.lat, geoPoint._long), wg6Var.F.e() - 4.0f));
                                                break;
                                            }
                                        } else if (i5 == 1 && b8 != 2) {
                                            if (wg6Var.M0 != null && wg6Var.A0 != null) {
                                                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                tL_messageMediaGeo.geo = tL_geoPoint;
                                                tL_geoPoint.lat = pl.c0(wg6Var.A0.getLatitude());
                                                tL_messageMediaGeo.geo._long = pl.c0(wg6Var.A0.getLongitude());
                                                wg6Var.M0.b(tL_messageMediaGeo, wg6Var.N0, true, 0, 0L);
                                                wg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (b8 != 2 || !wg6Var.getLocationController().i(wg6Var.m0) || wg6Var.Q.d(i5) != 7) {
                                            if (b8 != 2 || !wg6Var.getLocationController().i(wg6Var.m0) || wg6Var.Q.d(i5) != 6) {
                                                if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                    Object I = wg6Var.Q.I(i5);
                                                    if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                        if (I instanceof rg6) {
                                                            rg6 rg6Var = (rg6) I;
                                                            wg6Var.q0 = rg6Var.a;
                                                            if (wg6Var.r0) {
                                                                wg6Var.r0 = false;
                                                                wg6Var.R0();
                                                            }
                                                            wg6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(rg6Var.e.a(), wg6Var.F.e() - 4.0f));
                                                            break;
                                                        }
                                                    } else {
                                                        wg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, wg6Var.N0, true, 0, 0L);
                                                        wg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (!wg6Var.getLocationController().i(wg6Var.m0)) {
                                                    wg6Var.C0(false);
                                                    break;
                                                } else {
                                                    wg6Var.getLocationController().k(wg6Var.m0);
                                                    wg6Var.Q.f();
                                                    wg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                wg6Var.C0(wg6Var.getLocationController().h(wg6Var.m0).d != Integer.MAX_VALUE);
                                                break;
                                            }
                                        } else {
                                            wg6Var.getLocationController().k(wg6Var.m0);
                                            wg6Var.Q.f();
                                            wg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        i45 i45Var2 = wg6Var.F;
                                        if (i45Var2 != null) {
                                            IMapsProvider j3 = org.telegram.messenger.a.j();
                                            TLRPC.GeoPoint geoPoint2 = wg6Var.H0.geo_point;
                                            i45Var2.b(((qaf) j3).newCameraUpdateLatLngZoom(new wn5(geoPoint2.lat, geoPoint2._long), wg6Var.F.e() - 4.0f));
                                            break;
                                        }
                                    }
                                } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) wg6Var.Q.I(i5)) != null) {
                                    if (wg6Var.m0 != 0) {
                                        qd[] qdVarArr = {new qd(3, null, wg6Var.getParentActivity())};
                                        TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                        tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                        tL_channels_editLocation.channel = wg6Var.getMessagesController().h1(-wg6Var.m0);
                                        TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                        tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                        TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                        tL_inputGeoPoint.lat = geoPoint3.lat;
                                        tL_inputGeoPoint._long = geoPoint3._long;
                                        qdVarArr[0].setOnCancelListener(new fu0(wg6Var, wg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ga5(wg6Var, qdVarArr, tL_messageMediaVenue, b10)), b9));
                                        wg6Var.showDialog(qdVarArr[0]);
                                        break;
                                    } else {
                                        wg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                        wg6Var.finishFragment();
                                        break;
                                    }
                                }
                                break;
                            default:
                                wg6Var.t0(i5);
                                break;
                        }
                    }
                });
                this.Q.P(this.O0);
                ug6Var.addView(this.P, ug6Var.indexOfChild(this.R), sye.e(-1, -1, 51));
                tn5 onCreateMapView = ((qaf) org.telegram.messenger.a.j()).onCreateMapView(context);
                this.H = onCreateMapView;
                ((fu) ((sn2) onCreateMapView).b).setAlpha(0.0f);
                tn5 tn5Var = this.H;
                sn2 sn2Var = (sn2) tn5Var;
                sn2Var.c = new eg6(this, b2);
                sn2Var.d = new eg6(this, b3);
                sn2Var.e = new fg6(this, (byte) 7);
                new Thread(new gg6(this, tn5Var, b3)).start();
                u87Var2 = this.J0;
                if (u87Var2 == null) {
                    b = b5;
                } else {
                    if (this.H0 == null) {
                        b = b5;
                        if (M0 != null && b == 4 && this.m0 != 0) {
                            FrameLayout frameLayout2 = new FrameLayout(context);
                            frameLayout2.setBackgroundResource(R.drawable.livepin);
                            this.P.addView(frameLayout2, sye.e(62, 76, 49));
                            bf0 bf0Var = new bf0(context);
                            bf0Var.setRoundRadius(pl.M(26.0f));
                            bf0Var.g(M0, new pc0(M0));
                            frameLayout2.addView(bf0Var, sye.d(52, 52.0f, 51, 5.0f, 5.0f, 0.0f, 0.0f));
                            this.U = frameLayout2;
                            frameLayout2.setTag(1);
                        }
                        if (this.U == null) {
                            ImageView k = en4.k(context, R.drawable.map_pin2);
                            this.P.addView(k, sye.e(28, 48, 49));
                            this.U = k;
                        }
                        mc9 mc9Var = new mc9(context, null);
                        this.S = mc9Var;
                        byte b7 = 8;
                        mc9Var.setVisibility(8);
                        this.S.setLayoutManager(new w86(1, false));
                        a62 a62Var2 = new a62(this, context, getResourceProvider(), b == 8);
                        this.T = a62Var2;
                        a62Var2.n = new eg6(this, b7);
                        ug6Var.addView(this.S, sye.e(-1, -1, 51));
                        this.S.setOnScrollListener(new jg6(this, b2));
                        this.S.setOnItemClickListener(new ac9(this) { // from class: dg6
                            public final /* synthetic */ wg6 b;

                            {
                                this.b = this;
                            }

                            @Override // ac9
                            public final void c(int i5, View view) {
                                u87 u87Var6;
                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                                byte b72 = b3;
                                wg6 wg6Var = this.b;
                                switch (b72) {
                                    case 0:
                                        wg6Var.q0 = -1L;
                                        byte b8 = wg6Var.N0;
                                        byte b9 = 7;
                                        byte b10 = 6;
                                        if (b8 != 4) {
                                            if (b8 != 5) {
                                                if (i5 == 1 && (u87Var6 = wg6Var.J0) != null && (!u87Var6.D3() || b8 == 6)) {
                                                    i45 i45Var = wg6Var.F;
                                                    if (i45Var != null) {
                                                        IMapsProvider j2 = org.telegram.messenger.a.j();
                                                        TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                                                        i45Var.b(((qaf) j2).newCameraUpdateLatLngZoom(new wn5(geoPoint.lat, geoPoint._long), wg6Var.F.e() - 4.0f));
                                                        break;
                                                    }
                                                } else if (i5 == 1 && b8 != 2) {
                                                    if (wg6Var.M0 != null && wg6Var.A0 != null) {
                                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                                        tL_geoPoint.lat = pl.c0(wg6Var.A0.getLatitude());
                                                        tL_messageMediaGeo.geo._long = pl.c0(wg6Var.A0.getLongitude());
                                                        wg6Var.M0.b(tL_messageMediaGeo, wg6Var.N0, true, 0, 0L);
                                                        wg6Var.finishFragment();
                                                        break;
                                                    }
                                                } else if (b8 != 2 || !wg6Var.getLocationController().i(wg6Var.m0) || wg6Var.Q.d(i5) != 7) {
                                                    if (b8 != 2 || !wg6Var.getLocationController().i(wg6Var.m0) || wg6Var.Q.d(i5) != 6) {
                                                        if ((i5 != 2 || b8 != 1) && ((i5 != 1 || b8 != 2) && (i5 != 3 || b8 != 3))) {
                                                            Object I = wg6Var.Q.I(i5);
                                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                                if (I instanceof rg6) {
                                                                    rg6 rg6Var = (rg6) I;
                                                                    wg6Var.q0 = rg6Var.a;
                                                                    if (wg6Var.r0) {
                                                                        wg6Var.r0 = false;
                                                                        wg6Var.R0();
                                                                    }
                                                                    wg6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(rg6Var.e.a(), wg6Var.F.e() - 4.0f));
                                                                    break;
                                                                }
                                                            } else {
                                                                wg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, wg6Var.N0, true, 0, 0L);
                                                                wg6Var.finishFragment();
                                                                break;
                                                            }
                                                        } else if (!wg6Var.getLocationController().i(wg6Var.m0)) {
                                                            wg6Var.C0(false);
                                                            break;
                                                        } else {
                                                            wg6Var.getLocationController().k(wg6Var.m0);
                                                            wg6Var.Q.f();
                                                            wg6Var.finishFragment();
                                                            break;
                                                        }
                                                    } else {
                                                        wg6Var.C0(wg6Var.getLocationController().h(wg6Var.m0).d != Integer.MAX_VALUE);
                                                        break;
                                                    }
                                                } else {
                                                    wg6Var.getLocationController().k(wg6Var.m0);
                                                    wg6Var.Q.f();
                                                    wg6Var.finishFragment();
                                                    break;
                                                }
                                            } else {
                                                i45 i45Var2 = wg6Var.F;
                                                if (i45Var2 != null) {
                                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                                    TLRPC.GeoPoint geoPoint2 = wg6Var.H0.geo_point;
                                                    i45Var2.b(((qaf) j3).newCameraUpdateLatLngZoom(new wn5(geoPoint2.lat, geoPoint2._long), wg6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            }
                                        } else if (i5 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) wg6Var.Q.I(i5)) != null) {
                                            if (wg6Var.m0 != 0) {
                                                qd[] qdVarArr = {new qd(3, null, wg6Var.getParentActivity())};
                                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                                tL_channels_editLocation.channel = wg6Var.getMessagesController().h1(-wg6Var.m0);
                                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                                tL_inputGeoPoint._long = geoPoint3._long;
                                                qdVarArr[0].setOnCancelListener(new fu0(wg6Var, wg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ga5(wg6Var, qdVarArr, tL_messageMediaVenue, b10)), b9));
                                                wg6Var.showDialog(qdVarArr[0]);
                                                break;
                                            } else {
                                                wg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                                wg6Var.finishFragment();
                                                break;
                                            }
                                        }
                                        break;
                                    default:
                                        wg6Var.t0(i5);
                                        break;
                                }
                            }
                        });
                        u87 u87Var6 = this.J0;
                        if (u87Var6 != null && b == 6) {
                            mg6 mg6Var4 = this.Q;
                            mg6Var4.O = u87Var6;
                            mg6Var4.f();
                        }
                        for (int i5 = 0; i5 < 2; i5++) {
                            UndoView undoView = new UndoView(context);
                            UndoView[] undoViewArr = this.x;
                            undoViewArr[i5] = undoView;
                            undoView.setAdditionalTranslationY(pl.M(10.0f));
                            undoViewArr[i5].setTranslationZ(pl.M(5.0f));
                            FrameLayout.LayoutParams d = sye.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f);
                            d.bottomMargin = pl.M(29.0f) + this.h0 + d.bottomMargin;
                            this.P.addView(undoViewArr[i5], d);
                        }
                        if (this.J0 == null && this.H0 == null && this.I0 != null) {
                            this.K0 = true;
                            ImageView imageView6 = this.a;
                            int i6 = wtb.lj;
                            uub.s(imageView6, i6, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                            this.a.setTag(Integer.valueOf(i6));
                        }
                        dh0 baseSimpleGlass = getBaseSimpleGlass();
                        View view = new View(context);
                        this.navigationBarFadeView = view;
                        view.setBackground(baseSimpleGlass.d(view));
                        ug6Var.addView(this.navigationBarFadeView, sye.e(-1, 0, 80));
                        baseSimpleGlass.k(ug6Var, this.simpleActionBar, getResourceProvider());
                        baseSimpleGlass.o = new ks0(this, (byte) 5);
                        this.simpleActionBar.setBackground(null);
                        this.glassEngine.b(this.R);
                        mc9 mc9Var2 = this.S;
                        if (mc9Var2 != null) {
                            this.glassEngine.b(mc9Var2);
                        }
                        if (baseSimpleGlass.g != null && mka.f()) {
                            this.e0 = new ko6(new fg6(this, (byte) 2));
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
        gk5 gk5Var3 = new gk5(context, 1);
        this.s = gk5Var3;
        gk5Var3.setLayerType(i, null);
        gk5 gk5Var22 = this.s;
        gk5Var22.d = 4000L;
        gk5Var22.o(1.0f, -21.0f);
        this.s.setPadding(0, pl.M(4.0f), 0, 0);
        this.s.l(getBaseSimpleGlass().c);
        this.X.addView(this.s, sye.d(-1, -2.0f, 51, 8.0f, 56.0f, 8.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        this.e.setGravity(1);
        this.e.setPadding(0, pl.M(160.0f), 0, 0);
        this.e.setVisibility(8);
        ug6Var.addView(this.e, sye.c(-1.0f, -1));
        this.e.setOnTouchListener(new e12((byte) 13));
        ImageView imageView52 = new ImageView(context);
        this.f = imageView52;
        imageView52.setImageResource(R.drawable.location_empty);
        uub.s(this.f, wtb.W5, getResourceProvider(), mode);
        this.e.addView(this.f, sye.o(-2, -2));
        TextView textView32 = new TextView(context);
        this.h = textView32;
        int i42 = wtb.X5;
        uub.X(textView32, i42, getResourceProvider());
        this.h.setGravity(17);
        this.h.setTypeface(pl.o());
        this.h.setTextSize(1, 17.0f);
        this.h.setText(qf6.M0(2131747897, null));
        TextView m2 = op8.m(this.e, this.h, sye.t(-2, -2, 17, 0, 11, 0, 0), context);
        this.n = m2;
        uub.X(m2, i42, getResourceProvider());
        this.n.setGravity(17);
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
        this.e.addView(this.n, sye.t(-2, -2, 17, 0, 6, 0, 0));
        this.R = new su((byte) 25, context, (Object) this);
        hm0 c22 = getBaseSimpleGlass().f.c(this.R, null, false);
        mm0 mm0Var2 = new mm0(getResourceProvider());
        mm0Var2.e = new w00((byte) 21);
        mm0Var2.f(-1, 553648127);
        mm0Var2.e(0, 0);
        mm0Var2.d(372454195, 0);
        float O2 = pl.O(8.0f);
        float f2 = -pl.O(0.6666667f);
        mm0Var2.n = O2;
        mm0Var2.r = f2;
        mm0Var2.f = pl.O(0.55f);
        mm0Var2.h = 0.0f;
        c22.q(mm0Var2);
        c22.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        c22.r(pl.M(12.0f));
        this.Z = c22;
        su suVar3 = this.R;
        long j2 = this.m0;
        stb resourceProvider22 = getResourceProvider();
        boolean z32 = this.w;
        if (b5 != 8) {
        }
        mg6 mg6Var22 = new mg6(this, context, this.N0, j2, resourceProvider22, z, z2);
        this.Q = mg6Var22;
        suVar3.setAdapter(mg6Var22);
        su suVar22 = this.R;
        w86 w86Var2 = new w86(1, false);
        this.V = w86Var2;
        suVar22.setLayoutManager(w86Var2);
        if (this.T0 != null) {
        }
        this.Q.O(this.k0, false);
        this.Q.getClass();
        this.R.setVerticalScrollBarEnabled(false);
        ug6Var.addView(this.R, sye.e(-1, -1, 51));
        u87Var = this.J0;
        if (u87Var != null) {
            mg6 mg6Var32 = this.Q;
            mg6Var32.I = this.J0.k.media.address;
            mg6Var32.Q();
        }
        this.R.setOnScrollListener(new jg6(this, b3));
        ((zd3) this.R.getItemAnimator()).C = false;
        this.R.setOnItemLongClickListener(new y54(this, context, (byte) 18));
        this.R.setOnItemClickListener(new ac9(this) { // from class: dg6
            public final /* synthetic */ wg6 b;

            {
                this.b = this;
            }

            @Override // ac9
            public final void c(int i52, View view2) {
                u87 u87Var62;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue;
                byte b72 = b2;
                wg6 wg6Var = this.b;
                switch (b72) {
                    case 0:
                        wg6Var.q0 = -1L;
                        byte b8 = wg6Var.N0;
                        byte b9 = 7;
                        byte b10 = 6;
                        if (b8 != 4) {
                            if (b8 != 5) {
                                if (i52 == 1 && (u87Var62 = wg6Var.J0) != null && (!u87Var62.D3() || b8 == 6)) {
                                    i45 i45Var = wg6Var.F;
                                    if (i45Var != null) {
                                        IMapsProvider j22 = org.telegram.messenger.a.j();
                                        TLRPC.GeoPoint geoPoint = wg6Var.J0.k.media.geo;
                                        i45Var.b(((qaf) j22).newCameraUpdateLatLngZoom(new wn5(geoPoint.lat, geoPoint._long), wg6Var.F.e() - 4.0f));
                                        break;
                                    }
                                } else if (i52 == 1 && b8 != 2) {
                                    if (wg6Var.M0 != null && wg6Var.A0 != null) {
                                        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                                        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
                                        tL_messageMediaGeo.geo = tL_geoPoint;
                                        tL_geoPoint.lat = pl.c0(wg6Var.A0.getLatitude());
                                        tL_messageMediaGeo.geo._long = pl.c0(wg6Var.A0.getLongitude());
                                        wg6Var.M0.b(tL_messageMediaGeo, wg6Var.N0, true, 0, 0L);
                                        wg6Var.finishFragment();
                                        break;
                                    }
                                } else if (b8 != 2 || !wg6Var.getLocationController().i(wg6Var.m0) || wg6Var.Q.d(i52) != 7) {
                                    if (b8 != 2 || !wg6Var.getLocationController().i(wg6Var.m0) || wg6Var.Q.d(i52) != 6) {
                                        if ((i52 != 2 || b8 != 1) && ((i52 != 1 || b8 != 2) && (i52 != 3 || b8 != 3))) {
                                            Object I = wg6Var.Q.I(i52);
                                            if (!(I instanceof TLRPC.TL_messageMediaVenue)) {
                                                if (I instanceof rg6) {
                                                    rg6 rg6Var = (rg6) I;
                                                    wg6Var.q0 = rg6Var.a;
                                                    if (wg6Var.r0) {
                                                        wg6Var.r0 = false;
                                                        wg6Var.R0();
                                                    }
                                                    wg6Var.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngZoom(rg6Var.e.a(), wg6Var.F.e() - 4.0f));
                                                    break;
                                                }
                                            } else {
                                                wg6Var.M0.b((TLRPC.TL_messageMediaVenue) I, wg6Var.N0, true, 0, 0L);
                                                wg6Var.finishFragment();
                                                break;
                                            }
                                        } else if (!wg6Var.getLocationController().i(wg6Var.m0)) {
                                            wg6Var.C0(false);
                                            break;
                                        } else {
                                            wg6Var.getLocationController().k(wg6Var.m0);
                                            wg6Var.Q.f();
                                            wg6Var.finishFragment();
                                            break;
                                        }
                                    } else {
                                        wg6Var.C0(wg6Var.getLocationController().h(wg6Var.m0).d != Integer.MAX_VALUE);
                                        break;
                                    }
                                } else {
                                    wg6Var.getLocationController().k(wg6Var.m0);
                                    wg6Var.Q.f();
                                    wg6Var.finishFragment();
                                    break;
                                }
                            } else {
                                i45 i45Var2 = wg6Var.F;
                                if (i45Var2 != null) {
                                    IMapsProvider j3 = org.telegram.messenger.a.j();
                                    TLRPC.GeoPoint geoPoint2 = wg6Var.H0.geo_point;
                                    i45Var2.b(((qaf) j3).newCameraUpdateLatLngZoom(new wn5(geoPoint2.lat, geoPoint2._long), wg6Var.F.e() - 4.0f));
                                    break;
                                }
                            }
                        } else if (i52 == 1 && (tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) wg6Var.Q.I(i52)) != null) {
                            if (wg6Var.m0 != 0) {
                                qd[] qdVarArr = {new qd(3, null, wg6Var.getParentActivity())};
                                TLRPC.TL_channels_editLocation tL_channels_editLocation = new TLRPC.TL_channels_editLocation();
                                tL_channels_editLocation.address = tL_messageMediaVenue.address;
                                tL_channels_editLocation.channel = wg6Var.getMessagesController().h1(-wg6Var.m0);
                                TLRPC.TL_inputGeoPoint tL_inputGeoPoint = new TLRPC.TL_inputGeoPoint();
                                tL_channels_editLocation.geo_point = tL_inputGeoPoint;
                                TLRPC.GeoPoint geoPoint3 = tL_messageMediaVenue.geo;
                                tL_inputGeoPoint.lat = geoPoint3.lat;
                                tL_inputGeoPoint._long = geoPoint3._long;
                                qdVarArr[0].setOnCancelListener(new fu0(wg6Var, wg6Var.getConnectionsManager().sendRequest(tL_channels_editLocation, new ga5(wg6Var, qdVarArr, tL_messageMediaVenue, b10)), b9));
                                wg6Var.showDialog(qdVarArr[0]);
                                break;
                            } else {
                                wg6Var.M0.b(tL_messageMediaVenue, 4, true, 0, 0L);
                                wg6Var.finishFragment();
                                break;
                            }
                        }
                        break;
                    default:
                        wg6Var.t0(i52);
                        break;
                }
            }
        });
        this.Q.P(this.O0);
        ug6Var.addView(this.P, ug6Var.indexOfChild(this.R), sye.e(-1, -1, 51));
        tn5 onCreateMapView2 = ((qaf) org.telegram.messenger.a.j()).onCreateMapView(context);
        this.H = onCreateMapView2;
        ((fu) ((sn2) onCreateMapView2).b).setAlpha(0.0f);
        tn5 tn5Var2 = this.H;
        sn2 sn2Var2 = (sn2) tn5Var2;
        sn2Var2.c = new eg6(this, b2);
        sn2Var2.d = new eg6(this, b3);
        sn2Var2.e = new fg6(this, (byte) 7);
        new Thread(new gg6(this, tn5Var2, b3)).start();
        u87Var2 = this.J0;
        if (u87Var2 == null) {
        }
    }

    public final void d0() {
        if (this.fragmentView == null || this.R == null) {
            return;
        }
        gu5 gu5Var = this.mSystemInsets;
        int i = gu5Var.b;
        int i2 = gu5Var.d;
        FrameLayout frameLayout = this.X;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int h = dh0.h(i) - pl.M(6.0f);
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
            dh0.i(this.S, i, i2, a.getCurrentActionBarHeight(), 0);
        }
        if (this.fragmentView.getMeasuredHeight() > 0) {
            n0(false);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mg6 mg6Var;
        mg6 mg6Var2;
        if (i == es7.s) {
            removeSelfFromStack(true);
            return;
        }
        if (i == es7.y4) {
            this.k0 = false;
            mg6 mg6Var3 = this.Q;
            if (mg6Var3 != null) {
                mg6Var3.O(false, false);
            }
            L0();
            return;
        }
        if (i == es7.z4) {
            this.k0 = true;
            mg6 mg6Var4 = this.Q;
            if (mg6Var4 != null) {
                mg6Var4.O(true, false);
                return;
            }
            return;
        }
        if (i == es7.G4) {
            mg6 mg6Var5 = this.Q;
            if (mg6Var5 != null) {
                mg6Var5.f();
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
                u87 u87Var = (u87) arrayList.get(i3);
                boolean D3 = u87Var.D3();
                TLRPC.Message message = u87Var.k;
                if (D3) {
                    c0(message);
                    z = true;
                } else if ((message.action instanceof TLRPC.TL_messageActionGeoProximityReached) && vh3.D(u87.B0(message))) {
                    this.c.setImageResource(R.drawable.msg_location_alert);
                    em4 em4Var = this.L;
                    if (em4Var != null) {
                        em4Var.A();
                        this.L = null;
                    }
                }
            }
            if (!z || (mg6Var2 = this.Q) == null) {
                return;
            }
            mg6Var2.N(this.o0);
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
                u87 u87Var2 = (u87) arrayList2.get(i4);
                if (u87Var2.D3()) {
                    TLRPC.Message message2 = u87Var2.k;
                    TLRPC.Peer peer = message2.from_id;
                    rg6 rg6Var = (rg6) this.p0.f(peer != null ? u87.C1(peer) : u87.B0(message2));
                    if (rg6Var != null) {
                        jh6 h = getLocationController().h(longValue);
                        if (h == null || h.b != u87Var2.f1()) {
                            TLRPC.Message message3 = u87Var2.k;
                            rg6Var.b = message3;
                            TLRPC.GeoPoint geoPoint = message3.media.geo;
                            wn5 wn5Var = new wn5(geoPoint.lat, geoPoint._long);
                            rg6Var.e.b(wn5Var);
                            if (this.q0 == rg6Var.a) {
                                this.F.b(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLng(rg6Var.e.a()));
                            }
                            h45 h45Var = rg6Var.f;
                            if (h45Var != null) {
                                h45Var.a();
                                rg6Var.f.b(wn5Var);
                                int i5 = u87Var2.k.media.heading;
                                if (i5 != 0) {
                                    rg6Var.f.c(i5);
                                    if (!rg6Var.g) {
                                        rg6Var.f.a.a(wzd.b(R.drawable.map_pin_cone2));
                                        rg6Var.g = true;
                                    }
                                } else if (rg6Var.g) {
                                    rg6Var.f.c(0.0f);
                                    rg6Var.f.a.a(wzd.b(R.drawable.map_pin_circle));
                                    rg6Var.g = false;
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (z2 && (mg6Var = this.Q) != null) {
                mg6Var.f();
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
        int i = wtb.h5;
        int themedColor = getThemedColor(i);
        Paint paint = this.g0;
        paint.setColor(themedColor);
        canvas.drawRect(rectF, paint);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        mc9 mc9Var = this.S;
        if (mc9Var != null && mc9Var.getVisibility() == 0) {
            mc9 mc9Var2 = this.S;
            sl0.a(mc9Var2, canvas, rectF, mc9Var2, viewGroup);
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
            tn5 tn5Var = this.H;
            fu fuVar = tn5Var != null ? (fu) ((sn2) tn5Var).b : null;
            if (fuVar != null && fuVar.getParent() == this.P && fuVar.getVisibility() == 0 && fuVar.getAlpha() > 0.0f) {
                TextureView textureView = this.d0;
                RectF rectF2 = this.f0;
                if (textureView != null && textureView.isAttachedToWindow() && zoc.c(this.d0, this.P, rectF2)) {
                    if (fuVar.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(rectF2, (int) (fuVar.getAlpha() * 255.0f));
                    } else {
                        canvas.save();
                    }
                    canvas.translate(rectF2.left, rectF2.top);
                    this.d0.draw(canvas);
                    canvas.restore();
                } else if (this.e0 != null) {
                    rectF2.set(fuVar.getX(), fuVar.getY(), fuVar.getX() + fuVar.getWidth(), fuVar.getY() + fuVar.getHeight());
                    this.e0.a(canvas, rectF2, fuVar.getAlpha());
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
            int M = pl.M(22.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            su suVar = this.R;
            sl0.a(suVar, canvas2, rectF, suVar, viewGroup);
            canvas2.restore();
        }
    }

    public final void f0() {
        hm0 hm0Var = this.Z;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        su suVar = this.R;
        if (suVar != null) {
            suVar.invalidate();
        }
        if (this.F != null) {
            int i = pl.B(getThemedColor(wtb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
            boolean z = this.i0;
            if (i != 0) {
                if (!z) {
                    this.i0 = true;
                    this.F.i(((qaf) org.telegram.messenger.a.j()).loadRawResourceStyle(org.telegram.messenger.a.b, i));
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
                    int i = wtb.L5;
                    alertDialog$Builder.l(R.raw.permission_request_location, 72, getThemedColor(i), null);
                    alertDialog$Builder.m(i, getResourceProvider());
                    alertDialog$Builder.a.U = qf6.M0(2131749293, null);
                    alertDialog$Builder.j(qf6.M0(2131751763, null), new eg6(this, (byte) 5));
                    alertDialog$Builder.g(qf6.M0(2131752562, null), null);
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
            arrayList.add(new wub(undoViewArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.wj));
            i++;
        }
        arrayList.add(new wub(this.R, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        ira iraVar = this.r;
        arrayList.add(new wub(iraVar != null ? iraVar.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.j5));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.jj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.kj));
        arrayList.add(new wub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.pj));
        arrayList.add(new wub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.ej));
        arrayList.add(new wub(this.R, 393216, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.hj));
        arrayList.add(new wub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.dj));
        arrayList.add(new wub(this.R, 393248, new Class[]{maa.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, wtb.gj));
        arrayList.add(new wub(this.R, 196608, new Class[]{lh6.class}, new String[]{"frameLayout"}, (Drawable[]) null, (vub) null, wtb.Hi));
        return arrayList;
    }

    public final void h0(int i) {
        p7f vxeVar;
        if (this.F == null) {
            return;
        }
        boolean z = false;
        List<ao5> asList = Arrays.asList(new zn5(), new yn5());
        pn5 onCreateCircleOptions = ((qaf) org.telegram.messenger.a.j()).onCreateCircleOptions();
        double latitude = this.z0.getLatitude();
        double longitude = this.z0.getLongitude();
        pj2 pj2Var = (pj2) ((ap3) onCreateCircleOptions).b;
        LatLng latLng = new LatLng(latitude, longitude);
        pj2Var.getClass();
        pj2Var.a = latLng;
        double d = i;
        pj2 pj2Var2 = (pj2) ((ap3) onCreateCircleOptions).b;
        pj2Var2.b = d;
        if (s0()) {
            pj2Var2.d = -1771658281;
            pj2Var2.e = 476488663;
        } else {
            pj2Var2.d = -1774024971;
            pj2Var2.e = 474121973;
        }
        ArrayList arrayList = new ArrayList();
        for (ao5 ao5Var : asList) {
            if (ao5Var instanceof zn5) {
                arrayList.add(new y73(20.0f, (byte) 1));
            } else if (ao5Var instanceof yn5) {
                arrayList.add(new y73(20.0f, (byte) 0));
            }
        }
        pj2Var2.r = arrayList;
        pj2Var2.c = 2.0f;
        i45 i45Var = this.F;
        up4 up4Var = i45Var.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, pj2Var2);
            Parcel Q = iheVar.Q(R, 35);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i2 = f3f.b;
            if (readStrongBinder == null) {
                vxeVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
                vxeVar = queryLocalInterface instanceof p7f ? (p7f) queryLocalInterface : new vxe(readStrongBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate", (byte) 6);
            }
            Q.recycle();
            nj2 nj2Var = new nj2(vxeVar);
            em4 em4Var = new em4(i45Var, nj2Var, z, (byte) 4);
            i45Var.c.put(nj2Var, em4Var);
            this.L = em4Var;
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final Bitmap i0(rg6 rg6Var) {
        Bitmap bitmap = null;
        try {
            Bitmap createBitmap = Bitmap.createBitmap(pl.M(62.0f), pl.M(85.0f), Bitmap.Config.ARGB_8888);
            try {
                createBitmap.eraseColor(0);
                Canvas canvas = new Canvas(createBitmap);
                Drawable drawable = org.telegram.messenger.a.b.getResources().getDrawable(R.drawable.map_pin_photo);
                drawable.setBounds(0, 0, pl.M(62.0f), pl.M(85.0f));
                drawable.draw(canvas);
                Paint paint = new Paint(1);
                RectF rectF = new RectF();
                canvas.save();
                canvas.save();
                pc0 pc0Var = new pc0((stb) null);
                TLRPC.User user = rg6Var.c;
                if (user != null) {
                    pc0Var.q(user);
                } else {
                    TLRPC.Chat chat = rg6Var.d;
                    if (chat != null) {
                        pc0Var.p(chat);
                    }
                }
                canvas.translate(pl.M(6.0f), pl.M(6.0f));
                pc0Var.setBounds(0, 0, pl.M(50.0f), pl.M(50.0f));
                pc0Var.draw(canvas);
                canvas.restore();
                ImageReceiver imageReceiver = rg6Var.h;
                Bitmap n = (imageReceiver == null || !imageReceiver.C()) ? null : rg6Var.h.n();
                if (n != null && !n.isRecycled()) {
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(n, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    float M = pl.M(50.0f) / n.getWidth();
                    matrix.postScale(M, M);
                    matrix.postTranslate(pl.M(6.0f), pl.M(6.0f));
                    paint.setShader(bitmapShader);
                    bitmapShader.setLocalMatrix(matrix);
                    rectF.set(pl.M(6.0f), pl.M(6.0f), pl.M(56.0f), pl.M(56.0f));
                    canvas.drawRoundRect(rectF, pl.M(25.0f), pl.M(25.0f), paint);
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
        return mo2.h(getThemedColor(wtb.d6)) > 0.699999988079071d;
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
        return this instanceof jv1;
    }

    public final void k0(ArrayList arrayList) {
        rn5 onCreateLatLngBoundsBuilder = this.n0 ? ((qaf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder() : null;
        int currentTime = getConnectionsManager().getCurrentTime();
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
            int i2 = message.date;
            TLRPC.MessageMedia messageMedia = message.media;
            int i3 = messageMedia.period;
            if (i2 + i3 > currentTime || i3 == Integer.MAX_VALUE) {
                if (onCreateLatLngBoundsBuilder != null) {
                    TLRPC.GeoPoint geoPoint = messageMedia.geo;
                    ((oz3) onCreateLatLngBoundsBuilder).C(new wn5(geoPoint.lat, geoPoint._long));
                }
                c0(message);
                if (this.c.getVisibility() != 8 && u87.C1(message.from_id) != getUserConfig().e()) {
                    this.c.setVisibility(0);
                    this.E = true;
                    this.c.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).setListener(new be5((Object) this, (byte) 14)).start();
                }
            }
        }
        if (onCreateLatLngBoundsBuilder != null) {
            if (this.n0) {
                this.R.A0(0, pl.M(99.0f), null);
            }
            this.n0 = false;
            this.Q.N(this.o0);
            if (this.J0.D3()) {
                try {
                    oz3 oz3Var = (oz3) onCreateLatLngBoundsBuilder;
                    wn5 a = oz3Var.z().a();
                    wn5 z0 = z0(a, 100.0d, 100.0d);
                    oz3Var.C(z0(a, -100.0d, -100.0d));
                    oz3Var.C(z0);
                    g45 z = oz3Var.z();
                    if (arrayList.size() > 1) {
                        try {
                            on5 newCameraUpdateLatLngBounds = ((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(z, pl.M(113.0f));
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
                rg6 rg6Var = (rg6) arrayList2.get(i2);
                h45 h45Var = rg6Var.e;
                if (h45Var != null && (message = rg6Var.b) != null && (messageMedia = message.media) != null && ((i = messageMedia.period) == Integer.MAX_VALUE || message.date + i > currentTime)) {
                    arrayList.add(h45Var.a());
                }
            }
            boolean z4 = this.p0.f(getUserConfig().e()) != null;
            Location location = this.z0;
            if (location != null && !z4) {
                arrayList.add(new wn5(location.getLatitude(), this.z0.getLongitude()));
            }
            if (arrayList.size() >= 2) {
                try {
                    rn5 onCreateLatLngBoundsBuilder = ((qaf) org.telegram.messenger.a.j()).onCreateLatLngBoundsBuilder();
                    int size2 = arrayList.size();
                    double d = -1.7976931348623157E308d;
                    int i3 = 0;
                    double d2 = Double.MAX_VALUE;
                    double d3 = Double.MAX_VALUE;
                    double d4 = -1.7976931348623157E308d;
                    while (i3 < size2) {
                        wn5 wn5Var = (wn5) arrayList.get(i3);
                        z = z3;
                        try {
                            ((oz3) onCreateLatLngBoundsBuilder).C(wn5Var);
                            int i4 = size2;
                            z2 = true;
                            try {
                                double d5 = wn5Var.a;
                                if (d5 < d2) {
                                    d2 = d5;
                                }
                                if (d5 > d) {
                                    d = d5;
                                }
                                double d6 = wn5Var.b;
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
                        oz3 oz3Var = (oz3) onCreateLatLngBoundsBuilder;
                        oz3Var.C(new wn5(1.3499999414033853E-4d + d7, d8 + Math.toDegrees(15.0d / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                        oz3Var.C(new wn5(d7 - 1.3499999414033853E-4d, d8 + Math.toDegrees((-15.0d) / (Math.cos(Math.toRadians(d7)) * 6366198.0d))));
                    }
                    this.F.c(((qaf) org.telegram.messenger.a.j()).newCameraUpdateLatLngBounds(((oz3) onCreateLatLngBoundsBuilder).z(), pl.M(60.0f)));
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
                    this.O0 = x07.x(66.0f, measuredHeight, i);
                } else if (b == 2) {
                    this.O0 = x07.x(73.0f, measuredHeight, i);
                } else {
                    this.O0 = x07.x(66.0f, measuredHeight, i);
                }
                pg6 pg6Var = this.R0;
                if (pg6Var != null && pg6Var.Y(8) > 0) {
                    this.O0 -= pl.M(200.0f);
                }
                this.c0 = pl.M(100.0f) + (measuredHeight - this.O0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P.getLayoutParams();
                layoutParams.height = pl.M(29.0f) + this.O0;
                this.P.setLayoutParams(layoutParams);
                this.Q.P(this.O0);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ((fu) ((sn2) this.H).b).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = p0();
                    i45 i45Var = this.F;
                    if (i45Var != null) {
                        i45Var.n(pl.M(70.0f), 0, pl.M(70.0f), o0());
                    }
                    ((fu) ((sn2) this.H).b).setLayoutParams(layoutParams2);
                }
                this.Q.f();
                if (!z) {
                    N0(false);
                    return;
                }
                byte b2 = 3;
                int i2 = b == 3 ? 73 : (b == 1 || b == 2) ? 66 : 0;
                this.V.g1(0, -pl.M(i2));
                N0(false);
                this.R.post(new jx1(this, i2, b2));
            }
        }
    }

    public final int o0() {
        return pl.M(10.0f) + this.h0 + this.c0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        l29 l29Var = this.O;
        if (l29Var == null) {
            tn5 tn5Var = this.H;
            if (tn5Var == null || ((GLSurfaceView) ((sn2) tn5Var).f) == null || this.J) {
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
        u87 u87Var = this.J0;
        if (u87Var != null && u87Var.D3()) {
            getNotificationCenter().b(this, 1);
            getNotificationCenter().b(this, es7.m0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ko6 ko6Var = this.e0;
        if (ko6Var != null) {
            ko6Var.i = true;
            ko6Var.g = false;
            ko6Var.f();
            ko6Var.d = null;
            ko6Var.e = null;
            ko6Var.f = null;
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
                ((oo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        this.C0 = null;
        this.D0 = null;
        try {
            tn5 tn5Var = this.H;
            if (tn5Var != null) {
                ((sn2) tn5Var).y();
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        UndoView undoView = this.x[0];
        if (undoView != null) {
            undoView.d(0, true);
        }
        mg6 mg6Var = this.Q;
        if (mg6Var != null) {
            mg6Var.F();
        }
        a62 a62Var = this.T;
        if (a62Var != null) {
            a62Var.F();
        }
        fg6 fg6Var = this.Q0;
        if (fg6Var != null) {
            pl.r(fg6Var);
            this.Q0 = null;
        }
        ArrayList arrayList = this.o0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rg6 rg6Var = (rg6) arrayList.get(i);
            ImageReceiver imageReceiver = rg6Var.h;
            if (imageReceiver != null) {
                imageReceiver.K();
                rg6Var.h = null;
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
        tn5 tn5Var = this.H;
        if (tn5Var == null || !this.x0 || (ys9Var = (ys9) ((o3c) ((fu) ((sn2) tn5Var).b).b).b) == null) {
            return;
        }
        try {
            r7f r7fVar = (r7f) ys9Var.c;
            r7fVar.V(r7fVar.R(), 6);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tn5 tn5Var = this.H;
        if (tn5Var != null && this.x0) {
            try {
                ((sn2) tn5Var).z();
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
                ((oo3) org.telegram.messenger.a.i()).removeLocationUpdates(this.G0);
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
        pl.X2(getParentActivity(), this.classGuid);
        pl.A2(getParentActivity(), this.classGuid);
        tn5 tn5Var = this.H;
        if (tn5Var != null && this.x0) {
            try {
                ((sn2) tn5Var).A();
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
        fg6 fg6Var = this.Q0;
        if (fg6Var != null) {
            pl.r(fg6Var);
            pl.f3(this.Q0, 5000L);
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
            this.r.getSearchField().setCursorColor(getThemedColor(wtb.j5));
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
            if (((fu) ((sn2) this.H).b).getParent() instanceof ViewGroup) {
                ((ViewGroup) ((fu) ((sn2) this.H).b).getParent()).removeView((fu) ((sn2) this.H).b);
            }
        } catch (Exception unused) {
        }
        b6 b6Var = this.P;
        if (b6Var != null) {
            b6Var.addView((fu) ((sn2) this.H).b, 0, sye.e(-1, p0(), 51));
            N0(false);
            y0();
            D0();
            return;
        }
        View view = this.fragmentView;
        if (view != null) {
            ((FrameLayout) view).addView((fu) ((sn2) this.H).b, 0, sye.e(-1, -1, 51));
        }
    }

    public final int p0() {
        return pl.M(10.0f) + this.O0 + this.c0;
    }

    public final boolean q0() {
        ArrayList arrayList = (ArrayList) getLocationController().c.f(u87.B0(this.J0.k));
        if (arrayList == null || !arrayList.isEmpty()) {
            arrayList = null;
        } else {
            k0(arrayList);
        }
        if (vh3.y(this.m0)) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.m0));
            if (oe2.T(M0) && !M0.megagroup) {
                return false;
            }
        }
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        long B0 = u87.B0(this.J0.k);
        tL_messages_getRecentLocations.peer = getMessagesController().j1(B0);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new ww2(this, B0, (byte) 1));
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
        return (getResourceProvider() == null && wtb.I.o()) || pl.B(getThemedColor(wtb.d6)) < 0.721f;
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
        i45 i45Var = this.F;
        if (equals) {
            e = i45Var.e();
            f = 4.0f;
        } else {
            e = i45Var.e();
            f = 9.0f;
        }
        float f2 = e - f;
        i45 i45Var2 = this.F;
        IMapsProvider j = org.telegram.messenger.a.j();
        TLRPC.GeoPoint geoPoint = H.geo;
        i45Var2.b(((qaf) j).newCameraUpdateLatLngZoom(new wn5(geoPoint.lat, geoPoint._long), f2));
        Location location = this.A0;
        if (location != null) {
            location.setLatitude(H.geo.lat);
            this.A0.setLongitude(H.geo._long);
        }
        this.Q.L(this.A0);
    }

    public final /* synthetic */ void u0() {
        fg6 fg6Var;
        getLocationController().j(this.m0);
        if (this.isPaused || (fg6Var = this.Q0) == null) {
            return;
        }
        pl.f3(fg6Var, 5000L);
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
        jh6 h = getLocationController().h(this.m0);
        if (h != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().j1(h.a);
            tL_messages_editMessage.id = h.b;
            tL_messages_editMessage.flags |= TLObject.FLAG_14;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = false;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPoint();
            Location location = kh6.f(this.currentAccount).s;
            tL_messages_editMessage.media.geo_point.lat = pl.c0(location.getLatitude());
            tL_messages_editMessage.media.geo_point._long = pl.c0(location.getLongitude());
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
            inputMedia.heading = kh6.e(location);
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
            u87 u87Var = h.h;
            if (u87Var != null && (message = u87Var.k) != null && (messageMedia = message.media) != null) {
                messageMedia.period = i6;
                getMessagesStorage().t1(h.h.k, null, null, true);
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
        if (imageView == null || imageView.getVisibility() != 0 || this.E || (i = (e1 = ah7.e1()).getInt("proximityhint", 0)) >= 3) {
            return;
        }
        e1.edit().putInt("proximityhint", i + 1).commit();
        if (vh3.D(this.m0)) {
            this.s.u(qf6.a0("ProximityTooltioUser", null, 2131746326, mhc.k(getMessagesController().X1(Long.valueOf(this.m0)), true)));
        } else {
            this.s.u(qf6.M0(2131746327, null));
        }
        this.s.w();
    }
}
