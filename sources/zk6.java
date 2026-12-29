// default package

import android.content.Intent;
import android.location.Location;
import android.location.LocationManager;
import android.os.SystemClock;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.LocationSharingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zk6 extends ph0 implements ax7, cq5, dq5 {
    public static volatile zk6[] S = new zk6[4];
    public static final String[] T = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    public static final HashMap U = new HashMap();
    public boolean H;
    public boolean I;
    public final SparseIntArray J;
    public final sp6 K;
    public long L;
    public final ArrayList M;
    public final sp6 N;
    public Boolean O;
    public boolean P;
    public final gq5 Q;
    public final fq5 R;
    public final sp6 a;
    public final ArrayList b;
    public final sp6 c;
    public final sp6 d;
    public final LocationManager e;
    public final xk6 f;
    public final xk6 h;
    public final xk6 n;
    public final zd3 r;
    public Location s;
    public long w;
    public boolean x;
    public long y;

    public zk6(int i) {
        super(i);
        this.a = new sp6();
        this.b = new ArrayList();
        this.c = new sp6();
        this.d = new sp6();
        byte b = 0;
        this.f = new xk6(this, b);
        this.h = new xk6(this, b);
        this.n = new xk6(this, b);
        this.r = new zd3((Object) this, (byte) 24);
        this.x = true;
        this.J = new SparseIntArray();
        this.K = new sp6();
        this.M = new ArrayList();
        this.N = new sp6();
        this.e = (LocationManager) a.b.getSystemService("location");
        this.Q = ((cl2) a.i()).onCreateLocationServicesAPI(a.b, this, this);
        fq5 onCreateLocationRequest = ((cl2) a.i()).onCreateLocationRequest();
        this.R = onCreateLocationRequest;
        g85 g85Var = (g85) onCreateLocationRequest;
        g85Var.c();
        g85Var.b();
        g85Var.a();
        nm.h3(new qk6(this, (byte) 4));
        getMessagesStorage().a.b(new qk6(this, (byte) 0));
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int codePointCount = upperCase.codePointCount(0, upperCase.length());
        if (codePointCount > 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < codePointCount; i++) {
            sb.append(Character.toChars(Character.codePointAt(upperCase, i) - (-127397)));
        }
        return sb.toString();
    }

    public static String c(double d, double d2) {
        if (d2 > 65.0d) {
            return "Arctic Ocean";
        }
        if (d > -88.0d && d < 40.0d && d2 > 0.0d) {
            return "Atlantic Ocean";
        }
        if (d > -60.0d && d < 20.0d && d2 <= 0.0d) {
            return "Atlantic Ocean";
        }
        if (d2 <= 30.0d && d >= 20.0d && d < 150.0d) {
            return "Indian Ocean";
        }
        if ((d > 106.0d || d < -60.0d) && d2 > 0.0d) {
            return "Pacific Ocean";
        }
        if ((d > 150.0d || d < -60.0d) && d2 <= 0.0d) {
            return "Pacific Ocean";
        }
        return null;
    }

    public static void d(Location location, int i, mk6 mk6Var) {
        Locale locale;
        HashMap hashMap = U;
        Runnable runnable = (Runnable) hashMap.get(mk6Var);
        if (runnable != null) {
            Utilities.e.a(runnable);
            hashMap.remove(mk6Var);
        }
        if (location == null) {
            mk6Var.K(null, null, null, null, null);
            return;
        }
        try {
            locale = fj6.D0().y;
        } catch (Exception unused) {
            locale = fj6.D0().z;
        }
        Locale locale2 = locale;
        Locale locale3 = locale2.getLanguage().contains("en") ? locale2 : Locale.US;
        js3 js3Var = Utilities.e;
        wk6 wk6Var = new wk6(locale2, location, i, locale3, mk6Var);
        js3Var.c(wk6Var, 300L);
        U.put(mk6Var, wk6Var);
    }

    public static int e(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    public static zk6 f(int i) {
        zk6 zk6Var;
        zk6 zk6Var2 = S[i];
        if (zk6Var2 != null) {
            return zk6Var2;
        }
        synchronized (zk6.class) {
            zk6Var = S[i];
            if (zk6Var == null) {
                zk6[] zk6VarArr = S;
                zk6 zk6Var3 = new zk6(i);
                zk6VarArr[i] = zk6Var3;
                zk6Var = zk6Var3;
            }
        }
        return zk6Var;
    }

    public static int g() {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += f(i2).M.size();
        }
        return i;
    }

    public static void q() {
        try {
            if (gyh.d("android.permission.ACCESS_COARSE_LOCATION") || gyh.d("android.permission.ACCESS_FINE_LOCATION")) {
                a.b.startService(new Intent(a.b, (Class<?>) LocationSharingService.class));
            } else {
                LocationSharingService.b();
            }
        } catch (Throwable th) {
            ug4.g(th, true);
            LocationSharingService.b();
        }
    }

    public static void s() {
        if (g() > 0) {
            return;
        }
        int i = LocationSharingService.d;
        new jy7(a.b).b(6, "live_location_paused");
        a.b.stopService(new Intent(a.b, (Class<?>) LocationSharingService.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        float[] fArr;
        w6c w6cVar;
        int i;
        int i2;
        int i3;
        k3c k3cVar;
        if (this.s == null) {
            return;
        }
        SparseIntArray sparseIntArray = this.J;
        byte b = 0;
        if (sparseIntArray.size() != 0) {
            if (z) {
                for (int i4 = 0; i4 < sparseIntArray.size(); i4++) {
                    getConnectionsManager().cancelRequest(sparseIntArray.keyAt(i4), false);
                }
            }
            sparseIntArray.clear();
        }
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int currentTime = getConnectionsManager().getCurrentTime();
            float[] fArr2 = new float[1];
            int i5 = 0;
            while (i5 < arrayList.size()) {
                yk6 yk6Var = (yk6) arrayList.get(i5);
                TLRPC.Message message = yk6Var.h.k;
                TLRPC.MessageMedia messageMedia = message.media;
                if (messageMedia != null && (k3cVar = messageMedia.geo) != null && yk6Var.g == yk6Var.f) {
                    int i6 = message.edit_date;
                    if (i6 == 0) {
                        i6 = message.date;
                    }
                    if (Math.abs(currentTime - i6) < 10) {
                        fArr = fArr2;
                        Location.distanceBetween(k3cVar.lat, k3cVar._long, this.s.getLatitude(), this.s.getLongitude(), fArr);
                        if (fArr[0] < 1.0f) {
                            i3 = i5;
                            i5 = i3 + 1;
                            fArr2 = fArr;
                        }
                        xzd xzdVar = new xzd();
                        xzdVar.peer = getMessagesController().n1(yk6Var.a);
                        xzdVar.id = yk6Var.b;
                        TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
                        xzdVar.media = tL_inputMediaGeoLive;
                        tL_inputMediaGeoLive.stopped = false;
                        tL_inputMediaGeoLive.geo_point = new x6c(b);
                        xzdVar.media.geo_point.lat = nm.c0(this.s.getLatitude());
                        xzdVar.media.geo_point._long = nm.c0(this.s.getLongitude());
                        xzdVar.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                        TLRPC.InputMedia inputMedia = xzdVar.media;
                        w6cVar = inputMedia.geo_point;
                        if (w6cVar.accuracy_radius != 0) {
                            w6cVar.flags |= 1;
                        }
                        i = yk6Var.g;
                        i2 = yk6Var.f;
                        if (i != i2) {
                            inputMedia.proximity_notification_radius = i2;
                            inputMedia.flags |= 8;
                        }
                        inputMedia.heading = e(this.s);
                        xzdVar.media.flags |= 4;
                        i3 = i5;
                        int sendRequest = getConnectionsManager().sendRequest(xzdVar, new rv0((Object) this, (Object) yk6Var, (Object) r3, (Object) xzdVar, (byte) 7));
                        int[] iArr = {sendRequest};
                        sparseIntArray.put(sendRequest, 0);
                        i5 = i3 + 1;
                        fArr2 = fArr;
                    }
                }
                fArr = fArr2;
                xzd xzdVar2 = new xzd();
                xzdVar2.peer = getMessagesController().n1(yk6Var.a);
                xzdVar2.id = yk6Var.b;
                TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive2 = new TLRPC.TL_inputMediaGeoLive();
                xzdVar2.media = tL_inputMediaGeoLive2;
                tL_inputMediaGeoLive2.stopped = false;
                tL_inputMediaGeoLive2.geo_point = new x6c(b);
                xzdVar2.media.geo_point.lat = nm.c0(this.s.getLatitude());
                xzdVar2.media.geo_point._long = nm.c0(this.s.getLongitude());
                xzdVar2.media.geo_point.accuracy_radius = (int) this.s.getAccuracy();
                TLRPC.InputMedia inputMedia2 = xzdVar2.media;
                w6cVar = inputMedia2.geo_point;
                if (w6cVar.accuracy_radius != 0) {
                }
                i = yk6Var.g;
                i2 = yk6Var.f;
                if (i != i2) {
                }
                inputMedia2.heading = e(this.s);
                xzdVar2.media.flags |= 4;
                i3 = i5;
                int sendRequest2 = getConnectionsManager().sendRequest(xzdVar2, new rv0((Object) this, (Object) yk6Var, (Object) iArr, (Object) xzdVar2, (byte) 7));
                int[] iArr2 = {sendRequest2};
                sparseIntArray.put(sendRequest2, 0);
                i5 = i3 + 1;
                fArr2 = fArr;
            }
        }
        getConnectionsManager().resumeNetworkMaybe();
        if (SystemClock.elapsedRealtime() > this.L) {
            r(false);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = ex7.O4;
        sp6 sp6Var = this.c;
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long longValue = l.longValue();
            if (!i(longValue) || (arrayList2 = (ArrayList) sp6Var.f(longValue)) == null) {
                return;
            }
            ArrayList arrayList3 = (ArrayList) objArr[1];
            boolean z = false;
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                dc7 dc7Var = (dc7) arrayList3.get(i4);
                if (dc7Var.Q3()) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= arrayList2.size()) {
                            arrayList2.add(dc7Var.k);
                            break;
                        } else {
                            if (dc7.G1(((TLRPC.Message) arrayList2.get(i5)).from_id) == dc7Var.d1()) {
                                arrayList2.set(i5, dc7Var.k);
                                break;
                            }
                            i5++;
                        }
                    }
                    z = true;
                } else {
                    TLRPC.Message message = dc7Var.k;
                    if (message.action instanceof dfc) {
                        long E0 = dc7.E0(message);
                        if (gj3.D(E0)) {
                            o(0, E0, false);
                        }
                    }
                }
            }
            if (z) {
                ex7.e().k(i3, l, Integer.valueOf(this.currentAccount));
                return;
            }
            return;
        }
        if (i == ex7.v) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            ArrayList arrayList4 = this.M;
            if (arrayList4.isEmpty()) {
                return;
            }
            ArrayList arrayList5 = (ArrayList) objArr[0];
            long longValue2 = ((Long) objArr[1]).longValue();
            ArrayList arrayList6 = null;
            for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                yk6 yk6Var = (yk6) arrayList4.get(i6);
                dc7 dc7Var2 = yk6Var.h;
                if (longValue2 == (dc7Var2 != null ? dc7.w0(dc7Var2.k) : 0L) && arrayList5.contains(Integer.valueOf(yk6Var.b))) {
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList();
                    }
                    arrayList6.add(Long.valueOf(yk6Var.a));
                }
            }
            if (arrayList6 != null) {
                for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                    k(((Long) arrayList6.get(i7)).longValue());
                }
                return;
            }
            return;
        }
        if (i == ex7.o0) {
            Long l2 = (Long) objArr[0];
            long longValue3 = l2.longValue();
            if (!i(longValue3) || (arrayList = (ArrayList) sp6Var.f(longValue3)) == null) {
                return;
            }
            ArrayList arrayList7 = (ArrayList) objArr[1];
            boolean z2 = false;
            for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                dc7 dc7Var3 = (dc7) arrayList7.get(i8);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList.size()) {
                        break;
                    }
                    if (dc7.G1(((TLRPC.Message) arrayList.get(i9)).from_id) == dc7Var3.d1()) {
                        if (dc7Var3.Q3()) {
                            arrayList.set(i9, dc7Var3.k);
                        } else {
                            arrayList.remove(i9);
                        }
                        z2 = true;
                    } else {
                        i9++;
                    }
                }
            }
            if (z2) {
                ex7.e().k(i3, l2, Integer.valueOf(this.currentAccount));
            }
        }
    }

    public final yk6 h(long j) {
        return (yk6) this.N.f(j);
    }

    public final boolean i(long j) {
        return this.N.h(j) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [f4e] */
    /* JADX WARN: Type inference failed for: r1v4, types: [org.telegram.tgnet.TLMethod] */
    /* JADX WARN: Type inference failed for: r1v7, types: [aud] */
    /* JADX WARN: Type inference failed for: r8v2, types: [org.telegram.tgnet.ConnectionsManager] */
    public final void j(long j) {
        ArrayList arrayList;
        ?? f4eVar;
        if (gj3.B(j) || (arrayList = (ArrayList) this.c.f(j)) == null || arrayList.isEmpty()) {
            return;
        }
        sp6 sp6Var = this.d;
        Integer num = (Integer) sp6Var.f(j);
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (num == null || num.intValue() + 60 <= elapsedRealtime) {
            sp6Var.k(j, Integer.valueOf(elapsedRealtime));
            int i = 0;
            if (gj3.y(j)) {
                long j2 = -j;
                if (qe2.S(this.currentAccount, j2)) {
                    f4eVar = new aud();
                    int size = arrayList.size();
                    while (i < size) {
                        i = zt6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, f4eVar.id);
                    }
                    f4eVar.channel = getMessagesController().j1(j2);
                    getConnectionsManager().sendRequest(f4eVar, new rk6(this, (byte) 2));
                }
            }
            f4eVar = new f4e();
            int size2 = arrayList.size();
            while (i < size2) {
                i = zt6.g(((TLRPC.Message) arrayList.get(i)).id, i, 1, f4eVar.id);
            }
            getConnectionsManager().sendRequest(f4eVar, new rk6(this, (byte) 2));
        }
    }

    public final void k(long j) {
        Utilities.d.b(new tu((Object) this, j, (byte) 19));
    }

    public final void l(yk6 yk6Var, int i) {
        getMessagesStorage().a.b(new lg4((Object) this, i, (Object) yk6Var, (byte) 5));
    }

    public final void m(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.s = location;
            if (location != null) {
                nm.h3(new xq3((byte) 28));
            }
        }
    }

    public final void n(Location location, boolean z) {
        Location location2;
        if (location == null) {
            return;
        }
        this.I = true;
        if (z || ((location2 = this.s) != null && location2.distanceTo(location) >= 20.0f)) {
            this.w = SystemClock.elapsedRealtime() - 30000;
            this.x = false;
        } else if (this.x) {
            this.w = SystemClock.elapsedRealtime() - 10000;
            this.x = false;
        }
        m(location);
    }

    public final void o(int i, long j, boolean z) {
        yk6 yk6Var = (yk6) this.N.f(j);
        if (yk6Var != null) {
            yk6Var.f = i;
        }
        getMessagesStorage().a.b(new hz1((Object) this, i, j, (byte) 2));
        if (z) {
            Utilities.d.b(new qk6(this, (byte) 6));
        }
    }

    public final void p() {
        LocationManager locationManager = this.e;
        if (this.H) {
            return;
        }
        this.y = SystemClock.elapsedRealtime();
        this.H = true;
        Boolean bool = this.O;
        if (bool == null) {
            ((cl2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((q7g) ((cf3) this.Q).b).c();
                return;
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        try {
            this.e.requestLocationUpdates("gps", 1L, 0.0f, this.f);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            this.e.requestLocationUpdates("network", 1L, 0.0f, this.h);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        try {
            this.e.requestLocationUpdates("passive", 1L, 0.0f, this.n);
        } catch (Exception e3) {
            ug4.g(e3, true);
        }
        if (this.s == null) {
            try {
                m(locationManager.getLastKnownLocation("gps"));
                if (this.s == null) {
                    m(locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                ug4.g(e4, true);
            }
        }
    }

    public final void r(boolean z) {
        this.H = false;
        Boolean bool = this.O;
        if (bool == null) {
            ((cl2) a.i()).getClass();
            bool = Boolean.valueOf(b.b.hasServices());
            this.O = bool;
        }
        if (bool.booleanValue()) {
            try {
                ((cl2) a.i()).removeLocationUpdates(this.r);
                ((q7g) ((cf3) this.Q).b).d();
            } catch (Throwable th) {
                ug4.g(th, false);
            }
        }
        xk6 xk6Var = this.f;
        LocationManager locationManager = this.e;
        locationManager.removeUpdates(xk6Var);
        if (z) {
            locationManager.removeUpdates(this.h);
            locationManager.removeUpdates(this.n);
        }
    }

    public final void t() {
        Location location;
        getUserConfig();
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            int i = 0;
            boolean z = false;
            while (i < arrayList.size()) {
                yk6 yk6Var = (yk6) arrayList.get(i);
                if (yk6Var.c <= getConnectionsManager().getCurrentTime()) {
                    arrayList.remove(i);
                    this.a.l(yk6Var.a);
                    l(yk6Var, 1);
                    nm.h3(new uk6(this, yk6Var, (byte) 2));
                    i--;
                    z = true;
                }
                i++;
            }
            if (z && arrayList.isEmpty()) {
                r(true);
            }
        }
        if (!this.H) {
            if (arrayList.isEmpty() || Math.abs(this.w - SystemClock.elapsedRealtime()) <= 30000) {
                return;
            }
            this.y = SystemClock.elapsedRealtime();
            p();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.I || Math.abs(this.y - elapsedRealtime) > 10000 || (SystemClock.elapsedRealtime() > this.L && Math.abs(this.w - SystemClock.elapsedRealtime()) >= 2000 && (location = this.s) != null && location.getElapsedRealtimeNanos() / 1000000 >= this.y)) {
            this.I = false;
            this.x = true;
            boolean z2 = SystemClock.elapsedRealtime() - this.w > 2000;
            this.y = elapsedRealtime;
            this.w = SystemClock.elapsedRealtime();
            a(z2);
        }
    }
}
