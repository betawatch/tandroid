// default package

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.ui.Components.UndoView;
import org.webrtc.VideoFileRenderer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        String str;
        ss2 ss2Var = (ss2) this.b;
        synchronized (((AtomicMarkableReference) ss2Var.h)) {
            z = false;
            if (((AtomicMarkableReference) ss2Var.h).isMarked()) {
                str = (String) ((AtomicMarkableReference) ss2Var.h).getReference();
                ((AtomicMarkableReference) ss2Var.h).set(str, false);
                z = true;
            } else {
                str = null;
            }
        }
        if (z) {
            ((nk7) ss2Var.a).i((String) ss2Var.c, str);
        }
    }

    private final void b() {
        dl4 dl4Var = (dl4) this.b;
        Map map = null;
        ((AtomicReference) dl4Var.c).set(null);
        synchronized (dl4Var) {
            if (((AtomicMarkableReference) dl4Var.b).isMarked()) {
                map = ((g26) ((AtomicMarkableReference) dl4Var.b).getReference()).a();
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) dl4Var.b;
                atomicMarkableReference.set((g26) atomicMarkableReference.getReference(), false);
            }
        }
        if (map != null) {
            ss2 ss2Var = (ss2) dl4Var.d;
            ((nk7) ss2Var.a).h((String) ss2Var.c, map, dl4Var.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x0382 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        boolean z2;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        short s;
        boolean z3;
        int i2 = -1;
        int i3 = 8;
        boolean z4 = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ArrayList arrayList = ((xub) this.b).a;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((View) arrayList.get(i5)).setVisibility(8);
                    if (arrayList.get(i5) instanceof qd2) {
                        ((qd2) arrayList.get(i5)).j3(false, false);
                        ((qd2) arrayList.get(i5)).l3(false, false, false);
                    }
                }
                return;
            case 1:
                Drawable drawable = (Drawable) this.b;
                svb.d = null;
                svb.O();
                if (!svb.b) {
                    svb.i(drawable);
                    svb.g(drawable);
                }
                yt7.e().k(yt7.E4, new Object[0]);
                return;
            case 2:
                myb mybVar = (myb) this.b;
                mybVar.y = -1;
                while (true) {
                    qd2[] qd2VarArr = mybVar.n;
                    if (i4 >= qd2VarArr.length) {
                        return;
                    }
                    qd2 qd2Var = qd2VarArr[i4];
                    if (qd2Var != null) {
                        qd2Var.invalidate();
                    }
                    i4++;
                }
            case 3:
                uyb uybVar = (uyb) this.b;
                uybVar.K = null;
                uybVar.I.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(n63.f).start();
                return;
            case 4:
                xzb xzbVar = (xzb) this.b;
                try {
                    int round = Math.round(((xzbVar.h * xzbVar.g.getInteger("sample-rate")) / xzbVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(xzbVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(xzbVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i6 = -1;
                        boolean z5 = false;
                        int i7 = 0;
                        int i8 = 0;
                        int i9 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = xzbVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    z = z4;
                                    j = 2500;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        i = i3;
                                        z2 = z;
                                        bufferInfo = bufferInfo2;
                                    } catch (Exception e) {
                                        e = e;
                                        if4.g(e, z);
                                        return;
                                    }
                                } else {
                                    z = z4;
                                    z2 = z5;
                                    j = 2500;
                                    i = i3;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, xzbVar.f.getSampleTime(), 0);
                                    xzbVar.f.advance();
                                }
                            } else {
                                i = i3;
                                z = z4;
                                z2 = z5;
                                j = 2500;
                                bufferInfo = bufferInfo2;
                            }
                            if (i6 >= 0) {
                                createDecoderByType.getOutputBuffer(i6).position(0);
                            }
                            i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (i6 != i2 && !z2) {
                                if (i6 >= 0) {
                                    ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i6);
                                    if (outputBuffer != null && bufferInfo.size > 0) {
                                        int i10 = i9;
                                        while (outputBuffer.remaining() > 0) {
                                            short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                            if (i10 >= round) {
                                                sArr[i7 - i8] = s2;
                                                int i11 = i7 + 1;
                                                int i12 = i11 - i8;
                                                if (i12 >= sArr.length || i11 >= xzbVar.b) {
                                                    short[] sArr2 = new short[sArr.length];
                                                    ul.e3(new j69((Object) xzbVar, (Object) sArr, i12, (byte) 27));
                                                    i8 = i11;
                                                    sArr = sArr2;
                                                }
                                                if (i11 >= xzbVar.d.length) {
                                                    i9 = 0;
                                                    s2 = 0;
                                                    i7 = i11;
                                                } else {
                                                    s = 0;
                                                    i7 = i11;
                                                    i10 = 0;
                                                }
                                            } else {
                                                s = s2;
                                            }
                                            s2 = s < s3 ? s3 : s;
                                            i10++;
                                            int i13 = i;
                                            if (outputBuffer.remaining() >= i13) {
                                                outputBuffer.position(outputBuffer.position() + i13);
                                                i = 8;
                                            } else {
                                                i9 = i10;
                                            }
                                        }
                                        i9 = i10;
                                    }
                                    createDecoderByType.releaseOutputBuffer(i6, false);
                                    if ((bufferInfo.flags & 4) != 0) {
                                        z5 = z;
                                        int i14 = i7;
                                        synchronized (xzbVar.i) {
                                            if (!xzbVar.j) {
                                                if (!z5 && i14 < xzbVar.b) {
                                                    i7 = i14;
                                                    z4 = z;
                                                    i2 = -1;
                                                    i3 = 8;
                                                }
                                            }
                                        }
                                    }
                                } else if (i6 == -3) {
                                    createDecoderByType.getOutputBuffers();
                                }
                                i6 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                i2 = -1;
                                i = 8;
                            }
                            z5 = z2;
                            int i142 = i7;
                            synchronized (xzbVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        xzbVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    z = z4;
                }
                break;
            case 5:
                zzb zzbVar = (zzb) this.b;
                c0c c0cVar = zzbVar.c;
                if (c0cVar != null) {
                    long j2 = c0cVar.a;
                    if (j2 > 0) {
                        zzbVar.e = j2;
                        zzbVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((c0c) this.b).c();
                return;
            case 7:
                f5c f5cVar = (f5c) this.b;
                ViewPropertyAnimator duration = f5cVar.animate().alpha(0.0f).setListener(new tcb(f5cVar, (byte) 9)).setDuration(300L);
                f5cVar.b = duration;
                duration.start();
                return;
            case 8:
                v5c v5cVar = (v5c) this.b;
                mkc mkcVar = v5cVar.b;
                if (mkcVar != null) {
                    mkcVar.a(Long.valueOf(v5cVar.a.t));
                    return;
                }
                return;
            case 9:
                ((p6c) this.b).J.r.f();
                return;
            case 10:
                ((x6c) this.b).b.D0();
                return;
            case 11:
                d9c d9cVar = (d9c) ((m8a) this.b).c;
                if (d9cVar.i()) {
                    d9cVar.j();
                    return;
                }
                return;
            case 12:
                ((dac) this.b).i();
                return;
            case 13:
                ((sbc) this.b).c.setVisibility(8);
                return;
            case 14:
                ((gt1) this.b).c.presentFragment(new gl9());
                return;
            case 15:
                tcc tccVar = (tcc) this.b;
                qh7 qh7Var = tccVar.n;
                String string = qh7Var.a4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str : string.split(";")) {
                        String[] split = str.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str2 = split2[0];
                                String str3 = split2[1];
                                if (str3.length() <= 0 || str3.charAt(str3.length() - 1) != '!') {
                                    z3 = false;
                                } else {
                                    str3 = gu2.m(1, 0, str3);
                                    z3 = true;
                                }
                                if ("null".equals(str2)) {
                                    str2 = null;
                                }
                                if ("null".equals(str3)) {
                                    str3 = null;
                                }
                                if (str2 != null) {
                                    tccVar.e.put(Long.valueOf(parseLong), str2);
                                    if (!tccVar.w(str2)) {
                                        tccVar.a.put(parseLong, Boolean.valueOf(!z3));
                                        tccVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str3 != null) {
                                        tccVar.d.put(Long.valueOf(parseLong), str3);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = qh7Var.a4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        Iterator<String> it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                tccVar.h.add(Long.valueOf(Long.parseLong(it.next())));
                            } catch (Exception e3) {
                                if4.g(e3, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 16:
                ((gdc) this.b).requestLayout();
                return;
            case 17:
                ((wfc) this.b).f();
                return;
            case 18:
                wgc wgcVar = ((xgc) this.b).a;
                if (wgcVar != null) {
                    wgcVar.j();
                    return;
                }
                return;
            case 19:
                UndoView undoView = (UndoView) this.b;
                int i15 = UndoView.j0;
                try {
                    undoView.f.performHapticFeedback(3, 2);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 20:
                ((bic) this.b).invalidateSelf();
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                zi4 zi4Var = ((hmc) this.b).b;
                if (zi4Var != null) {
                    zi4Var.b(false, true, false);
                    return;
                }
                return;
            case 24:
                ((VideoFileRenderer) this.b).lambda$release$3();
                return;
            case 25:
                ((vmc) this.b).c();
                return;
            case 26:
                ((VideoFramesRewinder) this.b).lambda$new$2();
                return;
            case 27:
                inc incVar = (inc) this.b;
                x84 x84Var = incVar.d;
                if (x84Var != null) {
                    TextureView textureView = incVar.n;
                    x84Var.y1();
                    if (textureView != null && textureView == x84Var.X) {
                        x84Var.y1();
                        x84Var.i1();
                        x84Var.q1(null);
                        x84Var.f1(0, 0);
                    }
                    incVar.d.s1(incVar.n);
                    ArrayList arrayList2 = incVar.O;
                    if (arrayList2 != null) {
                        incVar.j0(arrayList2, incVar.P);
                    } else {
                        boolean z6 = incVar.W;
                        Uri uri = incVar.S;
                        String str4 = incVar.U;
                        if (z6) {
                            incVar.k0(uri, str4, incVar.T, incVar.V);
                        } else {
                            incVar.i0(uri, str4);
                        }
                    }
                    incVar.g0();
                    return;
                }
                return;
            case 28:
                inc incVar2 = (inc) ((lt9) this.b).f;
                incVar2.c0.removeCallbacksAndMessages(null);
                incVar2.L.s(false, null);
                return;
            default:
                ((qnc) this.b).g = false;
                return;
        }
    }
}
