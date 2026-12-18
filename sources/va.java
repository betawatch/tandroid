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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements yvc {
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
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        n3d n3dVar;
        ee eeVar;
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
                cm.f3(new hm7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                tj1 tj1Var = (tj1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                sj1 sj1Var = (sj1) view;
                tj1Var.b.getClass();
                boolean z4 = RecyclerView.U(view) == tj1Var.e;
                sj1Var.s = z4;
                if (!z3) {
                    sj1Var.w.f(z4, true);
                }
                sj1Var.invalidate();
                break;
            case 2:
                zw1 zw1Var = (zw1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof bf2) {
                    bf2 bf2Var = (bf2) view2;
                    if (bf2Var.e7 && bf2Var.g7) {
                        z2 = true;
                    }
                    if (z2 != z5 && zw1Var.h8()) {
                        bf2Var.e7 = z5;
                        bf2Var.g7 = zw1Var.h8();
                        bf2Var.L6 = true;
                        bf2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof hn1) {
                    ((hn1) view2).H = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((f3c) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                xl8 xl8Var = (xl8) this.c;
                boolean z7 = this.b;
                el8 el8Var = xl8Var.G0;
                y93 y93Var = xl8Var.f0;
                new d51(el8Var, y93Var).o(z7 ? c51.h : c51.e, y93Var).j();
                break;
            case 5:
                z69 z69Var = (z69) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = z69Var.b;
                if (profileActivity.getParentActivity() != null) {
                    d51.b0(profileActivity).o(z8 ? c51.h : c51.e, null).j();
                    break;
                }
                break;
            case 6:
                it9 it9Var = (it9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                ys9 ys9Var = it9Var.d;
                if (!hashSet.equals(z9 ? it9Var.D0() : it9Var.F0())) {
                    it9Var.P = null;
                    it9Var.R = null;
                    if (z9) {
                        ys9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = ys9Var.i;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    ys9Var.m.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        ys9Var.n.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = ys9Var.j;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    ys9Var.n.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    ys9Var.r();
                    it9Var.L0();
                    break;
                }
                break;
            case 7:
                k6b k6bVar = (k6b) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    d51.b0(k6bVar).Q(R.raw.ic_delete, 36, on6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                afb afbVar = (afb) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    noa.B(afbVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                o3d o3dVar = (o3d) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                o3dVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof m3d) {
                    m3d m3dVar = (m3d) view4;
                    if (z10 && (n3dVar = o3dVar.H) != null && n3dVar.q(U)) {
                        z = true;
                    }
                    m3dVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                yvc yvcVar = (yvc) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    yvcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.L1;
                    if (activity == null) {
                        activity = cm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        yvcVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            eeVar = new ee(3, new y93(), activity);
                            eeVar.r(200L);
                        } else {
                            eeVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        w72 w72Var = new w72(z11, (Object) eeVar, (Object) yvcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (gid.b == null || !TextUtils.equals(gid.a, str)) {
                            int[] iArr2 = new int[1];
                            ep7 s1 = ep7.s1(ztc.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
                            String str2 = s1.q4.E2.f;
                            TLObject c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            did didVar = new did(s1, userArr, latitude, longitude, iArr2, connectionsManager, w72Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new hp0((Object) iArr2, (Object) s1, (Object) userArr, (Object) didVar, (Object) w72Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                didVar.run();
                            }
                            r3 = new mad(iArr, connectionsManager, (byte) 18);
                        } else {
                            w72Var.a(gid.b);
                        }
                        if (z11 && r3 != null) {
                            eeVar.setOnCancelListener(new zt0(r3, (byte) 15));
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
                                    Context context = LaunchActivity.L1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i3 = j6c.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, j6c.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.X = on6.M0(2131749232, null);
                                            alertDialog$Builder.j(on6.M0(2131751119, null), new lh(context, b));
                                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            pj4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final yvc[] yvcVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: eid
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                yvc[] yvcVarArr2 = yvcVarArr;
                                                yvc yvcVar2 = yvcVarArr2[0];
                                                if (yvcVar2 != null) {
                                                    yvcVar2.a(location3);
                                                    yvcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        pj4.g(e2, true);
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
                uid uidVar = (uid) this.c;
                uidVar.getMessagesController().m((String) obj, this.b);
                uidVar.a.k3.O(true);
                break;
        }
    }
}
