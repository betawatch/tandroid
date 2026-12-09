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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh implements vd, gi9, we9, Continuation, sw2, NativeLifecycleLock.NativePointerCallable, rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vh(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // gi9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (q41) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // sw2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.C1;
        TLRPC.UserFull Y1 = xi7.s1(launchActivity.P).Y1(user.id);
        ptc.m(user, this.b, Y1 != null && Y1.video_calls_available, launchActivity, Y1, k5.a(iArr[0]));
    }

    @Override // we9
    public final void c(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        iwb iwbVar = (iwb) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.M1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.H0) {
            boolean z = f32Var.W0;
            e eVar = f32Var.k1;
            if (z) {
                return;
            }
            e Q = eVar == null ? LaunchActivity.Q() : eVar;
            if (Q == null || (view instanceof ww4)) {
                return;
            }
            q72 q72Var = chatAttachAlertPhotoLayout.S;
            try {
                if (q72Var.d && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && i == 0 && chatAttachAlertPhotoLayout.a1) {
                    Q.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 18);
                    return;
                }
                if (chatAttachAlertPhotoLayout.b1) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, 4);
                        return;
                    } else {
                        Q.getParentActivity().requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                        return;
                    }
                }
                boolean z2 = q72Var.f;
                if (z2 && i == chatAttachAlertPhotoLayout.Y0) {
                    chatAttachAlertPhotoLayout.B0();
                    return;
                }
                boolean z3 = this.b;
                if (i == 0 && z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                    chatAttachAlertPhotoLayout.B0();
                    return;
                }
                int i3 = (!z2 || i <= chatAttachAlertPhotoLayout.Y0) ? i : i - 1;
                if (chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1 && z3) {
                    i3--;
                }
                kw1 kw1Var = null;
                if (chatAttachAlertPhotoLayout.v1) {
                    if (i3 == 0) {
                        if (!(view instanceof yc0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.K0((yc0) view, null, 0L);
                        f32Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof hu6) {
                    final hu6 hu6Var = (hu6) allPhotosArray.get(i3);
                    if (!hu6Var.h()) {
                        chatAttachAlertPhotoLayout.y1 = hu6Var;
                        final int i4 = i3;
                        hu6Var.j(new Runnable() { // from class: t62
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                f32 f32Var2 = chatAttachAlertPhotoLayout2.d;
                                hu6 hu6Var2 = chatAttachAlertPhotoLayout2.y1;
                                hu6 hu6Var3 = hu6Var;
                                if (hu6Var2 == hu6Var3) {
                                    chatAttachAlertPhotoLayout2.y1 = null;
                                    if (f32Var2.W0 || !f32Var2.isShowing() || f32Var2.H1 != chatAttachAlertPhotoLayout2 || PhotoViewer.r0().V0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != hu6Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.x1.c(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                z22 z22Var = f32Var.d3;
                if (z22Var != null && z22Var.z0() && (allPhotosArray.get(i3) instanceof hu6)) {
                    hu6 hu6Var2 = (hu6) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (hu6Var2 != null) {
                        chatAttachAlertPhotoLayout.e0(hu6Var2, -1);
                    }
                    f32Var.C();
                    f32Var.d3.x0(7, true, true, 0, 0, 0L, f32Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.K1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.r0().T1(null, Q, iwbVar);
                PhotoViewer.r0().U1(f32Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i5 = f32Var.W2;
                boolean z4 = f32Var.X2;
                r0.h = i5;
                r0.n = z4;
                if (f32Var.G0 && f32Var.H0) {
                    i2 = 11;
                    if (eVar instanceof kw1) {
                        kw1Var = (kw1) eVar;
                    }
                } else if (f32Var.Z1 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof kw1) {
                        kw1Var = (kw1) eVar;
                    } else if (!f32Var.X0) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!f32Var.d3.w()) {
                    bm.w1(Q.getFragmentView().findFocus());
                    f32Var.j(f32Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof hu6) {
                        ((hu6) obj).a = f32Var.j0().getText();
                    }
                    if (obj instanceof lu6) {
                        ((lu6) obj).I = f32Var.j0().getText();
                    }
                }
                if (f32Var.R0 != null) {
                    f32Var.R0.e = allPhotosArray.get(i3) instanceof hu6 ? ((hu6) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof hu6) && ((hu6) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof hu6) && chatAttachAlertPhotoLayout.m0((hu6) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.I0(i3, false);
                }
                bm.g3(new u62(chatAttachAlertPhotoLayout, i2, Q, allPhotosArray, i3, kw1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // rfc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        h3b h3bVar = (h3b) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP;
        gettmppassword.period = 600;
        ConnectionsManager.getInstance(h3bVar.a).sendRequest(gettmppassword, new c1b(h3bVar, twoStepVerificationActivity, this.b, (byte) 0));
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull Y1 = eVar.getMessagesController().Y1(user.id);
                ptc.m(user, z, Y1 != null && Y1.video_calls_available, eVar.getParentActivity(), Y1, eVar.getAccountInstance());
                break;
            case 1:
                d61 d61Var = (d61) this.c;
                (!this.b ? d61Var.k : d61Var.j).remove(Long.valueOf(((sgc) this.d).y));
                d61Var.e.run();
                break;
            case 2:
                ta1 ta1Var = (ta1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    ta1Var.getClass();
                    boolean z3 = zArr[0];
                    TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                    tL_messages_deletePhoneCallHistory.revoke = z3;
                    ta1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new ca1(b, ta1Var, z3));
                    ta1Var.x.clear();
                    ta1Var.y = false;
                    ta1Var.F = true;
                    ta1Var.w.setVisibility(8);
                    ta1Var.c.h3.O(true);
                } else {
                    ta1Var.getMessagesController().X(new ArrayList(ta1Var.H), null, null, 0L, 0, zArr[0], 0);
                }
                ta1Var.e0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                w88 w88Var = (w88) this.c;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) this.d;
                boolean z4 = this.b;
                w88Var.B1();
                w88Var.c1(tL_secureRequiredType, null, null, true, new n78(w88Var, (byte) 4), new q78(w88Var, (byte) 6), z4);
                break;
            case 4:
                ((xf1) this.c).a.o0((TLRPC.TL_username) this.d, this.b, true);
                break;
            case 6:
                qb2 qb2Var = (qb2) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                boolean z5 = this.b;
                sb2 sb2Var = qb2Var.a;
                sb2Var.G1(tL_username, z5, true);
                sb2Var.j3.b0();
                break;
            case 8:
                zi4 zi4Var = (zi4) this.c;
                qi4 qi4Var = (qi4) this.d;
                boolean z6 = this.b;
                short s = qi4Var.j;
                if (s > 0) {
                    zi4Var.E &= ~s;
                } else {
                    (z6 ? zi4Var.G : zi4Var.H).remove(Long.valueOf(qi4Var.h));
                }
                zi4Var.m0();
                zi4Var.C0();
                zi4Var.l0(true);
                if (z6) {
                    zi4Var.t0(1, false);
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
                    alertDialog$Builder.a.S = kh6.M0(2131745734, null);
                    alertDialog$Builder.a.U = kh6.M0(2131747869, "NoMailInstalled");
                    alertDialog$Builder.j(kh6.M0(2131747497, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (j5f.a() && ((Integer) task.getResult()).intValue() == 402) ? i37.d((Context) this.c, (Intent) this.d, this.b).continueWith(new tc((byte) 1), new hu3((byte) 21)) : task;
    }

    public /* synthetic */ vh(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ vh(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
