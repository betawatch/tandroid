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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi implements ve, nr9, do9, Continuation, cz2, NativeLifecycleLock.NativePointerCallable, nbe {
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

    @Override // nr9
    public final Object a() {
        Object lambda$onCarHardwareResult$0;
        lambda$onCarHardwareResult$0 = ((CarResultStub) this.c).lambda$onCarHardwareResult$0(this.b, (b61) this.d);
        return lambda$onCarHardwareResult$0;
    }

    @Override // cz2
    public final void b(TLRPC.User user) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        int[] iArr = (int[]) this.d;
        String str = LaunchActivity.I1;
        TLRPC.UserFull c2 = kq7.w1(launchActivity.S).c2(user.id);
        lre.m(user, this.b, c2 != null && c2.video_calls_available, launchActivity, c2, k5.a(iArr[0]));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setTrack$1;
        lambda$setTrack$1 = ((RtpSender) this.c).lambda$setTrack$1((MediaStreamTrack) this.d, this.b, j);
        return lambda$setTrack$1;
    }

    @Override // do9
    public final void d(final float f, final float f2, final int i, final View view) {
        int i2;
        final ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.c;
        krd krdVar = (krd) this.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.W1;
        HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
        t42 t42Var = chatAttachAlertPhotoLayout.d;
        if (chatAttachAlertPhotoLayout.K0) {
            boolean z = t42Var.Z0;
            e eVar = t42Var.n1;
            if (z) {
                return;
            }
            e R = eVar == null ? LaunchActivity.R() : eVar;
            if (R == null || (view instanceof n25)) {
                return;
            }
            g92 g92Var = chatAttachAlertPhotoLayout.V;
            try {
                if (g92Var.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1 && i == 0 && chatAttachAlertPhotoLayout.j1) {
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
                boolean z2 = g92Var.f;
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
                rx1 rx1Var = null;
                if (chatAttachAlertPhotoLayout.E1) {
                    if (i3 == 0) {
                        if (!(view instanceof ie0)) {
                            return;
                        }
                        chatAttachAlertPhotoLayout.Q0((ie0) view, null, 0L);
                        t42Var.dismiss();
                    }
                    i3--;
                }
                List<Object> allPhotosArray = chatAttachAlertPhotoLayout.getAllPhotosArray();
                if (i3 < 0 || i3 >= allPhotosArray.size()) {
                    return;
                }
                if (allPhotosArray.get(i3) instanceof t17) {
                    final t17 t17Var = (t17) allPhotosArray.get(i3);
                    if (!t17Var.h()) {
                        chatAttachAlertPhotoLayout.H1 = t17Var;
                        final int i4 = i3;
                        t17Var.j(new Runnable() { // from class: i82
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ChatAttachAlertPhotoLayout.this;
                                t42 t42Var2 = chatAttachAlertPhotoLayout2.d;
                                t17 t17Var2 = chatAttachAlertPhotoLayout2.H1;
                                t17 t17Var3 = t17Var;
                                if (t17Var2 == t17Var3) {
                                    chatAttachAlertPhotoLayout2.H1 = null;
                                    if (t42Var2.Z0 || !t42Var2.isShowing() || t42Var2.K1 != chatAttachAlertPhotoLayout2 || PhotoViewer.s0().W0()) {
                                        return;
                                    }
                                    List<Object> allPhotosArray2 = chatAttachAlertPhotoLayout2.getAllPhotosArray();
                                    int size = allPhotosArray2.size();
                                    int i5 = i4;
                                    if (i5 >= size || allPhotosArray2.get(i5) != t17Var3) {
                                        return;
                                    }
                                    chatAttachAlertPhotoLayout2.G1.d(f, f2, i, view);
                                }
                            }
                        }, true);
                        return;
                    }
                }
                n42 n42Var = t42Var.g3;
                if (n42Var != null && n42Var.K0() && (allPhotosArray.get(i3) instanceof t17)) {
                    t17 t17Var2 = (t17) allPhotosArray.get(i3);
                    hashMap.clear();
                    if (t17Var2 != null) {
                        chatAttachAlertPhotoLayout.f0(t17Var2, -1);
                    }
                    t42Var.B();
                    t42Var.g3.J0(7, true, true, 0, 0, 0L, t42Var.w0(), false, 0L);
                    hashMap.clear();
                    ChatAttachAlertPhotoLayout.U1.clear();
                    arrayList.clear();
                    hashMap.clear();
                    return;
                }
                PhotoViewer.s0().U1(null, R, krdVar);
                PhotoViewer.s0().V1(t42Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i5 = t42Var.Z2;
                boolean z4 = t42Var.a3;
                s0.h = i5;
                s0.n = z4;
                if (t42Var.J0 && t42Var.K0) {
                    i2 = 11;
                    if (eVar instanceof rx1) {
                        rx1Var = (rx1) eVar;
                    }
                } else if (t42Var.c2 != 0) {
                    i2 = 1;
                } else {
                    if (eVar instanceof rx1) {
                        rx1Var = (rx1) eVar;
                    } else if (!t42Var.a1) {
                        i2 = 4;
                    }
                    i2 = 0;
                }
                if (!t42Var.g3.I()) {
                    an.x1(R.getFragmentView().findFocus());
                    t42Var.j(t42Var.b.findFocus());
                }
                if (hashMap.size() > 0 && arrayList.size() > 0) {
                    Object obj = hashMap.get(arrayList.get(0));
                    if (obj instanceof t17) {
                        ((t17) obj).a = t42Var.j0().getText();
                    }
                    if (obj instanceof x17) {
                        ((x17) obj).I = t42Var.j0().getText();
                    }
                }
                if (t42Var.U0 != null) {
                    t42Var.U0.e = allPhotosArray.get(i3) instanceof t17 ? ((t17) allPhotosArray.get(i3)).b : false;
                }
                boolean z5 = (allPhotosArray.get(i3) instanceof t17) && ((t17) allPhotosArray.get(i3)).M;
                Object obj2 = allPhotosArray.get(i3);
                if ((obj2 instanceof t17) && chatAttachAlertPhotoLayout.o0((t17) obj2)) {
                    return;
                }
                if (z5) {
                    chatAttachAlertPhotoLayout.O0(i3, false);
                }
                an.i3(new j82(chatAttachAlertPhotoLayout, i2, R, allPhotosArray, i3, rx1Var), z5 ? 250L : 0L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // nbe
    public final void e(d4c d4cVar) {
        geb gebVar = (geb) this.c;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.d;
        zsc zscVar = new zsc();
        zscVar.password = d4cVar;
        zscVar.period = 600;
        ConnectionsManager.getInstance(gebVar.a).sendRequest(zscVar, new kab(gebVar, twoStepVerificationActivity, this.b, (byte) 1));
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
                lre.m(user, z, c2 != null && c2.video_calls_available, eVar.getParentActivity(), c2, eVar.getAccountInstance());
                break;
            case 1:
                o71 o71Var = (o71) this.c;
                (!this.b ? o71Var.k : o71Var.j).remove(Long.valueOf(((lce) this.d).y));
                o71Var.e.run();
                break;
            case 2:
                gc1 gc1Var = (gc1) this.c;
                boolean z2 = this.b;
                boolean[] zArr = (boolean[]) this.d;
                if (z2) {
                    gc1Var.getClass();
                    boolean z3 = zArr[0];
                    i4d i4dVar = new i4d();
                    i4dVar.revoke = z3;
                    gc1Var.getConnectionsManager().sendRequest(i4dVar, new pb1(b, gc1Var, z3));
                    gc1Var.x.clear();
                    gc1Var.y = false;
                    gc1Var.I = true;
                    gc1Var.w.setVisibility(8);
                    gc1Var.c.j3.O(true);
                } else {
                    gc1Var.getMessagesController().X(new ArrayList(gc1Var.K), null, null, 0L, 0, zArr[0], 0);
                }
                gc1Var.m0(false);
                break;
            case 3:
            case 5:
            case 7:
            case 9:
            default:
                rh8 rh8Var = (rh8) this.c;
                e8c e8cVar = (e8c) this.d;
                boolean z4 = this.b;
                rh8Var.J1();
                rh8Var.k1(e8cVar, null, null, true, new hg8(rh8Var, (byte) 5), new kg8(rh8Var, (byte) 6), z4);
                break;
            case 4:
                ((mh1) this.c).a.w0((cgc) this.d, this.b, true);
                break;
            case 6:
                od2 od2Var = (od2) this.c;
                cgc cgcVar = (cgc) this.d;
                boolean z5 = this.b;
                pd2 pd2Var = od2Var.a;
                pd2Var.I1(cgcVar, z5, true);
                pd2Var.l3.j0();
                break;
            case 8:
                zn4 zn4Var = (zn4) this.c;
                rn4 rn4Var = (rn4) this.d;
                boolean z6 = this.b;
                short s = rn4Var.j;
                if (s > 0) {
                    zn4Var.H &= ~s;
                } else {
                    (z6 ? zn4Var.J : zn4Var.K).remove(Long.valueOf(rn4Var.h));
                }
                zn4Var.u0();
                zn4Var.K0();
                zn4Var.t0(true);
                if (z6) {
                    zn4Var.B0(1, false);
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
                    alertDialog$Builder.a.V = qo6.M0(2131745632, null);
                    alertDialog$Builder.a.X = qo6.M0(2131747768, "NoMailInstalled");
                    alertDialog$Builder.j(qo6.M0(2131747396, "OK"), null);
                    eVar2.showDialog(alertDialog$Builder.a);
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (c4h.a() && ((Integer) task.getResult()).intValue() == 402) ? sa7.b((Context) this.c, (Intent) this.d, this.b).continueWith(new oc((byte) 1), new bv3((byte) 25)) : task;
    }

    @Override // do9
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

    @Override // do9
    public final void q(View view, float f, float f2) {
    }
}
