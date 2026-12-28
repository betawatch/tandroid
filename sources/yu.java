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
import org.telegram.tgnet.TLRPC;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu implements re, tm3, ok, OnFailureListener, dg3, uy7, py6, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, rl7, x7f, bk0, c08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yu(LaunchActivity launchActivity, e eVar, String str, String str2) {
        this.a = (byte) 13;
        this.b = launchActivity;
        this.e = eVar;
        this.c = str;
        this.d = str2;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                ((yv1) obj3).S8((TLRPC.TL_document) obj2, (String) obj, this.e, z, i);
                break;
            case 4:
            case 5:
            default:
                ((ky2) obj3).x((TLRPC.Document) obj2, (String) obj, this.e, z, i, i2);
                break;
            case 6:
                o82 o82Var = (o82) obj3;
                o82Var.y0.a((TLRPC.TL_messageMediaPoll) obj, o82Var.g0, o82Var.C1, (ArrayList) obj2, z, i, ((Long) this.e).longValue());
                o82Var.d.V(true);
                break;
            case 7:
                TLRPC.Document document = (TLRPC.Document) obj;
                ((ky2) obj3).q0(document != null ? document : (frb) obj2, this.e, z, i, i2);
                break;
        }
    }

    @Override // tm3
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // py6
    public final void c(String str, ArrayList arrayList) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        Object[] objArr = 0;
        switch (b) {
            case 15:
                sy6 sy6Var = (sy6) obj4;
                qy6 qy6Var = (qy6) obj3;
                ry6 ry6Var = (ry6) obj2;
                d8f d8fVar = (d8f) obj;
                HashMap hashMap = sy6Var.V1;
                if (hashMap.containsKey(qy6Var)) {
                    StringBuilder sb = new StringBuilder();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        oy6 oy6Var = (oy6) obj5;
                        if (!TextUtils.isEmpty(oy6Var.a) && !oy6Var.a.startsWith("animated_")) {
                            sb.append(oy6Var.a);
                        }
                    }
                    s2e s2eVar = new s2e();
                    s2eVar.lang_code = new ArrayList<>();
                    boolean z = qy6Var.a;
                    String str2 = qy6Var.b;
                    s2eVar.emojis = z;
                    if (!TextUtils.isEmpty(str2)) {
                        s2eVar.lang_code.add(str2);
                    }
                    s2eVar.emoticon = sb.toString();
                    s2eVar.q = qy6Var.c;
                    s2eVar.limit = 100;
                    s2eVar.offset = ry6Var == null ? 0 : ry6Var.b.intValue();
                    hashMap.put(qy6Var, Integer.valueOf(sy6Var.getConnectionsManager().sendRequestTyped(s2eVar, new lc(objArr == true ? 1 : 0), new ew0((Object) sy6Var, (Object) qy6Var, (Object) ry6Var, (Object) d8fVar, (byte) 11))));
                    break;
                }
                break;
            case 19:
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Runnable runnable = (Runnable) obj;
                cad G0 = gj7.w1(((v9a) obj4).c0).G0();
                HashSet hashSet = new HashSet();
                if (G0 != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        try {
                            if (!((oy6) arrayList.get(i2)).a.startsWith("animated_")) {
                                String c = nz3.c(((oy6) arrayList.get(i2)).a);
                                for (int i3 = 0; i3 < G0.effects.size(); i3++) {
                                    cqb cqbVar = G0.effects.get(i3);
                                    if (!hashSet.contains(Long.valueOf(cqbVar.id)) && (cqbVar.emoticon.contains(c) || c.contains(cqbVar.emoticon))) {
                                        (cqbVar.effect_animation_id == 0 ? arrayList2 : arrayList3).add(id9.d(cqbVar));
                                        hashSet.add(Long.valueOf(cqbVar.id));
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
                    String str3 = ((oy6) arrayList.get(i4)).a;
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

    @Override // bk0
    public final void e(fk0 fk0Var, List list) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 24:
                nm.h3(new p1a((o5b) obj4, list, (jg2) obj3, (t8c) obj2, fk0Var, (Activity) obj, (byte) 10));
                break;
            default:
                nm.h3(new n4b(list, (w7f) obj4, (u8c) obj3, (uqc) obj2, (Activity) obj));
                break;
        }
    }

    @Override // uy7
    public final void f(wy7 wy7Var, int i) {
        mg5 mg5Var = (mg5) this.b;
        wy7 wy7Var2 = (wy7) this.c;
        ff5 ff5Var = (ff5) this.d;
        gf5 gf5Var = (gf5) this.e;
        try {
            mg5Var.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        qk.g(mg5Var.L1, mg5Var.K1, 0L, 604800L, 2, wy7Var2, ff5Var, gf5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    @Override // dg3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oh9 g(int i, wwe wweVar, int[] iArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Point point;
        int i7;
        int i8;
        wwe wweVar2 = wweVar;
        bg3 bg3Var = (bg3) this.b;
        String str = (String) this.c;
        int[] iArr2 = (int[]) this.d;
        Point point2 = (Point) this.e;
        int i9 = iArr2[i];
        if (point2 != null) {
            i2 = point2.x;
            i3 = point2.y;
        } else {
            i2 = bg3Var.i;
            i3 = bg3Var.j;
        }
        boolean z = bg3Var.l;
        if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
            i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < wweVar2.a; i11++) {
                dt4 dt4Var = wweVar2.d[i11];
                int i12 = dt4Var.A;
                int i13 = dt4Var.B;
                if (i12 > 0 && i13 > 0) {
                    if (z) {
                        if ((i12 > i13) != (i2 > i3)) {
                            i6 = i3;
                            i5 = i2;
                            int i14 = i12 * i5;
                            int i15 = i13 * i6;
                            point = i14 < i15 ? new Point(i6, t7f.g(i15, i12)) : new Point(t7f.g(i14, i13), i5);
                            i7 = dt4Var.A;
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
                    i7 = dt4Var.A;
                    i8 = i7 * i13;
                    if (i7 >= ((int) (point.x * 0.98f))) {
                        i10 = i8;
                    }
                }
            }
            i4 = i10;
        }
        bv5 p = dv5.p();
        int i16 = 0;
        while (i16 < wweVar2.a) {
            int b = wweVar2.d[i16].b();
            p.c(new fg3(i, wweVar2, i16, bg3Var, iArr[i16], str, i9, i4 == Integer.MAX_VALUE || (b != -1 && b <= i4)));
            i16++;
            wweVar2 = wweVar;
        }
        return p.g();
    }

    @Override // x7f
    public final Object h(Integer num, Object obj) {
        Context context = (Context) this.b;
        int[] iArr = (int[]) this.c;
        wie wieVar = (wie) this.d;
        nee neeVar = (nee) this.e;
        Float f = (Float) obj;
        LinearLayout j = g59.j(context, 1);
        LinearLayout linearLayout = new LinearLayout(context);
        j.addView(linearLayout, nqh.t(-2, -2, 1, 0, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(iArr[num.intValue() - 1]);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, nqh.o(24, 24));
        if (num.intValue() == 7) {
            for (int i = 0; i < 2; i++) {
                ImageView imageView2 = new ImageView(context);
                imageView2.setImageResource(iArr[num.intValue() - 1]);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                linearLayout.addView(imageView2, nqh.o(24, 24));
            }
        }
        TextView textView = new TextView(context);
        textView.setTypeface(nm.r1("fonts/num.otf"));
        cke.X(textView, aje.d5, wieVar);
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
        j.addView(textView, nqh.k(0.0f, 3.0f, 0.0f, 0.0f, -1, -2));
        return new kee(neeVar, j, false);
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
                final m33 m33Var = (m33) obj3;
                final Executor executor = (Executor) obj2;
                final c43 c43Var = (c43) obj;
                exc.getClass();
                uw4 uw4Var = new uw4(m33Var, exc, executor, c43Var) { // from class: j33
                    public final /* synthetic */ Exception a;
                    public final /* synthetic */ Executor b;
                    public final /* synthetic */ c43 c;

                    {
                        this.a = exc;
                        this.b = executor;
                        this.c = c43Var;
                    }

                    @Override // uw4
                    public final Object invoke() {
                        Object r23Var;
                        Exception exc2 = this.a;
                        if (exc2 instanceof np) {
                            int statusCode = ((np) exc2).getStatusCode();
                            if (statusCode == 16) {
                                r23Var = new q23(exc2.getMessage());
                            } else if (statusCode == 17) {
                                r23Var = new r23("API is not supported: " + exc2.getMessage(), (byte) 3);
                            } else if (statusCode == 8) {
                                r23Var = new v23(exc2.getMessage());
                            } else if (m43.b.contains(Integer.valueOf(statusCode))) {
                                r23Var = new u23(exc2.getMessage());
                            } else {
                                r23Var = new r23("Conditional create failed, failure: " + exc2.getMessage(), (byte) 2);
                            }
                        } else if (exc2 instanceof k5f) {
                            r23Var = new r23("API is unsupported", (byte) 3);
                        } else {
                            r23Var = new r23("Conditional create failed, failure: " + exc2, (byte) 2);
                        }
                        this.b.execute(new yw2(this.c, r23Var, (byte) 13));
                        return j4f.a;
                    }
                };
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (!a53.a((CancellationSignal) obj4)) {
                    uw4Var.invoke();
                    break;
                }
                break;
            default:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27((CredentialProviderPlayServicesImpl) obj4, (CancellationSignal) obj3, (Executor) obj2, (c43) obj, exc);
                break;
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        nfe nfeVar = (nfe) this.b;
        LinearLayout linearLayout = (LinearLayout) this.c;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d;
        View view2 = (View) this.e;
        dx5 J0 = nm.J0(g0gVar, false);
        int M = nm.M(80.0f);
        int i = J0.d;
        int i2 = M + i;
        ScrollView scrollView = nfeVar.d;
        int M2 = nm.M(24.0f);
        int i3 = J0.a;
        int i4 = J0.b;
        int M3 = nm.M(24.0f);
        int i5 = J0.c;
        scrollView.setPadding(M2 + i3, i4, M3 + i5, i2);
        linearLayout.setPadding(nm.M(16.0f) + i3, nm.M(16.0f), nm.M(16.0f) + i5, nm.M(16.0f) + i);
        layoutParams.bottomMargin = i2;
        view2.setLayoutParams(layoutParams);
        return g0g.b;
    }

    @Override // rl7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 21:
                daa daaVar = (daa) obj4;
                qzc qzcVar = (qzc) obj3;
                y2c y2cVar = (y2c) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (j != 0) {
                    daaVar.R1 = gj7.w1(daaVar.a).O0(Long.valueOf(j));
                    daaVar.U0(qzcVar, y2cVar, twoStepVerificationActivity);
                    break;
                }
                break;
            default:
                vfa vfaVar = (vfa) obj4;
                Uri uri = (Uri) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                b86 b86Var = (b86) obj;
                if (j == 0) {
                    b86Var.run(0L);
                    break;
                } else {
                    vfaVar.P(-j, uri, arrayList, b86Var);
                    break;
                }
        }
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        long j;
        long j2;
        TLRPC.TL_document tL_document;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.c;
        Object obj3 = this.d;
        Object obj4 = this.b;
        switch (b) {
            case 1:
                j40 j40Var = (j40) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) obj3;
                xa7 xa7Var = (xa7) obj;
                if (arrayList.size() <= 1) {
                    j = 0;
                    if (((wl7) arrayList.get(0)).a != b6f.h(j40Var.a).e() && charSequence == null && arrayList2 != null) {
                        wl7 wl7Var = (wl7) arrayList.get(0);
                        long j3 = wl7Var.a;
                        Bundle m = du2.m("scrollToTopOnResume", true);
                        if (fj3.B(j3)) {
                            m.putInt("enc_id", (int) (j3 & 4294967295L));
                        } else if (fj3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        yv1 yv1Var = new yv1(m);
                        if (wl7Var.b != 0) {
                            kt4.a(yv1Var, wl7Var);
                        }
                        if (!j40Var.y2.v0(yv1Var, true, false)) {
                            zm3Var.finishFragment();
                            break;
                        } else {
                            yv1Var.rc(arrayList2);
                            if (wl7Var.b != 0) {
                                zm3Var.removeSelfFromStack();
                                break;
                            }
                        }
                    }
                } else {
                    j = 0;
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    long j4 = ((wl7) arrayList.get(i3)).a;
                    if (charSequence != null) {
                        j2 = j4;
                        vfa.B(j40Var.a).q0(tfa.c(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    } else {
                        j2 = j4;
                    }
                    int i4 = j40Var.a;
                    if (arrayList2 != null) {
                        vfa.B(i4).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                        tL_document = tL_document2;
                    } else {
                        tL_document = tL_document2;
                        vfa.B(i4).q0(tfa.f(tL_document, null, xa7Var.k.attachPath, j2, null, null, null, null, null, z2, i, 0, 0, j40Var.o2, false));
                    }
                    i3++;
                    tL_document2 = tL_document;
                }
                zm3Var.finishFragment();
                e R = LaunchActivity.R();
                if (R != null) {
                    u41.b0(R).Q(R.raw.forward, 36, (arrayList.size() == 1 && ((wl7) arrayList.get(0)).a == b6f.h(j40Var.a).e()) ? ki6.M0(2131750378, null) : (arrayList.size() != 1 || ((wl7) arrayList.get(0)).a <= j) ? (arrayList.size() != 1 || ((wl7) arrayList.get(0)).a >= j) ? ki6.H(',', "FwdMessageToManyChats", arrayList.size()) : ki6.a0(null, null, 2131750382, fj3.s(((wl7) arrayList.get(0)).a)) : ki6.a0(null, null, 2131750377, fj3.s(((wl7) arrayList.get(0)).a))).j();
                    break;
                }
                break;
            case 2:
                qzc qzcVar = (qzc) obj3;
                String str = (String) obj2;
                g38 g38Var = (g38) obj;
                ny0 ny0Var = ((iy0) obj4).d;
                long j5 = ((wl7) arrayList.get(0)).a;
                Bundle m2 = du2.m("scrollToTopOnResume", true);
                if (fj3.B(j5)) {
                    m2.putInt("enc_id", (int) (j5 & 4294967295L));
                } else if (fj3.D(j5)) {
                    m2.putLong("user_id", j5);
                } else {
                    m2.putLong("chat_id", -j5);
                }
                m2.putString("start_text", "@" + n6f.p(qzcVar) + " " + str);
                Activity activity = ny0Var.p0;
                if (activity instanceof LaunchActivity) {
                    e lastFragment = ((LaunchActivity) activity).O().getLastFragment();
                    if (gj7.w1(ny0Var.L).C(m2, lastFragment, null, null)) {
                        g38Var.dismiss();
                        ny0Var.h0 = true;
                        nm.r(ny0Var.y0);
                        ny0Var.H.f();
                        yv7.f(ny0Var.L).n(ny0Var, yv7.B1);
                        yv7.e().n(ny0Var, yv7.w4);
                        yv7.f(ny0Var.L).n(ny0Var, yv7.Q3);
                        if (!ny0Var.U0) {
                            super/*android.app.Dialog*/.dismiss();
                            ny0Var.U0 = true;
                        }
                        gr5 gr5Var = new gr5(new yv1(m2));
                        gr5Var.b = true;
                        lastFragment.presentFragment(gr5Var);
                        break;
                    }
                }
                break;
            default:
                qzc qzcVar2 = (qzc) obj3;
                String str2 = (String) obj2;
                g38 g38Var2 = (g38) obj;
                v22 v22Var = (v22) ((c90) obj4).e;
                long j6 = ((wl7) arrayList.get(0)).a;
                Bundle m3 = du2.m("scrollToTopOnResume", true);
                if (fj3.B(j6)) {
                    m3.putInt("enc_id", (int) (j6 & 4294967295L));
                } else if (fj3.D(j6)) {
                    m3.putLong("user_id", j6);
                } else {
                    m3.putLong("chat_id", -j6);
                }
                m3.putString("start_text", "@" + n6f.p(qzcVar2) + " " + str2);
                e eVar = v22Var.n1;
                if (gj7.w1(v22Var.Q2).C(m3, eVar, null, null)) {
                    g38Var2.dismiss();
                    v22Var.V(true);
                    gr5 gr5Var2 = new gr5(new yv1(m3));
                    gr5Var2.b = true;
                    eVar.presentFragment(gr5Var2);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((l) obj4).P((String) obj3, (String) obj2, (ev) obj);
                break;
            case 4:
                ((yv1) obj4).w9((qzc) obj3, (AtomicBoolean) obj2, (ppb) obj);
                break;
            case 13:
                String str = (String) obj2;
                String str2 = LaunchActivity.I1;
                ls7 ls7Var = new ls7((e) obj, (LaunchActivity) obj4);
                ls7Var.D0((String) obj3, false);
                if (str != null) {
                    String[] split = str.split(" ", 2);
                    String str3 = split[0];
                    String str4 = split.length > 1 ? split[1] : null;
                    e38 e38Var = ls7Var.l1;
                    if (e38Var != null) {
                        e38Var.getEditText().setText(str3);
                    } else {
                        ls7Var.C1 = str3;
                    }
                    e38 e38Var2 = ls7Var.m1;
                    if (e38Var2 != null) {
                        e38Var2.getEditText().setText(str4);
                    } else {
                        ls7Var.D1 = str4;
                    }
                }
                ls7Var.show();
                break;
            case 14:
                ((po6) obj4).M1((String) obj3, (String) obj2, (String) obj);
                break;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj4;
                notificationsCustomSettingsActivity.getClass();
                SharedPreferences.Editor edit = ((SharedPreferences) obj2).edit();
                edit.putBoolean((String) obj3, ((boolean[]) obj)[0]);
                edit.apply();
                notificationsCustomSettingsActivity.y0(true);
                notificationsCustomSettingsActivity.getNotificationsController().b0(notificationsCustomSettingsActivity.s);
                break;
            case 27:
                uue uueVar = (uue) obj4;
                HashSet hashSet = (HashSet) obj3;
                HashSet hashSet2 = new HashSet();
                uueVar.E0 = hashSet2;
                hashSet2.addAll(hashSet);
                uueVar.h1(true, false);
                u41.b0(uueVar).U(ki6.J0(hashSet.size(), "TopicsDeleted"), false, new it4(uueVar, (byte) 4), new pdb(uueVar, (ArrayList) obj2, (Runnable) obj, (byte) 17)).j();
                uueVar.L0();
                zeVar.dismiss();
                break;
            default:
                sqf sqfVar = (sqf) obj4;
                ni2 ni2Var = (ni2) obj3;
                c cVar = (c) obj2;
                Long l = (Long) obj;
                if (ni2Var.isEnabled()) {
                    boolean b4 = ni2Var.b();
                    ni2Var.setEnabled(false);
                    d21 h = zeVar.h(i, true, true);
                    h.d();
                    if (!b4) {
                        cVar.H(false, true, false, new nqf(sqfVar, h, cVar, b2));
                        break;
                    } else if (cVar.C() >= l.longValue()) {
                        nqf nqfVar = new nqf(sqfVar, h, cVar, b3);
                        c.V("prepare disable backup");
                        cVar.H(true, false, false, new jg2((Object) cVar, (Object) nqfVar, (byte) 19));
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sqfVar.getResourceProvider(), sqfVar.getParentActivity());
                        String M0 = ki6.M0(2131742508, null);
                        ze zeVar2 = alertDialog$Builder.a;
                        zeVar2.V = M0;
                        zeVar2.X = ki6.V(null, null, 2131742312, c.t(l.longValue(), false), cVar.s(l.longValue(), true));
                        alertDialog$Builder.g(ki6.M0(2131742506, null), new t6a((byte) 8));
                        alertDialog$Builder.j(ki6.M0(2131742350, null), new fqf(sqfVar, b3));
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
        }
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ yu(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
        this.e = obj3;
    }

    public /* synthetic */ yu(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
