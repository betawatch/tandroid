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
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ va(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        x5d x5dVar;
        ef efVar;
        int[] iArr;
        byte b = 3;
        r4 = false;
        r4 = false;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        r4 = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                cn.g3(new xn7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                rk1 rk1Var = (rk1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                qk1 qk1Var = (qk1) view;
                rk1Var.b.getClass();
                boolean z4 = RecyclerView.U(view) == rk1Var.e;
                qk1Var.s = z4;
                if (!z3) {
                    qk1Var.w.g(z4, true);
                }
                qk1Var.invalidate();
                break;
            case 2:
                yx1 yx1Var = (yx1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof eg2) {
                    eg2 eg2Var = (eg2) view2;
                    if (eg2Var.e7 && eg2Var.g7) {
                        z2 = true;
                    }
                    if (z2 != z5 && yx1Var.k8()) {
                        eg2Var.e7 = z5;
                        eg2Var.g7 = yx1Var.k8();
                        eg2Var.L6 = true;
                        eg2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof fo1) {
                    ((fo1) view2).H = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((g5c) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                jn8 jn8Var = (jn8) this.c;
                boolean z7 = this.b;
                qm8 qm8Var = jn8Var.G0;
                cb3 cb3Var = jn8Var.f0;
                new d61(qm8Var, cb3Var).o(z7 ? c61.h : c61.e, cb3Var).j();
                break;
            case 5:
                k89 k89Var = (k89) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = k89Var.b;
                if (profileActivity.getParentActivity() != null) {
                    d61.b0(profileActivity).o(z8 ? c61.h : c61.e, null).j();
                    break;
                }
                break;
            case 6:
                zu9 zu9Var = (zu9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                pu9 pu9Var = zu9Var.d;
                if (!hashSet.equals(z9 ? zu9Var.D0() : zu9Var.F0())) {
                    zu9Var.P = null;
                    zu9Var.R = null;
                    if (z9) {
                        pu9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = pu9Var.i;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    pu9Var.m.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        pu9Var.n.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = pu9Var.j;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    pu9Var.n.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    pu9Var.r();
                    zu9Var.L0();
                    break;
                }
                break;
            case 7:
                g8b g8bVar = (g8b) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    d61.b0(g8bVar).Q(R.raw.ic_delete, 36, xo6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                ygb ygbVar = (ygb) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    eqa.B(ygbVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                y5d y5dVar = (y5d) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                y5dVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof w5d) {
                    w5d w5dVar = (w5d) view4;
                    if (z10 && (x5dVar = y5dVar.H) != null && x5dVar.j(U)) {
                        z = true;
                    }
                    w5dVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                kyc kycVar = (kyc) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    kycVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.O1;
                    if (activity == null) {
                        activity = cn.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        kycVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            efVar = new ef(3, new cb3(), activity);
                            efVar.r(200L);
                        } else {
                            efVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        t82 t82Var = new t82(z11, (Object) efVar, (Object) kycVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (ukd.b == null || !TextUtils.equals(ukd.a, str)) {
                            int[] iArr2 = new int[1];
                            pq7 v1 = pq7.v1(hwc.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
                            String str2 = v1.r4.J2.f;
                            TLObject f2 = v1.f2(str2);
                            TLRPC.User[] userArr = {f2 instanceof TLRPC.User ? (TLRPC.User) f2 : null};
                            rkd rkdVar = new rkd(v1, userArr, latitude, longitude, iArr2, connectionsManager, t82Var, str);
                            if (userArr[0] == null) {
                                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                                tLMethod_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tLMethod_contacts_resolveUsername, new hq0((Object) iArr2, (Object) v1, (Object) userArr, (Object) rkdVar, (Object) t82Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                rkdVar.run();
                            }
                            r3 = new a9d(iArr, connectionsManager, (byte) 29);
                        } else {
                            t82Var.a(ukd.b);
                        }
                        if (z11 && r3 != null) {
                            efVar.setOnCancelListener(new zu0(r3, (byte) 15));
                            break;
                        }
                    }
                }
                break;
            case 11:
                va vaVar = (va) this.c;
                boolean z12 = this.b;
                if (!((Boolean) obj).booleanValue()) {
                    vaVar.a(null);
                    break;
                } else {
                    final LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    List<String> providers = locationManager.getProviders(true);
                    Location location2 = null;
                    for (int size3 = providers.size() - 1; size3 >= 0; size3--) {
                        location2 = locationManager.getLastKnownLocation(providers.get(size3));
                        if (location2 != null) {
                            if (location2 == null && z12) {
                                if (locationManager.isProviderEnabled("gps")) {
                                    Context context = LaunchActivity.O1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i3 = l8c.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, l8c.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.X = xo6.M0(2131749186, null);
                                            alertDialog$Builder.j(xo6.M0(2131751083, null), new li(context, b));
                                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            tk4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final kyc[] kycVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: skd
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                kyc[] kycVarArr2 = kycVarArr;
                                                kyc kycVar2 = kycVarArr2[0];
                                                if (kycVar2 != null) {
                                                    kycVar2.a(location3);
                                                    kycVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        tk4.g(e2, true);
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
                jld jldVar = (jld) this.c;
                jldVar.getMessagesController().m((String) obj, this.b);
                jldVar.a.j3.O(true);
                break;
        }
    }
}
