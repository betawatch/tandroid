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
import android.util.SparseArray;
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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w80 implements wv0, bq6, pt4, dy6 {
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
    public w80(Context context, ol8 ol8Var, final v80 v80Var, boolean z, int i, ave aveVar) {
        int i2;
        final byte b = 1;
        final byte b2 = 0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(z ? R.drawable.popup_fixed_alert : 0, 0, aveVar, context);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        this.d = v80Var;
        if (ol8Var != null) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, md6.M0(2131753710, null), false, aveVar).setOnClickListener(new t80(ol8Var, b2));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1d, md6.M0(2131753835, null), false, aveVar).setOnClickListener(new View.OnClickListener(this) { // from class: u80
            public final /* synthetic */ w80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                v80 v80Var2 = v80Var;
                w80 w80Var = this.b;
                switch (b3) {
                    case 0:
                        w80Var.p();
                        v80Var2.t(86400, 70);
                        break;
                    case 1:
                        w80Var.p();
                        v80Var2.t(604800, 70);
                        break;
                    case 2:
                        w80Var.p();
                        v80Var2.t(2678400, 70);
                        break;
                    default:
                        w80Var.p();
                        v80Var2.t(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1w, md6.M0(2131753832, null), false, aveVar).setOnClickListener(new View.OnClickListener(this) { // from class: u80
            public final /* synthetic */ w80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                v80 v80Var2 = v80Var;
                w80 w80Var = this.b;
                switch (b3) {
                    case 0:
                        w80Var.p();
                        v80Var2.t(86400, 70);
                        break;
                    case 1:
                        w80Var.p();
                        v80Var2.t(604800, 70);
                        break;
                    case 2:
                        w80Var.p();
                        v80Var2.t(2678400, 70);
                        break;
                    default:
                        w80Var.p();
                        v80Var2.t(0, 71);
                        break;
                }
            }
        });
        final byte b3 = 2;
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_autodelete_1m, md6.M0(2131753834, null), false, aveVar).setOnClickListener(new View.OnClickListener(this) { // from class: u80
            public final /* synthetic */ w80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                v80 v80Var2 = v80Var;
                w80 w80Var = this.b;
                switch (b32) {
                    case 0:
                        w80Var.p();
                        v80Var2.t(86400, 70);
                        break;
                    case 1:
                        w80Var.p();
                        v80Var2.t(604800, 70);
                        break;
                    case 2:
                        w80Var.p();
                        v80Var2.t(2678400, 70);
                        break;
                    default:
                        w80Var.p();
                        v80Var2.t(0, 71);
                        break;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_customize, i == 1 ? md6.M0(2131753817, null) : md6.M0(2131753818, null), false, aveVar).setOnClickListener(new xh(this, context, i, aveVar, v80Var));
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_disable, md6.M0(2131753816, null), false, aveVar);
        this.c = c;
        final byte b4 = 3;
        c.setOnClickListener(new View.OnClickListener(this) { // from class: u80
            public final /* synthetic */ w80 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                v80 v80Var2 = v80Var;
                w80 w80Var = this.b;
                switch (b32) {
                    case 0:
                        w80Var.p();
                        v80Var2.t(86400, 70);
                        break;
                    case 1:
                        w80Var.p();
                        v80Var2.t(604800, 70);
                        break;
                    case 2:
                        w80Var.p();
                        v80Var2.t(2678400, 70);
                        break;
                    default:
                        w80Var.p();
                        v80Var2.t(0, 71);
                        break;
                }
            }
        });
        if (i != 1) {
            if (aveVar != null) {
                int i3 = eve.k7;
                ez ezVar = new ez((byte) 10);
                ez ezVar2 = new ez((byte) 11);
                int P = fwe.P(i3, -1, 0, 0.0f, null);
                ezVar2.a(P, c);
                zve w = fwe.w(100, c);
                w.c(i3, -1, 0, 0.0f, null);
                w.n = ezVar;
                w.o = ezVar2;
                w.m = false;
                w.g = P;
                i2 = 1;
                if (i == i2) {
                    l8 l8Var = new l8(context, aveVar);
                    fwe.h(eve.B8, aveVar, l8Var);
                    l8Var.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, f2i.o(-1, 8));
                    x76 x76Var = new x76(context, null);
                    this.e = x76Var;
                    x76Var.setTag(R.id.fit_width_tag, 1);
                    x76Var.setPadding(pm.M(13.0f), 0, pm.M(13.0f), pm.M(8.0f));
                    x76Var.setTextSize(1, 13.0f);
                    fwe.X(x76Var, eve.y8, null);
                    x76Var.setMovementMethod(LinkMovementMethod.getInstance());
                    fwe.G(x76Var, eve.D6, null);
                    x76Var.setText(md6.M0(2131753802, null));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(x76Var, f2i.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
                    return;
                }
                return;
            }
            int i4 = eve.k7;
            c.c(i4, i4);
        }
        i2 = 1;
        if (i == i2) {
        }
    }

    public final void A(dze dzeVar) {
        yz6 yz6Var = (yz6) this.e;
        gz6 gz6Var = yz6Var.j;
        if (!yz6Var.l0() || dzeVar.p()) {
            yz6Var.p.U(null);
            return;
        }
        int i = w36.a;
        ArrayList arrayList = new ArrayList();
        cze czeVar = new cze();
        for (int i2 = 0; i2 < dzeVar.o(); i2++) {
            arrayList.add(dzeVar.m(i2, czeVar, 0L).b);
        }
        ArrayList arrayList2 = new ArrayList();
        az6 az6Var = new az6(this, new AtomicInteger(0), arrayList, arrayList2, (byte) 1);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            byte[] bArr = ((pu6) arrayList.get(i3)).d.k;
            if (bArr == null) {
                arrayList2.add(null);
                az6Var.run();
            } else {
                f96 V = gz6Var.m.V(bArr);
                arrayList2.add(V);
                Handler handler = gz6Var.l;
                Objects.requireNonNull(handler);
                V.b(az6Var, new e60(handler, (byte) 1));
            }
        }
    }

    @Override // wv0
    public final void E(w8d w8dVar, String str, ArrayList arrayList) {
        f12 f12Var = (f12) this.e;
        if (arrayList.isEmpty()) {
            e eVar = f12Var.n1;
            if (eVar instanceof ku1) {
                ((ku1) eVar).e0.setFieldText("@" + hif.p(w8dVar) + " " + str);
            }
            f12Var.V(true);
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
        dk3 dk3Var = new dk3(bundle);
        xx7 xx7Var = new xx7(f12Var.getContext());
        dk3Var.H2 = new zu((Object) this, (Object) w8dVar, str, (Object) xx7Var, (byte) 5);
        xx7Var.show();
        xx7Var.c(dk3Var);
    }

    @Override // wv0
    public final String F(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // wv0
    public final boolean H() {
        int i = ((f12) this.e).Q2;
        ut6 e0 = ut6.e0(i);
        long j = this.a;
        return e0.m(j) || rd7.w1(i).Y3.contains(Long.valueOf(j));
    }

    @Override // wv0
    public final void N(boolean z) {
        ImageView backButton = ((f12) this.e).j2.getBackButton();
        int i = R.drawable.ic_close_white;
        pm.Q3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        z12 z12Var = (z12) this.c;
        if (z) {
            i = 0;
        }
        z12Var.setHeaderBackIcon(i);
    }

    @Override // wv0
    public final void N0(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        f12 f12Var = (f12) this.e;
        RadialProgressView radialProgressView = f12Var.J2;
        xo xoVar = f12Var.L2;
        t02 t02Var = f12Var.K1;
        z12 z12Var = (z12) this.c;
        if (t02Var == z12Var) {
            if (z12Var.f0 || ((String) this.d) != null) {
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
                boolean z5 = sw0.U0;
                xoVar.setBackground(eve.e0(i, im2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (f12Var.K2 != z) {
                    f12Var.K2 = z;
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
                    duration.addUpdateListener(new ds1(this, (byte) 3));
                    ((ValueAnimator) this.b).addListener(new xz1(this, z, b2));
                    ((ValueAnimator) this.b).start();
                }
                radialProgressView.setProgressColor(i2);
                if (f12Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new xz1(this, z3, b)).start();
                }
            }
        }
    }

    @Override // wv0
    public final void Q0() {
        t02 t02Var = ((f12) this.e).K1;
        z12 z12Var = (z12) this.c;
        if (t02Var != z12Var || z12Var.a0.c) {
            return;
        }
        z12Var.V();
    }

    @Override // wv0
    public final void S() {
        m1();
    }

    @Override // wv0
    public final void W(boolean z) {
        ((z12) this.c).setNeedCloseConfirmation(z);
    }

    @Override // dy6
    public final void a(int i, m8a m8aVar) {
        Bundle bundle = Bundle.EMPTY;
        boolean isEmpty = bundle.isEmpty();
        Bundle bundle2 = m8aVar.c;
        if (isEmpty) {
            bundle = bundle2;
        } else if (!bundle2.isEmpty()) {
            Bundle bundle3 = new Bundle(bundle2);
            bundle3.putAll(bundle);
            bundle = bundle3;
        }
        xy6 xy6Var = ((yz6) this.e).p;
        String str = m8aVar.b;
        xy6Var.getClass();
        if (TextUtils.isEmpty(str)) {
            ld6.l("event cannot be null or empty");
        } else {
            ((ny6) xy6Var.b).a.sendSessionEvent(str, bundle);
        }
    }

    @Override // wv0
    public final void a1(boolean z) {
        c8 c8Var = ((z12) this.c).c0;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // wv0
    public final void b1(int i, int i2, boolean z) {
        f12 f12Var = (f12) this.e;
        ave aveVar = f12Var.a;
        z12 z12Var = (z12) this.c;
        if (z) {
            i = -1;
        }
        z12Var.setCustomActionBarColorKey(i);
        if (f12Var.K1 != z12Var && f12Var.L1 != z12Var) {
            z12Var.setCustomActionBarBackground(i2);
            z12Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = f12Var.M4.b;
        tw0 tw0Var = new tw0();
        tw0Var.i((SparseIntArray) tw0Var.b, f12Var.e1 ? i3 : 0, aveVar);
        f12Var.e1 = z;
        tw0Var.i((SparseIntArray) tw0Var.c, z ? i2 : 0, aveVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(q33.f);
        duration.addUpdateListener(new wz1(this, i3, i2, z12Var, z, tw0Var));
        duration.start();
    }

    @Override // dy6
    public final void g(int i, pi8 pi8Var) {
        yz6 yz6Var = (yz6) this.e;
        gz6 gz6Var = yz6Var.j;
        gz6Var.t();
        ej8 ej8Var = gz6Var.t;
        byte b = ej8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (yz6Var.v != b) {
            yz6Var.v = b;
            ((ny6) yz6Var.p.b).a.setFlags(b | 3);
        }
        yz6Var.q0(ej8Var);
    }

    @Override // wv0
    public final void h() {
        m1();
    }

    @Override // dy6
    public final void k(int i, i9a i9aVar, boolean z, boolean z2, int i2) {
        yz6 yz6Var = (yz6) this.e;
        gz6 gz6Var = yz6Var.j;
        gz6Var.t();
        yz6Var.q0(gz6Var.t);
    }

    public final boolean l() {
        return ((bmf) this.b).W;
    }

    @Override // wv0
    public final void l0(int i) {
        ((z12) this.c).setCustomBackground(i);
    }

    @Override // wv0
    public final void l1(boolean z) {
        ((z12) this.c).setAllowSwipes(z);
    }

    @Override // wv0
    public final void m(n0c n0cVar, String str, TLObject tLObject) {
        z12 z12Var = (z12) this.c;
        f12 f12Var = (f12) this.e;
        int i = f12Var.Q2;
        e eVar = f12Var.n1;
        m mVar = null;
        if (tLObject instanceof pqd) {
            bf bfVar = new bf(3, null, f12Var.getContext());
            bfVar.r(150L);
            nva.v(i, false).X(null, n0cVar, (pqd) tLObject, new ee(bfVar, (byte) 5), new aw1(z12Var, str, (byte) 4));
            pm.x1(z12Var);
            return;
        }
        if (tLObject instanceof mqd) {
            mqd mqdVar = (mqd) tLObject;
            rd7.w1(i).o4(mqdVar.users, false);
            mVar = new m(mqdVar, null, str, eVar);
        } else if (tLObject instanceof qqd) {
            mVar = new m((qqd) tLObject);
        }
        if (mVar != null) {
            z12Var.V();
            pm.x1(z12Var);
            xx7 xx7Var = new xx7(eVar.getParentActivity());
            xx7Var.show();
            mVar.d1 = new eg((Object) xx7Var, (Object) z12Var, (Object) str, (byte) 21);
            mVar.c1 = f12Var.a;
            xx7Var.c(mVar);
        }
    }

    @Override // pt4
    public final void m0(Throwable th) {
        if (this != ((yz6) ((w80) this.e).e).u) {
            return;
        }
        dog.g("MediaSessionLegacyStub", "Failed to load bitmap: " + th.getMessage());
    }

    @Override // wv0
    public final void m1() {
        f12 f12Var = (f12) this.e;
        if (f12Var.K1 != ((z12) this.c)) {
            return;
        }
        f12Var.u(false, false);
        f12Var.dismiss();
        pm.i3(new ud((byte) 10), 150L);
    }

    public final void n(long j, float f) {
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
            aq6 aq6Var = (aq6) this.d;
            File file = (File) this.c;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            bmf bmfVar = aq6Var.b;
            boolean z = bmfVar.X;
            if (z) {
                bmfVar.X = false;
            }
            pm.h3(new hp6(mediaController, false, false, aq6Var, file, f, 0L, z, j2));
        }
    }

    @Override // wv0
    public final ct0 n1() {
        return null;
    }

    @Override // pt4
    public final void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        yz6 yz6Var = (yz6) ((w80) this.e).e;
        if (this != yz6Var.u) {
            return;
        }
        yz6Var.p.S(w36.b((xu6) this.b, (String) this.c, (Uri) this.d, this.a, bitmap));
        gz6 gz6Var = yz6Var.j;
        ojf.c0(gz6Var.o, new zy6(gz6Var, (byte) 0));
    }

    public final void p() {
        ((v80) this.d).dismiss();
        this.a = System.currentTimeMillis();
    }

    public final void q() {
        yz6 yz6Var = (yz6) this.e;
        gz6 gz6Var = yz6Var.j;
        gz6Var.t();
        ej8 ej8Var = gz6Var.t;
        ej8Var.H().getClass();
        ((ny6) yz6Var.p.b).a.setPlaybackToLocal((ej8Var.m0(21) ? ej8Var.F() : h10.i).b());
    }

    public final void r(pu6 pu6Var) {
        z();
        yz6 yz6Var = (yz6) this.e;
        xy6 xy6Var = yz6Var.p;
        if (pu6Var == null) {
            ((ny6) xy6Var.b).a.setRatingType(0);
        } else {
            ((ny6) xy6Var.b).a.setRatingType(w36.e(pu6Var.d.i));
        }
        gz6 gz6Var = yz6Var.j;
        gz6Var.t();
        yz6Var.q0(gz6Var.t);
    }

    public final void s(int i, ej8 ej8Var) {
        yz6 yz6Var = (yz6) this.e;
        x(ej8Var.T0());
        t(ej8Var.m0(18) ? ej8Var.g0() : xu6.M);
        ej8Var.U0();
        z();
        w(ej8Var.F0());
        v(ej8Var.x0());
        ej8Var.H();
        q();
        byte b = ej8Var.m0(20) ? (byte) 4 : (byte) 0;
        if (yz6Var.v != b) {
            yz6Var.v = b;
            ((ny6) yz6Var.p.b).a.setFlags(b | 3);
        }
        r(ej8Var.S0());
    }

    public final void t(xu6 xu6Var) {
        yz6 yz6Var = (yz6) this.e;
        xy6 xy6Var = yz6Var.p;
        CharSequence queueTitle = ((fq6) ((mq6) xy6Var.c).b).a.getQueueTitle();
        CharSequence charSequence = xu6Var.a;
        if (TextUtils.equals(queueTitle, charSequence)) {
            return;
        }
        if (!yz6Var.l0()) {
            charSequence = null;
        }
        ((ny6) xy6Var.b).a.setQueueTitle(charSequence);
    }

    public final void v(int i) {
        xy6 xy6Var = ((yz6) this.e).p;
        int i2 = w36.a;
        byte b = 0;
        if (i != 0) {
            if (i == 1) {
                b = 1;
            } else if (i != 2) {
                dog.g("LegacyConversions", "Unrecognized RepeatMode: " + i + " was converted to `PlaybackStateCompat.REPEAT_MODE_NONE`");
            } else {
                b = 2;
            }
        }
        ny6 ny6Var = (ny6) xy6Var.b;
        if (ny6Var.j != b) {
            ny6Var.j = b;
            synchronized (ny6Var.d) {
                int beginBroadcast = ny6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ny6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((ul5) remoteCallbackList.getBroadcastItem(beginBroadcast)).g(b);
                        } catch (RemoteException | SecurityException e) {
                            dog.e("MediaSessionCompat", "Dead object in setRepeatMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void w(boolean z) {
        xy6 xy6Var = ((yz6) this.e).p;
        int i = w36.a;
        ny6 ny6Var = (ny6) xy6Var.b;
        if (ny6Var.k != z) {
            ny6Var.k = z ? 1 : 0;
            synchronized (ny6Var.d) {
                int beginBroadcast = ny6Var.f.beginBroadcast() - 1;
                while (true) {
                    RemoteCallbackList remoteCallbackList = ny6Var.f;
                    if (beginBroadcast >= 0) {
                        try {
                            ((ul5) remoteCallbackList.getBroadcastItem(beginBroadcast)).i(z ? 1 : 0);
                        } catch (RemoteException | SecurityException e) {
                            dog.e("MediaSessionCompat", "Dead object in setShuffleMode.", e);
                        }
                        beginBroadcast--;
                    } else {
                        remoteCallbackList.finishBroadcast();
                    }
                }
            }
        }
    }

    public final void x(dze dzeVar) {
        A(dzeVar);
        z();
    }

    public final void y(int i) {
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

    public final void z() {
        long j;
        Uri uri;
        xu6 xu6Var;
        Uri uri2;
        yz6 yz6Var = (yz6) this.e;
        gz6 gz6Var = yz6Var.j;
        gz6Var.t();
        ej8 ej8Var = gz6Var.t;
        pu6 S0 = ej8Var.S0();
        xu6 U0 = ej8Var.U0();
        long j2 = -9223372036854775807L;
        if ((!ej8Var.m0(16) || !ej8Var.P0()) && ej8Var.m0(16)) {
            j2 = ej8Var.getDuration();
        }
        String str = S0 != null ? S0.a : "";
        Bitmap bitmap = null;
        Uri uri3 = (S0 == null || (uri2 = S0.f.a) == null) ? null : uri2;
        if (Objects.equals((xu6) this.b, U0) && Objects.equals((String) this.c, str) && Objects.equals((Uri) this.d, uri3) && this.a == j2) {
            return;
        }
        this.c = str;
        this.d = uri3;
        this.b = U0;
        this.a = j2;
        f96 L = gz6Var.m.L(U0);
        if (L != null) {
            yz6Var.u = null;
            if (!L.isDone()) {
                j = j2;
                uri = uri3;
                xu6Var = U0;
                w80 w80Var = new w80(this, xu6Var, str, uri, j);
                str = str;
                yz6Var.u = w80Var;
                Handler handler = gz6Var.l;
                Objects.requireNonNull(handler);
                L.b(new qt4((Object) L, (Object) w80Var, (byte) 0), new e60(handler, (byte) 1));
                yz6Var.p.S(w36.b(xu6Var, str, uri, j, bitmap));
            }
            try {
                bitmap = (Bitmap) fyh.a(L);
            } catch (CancellationException | ExecutionException e) {
                dog.g("MediaSessionLegacyStub", "Failed to load bitmap: " + e.getMessage());
            }
        }
        j = j2;
        uri = uri3;
        xu6Var = U0;
        yz6Var.p.S(w36.b(xu6Var, str, uri, j, bitmap));
    }

    @Override // dy6
    public final void e() {
    }

    @Override // wv0
    public final void f() {
    }

    @Override // wv0
    public final void o() {
    }

    @Override // wv0
    public final void C(ArrayList arrayList) {
    }

    @Override // wv0
    public final void O0(int i) {
    }

    @Override // wv0
    public final void U(dsb dsbVar) {
    }

    @Override // dy6
    public final void b(int i) {
    }

    @Override // wv0
    public final void g1(boolean z) {
    }

    @Override // wv0
    public final void k1(int i) {
    }

    @Override // wv0
    public final void t0(boolean z) {
    }

    @Override // wv0
    public final void u(String str) {
    }

    @Override // dy6
    public final void d(int i, d46 d46Var) {
    }

    @Override // dy6
    public final void i(int i, l9a l9aVar) {
    }

    @Override // wv0
    public final void o0(int i, boolean z) {
    }

    @Override // dy6
    public final void c(int i, int i2, int i3) {
    }

    @Override // dy6
    public final void j(int i, aj8 aj8Var, pi8 pi8Var, boolean z, boolean z2) {
    }

    public w80(long j, qzb qzbVar, kzb kzbVar, byte[] bArr, byte[] bArr2) {
        this.a = j;
        this.b = qzbVar;
        this.c = kzbVar;
        this.d = bArr;
        this.e = bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w80(i88 i88Var, bfc bfcVar, long j, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = j;
        this.d = str;
        this.e = arrayList;
        r1c r1cVar = new r1c();
        poc pocVar = new poc();
        r1cVar.poll = pocVar;
        aoc aocVar = bfcVar.poll;
        pocVar.id = aocVar.id;
        pocVar.flags = aocVar.flags;
        pocVar.closed = aocVar.closed;
        pocVar.public_voters = aocVar.public_voters;
        pocVar.multiple_choice = aocVar.multiple_choice;
        pocVar.open_answers = aocVar.open_answers;
        pocVar.revoting_disabled = aocVar.revoting_disabled;
        pocVar.shuffle_answers = aocVar.shuffle_answers;
        pocVar.subscribers_only = aocVar.subscribers_only;
        pocVar.countries_iso2 = aocVar.countries_iso2;
        pocVar.hide_results_until_close = aocVar.hide_results_until_close;
        pocVar.creator = aocVar.creator;
        pocVar.quiz = aocVar.quiz;
        pocVar.answers = new ArrayList<>(bfcVar.poll.answers);
        ArrayList<boc> arrayList3 = bfcVar.poll.answers;
        int size = arrayList3.size();
        Object[] objArr = 0;
        int i = 0;
        while (i < size) {
            boc bocVar = arrayList3.get(i);
            i++;
            new foc().text = bocVar.text;
        }
        aoc aocVar2 = r1cVar.poll;
        aoc aocVar3 = bfcVar.poll;
        aocVar2.question = aocVar3.question;
        aocVar2.close_period = aocVar3.close_period;
        aocVar2.close_date = aocVar3.close_date;
        aocVar2.hash = aocVar3.hash;
        ioc iocVar = bfcVar.results;
        if (iocVar != null && !TextUtils.isEmpty(iocVar.solution)) {
            ioc iocVar2 = bfcVar.results;
            r1cVar.solution = iocVar2.solution;
            r1cVar.solution_entities = iocVar2.solution_entities;
            r1cVar.flags |= 2;
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            r1cVar.correct_answers = new ArrayList<>(arrayList2);
            r1cVar.flags |= 1;
        }
        if (i88Var != null) {
            SparseArray sparseArray = (SparseArray) i88Var.b;
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int keyAt = sparseArray.keyAt(i2);
                pj8 pj8Var = (pj8) sparseArray.valueAt(i2);
                if (pj8Var instanceof tj8) {
                    z1c z1cVar = new z1c();
                    z1cVar.url = ((tj8) pj8Var).b;
                    z1cVar.optional = true;
                    i88.j0(r1cVar, keyAt, z1cVar);
                } else if (pj8Var instanceof vj8) {
                    i88.j0(r1cVar, keyAt, dj0.z(((vj8) pj8Var).b));
                } else if (pj8Var instanceof xj8) {
                    f1c f1cVar = new f1c();
                    izb izbVar = new izb(objArr == true ? 1 : 0);
                    dsb dsbVar = ((xj8) pj8Var).b;
                    izbVar.id = dsbVar.id;
                    izbVar.access_hash = dsbVar.access_hash;
                    izbVar.file_reference = dsbVar.file_reference;
                    f1cVar.id = izbVar;
                    i88.j0(r1cVar, keyAt, f1cVar);
                }
            }
            int size3 = sparseArray.size();
            for (int i3 = 0; i3 < size3; i3++) {
                int keyAt2 = sparseArray.keyAt(i3);
                pj8 pj8Var2 = (pj8) sparseArray.valueAt(i3);
                if (pj8Var2 instanceof tj8) {
                    ifc ifcVar = new ifc();
                    hdd hddVar = new hdd();
                    ifcVar.webpage = hddVar;
                    String str2 = ((tj8) pj8Var2).b;
                    hddVar.display_url = str2;
                    hddVar.url = str2;
                    i88.k0(bfcVar, keyAt2, ifcVar);
                } else if (pj8Var2 instanceof vj8) {
                    i88.k0(bfcVar, keyAt2, ((vj8) pj8Var2).b);
                } else if (pj8Var2 instanceof xj8) {
                    kec kecVar = new kec();
                    kecVar.document = ((xj8) pj8Var2).b;
                    i88.k0(bfcVar, keyAt2, kecVar);
                }
            }
        }
        this.b = bfcVar;
        this.c = r1cVar;
    }

    public w80(f12 f12Var, z12 z12Var, String str, long j) {
        this.e = f12Var;
        this.c = z12Var;
        this.d = str;
        this.a = j;
    }

    public w80(yz6 yz6Var) {
        this.e = yz6Var;
        this.b = xu6.M;
        this.c = "";
        this.a = -9223372036854775807L;
    }

    public w80(w80 w80Var, xu6 xu6Var, String str, Uri uri, long j) {
        this.e = w80Var;
        this.b = xu6Var;
        this.c = str;
        this.d = uri;
        this.a = j;
    }

    public w80(MediaController mediaController, bmf bmfVar, File file, aq6 aq6Var) {
        this.e = mediaController;
        this.b = bmfVar;
        this.c = file;
        this.d = aq6Var;
        this.a = 0L;
    }

    @Override // wv0
    public final void Y(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
