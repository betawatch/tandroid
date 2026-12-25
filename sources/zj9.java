// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj9 implements kn9, axc, p04, yv9, yp3, we, zfa, j2a, xi0, lo0, xz5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, a78, kr9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zj9(kl3 kl3Var, vp9 vp9Var) {
        this.a = (byte) 2;
        this.b = kl3Var;
    }

    @Override // yp3
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override // zfa
    public final void Y(float f) {
        qh7 qh7Var = ((n0a) this.b).c0;
        if (qh7Var == null) {
            return;
        }
        qh7Var.b0 = f;
        MediaController.x().f0(qh7Var, f);
    }

    public final void a(int i) {
        lv9 lv9Var = (lv9) this.b;
        lv9Var.c = i;
        lv9Var.e(i);
    }

    public final void b(Canvas canvas) {
        e8a e8aVar = (e8a) this.b;
        Paint paint = e8aVar.N;
        RectF rectF = e8aVar.d;
        e8aVar.d(canvas);
        f8a f8aVar = e8aVar.S;
        FrameLayout frameLayout = f8aVar.h;
        TextureView textureView = f8aVar.n;
        if (frameLayout.getVisibility() != 0 || frameLayout.getWidth() <= 0) {
            return;
        }
        canvas.save();
        canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
        canvas.concat(frameLayout.getMatrix());
        float M = (1.0f - f8aVar.X) * cn.M(12.0f);
        rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
        canvas.clipRect(rectF);
        paint.setColor(-16777216);
        canvas.drawRoundRect(rectF, M, M, paint);
        if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            canvas.concat(textureView.getMatrix());
            textureView.draw(canvas);
        }
        canvas.restore();
    }

    @Override // yv9
    public final d76 c(pw9 pw9Var) {
        return d76.K((kx9) ((ef9) this.b).b, pw9Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        ik9 ik9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jk9 jk9Var = (jk9) obj;
                ArrayList arrayList = jk9Var.n;
                if (jk9Var.f.d(i) == 0 && (ik9Var = jk9Var.J) != null) {
                    ik9Var.h(qh7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
                }
                return true;
            case 25:
                gda gdaVar = (gda) obj;
                i01 i01Var = gdaVar.c;
                qh7 E = i01Var.E(i);
                gda gdaVar2 = (gda) i01Var.d;
                if (E == null) {
                    return false;
                }
                if (!gdaVar.M.r()) {
                    gdaVar.M.c();
                    i01Var.m(0, gdaVar2.r);
                }
                if (!gdaVar.M.r()) {
                    return true;
                }
                gdaVar.M.g(E, view, 0);
                if (!gdaVar.M.r()) {
                    i01Var.m(0, gdaVar2.r);
                }
                mp4 mp4Var = gdaVar.N;
                int i1 = E.i1();
                mp4Var.a = qh7.E0(E.k);
                mp4Var.b = i1;
                return true;
            default:
                return ((vja) obj).V0(i, view);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ((RtpSender) obj).lambda$dispose$8(j);
                break;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                break;
        }
    }

    @Override // kr9
    public final void k(long j, yd8 yd8Var) {
        xie.a(j, yd8Var, ((yga) this.b).c);
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ((un9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                break;
            case 2:
            default:
                View view = (View) obj2;
                if (((az9[]) obj3)[0] != null && (view instanceof v2a)) {
                    ((v2a) view).A();
                    break;
                }
                break;
            case 3:
                fs9 fs9Var = (fs9) obj3;
                yrc yrcVar = (yrc) obj;
                gs9 gs9Var = fs9Var.w;
                if (yrcVar.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = fs9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption == null) {
                        TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = fs9Var.c;
                        if (tL_reportResultChooseOption == null) {
                            TLRPC.TL_reportResultAddComment tL_reportResultAddComment = fs9Var.d;
                            if (tL_reportResultAddComment == null) {
                                CharSequence charSequence = yrcVar.m;
                                int i = gs9.u1;
                                gs9Var.G0(charSequence, null, null);
                                break;
                            } else {
                                byte[] bArr = tL_reportResultAddComment.option;
                                if (bArr != null) {
                                    int i2 = gs9.u1;
                                    gs9Var.G0(null, bArr, null);
                                    break;
                                }
                            }
                        } else {
                            TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(yrcVar.d);
                            if (tL_messageReportOption != null) {
                                String str = tL_messageReportOption.text;
                                byte[] bArr2 = tL_messageReportOption.option;
                                int i3 = gs9.u1;
                                gs9Var.G0(str, bArr2, null);
                                break;
                            }
                        }
                    } else {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(yrcVar.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str2 = tL_sponsoredMessageReportOption.text;
                            byte[] bArr3 = tL_sponsoredMessageReportOption.option;
                            int i4 = gs9.u1;
                            gs9Var.G0(str2, bArr3, null);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                break;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                break;
        }
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        h8a h8aVar = (h8a) this.b;
        if (!z || z2) {
            return;
        }
        h8aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (cq7.w1(k5.a(r3).a).C(r0, r24, null, null) != false) goto L22;
     */
    @Override // yp3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        long j;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                mz9 mz9Var = (mz9) obj;
                if (arrayList.isEmpty() || ((ps7) arrayList.get(0)).a <= 0) {
                    return false;
                }
                mz9Var.run(((ps7) arrayList.get(0)).a);
                eq3Var.finishFragment();
                return true;
            default:
                lp3 lp3Var = (lp3) obj;
                int i3 = lp3Var.N0;
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = lp3Var.F0;
                Iterator it = hashMap.keySet().iterator();
                while (it.hasNext()) {
                    arrayList2.add((qh7) hashMap.get((mp4) it.next()));
                }
                hashMap.clear();
                lp3Var.R(false);
                if (arrayList.size() > 1 || ((ps7) arrayList.get(0)).a == yuc.h(k5.a(i3).a).e() || charSequence != null) {
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        long j2 = ((ps7) arrayList.get(i4)).a;
                        if (charSequence != null) {
                            j = j2;
                            epa.B(k5.a(i3).a).q0(cpa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j2;
                        }
                        epa.B(k5.a(i3).a).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    eq3Var.finishFragment();
                } else {
                    long j3 = ((ps7) arrayList.get(0)).a;
                    Bundle m = yw2.m("scrollToTopOnResume", true);
                    if (!im3.B(j3)) {
                        if (im3.D(j3)) {
                            m.putLong("user_id", j3);
                        } else {
                            m.putLong("chat_id", -j3);
                        }
                        break;
                    } else {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    }
                    wx1 wx1Var = new wx1(m);
                    eq3Var.presentFragment(wx1Var, true);
                    wx1Var.oc(arrayList2);
                }
                return true;
        }
    }

    @Override // p04
    public final void u() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                dw9 dw9Var = (dw9) obj;
                pw9 pw9Var = dw9Var.d;
                mn0 mn0Var = dw9Var.f;
                if (mn0Var != null) {
                    mn0Var.s = true;
                    mn0Var.r = pw9Var.u2;
                }
                if (mn0Var != null) {
                    TL_iv.PageBlock pageBlock = mn0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = x2a.f(pw9Var.getText());
                    }
                }
                iy9 iy9Var = dw9Var.h;
                if (iy9Var != null && dw9Var.f != null) {
                    iy9Var.a.f4();
                    break;
                }
                break;
            case 11:
                ((a2a) obj).h();
                break;
            default:
                i2a i2aVar = (i2a) obj;
                mn0 mn0Var2 = i2aVar.a;
                if (mn0Var2 != null) {
                    mn0Var2.s = true;
                    mn0Var2.r = i2aVar.r.u2;
                }
                i2aVar.w();
                hy9 hy9Var = i2aVar.I;
                if (hy9Var != null && i2aVar.a != null) {
                    hy9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // yp3
    public final boolean v(eq3 eq3Var) {
        byte b = this.a;
        return false;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ((fp7) this.b).run();
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        xfa xfaVar = (xfa) this.b;
        x26 J0 = cn.J0(ipdVar, false);
        xfaVar.setPadding(J0.a, J0.b, J0.c, J0.d);
        return ipd.b;
    }

    public /* synthetic */ zj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zfa
    public final void G0(float f) {
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }
}
