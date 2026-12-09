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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class va implements glc {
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
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        krc krcVar;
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
                bm.f3(new bg7((ib) this.c, (String) obj, this.b, b));
                break;
            case 1:
                yi1 yi1Var = (yi1) this.c;
                boolean z3 = this.b;
                View view = (View) obj;
                xi1 xi1Var = (xi1) view;
                yi1Var.b.getClass();
                boolean z4 = RecyclerView.S(view) == yi1Var.e;
                xi1Var.s = z4;
                if (!z3) {
                    xi1Var.w.f(z4, true);
                }
                xi1Var.invalidate();
                break;
            case 2:
                kw1 kw1Var = (kw1) this.c;
                boolean z5 = this.b;
                View view2 = (View) obj;
                if (view2 instanceof vd2) {
                    vd2 vd2Var = (vd2) view2;
                    if (vd2Var.Y6 && vd2Var.a7) {
                        z2 = true;
                    }
                    if (z2 != z5 && kw1Var.d8()) {
                        vd2Var.Y6 = z5;
                        vd2Var.a7 = kw1Var.d8();
                        vd2Var.H6 = true;
                        vd2Var.forceLayout();
                        break;
                    }
                } else if (view2 instanceof pm1) {
                    ((pm1) view2).e0 = z5;
                    break;
                }
                break;
            case 3:
                View view3 = (View) this.c;
                boolean z6 = this.b;
                if (((Boolean) obj).booleanValue()) {
                    ((ktb) view3).setChecked(!z6);
                    break;
                }
                break;
            case 4:
                ie8 ie8Var = (ie8) this.c;
                boolean z7 = this.b;
                od8 od8Var = ie8Var.C0;
                g83 g83Var = ie8Var.b0;
                new m41(od8Var, g83Var).o(z7 ? l41.h : l41.e, g83Var).j();
                break;
            case 5:
                iz8 iz8Var = (iz8) this.c;
                boolean z8 = this.b;
                ProfileActivity profileActivity = iz8Var.b;
                if (profileActivity.getParentActivity() != null) {
                    m41.b0(profileActivity).o(z8 ? l41.h : l41.e, null).j();
                    break;
                }
                break;
            case 6:
                jl9 jl9Var = (jl9) this.c;
                boolean z9 = this.b;
                HashSet hashSet = (HashSet) obj;
                al9 al9Var = jl9Var.d;
                if (!hashSet.equals(z9 ? jl9Var.p0() : jl9Var.r0())) {
                    jl9Var.M = null;
                    if (z9) {
                        al9Var.l.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList = al9Var.h;
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                                if (!hashSet.contains(Long.valueOf(stargiftattributebackdrop.backdrop_id))) {
                                    al9Var.l.add(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                }
                            }
                        }
                    } else {
                        al9Var.m.clear();
                        if (!hashSet.isEmpty()) {
                            ArrayList arrayList2 = al9Var.i;
                            int size2 = arrayList2.size();
                            while (i2 < size2) {
                                Object obj3 = arrayList2.get(i2);
                                i2++;
                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                                TLRPC.Document document = stargiftattributepattern.document;
                                if (document != null && !hashSet.contains(Long.valueOf(document.id))) {
                                    al9Var.m.add(Long.valueOf(stargiftattributepattern.document.id));
                                }
                            }
                        }
                    }
                    al9Var.s();
                    jl9Var.w0();
                    break;
                }
                break;
            case 7:
                fxa fxaVar = (fxa) this.c;
                Integer num = (Integer) obj;
                if (this.b) {
                    m41.b0(fxaVar).Q(R.raw.ic_delete, 36, kh6.G(num.intValue(), "SpeechToTextTranscriptionsDeleted", new Object[0])).j();
                    break;
                }
                break;
            case 8:
                s5b s5bVar = (s5b) this.c;
                HashSet hashSet2 = (HashSet) obj;
                if (this.b) {
                    qfa.B(s5bVar.a).g(new ArrayList(hashSet2));
                    break;
                }
                break;
            case 9:
                lrc lrcVar = (lrc) this.c;
                boolean z10 = this.b;
                View view4 = (View) obj;
                lrcVar.w.getClass();
                int S = RecyclerView.S(view4);
                if (view4 instanceof jrc) {
                    jrc jrcVar = (jrc) view4;
                    if (z10 && (krcVar = lrcVar.E) != null && krcVar.z(S)) {
                        z = true;
                    }
                    jrcVar.setReordering(z);
                    break;
                }
                break;
            case 10:
                glc glcVar = (glc) this.c;
                boolean z11 = this.b;
                Location location = (Location) obj;
                if (location == null) {
                    glcVar.a(null);
                    break;
                } else {
                    Activity activity = LaunchActivity.H1;
                    if (activity == null) {
                        activity = bm.X(a.b);
                    }
                    if (activity == null || activity.isFinishing()) {
                        glcVar.a(null);
                        break;
                    } else {
                        if (z11) {
                            deVar = new de(3, new g83(), activity);
                            deVar.r(200L);
                        } else {
                            deVar = null;
                        }
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        x62 x62Var = new x62(z11, (Object) deVar, (Object) glcVar, (byte) 5);
                        Date date = new Date();
                        Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone("UTC"));
                        calendar.setTime(date);
                        String str = Math.round(latitude * 1000.0d) + ":" + Math.round(longitude * 1000.0d) + "at" + (((calendar.getTimeInMillis() / 1000) / 60) / 60);
                        if (b6d.b == null || !TextUtils.equals(b6d.a, str)) {
                            int[] iArr2 = new int[1];
                            xi7 s1 = xi7.s1(njc.t0);
                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
                            String str2 = s1.n4.F2.f;
                            TLObject c2 = s1.c2(str2);
                            TLRPC.User[] userArr = {c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null};
                            y5d y5dVar = new y5d(s1, userArr, latitude, longitude, iArr2, connectionsManager, x62Var, str);
                            if (userArr[0] == null) {
                                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                                tL_contacts_resolveUsername.username = str2;
                                iArr = iArr2;
                                iArr[0] = connectionsManager.sendRequest(tL_contacts_resolveUsername, new qo0((Object) iArr2, (Object) s1, (Object) userArr, (Object) y5dVar, (Object) x62Var, (byte) 20));
                            } else {
                                iArr = iArr2;
                                y5dVar.run();
                            }
                            r3 = new gwc(iArr, connectionsManager, (byte) 26);
                        } else {
                            x62Var.a(b6d.b);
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
                                    Context context = LaunchActivity.H1;
                                    if (context == null) {
                                        context = a.b;
                                    }
                                    if (context != null) {
                                        try {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                                            int i3 = nwb.L5;
                                            alertDialog$Builder.l(R.raw.permission_request_location, 72, nwb.x0(null, i3, false), null);
                                            alertDialog$Builder.m(i3, null);
                                            alertDialog$Builder.a.U = kh6.M0(2131749285, null);
                                            alertDialog$Builder.j(kh6.M0(2131751118, null), new kh(context, b));
                                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                            alertDialog$Builder.o();
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                    }
                                } else {
                                    try {
                                        final glc[] glcVarArr = {vaVar};
                                        final LocationListener[] locationListenerArr = {null};
                                        LocationListener locationListener = new LocationListener() { // from class: z5d
                                            @Override // android.location.LocationListener
                                            public final void onLocationChanged(Location location3) {
                                                LocationListener[] locationListenerArr2 = locationListenerArr;
                                                LocationListener locationListener2 = locationListenerArr2[0];
                                                if (locationListener2 != null) {
                                                    locationManager.removeUpdates(locationListener2);
                                                    locationListenerArr2[0] = null;
                                                }
                                                glc[] glcVarArr2 = glcVarArr;
                                                glc glcVar2 = glcVarArr2[0];
                                                if (glcVar2 != null) {
                                                    glcVar2.a(location3);
                                                    glcVarArr2[0] = null;
                                                }
                                            }
                                        };
                                        locationListenerArr[0] = locationListener;
                                        locationManager.requestLocationUpdates("gps", 1L, 0.0f, locationListener);
                                        break;
                                    } catch (Exception e2) {
                                        mf4.g(e2, true);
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
                p6d p6dVar = (p6d) this.c;
                p6dVar.getMessagesController().m((String) obj, this.b);
                p6dVar.a.h3.O(true);
                break;
        }
    }
}
