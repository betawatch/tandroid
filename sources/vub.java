// default package

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.HandlerThread;
import android.text.Spanned;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0145 A[Catch: Exception -> 0x01fb, TryCatch #2 {Exception -> 0x01fb, blocks: (B:121:0x0133, B:47:0x013a, B:52:0x0145, B:54:0x014b, B:57:0x0151, B:59:0x0157, B:61:0x0169, B:63:0x0174, B:65:0x0188, B:70:0x01a2, B:72:0x01ac, B:78:0x0178, B:81:0x01b9, B:112:0x01cd, B:115:0x01ca, B:86:0x01d7, B:87:0x01d9, B:97:0x01eb, B:93:0x01e3, B:106:0x01f8, B:128:0x0123, B:89:0x01da, B:101:0x01de, B:91:0x01e0), top: B:120:0x0133, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String[] H0;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        boolean z2;
        int i;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        short s;
        int i3 = 0;
        switch (this.a) {
            case 0:
                svb svbVar = (svb) ((p35) this.b).r0;
                svbVar.u(true);
                svbVar.E0.setCameraThumb(svbVar.z());
                return;
            case 1:
                yub yubVar = (yub) this.b;
                svb svbVar2 = yubVar.f0;
                if (svbVar2.U1 || svbVar2.T1 || svbVar2.F0 == null || svbVar2.j0 != 0 || svbVar2.q1 == null) {
                    return;
                }
                String M0 = xo6.M0(yubVar.isFrontface() ? 2131744160 : 2131744159, null);
                ws5 ws5Var = svbVar2.q1;
                ws5Var.h = ws5.a(M0, ws5Var.getTextPaint());
                svbVar2.q1.v(M0);
                svbVar2.q1.y();
                pq7.f1().edit().putInt("storysvddualhint", pq7.f1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 2:
                ((yg0) this.b).setVisibility(8);
                return;
            case 3:
                lwb lwbVar = ((uvb) this.b).b;
                try {
                    zvb zvbVar = lwbVar.s;
                    if (zvbVar != null) {
                        if (lwbVar.b) {
                            cn.F2(zvbVar);
                        } else {
                            lwbVar.n.removeView(zvbVar);
                        }
                        lwbVar.s = null;
                        lwbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                ((zvb) this.b).m0.O(true);
                return;
            case 5:
                izb izbVar = (izb) this.b;
                int i4 = izbVar.a;
                izbVar.L = null;
                gzb gzbVar = izbVar.c;
                if (gzbVar == null || gzbVar.getEditField() == null || izbVar.c.getFieldText() == null) {
                    izbVar.s = false;
                    izbVar.w = true;
                    gsb gsbVar = izbVar.d;
                    if (gsbVar != null) {
                        gsbVar.invalidate();
                        return;
                    }
                    return;
                }
                if (izbVar.c.a()) {
                    izbVar.s = false;
                    gsb gsbVar2 = izbVar.d;
                    if (gsbVar2 != null) {
                        gsbVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = izbVar.c.getEditField().getSelectionStart();
                int selectionEnd = izbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    izbVar.s = false;
                    gsb gsbVar3 = izbVar.d;
                    if (gsbVar3 != null) {
                        gsbVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = izbVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                r24[] r24VarArr = z3 ? (r24[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, r24.class) : null;
                if (r24VarArr == null || r24VarArr.length <= 0 || !yxa.D || !hwc.h(i4).p()) {
                    co[] coVarArr = z3 ? (co[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, co.class) : null;
                    if ((coVarArr == null || coVarArr.length == 0) && selectionEnd < 52) {
                        izbVar.s = true;
                        izbVar.b();
                        izbVar.c0 = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = izbVar.N;
                        if (str == null || izbVar.M != 1 || !str.equals(substring) || izbVar.y || (arrayList = izbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = izbVar.O + 1;
                            izbVar.O = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (izbVar.P == null || Math.abs(currentTimeMillis - izbVar.R) > 360) {
                                izbVar.R = currentTimeMillis;
                                H0 = cn.H0();
                            } else {
                                izbVar.R = currentTimeMillis;
                                H0 = izbVar.P;
                            }
                            String[] strArr = H0;
                            String[] strArr2 = izbVar.P;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                x57.e0(i4).P(strArr, false);
                            }
                            izbVar.P = strArr;
                            Runnable runnable = izbVar.Q;
                            if (runnable != null) {
                                cn.r(runnable);
                                izbVar.Q = null;
                            }
                            izbVar.Q = new qxa((Object) izbVar, (Object) strArr, (Object) substring, i5, (byte) 10);
                            ArrayList arrayList3 = izbVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                cn.h3(izbVar.Q, 600L);
                            } else {
                                izbVar.Q.run();
                            }
                        } else {
                            izbVar.w = false;
                            izbVar.b();
                            izbVar.d.setVisibility(0);
                            izbVar.d0 = cn.M(10.0f);
                            izbVar.d.invalidate();
                        }
                        gsb gsbVar4 = izbVar.d;
                        if (gsbVar4 != null) {
                            gsbVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    r24 r24Var = r24VarArr[r24VarArr.length - 1];
                    if (r24Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(r24Var);
                        int spanEnd = spanned.getSpanEnd(r24Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            izbVar.s = true;
                            izbVar.b();
                            izbVar.c0 = r24Var;
                            izbVar.f0 = null;
                            izbVar.e0 = null;
                            String str2 = izbVar.N;
                            if (str2 == null || izbVar.M != 2 || !str2.equals(substring2) || izbVar.y || (arrayList2 = izbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = izbVar.O + 1;
                                izbVar.O = i6;
                                Runnable runnable2 = izbVar.Q;
                                if (runnable2 != null) {
                                    cn.r(runnable2);
                                }
                                izbVar.Q = new s89((Object) izbVar, (Object) substring2, i6, (byte) 25);
                                ArrayList arrayList4 = izbVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    cn.h3(izbVar.Q, 600L);
                                } else {
                                    izbVar.Q.run();
                                }
                            } else {
                                izbVar.w = false;
                                izbVar.b();
                                gsb gsbVar5 = izbVar.d;
                                if (gsbVar5 != null) {
                                    gsbVar5.setVisibility(0);
                                    izbVar.d.invalidate();
                                }
                            }
                            gsb gsbVar6 = izbVar.d;
                            if (gsbVar6 != null) {
                                gsbVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = izbVar.Q;
                if (runnable3 != null) {
                    cn.r(runnable3);
                    izbVar.Q = null;
                }
                izbVar.s = false;
                gsb gsbVar7 = izbVar.d;
                if (gsbVar7 != null) {
                    gsbVar7.invalidate();
                    return;
                }
                return;
            case 6:
                v0c v0cVar = (v0c) this.b;
                v0cVar.O = null;
                v0cVar.b();
                return;
            case 7:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 8:
                d2c d2cVar = (d2c) this.b;
                s3b s3bVar = d2cVar.Y;
                if (s3bVar == null || d2cVar.e0 == -1) {
                    return;
                }
                s3bVar.a();
                return;
            case 9:
                l4c l4cVar = (l4c) this.b;
                bb7 bb7Var = l4cVar.b;
                int i7 = hwc.w0;
                l4cVar.c = i7;
                l4cVar.d = cn.e1(pq7.v1(i7).c4, "auto_lastSelectedDialog", 0L);
                l4cVar.e = false;
                l4cVar.f = false;
                l4cVar.g.clear();
                l4cVar.h.b();
                l4cVar.i.b();
                l4cVar.j.b();
                l4cVar.k.b();
                l4cVar.l.b();
                try {
                    bb7Var.w0(null);
                    ((oa7) bb7Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 10:
                j38.f(((k4c) this.b).g.c).k(j38.i2, 0);
                return;
            case 11:
                cn.I3(((d6c) this.b).v0);
                return;
            case 12:
                y6c y6cVar = (y6c) this.b;
                y6cVar.C.invalidate();
                y6cVar.R();
                return;
            case 13:
                ((y6c) ((q04) this.b).c).R();
                return;
            case 14:
                ((a7c) this.b).a();
                return;
            case 15:
                m7c m7cVar = (m7c) this.b;
                m7cVar.S = true;
                m7cVar.P.onFirstFrameRendered();
                return;
            case 16:
                ArrayList arrayList5 = ((q7c) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof eg2) {
                        ((eg2) arrayList5.get(i8)).y3(false, false);
                        ((eg2) arrayList5.get(i8)).A3(false, false, false);
                    }
                }
                return;
            case 17:
                Drawable drawable = (Drawable) this.b;
                l8c.d = null;
                l8c.M();
                if (!l8c.b) {
                    l8c.i(drawable);
                    l8c.g(drawable);
                }
                j38.e().k(j38.I4, new Object[0]);
                return;
            case 18:
                mbc mbcVar = (mbc) this.b;
                mbcVar.H = -1;
                while (true) {
                    eg2[] eg2VarArr = mbcVar.r;
                    if (i3 >= eg2VarArr.length) {
                        return;
                    }
                    eg2 eg2Var = eg2VarArr[i3];
                    if (eg2Var != null) {
                        eg2Var.invalidate();
                    }
                    i3++;
                }
            case 19:
                sbc sbcVar = (sbc) this.b;
                sbcVar.N = null;
                sbcVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(m93.f).start();
                return;
            case 20:
                ((ycc) this.b).b();
                return;
            case 21:
                cdc cdcVar = (cdc) this.b;
                try {
                    int round = Math.round(((cdcVar.h * cdcVar.g.getInteger("sample-rate")) / cdcVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(cdcVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(cdcVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        boolean z4 = false;
                        int i9 = 0;
                        int i10 = 0;
                        short s2 = 0;
                        int i11 = -1;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = cdcVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    j = 2500;
                                    i2 = 8;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        bufferInfo = bufferInfo2;
                                        z4 = true;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = true;
                                        tk4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i2 = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, cdcVar.f.getSampleTime(), 0);
                                    cdcVar.f.advance();
                                    if (i11 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i11).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            tk4.g(e, z2);
                                            return;
                                        }
                                    }
                                    i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                    while (true) {
                                        if (i11 != -1 && !z4) {
                                            if (i11 < 0) {
                                                ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i11);
                                                if (outputBuffer != null && bufferInfo.size > 0) {
                                                    int i12 = i10;
                                                    while (outputBuffer.remaining() > 0) {
                                                        short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                        if (i12 >= round) {
                                                            sArr[i - i9] = s2;
                                                            int i13 = i + 1;
                                                            int i14 = i13 - i9;
                                                            if (i14 >= sArr.length || i13 >= cdcVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                cn.g3(new s89((Object) cdcVar, (Object) sArr, i14, (byte) 29));
                                                                i9 = i13;
                                                                sArr = sArr2;
                                                            }
                                                            if (i13 >= cdcVar.d.length) {
                                                                i10 = 0;
                                                                s2 = 0;
                                                                i = i13;
                                                            } else {
                                                                s = 0;
                                                                i = i13;
                                                                i12 = 0;
                                                            }
                                                        } else {
                                                            s = s2;
                                                        }
                                                        s2 = s < s3 ? s3 : s;
                                                        i12++;
                                                        int i15 = i2;
                                                        if (outputBuffer.remaining() >= i15) {
                                                            outputBuffer.position(outputBuffer.position() + i15);
                                                            i2 = 8;
                                                        } else {
                                                            i10 = i12;
                                                        }
                                                    }
                                                    i10 = i12;
                                                }
                                                createDecoderByType.releaseOutputBuffer(i11, false);
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z4 = z;
                                                }
                                            } else if (i11 == -3) {
                                                createDecoderByType.getOutputBuffers();
                                            }
                                            i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                            i2 = 8;
                                        }
                                    }
                                    int i16 = i;
                                    synchronized (cdcVar.i) {
                                        if (!cdcVar.j) {
                                            i = (!z4 && i16 < cdcVar.b) ? i16 : 0;
                                        }
                                    }
                                }
                            } else {
                                j = 2500;
                                bufferInfo = bufferInfo2;
                                i2 = 8;
                            }
                            z = true;
                            if (i11 >= 0) {
                            }
                            i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (true) {
                                if (i11 != -1) {
                                    if (i11 < 0) {
                                    }
                                    i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                    i2 = 8;
                                }
                            }
                            int i162 = i;
                            synchronized (cdcVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        cdcVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 22:
                edc edcVar = (edc) this.b;
                idc idcVar = edcVar.c;
                if (idcVar != null) {
                    long j2 = idcVar.a;
                    if (j2 > 0) {
                        edcVar.e = j2;
                        edcVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                kic kicVar = (kic) this.b;
                ViewPropertyAnimator duration = kicVar.animate().alpha(0.0f).setListener(new qib(kicVar, (byte) 15)).setDuration(300L);
                kicVar.b = duration;
                duration.start();
                return;
            case 24:
                ajc ajcVar = (ajc) this.b;
                kyc kycVar = ajcVar.b;
                if (kycVar != null) {
                    kycVar.a(Long.valueOf(ajcVar.a.u));
                    return;
                }
                return;
            case 25:
                ((ujc) this.b).J.r.f();
                return;
            case 26:
                ((ckc) this.b).b.L0();
                return;
            case 27:
                imc imcVar = (imc) ((kua) this.b).c;
                if (imcVar.i()) {
                    imcVar.j();
                    return;
                }
                return;
            case 28:
                ((inc) this.b).i();
                return;
            default:
                ((HandlerThread) this.b).quitSafely();
                return;
        }
    }
}
