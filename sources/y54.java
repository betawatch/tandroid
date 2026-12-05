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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y54 implements OnCompleteListener, id9, nd, ll3, zqa, ks2, jd9, qr5, ch6, wyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        String str = (String) this.b;
        zt3 zt3Var = (zt3) this.c;
        Context context = (Context) rn2Var.a(Context.class);
        String str2 = "";
        switch (zt3Var.a) {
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
        return new ya0(str, str2);
    }

    @Override // zqa
    public final void a(th6 th6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = th6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        gh6 gh6Var = new gh6(2);
        gh6Var.G0(th6Var.h);
        gh6Var.M0 = new h12((Object) iArr, e97.B0(th6Var.h.k), (byte) 8);
        launchActivity.t0(gh6Var);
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
    
        r2.d0();
        r2.a.g3.O(true);
        r2.Z(true);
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
    @Override // ch6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        fh6 fh6Var = (fh6) this.b;
        gh6 gh6Var = (gh6) this.c;
        fh6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(fh6Var.y)) {
            wg6 wg6Var = gh6Var.Q;
        }
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        gh6 gh6Var = (gh6) this.b;
        bh6 bh6Var = (bh6) this.c;
        if (!z || z2 || bh6Var.e == null || (i0 = gh6Var.i0(bh6Var)) == null) {
            return;
        }
        bh6Var.e.a.a(m1e.a(i0));
    }

    @Override // jd9
    public final boolean c(int i, View view) {
        gh6 gh6Var = (gh6) this.b;
        Context context = (Context) this.c;
        if (gh6Var.N0 == 2) {
            Object I = gh6Var.Q.I(i);
            if (I instanceof bh6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                b8 b8Var = new b8(0, gh6Var.getResourceProvider(), gh6Var.getParentActivity(), true, true);
                b8Var.setMinimumWidth(pl.M(200.0f));
                b8Var.j(ag6.M0(2131750426, null), R.drawable.filled_directions, null);
                b8Var.setOnClickListener(new cy5(gh6Var, (bh6) I, (byte) 7));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                ah6 ah6Var = new ah6(gh6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                gh6Var.P0 = ah6Var;
                ah6Var.setOutsideTouchable(true);
                gh6Var.P0.setClippingEnabled(true);
                gh6Var.P0.setInputMethodMode(2);
                gh6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                gh6Var.P0.showAtLocation(view, 48, 0, iArr[1] - pl.M(52.0f));
                gh6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        qd qdVar2 = null;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                nk4 nk4Var = (nk4) obj2;
                qg7 qg7Var = (qg7) obj;
                FiltersSetupActivity filtersSetupActivity = nk4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    qd qdVar3 = new qd(3, null, filtersSetupActivity.getParentActivity());
                    qdVar3.j0 = false;
                    qdVar3.show();
                    qdVar2 = qdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = qg7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new do0((Object) nk4Var, (Object) qdVar2, (Object) qg7Var, (byte) 25));
                break;
            case 5:
                nd5 nd5Var = (nd5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = nd5Var.j1;
                if (nd5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        le2 le2Var = nd5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = le2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            le2Var.B();
                            rt7.f(le2Var.C.a).k(rt7.x2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                        }
                        nd5Var.X0().k(0L, rt7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    kh7.s1(k5Var.a).d0(nd5Var.U0(), user2);
                    nd5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    kh7.s1(k5Var.a).e0(nd5Var.U0(), null, chat, false, false);
                    nd5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 6:
                ug5 ug5Var = (ug5) obj2;
                ug5Var.y.e((TLRPC.User) obj);
                if (ug5Var.f.r.length() > 0) {
                    ug5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 7:
                ug5 ug5Var2 = (ug5) obj2;
                ii2 ii2Var = ((ii2[]) obj)[0];
                if (ii2Var != null && ii2Var.b()) {
                    b4 = 100;
                }
                ug5Var2.q0(b4);
                break;
            case 8:
                zi5 zi5Var = (zi5) obj2;
                gj5 a = gj5.a(zi5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                zi5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).j0((xf6) obj);
                break;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((dm6) obj);
                break;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                ag6.D0().d(((xf6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                u86 u86Var = (u86) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                u86Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = kh7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(u86Var.a).sendRequest(tL_channels_updateUsername, new c86(u86Var, b3), 64);
                }
                break;
            case 23:
                ((vj6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                yj6 yj6Var = (yj6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", yj6Var.r);
                bundle.putString("requestPhone", yj6Var.s);
                bundle.putString("phoneHash", yj6Var.w);
                bundle.putString("phoneCode", yj6Var.x);
                yj6Var.E.J1(7, true, bundle, false);
                break;
            case 26:
                ((gl6) obj2).u((Context) obj);
                break;
            default:
                cm6 cm6Var = (cm6) obj2;
                ((boolean[]) obj)[0] = true;
                if (cm6Var.o()) {
                    qc qcVar = new qc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    cm6Var.b0 = cancellationTokenSource;
                    Context context = cm6Var.getContext();
                    i2 = ((e) cm6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    e86 e86Var = new e86(cm6Var, cancellationTokenSource, (byte) 26);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    g43 g43Var = new g43(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new kw3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = e21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = e21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        nic h = nic.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new vu2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new qc(b4), new em4(token, taskCompletionSource, runnableArr, g43Var, context, e86Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(qcVar, new y54(cm6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(qcVar, new xl6(cm6Var)).addOnFailureListener(qcVar, new xl6(cm6Var));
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
            case 22:
                sd4 sd4Var = (sd4) obj;
                dm6 dm6Var = ((qj6) obj2).a0;
                if (dm6Var.getParentActivity() != null) {
                    dm6Var.getParentActivity().startActivityForResult(sd4Var.h(), rt7.d3);
                    break;
                }
                break;
            case 25:
                sd4 sd4Var2 = (sd4) obj;
                dm6 dm6Var2 = ((sk6) obj2).F;
                if (dm6Var2.getParentActivity() != null && !dm6Var2.getParentActivity().isFinishing()) {
                    dm6Var2.getParentActivity().startActivityForResult(sd4Var2.h(), rt7.d3);
                    break;
                }
                break;
            default:
                cm6 cm6Var = (cm6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                qd qdVar = cm6Var.c0;
                if (qdVar != null) {
                    qdVar.dismiss();
                    cm6Var.c0 = null;
                }
                if (cm6Var.b0 == cancellationTokenSource) {
                    cm6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                jz4 jz4Var = (jz4) obj2;
                String str = (String) obj;
                jz4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((zj7) arrayList.get(i3)).a;
                    jz4Var.e.getSendMessagesHelper().q0(iea.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                rl3Var.finishFragment();
                wn0.h(j);
                break;
            default:
                u16 u16Var = (u16) obj2;
                rl3 rl3Var2 = (rl3) obj;
                t61 t61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = u16Var.g0;
                    t61 t61Var2 = new t61(((zj7) arrayList.get(i3)).a, 3);
                    arrayList2.add(t61Var2);
                    i3++;
                    t61Var = t61Var2;
                }
                u16Var.e0.h(u16Var.d0, u16Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, u16Var.d0);
                q16 q16Var = new q16(bundle, rl3Var2);
                q16Var.d = u16Var.g0;
                q16Var.Z();
                u16Var.h0.presentFragment(q16Var);
                pl.f3(new oh5(q16Var, t61Var, (byte) 17), 150L);
                break;
        }
        return true;
    }

    @Override // wyb
    public final void run() {
        br6 br6Var = (br6) this.b;
        br6Var.T.set(br6Var.A((nm4) this.c, br6Var.N, 0));
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
