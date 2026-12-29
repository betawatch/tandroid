// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xe7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        od6 od6Var;
        ule uleVar;
        int i;
        float f;
        xv4 xv4Var = (xv4) this.c;
        bw4 bw4Var = (bw4) this.d;
        TextView textView = bw4Var.n;
        od6 od6Var2 = (od6) this.e;
        ule uleVar2 = (ule) this.f;
        dbd dbdVar = xv4Var.k1;
        ukc ukcVar = dbdVar.assigned_to;
        long n = ukcVar == null ? 0L : gj3.n(ukcVar);
        tu tuVar = new tu((Object) xv4Var, n, (byte) 15);
        if (bw4Var.w == n) {
            od6Var = od6Var2;
            uleVar = uleVar2;
        } else {
            bw4Var.w = n;
            boolean isLaidOut = bw4Var.isLaidOut();
            int i2 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = bw4Var.s;
            bw4Var.s = null;
            bw4Var.r = null;
            if (view == null) {
                od6Var = od6Var2;
                uleVar = uleVar2;
            } else if (isLaidOut) {
                view.setClickable(false);
                od6Var = od6Var2;
                uleVar = uleVar2;
                view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(i63.h).withEndAction(new nj4(bw4Var, view, (byte) 20)).start();
            } else {
                od6Var = od6Var2;
                uleVar = uleVar2;
                bw4Var.removeView(view);
            }
            if (n != 0) {
                TLObject f2 = mk7.w1(this.b).f2(n);
                String k = f2 instanceof k2d ? faf.k((k2d) f2, true) : f2 instanceof bxb ? ((bxb) f2).title : "";
                int M = nm.M(16.0f);
                int M2 = nm.M(2.0f);
                int i3 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(bw4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                bw4Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i3 / 2.0f);
                GradientDrawable gradientDrawable2 = bw4Var.r;
                int[] iArr = bw4Var.P;
                String str = k;
                gradientDrawable2.setColor(so2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(bw4Var.r);
                linearLayout.setOnClickListener(new uh3(tuVar, (byte) 23));
                cg0 cg0Var = new cg0(bw4Var.getContext());
                cg0Var.setRoundRadius(M / 2);
                sd0 sd0Var = new sd0((ule) null);
                sd0Var.n(f2);
                cg0Var.g(f2, sd0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(cg0Var, layoutParams);
                TextView textView2 = new TextView(bw4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(oz3.m(nm.X2(fj6.a0(null, null, 2131750427, str)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-nm.M(1.0f));
                linearLayout.addView(textView2, euh.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = euh.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i3;
                bw4Var.addView(linearLayout, d);
                bw4Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            bw4Var.b();
            bw4Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = bw4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    bw4Var.s.setScaleX(0.8f);
                    bw4Var.s.setScaleY(0.8f);
                    float f3 = f;
                    bw4Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(i63.h).start();
                }
                float f4 = (bw4Var.y + i2) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = bw4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    bw4Var.y = f4;
                    bw4Var.h.setTranslationY(bw4Var.x + f4);
                    textView.setTranslationY(f4);
                    bw4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    bw4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new yv4(bw4Var, (byte) 1));
                    bw4Var.H.setDuration(320L);
                    bw4Var.H.setInterpolator(i63.h);
                    bw4Var.H.start();
                }
            }
        }
        od6 od6Var3 = od6Var;
        od6Var3.setVisibility(dbdVar.is_assigned_to_my_wallet ? 0 : 8);
        od6Var3.setText(nm.I2(nm.S2(fj6.M0(dbdVar.assigned_to == null ? 2131750409 : 2131750433, null), -1, 0, new al4(xv4Var, (byte) 16), uleVar), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        hcf hcfVar;
        oz4 oz4Var;
        long j;
        oz4 oz4Var2;
        int i;
        sz4 sz4Var = (sz4) this.c;
        int i2 = this.b;
        oz4 oz4Var3 = (oz4) this.d;
        rz4[] rz4VarArr = (rz4[]) this.e;
        int[] iArr = (int[]) this.f;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        try {
            sz4Var.b.c = new nz4(fj6.M0(2131754252, null), fj6.M0(2131754245, null), fj6.M0(2131754240, null), fj6.M0(2131748830, null), sz4.o);
            hcfVar = sz4Var.b.s(i2);
            try {
                tz4 tz4Var = sz4Var.b;
                sz4Var.m = (((oz4) tz4Var.e) == null || ((ef4) tz4Var.f) == null) ? false : true;
            } catch (Throwable th) {
                th = th;
                ug4.g(th, true);
                oz4Var = hcfVar == null ? (oz4) hcfVar.c : (oz4) sz4Var.b.e;
                if (oz4Var == null) {
                }
                if (z21.a) {
                }
                if (oz4Var2 == null) {
                }
                Object[] objArr = new Object[rz4VarArr.length];
                if (oz4Var2 != null) {
                    while (i < rz4VarArr.length) {
                    }
                }
                nm.h3(new zfa(sz4Var, oz4Var2, r5, iArr, oz4Var, rz4VarArr, oz4Var3, objArr));
            }
        } catch (Throwable th2) {
            th = th2;
            hcfVar = null;
        }
        oz4Var = hcfVar == null ? (oz4) hcfVar.c : (oz4) sz4Var.b.e;
        if (oz4Var == null) {
            j = elapsedRealtime;
            oz4Var2 = oz4Var;
        } else if (oz4Var3 == null) {
            j = elapsedRealtime;
            oz4Var2 = oz4.l;
        } else {
            j = elapsedRealtime;
            oz4Var2 = null;
        }
        if (z21.a) {
            StringBuilder sb = new StringBuilder("gallery: mode ");
            sb.append(i2);
            sb.append(hcfVar == null ? " no change" : (hcfVar.a ? " full" : " incremental") + ", " + hcfVar.b + " rows read, " + (oz4Var2.a.length + oz4Var2.b.length) + " items");
            sb.append(" in ");
            sb.append(SystemClock.elapsedRealtime() - j);
            sb.append(" ms, cpu ");
            sb.append(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            sb.append(" ms");
            ug4.b(sb.toString());
        }
        boolean z = oz4Var2 == null && oz4Var2 != oz4Var3;
        Object[] objArr2 = new Object[rz4VarArr.length];
        if (oz4Var2 != null && (z || iArr.length > 0)) {
            for (i = 0; i < rz4VarArr.length; i++) {
                try {
                    rz4VarArr[i].getClass();
                    objArr2[i] = null;
                } catch (Throwable th3) {
                    ug4.g(th3, true);
                }
            }
        }
        nm.h3(new zfa(sz4Var, oz4Var2, z, iArr, oz4Var, rz4VarArr, oz4Var3, objArr2));
    }

    private final void c() {
        boolean z;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ze zeVar = (ze) this.f;
        String str = LaunchActivity.I1;
        if (launchActivity.isFinishing()) {
            return;
        }
        if (tLObject == null || launchActivity.s0 == null) {
            ArrayList arrayList = launchActivity.a0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, launchActivity.b0);
            launchActivity.b0 = null;
            launchActivity.k0(true);
        } else {
            cfd cfdVar = (cfd) tLObject;
            Bundle m = eu2.m("onlySelect", true);
            m.putString("importTitle", cfdVar.title);
            m.putBoolean("allowSwitchAccount", true);
            if (cfdVar.pm) {
                m.putInt("dialogsType", 12);
            } else if (cfdVar.group) {
                m.putInt("dialogsType", 11);
            } else {
                String uri2 = uri.toString();
                Iterator it = ((Set) mk7.w1(i).r4.X3.g).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (uri2.contains((String) it.next())) {
                        m.putInt("dialogsType", 12);
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    Iterator it2 = ((Set) mk7.w1(i).r4.W3.g).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (uri2.contains((String) it2.next())) {
                            m.putInt("dialogsType", 11);
                            z = true;
                            break;
                        }
                    }
                    if (!z) {
                        m.putInt("dialogsType", 13);
                    }
                }
            }
            if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                SecretMediaViewer.d().c(false, false);
            } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                PhotoViewer.s0().A(false, true);
            } else if (l.F() && l.u().Z) {
                l.u().l(false, true);
            }
            rlb.w();
            og5 og5Var = og5.r5;
            if (og5Var != null) {
                og5Var.dismiss();
            }
            d1a d1aVar = d1a.T0;
            if (d1aVar != null) {
                d1aVar.dismiss();
            }
            if (nm.S1()) {
                launchActivity.s0.W(true, true);
                launchActivity.u0.W(true, true);
            }
            an3 an3Var = new an3(m);
            an3Var.H2 = launchActivity;
            ((ActionBarLayout) launchActivity.O()).U(an3Var, !nm.S1() ? launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof yq6) : launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof yq6), false);
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        m66 m66Var = (m66) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        y1d y1dVar = (y1d) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (launchActivity.isFinishing()) {
            return;
        }
        try {
            m66Var.run();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (tL_error != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = fj6.M0(R.string.AppName, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                zeVar.X = fj6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                zeVar.X = fj6.M0(2131748718, null);
            } else {
                zeVar.X = fj6.M0(2131748717, null);
            }
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            launchActivity.G0(alertDialog$Builder);
            return;
        }
        if (launchActivity.s0 == null || y1dVar == null || y1dVar.chats.isEmpty()) {
            return;
        }
        bxb bxbVar = y1dVar.chats.get(0);
        bxbVar.left = false;
        bxbVar.kicked = false;
        int i = this.b;
        mk7.w1(i).o4(y1dVar.users, false);
        mk7.w1(i).h4(y1dVar.chats, false);
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", bxbVar.id);
        if (arrayList.isEmpty() || mk7.w1(i).C(bundle, (e) h50.g(1, arrayList), null, null)) {
            yv1 yv1Var = new yv1(bundle);
            ex7.f(i).k(ex7.s, new Object[0]);
            ((ActionBarLayout) launchActivity.O()).U(yv1Var, false, true);
        }
    }

    private final void e() {
        v41 b0;
        ArrayList<k2d> arrayList;
        ArrayList<bxb> arrayList2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        m66 m66Var = (m66) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) h50.g(1, launchActivity.h0);
        try {
            if (tLObject instanceof n9d) {
                n9d n9dVar = (n9d) tLObject;
                boolean z = n9dVar instanceof o9d;
                if (z) {
                    o9d o9dVar = (o9d) n9dVar;
                    arrayList2 = o9dVar.chats;
                    arrayList = o9dVar.users;
                } else if (n9dVar instanceof p9d) {
                    p9d p9dVar = (p9d) n9dVar;
                    arrayList2 = p9dVar.chats;
                    arrayList = p9dVar.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                mk7.w1(i).h4(arrayList2, false);
                mk7.w1(i).o4(arrayList, false);
                if (!z || !((o9d) n9dVar).peers.isEmpty()) {
                    js4 js4Var = new js4(eVar, false);
                    js4Var.S1 = -1;
                    js4Var.W1 = "";
                    js4Var.X1 = new ArrayList();
                    js4Var.Z1 = "";
                    js4Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    js4Var.c2 = arrayList3;
                    js4Var.t2 = -1;
                    js4Var.w2 = -5;
                    js4Var.R1 = str;
                    js4Var.T1 = n9dVar;
                    arrayList3.clear();
                    if (z) {
                        o9d o9dVar2 = (o9d) n9dVar;
                        TLRPC.TL_textWithEntities tL_textWithEntities = o9dVar2.title;
                        js4Var.W1 = tL_textWithEntities.text;
                        js4Var.X1 = tL_textWithEntities.entities;
                        js4Var.Y1 = o9dVar2.title_noanimate;
                        js4Var.a2 = o9dVar2.peers;
                    } else if (n9dVar instanceof p9d) {
                        p9d p9dVar2 = (p9d) n9dVar;
                        js4Var.a2 = p9dVar2.missing_peers;
                        js4Var.d2 = p9dVar2.already_peers;
                        js4Var.S1 = p9dVar2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                sj7 sj7Var = (sj7) arrayList4.get(i2);
                                if (sj7Var.a == js4Var.S1) {
                                    js4Var.W1 = sj7Var.b;
                                    js4Var.X1 = sj7Var.c;
                                    js4Var.Y1 = sj7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    js4Var.W0();
                    eVar.showDialog(js4Var);
                    m66Var.run();
                    return;
                }
                b0 = v41.b0(eVar);
            } else {
                b0 = v41.b0(eVar);
            }
            m66Var.run();
            return;
        } catch (Exception e) {
            ug4.g(e, true);
            return;
        }
        mob.w(null, 2131747745, b0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2 A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa A[Catch: all -> 0x0103, Exception -> 0x0106, TRY_ENTER, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ff A[Catch: all -> 0x0103, Exception -> 0x0106, TryCatch #15 {Exception -> 0x0106, all -> 0x0103, blocks: (B:29:0x0094, B:42:0x00dd, B:44:0x00e2, B:45:0x00e5, B:55:0x00fa, B:57:0x00ff, B:58:0x0102), top: B:28:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLitePreparedStatement sQLitePreparedStatement;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        cn7 cn7Var = (cn7) this.c;
        int i = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        c3c c3cVar = (c3c) this.e;
        c3c c3cVar2 = (c3c) this.f;
        int i2 = 1;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        NativeByteBuffer nativeByteBuffer3 = null;
        NativeByteBuffer nativeByteBuffer4 = null;
        sQLitePreparedStatement2 = null;
        sQLitePreparedStatement2 = null;
        int i3 = 0;
        try {
            cn7Var.b.beginTransaction();
            try {
                cn7Var.b.executeFast("DELETE FROM news_feed_messages WHERE feed_type = " + i).stepThis().dispose();
                SQLitePreparedStatement executeFast = cn7Var.b.executeFast("REPLACE INTO news_feed_messages VALUES(?, ?, ?, ?, ?, ?)");
                while (i3 < arrayList.size()) {
                    try {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i3);
                        if (message != null && message.peer_id != null) {
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(message.getObjectSize());
                            try {
                                message.serializeToStream(nativeByteBuffer5);
                                executeFast.requery();
                                executeFast.bindInteger(1, i);
                                executeFast.bindInteger(2, i3);
                                executeFast.bindLong(3, dc7.E0(message));
                                executeFast.bindInteger(4, message.id);
                                executeFast.bindInteger(5, message.date);
                                executeFast.bindByteBuffer(6, nativeByteBuffer5);
                                executeFast.step();
                                nativeByteBuffer5.reuse();
                            } catch (Throwable th) {
                                nativeByteBuffer5.reuse();
                                throw th;
                            }
                        }
                        i3++;
                    } catch (Exception e) {
                        e = e;
                        i3 = 1;
                        sQLitePreparedStatement = null;
                        sQLitePreparedStatement2 = executeFast;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = null;
                    }
                }
                sQLitePreparedStatement = cn7Var.b.executeFast("REPLACE INTO news_feed_state VALUES(?, ?, ?, ?)");
                try {
                    sQLitePreparedStatement.requery();
                    sQLitePreparedStatement.bindInteger(1, i);
                    if (c3cVar != null) {
                        try {
                            if (c3cVar.peer != null) {
                                nativeByteBuffer = new NativeByteBuffer(c3cVar.getObjectSize());
                                try {
                                    c3cVar.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                                    if (c3cVar2 != null || c3cVar2.peer == null) {
                                        sQLitePreparedStatement.bindNull(3);
                                    } else {
                                        nativeByteBuffer2 = new NativeByteBuffer(c3cVar2.getObjectSize());
                                        try {
                                            c3cVar2.serializeToStream(nativeByteBuffer2);
                                            sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer2);
                                            nativeByteBuffer4 = nativeByteBuffer2;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            nativeByteBuffer3 = nativeByteBuffer;
                                            if (nativeByteBuffer3 != null) {
                                                nativeByteBuffer3.reuse();
                                            }
                                            if (nativeByteBuffer2 != null) {
                                                nativeByteBuffer2.reuse();
                                            }
                                            throw th;
                                        }
                                    }
                                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                                    sQLitePreparedStatement.step();
                                    if (nativeByteBuffer != null) {
                                        nativeByteBuffer.reuse();
                                    }
                                    if (nativeByteBuffer4 != null) {
                                        nativeByteBuffer4.reuse();
                                    }
                                    cn7Var.b.commitTransaction();
                                    if (executeFast != null) {
                                        executeFast.dispose();
                                    }
                                    sQLitePreparedStatement.dispose();
                                } catch (Throwable th4) {
                                    th = th4;
                                    nativeByteBuffer2 = nativeByteBuffer4;
                                    nativeByteBuffer3 = nativeByteBuffer;
                                    if (nativeByteBuffer3 != null) {
                                    }
                                    if (nativeByteBuffer2 != null) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            nativeByteBuffer2 = null;
                            if (nativeByteBuffer3 != null) {
                            }
                            if (nativeByteBuffer2 != null) {
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement.bindNull(2);
                    nativeByteBuffer = null;
                    if (c3cVar2 != null) {
                    }
                    sQLitePreparedStatement.bindNull(3);
                    sQLitePreparedStatement.bindLong(4, System.currentTimeMillis());
                    sQLitePreparedStatement.step();
                    if (nativeByteBuffer != null) {
                    }
                    if (nativeByteBuffer4 != null) {
                    }
                    cn7Var.b.commitTransaction();
                    if (executeFast != null) {
                    }
                    sQLitePreparedStatement.dispose();
                } catch (Exception e2) {
                    e = e2;
                    sQLitePreparedStatement2 = executeFast;
                    i3 = 1;
                    try {
                        cn7Var.p(e, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i3 == 0) {
                            try {
                                cn7Var.b.commitTransaction();
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i2 = i3;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        if (i2 != 0) {
                            try {
                                cn7Var.b.commitTransaction();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement2 = executeFast;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    if (sQLitePreparedStatement != null) {
                    }
                    if (i2 != 0) {
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                i3 = 1;
                sQLitePreparedStatement = null;
                cn7Var.p(e, true);
                if (sQLitePreparedStatement2 != null) {
                }
                if (sQLitePreparedStatement != null) {
                }
                if (i3 == 0) {
                }
            } catch (Throwable th8) {
                th = th8;
                sQLitePreparedStatement = null;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th9) {
            th = th9;
            sQLitePreparedStatement = null;
            i2 = i3;
            if (sQLitePreparedStatement2 != null) {
            }
            if (sQLitePreparedStatement != null) {
            }
            if (i2 != 0) {
            }
            throw th;
        }
    }

    private final void g() {
        ex7 ex7Var = (ex7) this.c;
        View view = (View) this.d;
        xw7 xw7Var = (xw7) this.e;
        ww7 ww7Var = (ww7) this.f;
        view.removeOnAttachStateChangeListener(xw7Var);
        ex7Var.n(ww7Var, this.b);
    }

    private final void h() {
        j5a j5aVar = (j5a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == j5aVar.I) {
            j5aVar.d = arrayList;
            j5aVar.e = arrayList2;
            j5aVar.L = arrayList3;
            j5aVar.f.f(arrayList, null);
            j5aVar.H = false;
            j5aVar.f();
            j5aVar.F();
        }
    }

    private final void i() {
        TLObject tLObject = (TLObject) this.c;
        boolean[] zArr = (boolean[]) this.d;
        ubf ubfVar = (ubf) this.e;
        bqd bqdVar = (bqd) this.f;
        if (!mob.d(psb.b, tLObject)) {
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            ubfVar.a("SERVER_ERROR");
            return;
        }
        int i = this.b;
        k2d f = t9f.h(i).f();
        if (f != null) {
            f.emoji_status = bqdVar.emoji_status;
            ex7.f(i).k(ex7.v5, f);
            mk7.w1(i).C5(f.id, f.emoji_status);
        }
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ubfVar.a(null);
    }

    private final void j() {
        jac jacVar;
        String str;
        yua yuaVar = (yua) this.c;
        String str2 = (String) this.d;
        String str3 = (String) this.e;
        int i = this.b;
        p pVar = (p) this.f;
        String r = sh4.r(str2, "|", str3);
        if (!r.equals(yuaVar.X)) {
            yuaVar.X = r;
            f51 m = t4.m(i > 0 ? i : yuaVar.d, a.b, yuaVar.a());
            if (m.b || (jacVar = (jac) m.c) == null) {
                jacVar = null;
            } else {
                jacVar.trigger = yuaVar.a ? "recovery" : "bind";
                jacVar.seq = yuaVar.w();
                jacVar.check_date = (int) (System.currentTimeMillis() / 1000);
                jacVar.fresh = true;
            }
            yuaVar.Z = jacVar;
            h88 q = u4.q(a.b);
            hac hacVar = new hac();
            int i2 = 0;
            if (i <= 0 || (((int[]) q.c).length != 0 && !q.b(i))) {
                int[] iArr = (int[]) q.c;
                i = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i > 0) {
                hacVar.subscription_id = i;
                hacVar.flags |= 1;
                while (true) {
                    int[] iArr2 = (int[]) q.c;
                    if (i2 >= iArr2.length) {
                        str = null;
                        break;
                    } else {
                        if (iArr2[i2] == i) {
                            str = ((String[]) q.d)[i2];
                            break;
                        }
                        i2++;
                    }
                }
                hacVar.carrier = str;
                if (str == null) {
                    str = (String) q.e;
                    hacVar.carrier = str;
                }
            } else {
                hacVar.ambiguous = ((int[]) q.c).length > 1;
                str = (String) q.e;
                hacVar.carrier = str;
            }
            yuaVar.Y = ((hacVar.flags & 1) == 0 && !hacVar.ambiguous && TextUtils.isEmpty(str)) ? null : hacVar;
        }
        nm.h3(new uka((Object) pVar, (Object) yuaVar.Y, (Object) yuaVar.Z, (byte) 8));
    }

    private final void k() {
        byte b;
        int i;
        ixa ixaVar = (ixa) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        dc7 dc7Var = (dc7) this.e;
        pd2 pd2Var = (pd2) this.f;
        int[] iArr = ixaVar.e;
        RLottieNative[] rLottieNativeArr = ixaVar.h1;
        if (ixaVar.Y0) {
            nm.h3(new gxa(ixaVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            b = 14;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                if (i2 == 0) {
                    b = 1;
                } else if (i2 == 1) {
                    b = 8;
                } else if (i2 != 2) {
                    b = i2 == 3 ? (byte) 20 : (byte) 2;
                }
                if (b < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(b);
                    pg4.I(t9f.w0);
                    String z2 = nm.z2(pg4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        nm.h3(new hxa(document, i, dc7Var, pd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        ixaVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            nm.h3(new gxa(ixaVar, (byte) 3));
        } else {
            nm.h3(new n19(ixaVar, i, pd2Var, b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05ab A[Catch: Exception -> 0x091a, TryCatch #1 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05d6 A[Catch: Exception -> 0x091a, TryCatch #1 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x066f A[Catch: Exception -> 0x091a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x091a, blocks: (B:233:0x0554, B:235:0x055e, B:237:0x0564, B:238:0x0567, B:240:0x05a5, B:242:0x05ab, B:244:0x05b1, B:245:0x05b4, B:247:0x05b9, B:249:0x05bf, B:250:0x05c2, B:253:0x05cc, B:255:0x05d6, B:257:0x05e6, B:259:0x05f2, B:261:0x05fe, B:264:0x0646, B:266:0x064c, B:267:0x064f, B:269:0x0658, B:270:0x065b, B:271:0x0665, B:274:0x066f, B:280:0x0682, B:282:0x0688, B:290:0x06b9, B:292:0x06bf, B:406:0x060e, B:408:0x061e, B:410:0x0628, B:412:0x0641, B:418:0x056d, B:420:0x0577, B:422:0x057d, B:423:0x0580, B:424:0x0584, B:426:0x058e, B:428:0x0594, B:430:0x059a, B:431:0x059d), top: B:232:0x0554 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06b5  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0810 A[Catch: Exception -> 0x094c, TryCatch #0 {Exception -> 0x094c, blocks: (B:295:0x06d5, B:297:0x06e2, B:298:0x06f1, B:300:0x06f5, B:302:0x070c, B:303:0x0710, B:305:0x0716, B:306:0x071a, B:308:0x0729, B:309:0x073c, B:311:0x0742, B:313:0x074e, B:315:0x0758, B:317:0x0766, B:318:0x076c, B:320:0x0772, B:322:0x077c, B:324:0x078a, B:325:0x078e, B:327:0x0794, B:329:0x079e, B:331:0x07ac, B:332:0x07b0, B:334:0x07b6, B:336:0x07bc, B:338:0x07c6, B:340:0x07cc, B:341:0x07cf, B:342:0x07d4, B:345:0x07db, B:347:0x07e1, B:352:0x07f4, B:354:0x07fa, B:356:0x0810, B:363:0x0825, B:365:0x082f, B:367:0x0868, B:369:0x087f, B:370:0x0883, B:372:0x0889, B:373:0x088d, B:375:0x0897, B:376:0x08a1, B:378:0x08a7, B:379:0x08b1, B:382:0x08ba, B:384:0x08c0, B:386:0x08ca, B:388:0x0903, B:389:0x0910, B:349:0x07f0, B:402:0x06ea), top: B:294:0x06d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05c9  */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v99 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r9v21, types: [q5a, ro3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        e R;
        boolean z;
        String lowerCase;
        nk6 nk6Var;
        int i;
        String str2;
        int i2;
        List<Address> fromLocationName;
        List<Address> fromLocationName2;
        HashSet hashSet;
        HashSet hashSet2;
        int i3;
        byte b;
        Address address;
        Locale locale;
        String str3;
        List<Address> list;
        byte b2;
        List<Address> list2;
        int i4;
        byte b3;
        byte b4;
        String countryName;
        byte b5;
        byte b6;
        StringBuilder sb;
        StringBuilder sb2;
        Address address2;
        byte b7;
        String str4;
        int i5;
        final long j;
        boolean z2;
        long j2;
        t0c t0cVar;
        t0c t0cVar2;
        str = "";
        long j3 = 0;
        byte b8 = 2;
        Address address3 = null;
        byte b9 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                mk7 mk7Var = (mk7) this.c;
                t74 t74Var = (t74) this.d;
                t74Var.b(mk7Var.currentAccount, (ConcurrentHashMap) this.e, (ConcurrentHashMap) this.f, this.b);
                nm.h3(new bg7(mk7Var, t74Var, (byte) 1));
                break;
            case 1:
                ze[] zeVarArr = (ze[]) this.c;
                int[] iArr = (int[]) this.d;
                int i6 = this.b;
                hn1 hn1Var = (hn1) this.e;
                e eVar = (e) this.f;
                byte b10 = 0;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.setOnCancelListener(new wg(iArr, i6, hn1Var, b10));
                    eVar.showDialog(zeVarArr[0]);
                    break;
                }
                break;
            case 2:
                int i7 = this.b;
                bxb bxbVar = (bxb) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                if (LaunchActivity.K1 && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    kb6 kb6Var = new kb6(11, i7, null, R.getParentActivity(), R);
                    kb6Var.p1(bxbVar, arrayList, arrayList2, arrayList3, null);
                    kb6Var.show();
                    break;
                }
                break;
            case 3:
                SharedPreferences sharedPreferences = (SharedPreferences) this.c;
                hcd hcdVar = (hcd) this.d;
                ze zeVar2 = (ze) this.e;
                int i8 = this.b;
                e eVar2 = (e) this.f;
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putLong("support_id2", hcdVar.user.id);
                SerializedData serializedData = new SerializedData();
                hcdVar.user.serializeToStream(serializedData);
                edit.putString("support_user", Base64.encodeToString(serializedData.toByteArray(), 0));
                edit.commit();
                serializedData.cleanup();
                try {
                    zeVar2.dismiss();
                    z = true;
                } catch (Exception e) {
                    z = true;
                    ug4.g(e, true);
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(hcdVar.user);
                cn7.c0(i8).s1(arrayList4, null, z, z);
                mk7.w1(i8).n4(hcdVar.user, false, false);
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hcdVar.user.id);
                eVar2.presentFragment(new yv1(bundle));
                break;
            case 4:
                l lVar = (l) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.e;
                String str5 = (String) this.f;
                int i9 = this.b;
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList5.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = arrayList5.get(i10);
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) hashMap.get(obj);
                    if (obj instanceof TL_iv.RichText) {
                        TL_iv.RichText richText = (TL_iv.RichText) obj;
                        CharSequence z4 = l.z(lVar, lVar.y0[0].c.I, null, richText, richText, pageBlock, 1000);
                        if (!TextUtils.isEmpty(z4)) {
                            lowerCase = z4.toString().toLowerCase();
                        }
                        lowerCase = null;
                    } else {
                        if (obj instanceof String) {
                            lowerCase = ((String) obj).toLowerCase();
                        }
                        lowerCase = null;
                    }
                    if (lowerCase != null) {
                        int i11 = 0;
                        while (true) {
                            int indexOf = lowerCase.indexOf(str5, i11);
                            if (indexOf >= 0) {
                                int length = str5.length() + indexOf;
                                if (indexOf == 0 || nm.M1(lowerCase.charAt(indexOf - 1))) {
                                    wx wxVar = new wx();
                                    wxVar.a = indexOf;
                                    wxVar.c = pageBlock;
                                    wxVar.b = obj;
                                    arrayList6.add(wxVar);
                                }
                                i11 = length;
                            }
                        }
                    }
                }
                nm.h3(new ww6((Object) lVar, i9, (Object) arrayList6, (Object) str5, (byte) 4));
                break;
            case 5:
                nk6 nk6Var2 = (nk6) this.c;
                Locale locale2 = (Locale) this.d;
                String str6 = (String) this.e;
                Locale locale3 = (Locale) this.f;
                int i12 = this.b;
                nk6Var2.getClass();
                ArrayList arrayList7 = new ArrayList();
                try {
                    i2 = nk6Var2.e ? 10 : 5;
                    fromLocationName = new Geocoder(a.b, locale2).getFromLocationName(str6, 5);
                    fromLocationName2 = nk6Var2.d ? new Geocoder(a.b, locale3).getFromLocationName(str6, 5) : null;
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    i3 = 0;
                } catch (Exception unused) {
                }
                while (i3 < fromLocationName.size()) {
                    Address address4 = fromLocationName.get(i3);
                    if (fromLocationName2 != null) {
                        b = b8;
                        if (i3 < fromLocationName2.size()) {
                            address = fromLocationName2.get(i3);
                            if (address4.hasLatitude() || !address4.hasLongitude()) {
                                locale = locale2;
                                str3 = str;
                                list = fromLocationName2;
                                b2 = b9;
                                list2 = fromLocationName;
                                nk6Var = nk6Var2;
                                i = i12;
                                str2 = str6;
                                i4 = i3;
                            } else {
                                b2 = b9;
                                list2 = fromLocationName;
                                double latitude = address4.getLatitude();
                                double longitude = address4.getLongitude();
                                StringBuilder sb3 = new StringBuilder();
                                locale = locale2;
                                StringBuilder sb4 = new StringBuilder();
                                str3 = str;
                                StringBuilder sb5 = new StringBuilder();
                                String locality = address4.getLocality();
                                if (TextUtils.isEmpty(locality)) {
                                    locality = address4.getAdminArea();
                                }
                                list = fromLocationName2;
                                String str7 = locality;
                                if (address != null && TextUtils.isEmpty(address.getLocality())) {
                                    address.getAdminArea();
                                }
                                Address address5 = address;
                                String thoroughfare = address4.getThoroughfare();
                                i = i12;
                                if (TextUtils.isEmpty(thoroughfare)) {
                                    str2 = str6;
                                } else {
                                    str2 = str6;
                                    try {
                                    } catch (Exception unused2) {
                                        nk6Var = nk6Var2;
                                    }
                                    if (!TextUtils.equals(thoroughfare, address4.getAdminArea())) {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(thoroughfare);
                                        b3 = 0;
                                        if (TextUtils.isEmpty(str7)) {
                                            b4 = b2;
                                        } else {
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str7);
                                            if (sb5 != null) {
                                                if (sb5.length() > 0) {
                                                    sb5.append(", ");
                                                }
                                                sb5.append(str7);
                                            }
                                            b4 = 0;
                                        }
                                        StringBuilder sb6 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                            b5 = b3;
                                            b6 = b4;
                                            i4 = i3;
                                        } else {
                                            b5 = b3;
                                            b6 = b4;
                                            if ("US".equals(address4.getCountryCode()) || "AE".equals(address4.getCountryCode()) || ("GB".equals(address4.getCountryCode()) && "en".equals(locale.getLanguage()))) {
                                                String[] split = countryName.split(" ");
                                                int length2 = split.length;
                                                i4 = i3;
                                                str4 = str3;
                                                int i13 = 0;
                                                while (i13 < length2) {
                                                    int i14 = i13;
                                                    String str8 = split[i14];
                                                    if (str8.length() > 0) {
                                                        i5 = length2;
                                                        str4 = str4 + str8.charAt(0);
                                                    } else {
                                                        i5 = length2;
                                                    }
                                                    i13 = i14 + 1;
                                                    length2 = i5;
                                                }
                                            } else {
                                                i4 = i3;
                                                str4 = countryName;
                                            }
                                            if (sb4.length() > 0) {
                                                sb4.append(", ");
                                            }
                                            sb4.append(str4);
                                            if (sb3.length() > 0) {
                                                sb3.append(", ");
                                            }
                                            sb3.append(countryName);
                                        }
                                        if (nk6Var2.e) {
                                            StringBuilder sb7 = new StringBuilder();
                                            try {
                                                String addressLine = address4.getAddressLine(0);
                                                if (!TextUtils.isEmpty(addressLine)) {
                                                    sb7.append(addressLine);
                                                }
                                            } catch (Exception unused3) {
                                            }
                                            if (sb7.length() > 0) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                                                l3c l3cVar = new l3c();
                                                tL_messageMediaVenue.geo = l3cVar;
                                                l3cVar.lat = latitude;
                                                l3cVar._long = longitude;
                                                tL_messageMediaVenue.query_id = -1L;
                                                tL_messageMediaVenue.title = sb7.toString();
                                                tL_messageMediaVenue.icon = "pin";
                                                tL_messageMediaVenue.address = fj6.M0(2131747134, null);
                                                arrayList7.add(tL_messageMediaVenue);
                                            }
                                            nk6Var = nk6Var2;
                                        } else {
                                            if (sb6 == null || sb6.length() <= 0) {
                                                sb = sb3;
                                                nk6Var = nk6Var2;
                                                sb2 = sb4;
                                                address2 = address4;
                                            } else {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = new TLRPC.TL_messageMediaVenue();
                                                sb = sb3;
                                                l3c l3cVar2 = new l3c();
                                                tL_messageMediaVenue2.geo = l3cVar2;
                                                l3cVar2.lat = latitude;
                                                l3cVar2._long = longitude;
                                                nk6Var = nk6Var2;
                                                try {
                                                    tL_messageMediaVenue2.query_id = -1L;
                                                    tL_messageMediaVenue2.title = sb6.toString();
                                                    tL_messageMediaVenue2.icon = "pin";
                                                    tL_messageMediaVenue2.address = b5 != 0 ? fj6.M0(2131747127, null) : fj6.M0(2131746992, null);
                                                } catch (Exception unused4) {
                                                }
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue2.geoAddress = tL_geoPointAddress;
                                                    tL_geoPointAddress.country_iso2 = address5.getCountryCode();
                                                    String locality2 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality2)) {
                                                        locality2 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea = address5.getAdminArea();
                                                    StringBuilder sb8 = new StringBuilder();
                                                    if (TextUtils.isEmpty(adminArea)) {
                                                        sb2 = sb4;
                                                        address2 = address4;
                                                    } else {
                                                        sb2 = sb4;
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress2 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress2.state = adminArea;
                                                        address2 = address4;
                                                        tL_geoPointAddress2.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality2)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress3 = tL_messageMediaVenue2.geoAddress;
                                                        tL_geoPointAddress3.city = locality2;
                                                        tL_geoPointAddress3.flags |= 2;
                                                    }
                                                    if (b5 == 0) {
                                                        String thoroughfare2 = (TextUtils.equals(address5.getThoroughfare(), str7) || TextUtils.equals(address5.getThoroughfare(), address5.getCountryName())) ? null : address5.getThoroughfare();
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getSubLocality(), str7) && !TextUtils.equals(address5.getSubLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getSubLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) && !TextUtils.equals(address5.getLocality(), str7) && !TextUtils.equals(address5.getLocality(), address5.getCountryName())) {
                                                            thoroughfare2 = address5.getLocality();
                                                        }
                                                        if (TextUtils.isEmpty(thoroughfare2) || TextUtils.equals(thoroughfare2, adminArea) || TextUtils.equals(thoroughfare2, address5.getCountryName())) {
                                                            sb8 = null;
                                                        } else {
                                                            if (sb8.length() > 0) {
                                                                sb8.append(", ");
                                                            }
                                                            sb8.append(thoroughfare2);
                                                        }
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            int i15 = 0;
                                                            while (true) {
                                                                String[] strArr = zk6.T;
                                                                if (i15 < 19) {
                                                                    if (strArr[i15].equalsIgnoreCase(sb8.toString())) {
                                                                        b7 = b2;
                                                                    } else {
                                                                        i15++;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        b7 = 0;
                                                        if (!TextUtils.isEmpty(sb8)) {
                                                            TL_stories.TL_geoPointAddress tL_geoPointAddress4 = tL_messageMediaVenue2.geoAddress;
                                                            tL_geoPointAddress4.flags |= 4;
                                                            tL_geoPointAddress4.street = sb8.toString();
                                                        }
                                                        if (b7 == 0) {
                                                            arrayList7.add(tL_messageMediaVenue2);
                                                            if (arrayList7.size() >= i2) {
                                                                nm.h3(new ww6((Object) nk6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    sb2 = sb4;
                                                    address2 = address4;
                                                }
                                                b7 = 0;
                                                if (b7 == 0) {
                                                }
                                            }
                                            if (b6 == 0 && !hashSet2.contains(sb2.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue3 = new TLRPC.TL_messageMediaVenue();
                                                l3c l3cVar3 = new l3c();
                                                tL_messageMediaVenue3.geo = l3cVar3;
                                                l3cVar3.lat = latitude;
                                                l3cVar3._long = longitude;
                                                tL_messageMediaVenue3.query_id = -1L;
                                                tL_messageMediaVenue3.title = sb2.toString();
                                                tL_messageMediaVenue3.icon = "city";
                                                tL_messageMediaVenue3.emoji = zk6.b(address2.getCountryCode());
                                                hashSet2.add(tL_messageMediaVenue3.title);
                                                tL_messageMediaVenue3.address = fj6.M0(2131747127, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress5 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue3.geoAddress = tL_geoPointAddress5;
                                                    tL_geoPointAddress5.country_iso2 = address5.getCountryCode();
                                                    String locality3 = address5.getLocality();
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getAdminArea();
                                                    }
                                                    if (TextUtils.isEmpty(locality3)) {
                                                        locality3 = address5.getSubAdminArea();
                                                    }
                                                    String adminArea2 = address5.getAdminArea();
                                                    if (!TextUtils.isEmpty(adminArea2)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress6 = tL_messageMediaVenue3.geoAddress;
                                                        tL_geoPointAddress6.state = adminArea2;
                                                        tL_geoPointAddress6.flags |= 1;
                                                    }
                                                    if (!TextUtils.isEmpty(locality3)) {
                                                        TL_stories.TL_geoPointAddress tL_geoPointAddress7 = tL_messageMediaVenue3.geoAddress;
                                                        tL_geoPointAddress7.city = locality3;
                                                        tL_geoPointAddress7.flags |= 2;
                                                    }
                                                }
                                                arrayList7.add(tL_messageMediaVenue3);
                                                if (arrayList7.size() >= i2) {
                                                    nm.h3(new ww6((Object) nk6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                            if (sb.length() > 0 && !hashSet.contains(sb.toString())) {
                                                TLRPC.TL_messageMediaVenue tL_messageMediaVenue4 = new TLRPC.TL_messageMediaVenue();
                                                l3c l3cVar4 = new l3c();
                                                tL_messageMediaVenue4.geo = l3cVar4;
                                                l3cVar4.lat = latitude;
                                                l3cVar4._long = longitude;
                                                tL_messageMediaVenue4.query_id = -1L;
                                                tL_messageMediaVenue4.title = sb.toString();
                                                tL_messageMediaVenue4.icon = "country";
                                                tL_messageMediaVenue4.emoji = zk6.b(address2.getCountryCode());
                                                hashSet.add(tL_messageMediaVenue4.title);
                                                tL_messageMediaVenue4.address = fj6.M0(2131751677, null);
                                                if (address5 != null) {
                                                    TL_stories.TL_geoPointAddress tL_geoPointAddress8 = new TL_stories.TL_geoPointAddress();
                                                    tL_messageMediaVenue4.geoAddress = tL_geoPointAddress8;
                                                    tL_geoPointAddress8.country_iso2 = address5.getCountryCode();
                                                }
                                                arrayList7.add(tL_messageMediaVenue4);
                                                if (arrayList7.size() >= i2) {
                                                    nm.h3(new ww6((Object) nk6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                                                }
                                            }
                                        }
                                    }
                                }
                                String subLocality = address4.getSubLocality();
                                if (TextUtils.isEmpty(subLocality)) {
                                    String locality4 = address4.getLocality();
                                    if (TextUtils.isEmpty(locality4) || TextUtils.equals(locality4, str7)) {
                                        b3 = b2;
                                        sb5 = null;
                                        if (TextUtils.isEmpty(str7)) {
                                        }
                                        StringBuilder sb62 = sb5;
                                        countryName = address4.getCountryName();
                                        if (TextUtils.isEmpty(countryName)) {
                                        }
                                        if (nk6Var2.e) {
                                        }
                                    } else {
                                        if (sb5.length() > 0) {
                                            sb5.append(", ");
                                        }
                                        sb5.append(locality4);
                                    }
                                } else {
                                    if (sb5.length() > 0) {
                                        sb5.append(", ");
                                    }
                                    sb5.append(subLocality);
                                }
                                b3 = 0;
                                if (TextUtils.isEmpty(str7)) {
                                }
                                StringBuilder sb622 = sb5;
                                countryName = address4.getCountryName();
                                if (TextUtils.isEmpty(countryName)) {
                                }
                                if (nk6Var2.e) {
                                }
                            }
                            i3 = i4 + 1;
                            fromLocationName = list2;
                            b8 = b;
                            b9 = b2;
                            locale2 = locale;
                            str = str3;
                            fromLocationName2 = list;
                            str6 = str2;
                            i12 = i;
                            nk6Var2 = nk6Var;
                            address3 = null;
                        }
                    } else {
                        b = b8;
                    }
                    address = address3;
                    if (address4.hasLatitude()) {
                    }
                    locale = locale2;
                    str3 = str;
                    list = fromLocationName2;
                    b2 = b9;
                    list2 = fromLocationName;
                    nk6Var = nk6Var2;
                    i = i12;
                    str2 = str6;
                    i4 = i3;
                    i3 = i4 + 1;
                    fromLocationName = list2;
                    b8 = b;
                    b9 = b2;
                    locale2 = locale;
                    str = str3;
                    fromLocationName2 = list;
                    str6 = str2;
                    i12 = i;
                    nk6Var2 = nk6Var;
                    address3 = null;
                }
                nk6Var = nk6Var2;
                i = i12;
                str2 = str6;
                nm.h3(new ww6((Object) nk6Var, i, (Object) str2, (Object) arrayList7, (byte) 5));
                break;
            case 6:
                TLObject tLObject = (TLObject) this.c;
                int i16 = this.b;
                HashSet hashSet3 = (HashSet) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                e eVar3 = (e) this.f;
                if (tLObject instanceof y1d) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(i16).o4(y1dVar.users, false);
                    mk7.w1(i16).h4(y1dVar.chats, false);
                    ArrayList A0 = mk7.A0(y1dVar, ayc.class);
                    int size2 = A0.size();
                    r3c r3cVar = null;
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj2 = A0.get(i17);
                        i17++;
                        r3cVar = ((ayc) obj2).call;
                    }
                    if (LaunchActivity.N1 != null && r3cVar != null) {
                        z6c z6cVar = new z6c();
                        z6cVar.id = r3cVar.id;
                        z6cVar.access_hash = r3cVar.access_hash;
                        ulf.g(LaunchActivity.N1, i16, z6cVar, false, r3cVar, hashSet3);
                        break;
                    }
                } else if (tLObject instanceof ijd) {
                    ijd ijdVar = (ijd) tLObject;
                    mk7.w1(i16).o4(ijdVar.users, false);
                    mk7.w1(i16).h4(ijdVar.chats, false);
                    if (LaunchActivity.N1 != null) {
                        z6c z6cVar2 = new z6c();
                        r3c r3cVar2 = ijdVar.call;
                        z6cVar2.id = r3cVar2.id;
                        z6cVar2.access_hash = r3cVar2.access_hash;
                        ulf.g(LaunchActivity.N1, i16, z6cVar2, false, r3cVar2, hashSet3);
                        break;
                    }
                } else if (tL_error != null) {
                    v41.b0(eVar3).g0(tL_error, false);
                    break;
                }
                break;
            case 7:
                long[] jArr = (long[]) this.c;
                int i18 = this.b;
                cg0 cg0Var = (cg0) this.d;
                cg0 cg0Var2 = (cg0) this.e;
                TextView textView = (TextView) this.f;
                if (jArr[0] >= 0) {
                    k2d b22 = mk7.w1(i18).b2(Long.valueOf(jArr[0]));
                    sd0 sd0Var = new sd0((ule) null);
                    sd0Var.p(b22);
                    cg0Var.g(b22, sd0Var);
                } else {
                    bxb O0 = mk7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    sd0 sd0Var2 = new sd0((ule) null);
                    sd0Var2.o(O0);
                    cg0Var.g(O0, sd0Var2);
                }
                if (jArr[0] >= 0) {
                    k2d b23 = mk7.w1(i18).b2(Long.valueOf(jArr[0]));
                    if (cg0Var2 != null) {
                        sd0 sd0Var3 = new sd0((ule) null);
                        sd0Var3.p(b23);
                        cg0Var2.g(b23, sd0Var3);
                    }
                    if (textView != null) {
                        textView.setText(faf.r(b23));
                        break;
                    }
                } else {
                    bxb O02 = mk7.w1(i18).O0(Long.valueOf(-jArr[0]));
                    if (cg0Var2 != null) {
                        sd0 sd0Var4 = new sd0((ule) null);
                        sd0Var4.o(O02);
                        cg0Var2.g(O02, sd0Var4);
                    }
                    if (textView != null) {
                        textView.setText(O02 != null ? O02.title : "");
                        break;
                    }
                }
                break;
            case 8:
                ((yv1) this.c).L9(this.b, (Boolean) this.d, (d5d) this.e, (o3e) this.f);
                break;
            case 9:
                kv1 kv1Var = (kv1) this.c;
                nr1 nr1Var = (nr1) this.d;
                nr1Var.b = kv1Var.a.getMessagesController().s0(-((bxb) this.e).id, this.b, new d57((Object) kv1Var, (Object) nr1Var, this.f, (byte) 22));
                break;
            case 10:
                kv1 kv1Var2 = (kv1) this.c;
                int i19 = this.b;
                dc7 dc7Var = (dc7) this.d;
                Integer num = (Integer) this.e;
                byte[] bArr = (byte[]) this.f;
                yv1 yv1Var = kv1Var2.a;
                yv1Var.Eb(i19, dc7Var.j1(), true, dc7.E0(dc7Var.k) == yv1Var.i7 ? 1 : 0, true, 0, num, bArr, new yu1(kv1Var2, dc7Var, b9));
                break;
            case 11:
                ((yh3) this.c).W0((TLObject) this.d, (g8c) this.e, this.b, (int[]) this.f);
                break;
            case 12:
                final yo3 yo3Var = (yo3) this.c;
                int i20 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ?? r9 = yo3Var.n0;
                ?? r10 = yo3Var.z0;
                int i21 = yo3Var.w0;
                yo3Var.H0--;
                if (i20 == yo3Var.h0) {
                    yo3Var.j0 = i20;
                    if (yo3Var.i0 != i20) {
                        r9.b();
                    }
                    if (yo3Var.k0 != i20) {
                        yo3Var.M.clear();
                    }
                    yo3Var.R = true;
                    int i22 = 0;
                    while (i22 < arrayList8.size()) {
                        if (!yo3Var.F(arrayList8.get(i22))) {
                            arrayList8.remove(i22);
                            i22--;
                        }
                        i22++;
                    }
                    int size3 = r10.size();
                    int i23 = 0;
                    while (i23 < arrayList8.size()) {
                        final Object obj3 = arrayList8.get(i23);
                        if (obj3 instanceof k2d) {
                            k2d k2dVar = (k2d) obj3;
                            mk7.w1(i21).n4(k2dVar, true, z3);
                            j = k2dVar.id;
                        } else if (obj3 instanceof bxb) {
                            bxb bxbVar2 = (bxb) obj3;
                            mk7.w1(i21).f4(bxbVar2, true);
                            j = -bxbVar2.id;
                        } else {
                            if (obj3 instanceof TLRPC.EncryptedChat) {
                                mk7.w1(i21).k4((TLRPC.EncryptedChat) obj3, true);
                            }
                            j = j3;
                        }
                        long j4 = j3;
                        if (j == j3 || ((g0c) mk7.w1(i21).W.f(j)) != null) {
                            z2 = z3;
                            j2 = j;
                        } else {
                            cn7 c0 = cn7.c0(i21);
                            z2 = z3;
                            j2 = j;
                            c0.a.b(new bm7(c0, j2, new vm7() { // from class: po3
                                @Override // vm7
                                public final void a(int i24) {
                                    int i25 = yo3.this.w0;
                                    if (i24 != -1) {
                                        q0c q0cVar = new q0c();
                                        long j5 = j;
                                        q0cVar.id = j5;
                                        if (i24 != 0) {
                                            q0cVar.folder_id = i24;
                                        }
                                        Object obj4 = obj3;
                                        if (obj4 instanceof bxb) {
                                            q0cVar.flags = qe2.T((bxb) obj4) ? 1 : 0;
                                        }
                                        mk7.w1(i25).W.k(j5, q0cVar);
                                        mk7.w1(i25).y.add(q0cVar);
                                        mk7.w1(i25).m5(null);
                                    }
                                }
                            }, (byte) 1));
                        }
                        if (yo3Var.R() && !(obj3 instanceof TLRPC.EncryptedChat)) {
                            el3 el3Var = yo3Var.Y;
                            ?? r4 = z2;
                            char c = (el3Var == null || el3Var.a() != j2) ? z2 : 1;
                            while (true) {
                                if (c != 0) {
                                    arrayList8.remove(i23);
                                    arrayList9.remove(i23);
                                    i23--;
                                } else if (r4 < size3) {
                                    xo3 xo3Var = (xo3) r10.get(r4);
                                    if (xo3Var != null && xo3Var.c == j2) {
                                        c = 1;
                                    }
                                    c = c;
                                    r4++;
                                }
                            }
                        }
                        i23++;
                        j3 = j4;
                        z3 = z2;
                    }
                    boolean z5 = z3;
                    mk7.w1(i21).o4(arrayList10, true);
                    yo3Var.s = arrayList8;
                    yo3Var.K = arrayList9;
                    r9.f(arrayList8, r10);
                    yo3Var.f();
                    el3 el3Var2 = yo3Var.Y;
                    if (el3Var2 != null) {
                        el3Var2.e(yo3Var.H0 > 0 ? true : z5, true);
                        yo3Var.Y.c();
                        break;
                    }
                }
                break;
            case 13:
                int i24 = this.b;
                int[] iArr2 = (int[]) this.c;
                br3 br3Var = (br3) this.d;
                pg4 pg4Var = (pg4) this.e;
                TLRPC.Document document = (TLRPC.Document) this.f;
                ex7 f = ex7.f(i24);
                for (int i25 = 0; i25 < 3; i25++) {
                    f.a(br3Var, iArr2[i25]);
                }
                pg4Var.a0(document, "speech_model", 3, 1);
                break;
            case 14:
                a();
                break;
            case 15:
                b();
                break;
            case 16:
                x45 x45Var = (x45) this.c;
                Context context = (Context) this.d;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                ubf ubfVar = (ubf) this.f;
                long j5 = x45Var.V1;
                c45 c45Var = new c45(x45Var, ubfVar, b8);
                boolean z6 = starGift.limited;
                new h45(x45Var, context, i26, starGift, j5, c45Var, z6 && (t0cVar2 = x45Var.U1) != null && t0cVar2.disallow_limited_stargifts, z6 && (t0cVar = x45Var.U1) != null && t0cVar.disallow_unique_stargifts).show();
                break;
            case 17:
                c();
                break;
            case 18:
                d();
                break;
            case 19:
                e();
                break;
            case 20:
                ((dd6) this.c).w((String) this.d, this.b + 1, (String) this.e, (String) this.f);
                break;
            case 21:
                uo6 uo6Var = (uo6) this.c;
                String str9 = (String) this.d;
                String str10 = (String) this.e;
                String str11 = (String) this.f;
                int i27 = this.b;
                ArrayList arrayList11 = new ArrayList();
                r75 r75Var = new r75();
                r75Var.b = "inapp";
                r75Var.a = str9;
                arrayList11.add(r75Var.a());
                ug4.b("LoginBilling querying \"" + str9 + "\" product");
                ck0.h().o(arrayList11, new wh(uo6Var, str9, str10, str11, i27));
                break;
            case 22:
                r77 r77Var = (r77) this.c;
                Pair pair = (Pair) this.d;
                r77Var.b.i.O(((Integer) pair.first).intValue(), (h77) pair.second, (ih6) this.e, (y07) this.f, this.b);
                break;
            case 23:
                f();
                break;
            case 24:
                g();
                break;
            case 25:
                h();
                break;
            case 26:
                i();
                break;
            case 27:
                j();
                break;
            case 28:
                k();
                break;
            default:
                w61 w61Var = (w61) this.c;
                dz0[] dz0VarArr = (dz0[]) this.d;
                int i28 = this.b;
                TLObject tLObject2 = (TLObject) this.e;
                String str12 = (String) this.f;
                w61Var.setLoading(false);
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                h7b.v(i28, false).P();
                e T = LaunchActivity.T();
                if (T != null) {
                    v41.b0(T).V(Collections.singletonList(tLObject2), fj6.M0(2131744399, null), nm.X2(fj6.a0(null, null, 2131744398, str12)), null).k(false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xe7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ xe7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ xe7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ xe7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
