// default package

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wrb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wrb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0118, code lost:
    
        r17 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        boolean z;
        int i;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        short s;
        p2c p2cVar = (p2c) this.b;
        try {
            int round = Math.round(((p2cVar.h * p2cVar.g.getInteger("sample-rate")) / p2cVar.b) / 5.0f);
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(p2cVar.g.getString("mime"));
            if (createDecoderByType != null) {
                byte b = 0;
                createDecoderByType.configure(p2cVar.g, (Surface) null, (MediaCrypto) null, 0);
                createDecoderByType.start();
                createDecoderByType.getInputBuffers();
                createDecoderByType.getOutputBuffers();
                short[] sArr = new short[32];
                boolean z2 = false;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                short s2 = 0;
                int i6 = -1;
                while (true) {
                    MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                    int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                    if (dequeueInputBuffer >= 0) {
                        int readSampleData = p2cVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                        if (readSampleData < 0) {
                            i = round;
                            j = 2500;
                            z = true;
                            try {
                                createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                bufferInfo = bufferInfo2;
                                z2 = true;
                            } catch (Exception e) {
                                e = e;
                                cg4.g(e, z);
                                return;
                            }
                        } else {
                            i = round;
                            j = 2500;
                            z = true;
                            bufferInfo = bufferInfo2;
                            createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, p2cVar.f.getSampleTime(), 0);
                            p2cVar.f.advance();
                        }
                    } else {
                        i = round;
                        j = 2500;
                        bufferInfo = bufferInfo2;
                        z = true;
                    }
                    if (i6 >= 0) {
                        createDecoderByType.getOutputBuffer(i6).position(0);
                    }
                    i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                    while (i6 != -1 && !z2) {
                        if (i6 >= 0) {
                            ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i6);
                            if (outputBuffer != null && bufferInfo.size > 0) {
                                int i7 = i5;
                                while (true) {
                                    if (outputBuffer.remaining() <= 0) {
                                        i2 = i;
                                        break;
                                    }
                                    short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                    i2 = i;
                                    if (i7 >= i2) {
                                        sArr[i3 - i4] = s2;
                                        i3++;
                                        int i8 = i3 - i4;
                                        if (i8 >= sArr.length || i3 >= p2cVar.b) {
                                            short[] sArr2 = new short[sArr.length];
                                            bm.f3(new o2c(p2cVar, sArr, i8, b));
                                            sArr = sArr2;
                                            i4 = i3;
                                        }
                                        if (i3 >= p2cVar.d.length) {
                                            i5 = 0;
                                            s2 = 0;
                                            break;
                                        } else {
                                            s = 0;
                                            i7 = 0;
                                        }
                                    } else {
                                        s = s2;
                                    }
                                    s2 = s < s3 ? s3 : s;
                                    i7++;
                                    if (outputBuffer.remaining() < 8) {
                                        break;
                                    }
                                    outputBuffer.position(outputBuffer.position() + 8);
                                    i = i2;
                                }
                            } else {
                                i2 = i;
                            }
                            createDecoderByType.releaseOutputBuffer(i6, false);
                            if ((bufferInfo.flags & 4) != 0) {
                                z2 = z;
                                break;
                            }
                        } else {
                            i2 = i;
                            if (i6 == -3) {
                                createDecoderByType.getOutputBuffers();
                            }
                        }
                        i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                        i = i2;
                    }
                    i2 = i;
                    synchronized (p2cVar.i) {
                        if (!p2cVar.j) {
                            if (z2 || i3 >= p2cVar.b) {
                                break;
                            } else {
                                round = i2;
                            }
                        } else {
                            break;
                        }
                    }
                }
                createDecoderByType.stop();
                createDecoderByType.release();
                p2cVar.f.release();
            }
        } catch (Exception e2) {
            e = e2;
            z = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str = null;
        boolean z2 = true;
        int i = 0;
        switch (this.a) {
            case 0:
                bsb bsbVar = (bsb) this.b;
                kua kuaVar = bsbVar.V;
                if (kuaVar == null || bsbVar.b0 == -1) {
                    return;
                }
                kuaVar.a();
                return;
            case 1:
                lub lubVar = (lub) this.b;
                y37 y37Var = lubVar.b;
                int i2 = ilc.t0;
                lubVar.c = i2;
                lubVar.d = bm.d1(oj7.s1(i2).Z3, "auto_lastSelectedDialog", 0L);
                lubVar.e = false;
                lubVar.f = false;
                lubVar.g.clear();
                lubVar.h.b();
                lubVar.i.b();
                lubVar.j.b();
                lubVar.k.b();
                lubVar.l.b();
                try {
                    y37Var.p0(null);
                    ((l37) y37Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                uv7.f(((kub) this.b).g.c).k(uv7.i2, 0);
                return;
            case 3:
                bm.H3(((awb) this.b).s0);
                return;
            case 4:
                vwb vwbVar = (vwb) this.b;
                vwbVar.C.invalidate();
                vwbVar.R();
                return;
            case 5:
                ((vwb) ((vw3) this.b).c).R();
                return;
            case 6:
                ((xwb) this.b).a();
                return;
            case 7:
                ixb ixbVar = (ixb) this.b;
                ixbVar.P = true;
                ixbVar.M.onFirstFrameRendered();
                return;
            case 8:
                ArrayList arrayList = ((mxb) this.b).a;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setVisibility(8);
                    if (arrayList.get(i3) instanceof yd2) {
                        ((yd2) arrayList.get(i3)).o3(false, false);
                        ((yd2) arrayList.get(i3)).q3(false, false, false);
                    }
                }
                return;
            case 9:
                Drawable drawable = (Drawable) this.b;
                gyb.d = null;
                gyb.L();
                if (!gyb.b) {
                    gyb.i(drawable);
                    gyb.g(drawable);
                }
                uv7.e().k(uv7.E4, new Object[0]);
                return;
            case 10:
                f1c f1cVar = (f1c) this.b;
                f1cVar.E = -1;
                while (true) {
                    yd2[] yd2VarArr = f1cVar.r;
                    if (i >= yd2VarArr.length) {
                        return;
                    }
                    yd2 yd2Var = yd2VarArr[i];
                    if (yd2Var != null) {
                        yd2Var.invalidate();
                    }
                    i++;
                }
            case 11:
                l1c l1cVar = (l1c) this.b;
                l1cVar.K = null;
                l1cVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                return;
            case 12:
                a();
                return;
            case 13:
                r2c r2cVar = (r2c) this.b;
                u2c u2cVar = r2cVar.c;
                if (u2cVar != null) {
                    long j = u2cVar.a;
                    if (j > 0) {
                        r2cVar.e = j;
                        r2cVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ((u2c) this.b).c();
                return;
            case 15:
                x7c x7cVar = (x7c) this.b;
                ViewPropertyAnimator duration = x7cVar.animate().alpha(0.0f).setListener(new kcb(x7cVar, (byte) 13)).setDuration(300L);
                x7cVar.b = duration;
                duration.start();
                return;
            case 16:
                n8c n8cVar = (n8c) this.b;
                cnc cncVar = n8cVar.b;
                if (cncVar != null) {
                    cncVar.a(Long.valueOf(n8cVar.a.u));
                    return;
                }
                return;
            case 17:
                ((h9c) this.b).J.r.f();
                return;
            case 18:
                ((p9c) this.b).b.E0();
                return;
            case 19:
                vbc vbcVar = (vbc) ((kaa) this.b).c;
                if (vbcVar.i()) {
                    vbcVar.j();
                    return;
                }
                return;
            case 20:
                ((vcc) this.b).i();
                return;
            case 21:
                ((kec) this.b).c.setVisibility(8);
                return;
            case 22:
                ((it1) this.b).c.presentFragment(new bn9());
                return;
            case 23:
                lfc lfcVar = (lfc) this.b;
                oj7 oj7Var = lfcVar.n;
                String string = oj7Var.a4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str2 : string.split(";")) {
                        String[] split = str2.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str3 = split2[0];
                                String str4 = split2[1];
                                if (str4.length() <= 0 || str4.charAt(str4.length() - 1) != '!') {
                                    z = false;
                                } else {
                                    str4 = zu2.l(1, 0, str4);
                                    z = true;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if ("null".equals(str4)) {
                                    str4 = null;
                                }
                                if (str3 != null) {
                                    lfcVar.e.put(Long.valueOf(parseLong), str3);
                                    if (!lfcVar.w(str3)) {
                                        lfcVar.a.put(parseLong, Boolean.valueOf(!z));
                                        lfcVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str4 != null) {
                                        lfcVar.d.put(Long.valueOf(parseLong), str4);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = oj7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                lfcVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e) {
                                cg4.g(e, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((zfc) this.b).requestLayout();
                return;
            case 25:
                ((iic) this.b).f();
                return;
            case 26:
                jjc jjcVar = ((kjc) this.b).a;
                if (jjcVar != null) {
                    jjcVar.i();
                    return;
                }
                return;
            case 27:
                UndoView undoView = (UndoView) this.b;
                int i4 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 28:
                ((pkc) this.b).invalidateSelf();
                return;
            default:
                it2 it2Var = (it2) this.b;
                synchronized (((AtomicMarkableReference) it2Var.h)) {
                    if (((AtomicMarkableReference) it2Var.h).isMarked()) {
                        str = (String) ((AtomicMarkableReference) it2Var.h).getReference();
                        ((AtomicMarkableReference) it2Var.h).set(str, false);
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((jm7) it2Var.a).i((String) it2Var.c, str);
                    return;
                }
                return;
        }
    }
}
