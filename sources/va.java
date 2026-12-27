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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements ege {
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
    @Override // ege
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        one oneVar;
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
                an.h3(new an7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                kk1 kk1Var = (kk1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                jk1 jk1Var = (jk1) view;
                kk1Var.b.getClass();
                boolean z4 = RecyclerView.U(view) == kk1Var.e;
                jk1Var.s = z4;
                if (!z3) {
                    jk1Var.w.g(z4, true);
                }
                jk1Var.invalidate();
                break;
            case 2:
                qx1 qx1Var = (qx1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof vf2) {
                    vf2 vf2Var = (vf2) view2;
                    if (vf2Var.e7 && vf2Var.g7) {
                        z2 = true;
                    }
                    if (z2 != z5 && qx1Var.o8()) {
                        vf2Var.e7 = z5;
                        vf2Var.g7 = qx1Var.o8();
                        vf2Var.L6 = true;
                        vf2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof yn1) {
                    ((yn1) view2).H = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((cnd) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                fm8 fm8Var = (fm8) this.c;
                boolean z7 = this.b;
                ml8 ml8Var = fm8Var.G0;
                ta3 ta3Var = fm8Var.f0;
                new w51(ml8Var, ta3Var).o(z7 ? v51.h : v51.e, ta3Var).j();
                break;
            case 5:
                j79 j79Var = (j79) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = j79Var.b;
                if (profileActivity.getParentActivity() != null) {
                    w51.b0(profileActivity).o(z8 ? v51.h : v51.e, null).j();
                    break;
                }
                break;
            case 6:
                vt9 vt9Var = (vt9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                kt9 kt9Var = vt9Var.d;
                if (!hashSet.equals(z9 ? vt9Var.A0() : vt9Var.C0())) {
                    vt9Var.O = null;
                    vt9Var.Q = null;
                    if (z9) {
                        kt9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = kt9Var.i;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    kt9Var.m.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        kt9Var.n.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = kt9Var.j;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    kt9Var.n.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    kt9Var.r();
                    vt9Var.H0();
                    break;
                }
                break;
            case 7:
                a7b a7bVar = (a7b) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    w51.b0(a7bVar).Q(R.raw.ic_delete, 36, oo6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                tfb tfbVar = (tfb) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    xoa.B(tfbVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                pne pneVar = (pne) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                pneVar.w.getClass();
                int U = RecyclerView.U(view4);
                if (view4 instanceof nne) {
                    nne nneVar = (nne) view4;
                    if (z10 && (oneVar = pneVar.H) != null && oneVar.S(U)) {
                        z = true;
                    }
                    nneVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                ege egeVar = (ege) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    egeVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.N1;
                    if (activity == null) {
                        activity = an.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        egeVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            dfVar = new df(3, new ta3(), activity);
                            dfVar.r(200L);
                        } else {
                            dfVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        l82 l82Var = new l82(z11, (Object) dfVar, (Object) egeVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (m2f.b == null || !TextUtils.equals(m2f.a, str)) {
                            int[] iArr2 = new int[1];
                            wp7 w1 = wp7.w1(aee.w0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
                            String str2 = w1.r4.K2.f;
                            TLObject g2 = w1.g2(str2);
                            TLRPC.User[] userArr = {g2 instanceof TLRPC.User ? (TLRPC.User) g2 : null};
                            j2f j2fVar = new j2f(w1, userArr, latitude, longitude, iArr2, connectionsManager, l82Var, str);
                            if (userArr[0] == null) {
                                f0d f0dVar = new f0d();
                                f0dVar.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(f0dVar, new dq0((Object) iArr2, (Object) w1, (Object) userArr, (Object) j2fVar, (Object) l82Var, (byte) 19));
                            } else {
                                iArr = iArr2;
                                j2fVar.run();
                            }
                            r3 = new pse(iArr, connectionsManager, (byte) 26);
                        } else {
                            l82Var.a(m2f.b);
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
                                            int i3 = fqd.F5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, fqd.v0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.X = oo6.M0(2131749189, null);
                                            alertDialog$Builder.j(oo6.M0(2131751083, null), new ki(context, b));
                                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final ege[] egeVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: k2f
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                ege[] egeVarArr2 = egeVarArr;
                                                ege egeVar2 = egeVarArr2[0];
                                                if (egeVar2 != null) {
                                                    egeVar2.a(location3);
                                                    egeVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        lk4.g(e2, true);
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
                a3f a3fVar = (a3f) this.c;
                a3fVar.getMessagesController().m((String) obj, this.b);
                a3fVar.a.j3.O(true);
                break;
        }
    }
}
