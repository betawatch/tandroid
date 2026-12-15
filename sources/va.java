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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements zmc {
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
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        dtc dtcVar;
        de deVar;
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
                bm.f3(new qg7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                zi1 zi1Var = (zi1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                yi1 yi1Var = (yi1) view;
                zi1Var.b.getClass();
                boolean z4 = RecyclerView.T(view) == zi1Var.e;
                yi1Var.s = z4;
                if (!z3) {
                    yi1Var.w.f(z4, true);
                }
                yi1Var.invalidate();
                break;
            case 2:
                gw1 gw1Var = (gw1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof yd2) {
                    yd2 yd2Var = (yd2) view2;
                    if (yd2Var.b7 && yd2Var.d7) {
                        z2 = true;
                    }
                    if (z2 != z5 && gw1Var.a8()) {
                        yd2Var.b7 = z5;
                        yd2Var.d7 = gw1Var.a8();
                        yd2Var.I6 = true;
                        yd2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof lm1) {
                    ((lm1) view2).E = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((cvb) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                ff8 ff8Var = (ff8) this.c;
                boolean z7 = this.b;
                le8 le8Var = ff8Var.D0;
                s83 s83Var = ff8Var.c0;
                new m41(le8Var, s83Var).o(z7 ? l41.h : l41.e, s83Var).j();
                break;
            case 5:
                g09 g09Var = (g09) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = g09Var.b;
                if (profileActivity.getParentActivity() != null) {
                    m41.b0(profileActivity).o(z8 ? l41.h : l41.e, null).j();
                    break;
                }
                break;
            case 6:
                im9 im9Var = (im9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                yl9 yl9Var = im9Var.d;
                if (!hashSet.equals(z9 ? im9Var.u0() : im9Var.w0())) {
                    im9Var.M = null;
                    im9Var.O = null;
                    if (z9) {
                        yl9Var.l.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = yl9Var.h;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    yl9Var.l.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        yl9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = yl9Var.i;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    yl9Var.m.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    yl9Var.r();
                    im9Var.B0();
                    break;
                }
                break;
            case 7:
                mya myaVar = (mya) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    m41.b0(myaVar).Q(R.raw.ic_delete, 36, ii6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                e7b e7bVar = (e7b) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    rga.B(e7bVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                etc etcVar = (etc) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                etcVar.w.getClass();
                int T = RecyclerView.T(view4);
                if (view4 instanceof ctc) {
                    ctc ctcVar = (ctc) view4;
                    if (z10 && (dtcVar = etcVar.E) != null && dtcVar.s(T)) {
                        z = true;
                    }
                    ctcVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                zmc zmcVar = (zmc) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    zmcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.I1;
                    if (activity == null) {
                        activity = bm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        zmcVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            deVar = new de(3, new s83(), activity);
                            deVar.r(200L);
                        } else {
                            deVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        u62 u62Var = new u62(z11, (Object) deVar, (Object) zmcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (x7d.b == null || !TextUtils.equals(x7d.a, str)) {
                            int[] iArr2 = new int[1];
                            mj7 s1 = mj7.s1(glc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(glc.t0);
                            String str2 = s1.n4.D2.f;
                            TLObject c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            u7d u7dVar = new u7d(s1, userArr, latitude, longitude, iArr2, connectionsManager, u62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new ro0((Object) iArr2, (Object) s1, (Object) userArr, (Object) u7dVar, (Object) u62Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                u7dVar.run();
                            }
                            r3 = new iwc(iArr, connectionsManager, (byte) 27);
                        } else {
                            u62Var.a(x7d.b);
                        }
                        if (z11 && r3 != null) {
                            deVar.setOnCancelListener(new lt0(r3, (byte) 14));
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
                                    Context context = LaunchActivity.I1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i3 = eyb.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, eyb.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.U = ii6.M0(2131749268, null);
                                            alertDialog$Builder.j(ii6.M0(2131751119, null), new kh(context, b));
                                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            cg4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final zmc[] zmcVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: v7d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                zmc[] zmcVarArr2 = zmcVarArr;
                                                zmc zmcVar2 = zmcVarArr2[0];
                                                if (zmcVar2 != null) {
                                                    zmcVar2.a(location3);
                                                    zmcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        cg4.g(e2, true);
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
                m8d m8dVar = (m8d) this.c;
                m8dVar.getMessagesController().m((String) obj, this.b);
                m8dVar.a.h3.O(true);
                break;
        }
    }
}
