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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xi9 {
    public static final el6 k = new el6("RemoteMediaClient", null);
    public final wod c;
    public final en9 d;
    public final j07 e;
    public wud f;
    public TaskCompletionSource g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j = new ConcurrentHashMap();
    public final Object a = new Object();
    public final di9 b = new di9(Looper.getMainLooper(), (byte) 3);

    static {
        String str = wod.v;
    }

    public xi9(wod wodVar) {
        en9 en9Var = new en9(this);
        this.d = en9Var;
        this.c = wodVar;
        wodVar.h = new u89((Object) this, (byte) 27);
        wodVar.c = en9Var;
        this.e = new j07(this);
    }

    public static dcb t() {
        dcb dcbVar = new dcb(null, (byte) 1);
        dcbVar.a(new tsd(new Status(17, null, null, null), (byte) 0));
        return dcbVar;
    }

    public static final void x(ktd ktdVar) {
        try {
            ktdVar.p();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            ktdVar.a(new tsd(new Status(2100, null, null, null), (byte) 1));
        }
    }

    public final long a() {
        long o;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            o = this.c.o();
        }
        return o;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67 e = e();
            i = e != null ? e.f : 0;
        }
        return i;
    }

    public final m07 c() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        if (e == null) {
            return null;
        }
        Integer num = (Integer) e.O.get(e.x);
        if (num == null) {
            return null;
        }
        return (m07) e.H.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67 q67Var = this.c.f;
            mediaInfo = q67Var == null ? null : q67Var.a;
        }
        return mediaInfo;
    }

    public final q67 e() {
        q67 q67Var;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67Var = this.c.f;
        }
        return q67Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67 e = e();
            i = e != null ? e.e : 1;
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            n7f.e("Must be called from the main thread.");
            q67 q67Var = this.c.f;
            MediaInfo mediaInfo = q67Var == null ? null : q67Var.a;
            j = mediaInfo != null ? mediaInfo.e : 0L;
        }
        return j;
    }

    public final boolean h() {
        n7f.e("Must be called from the main thread.");
        if (i()) {
            return true;
        }
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        return (e != null && e.e == 5) || m() || l() || k();
    }

    public final boolean i() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        return e != null && e.e == 4;
    }

    public final boolean j() {
        n7f.e("Must be called from the main thread.");
        MediaInfo d = d();
        return d != null && d.b == 2;
    }

    public final boolean k() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        return (e == null || e.x == 0) ? false : true;
    }

    public final boolean l() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        if (e == null) {
            return false;
        }
        if (e.e != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        return e != null && e.e == 2;
    }

    public final boolean n() {
        n7f.e("Must be called from the main thread.");
        q67 e = e();
        return e != null && e.I;
    }

    public final void o(String str) {
        char c;
        int i;
        q67 q67Var;
        int[] j;
        wod wodVar = this.c;
        spd spdVar = wodVar.o;
        spd spdVar2 = wodVar.n;
        spd spdVar3 = wodVar.j;
        List list = wodVar.d;
        el6 el6Var = wodVar.a;
        el6Var.b("message received: %s", str);
        String str2 = el6Var.a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(TeXSymbolParser.TYPE_ATTR);
            long optLong = jSONObject.optLong("requestId", -1L);
            c = 1;
            try {
                switch (string.hashCode()) {
                    case -1830647528:
                        if (string.equals("LOAD_CANCELLED")) {
                            spdVar3.b(optLong, 2101, wod.c(jSONObject));
                            return;
                        }
                        return;
                    case -1790231854:
                        if (string.equals("QUEUE_ITEMS")) {
                            wodVar.s.b(optLong, 0, null);
                            wodVar.e("QUEUE_ITEMS", jSONObject);
                            if (wodVar.h != null) {
                                JSONArray jSONArray = jSONObject.getJSONArray("items");
                                m07[] m07VarArr = new m07[jSONArray.length()];
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    m07VarArr[i2] = new xl4(jSONArray.getJSONObject(i2)).i();
                                }
                                Iterator it = ((xi9) wodVar.h.b).i.iterator();
                                while (it.hasNext()) {
                                    ((wi9) it.next()).k(m07VarArr);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case -1125000185:
                        if (string.equals("INVALID_REQUEST")) {
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Request.", new Object[0]));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                ((spd) it2.next()).b(optLong, 2001, wod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case -262628938:
                        if (string.equals("LOAD_FAILED")) {
                            spdVar3.b(optLong, 2100, wod.c(jSONObject));
                            return;
                        }
                        return;
                    case 66247144:
                        if (string.equals("ERROR")) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                ((spd) it3.next()).b(optLong, 2100, wod.c(jSONObject));
                            }
                            if (wodVar.h != null) {
                                MediaError b = MediaError.b(jSONObject);
                                Iterator it4 = ((xi9) wodVar.h.b).i.iterator();
                                while (it4.hasNext()) {
                                    ((wi9) it4.next()).b(b);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    case 154411710:
                        if (string.equals("QUEUE_CHANGE")) {
                            wodVar.t.b(optLong, 0, null);
                            wodVar.e("QUEUE_CHANGE", jSONObject);
                            if (wodVar.h != null) {
                                String string2 = jSONObject.getString("changeType");
                                int[] j2 = wod.j(jSONObject.getJSONArray("itemIds"));
                                int optInt = jSONObject.optInt("insertBefore", 0);
                                if (j2 != null) {
                                    switch (string2.hashCode()) {
                                        case -2130463047:
                                            if (string2.equals("INSERT")) {
                                                Iterator it5 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it5.hasNext()) {
                                                    ((wi9) it5.next()).j(j2, optInt);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1881281404:
                                            if (string2.equals("REMOVE")) {
                                                Iterator it6 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it6.hasNext()) {
                                                    ((wi9) it6.next()).l(j2);
                                                }
                                                return;
                                            }
                                            return;
                                        case -1785516855:
                                            if (string2.equals("UPDATE")) {
                                                int[] j3 = wod.j(jSONObject.getJSONArray("itemIds"));
                                                n7f.i(j3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                                if (optJSONArray == null) {
                                                    Iterator it7 = ((xi9) wodVar.h.b).i.iterator();
                                                    while (it7.hasNext()) {
                                                        ((wi9) it7.next()).i(j3);
                                                    }
                                                    return;
                                                }
                                                ArrayList c2 = ef1.c(j3);
                                                int optInt2 = jSONObject.optInt("insertBefore", 0);
                                                int[] j4 = wod.j(optJSONArray);
                                                n7f.h(j4);
                                                ArrayList c3 = ef1.c(j4);
                                                Iterator it8 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it8.hasNext()) {
                                                    ((wi9) it8.next()).m(c2, c3, optInt2);
                                                }
                                                return;
                                            }
                                            return;
                                        case 1122976047:
                                            if (string2.equals("ITEMS_CHANGE")) {
                                                Iterator it9 = ((xi9) wodVar.h.b).i.iterator();
                                                while (it9.hasNext()) {
                                                    ((wi9) it9.next()).n(j2);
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
                            Log.w(str2, el6Var.d("received unexpected error: Invalid Player State.", new Object[0]));
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                ((spd) it10.next()).b(optLong, 2100, wod.c(jSONObject));
                            }
                            return;
                        }
                        return;
                    case 823510221:
                        if (string.equals("MEDIA_STATUS")) {
                            JSONArray jSONArray2 = jSONObject.getJSONArray("status");
                            if (jSONArray2.length() > 0) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(0);
                                boolean c4 = spdVar3.c(optLong);
                                int i3 = ((!spdVar2.d() || spdVar2.c(optLong)) && (!spdVar.d() || spdVar.c(optLong))) ? 0 : 1;
                                if (c4 || (q67Var = wodVar.f) == null) {
                                    q67 q67Var2 = new q67(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                                    q67Var2.b(jSONObject2, 0);
                                    wodVar.f = q67Var2;
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    i = uv7.K1;
                                } else {
                                    i = q67Var.b(jSONObject2, i3);
                                }
                                if ((i & 1) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    wodVar.i = -1;
                                    wodVar.i();
                                }
                                if ((i & 2) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    wodVar.i();
                                }
                                if ((i & 128) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                }
                                if ((i & 4) != 0) {
                                    wodVar.f();
                                }
                                if ((i & 8) != 0) {
                                    wodVar.h();
                                }
                                if ((i & 16) != 0) {
                                    wodVar.g();
                                }
                                if ((i & 32) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    u89 u89Var = wodVar.h;
                                    if (u89Var != null) {
                                        xi9 xi9Var = (xi9) u89Var.b;
                                        Iterator it11 = xi9Var.h.iterator();
                                        if (it11.hasNext()) {
                                            throw g37.l(it11);
                                        }
                                        Iterator it12 = xi9Var.i.iterator();
                                        while (it12.hasNext()) {
                                            ((wi9) it12.next()).a();
                                        }
                                    }
                                }
                                if ((i & 64) != 0) {
                                    wodVar.e = SystemClock.elapsedRealtime();
                                    wodVar.i();
                                }
                            } else {
                                wodVar.f = null;
                                wodVar.i();
                                wodVar.f();
                                wodVar.h();
                                wodVar.g();
                            }
                            Iterator it13 = list.iterator();
                            while (it13.hasNext()) {
                                ((spd) it13.next()).b(optLong, 0, null);
                            }
                            return;
                        }
                        return;
                    case 2107149050:
                        if (string.equals("QUEUE_ITEM_IDS")) {
                            wodVar.r.b(optLong, 0, null);
                            wodVar.e("QUEUE_ITEM_IDS", jSONObject);
                            if (wodVar.h == null || (j = wod.j(jSONObject.getJSONArray("itemIds"))) == null) {
                                return;
                            }
                            Iterator it14 = ((xi9) wodVar.h.b).i.iterator();
                            while (it14.hasNext()) {
                                ((wi9) it14.next()).i(j);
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
                Log.w(str2, el6Var.d("Message is malformed (%s); ignoring: %s", objArr));
            }
        } catch (JSONException e2) {
            e = e2;
            c = 1;
        }
    }

    public final void p(wi9 wi9Var) {
        n7f.e("Must be called from the main thread.");
        if (wi9Var != null) {
            this.i.add(wi9Var);
        }
    }

    public final BasePendingResult q(y27 y27Var) {
        n7f.e("Must be called from the main thread.");
        if (!w()) {
            return t();
        }
        mpd mpdVar = new mpd(this, y27Var, (byte) 2);
        x(mpdVar);
        return mpdVar;
    }

    public final void r() {
        n7f.e("Must be called from the main thread.");
        int f = f();
        if (f == 4 || f == 2) {
            n7f.e("Must be called from the main thread.");
            if (w()) {
                x(new uld(this, (byte) 5));
                return;
            } else {
                t();
                return;
            }
        }
        n7f.e("Must be called from the main thread.");
        if (w()) {
            x(new uld(this, (byte) 6));
        } else {
            t();
        }
    }

    public final int s() {
        m07 c;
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
        wud wudVar = this.f;
        if (wudVar == null) {
            return;
        }
        n7f.e("Must be called from the main thread.");
        String str = this.c.b;
        ef1.b(str);
        synchronized (wudVar.D) {
            wudVar.D.put(str, this);
        }
        dub b = eub.b();
        b.a = new wrd(wudVar, str, this);
        b.d = (char) 8413;
        wudVar.e(1, b.a());
        n7f.e("Must be called from the main thread.");
        if (w()) {
            x(new uld(this, (byte) 0));
        } else {
            t();
        }
    }

    public final void v(wud wudVar) {
        xi9 xi9Var;
        wud wudVar2 = this.f;
        if (wudVar2 != wudVar) {
            if (wudVar2 != null) {
                this.c.m();
                this.e.b();
                n7f.e("Must be called from the main thread.");
                String str = this.c.b;
                if (TextUtils.isEmpty(str)) {
                    ji6.j("Channel namespace cannot be null or empty");
                    return;
                }
                synchronized (wudVar2.D) {
                    xi9Var = (xi9) wudVar2.D.remove(str);
                }
                dub b = eub.b();
                b.a = new wrd(wudVar2, xi9Var, str);
                b.d = (char) 8414;
                wudVar2.e(1, b.a());
                this.d.b = null;
                this.b.removeCallbacksAndMessages(null);
            }
            this.f = wudVar;
            if (wudVar != null) {
                this.d.b = wudVar;
            }
        }
    }

    public final boolean w() {
        return this.f != null;
    }
}
