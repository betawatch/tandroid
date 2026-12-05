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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y70 implements ct6, xv4, e17 {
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
    public y70(Context context, up8 up8Var, final x70 x70Var, boolean z, int i, hvb hvbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, hvbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = x70Var;
        if (up8Var != null) {
            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, ag6.M0(2131753741, null), false, hvbVar).setOnClickListener(new v70(up8Var, (byte) 0));
        }
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, ag6.M0(2131753866, null), false, hvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: w70
            public final /* synthetic */ y70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                x70 x70Var2 = x70Var;
                y70 y70Var = this.b;
                switch (b3) {
                    case 0:
                        y70Var.m();
                        x70Var2.x(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.x(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.x(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.x(0, 71);
                        break;
                }
            }
        });
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, ag6.M0(2131753863, null), false, hvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: w70
            public final /* synthetic */ y70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                x70 x70Var2 = x70Var;
                y70 y70Var = this.b;
                switch (b3) {
                    case 0:
                        y70Var.m();
                        x70Var2.x(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.x(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.x(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.x(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, ag6.M0(2131753865, null), false, hvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: w70
            public final /* synthetic */ y70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                x70 x70Var2 = x70Var;
                y70 y70Var = this.b;
                switch (b32) {
                    case 0:
                        y70Var.m();
                        x70Var2.x(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.x(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.x(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.x(0, 71);
                        break;
                }
            }
        });
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? ag6.M0(2131753848, null) : ag6.M0(2131753849, null), false, hvbVar).setOnClickListener(new kg(this, context, i, hvbVar, x70Var));
        b8 c = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, ag6.M0(2131753847, null), false, hvbVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: w70
            public final /* synthetic */ y70 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                x70 x70Var2 = x70Var;
                y70 y70Var = this.b;
                switch (b32) {
                    case 0:
                        y70Var.m();
                        x70Var2.x(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.x(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.x(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.x(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (hvbVar != null) {
                int i3 = lvb.q7;
                w00 w00Var = new w00(b5);
                w00 w00Var2 = new w00((byte) 9);
                int P = jwb.P(i3, -1, 0, 0.0f, null);
                w00Var2.e(P, c);
                dwb w = jwb.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = w00Var;
                w.o = w00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    k8 k8Var = new k8(context, hvbVar);
                    jwb.h(lvb.H8, hvbVar, k8Var);
                    k8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(k8Var, j0f.o(-1, 8));
                    ya6 ya6Var = new ya6(context, null);
                    this.e = ya6Var;
                    ya6Var.setTag(R.id.fit_width_tag, 1);
                    ya6Var.setPadding(pl.M(13.0f), 0, pl.M(13.0f), pl.M(8.0f));
                    ya6Var.setTextSize(1, 13.0f);
                    jwb.X(ya6Var, lvb.E8, null);
                    ya6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    jwb.G(ya6Var, lvb.J6, null);
                    ya6Var.setText(ag6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(ya6Var, j0f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = lvb.q7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    @Override // e17
    public final void a(int i, bga bgaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = bgaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        y17 y17Var = ((y27) this.e).p;
        String str = bgaVar.b;
        y17Var.getClass();
        if (TextUtils.isEmpty(str)) {
            zf6.i("event cannot be null or empty");
        } else {
            ((o17) y17Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // e17
    public final void f(int i, mm8 mm8Var) {
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        bn8 bn8Var = g27Var.t;
        byte b = bn8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (y27Var.v != b) {
            y27Var.v = b;
            ((o17) y27Var.p.b).a.setFlags(b | 3);
        }
        y27Var.q0(bn8Var);
    }

    @Override // e17
    public final void i(int i, xga xgaVar, boolean z, boolean z2, int i2) {
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        y27Var.q0(g27Var.t);
    }

    @Override // xv4
    public final void j(Throwable th) {
        if (this != ((y27) ((y70) this.e).e).u) {
            return;
        }
        qnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    public final boolean k() {
        return ((emc) this.b).V;
    }

    public final void l(long j, float f) {
        File file = (File) this.c;
        emc emcVar = (emc) this.b;
        if (emcVar.V) {
            return;
        }
        long length = j < 0 ? file.length() : j;
        if (emcVar.X || this.a != length) {
            this.a = length;
            MediaController mediaController = (MediaController) this.e;
            bt6 bt6Var = (bt6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            emc emcVar2 = bt6Var.b;
            boolean z = emcVar2.W;
            if (z) {
                emcVar2.W = false;
            }
            pl.e3(new yr6(mediaController, false, false, bt6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((x70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        bn8 bn8Var = g27Var.t;
        bn8Var.H().getClass();
        ((o17) y27Var.p.b).a.setPlaybackToLocal((bn8Var.m0(21) ? bn8Var.F() : o00.i).b());
    }

    public final void o(nx6 nx6Var) {
        v();
        y27 y27Var = (y27) this.e;
        y17 y17Var = y27Var.p;
        if (nx6Var == null) {
            ((o17) y17Var.b).a.setRatingType(0);
        } else {
            ((o17) y17Var.b).a.setRatingType(u66.e(nx6Var.d.i));
        }
        g27 g27Var = y27Var.j;
        g27Var.t();
        y27Var.q0(g27Var.t);
    }

    @Override // xv4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        y27 y27Var = (y27) ((y70) this.e).e;
        if (this != y27Var.u) {
            return;
        }
        y27Var.p.T(u66.b((vx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        g27 g27Var = y27Var.j;
        wjc.X(g27Var.o, new a27(g27Var, (byte) 0));
    }

    public final void p(int i, bn8 bn8Var) {
        y27 y27Var = (y27) this.e;
        t(bn8Var.T0());
        q(bn8Var.m0(18) ? bn8Var.g0() : vx6.M);
        bn8Var.U0();
        v();
        s(bn8Var.F0());
        r(bn8Var.x0());
        bn8Var.H();
        n();
        byte b = bn8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (y27Var.v != b) {
            y27Var.v = b;
            ((o17) y27Var.p.b).a.setFlags(b | 3);
        }
        o(bn8Var.S0());
    }

    public final void q(vx6 vx6Var) {
        y27 y27Var = (y27) this.e;
        y17 y17Var = y27Var.p;
        CharSequence queueTitle = ((gt6) ((yi4) y17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = vx6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!y27Var.l0()) {
            charSequence = null;
        }
        ((o17) y17Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        y17 y17Var = ((y27) this.e).p;
        int i2 = u66.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                qnd.f("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        o17 o17Var = (o17) y17Var.b;
        if (o17Var.j != b) {
            o17Var.j = b;
            synchronized (o17Var.d) {
                int beginBroadcast = o17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = o17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            qnd.d("MediaSessionCompat", "Dead object in setRepeatMode.", e);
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
        y17 y17Var = ((y27) this.e).p;
        int i = u66.a;
        o17 o17Var = (o17) y17Var.b;
        if (o17Var.k != z) {
            o17Var.k = z ? 1 : 0;
            synchronized (o17Var.d) {
                int beginBroadcast = o17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = o17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((mo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            qnd.d("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void t(nzb nzbVar) {
        w(nzbVar);
        v();
    }

    public final void u(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            pl.e3(new he((Object) this, i, (byte) 7));
            return;
        }
        b8 b8Var = (b8) this.c;
        if (i == 0) {
            b8Var.setVisibility(8);
        } else {
            b8Var.setVisibility(0);
        }
    }

    public final void v() {
        long j;
        Uri uri;
        vx6 vx6Var;
        Uri uri2;
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        g27Var.t();
        bn8 bn8Var = g27Var.t;
        nx6 S0 = bn8Var.S0();
        vx6 U0 = bn8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!bn8Var.m0(16) || !bn8Var.P0()) && bn8Var.m0(16)) {
            j2 = bn8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((vx6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        gc6 G = g27Var.m.G(U0);
        if (G != null) {
            y27Var.u = null;
            if (!G.isDone()) {
                j = j2;
                uri = uri3;
                vx6Var = U0;
                y70 y70Var = new y70(this, vx6Var, str, uri, j);
                str = str;
                y27Var.u = y70Var;
                Handler handler = g27Var.l;
                Objects.requireNonNull(handler);
                G.b(new yv4((Object) G, (Object) y70Var, (byte) 0), new f50(handler, (byte) 1));
                y27Var.p.T(u66.b(vx6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) tve.a(G);
            } catch (CancellationException | ExecutionException e) {
                qnd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        vx6Var = U0;
        y27Var.p.T(u66.b(vx6Var, str, uri, j, bitmap));
    }

    public final void w(nzb nzbVar) {
        y27 y27Var = (y27) this.e;
        g27 g27Var = y27Var.j;
        if (!y27Var.l0() || nzbVar.p()) {
            y27Var.p.W(null);
            return;
        }
        int i = u66.a;
        ArrayList arrayList = new ArrayList();
        mzb mzbVar = new mzb();
        for (int i2 = 0; i2 < nzbVar.o(); i2++) {
            arrayList.add(nzbVar.m(i2, mzbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        w27 w27Var = new w27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((nx6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                w27Var.run();
            } else {
                gc6 O = g27Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = g27Var.l;
                Objects.requireNonNull(handler);
                O.b(w27Var, new f50(handler, (byte) 1));
            }
        }
    }

    @Override // e17
    public final void e() {
    }

    @Override // e17
    public final void b(int i) {
    }

    @Override // e17
    public final void d(int i, b76 b76Var) {
    }

    @Override // e17
    public final void g(int i, aha ahaVar) {
    }

    @Override // e17
    public final void c(int i, int i2, int i3) {
    }

    @Override // e17
    public final void h(int i, xm8 xm8Var, mm8 mm8Var, boolean z, boolean z2) {
    }

    public y70(y27 y27Var) {
        this.e = y27Var;
        this.b = vx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public y70(y70 y70Var, vx6 vx6Var, String str, Uri uri, long j) {
        this.e = y70Var;
        this.b = vx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public y70(MediaController mediaController, emc emcVar, File file, bt6 bt6Var) {
        this.e = mediaController;
        this.b = emcVar;
        this.c = file;
        this.d = bt6Var;
        this.a = 0L;
    }
}
