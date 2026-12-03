// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x70 implements qs6, nv4, s07 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x70(Context context, lo8 lo8Var, final w70 w70Var, boolean z, int i, rtb rtbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, rtbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = w70Var;
        if (lo8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, of6.M0(2131753741, null), false, rtbVar).setOnClickListener(new u70(lo8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, of6.M0(2131753866, null), false, rtbVar).setOnClickListener(new View.OnClickListener(this) { // from class: v70
            public final /* synthetic */ x70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                w70 w70Var2 = w70Var;
                x70 x70Var = this.b;
                switch (b3) {
                    case 0:
                        x70Var.m();
                        w70Var2.N(86400, 70);
                        break;
                    case 1:
                        x70Var.m();
                        w70Var2.N(604800, 70);
                        break;
                    case 2:
                        x70Var.m();
                        w70Var2.N(2678400, 70);
                        break;
                    default:
                        x70Var.m();
                        w70Var2.N(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, of6.M0(2131753863, null), false, rtbVar).setOnClickListener(new View.OnClickListener(this) { // from class: v70
            public final /* synthetic */ x70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                w70 w70Var2 = w70Var;
                x70 x70Var = this.b;
                switch (b3) {
                    case 0:
                        x70Var.m();
                        w70Var2.N(86400, 70);
                        break;
                    case 1:
                        x70Var.m();
                        w70Var2.N(604800, 70);
                        break;
                    case 2:
                        x70Var.m();
                        w70Var2.N(2678400, 70);
                        break;
                    default:
                        x70Var.m();
                        w70Var2.N(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, of6.M0(2131753865, null), false, rtbVar).setOnClickListener(new View.OnClickListener(this) { // from class: v70
            public final /* synthetic */ x70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                w70 w70Var2 = w70Var;
                x70 x70Var = this.b;
                switch (b32) {
                    case 0:
                        x70Var.m();
                        w70Var2.N(86400, 70);
                        break;
                    case 1:
                        x70Var.m();
                        w70Var2.N(604800, 70);
                        break;
                    case 2:
                        x70Var.m();
                        w70Var2.N(2678400, 70);
                        break;
                    default:
                        x70Var.m();
                        w70Var2.N(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? of6.M0(2131753848, null) : of6.M0(2131753849, null), false, rtbVar).setOnClickListener(new jg(this, context, i, rtbVar, w70Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, of6.M0(2131753847, null), false, rtbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: v70
            public final /* synthetic */ x70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                w70 w70Var2 = w70Var;
                x70 x70Var = this.b;
                switch (b32) {
                    case 0:
                        x70Var.m();
                        w70Var2.N(86400, 70);
                        break;
                    case 1:
                        x70Var.m();
                        w70Var2.N(604800, 70);
                        break;
                    case 2:
                        x70Var.m();
                        w70Var2.N(2678400, 70);
                        break;
                    default:
                        x70Var.m();
                        w70Var2.N(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (rtbVar != null) {
                int i3 = wtb.q7;
                v00 v00Var = new v00(b5);
                v00 v00Var2 = new v00((byte) 9);
                int P = uub.P(i3, -1, 0, 0.0f, null);
                v00Var2.a(P, c);
                oub w = uub.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = v00Var;
                w.o = v00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, rtbVar);
                    uub.h(wtb.H8, rtbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
                    ma6 ma6Var = new ma6(context, null);
                    this.e = ma6Var;
                    ma6Var.setTag(R.id.fit_width_tag, 1);
                    ma6Var.setPadding(ol.M(13.0f), 0, ol.M(13.0f), ol.M(8.0f));
                    ma6Var.setTextSize(1, 13.0f);
                    uub.X(ma6Var, wtb.E8, null);
                    ma6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    uub.G(ma6Var, wtb.J6, null);
                    ma6Var.setText(of6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(ma6Var, sye.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = wtb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // s07
    public final void a(int i, tea teaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = teaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        m17 m17Var = ((m27) this.e).p;
        String str = teaVar.b;
        m17Var.getClass();
        if (TextUtils.isEmpty(str)) {
            nf6.i("event cannot be null or empty");
        } else {
            ((c17) m17Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // s07
    public final void f(int i, el8 el8Var) {
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        tl8 tl8Var = u17Var.t;
        byte b = tl8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (m27Var.v != b) {
            m27Var.v = b;
            ((c17) m27Var.p.b).a.setFlags(b | 3);
        }
        m27Var.q0(tl8Var);
    }

    @Override // s07
    public final void i(int i, pfa pfaVar, boolean z, boolean z2, int i2) {
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        m27Var.q0(u17Var.t);
    }

    public final boolean j() {
        return ((okc) this.b).V;
    }

    @Override // nv4
    public final void k(Throwable th) {
        if (this != ((m27) ((x70) this.e).e).u) {
            return;
        }
        amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        okc okcVar = (okc) this.b;
        if (okcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (okcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            ps6 ps6Var = (ps6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            okc okcVar2 = ps6Var.b;
            boolean z = okcVar2.W;
            if (z) {
                okcVar2.W = false;
            }
            ol.d3(new mr6(mediaController, false, false, ps6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((w70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        tl8 tl8Var = u17Var.t;
        tl8Var.H().getClass();
        ((c17) m27Var.p.b).a.setPlaybackToLocal((tl8Var.m0(21) ? tl8Var.F() : n00.i).b());
    }

    public final void o(bx6 bx6Var) {
        v();
        m27 m27Var = (m27) this.e;
        m17 m17Var = m27Var.p;
        if (bx6Var == null) {
            ((c17) m17Var.b).a.setRatingType(0);
        } else {
            ((c17) m17Var.b).a.setRatingType(j66.e(bx6Var.d.i));
        }
        u17 u17Var = m27Var.j;
        u17Var.t();
        m27Var.q0(u17Var.t);
    }

    @Override // nv4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        m27 m27Var = (m27) ((x70) this.e).e;
        if (this != m27Var.u) {
            return;
        }
        m27Var.p.S(j66.b((jx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        u17 u17Var = m27Var.j;
        gic.X(u17Var.o, new o17(u17Var, (byte) 0));
    }

    public final void p(int i, tl8 tl8Var) {
        m27 m27Var = (m27) this.e;
        t(tl8Var.T0());
        q(tl8Var.m0(18) ? tl8Var.g0() : jx6.M);
        tl8Var.U0();
        v();
        s(tl8Var.F0());
        r(tl8Var.x0());
        tl8Var.H();
        n();
        byte b = tl8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (m27Var.v != b) {
            m27Var.v = b;
            ((c17) m27Var.p.b).a.setFlags(b | 3);
        }
        o(tl8Var.S0());
    }

    public final void q(jx6 jx6Var) {
        m27 m27Var = (m27) this.e;
        m17 m17Var = m27Var.p;
        CharSequence queueTitle = ((us6) ((bo4) m17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = jx6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!m27Var.l0()) {
            charSequence = null;
        }
        ((c17) m17Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        m17 m17Var = ((m27) this.e).p;
        int i2 = j66.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                amd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        c17 c17Var = (c17) m17Var.b;
        if (c17Var.j != b) {
            c17Var.j = b;
            synchronized (c17Var.d) {
                int beginBroadcast = c17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = c17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((do5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            amd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void s(boolean z) {
        m17 m17Var = ((m27) this.e).p;
        int i = j66.a;
        c17 c17Var = (c17) m17Var.b;
        if (c17Var.k != z) {
            c17Var.k = z ? 1 : 0;
            synchronized (c17Var.d) {
                int beginBroadcast = c17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = c17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((do5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            amd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(wxb wxbVar) {
        w(wxbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            ol.d3(new ge((Object) this, i, (byte) 7));
            return;
        }
        a8 a8Var = (a8) this.c;
        if (i == 0) {
            a8Var.setVisibility(8);
        } else {
            a8Var.setVisibility(0);
        }
    }

    public final void v() {
        long j;
        Uri uri;
        jx6 jx6Var;
        Uri uri2;
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        u17Var.t();
        tl8 tl8Var = u17Var.t;
        bx6 S0 = tl8Var.S0();
        jx6 U0 = tl8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!tl8Var.m0(16) || !tl8Var.P0()) && tl8Var.m0(16)) {
            j2 = tl8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((jx6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        ub6 F = u17Var.m.F(U0);
        if (F != null) {
            m27Var.u = null;
            if (!F.isDone()) {
                j = j2;
                uri = uri3;
                jx6Var = U0;
                x70 x70Var = new x70(this, jx6Var, str, uri, j);
                str = str;
                m27Var.u = x70Var;
                Handler handler = u17Var.l;
                Objects.requireNonNull(handler);
                F.b(new ov4((Object) F, (Object) x70Var, (byte) 0), new e50(handler, (byte) 1));
                m27Var.p.S(j66.b(jx6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) due.a(F);
            } catch (CancellationException | ExecutionException e) {
                amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        jx6Var = U0;
        m27Var.p.S(j66.b(jx6Var, str, uri, j, bitmap));
    }

    public final void w(wxb wxbVar) {
        m27 m27Var = (m27) this.e;
        u17 u17Var = m27Var.j;
        if (!m27Var.l0() || wxbVar.p()) {
            m27Var.p.W(null);
            return;
        }
        int i = j66.a;
        ArrayList arrayList = new ArrayList();
        vxb vxbVar = new vxb();
        for (int i2 = 0; i2 < wxbVar.o(); i2++) {
            arrayList.add(wxbVar.m(i2, vxbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        k27 k27Var = new k27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((bx6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                k27Var.run();
            } else {
                ub6 O = u17Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = u17Var.l;
                Objects.requireNonNull(handler);
                O.b(k27Var, new e50(handler, (byte) 1));
            }
        }
    }

    @Override // s07
    public final void e() {
    }

    @Override // s07
    public final void b(int i) {
    }

    @Override // s07
    public final void d(int i, q66 q66Var) {
    }

    @Override // s07
    public final void g(int i, sfa sfaVar) {
    }

    @Override // s07
    public final void c(int i, int i2, int i3) {
    }

    @Override // s07
    public final void h(int i, pl8 pl8Var, el8 el8Var, boolean z, boolean z2) {
    }

    public x70(m27 m27Var) {
        this.e = m27Var;
        this.b = jx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public x70(x70 x70Var, jx6 jx6Var, String str, Uri uri, long j) {
        this.e = x70Var;
        this.b = jx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public x70(MediaController mediaController, okc okcVar, File file, ps6 ps6Var) {
        this.e = mediaController;
        this.b = okcVar;
        this.c = file;
        this.d = ps6Var;
        this.a = 0L;
    }
}
