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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements yjf {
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
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        srf srfVar;
        bf bfVar;
        int[] iArr;
        byte b = 3;
        switch (this.a) {
            case 0:
                pm.h3(new kd7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                li1 li1Var = (li1) this.c;
                boolean z = this.b;
                View view = (View) obj;
                ki1 ki1Var = (ki1) view;
                li1Var.b.getClass();
                r4 = RecyclerView.U(view) == li1Var.e;
                ki1Var.s = r4;
                if (!z) {
                    ki1Var.w.g(r4, true);
                }
                ki1Var.invalidate();
                break;
            case 2:
                wu1 wu1Var = (wu1) this.c;
                boolean z2 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof hc2) {
                    hc2 hc2Var = (hc2) view2;
                    if (hc2Var.e7 && hc2Var.g7) {
                        r4 = true;
                    }
                    if (r4 != z2 && wu1Var.o8()) {
                        hc2Var.e7 = z2;
                        hc2Var.g7 = wu1Var.o8();
                        hc2Var.L6 = true;
                        hc2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof wl1) {
                    ((wl1) view2).H = z2;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z3 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((vre) view3).setChecked(!z3);
                    break;
                }
                break;
            case 4:
                xb8 xb8Var = (xb8) this.c;
                boolean z4 = this.b;
                eb8 eb8Var = xb8Var.G0;
                j63 j63Var = xb8Var.f0;
                new j41(eb8Var, j63Var).o(z4 ? i41.h : i41.e, j63Var).j();
                break;
            case 5:
                fw8 fw8Var = (fw8) this.c;
                boolean z5 = this.b;
                ProfileActivity profileActivity = fw8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    j41.b0(profileActivity).o(z5 ? i41.h : i41.e, null).j();
                    break;
                }
                break;
            case 6:
                uh9 uh9Var = (uh9) this.c;
                boolean z6 = this.b;
                HashSet hashSet = (HashSet) obj;
                kh9 kh9Var = uh9Var.d;
                if (!hashSet.equals(z6 ? uh9Var.y0() : new HashSet(uh9Var.d.o))) {
                    uh9Var.O = null;
                    if (z6) {
                        kh9Var.n.clear();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            kh9Var.n.add(Integer.valueOf((int) ((Long) it.next()).longValue()));
                        }
                    } else {
                        kh9Var.o.clear();
                        kh9Var.o.addAll(hashSet);
                    }
                    kh9Var.s();
                    uh9Var.D0();
                    break;
                }
                break;
            case 7:
                asa asaVar = (asa) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    j41.b0(asaVar).Q(R.raw.ic_delete, 36, rf6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                l0b l0bVar = (l0b) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    hba.B(l0bVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                trf trfVar = (trf) this.c;
                boolean z7 = this.b;
                View view4 = (View) obj;
                trfVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof rrf) {
                    rrf rrfVar = (rrf) view4;
                    if (z7 && (srfVar = trfVar.H) != null && srfVar.Q(U)) {
                        r4 = true;
                    }
                    rrfVar.setReordering(r4);
                    break;
                }
                break;
            case 10:
                yjf yjfVar = (yjf) this.c;
                boolean z8 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    yjfVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.N1;
                    if (activity == null) {
                        activity = pm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        yjfVar.a(null);
                        break;
                    } else {
                        if (z8) {
                            bfVar = new bf(3, new j63(), activity);
                            bfVar.r(200L);
                        } else {
                            bfVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        j52 j52Var = new j52(z8, (Object) bfVar, (Object) yjfVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (xei.b == null || !TextUtils.equals(xei.a, str)) {
                            int[] iArr2 = new int[1];
                            gg7 w1 = gg7.w1(zhf.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
                            String str2 = (String) w1.r4.M2.g;
                            Object g2 = w1.g2(str2);
                            s8d[] s8dVarArr = {g2 instanceof s8d ? (s8d) g2 : null};
                            y5g y5gVar = new y5g(w1, s8dVarArr, latitude, longitude, iArr2, connectionsManager, j52Var, str);
                            if (s8dVarArr[0] == null) {
                                n5e n5eVar = new n5e();
                                n5eVar.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(n5eVar, new zo0((Object) iArr2, (Object) w1, (Object) s8dVarArr, (Object) y5gVar, (Object) j52Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                y5gVar.run();
                            }
                            r3 = new d5g(iArr, connectionsManager);
                        } else {
                            j52Var.a(xei.b);
                        }
                        if (z8 && r3 != null) {
                            bfVar.setOnCancelListener(new kt0(r3, (byte) 15));
                            break;
                        }
                    }
                }
                break;
            case 11:
                va vaVar = (va) this.c;
                boolean z9 = this.b;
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
                            if (location2 == null && z9) {
                                if (locationManager.isProviderEnabled("gps")) {
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i = ave.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, ave.v0(null, i, false), null);
                                            alertDialog$Builder.m(i, null);
                                            alertDialog$Builder.a.X = rf6.M0(2131749189, null);
                                            alertDialog$Builder.j(rf6.M0(2131751083, null), new oi(context, b));
                                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            qe4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final yjf[] yjfVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: z5g
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                yjf[] yjfVarArr2 = yjfVarArr;
                                                yjf yjfVar2 = yjfVarArr2[0];
                                                if (yjfVar2 != null) {
                                                    yjfVar2.a(location3);
                                                    yjfVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        qe4.g(e2, true);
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
                n6g n6gVar = (n6g) this.c;
                n6gVar.getMessagesController().m((String) obj, this.b);
                n6gVar.a.j3.O(true);
                break;
        }
    }
}
