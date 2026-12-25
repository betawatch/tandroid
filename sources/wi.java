// default package

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import androidx.car.app.hardware.common.CarResultStub;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getTmpPassword;
import org.telegram.tlgen.TLMethod_messages_deletePhoneCallHistory;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi implements we, tq9, jn9, Continuation, iz2, NativeLifecycleLock.NativePointerCallable, arc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wi(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // jn9
    public final boolean G(View view) {
        return false;
    }

    @Override // tq9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (f61) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // iz2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        TLRPC.UserFull c2 = cq7.w1(launchActivity.S).c2(user.id);
        t6d.m(user, this.b, c2 != null && c2.video_calls_available, launchActivity, c2, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // jn9
    public final void f(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        z6c z6cVar = (z6c) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        y42 y42Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z = y42Var.Z0;
            e eVar = y42Var.n1;
            if (z) {
                return;
            }
            e R = eVar == null ? LaunchActivity.R() : eVar;
            if (R == null || (view instanceof r25)) {
                return;
            }
            l92 l92Var = chatAttachAlertPhotoLayout.V;
            try {
                if (l92Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
                    R.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    return;
                }
                if (chatAttachAlertPhotoLayout.k1) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        R.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        return;
                    } else {
                        R.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                boolean z2 = l92Var.f;
                if (z2 && i == chatAttachAlertPhotoLayout.a1) {
                    chatAttachAlertPhotoLayout.H0();
                    return;
                }
                boolean z3 = this.b;
                if (i == 0 && z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                    chatAttachAlertPhotoLayout.H0();
                    return;
                }
                int i3 = (!z2 || i <= chatAttachAlertPhotoLayout.a1) ? i : i - 1;
                if (chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && z3) {
                    i3--;
                }
                wx1 wx1Var = null;
                if (chatAttachAlertPhotoLayout.E1) {
                    if (i3 == 0) {
                        if (!(view instanceof ke0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.Q0((ke0) view, null, 0L);
                        y42Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof l17) {
                    final l17 l17Var = (l17) allPhotosArray.get(i3);
                    if (!l17Var.h()) {
                        chatAttachAlertPhotoLayout.H1 = l17Var;
                        final int i4 = i3;
                        l17Var.j(new Runnable() { // from class: n82
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                y42 y42Var2 = chatAttachAlertPhotoLayout2.d;
                                l17 l17Var2 = chatAttachAlertPhotoLayout2.H1;
                                l17 l17Var3 = l17Var;
                                if (l17Var2 == l17Var3) {
                                    chatAttachAlertPhotoLayout2.H1 = null;
                                    if (y42Var2.Z0 || !y42Var2.isShowing() || y42Var2.K1 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().W0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != l17Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.G1.f(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                s42 s42Var = y42Var.g3;
                if (s42Var != null && s42Var.M0() && (allPhotosArray.get(i3) instanceof l17)) {
                    l17 l17Var2 = (l17) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (l17Var2 != null) {
                        chatAttachAlertPhotoLayout.e0(l17Var2, -1);
                    }
                    y42Var.C();
                    y42Var.g3.I0(7, true, true, 0, 0, 0L, y42Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.U1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().U1(null, R, z6cVar);
                PhotoViewer.r0().V1(y42Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = y42Var.Z2;
                boolean z4 = y42Var.a3;
                r0.h = i5;
                r0.n = z4;
                if (y42Var.J0 && y42Var.K0) {
                    i2 = 11;
                    if (eVar instanceof wx1) {
                        wx1Var = (wx1) eVar;
                    }
                } else if (y42Var.c2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof wx1) {
                        wx1Var = (wx1) eVar;
                    } else if (!y42Var.a1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!y42Var.g3.K()) {
                    cn.x1(R.getFragmentView().findFocus());
                    y42Var.j(y42Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof l17) {
                        ((l17) obj).a = y42Var.i0().getText();
                    }
                    if (obj instanceof p17) {
                        ((p17) obj).I = y42Var.i0().getText();
                    }
                }
                if (y42Var.U0 != null) {
                    y42Var.U0.e = allPhotosArray.get(i3) instanceof l17 ? ((l17) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof l17) && ((l17) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof l17) && chatAttachAlertPhotoLayout.n0((l17) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.O0(i3, false);
                }
                cn.h3(new o82(chatAttachAlertPhotoLayout, i2, R, allPhotosArray, i3, wx1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // arc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ndb ndbVar = (ndb) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
        tLMethod_account_getTmpPassword.password = tL_inputCheckPasswordSRP;
        tLMethod_account_getTmpPassword.period = 600;
        ConnectionsManager.getInstance(ndbVar.a).sendRequest(tLMethod_account_getTmpPassword, new s9b(ndbVar, twoStepVerificationActivity, this.b, (byte) 1));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (njf.a() && ((Integer) task.getResult()).intValue() == 402) ? la7.c((Context) this.c, (Intent) this.d, this.b).continueWith(new oc((byte) 1), new fv3((byte) 26)) : task;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull c2 = eVar.getMessagesController().c2(user.id);
                t6d.m(user, z, c2 != null && c2.video_calls_available, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                break;
            case 1:
                s71 s71Var = (s71) this.c;
                (!this.b ? s71Var.k : s71Var.j).remove(Long.valueOf(((yrc) this.d).y));
                s71Var.e.run();
                break;
            case 2:
                kc1 kc1Var = (kc1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    kc1Var.getClass();
                    boolean z3 = zArr[0];
                    TLMethod_messages_deletePhoneCallHistory tLMethod_messages_deletePhoneCallHistory = new TLMethod_messages_deletePhoneCallHistory();
                    tLMethod_messages_deletePhoneCallHistory.revoke = z3;
                    kc1Var.getConnectionsManager().sendRequest(tLMethod_messages_deletePhoneCallHistory, new tb1(b, kc1Var, z3));
                    kc1Var.x.clear();
                    kc1Var.y = false;
                    kc1Var.I = true;
                    kc1Var.w.setVisibility(8);
                    kc1Var.c.j3.O(true);
                } else {
                    kc1Var.getMessagesController().X(new ArrayList(kc1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                kc1Var.l0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                wg8 wg8Var = (wg8) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                wg8Var.J1();
                wg8Var.k1(tL_secureRequiredType, null, null, true, new mf8(wg8Var, (byte) 4), new pf8(wg8Var, (byte) 6), z4);
                break;
            case 4:
                ((ph1) this.c).a.w0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                ud2 ud2Var = (ud2) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                wd2 wd2Var = ud2Var.a;
                wd2Var.I1(tL_username, z5, true);
                wd2Var.l3.i0();
                break;
            case 8:
                eo4 eo4Var = (eo4) this.c;
                wn4 wn4Var = (wn4) this.d;
                boolean z6 = this.b;
                short s = wn4Var.j;
                if (s > 0) {
                    eo4Var.H &= ~s;
                } else {
                    (z6 ? eo4Var.J : eo4Var.K).remove(Long.valueOf(wn4Var.h));
                }
                eo4Var.t0();
                eo4Var.K0();
                eo4Var.s0(true);
                if (z6) {
                    eo4Var.B0(1, false);
                    break;
                }
                break;
            case 10:
                boolean z7 = this.b;
                String str = (String) this.d;
                e eVar2 = (e) this.c;
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    Locale locale = Locale.US;
                    String str2 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    Intent intent = new Intent("android.intent.action.SENDTO");
                    intent.setData(Uri.parse("mailto:"));
                    intent.putExtra("android.intent.extra.EMAIL", new String[]{z7 ? "recover@telegram.org" : "login@stel.com"});
                    if (z7) {
                        intent.putExtra("android.intent.extra.SUBJECT", "Banned phone number: " + str);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str + "\nBut Telegram says it's banned. Please help.\n\nApp version: " + str2 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    } else {
                        intent.putExtra("android.intent.extra.SUBJECT", "Invalid phone number: " + str);
                        intent.putExtra("android.intent.extra.TEXT", "I'm trying to use my mobile phone number: " + str + "\nBut Telegram says it's invalid. Please help.\n\nApp version: " + str2 + "\nOS version: SDK " + Build.VERSION.SDK_INT + "\nDevice Name: " + Build.MANUFACTURER + Build.MODEL + "\nLocale: " + Locale.getDefault());
                    }
                    eVar2.getParentActivity().startActivity(Intent.createChooser(intent, "Send email..."));
                    break;
                } catch (Exception unused) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                    alertDialog$Builder.a.V = uo6.M0(2131745632, null);
                    alertDialog$Builder.a.X = uo6.M0(2131747768, "NoMailInstalled");
                    alertDialog$Builder.j(uo6.M0(2131747396, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    public /* synthetic */ wi(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ wi(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
    }
}
