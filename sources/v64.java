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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v64 implements OnCompleteListener, tf9, vd, yt5, im3, nta, et2, uf9, kj6 {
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

    @Override // nta
    public final void a(bk6 bk6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.D1;
        int i = bk6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        oj6 oj6Var = new oj6(2);
        oj6Var.H0(bk6Var.h);
        oj6Var.M0 = new m12((Object) iArr, bb7.B0(bk6Var.h.k), (byte) 8);
        launchActivity.t0(oj6Var);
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
    @Override // kj6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        nj6 nj6Var = (nj6) this.b;
        oj6 oj6Var = (oj6) this.c;
        nj6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(nj6Var.y)) {
            ej6 ej6Var = oj6Var.Q;
        }
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        oj6 oj6Var = (oj6) this.b;
        Context context = (Context) this.c;
        if (oj6Var.N0 == 2) {
            Object I = oj6Var.Q.I(i);
            if (I instanceof jj6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                c8 c8Var = new c8(0, oj6Var.getResourceProvider(), oj6Var.getParentActivity(), true, true);
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k(ii6.M0(2131750424, null), R.drawable.filled_directions, null);
                c8Var.setOnClickListener(new fy5(oj6Var, (jj6) I, (byte) 9));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                ij6 ij6Var = new ij6(oj6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                oj6Var.P0 = ij6Var;
                ij6Var.setOutsideTouchable(true);
                oj6Var.P0.setClippingEnabled(true);
                oj6Var.P0.setInputMethodMode(2);
                oj6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                oj6Var.P0.showAtLocation(view, 48, 0, iArr[1] - bm.M(52.0f));
                oj6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // tf9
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
                ri7 ri7Var = (ri7) obj;
                FiltersSetupActivity filtersSetupActivity = il4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    de deVar3 = new de(3, null, filtersSetupActivity.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ri7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oo0((Object) il4Var, (Object) deVar2, (Object) ri7Var, (byte) 25));
                break;
            case 6:
                vf5 vf5Var = (vf5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = vf5Var.j1;
                if (vf5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        ze2 ze2Var = vf5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = ze2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            ze2Var.B();
                            sv7.f(ze2Var.C.a).k(sv7.x2, Long.valueOf(ze2Var.c), Long.valueOf(ze2Var.b.id), Boolean.FALSE);
                        }
                        vf5Var.X0().k(0L, sv7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    mj7.s1(k5Var.a).d0(vf5Var.U0(), user2);
                    vf5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    mj7.s1(k5Var.a).e0(vf5Var.U0(), null, chat, false, false);
                    vf5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 7:
                cj5 cj5Var = (cj5) obj2;
                cj5Var.y.e((TLRPC.User) obj);
                if (cj5Var.f.r.length() > 0) {
                    cj5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 8:
                cj5 cj5Var2 = (cj5) obj2;
                dj2 dj2Var = ((dj2[]) obj)[0];
                if (dj2Var != null && dj2Var.b()) {
                    b4 = 100;
                }
                cj5Var2.r0(b4);
                break;
            case 9:
                gl5 gl5Var = (gl5) obj2;
                nl5 a = nl5.a(gl5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                gl5Var.f.O(true);
                break;
            case 11:
                ((LanguageSelectActivity) obj2).k0((fi6) obj);
                break;
            case 13:
                String str = LaunchActivity.D1;
                ((LaunchActivity) obj2).t0((lo6) obj);
                break;
            case 15:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.D1;
                ii6.D0().d(((fi6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 18:
                cb6 cb6Var = (cb6) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                cb6Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = mj7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(cb6Var.a).sendRequest(tL_channels_updateUsername, new la6(cb6Var, b3), 64);
                }
                break;
            case 24:
                ((dm6) obj2).H.D1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 25:
                gm6 gm6Var = (gm6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", gm6Var.r);
                bundle.putString("requestPhone", gm6Var.s);
                bundle.putString("phoneHash", gm6Var.w);
                bundle.putString("phoneCode", gm6Var.x);
                gm6Var.E.L1(7, true, bundle, false);
                break;
            case 27:
                ((pn6) obj2).u((Context) obj);
                break;
            default:
                ko6 ko6Var = (ko6) obj2;
                ((boolean[]) obj)[0] = true;
                if (ko6Var.o()) {
                    tc tcVar = new tc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    ko6Var.b0 = cancellationTokenSource;
                    Context context = ko6Var.getContext();
                    i2 = ((e) ko6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    a86 a86Var = new a86(ko6Var, cancellationTokenSource, (byte) 29);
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
                        glc h = glc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new qv2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new tc(b4), new bn4(token, taskCompletionSource, runnableArr, b53Var, context, a86Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(tcVar, new v64(ko6Var, cancellationTokenSource, (byte) 29)).addOnSuccessListener(tcVar, new go6(ko6Var)).addOnFailureListener(tcVar, new go6(ko6Var));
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
                lo6 lo6Var = ((yl6) obj2).a0;
                if (lo6Var.getParentActivity() != null) {
                    lo6Var.getParentActivity().startActivityForResult(qe4Var.h(), sv7.d3);
                    break;
                }
                break;
            case 26:
                qe4 qe4Var2 = (qe4) obj;
                lo6 lo6Var2 = ((bn6) obj2).F;
                if (lo6Var2.getParentActivity() != null && !lo6Var2.getParentActivity().isFinishing()) {
                    lo6Var2.getParentActivity().startActivityForResult(qe4Var2.h(), sv7.d3);
                    break;
                }
                break;
            default:
                ko6 ko6Var = (ko6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                de deVar = ko6Var.c0;
                if (deVar != null) {
                    deVar.dismiss();
                    ko6Var.c0 = null;
                }
                if (ko6Var.b0 == cancellationTokenSource) {
                    ko6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                k05 k05Var = (k05) obj2;
                String str = (String) obj;
                k05Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((zl7) arrayList.get(i3)).a;
                    k05Var.e.getSendMessagesHelper().q0(pga.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                om3Var.finishFragment();
                ho0.h(j);
                break;
            default:
                b46 b46Var = (b46) obj2;
                om3 om3Var2 = (om3) obj;
                g71 g71Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = b46Var.g0;
                    g71 g71Var2 = new g71(((zl7) arrayList.get(i3)).a, 3);
                    arrayList2.add(g71Var2);
                    i3++;
                    g71Var = g71Var2;
                }
                b46Var.e0.h(b46Var.d0, b46Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, b46Var.d0);
                x36 x36Var = new x36(bundle, om3Var2);
                x36Var.d = b46Var.g0;
                x36Var.a0();
                b46Var.h0.presentFragment(x36Var);
                bm.g3(new sj5(x36Var, g71Var, (byte) 19), 150L);
                break;
        }
        return true;
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        eb9 y;
        Bitmap j0;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                h05 h05Var = (h05) obj2;
                vb2 vb2Var = (vb2) obj;
                if (z && (y = h05Var.e.y()) != null) {
                    bb7 bb7Var = h05Var.i;
                    byte b2 = 0;
                    if (bb7Var != null && !bb7Var.o1) {
                        bb7Var.o1 = true;
                        y.J(0, false, false);
                        bm.f3(new g05(y, b2));
                        if (bb7Var.n1 || h05Var.i0) {
                            bb7Var.n1 = false;
                            h05Var.i0 = false;
                            try {
                                vb2Var.performHapticFeedback(3, 2);
                            } catch (Exception unused) {
                            }
                            if (vb2Var.getContext() instanceof LaunchActivity) {
                                ((LaunchActivity) vb2Var.getContext()).w0.c(false);
                            }
                            im1 delegate = vb2Var.getDelegate();
                            TLRPC.VideoSize videoSize = h05Var.h0;
                            if (videoSize != null && delegate != null) {
                                delegate.M(vb2Var, h05Var.g0, videoSize);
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
                oj6 oj6Var = (oj6) obj2;
                jj6 jj6Var = (jj6) obj;
                if (z && !z2 && jj6Var.e != null && (j0 = oj6Var.j0(jj6Var)) != null) {
                    jj6Var.e.a.a(h4e.a(j0));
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

    @Override // yt5
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override // tf9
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

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
