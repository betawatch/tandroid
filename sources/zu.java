// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SSLCertificateVerifier;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu implements te, xj3, qk, OnFailureListener, jd3, et7, rt6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, bg7, rjf, uj0, vu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // xj3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rt6
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                ut6 ut6Var = (ut6) obj4;
                st6 st6Var = (st6) obj3;
                tt6 tt6Var = (tt6) obj2;
                xjf xjfVar = (xjf) obj;
                HashMap hashMap = ut6Var.V1;
                if (hashMap.containsKey(st6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        qt6 qt6Var = (qt6) obj5;
                        if (!TextUtils.isEmpty(qt6Var.a) && !qt6Var.a.startsWith("animated_")) {
                            sb.append(qt6Var.a);
                        }
                    }
                    wee weeVar = new wee();
                    weeVar.lang_code = new ArrayList<>();
                    boolean z = st6Var.a;
                    String str2 = st6Var.b;
                    weeVar.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        weeVar.lang_code.add(str2);
                    }
                    weeVar.emoticon = sb.toString();
                    weeVar.q = st6Var.c;
                    weeVar.limit = 100;
                    weeVar.offset = tt6Var == null ? 0 : tt6Var.b.intValue();
                    hashMap.put(st6Var, Integer.valueOf(ut6Var.getConnectionsManager().sendRequestTyped(weeVar, new mc(objArr == true ? 1 : 0), new pv0((Object) ut6Var, (Object) st6Var, (Object) tt6Var, (Object) xjfVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                gld G0 = rd7.w1(((d1a) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((qt6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = lw3.c(((qt6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    sfb sfbVar = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(sfbVar.id)) && (sfbVar.emoticon.contains(c) || c.contains(sfbVar.emoticon))) {
                                        (sfbVar.effect_animation_id == 0 ? arrayList2 : arrayList3).add(a69.d(sfbVar));
                                        hashSet.add(Long.valueOf(sfbVar.id));
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                runnable.run();
                break;
            default:
                HashMap hashMap2 = (HashMap) obj4;
                HashMap hashMap3 = (HashMap) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                Runnable runnable2 = (Runnable) obj;
                int size2 = arrayList.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    String str3 = ((qt6) arrayList.get(i4)).a;
                    ArrayList arrayList5 = (ArrayList) hashMap2.get(str3);
                    if (arrayList5 != null && !arrayList5.isEmpty() && !hashMap3.containsKey(arrayList5)) {
                        hashMap3.put(arrayList5, str3);
                        arrayList4.add(arrayList5);
                    }
                }
                runnable2.run();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        PeerConnection lambda$createPeerConnectionInternal$0;
        lambda$createPeerConnectionInternal$0 = PeerConnectionFactory.lambda$createPeerConnectionInternal$0((PeerConnection.Observer) this.b, (PeerConnection.RTCConfiguration) this.c, (MediaConstraints) this.d, (SSLCertificateVerifier) this.e, j);
        return lambda$createPeerConnectionInternal$0;
    }

    @Override // uj0
    public final void d(yj0 yj0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                pm.h3(new ct9((nva) obj4, list, (de2) obj3, (y5c) obj2, yj0Var, (Activity) obj, (byte) 10));
                break;
            default:
                pm.h3(new jua(list, (qjf) obj4, (z5c) obj3, (myc) obj2, (Activity) obj));
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // jd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final da9 e(int i, l8f l8fVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        int i8;
        l8f l8fVar2 = l8fVar;
        hd3 hd3Var = (hd3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i9 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = hd3Var.i;
            i3 = hd3Var.j;
        }
        boolean z = hd3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < l8fVar2.a; i11++) {
                wo4 wo4Var = l8fVar2.d[i11];
                int i12 = wo4Var.A;
                int i13 = wo4Var.B;
                if (i12 > 0 && i13 > 0) {
                    if (z) {
                        if ((i12 > i13) != (i2 > i3)) {
                            i6 = i3;
                            i5 = i2;
                            int i14 = i12 * i5;
                            int i15 = i13 * i6;
                            point = i14 < i15 ? new Point(i6, ojf.g(i15, i12)) : new Point(ojf.g(i14, i13), i5);
                            i7 = wo4Var.A;
                            i8 = i7 * i13;
                            if (i7 >= ((int) (point.x * 0.98f)) && i13 >= ((int) (point.y * 0.98f)) && i8 < i10) {
                                i10 = i8;
                            }
                        }
                    }
                    i5 = i3;
                    i6 = i2;
                    int i142 = i12 * i5;
                    int i152 = i13 * i6;
                    if (i142 < i152) {
                    }
                    i7 = wo4Var.A;
                    i8 = i7 * i13;
                    if (i7 >= ((int) (point.x * 0.98f))) {
                        i10 = i8;
                    }
                }
            }
            i4 = i10;
        }
        vp5 p = xp5.p();
        int i16 = 0;
        while (i16 < l8fVar2.a) {
            int b = l8fVar2.d[i16].b();
            p.c(new ld3(i, l8fVar2, i16, hd3Var, iArr[i16], str, i9, i4 == Integer.MAX_VALUE || (b != -1 && b <= i4)));
            i16++;
            l8fVar2 = l8fVar;
        }
        return p.g();
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        vb5 vb5Var = (vb5) this.b;
        gt7 gt7Var2 = (gt7) this.c;
        qa5 qa5Var = (qa5) this.d;
        ra5 ra5Var = (ra5) this.e;
        try {
            vb5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        sk.g(vb5Var.L1, vb5Var.K1, 0L, 604800L, 2, gt7Var2, qa5Var, ra5Var);
    }

    @Override // rjf
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        ave aveVar = (ave) this.d;
        rqe rqeVar = (rqe) this.e;
        Float f = (Float) obj;
        LinearLayout j = s98.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, f2i.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, f2i.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, f2i.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(pm.r1("fonts/num.otf"));
        fwe.X(textView, eve.d5, aveVar);
        StringBuilder sb = new StringBuilder("x");
        float floatValue = f.floatValue();
        Object obj2 = f;
        if (floatValue <= 0.0f) {
            obj2 = "0";
        }
        sb.append(obj2);
        textView.setText(sb.toString());
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        j.addView(textView, f2i.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new oqe(rqeVar, j, false);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(final Exception exc) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 9:
                final w03 w03Var = (w03) obj3;
                final Executor executor = (Executor) obj2;
                final l13 l13Var = (l13) obj;
                exc.getClass();
                ls4 ls4Var = new ls4(w03Var, exc, executor, l13Var) { // from class: t03
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ l13 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = l13Var;
                    }

                    @Override // ls4
                    public final Object invoke() {
                        Object b03Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof pp) {
                            int statusCode = ((pp) exc2).getStatusCode();
                            if (statusCode == 16) {
                                b03Var = new a03(exc2.getMessage());
                            } else if (statusCode == 17) {
                                b03Var = new b03("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                b03Var = new f03(exc2.getMessage());
                            } else if (v13.b.contains(Integer.valueOf(statusCode))) {
                                b03Var = new e03(exc2.getMessage());
                            } else {
                                b03Var = new b03("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof ehf) {
                            b03Var = new b03("API is unsupported", (byte) 3);
                        } else {
                            b03Var = new b03("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new mu2(this.c, b03Var, (byte) 13));
                        return egf.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!j23.a((CancellationSignal) obj4)) {
                    ls4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (l13) obj, exc);
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 19;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((l) obj4).P((String) obj3, (String) obj2, (fv) obj);
                break;
            case 4:
                ((ku1) obj4).w9((w8d) obj3, (AtomicBoolean) obj2, (efb) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.I1;
                xm7 xm7Var = new xm7((e) obj, (LaunchActivity) obj4);
                xm7Var.D0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    vx7 vx7Var = xm7Var.l1;
                    if (vx7Var != null) {
                        vx7Var.getEditText().setText(str3);
                    } else {
                        xm7Var.C1 = str3;
                    }
                    vx7 vx7Var2 = xm7Var.m1;
                    if (vx7Var2 != null) {
                        vx7Var2.getEditText().setText(str4);
                    } else {
                        xm7Var.D1 = str4;
                    }
                }
                xm7Var.show();
                break;
            case 14:
                ((pj6) obj4).M1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationsController().h0(notificationsCustomSettingsActivity.s);
                break;
            case 27:
                n6f n6fVar = (n6f) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                n6fVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                n6fVar.h1(true, false);
                d41.b0(n6fVar).U(md6.J0(hashSet.size(), "TopicsDeleted"), false, new bp4(n6fVar, (byte) 4), new r2b(n6fVar, (ArrayList) obj2, (Runnable) obj, b2)).j();
                n6fVar.L0();
                bfVar.dismiss();
                break;
            default:
                f2g f2gVar = (f2g) obj4;
                gg2 gg2Var = (gg2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (gg2Var.isEnabled()) {
                    boolean b5 = gg2Var.b();
                    gg2Var.setEnabled(false);
                    o11 h = bfVar.h(i, true, true);
                    h.d();
                    if (!b5) {
                        cVar.H(false, true, false, new a2g(f2gVar, h, cVar, b3));
                        break;
                    } else if (cVar.C() >= l.longValue()) {
                        a2g a2gVar = new a2g(f2gVar, h, cVar, b4);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new de2(cVar, a2gVar, b2));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f2gVar.getResourceProvider(), f2gVar.getParentActivity());
                        String M0 = md6.M0(2131742409, null);
                        bf bfVar2 = alertDialog$Builder.a;
                        bfVar2.V = M0;
                        bfVar2.X = md6.V(null, null, 2131742213, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        byte b6 = 7;
                        alertDialog$Builder.g(md6.M0(2131742407, null), new d7a(b6));
                        alertDialog$Builder.j(md6.M0(2131742251, null), new epf(f2gVar, b6));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        qre qreVar = (qre) this.b;
        LinearLayout linearLayout = (LinearLayout) this.c;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        View view2 = (View) this.e;
        wr5 J0 = pm.J0(mbgVar, false);
        int M = pm.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = qreVar.d;
        int M2 = pm.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = pm.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        linearLayout.setPadding(pm.M(16.0f) + i3, pm.M(16.0f), pm.M(16.0f) + i5, pm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        view2.setLayoutParams(layoutParams);
        return mbg.b;
    }

    @Override // bg7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                m1a m1aVar = (m1a) obj4;
                w8d w8dVar = (w8d) obj3;
                yyb yybVar = (yyb) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    m1aVar.R1 = rd7.w1(m1aVar.a).O0(Long.valueOf(j));
                    m1aVar.U0(w8dVar, yybVar, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                u6a u6aVar = (u6a) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                q26 q26Var = (q26) obj;
                if (j == 0) {
                    q26Var.run(0L);
                    break;
                } else {
                    u6aVar.P(-j, uri, arrayList, q26Var);
                    break;
                }
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        long j;
        long j2;
        rsb rsbVar;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 1:
                d40 d40Var = (d40) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                rsb rsbVar2 = (rsb) obj3;
                n57 n57Var = (n57) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((gg7) arrayList.get(0)).a != yhf.h(d40Var.a).e() && charSequence == null && arrayList2 != null) {
                        gg7 gg7Var = (gg7) arrayList.get(0);
                        long j3 = gg7Var.a;
                        Bundle m = sr2.m("scrollToTopOnResume", true);
                        if (pth.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (pth.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        ku1 ku1Var = new ku1(m);
                        if (gg7Var.b != 0) {
                            dp4.a(ku1Var, gg7Var);
                        }
                        if (!d40Var.y2.v0(ku1Var, true, false)) {
                            dk3Var.finishFragment();
                            break;
                        } else {
                            ku1Var.tc(arrayList2);
                            if (gg7Var.b != 0) {
                                dk3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((gg7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        u6a.B(d40Var.a).q0(s6a.f(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = d40Var.a;
                    if (arrayList2 != null) {
                        u6a.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        rsbVar = rsbVar2;
                    } else {
                        rsbVar = rsbVar2;
                        u6a.B(i4).q0(s6a.c(rsbVar, null, n57Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, d40Var.o2, false));
                    }
                    i3++;
                    rsbVar2 = rsbVar;
                }
                dk3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    d41.b0(R).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((gg7) arrayList.get(0)).a == yhf.h(d40Var.a).e()) ? md6.M0(2131750378, null) : (arrayList.size() != 1 || ((gg7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((gg7) arrayList.get(0)).a >= j) ? md6.H(',', "FwdMessageToManyChats", arrayList.size()) : md6.a0(null, null, 2131750382, pth.s(((gg7) arrayList.get(0)).a)) : md6.a0(null, null, 2131750377, pth.s(((gg7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                w8d w8dVar = (w8d) obj3;
                String str = (String) obj2;
                xx7 xx7Var = (xx7) obj;
                xx0 xx0Var = (xx0) ((mi4) obj4).e;
                long j5 = ((gg7) arrayList.get(0)).a;
                Bundle m2 = sr2.m("scrollToTopOnResume", true);
                if (pth.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (pth.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + hif.p(w8dVar) + " " + str);
                Activity activity = xx0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (rd7.w1(xx0Var.L).C(m2, lastFragment, null, null)) {
                        xx7Var.dismiss();
                        xx0Var.h0 = true;
                        pm.r(xx0Var.y0);
                        xx0Var.H.f();
                        jq7.f(xx0Var.L).n(xx0Var, jq7.B1);
                        jq7.e().n(xx0Var, jq7.w4);
                        jq7.f(xx0Var.L).n(xx0Var, jq7.Q3);
                        if (!xx0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            xx0Var.U0 = true;
                        }
                        em5 em5Var = new em5(new ku1(m2));
                        em5Var.b = true;
                        lastFragment.presentFragment(em5Var);
                        break;
                    }
                }
                break;
            default:
                w8d w8dVar2 = (w8d) obj3;
                String str2 = (String) obj2;
                xx7 xx7Var2 = (xx7) obj;
                f12 f12Var = (f12) ((w80) obj4).e;
                long j6 = ((gg7) arrayList.get(0)).a;
                Bundle m3 = sr2.m("scrollToTopOnResume", true);
                if (pth.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (pth.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + hif.p(w8dVar2) + " " + str2);
                e eVar = f12Var.n1;
                if (rd7.w1(f12Var.Q2).C(m3, eVar, null, null)) {
                    xx7Var2.dismiss();
                    f12Var.V(true);
                    em5 em5Var2 = new em5(new ku1(m3));
                    em5Var2.b = true;
                    eVar.presentFragment(em5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((ku1) obj3).S8((rsb) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((yv2) obj3).U((dsb) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                s62 s62Var = (s62) obj3;
                s62Var.y0.a((bfc) obj, s62Var.g0, s62Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                s62Var.d.V(true);
                break;
            case 7:
                dsb dsbVar = (dsb) obj;
                ((yv2) obj3).Q0(dsbVar != null ? dsbVar : (ghb) obj2, this.e, z, i, i2);
                break;
        }
    }

    public /* synthetic */ zu(Object obj, Object obj2, String str, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ zu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$setBitrate$38;
        lambda$setBitrate$38 = ((PeerConnection) this.b).lambda$setBitrate$38((Integer) this.c, (Integer) this.d, (Integer) this.e);
        return lambda$setBitrate$38;
    }
}
