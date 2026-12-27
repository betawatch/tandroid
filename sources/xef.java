// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xef implements hd1, tk6, j03, vt8, i68, yba, m42, cvb, hf1, of2, bl, z04, yh5, vk9, SuccessContinuation, nia, kn6 {
    public static xef c;
    public static final y35 d;
    public static final xoh e;
    public final /* synthetic */ byte a;
    public final Object b;

    static {
        byte b = 1;
        d = new y35(b);
        e = new xoh(b);
    }

    public xef(byte b) {
        hqh hqhVar;
        tg7 tg7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    hqhVar = (hqh) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    hqhVar = e;
                }
                eqh eqhVar = new eqh(xoh.b, hqhVar);
                Charset charset = iph.a;
                this.b = eqhVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 22:
                this.b = new HashMap();
                break;
            case 27:
                this.b = new uib(lbe.b);
                break;
            default:
                cd9 cd9Var = cd9.c;
                try {
                    tg7Var = (tg7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    tg7Var = d;
                }
                tg7[] tg7VarArr = {y35.b, tg7Var};
                ix6 ix6Var = new ix6();
                ix6Var.a = tg7VarArr;
                Charset charset2 = b46.a;
                this.b = ix6Var;
                break;
        }
    }

    public static xef W0(int i) {
        Point point = an.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new xef(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new xef(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new xef(i2, i3, new int[0]) : new xef(i3, i2, new int[0]);
    }

    public static synchronized xef d1(Context context) {
        xef p1;
        synchronized (xef.class) {
            p1 = p1(context.getApplicationContext());
        }
        return p1;
    }

    public static synchronized xef p1(Context context) {
        xef xefVar;
        synchronized (xef.class) {
            xefVar = c;
            if (xefVar == null) {
                xefVar = new xef(context);
                c = xefVar;
            }
        }
        return xefVar;
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        return false;
    }

    @Override // hd1
    public final boolean C(String str, ad1 ad1Var) {
        return false;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                ((xy1) obj).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
                break;
            default:
                hb2 hb2Var = (hb2) obj;
                hb2Var.W(z, i, i2, 0L, false);
                hj7 hj7Var = hb2Var.o0;
                if (hj7Var != null) {
                    hj7Var.g();
                    hb2Var.o0 = null;
                    break;
                }
                break;
        }
    }

    @Override // vk9
    public final boolean E0() {
        return false;
    }

    @Override // tk6
    public final void F0(int i, int i2) {
        ((un9) this.b).q(i, i2);
    }

    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        long j3;
        yd8 yd8Var = (yd8) nn6Var;
        eb3 eb3Var = (eb3) this.b;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        eb3Var.n.getClass();
        eb3Var.r.q(in6Var, yd8Var.c);
        va3 va3Var = (va3) yd8Var.f;
        va3 va3Var2 = eb3Var.J;
        int size = va3Var2 == null ? 0 : va3Var2.l.size();
        long j4 = va3Var.b(0).b;
        int i = 0;
        while (i < size && eb3Var.J.b(i).b < j4) {
            i++;
        }
        if (va3Var.d) {
            if (size - i > va3Var.l.size()) {
                flf.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = eb3Var.P;
                j3 = -9223372036854775807L;
                if (j5 == -9223372036854775807L || va3Var.h * 1000 > j5) {
                    eb3Var.O = 0;
                } else {
                    flf.g("DashMediaSource", "Loaded stale dynamic manifest: " + va3Var.h + ", " + eb3Var.P);
                }
            }
            int i2 = eb3Var.O;
            eb3Var.O = i2 + 1;
            if (i2 < eb3Var.n.f(yd8Var.c)) {
                eb3Var.I.postDelayed(eb3Var.w, Math.min((eb3Var.O - 1) * 1000, 5000));
                return;
            } else {
                eb3Var.H = new ep2();
                return;
            }
        }
        j3 = -9223372036854775807L;
        eb3Var.J = va3Var;
        eb3Var.K &= va3Var.d;
        eb3Var.L = j - j2;
        eb3Var.M = j;
        eb3Var.Q += i;
        Uri uri = yd8Var.b.a;
        synchronized (eb3Var.u) {
            uv4 listIterator = eb3Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                }
                if (uri.equals(((wo6) listIterator.next()).a)) {
                    if (va3Var.m.isEmpty()) {
                        eb3Var.B = r06.u(new wo6(f4g.a(yd8Var.d.c)));
                    } else {
                        eb3Var.B = va3Var.m;
                    }
                }
            }
        }
        va3 va3Var3 = eb3Var.J;
        if (!va3Var3.d || eb3Var.N != j3) {
            eb3Var.z(true);
            return;
        }
        q53 q53Var = va3Var3.i;
        if (q53Var == null) {
            eb3Var.w();
            return;
        }
        String str = q53Var.b;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            try {
                eb3Var.N = ufe.a0(q53Var.c) - eb3Var.M;
                eb3Var.z(true);
                return;
            } catch (wd8 e2) {
                eb3Var.y(e2);
                return;
            }
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            eb3Var.A(q53Var, new db3());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            eb3Var.A(q53Var, new vt7());
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            eb3Var.w();
        } else {
            eb3Var.y(new IOException("Unsupported UTC timing scheme"));
        }
    }

    public final int G0(boolean z) {
        s42 s42Var = (s42) this.b;
        int i = s42Var.o() ? s42Var.F3 : s42Var.E3;
        if (i <= 0) {
            i = wp7.f1().getInt(s42Var.o() ? "kbd_height_land3" : "kbd_height", an.M(200.0f));
        }
        int i2 = i + s42Var.W.e;
        if (z) {
            i2 += an.M(200.0f);
        }
        int i3 = s42Var.k0;
        if (i3 <= 0) {
            return i2;
        }
        a14 j0 = s42Var.j0();
        return Math.max(an.M(100.0f), Math.min(i2, ((i3 - s42Var.W.c) - s42Var.N0()) - (j0 != null ? j0.getMeasuredHeight() : 0)));
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // of2
    public final boolean J() {
        return false;
    }

    @Override // m42
    public final boolean J0() {
        return false;
    }

    @Override // of2
    public final yt8 J1() {
        return null;
    }

    @Override // of2
    public final boolean L() {
        return false;
    }

    @Override // of2
    public final boolean L1(long j) {
        return false;
    }

    @Override // kn6
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        wo6 wo6Var;
        yd8 yd8Var = (yd8) nn6Var;
        eb3 eb3Var = (eb3) this.b;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        re reVar = new re((Object) iOException, i, (byte) 6);
        synchronized (eb3Var.u) {
            size = eb3Var.B.size();
            uv4 listIterator = eb3Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) eb3Var.A.get(((wo6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        fn6 fn6Var = new fn6(false, size, i2, 1, 0);
        eb3Var.n.getClass();
        gn6 d2 = jgg.d(fn6Var, reVar);
        if (d2 != null && d2.a == 1) {
            Uri uri = yd8Var.b.a;
            synchronized (eb3Var.u) {
                uv4 listIterator2 = eb3Var.B.listIterator(0);
                while (true) {
                    if (!listIterator2.hasNext()) {
                        wo6Var = null;
                        break;
                    }
                    wo6Var = (wo6) listIterator2.next();
                    if (uri.equals(wo6Var.a)) {
                        break;
                    }
                }
                if (wo6Var != null) {
                    eb3Var.A.put(wo6Var.b, Long.valueOf(d2.b + j));
                }
            }
            if (wo6Var != null) {
                eb3Var.I.postDelayed(eb3Var.w, 0L);
                eb3Var.r.t(in6Var, yd8Var.c, iOException, true);
                eb3Var.n.getClass();
                return fa7.y;
            }
        }
        eb3Var.n.getClass();
        long g = jgg.g(reVar);
        ln6 ln6Var = g == -9223372036854775807L ? fa7.H : new ln6(0, g);
        boolean a = ln6Var.a();
        eb3Var.r.t(in6Var, yd8Var.c, iOException, !a);
        if (!a) {
            eb3Var.n.getClass();
        }
        return ln6Var;
    }

    @Override // of2
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        return false;
    }

    @Override // of2
    public final int O() {
        return 0;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        return 0;
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return true;
    }

    @Override // of2
    public final ay1 T() {
        return null;
    }

    @Override // i68
    public final void U0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        tl0 tl0Var = (tl0) this.b;
        if (charSequence != null) {
            if (tl0Var.S()) {
                tl0Var.X(charSequence);
            }
            em0 em0Var = tl0Var.p0;
            xw7 xw7Var = em0Var.q;
            if (xw7Var == null) {
                xw7Var = new xw7();
                em0Var.q = xw7Var;
            }
            em0.f(xw7Var, null);
        }
    }

    @Override // of2
    public final boolean W1(vf2 vf2Var, TLRPC.User user) {
        return false;
    }

    @Override // hd1
    public final String X() {
        return null;
    }

    public final void X0() {
        ((d01) this.b).q0 = false;
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        return false;
    }

    @Override // of2
    public final boolean Z() {
        return false;
    }

    public final void Z0(do1 do1Var) {
        ((d01) this.b).J0 = do1Var;
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        return null;
    }

    @Override // of2
    public final boolean b() {
        return false;
    }

    @Override // cvb
    public final void b0(long j, int i, pl8 pl8Var) {
        hb1 hb1Var = (hb1) this.b;
        if (hb1Var.b == null) {
            pl8Var.run();
        }
        hb1Var.b.post(pl8Var);
    }

    public final void b1() {
        ((d01) this.b).show();
    }

    @Override // yh5
    public final int c(View view) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return chatAttachAlertPhotoLayout.b1(view);
    }

    @Override // of2
    public final boolean c0() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r6.a > r2.a) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(sib sibVar) {
        Object obj;
        Object obj2;
        sibVar.getClass();
        uib uibVar = (uib) this.b;
        do {
            Object objectVolatile = cz.a.getObjectVolatile(uibVar, uib.e);
            obj = imf.a;
            obj2 = objectVolatile;
            if (objectVolatile == obj) {
                obj2 = null;
            }
            sib sibVar2 = (sib) obj2;
            if (!(sibVar2 instanceof ol9 ? true : g46.a(sibVar2, lbe.b))) {
                if (!(sibVar2 instanceof gb3)) {
                    if (!(sibVar2 instanceof gq4)) {
                        throw new ju2();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (sibVar2 != null) {
                    obj = sibVar2;
                }
            }
            sibVar2 = sibVar;
            if (obj2 == null) {
            }
            if (sibVar2 != null) {
            }
        } while (!uibVar.d(obj2, obj));
    }

    @Override // yba, one
    public final void d(int i, boolean z) {
        fr0 fr0Var = ((zq0) this.b).d;
        fr0Var.h0 = i;
        fr0Var.R0(true);
    }

    @Override // yh5
    public final void e(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override // tk6
    public final void g0(int i, int i2) {
        ((un9) this.b).p(i, i2);
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, i8c i8cVar, boolean z) {
        return false;
    }

    public final sib h() {
        Object objectVolatile = cz.a.getObjectVolatile((uib) this.b, uib.e);
        if (objectVolatile == imf.a) {
            objectVolatile = null;
        }
        return (sib) objectVolatile;
    }

    @Override // of2
    public final boolean h1() {
        return false;
    }

    @Override // of2
    public final boolean i() {
        return true;
    }

    @Override // yh5
    public final void i0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override // of2
    public final /* synthetic */ boolean i1(hh7 hh7Var) {
        return wr1.a(hh7Var);
    }

    @Override // of2
    public final boolean i2(int i) {
        return false;
    }

    @Override // of2
    public final void j() {
        a.t();
        boolean z = z31.a;
        a.q();
        f31.u(((qi1) this.b).n.getParentActivity(), z31.g);
    }

    @Override // of2
    public final boolean j0(vf2 vf2Var, boolean z) {
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        return false;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        return false;
    }

    @Override // vt8
    public final void k(hh7 hh7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override // yh5
    public final int l() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override // of2
    public final iod l2() {
        return null;
    }

    @Override // cvb
    public final boolean m(long j, int i, int i2, int i3, dvb dvbVar) {
        hb1 hb1Var = (hb1) this.b;
        if (hb1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= hb1Var.b.getChildCount()) {
                    break;
                }
                View childAt = hb1Var.b.getChildAt(i4);
                if (childAt instanceof eb1) {
                    eb1 eb1Var = (eb1) childAt;
                    if (eb1Var.n != null) {
                        for (int i5 = 0; i5 < eb1Var.n.size(); i5++) {
                            ArrayList arrayList = ((fb1) eb1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = eb1Var.n.keyAt(i5);
                                hb1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) eb1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    dvbVar.c = imageReceiver;
                                    tg0 tg0Var = hb1Var.m0;
                                    if (tg0Var == null) {
                                        tg0Var = new tg0(this, (byte) 27);
                                        hb1Var.m0 = tg0Var;
                                    }
                                    dvbVar.e = tg0Var;
                                    dvbVar.a = eb1Var;
                                    dvbVar.g = hb1Var.fragmentView;
                                    dvbVar.h = an.M(36.0f);
                                    dvbVar.i = hb1Var.fragmentView.getBottom();
                                    dvbVar.b = null;
                                    return true;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    public final synchronized void m1() {
        knb knbVar = (knb) this.b;
        ReentrantLock reentrantLock = knbVar.a;
        reentrantLock.lock();
        try {
            knbVar.b.edit().clear().apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // tk6
    public final void n1(int i, int i2) {
        ((un9) this.b).n(i, i2, null);
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        zh2 zh2Var = (zh2) this.b;
        zh2Var.a.Hb(null, zh2Var.e, zh2Var.b, view, 0.0f, 0.0f, kl9Var, false, z, z2, false);
        an.h3(new wc2(this, (byte) 4));
    }

    @Override // yba
    public final boolean o1(int i, View view) {
        return false;
    }

    @Override // kn6
    public final void p(nn6 nn6Var, long j, long j2, boolean z) {
        ((eb3) this.b).x((yd8) nn6Var, j, j2);
    }

    @Override // of2
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // m42
    public final void s(o1 o1Var) {
        int i;
        i = ((e) ((z61) this.b)).currentAccount;
        q28.f(i).d(o1Var);
    }

    @Override // hd1
    public final void t(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        i04 i04Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) i04Var.b;
        x8 x8Var2 = (x8) i04Var.c;
        String str2 = LaunchActivity.I1;
        df dfVar = new df(3, null, launchActivity);
        dfVar.m0 = false;
        dfVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        xuc xucVar = new xuc();
        xucVar.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(xucVar, new k34(dfVar, x8Var2, (byte) 14));
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        return false;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        xsa xsaVar = (xsa) obj;
        rl2 rl2Var = (rl2) this.b;
        if (xsaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        m33 m33Var = (m33) rl2Var.c;
        h33 h33Var = m33.r;
        m33Var.h();
        m33Var.m.h((x43) m33Var.e.b, null);
        m33Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override // of2
    public final String u(long j) {
        return null;
    }

    @Override // of2
    public final int u0() {
        return 0;
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        f31.u(vf2Var.getContext(), str);
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // kn6
    public final void v0(nn6 nn6Var, long j, long j2, int i) {
        yd8 yd8Var = (yd8) nn6Var;
        eb3 eb3Var = (eb3) this.b;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        if (i != 0) {
            kkb kkbVar = yd8Var.d;
            hn6Var.d = kkbVar.c;
            hn6Var.e = kkbVar.d;
            hn6Var.f = j2;
            hn6Var.g = kkbVar.b;
        }
        eb3Var.r.v(new in6(hn6Var), yd8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override // of2
    public final boolean w1() {
        return false;
    }

    @Override // yh5
    public final int x() {
        return an.M(16.0f);
    }

    @Override // of2
    public final boolean x0(long j) {
        return false;
    }

    @Override // tk6
    public final void y(int i, int i2) {
        ((un9) this.b).j(i, i2);
    }

    @Override // vt8
    public final TextureView z() {
        return null;
    }

    @Override // m42
    public final void N() {
    }

    @Override // of2
    public final void R0() {
    }

    @Override // of2
    public final void d2() {
    }

    @Override // yba
    public final void f() {
    }

    @Override // of2
    public final void k2() {
    }

    @Override // m42
    public final void l0() {
    }

    @Override // hd1
    public final void onDismiss() {
    }

    @Override // of2
    public final void p0() {
    }

    @Override // of2
    public final void r() {
    }

    @Override // vk9
    public final void w0() {
    }

    @Override // of2
    public final void z1() {
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
    }

    @Override // hd1
    public final void B0(jv7 jv7Var) {
    }

    @Override // of2
    public final void C0(vf2 vf2Var) {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
    }

    @Override // of2
    public final void G1(vf2 vf2Var) {
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
    }

    @Override // vt8
    public final void M(hh7 hh7Var) {
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
    }

    @Override // of2
    public final void Y(int i) {
    }

    @Override // of2
    public final void Y0(vf2 vf2Var) {
    }

    @Override // yba, one
    public final void a(float f) {
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
    }

    @Override // of2
    public final void e0(String str) {
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
    }

    @Override // cvb
    public final void g(boolean z) {
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void K1(String str, String str2) {
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void c2(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f, float f2) {
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f, float f2) {
    }

    public xef(Context context) {
        String e2;
        this.a = (byte) 0;
        knb a = knb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(knb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public xef(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        x36[] x36VarArr = new x36[(iArr.length / 2) + 1];
        this.b = x36VarArr;
        x36 x36Var = new x36(i, i2);
        int i3 = 0;
        x36VarArr[0] = x36Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((x36[]) this.b)[i4] = new x36(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public /* synthetic */ xef(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xef(Context context, bqd bqdVar) {
        this.a = (byte) 12;
        d01 d01Var = new d01(1, bqdVar, context, false);
        this.b = d01Var;
        d01Var.D();
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override // of2
    public final void o0(vf2 vf2Var, float f, float f2, boolean z) {
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // of2
    public final void H(vf2 vf2Var, int i, float f, float f2, boolean z) {
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
