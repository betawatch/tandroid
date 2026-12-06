// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wr0 {
    public static final HashMap g = new HashMap();
    public final Context a;
    public final int b;
    public final long c;
    public boolean d;
    public boolean e;
    public final HashSet f;

    public wr0(Context context, int i, long j) {
        HashSet hashSet = new HashSet();
        this.f = hashSet;
        this.a = context;
        this.b = i;
        this.c = j;
        SharedPreferences sharedPreferences = context.getSharedPreferences("botlocation_" + i, 0);
        this.d = sharedPreferences.getBoolean(j + "_requested", false);
        boolean z = sharedPreferences.getBoolean(j + "_granted", false);
        this.e = z;
        if (!z || a()) {
            return;
        }
        this.e = false;
        this.d = false;
        j();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public static void b() {
        Context context = a.b;
        if (context == null) {
            return;
        }
        for (int i = 0; i < 4; i++) {
            context.getSharedPreferences("botlocation_" + i, 0).edit().clear().apply();
        }
        g.clear();
    }

    public static wr0 d(Context context, int i, long j) {
        Pair pair = new Pair(Integer.valueOf(i), Long.valueOf(j));
        HashMap hashMap = g;
        wr0 wr0Var = (wr0) hashMap.get(pair);
        if (wr0Var != null) {
            return wr0Var;
        }
        wr0 wr0Var2 = new wr0(context, i, j);
        hashMap.put(pair, wr0Var2);
        return wr0Var2;
    }

    public static JSONObject g(Location location) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("available", location != null);
            if (location == null) {
                return jSONObject;
            }
            jSONObject.put("latitude", location.getLatitude());
            jSONObject.put("longitude", location.getLongitude());
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                jSONObject.put("horizontal_accuracy", location.getAccuracy());
            } else {
                jSONObject.put("horizontal_accuracy", (Object) null);
            }
            jSONObject.put("altitude", location.getAltitude());
            if (i >= 26) {
                jSONObject.put("vertical_accuracy", location.getVerticalAccuracyMeters());
            } else {
                jSONObject.put("vertical_accuracy", (Object) null);
            }
            jSONObject.put("course", location.getBearing());
            if (i >= 26) {
                jSONObject.put("course_accuracy", location.getBearingAccuracyDegrees());
            } else {
                jSONObject.put("course_accuracy", (Object) null);
            }
            jSONObject.put("speed", location.getSpeed());
            if (i >= 26) {
                jSONObject.put("speed_accuracy", location.getSpeedAccuracyMetersPerSecond());
                return jSONObject;
            }
            jSONObject.put("speed_accuracy", (Object) null);
            return jSONObject;
        } catch (Exception e) {
            if4.g(e, true);
            return jSONObject;
        }
    }

    public final boolean a() {
        Activity e = e();
        if (e != null) {
            return e.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0 || e.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
        }
        return false;
    }

    public final boolean c() {
        return e() != null && e().getPackageManager().hasSystemFeature("android.hardware.location.gps");
    }

    public final Activity e() {
        Activity activity = LaunchActivity.H1;
        if (activity == null) {
            activity = ul.X(this.a);
        }
        return activity == null ? ul.X(a.b) : activity;
    }

    public final boolean f() {
        return a() && this.e;
    }

    public final void h(final cv0 cv0Var) {
        Activity e;
        Activity e2 = e();
        if (e2 == null) {
            return;
        }
        if (!c()) {
            Boolean bool = Boolean.FALSE;
            cv0Var.a(bool, bool);
            return;
        }
        if (a() && (this.d || this.e)) {
            cv0Var.a(Boolean.FALSE, Boolean.TRUE);
            return;
        }
        final byte b = 1;
        final boolean[] zArr = new boolean[1];
        int i = this.b;
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(this.c));
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e2);
        SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, 2131753034, ijc.r(X1), ijc.r(X1)));
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = U2;
        vr0 vr0Var = new vr0(this.a, uic.h(i).f(), X1);
        int i2 = svb.L5;
        int x0 = svb.x0(null, i2, false);
        wdVar.c0 = vr0Var;
        wdVar.d0 = x0;
        wdVar.e0 = -1;
        alertDialog$Builder.m(i2, null);
        if (a() || (e = e()) == null || (e.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
            alertDialog$Builder.j(fg6.M0(2131753036, null), new td(this) { // from class: sr0
                public final /* synthetic */ wr0 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i3) {
                    byte b3 = b2;
                    cv0 cv0Var2 = cv0Var;
                    boolean[] zArr2 = zArr;
                    wr0 wr0Var = this.b;
                    wr0Var.getClass();
                    switch (b3) {
                        case 0:
                            zArr2[0] = true;
                            if (!wr0Var.a()) {
                                h4f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(wr0Var, cv0Var2, (byte) 4));
                                break;
                            } else {
                                wr0Var.d = true;
                                wr0Var.e = true;
                                wr0Var.j();
                                Iterator it = wr0Var.f.iterator();
                                while (it.hasNext()) {
                                    ((Runnable) it.next()).run();
                                }
                                Boolean bool2 = Boolean.TRUE;
                                cv0Var2.a(bool2, bool2);
                                break;
                            }
                        default:
                            if (!zArr2[0]) {
                                zArr2[0] = true;
                                wr0Var.d = true;
                                wr0Var.e = false;
                                wr0Var.j();
                                Iterator it2 = wr0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                cv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            alertDialog$Builder.j(fg6.M0(2131753030, null), new we((Object) e2, (Object) zArr, (Object) cv0Var, (byte) 5));
        }
        alertDialog$Builder.g(fg6.M0(2131753035, null), new td(this) { // from class: sr0
            public final /* synthetic */ wr0 b;

            {
                this.b = this;
            }

            @Override // td
            public final void r(wd wdVar2, int i3) {
                byte b3 = b;
                cv0 cv0Var2 = cv0Var;
                boolean[] zArr2 = zArr;
                wr0 wr0Var = this.b;
                wr0Var.getClass();
                switch (b3) {
                    case 0:
                        zArr2[0] = true;
                        if (!wr0Var.a()) {
                            h4f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(wr0Var, cv0Var2, (byte) 4));
                            break;
                        } else {
                            wr0Var.d = true;
                            wr0Var.e = true;
                            wr0Var.j();
                            Iterator it = wr0Var.f.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            Boolean bool2 = Boolean.TRUE;
                            cv0Var2.a(bool2, bool2);
                            break;
                        }
                    default:
                        if (!zArr2[0]) {
                            zArr2[0] = true;
                            wr0Var.d = true;
                            wr0Var.e = false;
                            wr0Var.j();
                            Iterator it2 = wr0Var.f.iterator();
                            while (it2.hasNext()) {
                                ((Runnable) it2.next()).run();
                            }
                            cv0Var2.a(Boolean.TRUE, Boolean.FALSE);
                            break;
                        }
                        break;
                }
            }
        });
        alertDialog$Builder.i(new rf(this, zArr, cv0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public final void i(mkc mkcVar) {
        JSONObject jSONObject = new JSONObject();
        if (!this.e || !a() || !c()) {
            try {
                jSONObject.put("available", false);
            } catch (Exception e) {
                if4.g(e, true);
            }
            mkcVar.a(jSONObject);
            return;
        }
        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
        List<String> providers = locationManager.getProviders(true);
        Location location = null;
        for (int size = providers.size() - 1; size >= 0; size--) {
            location = locationManager.getLastKnownLocation(providers.get(size));
            if (location != null) {
                break;
            }
        }
        if (location != null) {
            mkcVar.a(g(location));
            return;
        }
        if (locationManager.isProviderEnabled("gps")) {
            try {
                ur0 ur0Var = new ur0(this, locationManager, new LocationListener[]{ur0Var}, mkcVar);
                locationManager.requestLocationUpdates("gps", 1L, 0.0f, ur0Var);
                return;
            } catch (Exception e2) {
                if4.g(e2, true);
                mkcVar.a(g(null));
                return;
            }
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        if (context != null) {
            try {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                int i = svb.L5;
                alertDialog$Builder.l(R.raw.permission_request_location, 72, svb.x0(null, i, false), null);
                alertDialog$Builder.m(i, null);
                alertDialog$Builder.a.U = fg6.M0(2131749294, null);
                alertDialog$Builder.j(fg6.M0(2131751118, null), new eh(context, (byte) 2));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.o();
            } catch (Exception e3) {
                if4.g(e3, true);
            }
        }
        mkcVar.a(g(null));
    }

    public final void j() {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("botlocation_" + this.b, 0).edit();
        StringBuilder sb = new StringBuilder();
        long j = this.c;
        edit.putBoolean(ez6.p(sb, j, "_granted"), this.e);
        edit.putBoolean(j + "_requested", this.d);
        edit.apply();
    }

    public final void k(boolean z, final yo8 yo8Var) {
        final byte b = 1;
        this.d = true;
        if (!z || a()) {
            this.e = z;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            if (yo8Var != null) {
                yo8Var.run();
            }
        } else {
            Activity e = e();
            if (e == null) {
                return;
            }
            int i = this.b;
            TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(this.c));
            final byte b2 = 0;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, e());
            SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, 2131753034, ijc.r(X1), ijc.r(X1)));
            wd wdVar = alertDialog$Builder.a;
            wdVar.U = U2;
            vr0 vr0Var = new vr0(this.a, uic.h(i).f(), X1);
            int i2 = svb.L5;
            int x0 = svb.x0(null, i2, false);
            wdVar.c0 = vr0Var;
            wdVar.d0 = x0;
            wdVar.e0 = -1;
            alertDialog$Builder.m(i2, null);
            Activity e2 = e();
            if (e2 == null || (e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_COARSE_LOCATION") && e2.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"))) {
                alertDialog$Builder.j(fg6.M0(2131753036, null), new td(this) { // from class: tr0
                    public final /* synthetic */ wr0 b;

                    {
                        this.b = this;
                    }

                    @Override // td
                    public final void r(wd wdVar2, int i3) {
                        byte b3 = b2;
                        yo8 yo8Var2 = yo8Var;
                        wr0 wr0Var = this.b;
                        switch (b3) {
                            case 0:
                                if (!wr0Var.a()) {
                                    h4f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(wr0Var, yo8Var2, (byte) 5));
                                    break;
                                } else {
                                    wr0Var.d = true;
                                    wr0Var.e = true;
                                    wr0Var.j();
                                    Iterator it2 = wr0Var.f.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    break;
                                }
                            default:
                                wr0Var.d = true;
                                wr0Var.e = false;
                                wr0Var.j();
                                Iterator it3 = wr0Var.f.iterator();
                                while (it3.hasNext()) {
                                    ((Runnable) it3.next()).run();
                                }
                                if (yo8Var2 != null) {
                                    yo8Var2.run();
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                alertDialog$Builder.j(fg6.M0(2131753030, null), new cf(e, b));
            }
            alertDialog$Builder.g(fg6.M0(2131753035, null), new td(this) { // from class: tr0
                public final /* synthetic */ wr0 b;

                {
                    this.b = this;
                }

                @Override // td
                public final void r(wd wdVar2, int i3) {
                    byte b3 = b;
                    yo8 yo8Var2 = yo8Var;
                    wr0 wr0Var = this.b;
                    switch (b3) {
                        case 0:
                            if (!wr0Var.a()) {
                                h4f.e(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new y0(wr0Var, yo8Var2, (byte) 5));
                                break;
                            } else {
                                wr0Var.d = true;
                                wr0Var.e = true;
                                wr0Var.j();
                                Iterator it2 = wr0Var.f.iterator();
                                while (it2.hasNext()) {
                                    ((Runnable) it2.next()).run();
                                }
                                break;
                            }
                        default:
                            wr0Var.d = true;
                            wr0Var.e = false;
                            wr0Var.j();
                            Iterator it3 = wr0Var.f.iterator();
                            while (it3.hasNext()) {
                                ((Runnable) it3.next()).run();
                            }
                            if (yo8Var2 != null) {
                                yo8Var2.run();
                                break;
                            }
                            break;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        j();
    }
}
