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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi implements we, tr9, jo9, Continuation, kz2, NativeLifecycleLock.NativePointerCallable, jsc {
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

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // tr9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (h61) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // kz2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.J1;
        TLRPC.UserFull b2 = pq7.v1(launchActivity.S).b2(user.id);
        d8d.m(user, this.b, b2 != null && b2.video_calls_available, launchActivity, b2, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // jo9
    public final void f(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        h8c h8cVar = (h8c) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        a52 a52Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z = a52Var.Z0;
            e eVar = a52Var.n1;
            if (z) {
                return;
            }
            e R = eVar == null ? LaunchActivity.R() : eVar;
            if (R == null || (view instanceof t25)) {
                return;
            }
            n92 n92Var = chatAttachAlertPhotoLayout.V;
            try {
                if (n92Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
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
                boolean z2 = n92Var.f;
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
                yx1 yx1Var = null;
                if (chatAttachAlertPhotoLayout.E1) {
                    if (i3 == 0) {
                        if (!(view instanceof ke0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.Q0((ke0) view, null, 0L);
                        a52Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof a27) {
                    final a27 a27Var = (a27) allPhotosArray.get(i3);
                    if (!a27Var.h()) {
                        chatAttachAlertPhotoLayout.H1 = a27Var;
                        final int i4 = i3;
                        a27Var.j(new Runnable() { // from class: p82
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                a52 a52Var2 = chatAttachAlertPhotoLayout2.d;
                                a27 a27Var2 = chatAttachAlertPhotoLayout2.H1;
                                a27 a27Var3 = a27Var;
                                if (a27Var2 == a27Var3) {
                                    chatAttachAlertPhotoLayout2.H1 = null;
                                    if (a52Var2.Z0 || !a52Var2.isShowing() || a52Var2.K1 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().W0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != a27Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.G1.f(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                u42 u42Var = a52Var.g3;
                if (u42Var != null && u42Var.N0() && (allPhotosArray.get(i3) instanceof a27)) {
                    a27 a27Var2 = (a27) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (a27Var2 != null) {
                        chatAttachAlertPhotoLayout.e0(a27Var2, -1);
                    }
                    a52Var.C();
                    a52Var.g3.J0(7, true, true, 0, 0, 0L, a52Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.U1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().U1(null, R, h8cVar);
                PhotoViewer.r0().V1(a52Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = a52Var.Z2;
                boolean z4 = a52Var.a3;
                r0.h = i5;
                r0.n = z4;
                if (a52Var.J0 && a52Var.K0) {
                    i2 = 11;
                    if (eVar instanceof yx1) {
                        yx1Var = (yx1) eVar;
                    }
                } else if (a52Var.c2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof yx1) {
                        yx1Var = (yx1) eVar;
                    } else if (!a52Var.a1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!a52Var.g3.K()) {
                    cn.x1(R.getFragmentView().findFocus());
                    a52Var.j(a52Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof a27) {
                        ((a27) obj).a = a52Var.i0().getText();
                    }
                    if (obj instanceof e27) {
                        ((e27) obj).I = a52Var.i0().getText();
                    }
                }
                if (a52Var.U0 != null) {
                    a52Var.U0.e = allPhotosArray.get(i3) instanceof a27 ? ((a27) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof a27) && ((a27) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof a27) && chatAttachAlertPhotoLayout.n0((a27) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.O0(i3, false);
                }
                cn.h3(new q82(chatAttachAlertPhotoLayout, i2, R, allPhotosArray, i3, yx1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // jsc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        meb mebVar = (meb) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TLMethod_account_getTmpPassword tLMethod_account_getTmpPassword = new TLMethod_account_getTmpPassword();
        tLMethod_account_getTmpPassword.password = tL_inputCheckPasswordSRP;
        tLMethod_account_getTmpPassword.period = 600;
        ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod_account_getTmpPassword, new rab(mebVar, twoStepVerificationActivity, this.b, (byte) 1));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (vkf.a() && ((Integer) task.getResult()).intValue() == 402) ? ab7.c((Context) this.c, (Intent) this.d, this.b).continueWith(new oc((byte) 1), new hv3((byte) 25)) : task;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull b2 = eVar.getMessagesController().b2(user.id);
                d8d.m(user, z, b2 != null && b2.video_calls_available, eVar.getParentActivity(), b2, eVar.getAccountInstance());
                break;
            case 1:
                u71 u71Var = (u71) this.c;
                (!this.b ? u71Var.k : u71Var.j).remove(Long.valueOf(((htc) this.d).y));
                u71Var.e.run();
                break;
            case 2:
                mc1 mc1Var = (mc1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    mc1Var.getClass();
                    boolean z3 = zArr[0];
                    TLMethod_messages_deletePhoneCallHistory tLMethod_messages_deletePhoneCallHistory = new TLMethod_messages_deletePhoneCallHistory();
                    tLMethod_messages_deletePhoneCallHistory.revoke = z3;
                    mc1Var.getConnectionsManager().sendRequest(tLMethod_messages_deletePhoneCallHistory, new vb1(b, mc1Var, z3));
                    mc1Var.x.clear();
                    mc1Var.y = false;
                    mc1Var.I = true;
                    mc1Var.w.setVisibility(8);
                    mc1Var.c.j3.O(true);
                } else {
                    mc1Var.getMessagesController().X(new ArrayList(mc1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                mc1Var.l0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                wh8 wh8Var = (wh8) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                wh8Var.J1();
                wh8Var.k1(tL_secureRequiredType, null, null, true, new mg8(wh8Var, (byte) 4), new pg8(wh8Var, (byte) 6), z4);
                break;
            case 4:
                ((rh1) this.c).a.w0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                vd2 vd2Var = (vd2) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                xd2 xd2Var = vd2Var.a;
                xd2Var.H1(tL_username, z5, true);
                xd2Var.l3.i0();
                break;
            case 8:
                go4 go4Var = (go4) this.c;
                yn4 yn4Var = (yn4) this.d;
                boolean z6 = this.b;
                short s = yn4Var.j;
                if (s > 0) {
                    go4Var.H &= ~s;
                } else {
                    (z6 ? go4Var.J : go4Var.K).remove(Long.valueOf(yn4Var.h));
                }
                go4Var.t0();
                go4Var.K0();
                go4Var.s0(true);
                if (z6) {
                    go4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = xo6.M0(2131745629, null);
                    alertDialog$Builder.a.X = xo6.M0(2131747765, "NoMailInstalled");
                    alertDialog$Builder.j(xo6.M0(2131747393, "OK"), null);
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

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
