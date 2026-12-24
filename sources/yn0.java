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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yn0 implements qz7, vd, bqc, sxa, txa, r01, qya, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, bl9, zva, oh9, pwc, um0, bk, ku5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ yn0(de1 de1Var, int i, n41 n41Var) {
        this.a = (byte) 19;
    }

    public static /* bridge */ /* synthetic */ RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static /* synthetic */ void j(String str) {
        throw new ParseException(str);
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().A0(1, i, z, false);
                break;
            default:
                MediaController.y().A0(1, i, z, false);
                break;
        }
    }

    @Override // pwc
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override // txa
    public final void b(Object obj, float f) {
        by0 by0Var = (by0) obj;
        by0Var.c = f;
        by0Var.f.invalidate();
        by0Var.Y.setAlpha(f);
        by0Var.J();
        by0Var.H();
    }

    @Override // qz7
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override // bl9
    public final void call() {
        throw null;
    }

    @Override // bqc
    public final Boolean d(ykc ykcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override // zva
    public final float g(RecyclerView recyclerView) {
        return bwa.j(recyclerView);
    }

    @Override // sxa
    public final float get(Object obj) {
        return ((by0) obj).c;
    }

    @Override // zva
    public final RecyclerView h(View view) {
        return ((mk1) view).a;
    }

    @Override // qya
    public final void l(int i) {
        if (i == 0) {
            hqa.B(3);
            return;
        }
        if (i == 1) {
            hqa.B(0);
        } else if (i == 2) {
            hqa.B(1);
        } else if (i == 3) {
            hqa.B(2);
        }
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        return TLObject.FLAG_31;
    }

    @Override // org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override // zva
    public final /* synthetic */ void r(RecyclerView recyclerView) {
        nu9.d(recyclerView);
    }

    @Override // vd
    public final void u(de deVar, int i) {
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

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable s = imageReceiver.s();
        if (s instanceof cd9) {
            cd9 cd9Var = (cd9) s;
            cd9Var.L(0);
            cd9Var.stop();
            cd9Var.P(false, 0.0f);
        }
    }

    public /* synthetic */ yn0(byte b) {
        this.a = b;
    }

    public /* synthetic */ yn0(Object obj, byte b) {
        this.a = b;
    }

    @Override // r01
    public final void cancel() {
    }

    @Override // qya
    public final void p() {
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }
}
