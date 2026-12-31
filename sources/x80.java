// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class x80 implements aw0, ks6, jv4, k07 {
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
    public x80(Context context, no8 no8Var, final w80 w80Var, boolean z, int i, wue wueVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, wueVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = w80Var;
        if (no8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, rf6.M0(2131753710, null), false, wueVar).setOnClickListener(new u80(no8Var, (byte) 0));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, rf6.M0(2131753835, null), false, wueVar).setOnClickListener(new View.OnClickListener(this) { // from class: v80
            public final /* synthetic */ x80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                w80 w80Var2 = w80Var;
                x80 x80Var = this.b;
                switch (b3) {
                    case 0:
                        x80Var.x();
                        w80Var2.J0(86400, 70);
                        break;
                    case 1:
                        x80Var.x();
                        w80Var2.J0(604800, 70);
                        break;
                    case 2:
                        x80Var.x();
                        w80Var2.J0(2678400, 70);
                        break;
                    default:
                        x80Var.x();
                        w80Var2.J0(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, rf6.M0(2131753832, null), false, wueVar).setOnClickListener(new View.OnClickListener(this) { // from class: v80
            public final /* synthetic */ x80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                w80 w80Var2 = w80Var;
                x80 x80Var = this.b;
                switch (b3) {
                    case 0:
                        x80Var.x();
                        w80Var2.J0(86400, 70);
                        break;
                    case 1:
                        x80Var.x();
                        w80Var2.J0(604800, 70);
                        break;
                    case 2:
                        x80Var.x();
                        w80Var2.J0(2678400, 70);
                        break;
                    default:
                        x80Var.x();
                        w80Var2.J0(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, rf6.M0(2131753834, null), false, wueVar).setOnClickListener(new View.OnClickListener(this) { // from class: v80
            public final /* synthetic */ x80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                w80 w80Var2 = w80Var;
                x80 x80Var = this.b;
                switch (b32) {
                    case 0:
                        x80Var.x();
                        w80Var2.J0(86400, 70);
                        break;
                    case 1:
                        x80Var.x();
                        w80Var2.J0(604800, 70);
                        break;
                    case 2:
                        x80Var.x();
                        w80Var2.J0(2678400, 70);
                        break;
                    default:
                        x80Var.x();
                        w80Var2.J0(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? rf6.M0(2131753817, null) : rf6.M0(2131753818, null), false, wueVar).setOnClickListener(new vh(this, context, i, wueVar, w80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, rf6.M0(2131753816, null), false, wueVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: v80
            public final /* synthetic */ x80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                w80 w80Var2 = w80Var;
                x80 x80Var = this.b;
                switch (b32) {
                    case 0:
                        x80Var.x();
                        w80Var2.J0(86400, 70);
                        break;
                    case 1:
                        x80Var.x();
                        w80Var2.J0(604800, 70);
                        break;
                    case 2:
                        x80Var.x();
                        w80Var2.J0(2678400, 70);
                        break;
                    default:
                        x80Var.x();
                        w80Var2.J0(0, 71);
                        break;
                }
            }
        });
        if (i != 1) {
            if (wueVar != null) {
                int i3 = ave.k7;
                fz fzVar = new fz((byte) 10);
                fz fzVar2 = new fz((byte) 11);
                int P = bwe.P(i3, -1, 0, 0.0f, null);
                fzVar2.b(P, c);
                vve w = bwe.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = fzVar;
                w.o = fzVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, wueVar);
                    bwe.h(ave.B8, wueVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, g2i.o(-1, 8));
                    aa6 aa6Var = new aa6(context, null);
                    this.e = aa6Var;
                    aa6Var.setTag(R.id.fit_width_tag, 1);
                    aa6Var.setPadding(pm.M(13.0f), 0, pm.M(13.0f), pm.M(8.0f));
                    aa6Var.setTextSize(1, 13.0f);
                    bwe.X(aa6Var, ave.y8, null);
                    aa6Var.setMovementMethod(LinkMovementMethod.getInstance());
                    bwe.G(aa6Var, ave.D6, null);
                    aa6Var.setText(rf6.M0(2131753802, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(aa6Var, g2i.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = ave.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    public final void A(ww6 ww6Var) {
        R();
        g27 g27Var = (g27) this.e;
        e17 e17Var = g27Var.p;
        if (ww6Var == null) {
            ((u07) e17Var.b).a.setRatingType(0);
        } else {
            ((u07) e17Var.b).a.setRatingType(b66.e(ww6Var.d.i));
        }
        n17 n17Var = g27Var.j;
        n17Var.t();
        g27Var.q0(n17Var.t);
    }

    public final void B(int i, yl8 yl8Var) {
        g27 g27Var = (g27) this.e;
        I(yl8Var.T0());
        C(yl8Var.m0(18) ? yl8Var.g0() : ex6.M);
        yl8Var.U0();
        R();
        H(yl8Var.F0());
        G(yl8Var.x0());
        yl8Var.H();
        y();
        byte b = yl8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (g27Var.v != b) {
            g27Var.v = b;
            ((u07) g27Var.p.b).a.setFlags(b | 3);
        }
        A(yl8Var.S0());
    }

    public final void C(ex6 ex6Var) {
        g27 g27Var = (g27) this.e;
        e17 e17Var = g27Var.p;
        CharSequence queueTitle = ((os6) ((bn3) e17Var.c).b).a.getQueueTitle();
        CharSequence charSequence = ex6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!g27Var.l0()) {
            charSequence = null;
        }
        ((u07) e17Var.b).a.setQueueTitle(charSequence);
    }

    @Override // aw0
    public final void D(boolean z) {
        ((m22) this.c).setNeedCloseConfirmation(z);
    }

    @Override // aw0
    public final void F(int i) {
        ((m22) this.c).setCustomBackground(i);
    }

    public final void G(int i) {
        e17 e17Var = ((g27) this.e).p;
        int i2 = b66.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                log.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        u07 u07Var = (u07) e17Var.b;
        if (u07Var.j != b) {
            u07Var.j = b;
            synchronized (u07Var.d) {
                int beginBroadcast = u07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((sn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            log.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void H(boolean z) {
        e17 e17Var = ((g27) this.e).p;
        int i = b66.a;
        u07 u07Var = (u07) e17Var.b;
        if (u07Var.k != z) {
            u07Var.k = z ? 1 : 0;
            synchronized (u07Var.d) {
                int beginBroadcast = u07Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = u07Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((sn5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            log.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void I(zye zyeVar) {
        S(zyeVar);
        R();
    }

    public final void L(int i) {
        if (System.currentTimeMillis() - this.a < 200) {
            pm.h3(new ze((Object) this, i, (byte) 8));
            return;
        }
        c8 c8Var = (c8) this.c;
        if (i == 0) {
            c8Var.setVisibility(8);
        } else {
            c8Var.setVisibility(0);
        }
    }

    @Override // aw0
    public final void M(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        s12 s12Var = (s12) this.e;
        RadialProgressView radialProgressView = s12Var.J2;
        xo xoVar = s12Var.L2;
        g12 g12Var = s12Var.K1;
        m22 m22Var = (m22) this.c;
        if (g12Var == m22Var) {
            if (m22Var.f0 || ((String) this.d) != null) {
                xoVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new pn(j, 1.4f, xoVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    xoVar.setText(spannableStringBuilder);
                } else {
                    xoVar.setText(str);
                }
                xoVar.setTextColor(i2);
                xoVar.setEmojiColor(i2);
                boolean z5 = ww0.U0;
                xoVar.setBackground(ave.e0(i, en2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (s12Var.K2 != z) {
                    s12Var.K2 = z;
                    ValueAnimator valueAnimator = (ValueAnimator) this.b;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z) {
                        f2 = 0.0f;
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                        f2 = 1.0f;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
                    this.b = duration;
                    duration.addUpdateListener(new ls1(this, (byte) 3));
                    ((ValueAnimator) this.b).addListener(new k02(this, z, b2));
                    ((ValueAnimator) this.b).start();
                }
                radialProgressView.setProgressColor(i2);
                if (s12Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new k02(this, z3, b)).start();
                }
            }
        }
    }

    @Override // aw0
    public final void O() {
        g12 g12Var = ((s12) this.e).K1;
        m22 m22Var = (m22) this.c;
        if (g12Var != m22Var || m22Var.a0.c) {
            return;
        }
        m22Var.V();
    }

    @Override // aw0
    public final void P(boolean z) {
        c8 c8Var = ((m22) this.c).c0;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // aw0
    public final void Q(int i, int i2, boolean z) {
        s12 s12Var = (s12) this.e;
        wue wueVar = s12Var.a;
        m22 m22Var = (m22) this.c;
        if (z) {
            i = -1;
        }
        m22Var.setCustomActionBarColorKey(i);
        if (s12Var.K1 != m22Var && s12Var.L1 != m22Var) {
            m22Var.setCustomActionBarBackground(i2);
            m22Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = s12Var.M4.b;
        xw0 xw0Var = new xw0();
        xw0Var.n((SparseIntArray) xw0Var.b, s12Var.e1 ? i3 : 0, wueVar);
        s12Var.e1 = z;
        xw0Var.n((SparseIntArray) xw0Var.c, z ? i2 : 0, wueVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(t43.f);
        duration.addUpdateListener(new j02(this, i3, i2, m22Var, z, xw0Var));
        duration.start();
    }

    public final void R() {
        long j;
        Uri uri;
        ex6 ex6Var;
        Uri uri2;
        g27 g27Var = (g27) this.e;
        n17 n17Var = g27Var.j;
        n17Var.t();
        yl8 yl8Var = n17Var.t;
        ww6 S0 = yl8Var.S0();
        ex6 U0 = yl8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!yl8Var.m0(16) || !yl8Var.P0()) && yl8Var.m0(16)) {
            j2 = yl8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((ex6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        ib6 J = n17Var.m.J(U0);
        if (J != null) {
            g27Var.u = null;
            if (!J.isDone()) {
                j = j2;
                uri = uri3;
                ex6Var = U0;
                x80 x80Var = new x80(this, ex6Var, str, uri, j);
                str = str;
                g27Var.u = x80Var;
                Handler handler = n17Var.l;
                Objects.requireNonNull(handler);
                J.b(new kv4((Object) J, (Object) x80Var, (byte) 0), new f60(handler, (byte) 1));
                g27Var.p.C(b66.b(ex6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) hyh.a(J);
            } catch (CancellationException | ExecutionException e) {
                log.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        ex6Var = U0;
        g27Var.p.C(b66.b(ex6Var, str, uri, j, bitmap));
    }

    public final void S(zye zyeVar) {
        g27 g27Var = (g27) this.e;
        n17 n17Var = g27Var.j;
        if (!g27Var.l0() || zyeVar.p()) {
            g27Var.p.E(null);
            return;
        }
        int i = b66.a;
        ArrayList arrayList = new ArrayList();
        yye yyeVar = new yye();
        for (int i2 = 0; i2 < zyeVar.o(); i2++) {
            arrayList.add(zyeVar.m(i2, yyeVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        h17 h17Var = new h17(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((ww6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                h17Var.run();
            } else {
                ib6 K = n17Var.m.K(bArr);
                arrayList2.add(K);
                Handler handler = n17Var.l;
                Objects.requireNonNull(handler);
                K.b(h17Var, new f60(handler, (byte) 1));
            }
        }
    }

    @Override // aw0
    public final void W(boolean z) {
        ((m22) this.c).setAllowSwipes(z);
    }

    @Override // aw0
    public final void Y() {
        s12 s12Var = (s12) this.e;
        if (s12Var.K1 != ((m22) this.c)) {
            return;
        }
        s12Var.u(false, false);
        s12Var.dismiss();
        pm.i3(new ud((byte) 10), 150L);
    }

    @Override // k07
    public final void a(int i, zca zcaVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = zcaVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        e17 e17Var = ((g27) this.e).p;
        String str = zcaVar.b;
        e17Var.getClass();
        if (TextUtils.isEmpty(str)) {
            qf6.j("event cannot be null or empty");
        } else {
            ((u07) e17Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // aw0
    public final ft0 b0() {
        return null;
    }

    @Override // aw0
    public final void e() {
        Y();
    }

    @Override // k07
    public final void h(int i, jl8 jl8Var) {
        g27 g27Var = (g27) this.e;
        n17 n17Var = g27Var.j;
        n17Var.t();
        yl8 yl8Var = n17Var.t;
        byte b = yl8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (g27Var.v != b) {
            g27Var.v = b;
            ((u07) g27Var.p.b).a.setFlags(b | 3);
        }
        g27Var.q0(yl8Var);
    }

    @Override // aw0
    public final void i(g2c g2cVar, String str, TLObject tLObject) {
        m22 m22Var = (m22) this.c;
        s12 s12Var = (s12) this.e;
        int i = s12Var.Q2;
        e eVar = s12Var.n1;
        m mVar = null;
        if (tLObject instanceof kqd) {
            bf bfVar = new bf(3, null, s12Var.getContext());
            bfVar.r(150L);
            l0b.v(i, false).X(null, g2cVar, (kqd) tLObject, new ee(bfVar, (byte) 5), new mw1(m22Var, str, (byte) 4));
            pm.x1(m22Var);
            return;
        }
        if (tLObject instanceof hqd) {
            hqd hqdVar = (hqd) tLObject;
            gg7.w1(i).o4(hqdVar.users, false);
            mVar = new m(hqdVar, null, str, eVar);
        } else if (tLObject instanceof lqd) {
            mVar = new m((lqd) tLObject);
        }
        if (mVar != null) {
            m22Var.V();
            pm.x1(m22Var);
            n08 n08Var = new n08(eVar.getParentActivity());
            n08Var.show();
            mVar.d1 = new cg((Object) n08Var, (Object) m22Var, (Object) str, (byte) 21);
            mVar.c1 = s12Var.a;
            n08Var.c(mVar);
        }
    }

    @Override // k07
    public final void n(int i, vda vdaVar, boolean z, boolean z2, int i2) {
        g27 g27Var = (g27) this.e;
        n17 n17Var = g27Var.j;
        n17Var.t();
        g27Var.q0(n17Var.t);
    }

    @Override // jv4
    public final void o(Throwable th) {
        if (this != ((g27) ((x80) this.e).e).u) {
            return;
        }
        log.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // jv4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        g27 g27Var = (g27) ((x80) this.e).e;
        if (this != g27Var.u) {
            return;
        }
        g27Var.p.C(b66.b((ex6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        n17 n17Var = g27Var.j;
        pjf.c0(n17Var.o, new g17(n17Var, (byte) 0));
    }

    @Override // aw0
    public final void r(s8d s8dVar, String str, ArrayList arrayList) {
        s12 s12Var = (s12) this.e;
        if (arrayList.isEmpty()) {
            e eVar = s12Var.n1;
            if (eVar instanceof wu1) {
                ((wu1) eVar).e0.setFieldText("@" + iif.p(s8dVar) + " " + str);
            }
            s12Var.V(true);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        jl3 jl3Var = new jl3(bundle);
        n08 n08Var = new n08(s12Var.getContext());
        jl3Var.H2 = new zu((Object) this, (Object) s8dVar, str, (Object) n08Var, (byte) 5);
        n08Var.show();
        n08Var.c(jl3Var);
    }

    @Override // aw0
    public final String s(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    public final boolean t() {
        return ((bmf) this.b).W;
    }

    @Override // aw0
    public final boolean u() {
        int i = ((s12) this.e).Q2;
        cw6 e0 = cw6.e0(i);
        long j = this.a;
        return e0.m(j) || gg7.w1(i).Y3.contains(Long.valueOf(j));
    }

    @Override // aw0
    public final void v(boolean z) {
        ImageView backButton = ((s12) this.e).j2.getBackButton();
        int i = R.drawable.ic_close_white;
        pm.Q3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        m22 m22Var = (m22) this.c;
        if (z) {
            i = 0;
        }
        m22Var.setHeaderBackIcon(i);
    }

    public final void w(long j, float f) {
        if (((bmf) this.b).W) {
            return;
        }
        if (j < 0) {
            j = ((File) this.c).length();
        }
        long j2 = j;
        if (((bmf) this.b).Y || this.a != j2) {
            this.a = j2;
            MediaController mediaController = (MediaController) this.e;
            is6 is6Var = (is6) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            bmf bmfVar = is6Var.b;
            boolean z = bmfVar.X;
            if (z) {
                bmfVar.X = false;
            }
            pm.h3(new nr6(mediaController, false, false, is6Var, file, f, 0L, z, j2));
        }
    }

    public final void x() {
        ((w80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void y() {
        g27 g27Var = (g27) this.e;
        n17 n17Var = g27Var.j;
        n17Var.t();
        yl8 yl8Var = n17Var.t;
        yl8Var.H().getClass();
        ((u07) g27Var.p.b).a.setPlaybackToLocal((yl8Var.m0(21) ? yl8Var.F() : i10.i).b());
    }

    @Override // aw0
    public final void z() {
        Y();
    }

    @Override // aw0
    public final void c() {
    }

    @Override // k07
    public final void g() {
    }

    @Override // aw0
    public final void k() {
    }

    @Override // aw0
    public final void K(boolean z) {
    }

    @Override // aw0
    public final void N(int i) {
    }

    @Override // aw0
    public final void T(boolean z) {
    }

    @Override // aw0
    public final void U(int i) {
    }

    @Override // k07
    public final void b(int i) {
    }

    @Override // aw0
    public final void l(TLRPC.Document document) {
    }

    @Override // aw0
    public final void p(String str) {
    }

    @Override // aw0
    public final void q(ArrayList arrayList) {
    }

    @Override // aw0
    public final void J(int i, boolean z) {
    }

    @Override // k07
    public final void f(int i, i66 i66Var) {
    }

    @Override // k07
    public final void j(int i, yda ydaVar) {
    }

    @Override // k07
    public final void d(int i, int i2, int i3) {
    }

    @Override // k07
    public final void m(int i, ul8 ul8Var, jl8 jl8Var, boolean z, boolean z2) {
    }

    public x80(long j, k1c k1cVar, f1c f1cVar, byte[] bArr, byte[] bArr2) {
        this.a = j;
        this.b = k1cVar;
        this.c = f1cVar;
        this.d = bArr;
        this.e = bArr2;
    }

    public x80(s12 s12Var, m22 m22Var, String str, long j) {
        this.e = s12Var;
        this.c = m22Var;
        this.d = str;
        this.a = j;
    }

    public x80(g27 g27Var) {
        this.e = g27Var;
        this.b = ex6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public x80(x80 x80Var, ex6 ex6Var, String str, Uri uri, long j) {
        this.e = x80Var;
        this.b = ex6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public x80(MediaController mediaController, bmf bmfVar, File file, is6 is6Var) {
        this.e = mediaController;
        this.b = bmfVar;
        this.c = file;
        this.d = is6Var;
        this.a = 0L;
    }

    @Override // aw0
    public final void E(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
