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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class y70 implements ss6, pv4, t07 {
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
    public y70(Context context, mo8 mo8Var, final x70 x70Var, boolean z, int i, stb stbVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, stbVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = x70Var;
        if (mo8Var != null) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, qf6.M0(2131753741, null), false, stbVar).setOnClickListener(new v70(mo8Var, (byte) 0));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, qf6.M0(2131753866, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) { // from class: w70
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
                        x70Var2.N(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.N(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.N(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.N(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, qf6.M0(2131753863, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) { // from class: w70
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
                        x70Var2.N(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.N(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.N(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.N(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, qf6.M0(2131753865, null), false, stbVar).setOnClickListener(new View.OnClickListener(this) { // from class: w70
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
                        x70Var2.N(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.N(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.N(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.N(0, 71);
                        break;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? qf6.M0(2131753848, null) : qf6.M0(2131753849, null), false, stbVar).setOnClickListener(new kg(this, context, i, stbVar, x70Var));
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, qf6.M0(2131753847, null), false, stbVar);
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
                        x70Var2.N(86400, 70);
                        break;
                    case 1:
                        y70Var.m();
                        x70Var2.N(604800, 70);
                        break;
                    case 2:
                        y70Var.m();
                        x70Var2.N(2678400, 70);
                        break;
                    default:
                        y70Var.m();
                        x70Var2.N(0, 71);
                        break;
                }
            }
        });
        byte b5 = 8;
        if (i != 1) {
            if (stbVar != null) {
                int i3 = wtb.q7;
                w00 w00Var = new w00(b5);
                w00 w00Var2 = new w00((byte) 9);
                int P = uub.P(i3, -1, 0, 0.0f, null);
                w00Var2.a(P, c);
                oub w = uub.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = w00Var;
                w.o = w00Var2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    j8 j8Var = new j8(context, stbVar);
                    uub.h(wtb.H8, stbVar, j8Var);
                    j8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
                    oa6 oa6Var = new oa6(context, null);
                    this.e = oa6Var;
                    oa6Var.setTag(R.id.fit_width_tag, 1);
                    oa6Var.setPadding(pl.M(13.0f), 0, pl.M(13.0f), pl.M(8.0f));
                    oa6Var.setTextSize(1, 13.0f);
                    uub.X(oa6Var, wtb.E8, null);
                    oa6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    uub.G(oa6Var, wtb.J6, null);
                    oa6Var.setText(qf6.M0(2131753833, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(oa6Var, sye.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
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
        o17 o17Var = ((o27) this.e).p;
        String str = ueaVar.b;
        o17Var.getClass();
        if (TextUtils.isEmpty(str)) {
            pf6.i("event cannot be null or empty");
        } else {
            ((e17) o17Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // t07
    public final void f(int i, fl8 fl8Var) {
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        ul8 ul8Var = w17Var.t;
        byte b = ul8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (o27Var.v != b) {
            o27Var.v = b;
            ((e17) o27Var.p.b).a.setFlags(b | 3);
        }
        o27Var.q0(ul8Var);
    }

    @Override // t07
    public final void i(int i, qfa qfaVar, boolean z, boolean z2, int i2) {
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        o27Var.q0(w17Var.t);
    }

    public final boolean j() {
        return ((pkc) this.b).V;
    }

    @Override // pv4
    public final void k(Throwable th) {
        if (this != ((o27) ((y70) this.e).e).u) {
            return;
        }
        amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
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
            rs6 rs6Var = (rs6) this.d;
            ConcurrentHashMap concurrentHashMap = MediaController.W1;
            pkc pkcVar2 = rs6Var.b;
            boolean z = pkcVar2.W;
            if (z) {
                pkcVar2.W = false;
            }
            pl.e3(new or6(mediaController, false, false, rs6Var, file, f, 0L, z, length));
        }
    }

    public final void m() {
        ((x70) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void n() {
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        ul8 ul8Var = w17Var.t;
        ul8Var.H().getClass();
        ((e17) o27Var.p.b).a.setPlaybackToLocal((ul8Var.m0(21) ? ul8Var.F() : o00.i).b());
    }

    public final void o(dx6 dx6Var) {
        v();
        o27 o27Var = (o27) this.e;
        o17 o17Var = o27Var.p;
        if (dx6Var == null) {
            ((e17) o17Var.b).a.setRatingType(0);
        } else {
            ((e17) o17Var.b).a.setRatingType(l66.e(dx6Var.d.i));
        }
        w17 w17Var = o27Var.j;
        w17Var.t();
        o27Var.q0(w17Var.t);
    }

    @Override // pv4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        o27 o27Var = (o27) ((y70) this.e).e;
        if (this != o27Var.u) {
            return;
        }
        o27Var.p.S(l66.b((lx6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        w17 w17Var = o27Var.j;
        hic.X(w17Var.o, new q17(w17Var, (byte) 0));
    }

    public final void p(int i, ul8 ul8Var) {
        o27 o27Var = (o27) this.e;
        t(ul8Var.T0());
        q(ul8Var.m0(18) ? ul8Var.g0() : lx6.M);
        ul8Var.U0();
        v();
        s(ul8Var.F0());
        r(ul8Var.x0());
        ul8Var.H();
        n();
        byte b = ul8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (o27Var.v != b) {
            o27Var.v = b;
            ((e17) o27Var.p.b).a.setFlags(b | 3);
        }
        o(ul8Var.S0());
    }

    public final void q(lx6 lx6Var) {
        o27 o27Var = (o27) this.e;
        o17 o17Var = o27Var.p;
        CharSequence queueTitle = ((ws6) ((do4) o17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = lx6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!o27Var.l0()) {
            charSequence = null;
        }
        ((e17) o17Var.b).a.setQueueTitle(charSequence);
    }

    public final void r(int i) {
        o17 o17Var = ((o27) this.e).p;
        int i2 = l66.a;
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
        e17 e17Var = (e17) o17Var.b;
        if (e17Var.j != b) {
            e17Var.j = b;
            synchronized (e17Var.d) {
                int beginBroadcast = e17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((fo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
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
        o17 o17Var = ((o27) this.e).p;
        int i = l66.a;
        e17 e17Var = (e17) o17Var.b;
        if (e17Var.k != z) {
            e17Var.k = z ? 1 : 0;
            synchronized (e17Var.d) {
                int beginBroadcast = e17Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = e17Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((fo5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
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
            pl.e3(new he((Object) this, i, (byte) 7));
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
        lx6 lx6Var;
        Uri uri2;
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        w17Var.t();
        ul8 ul8Var = w17Var.t;
        dx6 S0 = ul8Var.S0();
        lx6 U0 = ul8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!ul8Var.m0(16) || !ul8Var.P0()) && ul8Var.m0(16)) {
            j2 = ul8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((lx6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        wb6 F = w17Var.m.F(U0);
        if (F != null) {
            o27Var.u = null;
            if (!F.isDone()) {
                j = j2;
                uri = uri3;
                lx6Var = U0;
                y70 y70Var = new y70(this, lx6Var, str, uri, j);
                str = str;
                o27Var.u = y70Var;
                Handler handler = w17Var.l;
                Objects.requireNonNull(handler);
                F.b(new qv4((Object) F, (Object) y70Var, (byte) 0), new f50(handler, (byte) 1));
                o27Var.p.S(l66.b(lx6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) due.a(F);
            } catch (CancellationException | ExecutionException e) {
                amd.f("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        lx6Var = U0;
        o27Var.p.S(l66.b(lx6Var, str, uri, j, bitmap));
    }

    public final void w(wxb wxbVar) {
        o27 o27Var = (o27) this.e;
        w17 w17Var = o27Var.j;
        if (!o27Var.l0() || wxbVar.p()) {
            o27Var.p.W(null);
            return;
        }
        int i = l66.a;
        ArrayList arrayList = new ArrayList();
        vxb vxbVar = new vxb();
        for (int i2 = 0; i2 < wxbVar.o(); i2++) {
            arrayList.add(wxbVar.m(i2, vxbVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        m27 m27Var = new m27(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((dx6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                m27Var.run();
            } else {
                wb6 O = w17Var.m.O(bArr);
                arrayList2.add(O);
                Handler handler = w17Var.l;
                Objects.requireNonNull(handler);
                O.b(m27Var, new f50(handler, (byte) 1));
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
    public final void d(int i, s66 s66Var) {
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

    public y70(o27 o27Var) {
        this.e = o27Var;
        this.b = lx6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public y70(y70 y70Var, lx6 lx6Var, String str, Uri uri, long j) {
        this.e = y70Var;
        this.b = lx6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public y70(MediaController mediaController, pkc pkcVar, File file, rs6 rs6Var) {
        this.e = mediaController;
        this.b = pkcVar;
        this.c = file;
        this.d = rs6Var;
        this.a = 0L;
    }
}
