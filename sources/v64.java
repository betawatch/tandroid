// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.ArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v64 implements OnCompleteListener, vf9, vd, au5, im3, pta, et2, wf9, mj6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v64(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // im3
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        String str = (String) this.b;
        wu3 wu3Var = (wu3) this.c;
        Context context = (Context) mo2Var.a(Context.class);
        String str2 = "";
        switch (wu3Var.a) {
            case 26:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (applicationInfo != null) {
                    str2 = String.valueOf(applicationInfo.targetSdkVersion);
                    break;
                }
                break;
            case 27:
                str2 = FirebaseCommonRegistrar.a(context);
                break;
            case 28:
                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                    if (!context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                        if (!context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                                str2 = "embedded";
                                break;
                            }
                        } else {
                            str2 = CallAudioDevice.NAME_AUTO;
                            break;
                        }
                    } else {
                        str2 = "watch";
                        break;
                    }
                } else {
                    str2 = "tv";
                    break;
                }
                break;
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                if (installerPackageName != null) {
                    str2 = FirebaseCommonRegistrar.b(installerPackageName);
                    break;
                }
                break;
        }
        return new jb0(str, str2);
    }

    @Override // pta
    public final void a(dk6 dk6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.D1;
        int i = dk6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        qj6 qj6Var = new qj6(2);
        qj6Var.H0(dk6Var.h);
        qj6Var.M0 = new m12((Object) iArr, db7.B0(dk6Var.h.k), (byte) 8);
        launchActivity.t0(qj6Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r3 = r0.J;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r2.y = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
    
        if (r3 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        r3 = "";
        r2.y = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r0 = r2.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        r2.c = true;
        r0.setText(r3);
        r0 = r2.e;
        r0.setSelection(r0.getText().length());
        r2.c = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.e0();
        r2.a.h3.O(true);
        r2.a0(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0026, code lost:
    
        if (r2.E != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (android.text.TextUtils.isEmpty(r1 != null ? r1.J : null) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        r2.E = true;
        r0 = r0.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r0 == null) goto L15;
     */
    @Override // mj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        pj6 pj6Var = (pj6) this.b;
        qj6 qj6Var = (qj6) this.c;
        pj6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(pj6Var.y)) {
            gj6 gj6Var = qj6Var.Q;
        }
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        qj6 qj6Var = (qj6) this.b;
        Context context = (Context) this.c;
        if (qj6Var.N0 == 2) {
            Object I = qj6Var.Q.I(i);
            if (I instanceof lj6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, qj6Var.getResourceProvider(), qj6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k(ki6.M0(2131750424, null), R.drawable.filled_directions, null);
                c8Var.setOnClickListener(new hy5(qj6Var, (lj6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                kj6 kj6Var = new kj6(qj6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                qj6Var.P0 = kj6Var;
                kj6Var.setOutsideTouchable(true);
                qj6Var.P0.setClippingEnabled(true);
                qj6Var.P0.setInputMethodMode(2);
                qj6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                qj6Var.P0.showAtLocation(view, 48, 0, iArr[1] - bm.M(52.0f));
                qj6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).f0((Context) this.c, view, i);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        de deVar2 = null;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                il4 il4Var = (il4) obj2;
                ti7 ti7Var = (ti7) obj;
                FiltersSetupActivity filtersSetupActivity = il4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    de deVar3 = new de(3, null, filtersSetupActivity.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ti7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oo0((Object) il4Var, (Object) deVar2, (Object) ti7Var, (byte) 25));
                break;
            case 6:
                xf5 xf5Var = (xf5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = xf5Var.j1;
                if (xf5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        ze2 ze2Var = xf5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = ze2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ze2Var.B();
                            uv7.f(ze2Var.C.a).k(uv7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                        }
                        xf5Var.X0().k(0L, uv7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    oj7.s1(k5Var.a).d0(xf5Var.U0(), user2);
                    xf5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    oj7.s1(k5Var.a).e0(xf5Var.U0(), null, chat, false, false);
                    xf5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 7:
                ej5 ej5Var = (ej5) obj2;
                ej5Var.y.e((TLRPC.User) obj);
                if (ej5Var.f.r.length() > 0) {
                    ej5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 8:
                ej5 ej5Var2 = (ej5) obj2;
                dj2 dj2Var = ((dj2[]) obj)[0];
                if (dj2Var != null && dj2Var.b()) {
                    b4 = 100;
                }
                ej5Var2.r0(b4);
                break;
            case 9:
                il5 il5Var = (il5) obj2;
                pl5 a = pl5.a(il5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                il5Var.f.O(true);
                break;
            case 11:
                ((LanguageSelectActivity) obj2).k0((hi6) obj);
                break;
            case 13:
                String str = LaunchActivity.D1;
                ((LaunchActivity) obj2).t0((no6) obj);
                break;
            case 15:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.D1;
                ki6.D0().d(((hi6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 18:
                eb6 eb6Var = (eb6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                eb6Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = oj7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(eb6Var.a).sendRequest(tL_channels_updateUsername, new na6(eb6Var, b3), 64);
                }
                break;
            case 24:
                ((fm6) obj2).H.D1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 25:
                im6 im6Var = (im6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", im6Var.r);
                bundle.putString("requestPhone", im6Var.s);
                bundle.putString("phoneHash", im6Var.w);
                bundle.putString("phoneCode", im6Var.x);
                im6Var.E.L1(7, true, bundle, false);
                break;
            case 27:
                ((rn6) obj2).u((Context) obj);
                break;
            default:
                mo6 mo6Var = (mo6) obj2;
                ((boolean[]) obj)[0] = true;
                if (mo6Var.o()) {
                    tc tcVar = new tc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    mo6Var.b0 = cancellationTokenSource;
                    Context context = mo6Var.getContext();
                    i2 = ((e) mo6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    d86 d86Var = new d86(mo6Var, cancellationTokenSource, (byte) 29);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    b53 b53Var = new b53(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new hx3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = o21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = o21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        ilc h = ilc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new qv2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new tc(b4), new bn4(token, taskCompletionSource, runnableArr, b53Var, context, d86Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new v64(mo6Var, cancellationTokenSource, (byte) 29)).addOnSuccessListener(tcVar, new io6(mo6Var)).addOnFailureListener(tcVar, new io6(mo6Var));
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                break;
            case 23:
                qe4 qe4Var = (qe4) obj;
                no6 no6Var = ((am6) obj2).a0;
                if (no6Var.getParentActivity() != null) {
                    no6Var.getParentActivity().startActivityForResult(qe4Var.h(), uv7.d3);
                    break;
                }
                break;
            case 26:
                qe4 qe4Var2 = (qe4) obj;
                no6 no6Var2 = ((dn6) obj2).F;
                if (no6Var2.getParentActivity() != null && !no6Var2.getParentActivity().isFinishing()) {
                    no6Var2.getParentActivity().startActivityForResult(qe4Var2.h(), uv7.d3);
                    break;
                }
                break;
            default:
                mo6 mo6Var = (mo6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                de deVar = mo6Var.c0;
                if (deVar != null) {
                    deVar.dismiss();
                    mo6Var.c0 = null;
                }
                if (mo6Var.b0 == cancellationTokenSource) {
                    mo6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                m05 m05Var = (m05) obj2;
                String str = (String) obj;
                m05Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((bm7) arrayList.get(i3)).a;
                    m05Var.e.getSendMessagesHelper().q0(rga.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                om3Var.finishFragment();
                ho0.h(j);
                break;
            default:
                d46 d46Var = (d46) obj2;
                om3 om3Var2 = (om3) obj;
                g71 g71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = d46Var.g0;
                    g71 g71Var2 = new g71(((bm7) arrayList.get(i3)).a, 3);
                    arrayList2.add(g71Var2);
                    i3++;
                    g71Var = g71Var2;
                }
                d46Var.e0.h(d46Var.d0, d46Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, d46Var.d0);
                z36 z36Var = new z36(bundle, om3Var2);
                z36Var.d = d46Var.g0;
                z36Var.a0();
                d46Var.h0.presentFragment(z36Var);
                bm.g3(new uj5(z36Var, g71Var, (byte) 19), 150L);
                break;
        }
        return true;
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        gb9 y;
        Bitmap j0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                j05 j05Var = (j05) obj2;
                vb2 vb2Var = (vb2) obj;
                if (z && (y = j05Var.e.y()) != null) {
                    db7 db7Var = j05Var.i;
                    byte b2 = 0;
                    if (db7Var != null && !db7Var.o1) {
                        db7Var.o1 = true;
                        y.J(0, false, false);
                        bm.f3(new i05(y, b2));
                        if (db7Var.n1 || j05Var.i0) {
                            db7Var.n1 = false;
                            j05Var.i0 = false;
                            try {
                                vb2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (vb2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) vb2Var.getContext()).w0.c(false);
                            }
                            im1 delegate = vb2Var.getDelegate();
                            TLRPC.VideoSize videoSize = j05Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.M(vb2Var, j05Var.g0, videoSize);
                                break;
                            }
                        }
                    } else if (y.b0 < 1) {
                        y.stop();
                        y.J(y.e[0] - 1, false, false);
                        break;
                    }
                }
                break;
            default:
                qj6 qj6Var = (qj6) obj2;
                lj6 lj6Var = (lj6) obj;
                if (z && !z2 && lj6Var.e != null && (j0 = qj6Var.j0(lj6Var)) != null) {
                    lj6Var.e.a.a(j4e.a(j0));
                    break;
                }
                break;
        }
    }

    @Override // im3
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    private final void f(ImageReceiver imageReceiver) {
    }

    private final void h(ImageReceiver imageReceiver) {
    }

    private final void d(int i, Drawable drawable) {
    }

    private final void e(int i, Drawable drawable) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
