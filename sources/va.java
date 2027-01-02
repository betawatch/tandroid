// default package

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.DesugarTimeZone;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ va(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        qrf qrfVar;
        bf bfVar;
        int[] iArr;
        i2g i2gVar;
        byte b = 3;
        switch (this.a) {
            case 0:
                pm.h3(new xa7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                ei1 ei1Var = (ei1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                di1 di1Var = (di1) view;
                ei1Var.b.getClass();
                boolean z2 = RecyclerView.U(view) == ei1Var.e;
                di1Var.s = z2;
                if (!z) {
                    di1Var.w.g(z2, true);
                }
                di1Var.invalidate();
                break;
            case 2:
                ku1 ku1Var = (ku1) this.c;
                boolean z3 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof nb2) {
                    nb2 nb2Var = (nb2) view2;
                    if ((nb2Var.e7 && nb2Var.g7) != z3 && ku1Var.o8()) {
                        nb2Var.e7 = z3;
                        nb2Var.g7 = ku1Var.o8();
                        nb2Var.L6 = true;
                        nb2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof pl1) {
                    ((pl1) view2).H = z3;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z4 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((ase) view3).setChecked(!z4);
                    break;
                }
                break;
            case 4:
                f98 f98Var = (f98) this.c;
                boolean z5 = this.b;
                m88 m88Var = f98Var.G0;
                e53 e53Var = f98Var.f0;
                new d41(m88Var, e53Var).o(z5 ? c41.h : c41.e, e53Var).j();
                break;
            case 5:
                zs8 zs8Var = (zs8) this.c;
                boolean z6 = this.b;
                ProfileActivity profileActivity = zs8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    d41.b0(profileActivity).o(z6 ? c41.h : c41.e, null).j();
                    break;
                }
                break;
            case 6:
                zd9 zd9Var = (zd9) this.c;
                boolean z7 = this.b;
                HashSet hashSet = (HashSet) obj;
                pd9 pd9Var = zd9Var.d;
                if (!hashSet.equals(z7 ? zd9Var.z0() : new HashSet(zd9Var.d.o))) {
                    zd9Var.O = null;
                    if (z7) {
                        pd9Var.n.clear();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            pd9Var.n.add(Integer.valueOf((int) ((Long) it.next()).longValue()));
                        }
                    } else {
                        pd9Var.o.clear();
                        pd9Var.o.addAll(hashSet);
                    }
                    pd9Var.s();
                    zd9Var.E0();
                    break;
                }
                break;
            case 7:
                ena enaVar = (ena) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    d41.b0(enaVar).Q(R.raw.ic_delete, 36, md6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                nva nvaVar = (nva) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    u6a.B(nvaVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                rrf rrfVar = (rrf) this.c;
                boolean z8 = this.b;
                View view4 = (View) obj;
                rrfVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof prf) {
                    ((prf) view4).setReordering(z8 && (qrfVar = rrfVar.H) != null && qrfVar.r(U));
                    break;
                }
                break;
            case 10:
                xjf xjfVar = (xjf) this.c;
                boolean z9 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    xjfVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.N1;
                    if (activity == null) {
                        activity = pm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        xjfVar.a(null);
                        break;
                    } else {
                        if (z9) {
                            bfVar = new bf(3, new e53(), activity);
                            bfVar.r(200L);
                        } else {
                            bfVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        byte b2 = 5;
                        w42 w42Var = new w42(z9, bfVar, xjfVar, b2);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(1000.0d * longitude) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (ofi.b == null || !TextUtils.equals(ofi.a, str)) {
                            int[] iArr2 = new int[1];
                            rd7 w1 = rd7.w1(yhf.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
                            String str2 = (String) w1.r4.M2.g;
                            TLObject g2 = w1.g2(str2);
                            w8d[] w8dVarArr = {g2 instanceof w8d ? (w8d) g2 : null};
                            u5g u5gVar = new u5g(w1, w8dVarArr, latitude, longitude, iArr2, connectionsManager, w42Var, str);
                            if (w8dVarArr[0] == null) {
                                s5e s5eVar = new s5e();
                                s5eVar.username = str2;
                                wo0 wo0Var = new wo0((Object) iArr2, (Object) w1, (Object) w8dVarArr, (Object) u5gVar, (Object) w42Var, (byte) 20);
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(s5eVar, wo0Var);
                            } else {
                                iArr = iArr2;
                                u5gVar.run();
                            }
                            i2gVar = new i2g(iArr, connectionsManager, b2);
                        } else {
                            w42Var.a(ofi.b);
                            i2gVar = null;
                        }
                        if (z9 && i2gVar != null) {
                            bfVar.setOnCancelListener(new ht0(i2gVar, (byte) 15));
                            break;
                        }
                    }
                }
                break;
            case 11:
                va vaVar = (va) this.c;
                boolean z10 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    vaVar.a(null);
                    break;
                } else {
                    final LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    List<String> providers = locationManager.getProviders(true);
                    Location location2 = null;
                    for (int size = providers.size() - 1; size >= 0; size--) {
                        location2 = locationManager.getLastKnownLocation(providers.get(size));
                        if (location2 != null) {
                            if (location2 == null && z10) {
                                if (locationManager.isProviderEnabled("gps")) {
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i = eve.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, eve.v0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.X = md6.M0(2131749189, null);
                                            alertDialog$Builder.j(md6.M0(2131751083, null), new pi(context, b));
                                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            xc4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final xjf[] xjfVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: v5g
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                xjf[] xjfVarArr2 = xjfVarArr;
                                                xjf xjfVar2 = xjfVarArr2[0];
                                                if (xjfVar2 != null) {
                                                    xjfVar2.a(location3);
                                                    xjfVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        xc4.g(e2, true);
                                        vaVar.a(null);
                                        return;
                                    }
                                }
                            }
                            vaVar.a(location2);
                            break;
                        }
                    }
                    if (location2 == null) {
                        if (locationManager.isProviderEnabled("gps")) {
                        }
                    }
                    vaVar.a(location2);
                }
            default:
                j6g j6gVar = (j6g) this.c;
                j6gVar.getMessagesController().m((String) obj, this.b);
                j6gVar.a.j3.O(true);
                break;
        }
    }
}
