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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi implements ve, oq9, en9, Continuation, bz2, NativeLifecycleLock.NativePointerCallable, bae {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vi(String str, e eVar, boolean z) {
        this.a = (byte) 10;
        this.b = z;
        this.d = str;
        this.c = eVar;
    }

    @Override // oq9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (a61) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // bz2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        TLRPC.UserFull c2 = wp7.w1(launchActivity.S).c2(user.id);
        wpe.m(user, this.b, c2 != null && c2.video_calls_available, launchActivity, c2, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // en9
    public final void d(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        bqd bqdVar = (bqd) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z = s42Var.Z0;
            e eVar = s42Var.n1;
            if (z) {
                return;
            }
            e R = eVar == null ? LaunchActivity.R() : eVar;
            if (R == null || (view instanceof m25)) {
                return;
            }
            f92 f92Var = chatAttachAlertPhotoLayout.V;
            try {
                if (f92Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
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
                boolean z2 = f92Var.f;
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
                qx1 qx1Var = null;
                if (chatAttachAlertPhotoLayout.E1) {
                    if (i3 == 0) {
                        if (!(view instanceof ie0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.Q0((ie0) view, null, 0L);
                        s42Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof f17) {
                    final f17 f17Var = (f17) allPhotosArray.get(i3);
                    if (!f17Var.h()) {
                        chatAttachAlertPhotoLayout.H1 = f17Var;
                        final int i4 = i3;
                        f17Var.j(new Runnable() { // from class: h82
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                s42 s42Var2 = chatAttachAlertPhotoLayout2.d;
                                f17 f17Var2 = chatAttachAlertPhotoLayout2.H1;
                                f17 f17Var3 = f17Var;
                                if (f17Var2 == f17Var3) {
                                    chatAttachAlertPhotoLayout2.H1 = null;
                                    if (s42Var2.Z0 || !s42Var2.isShowing() || s42Var2.K1 != chatAttachAlertPhotoLayout2 || PhotoViewer.s0().W0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != f17Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.G1.d(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                m42 m42Var = s42Var.g3;
                if (m42Var != null && m42Var.J0() && (allPhotosArray.get(i3) instanceof f17)) {
                    f17 f17Var2 = (f17) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (f17Var2 != null) {
                        chatAttachAlertPhotoLayout.f0(f17Var2, -1);
                    }
                    s42Var.B();
                    s42Var.g3.I0(7, true, true, 0, 0, 0L, s42Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.U1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.s0().U1(null, R, bqdVar);
                PhotoViewer.s0().V1(s42Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i5 = s42Var.Z2;
                boolean z4 = s42Var.a3;
                s0.h = i5;
                s0.n = z4;
                if (s42Var.J0 && s42Var.K0) {
                    i2 = 11;
                    if (eVar instanceof qx1) {
                        qx1Var = (qx1) eVar;
                    }
                } else if (s42Var.c2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof qx1) {
                        qx1Var = (qx1) eVar;
                    } else if (!s42Var.a1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!s42Var.g3.I()) {
                    an.x1(R.getFragmentView().findFocus());
                    s42Var.j(s42Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof f17) {
                        ((f17) obj).a = s42Var.j0().getText();
                    }
                    if (obj instanceof j17) {
                        ((j17) obj).I = s42Var.j0().getText();
                    }
                }
                if (s42Var.U0 != null) {
                    s42Var.U0.e = allPhotosArray.get(i3) instanceof f17 ? ((f17) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof f17) && ((f17) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof f17) && chatAttachAlertPhotoLayout.o0((f17) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.O0(i3, false);
                }
                an.i3(new i82(chatAttachAlertPhotoLayout, i2, R, allPhotosArray, i3, qx1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // bae
    public final void e(w2c w2cVar) {
        hdb hdbVar = (hdb) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        rrc rrcVar = new rrc();
        rrcVar.password = w2cVar;
        rrcVar.period = 600;
        ConnectionsManager.getInstance(hdbVar.a).sendRequest(rrcVar, new l9b(hdbVar, twoStepVerificationActivity, this.b, (byte) 1));
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = 0;
        switch (this.a) {
            case 0:
                e eVar = (e) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                boolean z = this.b;
                TLRPC.UserFull c2 = eVar.getMessagesController().c2(user.id);
                wpe.m(user, z, c2 != null && c2.video_calls_available, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                break;
            case 1:
                n71 n71Var = (n71) this.c;
                (!this.b ? n71Var.k : n71Var.j).remove(Long.valueOf(((zae) this.d).y));
                n71Var.e.run();
                break;
            case 2:
                fc1 fc1Var = (fc1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    fc1Var.getClass();
                    boolean z3 = zArr[0];
                    a3d a3dVar = new a3d();
                    a3dVar.revoke = z3;
                    fc1Var.getConnectionsManager().sendRequest(a3dVar, new ob1(b, fc1Var, z3));
                    fc1Var.x.clear();
                    fc1Var.y = false;
                    fc1Var.I = true;
                    fc1Var.w.setVisibility(8);
                    fc1Var.c.j3.O(true);
                } else {
                    fc1Var.getMessagesController().X(new ArrayList(fc1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                fc1Var.m0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                rg8 rg8Var = (rg8) this.c;
                w6c w6cVar = (w6c) this.d;
                boolean z4 = this.b;
                rg8Var.J1();
                rg8Var.k1(w6cVar, null, null, true, new hf8(rg8Var, (byte) 5), new kf8(rg8Var, (byte) 6), z4);
                break;
            case 4:
                ((lh1) this.c).a.w0((uec) this.d, this.b, true);
                break;
            case 6:
                nd2 nd2Var = (nd2) this.c;
                uec uecVar = (uec) this.d;
                boolean z5 = this.b;
                od2 od2Var = nd2Var.a;
                od2Var.I1(uecVar, z5, true);
                od2Var.l3.j0();
                break;
            case 8:
                yn4 yn4Var = (yn4) this.c;
                qn4 qn4Var = (qn4) this.d;
                boolean z6 = this.b;
                short s = qn4Var.j;
                if (s > 0) {
                    yn4Var.H &= ~s;
                } else {
                    (z6 ? yn4Var.J : yn4Var.K).remove(Long.valueOf(qn4Var.h));
                }
                yn4Var.u0();
                yn4Var.K0();
                yn4Var.t0(true);
                if (z6) {
                    yn4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = oo6.M0(2131745632, null);
                    alertDialog$Builder.a.X = oo6.M0(2131747768, "NoMailInstalled");
                    alertDialog$Builder.j(oo6.M0(2131747396, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (p2h.a() && ((Integer) task.getResult()).intValue() == 402) ? ea7.b((Context) this.c, (Intent) this.d, this.b).continueWith(new oc((byte) 1), new av3((byte) 26)) : task;
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ vi(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ vi(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
