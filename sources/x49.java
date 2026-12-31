// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x49 implements ss7 {
    public static final LongSparseArray[] M = new LongSparseArray[4];
    public boolean H;
    public boolean I;
    public final u49 J;
    public final u49 K;
    public qvc L;
    public final int a;
    public final h59 b;
    public final v49 c;
    public byte d = 0;
    public boolean e;
    public rxb f;
    public long h;
    public int n;
    public pxb r;
    public long s;
    public qvc w;
    public int x;
    public boolean y;

    /* JADX WARN: Type inference failed for: r0v1, types: [u49] */
    /* JADX WARN: Type inference failed for: r1v0, types: [u49] */
    public x49(int i, h59 h59Var, v49 v49Var) {
        final byte b = 0;
        this.J = new Runnable(this) { // from class: u49
            public final /* synthetic */ x49 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                x49 x49Var = this.b;
                switch (b2) {
                    case 0:
                        x49Var.p();
                        break;
                    default:
                        x49Var.o();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: u49
            public final /* synthetic */ x49 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                x49 x49Var = this.b;
                switch (b22) {
                    case 0:
                        x49Var.p();
                        break;
                    default:
                        x49Var.o();
                        break;
                }
            }
        };
        this.a = i;
        this.b = h59Var;
        this.c = v49Var;
    }

    public static LongSparseArray h(int i) {
        LongSparseArray[] longSparseArrayArr = M;
        if (longSparseArrayArr[i] == null) {
            longSparseArrayArr[i] = new LongSparseArray();
        }
        return longSparseArrayArr[i];
    }

    public static byte[] q(TLObject tLObject) {
        try {
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            return byteArray;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public final void a(qvc qvcVar) {
        this.L = qvcVar;
        boolean z = qvcVar instanceof yvc;
        h59 h59Var = this.b;
        if (z) {
            fwc fwcVar = ((yvc) qvcVar).stargift;
            if (fwcVar instanceof nxc) {
                nxc nxcVar = (nxc) fwcVar;
                ArrayList arrayList = h59Var.z1;
                int i = 0;
                while (true) {
                    if (i >= arrayList.size()) {
                        i = -1;
                        break;
                    } else if (((nxc) arrayList.get(i)).id == nxcVar.id) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    arrayList.add(0, nxcVar);
                    i = 0;
                }
                e59 e59Var = h59Var.J;
                if (e59Var.a == 2 && e59Var.q == i) {
                    return;
                }
                h59Var.j2 = true;
                h59Var.M.clear();
                Runnable runnable = h59Var.i2;
                if (runnable != null) {
                    runnable.run();
                }
                h59Var.U7 = i;
                h59Var.W7 = h59Var.k2 ? 1.0f : 0.0f;
                h59Var.X7 = 1.0f;
                h59Var.I0(h59Var.getWidth() / 2.0f, (h59Var.l() / 2.0f) + h59Var.m(), i);
                h59Var.j2 = false;
                return;
            }
        }
        if (!(qvcVar instanceof xvc)) {
            h59Var.d(h59.O9);
            return;
        }
        xvc xvcVar = (xvc) qvcVar;
        int i2 = xvcVar.flags;
        h59Var.e(xvcVar.backdrop_id, (i2 & 2) != 0 ? xvcVar.emojis : null, (i2 & 1) != 0);
    }

    public final void b() {
        this.w = null;
        pm.r(this.K);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        w49 w49Var = (w49) h.get(j);
        if (w49Var == null || w49Var.b != 0) {
            return;
        }
        h(i).remove(j);
    }

    public final sxb c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        sxb sxbVar = new sxb();
        sxbVar.token = string;
        sxbVar.url = f().getString("qrNoPaidUrl", null);
        return sxbVar;
    }

    public final String d(rxb rxbVar) {
        v49 v49Var = this.c;
        String str = v49Var.a;
        if (!TextUtils.isEmpty(rxbVar.url) || str == null || v49Var.d) {
            if (TextUtils.isEmpty(rxbVar.url)) {
                return null;
            }
            return rxbVar.url;
        }
        return str + "?free=" + rxbVar.token;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lqb lqbVar;
        long j = this.c.f;
        if (i == ws7.m0) {
            r();
            return;
        }
        if (i == ws7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((t8d) objArr[1]).share_theme);
            }
        } else if (i == ws7.V && (lqbVar = (lqb) objArr[0]) != null && (-lqbVar.id) == j) {
            i(lqbVar.share_theme);
        }
    }

    public final h4c e() {
        v49 v49Var = this.c;
        if (v49Var.e) {
            return new q4c();
        }
        h4c n1 = gg7.w1(this.a).n1(v49Var.f);
        if (n1 instanceof p4c) {
            return null;
        }
        return n1;
    }

    public final SharedPreferences f() {
        return gg7.w1(this.a).d4;
    }

    public final void g() {
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            s8d b2 = w1.b2(Long.valueOf(j));
            if (b2 != null) {
                ws7.f(i).b(this, ws7.G0);
                w1.r3(0, b2, true);
                return;
            }
            return;
        }
        iqb O0 = w1.O0(Long.valueOf(-j));
        if (O0 == null) {
            return;
        }
        ws7.f(i).b(this, ws7.V);
        wi7.c0(i).J0(O0.id, gd2.T(O0), null, true, false, 0);
    }

    public final void i(qvc qvcVar) {
        long j = this.c.f;
        if (this.I) {
            return;
        }
        if (qvcVar == null) {
            qvcVar = new wvc();
        }
        int i = this.a;
        w49 w49Var = (w49) h(i).get(j);
        if (w49Var != null) {
            qvc qvcVar2 = w49Var.a;
            byte[] q = q(qvcVar);
            byte[] q2 = q(qvcVar2);
            if (q != null && Arrays.equals(q, q2)) {
                h(i).remove(j);
            } else {
                if (w49Var.b == 0 || SystemClock.elapsedRealtime() - w49Var.b < 10000) {
                    k(w49Var.a);
                    return;
                }
                h(i).remove(j);
            }
        }
        if (this.y) {
            return;
        }
        qvc qvcVar3 = this.L;
        if (qvcVar3 == null) {
            h59 h59Var = this.b;
            h59Var.setInstantTheme(true);
            a(qvcVar);
            h59Var.setInstantTheme(false);
            return;
        }
        byte[] q3 = q(qvcVar);
        byte[] q4 = q(qvcVar3);
        if (q3 == null || !Arrays.equals(q3, q4)) {
            a(qvcVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r0v12, types: [org.telegram.tgnet.TLObject, vvc] */
    /* JADX WARN: Type inference failed for: r4v2, types: [xvc] */
    /* JADX WARN: Type inference failed for: r6v7, types: [a6c, org.telegram.tgnet.TLObject] */
    public final void j() {
        yvc yvcVar;
        this.y = true;
        boolean z = false;
        this.H = false;
        v49 v49Var = this.c;
        if (v49Var.g) {
            h59 h59Var = this.b;
            nxc themeGift = h59Var.getThemeGift();
            ArrayList<qqc> pickedEmoji = h59Var.getPickedEmoji();
            yvc yvcVar2 = null;
            r6 = null;
            r6 = null;
            z5c z5cVar = null;
            yvcVar2 = null;
            if (themeGift != null) {
                if (!v49Var.e) {
                    long themeGiftSavedId = h59Var.getThemeGiftSavedId();
                    h4c e = e();
                    if (themeGiftSavedId != 0 && e != null) {
                        z5c z5cVar2 = new z5c();
                        z5cVar2.peer = e;
                        z5cVar2.saved_id = themeGiftSavedId;
                        z5cVar = z5cVar2;
                    }
                } else if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? a6cVar = new a6c();
                    a6cVar.slug = themeGift.slug;
                    z5cVar = a6cVar;
                }
                if (z5cVar == null) {
                    b();
                    return;
                }
                ?? vvcVar = new vvc();
                vvcVar.stargift = z5cVar;
                yvcVar2 = new yvc();
                yvcVar2.stargift = themeGift;
                yvcVar = vvcVar;
            } else {
                int themeBackdropIndex = h59Var.getThemeBackdropIndex();
                if (themeBackdropIndex >= 0 && themeBackdropIndex != h59.O9) {
                    z = true;
                }
                if (z) {
                    if (k41.h == null) {
                        b();
                        this.H = true;
                        return;
                    }
                } else if (pickedEmoji.isEmpty()) {
                    yvcVar = new wvc();
                }
                ?? xvcVar = new xvc();
                if (z) {
                    xvcVar.flags |= 1;
                    xvcVar.backdrop_id = k41.h[themeBackdropIndex];
                }
                if (!pickedEmoji.isEmpty()) {
                    xvcVar.flags |= 2;
                    xvcVar.emojis = pickedEmoji;
                }
                yvcVar = xvcVar;
            }
            if (yvcVar2 == null) {
                yvcVar2 = yvcVar;
            }
            this.L = yvcVar2;
            w49 w49Var = new w49();
            w49Var.a = yvcVar2;
            h(this.a).put(v49Var.f, w49Var);
            k(this.L);
            this.w = yvcVar;
            u49 u49Var = this.K;
            pm.r(u49Var);
            pm.i3(u49Var, 700L);
        }
    }

    public final void k(qvc qvcVar) {
        int i = this.a;
        gg7 w1 = gg7.w1(i);
        long j = this.c.f;
        if (j > 0) {
            t8d c2 = w1.c2(j);
            if (c2 != null) {
                c2.share_theme = qvcVar;
                wi7.c0(i).r2(c2, false);
                return;
            }
            return;
        }
        lqb P0 = w1.P0(-j);
        if (P0 != null) {
            P0.share_theme = qvcVar;
            wi7.c0(i).U1(P0, false);
        }
    }

    public final void l() {
        this.I = true;
        int i = this.a;
        ws7.f(i).n(this, ws7.m0);
        ws7.f(i).n(this, ws7.G0);
        ws7.f(i).n(this, ws7.V);
        pm.r(this.J);
        pm.r(this.K);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        gg7 w1 = gg7.w1(this.a);
        i87 i87Var = new i87(this, (byte) 23);
        if (w1.U4) {
            return;
        }
        if (w1.V4 != null && r8.expires > System.currentTimeMillis() / 1000) {
            i87Var.a(w1.V4);
            return;
        }
        w1.U4 = true;
        w1.getConnectionsManager().sendRequest(new ewd((byte) 21), new ec7((Object) w1, (Object) i87Var, System.currentTimeMillis(), (byte) 9));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        b5e b5eVar = new b5e();
        b5eVar.revoke = z;
        b5eVar.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(b5eVar, new mc((byte) 0), new ze2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            kfe kfeVar = new kfe();
            h4c e = e();
            kfeVar.peer = e;
            kfeVar.theme = this.w;
            this.w = null;
            if (e == null) {
                return;
            }
            int i = this.x;
            int i2 = this.a;
            if (i != 0) {
                ConnectionsManager.getInstance(i2).cancelRequest(this.x, true);
            }
            LongSparseArray h = h(i2);
            v49 v49Var = this.c;
            w49 w49Var = (w49) h.get(v49Var.f);
            long j = v49Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(kfeVar, new mc((byte) 0), new ii(this, r7, w49Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        rxb rxbVar;
        u49 u49Var = this.J;
        pm.r(u49Var);
        if (this.I) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((rxbVar = this.f) != null && rxbVar.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        pm.i3(u49Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        qyb qybVar = uv2.r(i).b0;
        if (qybVar == null) {
            uv2.r(i).B();
            j = 0;
        } else {
            j = qybVar.noncontact_peers_paid_stars;
        }
        h59 h59Var = this.b;
        h59Var.setFeeStars(j);
        if (j <= 0 || this.e) {
            return;
        }
        this.e = true;
        if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
            this.d = (byte) 2;
            h59Var.z0 = true;
            h59Var.A0 = false;
            h59Var.F0 = 1.0f;
            h59Var.H0 = 1.0f;
            h59Var.G0 = 1.0f;
            h59Var.J0 = true;
            h59Var.K0 = 1.0f;
            h59Var.J2 = null;
            h59Var.K2 = -1;
            h59Var.t1(false);
            h59Var.invalidate();
            sxb c = c();
            this.f = c;
            if (c != null) {
                h59Var.setFreeLink(d(c));
            }
            n(false, false);
        }
    }
}
