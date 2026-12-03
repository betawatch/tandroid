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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x54 implements OnCompleteListener, bc9, md, ll3, spa, js2, cc9, ir5, rg6, gxb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x54(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap i0;
        vg6 vg6Var = (vg6) this.b;
        qg6 qg6Var = (qg6) this.c;
        if (!z || z2 || qg6Var.e == null || (i0 = vg6Var.i0(qg6Var)) == null) {
            return;
        }
        qg6Var.e.a.a(xzd.a(i0));
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        String str = (String) this.b;
        xt3 xt3Var = (xt3) this.c;
        Context context = (Context) rn2Var.b(Context.class);
        String str2 = "";
        switch (xt3Var.a) {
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
        return new xa0(str, str2);
    }

    @Override // spa
    public final void a(ih6 ih6Var) {
        LaunchActivity launchActivity = (LaunchActivity) this.b;
        int[] iArr = (int[]) this.c;
        String str = LaunchActivity.C1;
        int i = ih6Var.h.K1;
        iArr[0] = i;
        launchActivity.N0(i);
        vg6 vg6Var = new vg6(2);
        vg6Var.G0(ih6Var.h);
        vg6Var.M0 = new h12((Object) iArr, t87.B0(ih6Var.h.k), (byte) 8);
        launchActivity.t0(vg6Var);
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
    @Override // rg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ug6 ug6Var = (ug6) this.b;
        vg6 vg6Var = (vg6) this.c;
        ug6Var.x = messageMedia.geo;
        String str = null;
        if (TextUtils.isEmpty(ug6Var.y)) {
            lg6 lg6Var = vg6Var.Q;
        }
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        vg6 vg6Var = (vg6) this.b;
        Context context = (Context) this.c;
        if (vg6Var.N0 == 2) {
            Object I = vg6Var.Q.I(i);
            if (I instanceof qg6) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context, null);
                a8 a8Var = new a8(0, vg6Var.getResourceProvider(), vg6Var.getParentActivity(), true, true);
                a8Var.setMinimumWidth(ol.M(200.0f));
                a8Var.j(pf6.M0(2131750426, null), R.drawable.filled_directions, null);
                a8Var.setOnClickListener(new rz5(vg6Var, (qg6) I, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                pg6 pg6Var = new pg6(vg6Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                vg6Var.P0 = pg6Var;
                pg6Var.setOutsideTouchable(true);
                vg6Var.P0.setClippingEnabled(true);
                vg6Var.P0.setInputMethodMode(2);
                vg6Var.P0.setSoftInputMode(0);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                vg6Var.P0.showAtLocation(view, 48, 0, iArr[1] - ol.M(52.0f));
                vg6Var.P0.b();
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

    @Override // md
    public final void n(pd pdVar, int i) {
        ConferenceCall conferenceCall;
        int i2;
        byte b = this.a;
        pd pdVar2 = null;
        byte b2 = 2;
        byte b3 = 1;
        byte b4 = 0;
        b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                dk4 dk4Var = (dk4) obj2;
                fg7 fg7Var = (fg7) obj;
                FiltersSetupActivity filtersSetupActivity = dk4Var.e;
                if (filtersSetupActivity.getParentActivity() != null) {
                    pd pdVar3 = new pd(3, null, filtersSetupActivity.getParentActivity());
                    pdVar3.j0 = false;
                    pdVar3.show();
                    pdVar2 = pdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = fg7Var.a;
                filtersSetupActivity.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new co0((Object) dk4Var, (Object) pdVar2, (Object) fg7Var, (byte) 25));
                break;
            case 5:
                ed5 ed5Var = (ed5) obj2;
                TLObject tLObject = (TLObject) obj;
                k5 k5Var = ed5Var.j1;
                if (ed5Var.b1()) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    if (sharedInstance != null && (conferenceCall = sharedInstance.conference) != null && (tLObject instanceof TLRPC.User)) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        conferenceCall.kick(user.id);
                        le2 le2Var = ed5Var.P2;
                        long j = user.id;
                        ArrayList arrayList = le2Var.o;
                        if (!arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                            le2Var.B();
                            es7.f(le2Var.C.a).k(es7.v2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
                        }
                        ed5Var.X0().k(0L, es7.m1, user, null, null, null);
                        break;
                    }
                } else if (tLObject instanceof TLRPC.User) {
                    TLRPC.User user2 = (TLRPC.User) tLObject;
                    zg7.s1(k5Var.a).d0(ed5Var.U0(), user2);
                    ed5Var.X0().k(0L, 32, user2, null, null, null);
                    break;
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                    zg7.s1(k5Var.a).e0(ed5Var.U0(), null, chat, false, false);
                    ed5Var.X0().k(0L, 32, chat, null, null, null);
                    break;
                }
                break;
            case 6:
                mg5 mg5Var = (mg5) obj2;
                mg5Var.y.f((TLRPC.User) obj);
                if (mg5Var.f.r.length() > 0) {
                    mg5Var.f.r.setText((CharSequence) null);
                    break;
                }
                break;
            case 7:
                mg5 mg5Var2 = (mg5) obj2;
                ii2 ii2Var = ((ii2[]) obj)[0];
                if (ii2Var != null && ii2Var.b()) {
                    b4 = 100;
                }
                mg5Var2.q0(b4);
                break;
            case 8:
                qi5 qi5Var = (qi5) obj2;
                xi5 a = xi5.a(qi5Var.a);
                ArrayList arrayList2 = a.f;
                int indexOf = arrayList2.indexOf((String) obj);
                if (indexOf != -1) {
                    arrayList2.remove(indexOf);
                    a.d();
                }
                qi5Var.f.O(true);
                break;
            case 10:
                ((LanguageSelectActivity) obj2).j0((mf6) obj);
                break;
            case 11:
                String str = LaunchActivity.C1;
                ((LaunchActivity) obj2).t0((sl6) obj);
                break;
            case 13:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                String str2 = LaunchActivity.C1;
                pf6.D0().d(((mf6[]) obj)[0], true, false, launchActivity.P);
                launchActivity.y0(true);
                break;
            case 17:
                j86 j86Var = (j86) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                j86Var.dismiss();
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    tL_channels_updateUsername.channel = zg7.i1((TLRPC.Chat) arrayList3.get(i3));
                    tL_channels_updateUsername.username = "";
                    ConnectionsManager.getInstance(j86Var.a).sendRequest(tL_channels_updateUsername, new s76(j86Var, b3), 64);
                }
                break;
            case 23:
                ((kj6) obj2).H.C1((TLRPC.TL_auth_authorization) ((TLObject) obj), false);
                break;
            case 24:
                nj6 nj6Var = (nj6) obj2;
                Bundle bundle = new Bundle();
                bundle.putString("email_unconfirmed_pattern", ((TLRPC.TL_auth_passwordRecovery) obj).email_pattern);
                bundle.putString("password", nj6Var.r);
                bundle.putString("requestPhone", nj6Var.s);
                bundle.putString("phoneHash", nj6Var.w);
                bundle.putString("phoneCode", nj6Var.x);
                nj6Var.E.J1(7, true, bundle, false);
                break;
            case 26:
                ((vk6) obj2).u((Context) obj);
                break;
            default:
                rl6 rl6Var = (rl6) obj2;
                ((boolean[]) obj)[0] = true;
                if (rl6Var.o()) {
                    pc pcVar = new pc(b4);
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    rl6Var.b0 = cancellationTokenSource;
                    Context context = rl6Var.getContext();
                    i2 = ((e) rl6Var.h0).currentAccount;
                    CancellationToken token = cancellationTokenSource.getToken();
                    x96 x96Var = new x96(rl6Var, cancellationTokenSource, (byte) 24);
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource(token);
                    context.getClass();
                    f43 f43Var = new f43(context, (byte) 0);
                    Runnable[] runnableArr = new Runnable[1];
                    token.onCanceledRequested(new iw3(runnableArr, (byte) 21));
                    TLRPC.TL_auth_initFirebasePnvLogin tL_auth_initFirebasePnvLogin = new TLRPC.TL_auth_initFirebasePnvLogin();
                    tL_auth_initFirebasePnvLogin.api_id = d21.d;
                    tL_auth_initFirebasePnvLogin.api_hash = d21.e;
                    ArrayList<Long> arrayList4 = new ArrayList<>();
                    for (int i4 = 0; i4 < 4; i4++) {
                        ygc h = ygc.h(i4);
                        if (h.o()) {
                            arrayList4.add(Long.valueOf(h.e()));
                        }
                    }
                    tL_auth_initFirebasePnvLogin.except_ids = arrayList4;
                    runnableArr[0] = new vu2(i2, ConnectionsManager.getInstance(i2).sendRequestTyped(tL_auth_initFirebasePnvLogin, new pc(b4), new ul4(token, taskCompletionSource, runnableArr, f43Var, context, x96Var, i2), 8), b2);
                    if (token.isCancellationRequested()) {
                        runnableArr[0].run();
                    }
                    taskCompletionSource.getTask().addOnCompleteListener(pcVar, new x54(rl6Var, cancellationTokenSource, (byte) 28)).addOnSuccessListener(pcVar, new ml6(rl6Var)).addOnFailureListener(pcVar, new ml6(rl6Var));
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
                sl6 sl6Var = ((fj6) obj2).a0;
                if (sl6Var.getParentActivity() != null) {
                    sl6Var.getParentActivity().startActivityForResult(jd4Var.h(), es7.d3);
                    break;
                }
                break;
            case 25:
                jd4 jd4Var2 = (jd4) obj;
                sl6 sl6Var2 = ((hk6) obj2).F;
                if (sl6Var2.getParentActivity() != null && !sl6Var2.getParentActivity().isFinishing()) {
                    sl6Var2.getParentActivity().startActivityForResult(jd4Var2.h(), es7.d3);
                    break;
                }
                break;
            default:
                rl6 rl6Var = (rl6) obj2;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) obj;
                pd pdVar = rl6Var.c0;
                if (pdVar != null) {
                    pdVar.dismiss();
                    rl6Var.c0 = null;
                }
                if (rl6Var.b0 == cancellationTokenSource) {
                    rl6Var.b0 = null;
                    break;
                }
                break;
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                az4 az4Var = (az4) obj2;
                String str = (String) obj;
                az4Var.getClass();
                long j = 0;
                while (i3 < arrayList.size()) {
                    j = ((oj7) arrayList.get(i3)).a;
                    az4Var.e.getSendMessagesHelper().q0(bda.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                    i3++;
                }
                rl3Var.finishFragment();
                vn0.h(j);
                break;
            default:
                k16 k16Var = (k16) obj2;
                rl3 rl3Var2 = (rl3) obj;
                s61 s61Var = null;
                while (i3 < arrayList.size()) {
                    ArrayList arrayList2 = k16Var.g0;
                    s61 s61Var2 = new s61(((oj7) arrayList.get(i3)).a, 3);
                    arrayList2.add(s61Var2);
                    i3++;
                    s61Var = s61Var2;
                }
                k16Var.e0.h(k16Var.d0, k16Var.g0);
                Bundle bundle = new Bundle();
                bundle.putInt(TeXSymbolParser.TYPE_ATTR, k16Var.d0);
                g16 g16Var = new g16(bundle, rl3Var2);
                g16Var.d = k16Var.g0;
                g16Var.Z();
                k16Var.h0.presentFragment(g16Var);
                ol.e3(new ok5(g16Var, s61Var, (byte) 15), 150L);
                break;
        }
        return true;
    }

    @Override // gxb
    public final void run() {
        pq6 pq6Var = (pq6) this.b;
        pq6Var.T.set(pq6Var.A((em4) this.c, pq6Var.N, 0));
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
