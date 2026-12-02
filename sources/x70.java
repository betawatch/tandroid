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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class x70 implements rs6, ov4, t07 {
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
    public x70(Context context, mo8 mo8Var, final w70 w70Var, boolean z, int i, stb stbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, stbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = w70Var;
        if (mo8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, pf6.M0(2131753741, null), false, stbVar).setOnClickListener(new u70(mo8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, pf6.M0(2131753866, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) { // from class: v70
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
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, pf6.M0(2131753863, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) { // from class: v70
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
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, pf6.M0(2131753865, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) { // from class: v70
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
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? pf6.M0(2131753848, null) : pf6.M0(2131753849, null), false, stbVar).setOnClickListener(new jg(this, context, i, stbVar, w70Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, pf6.M0(2131753847, null), false, stbVar);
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
            if (stbVar != null) {
                int i3 = xtb.q7;
                v00 v00Var = new v00(b5);
                v00 v00Var2 = new v00((byte) 9);
                int P = vub.P(i3, -1, 0, 0.0f, null);
                v00Var2.a(P, c);
                pub w = vub.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = v00Var;
                w.o = v00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, stbVar);
                    vub.h(xtb.H8, stbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, tye.o(-1, 8));
                    na6 na6Var = new na6(context, null);
                    this.e = na6Var;
                    na6Var.setTag(R.id.fit_width_tag, 1);
                    na6Var.setPadding(ol.M(13.0f), 0, ol.M(13.0f), ol.M(8.0f));
                    na6Var.setTextSize(1, 13.0f);
                    vub.X(na6Var, xtb.E8, null);
                    na6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    vub.G(na6Var, xtb.J6, null);
                    na6Var.setText(pf6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(na6Var, tye.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = xtb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // t07
    public final void a(int i, uea ueaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = ueaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        n17 n17Var = ((n27) this.e).p;
        String str = ueaVar.b;
        n17Var.getClass();
        if (TextUtils.isEmpty(str)) {
            of6.i("event cannot be null or empty");
        } else {
            ((d17) n17Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // t07
    public final void f(int i, fl8 fl8Var) {
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        ul8 ul8Var = v17Var.t;
        byte b = ul8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (n27Var.v != b) {
            n27Var.v = b;
            ((d17) n27Var.p.b).a.setFlags(b | 3);
        }
        n27Var.q0(ul8Var);
    }

    @Override // t07
    public final void i(int i, qfa qfaVar, boolean z, boolean z2, int i2) {
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        n27Var.q0(v17Var.t);
    }

    public final boolean j() {
        return ((pkc) this.b).V;
    }

    @Override // ov4
    public final void k(Throwable th) {
        if (this != ((n27) ((x70) this.e).e).u) {
            return;
        }
        bmd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        pkc pkcVar = (pkc) this.b;
        if (pkcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (pkcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            qs6 qs6Var = (qs6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            pkc pkcVar2 = qs6Var.b;
            boolean z = pkcVar2.W;
            if (z) {
                pkcVar2.W = false;
            }
            ol.d3(new nr6(mediaController, false, false, qs6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((w70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        ul8 ul8Var = v17Var.t;
        ul8Var.H().getClass();
        ((d17) n27Var.p.b).a.setPlaybackToLocal((ul8Var.m0(21) ? ul8Var.F() : n00.i).b());
    }

    public final void o(cx6 cx6Var) {
        v();
        n27 n27Var = (n27) this.e;
        n17 n17Var = n27Var.p;
        if (cx6Var == null) {
            ((d17) n17Var.b).a.setRatingType(0);
        } else {
            ((d17) n17Var.b).a.setRatingType(k66.e(cx6Var.d.i));
        }
        v17 v17Var = n27Var.j;
        v17Var.t();
        n27Var.q0(v17Var.t);
    }

    @Override // ov4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        n27 n27Var = (n27) ((x70) this.e).e;
        if (this != n27Var.u) {
            return;
        }
        n27Var.p.S(k66.b((kx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        v17 v17Var = n27Var.j;
        hic.X(v17Var.o, new p17(v17Var, (byte) 0));
    }

    public final void p(int i, ul8 ul8Var) {
        n27 n27Var = (n27) this.e;
        t(ul8Var.T0());
        q(ul8Var.m0(18) ? ul8Var.g0() : kx6.M);
        ul8Var.U0();
        v();
        s(ul8Var.F0());
        r(ul8Var.x0());
        ul8Var.H();
        n();
        byte b = ul8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (n27Var.v != b) {
            n27Var.v = b;
            ((d17) n27Var.p.b).a.setFlags(b | 3);
        }
        o(ul8Var.S0());
    }

    public final void q(kx6 kx6Var) {
        n27 n27Var = (n27) this.e;
        n17 n17Var = n27Var.p;
        CharSequence queueTitle = ((vs6) ((co4) n17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = kx6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!n27Var.l0()) {
            charSequence = null;
        }
        ((d17) n17Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        n17 n17Var = ((n27) this.e).p;
        int i2 = k66.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                bmd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        d17 d17Var = (d17) n17Var.b;
        if (d17Var.j != b) {
            d17Var.j = b;
            synchronized (d17Var.d) {
                int beginBroadcast = d17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = d17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((eo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            bmd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        n17 n17Var = ((n27) this.e).p;
        int i = k66.a;
        d17 d17Var = (d17) n17Var.b;
        if (d17Var.k != z) {
            d17Var.k = z ? 1 : 0;
            synchronized (d17Var.d) {
                int beginBroadcast = d17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = d17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((eo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            bmd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(xxb xxbVar) {
        w(xxbVar);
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
        kx6 kx6Var;
        Uri uri2;
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        v17Var.t();
        ul8 ul8Var = v17Var.t;
        cx6 S0 = ul8Var.S0();
        kx6 U0 = ul8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!ul8Var.m0(16) || !ul8Var.P0()) && ul8Var.m0(16)) {
            j2 = ul8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((kx6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        vb6 F = v17Var.m.F(U0);
        if (F != null) {
            n27Var.u = null;
            if (!F.isDone()) {
                j = j2;
                uri = uri3;
                kx6Var = U0;
                x70 x70Var = new x70(this, kx6Var, str, uri, j);
                str = str;
                n27Var.u = x70Var;
                Handler handler = v17Var.l;
                Objects.requireNonNull(handler);
                F.b(new pv4((Object) F, (Object) x70Var, (byte) 0), new e50(handler, (byte) 1));
                n27Var.p.S(k66.b(kx6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) eue.a(F);
            } catch (CancellationException | ExecutionException e) {
                bmd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        kx6Var = U0;
        n27Var.p.S(k66.b(kx6Var, str, uri, j, bitmap));
    }

    public final void w(xxb xxbVar) {
        n27 n27Var = (n27) this.e;
        v17 v17Var = n27Var.j;
        if (!n27Var.l0() || xxbVar.p()) {
            n27Var.p.W(null);
            return;
        }
        int i = k66.a;
        ArrayList arrayList = new ArrayList();
        wxb wxbVar = new wxb();
        for (int i2 = 0; i2 < xxbVar.o(); i2++) {
            arrayList.add(xxbVar.m(i2, wxbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        l27 l27Var = new l27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((cx6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                l27Var.run();
            } else {
                vb6 O = v17Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = v17Var.l;
                Objects.requireNonNull(handler);
                O.b(l27Var, new e50(handler, (byte) 1));
            }
        }
    }

    @Override // t07
    public final void e() {
    }

    @Override // t07
    public final void b(int i) {
    }

    @Override // t07
    public final void d(int i, r66 r66Var) {
    }

    @Override // t07
    public final void g(int i, tfa tfaVar) {
    }

    @Override // t07
    public final void c(int i, int i2, int i3) {
    }

    @Override // t07
    public final void h(int i, ql8 ql8Var, fl8 fl8Var, boolean z, boolean z2) {
    }

    public x70(n27 n27Var) {
        this.e = n27Var;
        this.b = kx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public x70(x70 x70Var, kx6 kx6Var, String str, Uri uri, long j) {
        this.e = x70Var;
        this.b = kx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public x70(MediaController mediaController, pkc pkcVar, File file, qs6 qs6Var) {
        this.e = mediaController;
        this.b = pkcVar;
        this.c = file;
        this.d = qs6Var;
        this.a = 0L;
    }
}
