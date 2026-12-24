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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements cqc {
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
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        mwc mwcVar;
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
                bm.g3(new vh7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                wi1 wi1Var = (wi1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                vi1 vi1Var = (vi1) view;
                wi1Var.b.getClass();
                boolean z4 = RecyclerView.U(view) == wi1Var.e;
                vi1Var.s = z4;
                if (!z3) {
                    vi1Var.w.g(z4, true);
                }
                vi1Var.invalidate();
                break;
            case 2:
                zv1 zv1Var = (zv1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof yd2) {
                    yd2 yd2Var = (yd2) view2;
                    if (yd2Var.b7 && yd2Var.d7) {
                        z2 = true;
                    }
                    if (z2 != z5 && zv1Var.c8()) {
                        yd2Var.b7 = z5;
                        yd2Var.d7 = zv1Var.c8();
                        yd2Var.I6 = true;
                        yd2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof im1) {
                    ((im1) view2).E = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((kxb) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                vg8 vg8Var = (vg8) this.c;
                boolean z7 = this.b;
                cg8 cg8Var = vg8Var.D0;
                n83 n83Var = vg8Var.c0;
                new j41(cg8Var, n83Var).o(z7 ? i41.h : i41.e, n83Var).j();
                break;
            case 5:
                t19 t19Var = (t19) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = t19Var.b;
                if (profileActivity.getParentActivity() != null) {
                    j41.b0(profileActivity).o(z8 ? i41.h : i41.e, null).j();
                    break;
                }
                break;
            case 6:
                ho9 ho9Var = (ho9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                wn9 wn9Var = ho9Var.d;
                if (!hashSet.equals(z9 ? ho9Var.w0() : ho9Var.y0())) {
                    ho9Var.M = null;
                    ho9Var.O = null;
                    if (z9) {
                        wn9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = wn9Var.i;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    wn9Var.m.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        wn9Var.n.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = wn9Var.j;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    wn9Var.n.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    wn9Var.r();
                    ho9Var.E0();
                    break;
                }
                break;
            case 7:
                m0b m0bVar = (m0b) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    j41.b0(m0bVar).Q(R.raw.ic_delete, 36, wi6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                a9b a9bVar = (a9b) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    pia.B(a9bVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                nwc nwcVar = (nwc) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                nwcVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof lwc) {
                    lwc lwcVar = (lwc) view4;
                    if (z10 && (mwcVar = nwcVar.E) != null && mwcVar.t(U)) {
                        z = true;
                    }
                    lwcVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                cqc cqcVar = (cqc) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    cqcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.L1;
                    if (activity == null) {
                        activity = bm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        cqcVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            deVar = new de(3, new n83(), activity);
                            deVar.r(200L);
                        } else {
                            deVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        o62 o62Var = new o62(z11, (Object) deVar, (Object) cqcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (gbd.b == null || !TextUtils.equals(gbd.a, str)) {
                            int[] iArr2 = new int[1];
                            pk7 u1 = pk7.u1(znc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
                            String str2 = u1.n4.J2.f;
                            TLObject e2 = u1.e2(str2);
                            TLRPC.User[] userArr = {e2 instanceof TLRPC.User ? (TLRPC.User) e2 : null};
                            dbd dbdVar = new dbd(u1, userArr, latitude, longitude, iArr2, connectionsManager, o62Var, str);
                            if (userArr[0] == null) {
                                TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                                tLMethod_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tLMethod_contacts_resolveUsername, new po0((Object) iArr2, (Object) u1, (Object) userArr, (Object) dbdVar, (Object) o62Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                dbdVar.run();
                            }
                            r3 = new c5d(iArr, connectionsManager, (byte) 13);
                        } else {
                            o62Var.a(gbd.b);
                        }
                        if (z11 && r3 != null) {
                            deVar.setOnCancelListener(new ht0(r3, (byte) 14));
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
                                            int i3 = p0c.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, p0c.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.U = wi6.M0(2131749219, null);
                                            alertDialog$Builder.j(wi6.M0(2131751116, null), new kh(context, b));
                                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            zf4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final cqc[] cqcVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: ebd
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                cqc[] cqcVarArr2 = cqcVarArr;
                                                cqc cqcVar2 = cqcVarArr2[0];
                                                if (cqcVar2 != null) {
                                                    cqcVar2.a(location3);
                                                    cqcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e3) {
                                        zf4.g(e3, true);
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
                ubd ubdVar = (ubd) this.c;
                ubdVar.getMessagesController().m((String) obj, this.b);
                ubdVar.a.g3.O(true);
                break;
        }
    }
}
