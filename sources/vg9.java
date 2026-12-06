// default package

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vg9 {
    public static final zi6 k = new zi6("RemoteMediaClient", null);
    public final emd c;
    public final ou9 d;
    public final py6 e;
    public fsd f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final ag9 b = new ag9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = emd.v;
    }

    public vg9(emd emdVar) {
        ou9 ou9Var = new ou9(this);
        this.d = ou9Var;
        this.c = emdVar;
        emdVar.h = new crd(this);
        emdVar.c = ou9Var;
        this.e = new py6(this);
    }

    public static t9b t() {
        t9b t9bVar = new t9b(null, (byte) 1);
        t9bVar.a(new bqd(new Status(17, null, null, null), (byte) 0));
        return t9bVar;
    }

    public static final void x(sqd sqdVar) {
        try {
            sqdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            sqdVar.a(new bqd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            r4f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            r4f.e("Must be called from the main thread.");
            x47 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final sy6 c() {
        r4f.e("Must be called from the main thread.");
        x47 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (sy6) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            r4f.e("Must be called from the main thread.");
            x47 x47Var = this.c.f;
            mediaInfo = x47Var == null ? null : x47Var.a;
        }
        return mediaInfo;
    }

    public final x47 e() {
        x47 x47Var;
        synchronized (this.a) {
            r4f.e("Must be called from the main thread.");
            x47Var = this.c.f;
        }
        return x47Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            r4f.e("Must be called from the main thread.");
            x47 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            r4f.e("Must be called from the main thread.");
            x47 x47Var = this.c.f;
            MediaInfo mediaInfo = x47Var == null ? null : x47Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        r4f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        r4f.e("Must be called from the main thread.");
        x47 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        r4f.e("Must be called from the main thread.");
        x47 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        r4f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        r4f.e("Must be called from the main thread.");
        x47 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        r4f.e("Must be called from the main thread.");
        x47 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        r4f.e("Must be called from the main thread.");
        x47 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        r4f.e("Must be called from the main thread.");
        x47 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        x47 x47Var;
        int[] j;
        emd emdVar = this.c;
        and andVar = emdVar.o;
        and andVar2 = emdVar.n;
        and andVar3 = emdVar.j;
        List list = emdVar.d;
        zi6 zi6Var = emdVar.a;
        zi6Var.b("message received: %s", str);
        String str2 = zi6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            andVar3.b(optLong, 2101, emd.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            emdVar.s.b(optLong, 0, null);
                            emdVar.e("QUEUE_ITEMS", jSONObject);
                            if (emdVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                sy6[] sy6VarArr = new sy6[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    sy6VarArr[i2] = new kt4(jSONArray.getJSONObject(i2)).d();
                                }
                                Iterator it = ((vg9) emdVar.h.a).i.iterator();
                                while (it.hasNext()) {
                                    ((ug9) it.next()).k(sy6VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, zi6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((and) it2.next()).b(optLong, 2001, emd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            andVar3.b(optLong, 2100, emd.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((and) it3.next()).b(optLong, 2100, emd.c(jSONObject));
                            }
                            if (emdVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((vg9) emdVar.h.a).i.iterator();
                                while (it4.hasNext()) {
                                    ((ug9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            emdVar.t.b(optLong, 0, null);
                            emdVar.e("QUEUE_CHANGE", jSONObject);
                            if (emdVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = emd.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((vg9) emdVar.h.a).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((ug9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((vg9) emdVar.h.a).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ug9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = emd.j(jSONObject.getJSONArray("itemIds"));
                                                r4f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((vg9) emdVar.h.a).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((ug9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = we1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = emd.j(optJSONArray);
                                                r4f.h(j4);
                                                ArrayList c3 = we1.c(j4);
                                                Iterator it8 = ((vg9) emdVar.h.a).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((ug9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((vg9) emdVar.h.a).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((ug9) it9.next()).n(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 431600379:
                        if (string.equals("INVALID_PLAYER_STATE")) {
                            Log.w(str2, zi6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((and) it10.next()).b(optLong, 2100, emd.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = andVar3.c(optLong);
                                int i3 = ((!andVar2.d() || andVar2.c(optLong)) && (!andVar.d() || andVar.c(optLong))) ? 0 : 1;
                                if (c4 || (x47Var = emdVar.f) == null) {
                                    x47 x47Var2 = new x47(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    x47Var2.b(jSONObject2, 0);
                                    emdVar.f = x47Var2;
                                    emdVar.e = SystemClock.elapsedRealtime();
                                    i = yt7.K1;
                                } else {
                                    i = x47Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    emdVar.e = SystemClock.elapsedRealtime();
                                    emdVar.i = -1;
                                    emdVar.i();
                                }
                                if ((i & 2) != 0) {
                                    emdVar.e = SystemClock.elapsedRealtime();
                                    emdVar.i();
                                }
                                if ((i & 128) != 0) {
                                    emdVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    emdVar.f();
                                }
                                if ((i & 8) != 0) {
                                    emdVar.h();
                                }
                                if ((i & 16) != 0) {
                                    emdVar.g();
                                }
                                if ((i & 32) != 0) {
                                    emdVar.e = SystemClock.elapsedRealtime();
                                    crd crdVar = emdVar.h;
                                    if (crdVar != null) {
                                        vg9 vg9Var = (vg9) crdVar.a;
                                        Iterator it11 = vg9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw ez6.l(it11);
                                        }
                                        Iterator it12 = vg9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((ug9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    emdVar.e = SystemClock.elapsedRealtime();
                                    emdVar.i();
                                }
                            } else {
                                emdVar.f = null;
                                emdVar.i();
                                emdVar.f();
                                emdVar.h();
                                emdVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((and) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            emdVar.r.b(optLong, 0, null);
                            emdVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (emdVar.h == null || (j = emd.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((vg9) emdVar.h.a).i.iterator();
                            while (it14.hasNext()) {
                                ((ug9) it14.next()).i(j);
                            }
                            return;
                        }
                        return;
                    default:
                        return;
                }
            } catch (JSONException e) {
                e = e;
                Object[] objArr = new Object[2];
                objArr[0] = e.getMessage();
                objArr[c] = str;
                Log.w(str2, zi6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ug9 ug9Var) {
        r4f.e("Must be called from the main thread.");
        if (ug9Var != null) {
            this.i.add(ug9Var);
        }
    }

    public final BasePendingResult q(g17 g17Var) {
        r4f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        umd umdVar = new umd(this, g17Var, (byte) 2);
        x(umdVar);
        return umdVar;
    }

    public final void r() {
        r4f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            r4f.e("Must be called from the main thread.");
            if (w()) {
                x(new cjd(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        r4f.e("Must be called from the main thread.");
        if (w()) {
            x(new cjd(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        sy6 c;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (c = c()) != null && c.a != null) {
                return 6;
            }
        }
        return 0;
    }

    public final void u() {
        fsd fsdVar = this.f;
        if (fsdVar == null) {
            return;
        }
        r4f.e("Must be called from the main thread.");
        String str = this.c.b;
        we1.b(str);
        synchronized (fsdVar.D) {
            fsdVar.D.put(str, this);
        }
        nrb b = orb.b();
        b.a = new epd(fsdVar, str, this);
        b.d = (char) 8413;
        fsdVar.e(1, b.a());
        r4f.e("Must be called from the main thread.");
        if (w()) {
            x(new cjd(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(fsd fsdVar) {
        vg9 vg9Var;
        fsd fsdVar2 = this.f;
        if (fsdVar2 != fsdVar) {
            if (fsdVar2 != null) {
                this.c.m();
                this.e.b();
                r4f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    eg6.i("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (fsdVar2.D) {
                    vg9Var = (vg9) fsdVar2.D.remove(str);
                }
                nrb b = orb.b();
                b.a = new epd(fsdVar2, vg9Var, str);
                b.d = (char) 8414;
                fsdVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = fsdVar;
            if (fsdVar != null) {
                this.d.b = fsdVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
