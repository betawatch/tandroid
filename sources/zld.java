// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zld {
    public static final String v;
    public final ui6 a;
    public final String b;
    public du9 c;
    public final List d;
    public long e;
    public r47 f;
    public Long g;
    public e59 h;
    public int i;
    public final vmd j;
    public final vmd k;
    public final vmd l;
    public final vmd m;
    public final vmd n;
    public final vmd o;
    public final vmd p;
    public final vmd q;
    public final vmd r;
    public final vmd s;
    public final vmd t;
    public final vmd u;

    static {
        Pattern pattern = re1.a;
        v = "urn:x-cast:com.google.cast.media";
    }

    public zld() {
        String str = v;
        re1.b(str);
        this.b = str;
        this.a = new ui6("MediaControlChannel", null);
        this.d = DesugarCollections.synchronizedList(new ArrayList());
        this.i = -1;
        vmd vmdVar = new vmd(86400000L, "load");
        this.j = vmdVar;
        vmd vmdVar2 = new vmd(86400000L, "pause");
        this.k = vmdVar2;
        vmd vmdVar3 = new vmd(86400000L, "play");
        this.l = vmdVar3;
        vmd vmdVar4 = new vmd(86400000L, "stop");
        vmd vmdVar5 = new vmd(10000L, "seek");
        this.m = vmdVar5;
        vmd vmdVar6 = new vmd(86400000L, "volume");
        this.n = vmdVar6;
        vmd vmdVar7 = new vmd(86400000L, "mute");
        this.o = vmdVar7;
        vmd vmdVar8 = new vmd(86400000L, "status");
        this.p = vmdVar8;
        vmd vmdVar9 = new vmd(86400000L, "activeTracks");
        vmd vmdVar10 = new vmd(86400000L, "trackStyle");
        vmd vmdVar11 = new vmd(86400000L, "queueInsert");
        vmd vmdVar12 = new vmd(86400000L, "queueUpdate");
        this.q = vmdVar12;
        vmd vmdVar13 = new vmd(86400000L, "queueRemove");
        vmd vmdVar14 = new vmd(86400000L, "queueReorder");
        vmd vmdVar15 = new vmd(86400000L, "queueFetchItemIds");
        this.r = vmdVar15;
        vmd vmdVar16 = new vmd(86400000L, "queueFetchItemRange");
        this.t = vmdVar16;
        this.s = new vmd(86400000L, "queueFetchItems");
        vmd vmdVar17 = new vmd(86400000L, "setPlaybackRate");
        this.u = vmdVar17;
        vmd vmdVar18 = new vmd(86400000L, "skipAd");
        k(vmdVar);
        k(vmdVar2);
        k(vmdVar3);
        k(vmdVar4);
        k(vmdVar5);
        k(vmdVar6);
        k(vmdVar7);
        k(vmdVar8);
        k(vmdVar9);
        k(vmdVar10);
        k(vmdVar11);
        k(vmdVar12);
        k(vmdVar13);
        k(vmdVar14);
        k(vmdVar15);
        k(vmdVar16);
        k(vmdVar16);
        k(vmdVar17);
        k(vmdVar18);
        d();
    }

    public static rld c(JSONObject jSONObject) {
        MediaError.b(jSONObject);
        rld rldVar = new rld();
        Pattern pattern = re1.a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return rldVar;
    }

    public static int[] j(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.getInt(i);
        }
        return iArr;
    }

    public final void a(gmd gmdVar, int i, Integer num) {
        JSONObject jSONObject = new JSONObject();
        long l = l();
        try {
            jSONObject.put("requestId", l);
            jSONObject.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", p());
            if (i != 0) {
                jSONObject.put("jump", i);
            }
            String b = u1f.b(num);
            if (b != null) {
                jSONObject.put("repeatMode", b);
            }
            int i2 = this.i;
            if (i2 != -1) {
                jSONObject.put("sequenceNumber", i2);
            }
        } catch (JSONException unused) {
        }
        n(l, jSONObject.toString());
        this.q.a(l, new wqb(this, gmdVar, (byte) 11));
    }

    public final long b(double d, long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        if (elapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (elapsedRealtime * d));
        if (j2 > 0 && j3 > j2) {
            return j2;
        }
        if (j3 >= 0) {
            return j3;
        }
        return 0L;
    }

    public final void d() {
        this.e = 0L;
        this.f = null;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((vmd) it.next()).f(2002);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        if (jSONObject.has("sequenceNumber")) {
            this.i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            ui6 ui6Var = this.a;
            Log.w(ui6Var.a, ui6Var.d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    public final void f() {
        e59 e59Var = this.h;
        if (e59Var != null) {
            kg9 kg9Var = (kg9) e59Var.b;
            Iterator it = kg9Var.h.iterator();
            if (it.hasNext()) {
                throw wx6.l(it);
            }
            Iterator it2 = kg9Var.i.iterator();
            while (it2.hasNext()) {
                ((jg9) it2.next()).c();
            }
        }
    }

    public final void g() {
        e59 e59Var = this.h;
        if (e59Var != null) {
            kg9 kg9Var = (kg9) e59Var.b;
            Iterator it = kg9Var.h.iterator();
            if (it.hasNext()) {
                throw wx6.l(it);
            }
            Iterator it2 = kg9Var.i.iterator();
            while (it2.hasNext()) {
                ((jg9) it2.next()).d();
            }
        }
    }

    public final void h() {
        e59 e59Var = this.h;
        if (e59Var != null) {
            kg9 kg9Var = (kg9) e59Var.b;
            Iterator it = kg9Var.h.iterator();
            if (it.hasNext()) {
                throw wx6.l(it);
            }
            Iterator it2 = kg9Var.i.iterator();
            while (it2.hasNext()) {
                ((jg9) it2.next()).e();
            }
        }
    }

    public final void i() {
        e59 e59Var = this.h;
        if (e59Var != null) {
            kg9 kg9Var = (kg9) e59Var.b;
            Iterator it = kg9Var.j.values().iterator();
            if (!it.hasNext()) {
                Iterator it2 = kg9Var.h.iterator();
                if (it2.hasNext()) {
                    throw wx6.l(it2);
                }
                Iterator it3 = kg9Var.i.iterator();
                while (it3.hasNext()) {
                    ((jg9) it3.next()).g();
                }
                return;
            }
            if (it.next() != null) {
                ucc.d();
            } else {
                if (kg9Var.h()) {
                    throw null;
                }
                if (!kg9Var.h()) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public final void k(vmd vmdVar) {
        this.d.add(vmdVar);
    }

    public final long l() {
        du9 du9Var = this.c;
        if (du9Var != null) {
            return ((AtomicLong) du9Var.c).getAndIncrement();
        }
        ui6 ui6Var = this.a;
        Log.e(ui6Var.a, ui6Var.d("Attempt to generate requestId without a sink", new Object[0]));
        return 0L;
    }

    public final void m() {
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((vmd) it.next()).f(2002);
            }
        }
        d();
    }

    public final void n(long j, String str) {
        du9 du9Var = this.c;
        if (du9Var == null) {
            ui6 ui6Var = this.a;
            Log.e(ui6Var.a, ui6Var.d("Attempt to send text message without a sink", new Object[0]));
            return;
        }
        asd asdVar = (asd) du9Var.b;
        if (asdVar == null) {
            xob.c("Device is not connected");
            return;
        }
        String str2 = this.b;
        re1.b(str2);
        if (TextUtils.isEmpty(str)) {
            zf6.i("The message payload cannot be null or empty");
            return;
        }
        if (str.length() > 524288) {
            ui6 ui6Var2 = asd.H;
            Log.w(ui6Var2.a, ui6Var2.d("Message send failed. Message exceeds maximum size", new Object[0]));
            zf6.i("Message exceeds maximum size524288");
        } else {
            grb b = hrb.b();
            b.a = new gpd(asdVar, str2, str, (byte) 1);
            b.d = (char) 8405;
            asdVar.e(1, b.a()).addOnFailureListener(new oi2(du9Var, j, (byte) 9));
        }
    }

    public final long o() {
        qx6 qx6Var;
        r47 r47Var = this.f;
        MediaInfo mediaInfo = r47Var == null ? null : r47Var.a;
        if (mediaInfo != null && r47Var != null) {
            Long l = this.g;
            if (l != null) {
                if (l.equals(4294967296000L)) {
                    r47 r47Var2 = this.f;
                    if (r47Var2.L != null) {
                        long longValue = l.longValue();
                        r47 r47Var3 = this.f;
                        if (r47Var3 != null && (qx6Var = r47Var3.L) != null) {
                            long j = qx6Var.b;
                            r3 = !qx6Var.d ? b(1.0d, j, -1L) : j;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = r47Var2 == null ? null : r47Var2.a;
                    if ((mediaInfo2 != null ? mediaInfo2.e : 0L) >= 0) {
                        long longValue2 = l.longValue();
                        r47 r47Var4 = this.f;
                        MediaInfo mediaInfo3 = r47Var4 != null ? r47Var4.a : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.e : 0L);
                    }
                }
                return l.longValue();
            }
            if (this.e != 0) {
                double d = r47Var.d;
                long j2 = r47Var.h;
                return (d == 0.0d || r47Var.e != 2) ? j2 : b(d, j2, mediaInfo.e);
            }
        }
        return 0L;
    }

    public final long p() {
        r47 r47Var = this.f;
        if (r47Var != null) {
            return r47Var.b;
        }
        throw new mld();
    }
}
