// default package

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.scilab.forge.jlatexmath.ParseException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLObject;
import org.webrtc.CallSessionFileRotatingLogSink;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.audio.JavaAudioDeviceModule;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn0 implements xx7, vd, flc, lua, mua, u01, jva, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, hi9, ata, ue9, nrc, vm0, bk, bt5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ zn0(de1 de1Var, int i, q41 q41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode e(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void i(String str) {
        throw new ParseException(str);
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.z().F0(1, i, z, false);
                break;
            default:
                MediaController.z().F0(1, i, z, false);
                break;
        }
    }

    @Override // nrc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof ia9) {
            ia9 ia9Var = (ia9) t;
            ia9Var.L(0);
            ia9Var.stop();
            ia9Var.P(false, 0.0f);
        }
    }

    @Override // mua
    public final void b(Object obj, float f) {
        fy0 fy0Var = (fy0) obj;
        fy0Var.c = f;
        fy0Var.f.invalidate();
        fy0Var.Y.setAlpha(f);
        fy0Var.J();
        fy0Var.H();
    }

    @Override // hi9
    public final void call() {
        throw null;
    }

    @Override // xx7
    public final String d(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // ata
    public final float f(RecyclerView recyclerView) {
        return cta.j(recyclerView);
    }

    @Override // lua
    public final float get(Object obj) {
        return ((fy0) obj).c;
    }

    @Override // ata
    public final RecyclerView h(View view) {
        return ((pk1) view).a;
    }

    @Override // flc
    public final Boolean j(sgc sgcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // jva
    public final void k(int i) {
        if (i == 0) {
            bna.z(3);
            return;
        }
        if (i == 1) {
            bna.z(0);
        } else if (i == 2) {
            bna.z(1);
        } else if (i == 3) {
            bna.z(2);
        }
    }

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 1:
                deVar.dismiss();
                break;
            case 2:
                deVar.dismiss();
                break;
            case 6:
                deVar.dismiss();
                break;
            case 7:
                deVar.dismiss();
                break;
            case 14:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // ata
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        op9.d(recyclerView);
    }

    public /* synthetic */ zn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ zn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // u01
    public final void cancel() {
    }

    @Override // jva
    public final void n() {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
