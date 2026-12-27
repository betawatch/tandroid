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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements qhe {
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
    @Override // qhe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        dpe dpeVar;
        df dfVar;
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
                an.h3(new pn7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                lk1 lk1Var = (lk1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                kk1 kk1Var = (kk1) view;
                lk1Var.b.getClass();
                boolean z4 = RecyclerView.U(view) == lk1Var.e;
                kk1Var.s = z4;
                if (!z3) {
                    kk1Var.w.g(z4, true);
                }
                kk1Var.invalidate();
                break;
            case 2:
                rx1 rx1Var = (rx1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof wf2) {
                    wf2 wf2Var = (wf2) view2;
                    if (wf2Var.e7 && wf2Var.g7) {
                        z2 = true;
                    }
                    if (z2 != z5 && rx1Var.o8()) {
                        wf2Var.e7 = z5;
                        wf2Var.g7 = rx1Var.o8();
                        wf2Var.L6 = true;
                        wf2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof zn1) {
                    ((zn1) view2).H = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((lod) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                fn8 fn8Var = (fn8) this.c;
                boolean z7 = this.b;
                mm8 mm8Var = fn8Var.G0;
                ua3 ua3Var = fn8Var.f0;
                new x51(mm8Var, ua3Var).o(z7 ? w51.h : w51.e, ua3Var).j();
                break;
            case 5:
                i89 i89Var = (i89) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = i89Var.b;
                if (profileActivity.getParentActivity() != null) {
                    x51.b0(profileActivity).o(z8 ? w51.h : w51.e, null).j();
                    break;
                }
                break;
            case 6:
                uu9 uu9Var = (uu9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                ju9 ju9Var = uu9Var.d;
                if (!hashSet.equals(z9 ? uu9Var.A0() : uu9Var.C0())) {
                    uu9Var.O = null;
                    uu9Var.Q = null;
                    if (z9) {
                        ju9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = ju9Var.i;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    ju9Var.m.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        ju9Var.n.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = ju9Var.j;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    ju9Var.n.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    ju9Var.r();
                    uu9Var.H0();
                    break;
                }
                break;
            case 7:
                z7b z7bVar = (z7b) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    x51.b0(z7bVar).Q(R.raw.ic_delete, 36, qo6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                sgb sgbVar = (sgb) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    wpa.B(sgbVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                epe epeVar = (epe) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                epeVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof cpe) {
                    cpe cpeVar = (cpe) view4;
                    if (z10 && (dpeVar = epeVar.H) != null && dpeVar.S(U)) {
                        z = true;
                    }
                    cpeVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                qhe qheVar = (qhe) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    qheVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.N1;
                    if (activity == null) {
                        activity = an.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        qheVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            dfVar = new df(3, new ua3(), activity);
                            dfVar.r(200L);
                        } else {
                            dfVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        m82 m82Var = new m82(z11, (Object) dfVar, (Object) qheVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (b4f.b == null || !TextUtils.equals(b4f.a, str)) {
                            int[] iArr2 = new int[1];
                            kq7 w1 = kq7.w1(mfe.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
                            String str2 = w1.r4.L2.f;
                            TLObject g2 = w1.g2(str2);
                            TLRPC.User[] userArr = {g2 instanceof TLRPC.User ? (TLRPC.User) g2 : null};
                            y3f y3fVar = new y3f(w1, userArr, latitude, longitude, iArr2, connectionsManager, m82Var, str);
                            if (userArr[0] == null) {
                                n1d n1dVar = new n1d();
                                n1dVar.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(n1dVar, new dq0((Object) iArr2, (Object) w1, (Object) userArr, (Object) y3fVar, (Object) m82Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                y3fVar.run();
                            }
                            r3 = new lse(iArr, connectionsManager, (byte) 29);
                        } else {
                            m82Var.a(b4f.b);
                        }
                        if (z11 && r3 != null) {
                            dfVar.setOnCancelListener(new tu0(r3, (byte) 15));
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
                                            int i3 = ord.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, ord.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.X = qo6.M0(2131749189, null);
                                            alertDialog$Builder.j(qo6.M0(2131751083, null), new ki(context, b));
                                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            mk4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final qhe[] qheVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: z3f
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                qhe[] qheVarArr2 = qheVarArr;
                                                qhe qheVar2 = qheVarArr2[0];
                                                if (qheVar2 != null) {
                                                    qheVar2.a(location3);
                                                    qheVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        mk4.g(e2, true);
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
                q4f q4fVar = (q4f) this.c;
                q4fVar.getMessagesController().m((String) obj, this.b);
                q4fVar.a.j3.O(true);
                break;
        }
    }
}
