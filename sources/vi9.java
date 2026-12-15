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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vi9 {
    public static final cl6 k = new cl6("RemoteMediaClient", null);
    public final uod c;
    public final cn9 d;
    public final h07 e;
    public uud f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final bi9 b = new bi9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = uod.v;
    }

    public vi9(uod uodVar) {
        cn9 cn9Var = new cn9(this);
        this.d = cn9Var;
        this.c = uodVar;
        uodVar.h = new s89((Object) this, (byte) 27);
        uodVar.c = cn9Var;
        this.e = new h07(this);
    }

    public static bcb t() {
        bcb bcbVar = new bcb(null, (byte) 1);
        bcbVar.a(new rsd(new Status(17, null, null, null), (byte) 0));
        return bcbVar;
    }

    public static final void x(itd itdVar) {
        try {
            itdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            itdVar.a(new rsd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            l7f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            l7f.e("Must be called from the main thread.");
            o67 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final k07 c() {
        l7f.e("Must be called from the main thread.");
        o67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (k07) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            l7f.e("Must be called from the main thread.");
            o67 o67Var = this.c.f;
            mediaInfo = o67Var == null ? null : o67Var.a;
        }
        return mediaInfo;
    }

    public final o67 e() {
        o67 o67Var;
        synchronized (this.a) {
            l7f.e("Must be called from the main thread.");
            o67Var = this.c.f;
        }
        return o67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            l7f.e("Must be called from the main thread.");
            o67 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            l7f.e("Must be called from the main thread.");
            o67 o67Var = this.c.f;
            MediaInfo mediaInfo = o67Var == null ? null : o67Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        l7f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        l7f.e("Must be called from the main thread.");
        o67 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        l7f.e("Must be called from the main thread.");
        o67 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        l7f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        l7f.e("Must be called from the main thread.");
        o67 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        l7f.e("Must be called from the main thread.");
        o67 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        l7f.e("Must be called from the main thread.");
        o67 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        l7f.e("Must be called from the main thread.");
        o67 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        o67 o67Var;
        int[] j;
        uod uodVar = this.c;
        qpd qpdVar = uodVar.o;
        qpd qpdVar2 = uodVar.n;
        qpd qpdVar3 = uodVar.j;
        List list = uodVar.d;
        cl6 cl6Var = uodVar.a;
        cl6Var.b("message received: %s", str);
        String str2 = cl6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            qpdVar3.b(optLong, 2101, uod.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            uodVar.s.b(optLong, 0, null);
                            uodVar.e("QUEUE_ITEMS", jSONObject);
                            if (uodVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                k07[] k07VarArr = new k07[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    k07VarArr[i2] = new xl4(jSONArray.getJSONObject(i2)).i();
                                }
                                Iterator it = ((vi9) uodVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((ui9) it.next()).k(k07VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, cl6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((qpd) it2.next()).b(optLong, 2001, uod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            qpdVar3.b(optLong, 2100, uod.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((qpd) it3.next()).b(optLong, 2100, uod.c(jSONObject));
                            }
                            if (uodVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((vi9) uodVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((ui9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            uodVar.t.b(optLong, 0, null);
                            uodVar.e("QUEUE_CHANGE", jSONObject);
                            if (uodVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = uod.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((vi9) uodVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((ui9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((vi9) uodVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((ui9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = uod.j(jSONObject.getJSONArray("itemIds"));
                                                l7f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((vi9) uodVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((ui9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = ef1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = uod.j(optJSONArray);
                                                l7f.h(j4);
                                                ArrayList c3 = ef1.c(j4);
                                                Iterator it8 = ((vi9) uodVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((ui9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((vi9) uodVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((ui9) it9.next()).n(j2);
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
                            Log.w(str2, cl6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((qpd) it10.next()).b(optLong, 2100, uod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = qpdVar3.c(optLong);
                                int i3 = ((!qpdVar2.d() || qpdVar2.c(optLong)) && (!qpdVar.d() || qpdVar.c(optLong))) ? 0 : 1;
                                if (c4 || (o67Var = uodVar.f) == null) {
                                    o67 o67Var2 = new o67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    o67Var2.b(jSONObject2, 0);
                                    uodVar.f = o67Var2;
                                    uodVar.e = SystemClock.elapsedRealtime();
                                    i = sv7.K1;
                                } else {
                                    i = o67Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    uodVar.e = SystemClock.elapsedRealtime();
                                    uodVar.i = -1;
                                    uodVar.i();
                                }
                                if ((i & 2) != 0) {
                                    uodVar.e = SystemClock.elapsedRealtime();
                                    uodVar.i();
                                }
                                if ((i & 128) != 0) {
                                    uodVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    uodVar.f();
                                }
                                if ((i & 8) != 0) {
                                    uodVar.h();
                                }
                                if ((i & 16) != 0) {
                                    uodVar.g();
                                }
                                if ((i & 32) != 0) {
                                    uodVar.e = SystemClock.elapsedRealtime();
                                    s89 s89Var = uodVar.h;
                                    if (s89Var != null) {
                                        vi9 vi9Var = (vi9) s89Var.b;
                                        Iterator it11 = vi9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw e37.l(it11);
                                        }
                                        Iterator it12 = vi9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((ui9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    uodVar.e = SystemClock.elapsedRealtime();
                                    uodVar.i();
                                }
                            } else {
                                uodVar.f = null;
                                uodVar.i();
                                uodVar.f();
                                uodVar.h();
                                uodVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((qpd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            uodVar.r.b(optLong, 0, null);
                            uodVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (uodVar.h == null || (j = uod.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((vi9) uodVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((ui9) it14.next()).i(j);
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
                Log.w(str2, cl6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(ui9 ui9Var) {
        l7f.e("Must be called from the main thread.");
        if (ui9Var != null) {
            this.i.add(ui9Var);
        }
    }

    public final BasePendingResult q(w27 w27Var) {
        l7f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        kpd kpdVar = new kpd(this, w27Var, (byte) 2);
        x(kpdVar);
        return kpdVar;
    }

    public final void r() {
        l7f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            l7f.e("Must be called from the main thread.");
            if (w()) {
                x(new sld(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        l7f.e("Must be called from the main thread.");
        if (w()) {
            x(new sld(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        k07 c;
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
        uud uudVar = this.f;
        if (uudVar == null) {
            return;
        }
        l7f.e("Must be called from the main thread.");
        String str = this.c.b;
        ef1.b(str);
        synchronized (uudVar.D) {
            uudVar.D.put(str, this);
        }
        aub b = bub.b();
        b.a = new urd(uudVar, str, this);
        b.d = (char) 8413;
        uudVar.e(1, b.a());
        l7f.e("Must be called from the main thread.");
        if (w()) {
            x(new sld(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(uud uudVar) {
        vi9 vi9Var;
        uud uudVar2 = this.f;
        if (uudVar2 != uudVar) {
            if (uudVar2 != null) {
                this.c.m();
                this.e.b();
                l7f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    hi6.j("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (uudVar2.D) {
                    vi9Var = (vi9) uudVar2.D.remove(str);
                }
                aub b = bub.b();
                b.a = new urd(uudVar2, vi9Var, str);
                b.d = (char) 8414;
                uudVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = uudVar;
            if (uudVar != null) {
                this.d.b = uudVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
