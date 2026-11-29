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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z44 implements OnCompleteListener, j99, fe, vk3, xma, zr2, k99, jp5, pe6, lub {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z44(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // vk3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // xma
    public final void a(gf6 gf6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = gf6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        te6 te6Var = new te6(2);
        te6Var.G0(gf6Var.h);
        te6Var.M0 = new h12((Object) iArr, s67.B0(gf6Var.h.k), (byte) 8);
        launchActivity.t0(te6Var);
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
    @Override // pe6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        se6 se6Var = (se6) this.b;
        te6 te6Var = (te6) this.c;
        se6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(se6Var.y)) {
            je6 je6Var = te6Var.Q;
        }
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        String str = (String) this.b;
        et3 et3Var = (et3) this.c;
        Context context = (Context) hn2Var.a(Context.class);
        String str2 = "";
        switch (et3Var.a) {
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
        return new ab0(str, str2);
    }

    @Override // k99
    public final boolean d(int i, View view) {
        te6 te6Var = (te6) this.b;
        Context context = (Context) this.c;
        if (te6Var.N0 == 2) {
            Object I = te6Var.Q.I(i);
            if (I instanceof oe6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, te6Var.getResourceProvider(), te6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(hm.L(200.0f));
                a8Var.j(nd6.M0(2131750402, null), R.drawable.filled_directions, null);
                a8Var.setOnClickListener(new qx5(te6Var, (oe6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                ne6 ne6Var = new ne6(te6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                te6Var.P0 = ne6Var;
                ne6Var.setOutsideTouchable(true);
                te6Var.P0.setClippingEnabled(true);
                te6Var.P0.setInputMethodMode(2);
                te6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                te6Var.P0.showAtLocation(view, 48, 0, iArr[1] - hm.L(52.0f));
                te6Var.P0.b();
                return true;
            }
        }
        return false;
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        ((FiltersSetupActivity) this.b).e0((Context) this.c, view, i);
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
                tb4 tb4Var = (tb4) obj;
                rj6 rj6Var = ((dh6) obj2).a0;
                if (rj6Var.getParentActivity() != null) {
                    rj6Var.getParentActivity().startActivityForResult(tb4Var.h(), op7.d3);
                    break;
                }
                break;
            case 25:
                tb4 tb4Var2 = (tb4) obj;
                rj6 rj6Var2 = ((gi6) obj2).F;
                if (rj6Var2.getParentActivity() != null && !rj6Var2.getParentActivity().isFinishing()) {
                    rj6Var2.getParentActivity().startActivityForResult(tb4Var2.h(), op7.d3);
                    break;
                }
                break;
            default:
                qj6 qj6Var = (qj6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                ie ieVar = qj6Var.c0;
                if (ieVar != null) {
                    ieVar.dismiss();
                    qj6Var.c0 = null;
                }
                if (qj6Var.b0 == cancellationTokenSource) {
                    qj6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // vk3
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                jx4 jx4Var = (jx4) obj2;
                String str = (String) obj;
                jx4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((mh7) arrayList.get(i3)).a;
                    jx4Var.e.getSendMessagesHelper().q0(haa.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                bl3Var.finishFragment();
                yn0.h(j);
                break;
            default:
                kz5 kz5Var = (kz5) obj2;
                bl3 bl3Var2 = (bl3) obj;
                u61 u61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = kz5Var.g0;
                    u61 u61Var2 = new u61(((mh7) arrayList.get(i3)).a, 3);
                    arrayList2.add(u61Var2);
                    i3++;
                    u61Var = u61Var2;
                }
                kz5Var.e0.h(kz5Var.d0, kz5Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, kz5Var.d0);
                gz5 gz5Var = new gz5(bundle, bl3Var2);
                gz5Var.d = kz5Var.g0;
                gz5Var.Z();
                kz5Var.h0.presentFragment(gz5Var);
                hm.d3(new hi5(gz5Var, u61Var, (byte) 16), 150L);
                break;
        }
        return true;
    }

    @Override // lub
    public final void run() {
        po6 po6Var = (po6) this.b;
        po6Var.T.set(po6Var.A((pk4) this.c, po6Var.N, 0));
    }

    @Override // vk3
    public final boolean s(bl3 bl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        ie ieVar2 = null;
        byte b2 = 2;
        byte b3 = 25;
        byte b4 = 1;
        byte b5 = 0;
        b5 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                ni4 ni4Var = (ni4) obj2;
                ee7 ee7Var = (ee7) obj;
                FiltersSetupActivity filtersSetupActivity = ni4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    ie ieVar3 = new ie(3, null, filtersSetupActivity.getParentActivity());
                    ieVar3.j0 = false;
                    ieVar3.show();
                    ieVar2 = ieVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ee7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new fo0(ni4Var, ieVar2, ee7Var, b3));
                break;
            case 5:
                db5 db5Var = (db5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = db5Var.n1;
                if (db5Var.h1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        be2 be2Var = db5Var.T2;
                        long j = user.id;
                        ArrayList arrayList = be2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            be2Var.B();
                            op7.f(be2Var.C.a).k(op7.v2, Long.valueOf(be2Var.c), Long.valueOf(be2Var.b.id), Boolean.FALSE);
                        }
                        db5Var.d1().k(0L, op7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    ye7.t1(k5Var.a).d0(db5Var.a1(), user2);
                    db5Var.d1().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    ye7.t1(k5Var.a).e0(db5Var.a1(), null, chat, false, false);
                    db5Var.d1().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 6:
                le5 le5Var = (le5) obj2;
                le5Var.y.f((TLRPC.User) obj);
                if (le5Var.f.r.length() > 0) {
                    le5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 7:
                le5 le5Var2 = (le5) obj2;
                ai2 ai2Var = ((ai2[]) obj)[0];
                if (ai2Var != null && ai2Var.b()) {
                    b5 = 100;
                }
                le5Var2.q0(b5);
                break;
            case 8:
                pg5 pg5Var = (pg5) obj2;
                wg5 a = wg5.a(pg5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                pg5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).j0((ld6) obj);
                break;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((rj6) obj);
                break;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                nd6.D0().d(((ld6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                j66 j66Var = (j66) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                j66Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = ye7.j1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(j66Var.a).sendRequest(tL_channels_updateUsername, new s56(j66Var, b4), 64);
                }
                break;
            case 23:
                ((ih6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                mh6 mh6Var = (mh6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", mh6Var.r);
                bundle.putString("requestPhone", mh6Var.s);
                bundle.putString("phoneHash", mh6Var.w);
                bundle.putString("phoneCode", mh6Var.x);
                mh6Var.E.J1(7, true, bundle, false);
                break;
            case 26:
                ((vi6) obj2).u((Context) obj);
                break;
            default:
                qj6 qj6Var = (qj6) obj2;
                ((boolean[]) obj)[0] = true;
                if (qj6Var.o()) {
                    lc lcVar = new lc(b5);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    qj6Var.b0 = cancellationTokenSource;
                    Context context = qj6Var.getContext();
                    i2 = ((e) qj6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    x56 x56Var = new x56(qj6Var, cancellationTokenSource, b3);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    vk0 vk0Var = new vk0(context, (byte) 1);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new ks3(runnableArr, (byte) 24));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = f21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = f21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        aec h = aec.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new fu2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new lc(b5), new gk4(token, taskCompletionSource, runnableArr, vk0Var, context, x56Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(lcVar, new z44(qj6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(lcVar, new mj6(qj6Var)).addOnFailureListener(lcVar, new mj6(qj6Var));
                    break;
                }
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        te6 te6Var = (te6) this.b;
        oe6 oe6Var = (oe6) this.c;
        if (!z || z2 || oe6Var.e == null || (i0 = te6Var.i0(oe6Var)) == null) {
            return;
        }
        oe6Var.e.a.a(gwd.a(i0));
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
