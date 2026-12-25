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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements cxc {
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
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        m4d m4dVar;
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
                cn.g3(new jn7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                pk1 pk1Var = (pk1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                ok1 ok1Var = (ok1) view;
                pk1Var.b.getClass();
                boolean z4 = RecyclerView.U(view) == pk1Var.e;
                ok1Var.s = z4;
                if (!z3) {
                    ok1Var.w.g(z4, true);
                }
                ok1Var.invalidate();
                break;
            case 2:
                wx1 wx1Var = (wx1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof dg2) {
                    dg2 dg2Var = (dg2) view2;
                    if (dg2Var.e7 && dg2Var.g7) {
                        z2 = true;
                    }
                    if (z2 != z5 && wx1Var.l8()) {
                        dg2Var.e7 = z5;
                        dg2Var.g7 = wx1Var.l8();
                        dg2Var.L6 = true;
                        dg2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof do1) {
                    ((do1) view2).H = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((a4c) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                jm8 jm8Var = (jm8) this.c;
                boolean z7 = this.b;
                ql8 ql8Var = jm8Var.G0;
                ab3 ab3Var = jm8Var.f0;
                new b61(ql8Var, ab3Var).o(z7 ? a61.h : a61.e, ab3Var).j();
                break;
            case 5:
                n79 n79Var = (n79) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = n79Var.b;
                if (profileActivity.getParentActivity() != null) {
                    b61.b0(profileActivity).o(z8 ? a61.h : a61.e, null).j();
                    break;
                }
                break;
            case 6:
                zt9 zt9Var = (zt9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                ot9 ot9Var = zt9Var.d;
                if (!hashSet.equals(z9 ? zt9Var.B0() : zt9Var.D0())) {
                    zt9Var.P = null;
                    zt9Var.R = null;
                    if (z9) {
                        ot9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = ot9Var.i;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    ot9Var.m.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        ot9Var.n.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = ot9Var.j;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    ot9Var.n.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    ot9Var.r();
                    zt9Var.J0();
                    break;
                }
                break;
            case 7:
                h7b h7bVar = (h7b) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    b61.b0(h7bVar).Q(R.raw.ic_delete, 36, uo6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                zfb zfbVar = (zfb) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    epa.B(zfbVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                n4d n4dVar = (n4d) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                n4dVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof l4d) {
                    l4d l4dVar = (l4d) view4;
                    if (z10 && (m4dVar = n4dVar.H) != null && m4dVar.j(U)) {
                        z = true;
                    }
                    l4dVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                cxc cxcVar = (cxc) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    cxcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.N1;
                    if (activity == null) {
                        activity = cn.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        cxcVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            efVar = new ef(3, new ab3(), activity);
                            efVar.r(200L);
                        } else {
                            efVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        r82 r82Var = new r82(z11, (Object) efVar, (Object) cxcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (ljd.b == null || !TextUtils.equals(ljd.a, str)) {
                            int[] iArr2 = new int[1];
                            cq7 w1 = cq7.w1(yuc.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
                            String str2 = w1.r4.J2.f;
                            TLObject g2 = w1.g2(str2);
                            TLRPC.User[] userArr = {g2 instanceof TLRPC.User ? (TLRPC.User) g2 : null};
                            ijd ijdVar = new ijd(w1, userArr, latitude, longitude, iArr2, connectionsManager, r82Var, str);
                            if (userArr[0] == null) {
                                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                                tLMethod_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tLMethod_contacts_resolveUsername, new gq0((Object) iArr2, (Object) w1, (Object) userArr, (Object) ijdVar, (Object) r82Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                ijdVar.run();
                            }
                            r3 = new l9d(iArr, connectionsManager, (byte) 27);
                        } else {
                            r82Var.a(ljd.b);
                        }
                        if (z11 && r3 != null) {
                            efVar.setOnCancelListener(new yu0(r3, (byte) 15));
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
                                    Context context = LaunchActivity.N1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i3 = d7c.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, d7c.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.X = uo6.M0(2131749189, null);
                                            alertDialog$Builder.j(uo6.M0(2131751083, null), new li(context, b));
                                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            rk4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final cxc[] cxcVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: jjd
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                cxc[] cxcVarArr2 = cxcVarArr;
                                                cxc cxcVar2 = cxcVarArr2[0];
                                                if (cxcVar2 != null) {
                                                    cxcVar2.a(location3);
                                                    cxcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        rk4.g(e2, true);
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
                akd akdVar = (akd) this.c;
                akdVar.getMessagesController().m((String) obj, this.b);
                akdVar.a.j3.O(true);
                break;
        }
    }
}
