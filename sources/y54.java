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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y54 implements OnCompleteListener, bc9, nd, ml3, spa, ks2, cc9, jr5, sg6, fxb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // jr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        wg6 wg6Var = (wg6) this.b;
        rg6 rg6Var = (rg6) this.c;
        if (!z || z2 || rg6Var.e == null || (i0 = wg6Var.i0(rg6Var)) == null) {
            return;
        }
        rg6Var.e.a.a(wzd.a(i0));
    }

    @Override // ml3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ks2
    public final Object X(sn2 sn2Var) {
        String str = (String) this.b;
        yt3 yt3Var = (yt3) this.c;
        Context context = (Context) sn2Var.b(Context.class);
        String str2 = "";
        switch (yt3Var.a) {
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

    @Override // spa
    public final void a(jh6 jh6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = jh6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        wg6 wg6Var = new wg6(2);
        wg6Var.G0(jh6Var.h);
        wg6Var.M0 = new i12((Object) iArr, u87.B0(jh6Var.h.k), (byte) 8);
        launchActivity.t0(wg6Var);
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
    @Override // sg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        vg6 vg6Var = (vg6) this.b;
        wg6 wg6Var = (wg6) this.c;
        vg6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(vg6Var.y)) {
            mg6 mg6Var = wg6Var.Q;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        wg6 wg6Var = (wg6) this.b;
        Context context = (Context) this.c;
        if (wg6Var.N0 == 2) {
            Object I = wg6Var.Q.I(i);
            if (I instanceof rg6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, wg6Var.getResourceProvider(), wg6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(pl.M(200.0f));
                a8Var.j(qf6.M0(2131750426, null), R.drawable.filled_directions, null);
                a8Var.setOnClickListener(new sz5(wg6Var, (rg6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                qg6 qg6Var = new qg6(wg6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                wg6Var.P0 = qg6Var;
                qg6Var.setOutsideTouchable(true);
                wg6Var.P0.setClippingEnabled(true);
                wg6Var.P0.setInputMethodMode(2);
                wg6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                wg6Var.P0.showAtLocation(view, 48, 0, iArr[1] - pl.M(52.0f));
                wg6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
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
                dk4 dk4Var = (dk4) obj2;
                gg7 gg7Var = (gg7) obj;
                FiltersSetupActivity filtersSetupActivity = dk4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    qd qdVar3 = new qd(3, null, filtersSetupActivity.getParentActivity());
                    qdVar3.j0 = false;
                    qdVar3.show();
                    qdVar2 = qdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = gg7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new do0((Object) dk4Var, (Object) qdVar2, (Object) gg7Var, (byte) 25));
                break;
            case 5:
                fd5 fd5Var = (fd5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = fd5Var.j1;
                if (fd5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        me2 me2Var = fd5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = me2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            me2Var.B();
                            es7.f(me2Var.C.a).k(es7.v2, Long.valueOf(me2Var.c), Long.valueOf(me2Var.b.id), Boolean.FALSE);
                        }
                        fd5Var.X0().k(0L, es7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    ah7.s1(k5Var.a).d0(fd5Var.U0(), user2);
                    fd5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ah7.s1(k5Var.a).e0(fd5Var.U0(), null, chat, false, false);
                    fd5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 6:
                ng5 ng5Var = (ng5) obj2;
                ng5Var.y.f((TLRPC.User) obj);
                if (ng5Var.f.r.length() > 0) {
                    ng5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 7:
                ng5 ng5Var2 = (ng5) obj2;
                ji2 ji2Var = ((ji2[]) obj)[0];
                if (ji2Var != null && ji2Var.b()) {
                    b4 = 100;
                }
                ng5Var2.q0(b4);
                break;
            case 8:
                ri5 ri5Var = (ri5) obj2;
                yi5 a = yi5.a(ri5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                ri5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).j0((nf6) obj);
                break;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((tl6) obj);
                break;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                qf6.D0().d(((nf6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                k86 k86Var = (k86) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                k86Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = ah7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(k86Var.a).sendRequest(tL_channels_updateUsername, new t76(k86Var, b3), 64);
                }
                break;
            case 23:
                ((lj6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                oj6 oj6Var = (oj6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", oj6Var.r);
                bundle.putString("requestPhone", oj6Var.s);
                bundle.putString("phoneHash", oj6Var.w);
                bundle.putString("phoneCode", oj6Var.x);
                oj6Var.E.J1(7, true, bundle, false);
                break;
            case 26:
                ((wk6) obj2).u((Context) obj);
                break;
            default:
                sl6 sl6Var = (sl6) obj2;
                ((boolean[]) obj)[0] = true;
                if (sl6Var.o()) {
                    qc qcVar = new qc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    sl6Var.b0 = cancellationTokenSource;
                    Context context = sl6Var.getContext();
                    i2 = ((e) sl6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    y96 y96Var = new y96(sl6Var, cancellationTokenSource, (byte) 24);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    g43 g43Var = new g43(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new jw3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = e21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = e21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        ygc h = ygc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new wu2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new qc(b4), new ul4(token, taskCompletionSource, runnableArr, g43Var, context, y96Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(qcVar, new y54(sl6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(qcVar, new nl6(sl6Var)).addOnFailureListener(qcVar, new nl6(sl6Var));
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
                jd4 jd4Var = (jd4) obj;
                tl6 tl6Var = ((gj6) obj2).a0;
                if (tl6Var.getParentActivity() != null) {
                    tl6Var.getParentActivity().startActivityForResult(jd4Var.h(), es7.d3);
                    break;
                }
                break;
            case 25:
                jd4 jd4Var2 = (jd4) obj;
                tl6 tl6Var2 = ((ik6) obj2).F;
                if (tl6Var2.getParentActivity() != null && !tl6Var2.getParentActivity().isFinishing()) {
                    tl6Var2.getParentActivity().startActivityForResult(jd4Var2.h(), es7.d3);
                    break;
                }
                break;
            default:
                sl6 sl6Var = (sl6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                qd qdVar = sl6Var.c0;
                if (qdVar != null) {
                    qdVar.dismiss();
                    sl6Var.c0 = null;
                }
                if (sl6Var.b0 == cancellationTokenSource) {
                    sl6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // ml3
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                bz4 bz4Var = (bz4) obj2;
                String str = (String) obj;
                bz4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((oj7) arrayList.get(i3)).a;
                    bz4Var.e.getSendMessagesHelper().q0(bda.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                sl3Var.finishFragment();
                wn0.h(j);
                break;
            default:
                l16 l16Var = (l16) obj2;
                sl3 sl3Var2 = (sl3) obj;
                t61 t61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = l16Var.g0;
                    t61 t61Var2 = new t61(((oj7) arrayList.get(i3)).a, 3);
                    arrayList2.add(t61Var2);
                    i3++;
                    t61Var = t61Var2;
                }
                l16Var.e0.h(l16Var.d0, l16Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, l16Var.d0);
                h16 h16Var = new h16(bundle, sl3Var2);
                h16Var.d = l16Var.g0;
                h16Var.Z();
                l16Var.h0.presentFragment(h16Var);
                pl.f3(new pk5(h16Var, t61Var, (byte) 15), 150L);
                break;
        }
        return true;
    }

    @Override // fxb
    public final void run() {
        qq6 qq6Var = (qq6) this.b;
        qq6Var.T.set(qq6Var.A((em4) this.c, qq6Var.N, 0));
    }

    @Override // ml3
    public final boolean t(sl3 sl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // jr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // jr5
    public final void H(int i, Drawable drawable) {
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
