// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.location.Location;
import android.location.LocationManager;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yw(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x046d, code lost:
    
        if (r4 == 0) goto L130;
     */
    @Override // pv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        qm6 qm6Var;
        ImageView imageView;
        yh6 h;
        int i;
        byte b = this.a;
        byte b2 = 2;
        Location location = null;
        byte b3 = 1;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                m mVar = (m) obj2;
                Float f = (Float) obj;
                o oVar = mVar.M;
                if (mVar == oVar.v0[0]) {
                    if (oVar.i0.e0.getCurrentProgress() > f.floatValue()) {
                        oVar.i0.e0.a(false, 0.0f);
                    }
                    oVar.i0.e0.a(true, f.floatValue());
                    break;
                }
                break;
            case 1:
                ay0 ay0Var = (ay0) obj2;
                Float f2 = (Float) obj;
                ay0Var.F.setLoadProgressAnimated(f2.floatValue());
                if (f2.floatValue() == 1.0f) {
                    ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration.setInterpolator(n63.f);
                    duration.addUpdateListener(new yw0(ay0Var, (byte) 1));
                    duration.addListener(new h0(ay0Var, (byte) 27));
                    duration.start();
                    break;
                }
                break;
            case 2:
                z31 z31Var = (z31) obj2;
                Float f3 = (Float) obj;
                v21 v21Var = z31Var.q;
                if (v21Var != null) {
                    if (!z31Var.e.top) {
                        v21Var.b(r13.getHeight() - f3.floatValue());
                        break;
                    }
                }
                break;
            case 3:
                ((pa9) obj2).d((List) obj);
                break;
            case 4:
                v22 v22Var = ((b32) obj2).d3;
                if (v22Var != null) {
                    v22Var.h0(obj);
                    break;
                }
                break;
            case 5:
                w32 w32Var = (w32) obj2;
                Float f4 = (Float) obj;
                w32Var.T.setLoadProgressAnimated(f4.floatValue());
                if (f4.floatValue() == 1.0f) {
                    ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(200L);
                    duration2.setInterpolator(n63.f);
                    duration2.addUpdateListener(new lt1(w32Var, (byte) 4));
                    duration2.addListener(new f91((Object) w32Var, (byte) 15));
                    duration2.start();
                    w32Var.d0();
                    break;
                }
                break;
            case 6:
                TLRPC.User user = (TLRPC.User) obj;
                wh2 wh2Var = ((nh2) obj2).b;
                qh2 A0 = wh2Var.A0();
                ArrayList arrayList = wh2Var.F;
                qm6 qm6Var2 = wh2Var.M;
                ArrayList arrayList2 = (qm6Var2 == null || qm6Var2.m() == 0) ? arrayList : wh2Var.H;
                if (qm6Var2 != null) {
                    int m = qm6Var2.m();
                    qm6Var = qm6Var2;
                    break;
                }
                qm6Var = wh2Var.K;
                if (qm6Var.f(user.id) == null) {
                    if (se2.T(wh2Var.n)) {
                        TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                        tL_channelParticipant.inviter_id = wh2Var.getUserConfig().e();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_channelParticipant.peer = tL_peerUser;
                        tL_peerUser.user_id = user.id;
                        tL_channelParticipant.date = wh2Var.getConnectionsManager().getCurrentTime();
                        arrayList2.add(0, tL_channelParticipant);
                        qm6Var.k(user.id, tL_channelParticipant);
                    } else {
                        TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                        tL_chatParticipant.user_id = user.id;
                        tL_chatParticipant.inviter_id = wh2Var.getUserConfig().e();
                        arrayList2.add(0, tL_chatParticipant);
                        qm6Var.k(user.id, tL_chatParticipant);
                    }
                }
                if (arrayList2 == arrayList) {
                    Collections.sort(arrayList, new va((byte) 26));
                }
                wh2Var.D0(A0);
                break;
            case 7:
                jy jyVar = (jy) obj2;
                int intValue = ((Integer) obj).intValue();
                switch (jyVar.a) {
                    case 6:
                        zi8 zi8Var = (zi8) jyVar.d;
                        zi8Var.s0(false);
                        pd8 pd8Var = zi8Var.v1;
                        pd8Var.h(intValue, true);
                        pd8Var.g();
                        zi8Var.setNewColor(intValue);
                        d36 d36Var = zi8Var.g1;
                        d36Var.setSelectedColorIndex(pd8Var.d());
                        d36Var.getAdapter().f();
                        break;
                    default:
                        oib oibVar = (oib) jyVar.d;
                        oibVar.C0(false);
                        pd8 pd8Var2 = (pd8) jyVar.c;
                        pd8Var2.h(intValue, true);
                        pd8Var2.g();
                        oibVar.setNewColor(intValue);
                        a38 a38Var = oibVar.W0;
                        a38Var.setSelectedColorIndex(pd8Var2.d());
                        a38Var.getAdapter().f();
                        break;
                }
            case 8:
                ((im3) obj2).S.T4(((Float) obj).floatValue());
                break;
            case 9:
                lh6 lh6Var = (lh6) obj2;
                lh6Var.F = (w45) obj;
                int i2 = ul.B(lh6Var.getThemedColor(svb.d6)) < 0.721f ? R.raw.mapstyle_night : 0;
                if (i2 != 0) {
                    lh6Var.i0 = true;
                    lh6Var.F.i(((lcf) a.j()).loadRawResourceStyle(a.b, i2));
                }
                lh6Var.F.n(ul.M(70.0f), 0, ul.M(70.0f), lh6Var.o0());
                if (lh6Var.F != null) {
                    ((ku) ((vn2) lh6Var.H).b).animate().alpha(1.0f).setStartDelay(200L).setDuration(100L).setUpdateListener(new ud6(lh6Var, b3)).start();
                    boolean z = lh6Var.U0;
                    w45 w45Var = lh6Var.F;
                    float f5 = z ? w45Var.f() + 4.0f : w45Var.e() - 4.0f;
                    TLRPC.TL_channelLocation tL_channelLocation = lh6Var.H0;
                    if (tL_channelLocation != null) {
                        TLRPC.GeoPoint geoPoint = tL_channelLocation.geo_point;
                        double d = geoPoint.lat;
                        double d2 = geoPoint._long;
                        gh6 gh6Var = new gh6();
                        if (ai3.D(lh6Var.m0)) {
                            gh6Var.c = lh6Var.getMessagesController().X1(Long.valueOf(lh6Var.m0));
                        } else {
                            gh6Var.d = lh6Var.getMessagesController().M0(Long.valueOf(-lh6Var.m0));
                        }
                        gh6Var.a = lh6Var.m0;
                        lh6Var.H0(gh6Var);
                        try {
                            xu4 xu4Var = (xu4) ((lcf) a.j()).onCreateMarkerOptions();
                            ((up6) xu4Var.b).a = new LatLng(d, d2);
                            Bitmap i0 = lh6Var.i0(gh6Var);
                            if (i0 != null) {
                                ((up6) xu4Var.b).d = r1e.a(i0);
                                up6 up6Var = (up6) xu4Var.b;
                                up6Var.e = 0.5f;
                                up6Var.f = 0.8010882f;
                                gh6Var.e = lh6Var.F.a(xu4Var);
                                if (!ijc.D(gh6Var.c)) {
                                    xu4 xu4Var2 = (xu4) ((lcf) a.j()).onCreateMarkerOptions();
                                    ((up6) xu4Var2.b).a = new LatLng(d, d2);
                                    up6 up6Var2 = (up6) xu4Var2.b;
                                    up6Var2.r = true;
                                    up6Var2.d = r1e.b(R.drawable.map_pin_circle);
                                    up6 up6Var3 = (up6) xu4Var2.b;
                                    up6Var3.e = 0.5f;
                                    up6Var3.f = 0.5f;
                                    gh6Var.f = lh6Var.F.a(xu4Var2);
                                }
                                lh6Var.o0.add(gh6Var);
                                lh6Var.p0.k(gh6Var.a, gh6Var);
                            }
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        lh6Var.F.h(((lcf) a.j()).newCameraUpdateLatLngZoom(gh6Var.e.a(), f5));
                    } else {
                        k97 k97Var = lh6Var.J0;
                        if (k97Var == null) {
                            Location location2 = new Location("network");
                            lh6Var.A0 = location2;
                            TLRPC.TL_channelLocation tL_channelLocation2 = lh6Var.I0;
                            if (tL_channelLocation2 != null) {
                                TLRPC.GeoPoint geoPoint2 = tL_channelLocation2.geo_point;
                                lh6Var.F.h(((lcf) a.j()).newCameraUpdateLatLngZoom(new jo5(geoPoint2.lat, geoPoint2._long), f5));
                                lh6Var.A0.setLatitude(lh6Var.I0.geo_point.lat);
                                lh6Var.A0.setLongitude(lh6Var.I0.geo_point._long);
                                lh6Var.A0.setAccuracy(lh6Var.I0.geo_point.accuracy_radius);
                                lh6Var.Q.L(lh6Var.A0);
                            } else {
                                location2.setLatitude(20.659322d);
                                lh6Var.A0.setLongitude(-11.40625d);
                            }
                        } else if (k97Var.D3()) {
                            gh6 c0 = lh6Var.c0(lh6Var.J0.k);
                            if (!lh6Var.q0()) {
                                lh6Var.F.h(((lcf) a.j()).newCameraUpdateLatLngZoom(c0.e.a(), f5));
                            }
                        } else {
                            double latitude = lh6Var.A0.getLatitude();
                            double longitude = lh6Var.A0.getLongitude();
                            jo5 jo5Var = new jo5(latitude, longitude);
                            try {
                                w45 w45Var2 = lh6Var.F;
                                xu4 xu4Var3 = (xu4) ((lcf) a.j()).onCreateMarkerOptions();
                                ((up6) xu4Var3.b).a = new LatLng(latitude, longitude);
                                ((up6) xu4Var3.b).d = r1e.b(R.drawable.map_pin2);
                                w45Var2.a(xu4Var3);
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                            lh6Var.F.h(((lcf) a.j()).newCameraUpdateLatLngZoom(jo5Var, f5));
                            lh6Var.n0 = false;
                            lh6Var.q0();
                        }
                    }
                    lh6Var.F.g().i0();
                    lh6Var.F.g().j0();
                    lh6Var.F.g().g0();
                    lh6Var.F.l(new tg6(lh6Var, (byte) 7));
                    lh6Var.F.m(new p32((byte) 7));
                    w45 w45Var3 = lh6Var.F;
                    ug6 ug6Var = new ug6(lh6Var, (byte) 6);
                    et4 et4Var = w45Var3.a;
                    d45 d45Var = new d45(ug6Var, b2);
                    et4Var.getClass();
                    try {
                        dje djeVar = (dje) et4Var.b;
                        whd whdVar = new whd(d45Var, (short) 0);
                        Parcel R = djeVar.R();
                        wtd.c(R, whdVar);
                        djeVar.V(R, 97);
                        LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                        List<String> providers = locationManager.getProviders(true);
                        for (int size = providers.size() - 1; size >= 0; size--) {
                            location = locationManager.getLastKnownLocation(providers.get(size));
                            if (location != null) {
                                lh6Var.z0 = location;
                                lh6Var.E0(location);
                                lh6Var.K0();
                                lh6Var.L0();
                                if (lh6Var.j0 && lh6Var.getParentActivity() != null) {
                                    lh6Var.j0 = false;
                                    lh6Var.g0();
                                }
                                imageView = lh6Var.c;
                                if (imageView != null && imageView.getVisibility() == 0 && (h = lh6Var.getLocationController().h(lh6Var.m0)) != null && (i = h.f) > 0) {
                                    lh6Var.h0(i);
                                }
                            }
                        }
                        lh6Var.z0 = location;
                        lh6Var.E0(location);
                        lh6Var.K0();
                        lh6Var.L0();
                        if (lh6Var.j0) {
                            lh6Var.j0 = false;
                            lh6Var.g0();
                        }
                        imageView = lh6Var.c;
                        if (imageView != null) {
                            lh6Var.h0(i);
                        }
                    } catch (RemoteException e3) {
                        i8d.j(e3);
                        return;
                    }
                }
                ul.e3(new ug6(lh6Var, (byte) 5));
                break;
            case 10:
                cm3 cm3Var = (cm3) obj2;
                int i3 = ((kj0) obj).a;
                ul.e3(new j86(cm3Var, i3 != 0 ? gj0.i(i3) : null, (byte) 24));
                break;
            case 11:
                ((oib) obj2).q0((Integer) obj);
                break;
            case 12:
                fx1 fx1Var = (fx1) obj2;
                if (((kj0) obj).a == 0) {
                    ul.e3(fx1Var);
                    break;
                }
                break;
            case 13:
                RectF rectF = ProfileActivity.s7;
                ((ArrayList) obj2).add((TLRPC.User) obj);
                break;
            case 14:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                RectF rectF2 = ProfileActivity.s7;
                for (int i4 = 0; i4 < profileActivity.v2.participants.participants.size(); i4++) {
                    if (profileActivity.v2.participants.participants.get(i4).user_id == user2.id) {
                        profileActivity.v2.participants.participants.remove(i4);
                        profileActivity.j4(true, false);
                        break;
                    }
                }
                break;
            case 15:
                View view = ((ProxyListActivity) obj2).b.U((View) obj).a;
                if (view instanceof i49) {
                    i49 i49Var = (i49) view;
                    i49Var.setChecked(i49Var.d == fma.w1);
                    i49Var.b();
                    break;
                }
                break;
            case 16:
                eca ecaVar = (eca) obj2;
                if (((kj0) obj).a == 0) {
                    ul.e3(new vba(ecaVar, b3));
                    break;
                }
                break;
            default:
                fkc fkcVar = (fkc) obj2;
                int i5 = ((kj0) obj).a;
                boolean z2 = i5 == 0;
                String i6 = z2 ? null : gj0.i(i5);
                if4.b("StarsController.buy onResult " + z2 + " " + i6);
                ul.e3(new jw6((Object) fkcVar, z2, (Object) i6, (byte) 25));
                break;
        }
    }
}
