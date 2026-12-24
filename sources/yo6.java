// default package

import android.app.Activity;
import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class yo6 implements vd, e4c, ru6, ky, cw2, z67, bk7, qh9, jg3, x03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ru6
    public final int a(Object obj) {
        Context context = (Context) this.b;
        is4 is4Var = (is4) this.c;
        ku6 ku6Var = (ku6) obj;
        String str = ku6Var.b;
        return ((str.equals(is4Var.t) || str.equals(su6.c(is4Var))) && ku6Var.c(context, is4Var, false) && ku6Var.d(is4Var)) ? 1 : 0;
    }

    @Override // cw2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 4:
                c77 c77Var = (c77) obj3;
                bfc bfcVar = (bfc) obj2;
                br8 br8Var = (br8) obj;
                pv5 pv5Var = bfcVar.H;
                if (!pv5Var.isEmpty()) {
                    afc c = bfcVar.a().c();
                    xmc it = pv5Var.values().iterator();
                    while (it.hasNext()) {
                        yec yecVar = (yec) it.next();
                        sec secVar = (sec) c77Var.d.n.get(yecVar.a.b);
                        if (secVar == null || yecVar.a.a != secVar.a) {
                            c.a(yecVar);
                        } else {
                            c.a(new yec(secVar, yecVar.b));
                        }
                    }
                    bfcVar = c.b();
                }
                br8Var.M(bfcVar);
                break;
            case 5:
                c77 c77Var2 = (c77) obj3;
                Surface surface = (Surface) obj2;
                br8 br8Var2 = (br8) obj;
                ((i57) c77Var2.a.get()).getClass();
                if (surface != null) {
                    a77 a77Var = new a77(surface);
                    c77Var2.n = a77Var;
                    br8Var2.Q(a77Var);
                    break;
                } else {
                    br8Var2.Q(null);
                    c77Var2.n = null;
                    break;
                }
            case 6:
            case 7:
            default:
                kq kqVar = (kq) obj3;
                ((j77) obj).j(kqVar.b, (f77) kqVar.c, (t07) obj2);
                break;
            case 8:
                g47 g47Var = (g47) obj2;
                i57 i57Var = (i57) ((c77) obj3).a.get();
                if (i57Var != null && !i57Var.i()) {
                    zu5 c2 = v1f.c(Boolean.TRUE);
                    e57 e57Var = new e57(i57Var, g47Var, false);
                    c2.b(new dx4((Object) c2, (Object) e57Var, (byte) 0), new wg2(i57Var, (byte) 3));
                    break;
                }
                break;
        }
    }

    @Override // ky
    public final cf6 apply(Object obj) {
        e47 e47Var = (e47) obj;
        ((i57) this.b).s((g47) this.c, e47Var);
        return v1f.c(e47Var);
    }

    @Override // bk7
    public final boolean b(TLRPC.TL_error tL_error) {
        dw2 dw2Var = (dw2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (dw2Var != null) {
            dw2Var.accept(user);
        }
        return tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        AudioTrack lambda$createAudioTrack$7;
        VideoTrack lambda$createVideoTrack$4;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 21:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 23:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 26:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 28:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) obj2, (String) obj, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) obj2, (String) obj, j);
                return lambda$createVideoTrack$4;
        }
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).k0((Context) this.c, view, i, f, f2);
    }

    @Override // jg3
    public final void g(x79 x79Var) {
        jg3 jg3Var = (jg3) this.b;
        jg3 jg3Var2 = (jg3) this.c;
        jg3Var.g(x79Var);
        jg3Var2.g(x79Var);
    }

    @Override // z67
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        z67 z67Var = (z67) this.b;
        switch (b) {
            case 6:
                return i57Var.i() ? v1f.c(new mla(-100)) : spc.h0((cf6) z67Var.m(i57Var, g47Var, i), new tw2((Object) i57Var, (Object) g47Var, obj, (byte) 16));
            default:
                return i57Var.i() ? v1f.c(new mla(-100)) : spc.h0((cf6) z67Var.m(i57Var, g47Var, i), new tw2((Object) i57Var, (Object) g47Var, obj, (byte) 17));
        }
    }

    @Override // e4c
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                nu6 nu6Var = (nu6) obj2;
                nu6Var.T.set(nu6Var.A((fn4) obj, nu6Var.N, 0));
                break;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                break;
        }
    }

    @Override // x03
    public final void t(u03 u03Var) {
        jb8 jb8Var = (jb8) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = jb8Var.Z[intValue];
        String str = u03Var.d;
        if (intValue == 5) {
            jb8Var.s = str;
        } else {
            jb8Var.w = str;
        }
        editTextBoldCursor.setText(u03Var.a);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj;
                ((bp6) obj2).V = activity.shouldShowRequestPermissionRationale(xwa.c());
                activity.requestPermissions((String[]) new LinkedHashSet(Arrays.asList("android.permission.READ_PHONE_STATE", xwa.c())).toArray(new String[0]), 241);
                break;
            case 10:
                ((boolean[]) obj)[0] = true;
                ((b97) obj2).Q();
                break;
            case 13:
                ((d38) obj2).a((TL_stars.TL_starGiftUnique) obj);
                break;
            case 15:
                jb8 jb8Var = (jb8) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!jb8Var.w0) {
                    jb8Var.t1.clear();
                }
                jb8Var.u1.clear();
                qa8 qa8Var = jb8Var.C1;
                qa8Var.d.d1(jb8Var.F, jb8Var.G, jb8Var.H, zArr[0], null, null, qa8Var.b);
                jb8Var.finishFragment();
                break;
            case 16:
                int[] iArr = ((jb8) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(wi6.M0(2131747087, null));
                break;
            case 18:
                ((jb8) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
                break;
            default:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.Q0();
                break;
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 20:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 21:
            case 23:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 22:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 24:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
