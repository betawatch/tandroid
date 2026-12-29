// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.text.Spanned;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vib(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010d A[Catch: Exception -> 0x01c5, TryCatch #5 {Exception -> 0x01c5, blocks: (B:107:0x00fc, B:34:0x0103, B:38:0x010d, B:40:0x0113, B:43:0x0119, B:45:0x011f, B:47:0x0131, B:49:0x013c, B:51:0x0150, B:56:0x016a, B:58:0x0174, B:64:0x0140, B:67:0x0181, B:98:0x0195, B:101:0x0192, B:72:0x01a0, B:73:0x01a2, B:83:0x01b5, B:79:0x01ac, B:92:0x01c2, B:114:0x00ea, B:75:0x01a3, B:87:0x01a7, B:77:0x01a9), top: B:106:0x00fc, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018f  */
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
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i;
        short s;
        int i2 = -1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                yib yibVar = (yib) this.b;
                an5 an5Var = yibVar.c;
                if (an5Var != null) {
                    an5Var.f(true);
                    yibVar.c = null;
                }
                yibVar.b(false);
                return;
            case 1:
                wib wibVar = (wib) this.b;
                if (wibVar.w) {
                    wibVar.I = true;
                    wibVar.J = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    wibVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wibVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wibVar.invalidate();
                    return;
                }
                return;
            case 2:
                w61 w61Var = (w61) this.b;
                if (w61Var != null) {
                    w61Var.setLoading(false);
                    return;
                }
                return;
            case 3:
                ((ujb) ((xca) this.b).n).fullScroll(ex7.N1);
                return;
            case 4:
                qlb qlbVar = (qlb) this.b;
                qlbVar.b0.onTouchEvent(nm.S());
                qlbVar.a0.w0(nm.S());
                return;
            case 5:
                rlb rlbVar = (rlb) ((kz4) this.b).r0;
                rlbVar.u(true);
                rlbVar.E0.setCameraThumb(rlbVar.z());
                return;
            case 6:
                xkb xkbVar = (xkb) this.b;
                rlb rlbVar2 = xkbVar.f0;
                if (rlbVar2.U1 || rlbVar2.T1 || rlbVar2.F0 == null || rlbVar2.j0 != 0 || rlbVar2.q1 == null) {
                    return;
                }
                String M0 = fj6.M0(xkbVar.isFrontface() ? 2131744130 : 2131744129, null);
                an5 an5Var2 = rlbVar2.q1;
                an5Var2.h = an5.a(M0, an5Var2.getTextPaint());
                rlbVar2.q1.v(M0);
                rlbVar2.q1.y();
                mk7.g1().edit().putInt("storysvddualhint", mk7.g1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 7:
                ((cg0) this.b).setVisibility(8);
                return;
            case 8:
                lmb lmbVar = ((ulb) this.b).b;
                try {
                    zlb zlbVar = lmbVar.s;
                    if (zlbVar != null) {
                        if (lmbVar.b) {
                            nm.F2(zlbVar);
                        } else {
                            lmbVar.n.removeView(zlbVar);
                        }
                        lmbVar.s = null;
                        lmbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 9:
                ((zlb) this.b).m0.O(true);
                return;
            case 10:
                mpb mpbVar = (mpb) this.b;
                int i4 = mpbVar.a;
                mpbVar.L = null;
                kpb kpbVar = mpbVar.c;
                if (kpbVar == null || kpbVar.getEditField() == null || mpbVar.c.getFieldText() == null) {
                    mpbVar.s = false;
                    mpbVar.w = true;
                    c3b c3bVar = mpbVar.d;
                    if (c3bVar != null) {
                        c3bVar.invalidate();
                        return;
                    }
                    return;
                }
                if (mpbVar.c.a()) {
                    mpbVar.s = false;
                    c3b c3bVar2 = mpbVar.d;
                    if (c3bVar2 != null) {
                        c3bVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = mpbVar.c.getEditField().getSelectionStart();
                int selectionEnd = mpbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    mpbVar.s = false;
                    c3b c3bVar3 = mpbVar.d;
                    if (c3bVar3 != null) {
                        c3bVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = mpbVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                lz3[] lz3VarArr = z3 ? (lz3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, lz3.class) : null;
                if (lz3VarArr == null || lz3VarArr.length <= 0 || !apa.D || !t9f.h(i4).p()) {
                    nn[] nnVarArr = z3 ? (nn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, nn.class) : null;
                    if ((nnVarArr == null || nnVarArr.length == 0) && selectionEnd < 52) {
                        mpbVar.s = true;
                        mpbVar.b();
                        mpbVar.c0 = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = mpbVar.N;
                        if (str == null || mpbVar.M != 1 || !str.equals(substring) || mpbVar.y || (arrayList = mpbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = mpbVar.O + 1;
                            mpbVar.O = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (mpbVar.P == null || Math.abs(currentTimeMillis - mpbVar.R) > 360) {
                                mpbVar.R = currentTimeMillis;
                                H0 = nm.H0();
                            } else {
                                mpbVar.R = currentTimeMillis;
                                H0 = mpbVar.P;
                            }
                            String[] strArr = H0;
                            String[] strArr2 = mpbVar.P;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                zz6.e0(i4).P(strArr, false);
                            }
                            mpbVar.P = strArr;
                            Runnable runnable = mpbVar.Q;
                            if (runnable != null) {
                                nm.r(runnable);
                                mpbVar.Q = null;
                            }
                            mpbVar.Q = new xma((Object) mpbVar, (Object) strArr, (Object) substring, i5, (byte) 11);
                            ArrayList arrayList3 = mpbVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                nm.i3(mpbVar.Q, 600L);
                            } else {
                                mpbVar.Q.run();
                            }
                        } else {
                            mpbVar.w = false;
                            mpbVar.b();
                            mpbVar.d.setVisibility(0);
                            mpbVar.d0 = nm.M(10.0f);
                            mpbVar.d.invalidate();
                        }
                        c3b c3bVar4 = mpbVar.d;
                        if (c3bVar4 != null) {
                            c3bVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    lz3 lz3Var = lz3VarArr[lz3VarArr.length - 1];
                    if (lz3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(lz3Var);
                        int spanEnd = spanned.getSpanEnd(lz3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            mpbVar.s = true;
                            mpbVar.b();
                            mpbVar.c0 = lz3Var;
                            mpbVar.f0 = null;
                            mpbVar.e0 = null;
                            String str2 = mpbVar.N;
                            if (str2 == null || mpbVar.M != 2 || !str2.equals(substring2) || mpbVar.y || (arrayList2 = mpbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = mpbVar.O + 1;
                                mpbVar.O = i6;
                                Runnable runnable2 = mpbVar.Q;
                                if (runnable2 != null) {
                                    nm.r(runnable2);
                                }
                                mpbVar.Q = new n19((Object) mpbVar, (Object) substring2, i6, (byte) 25);
                                ArrayList arrayList4 = mpbVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    nm.i3(mpbVar.Q, 600L);
                                } else {
                                    mpbVar.Q.run();
                                }
                            } else {
                                mpbVar.w = false;
                                mpbVar.b();
                                c3b c3bVar5 = mpbVar.d;
                                if (c3bVar5 != null) {
                                    c3bVar5.setVisibility(0);
                                    mpbVar.d.invalidate();
                                }
                            }
                            c3b c3bVar6 = mpbVar.d;
                            if (c3bVar6 != null) {
                                c3bVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = mpbVar.Q;
                if (runnable3 != null) {
                    nm.r(runnable3);
                    mpbVar.Q = null;
                }
                mpbVar.s = false;
                c3b c3bVar7 = mpbVar.d;
                if (c3bVar7 != null) {
                    c3bVar7.invalidate();
                    return;
                }
                return;
            case 11:
                yqb yqbVar = (yqb) this.b;
                yqbVar.O = null;
                yqbVar.b();
                return;
            case 12:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 13:
                wfe wfeVar = (wfe) this.b;
                fua fuaVar = wfeVar.Y;
                if (fuaVar == null || wfeVar.e0 == -1) {
                    return;
                }
                fuaVar.a();
                return;
            case 14:
                zhe zheVar = (zhe) this.b;
                d57 d57Var = zheVar.b;
                int i7 = t9f.w0;
                zheVar.c = i7;
                zheVar.d = nm.e1(mk7.w1(i7).c4, "auto_lastSelectedDialog", 0L);
                zheVar.e = false;
                zheVar.f = false;
                zheVar.g.clear();
                zheVar.h.b();
                zheVar.i.b();
                zheVar.j.b();
                zheVar.k.b();
                zheVar.l.b();
                try {
                    d57Var.l0(null);
                    ((q47) d57Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 15:
                ex7.f(((zhe) ((jr7) this.b).h).c).k(ex7.i2, 0);
                return;
            case 16:
                nm.J3(((pje) this.b).v0);
                return;
            case 17:
                kke kkeVar = (kke) this.b;
                kkeVar.C.invalidate();
                kkeVar.R();
                return;
            case 18:
                ((kke) ((lx3) this.b).c).R();
                return;
            case 19:
                ((mke) this.b).a();
                return;
            case 20:
                ale aleVar = (ale) this.b;
                aleVar.S = true;
                aleVar.P.onFirstFrameRendered();
                return;
            case 21:
                ArrayList arrayList5 = ((ele) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof pd2) {
                        ((pd2) arrayList5.get(i8)).B3(false, false);
                        ((pd2) arrayList5.get(i8)).D3(false, false, false);
                    }
                }
                return;
            case 22:
                Drawable drawable = (Drawable) this.b;
                yle.d = null;
                yle.M();
                if (!yle.b) {
                    yle.i(drawable);
                    yle.g(drawable);
                }
                ex7.e().k(ex7.I4, new Object[0]);
                return;
            case 23:
                toe toeVar = (toe) this.b;
                toeVar.H = -1;
                while (true) {
                    pd2[] pd2VarArr = toeVar.r;
                    if (i3 >= pd2VarArr.length) {
                        return;
                    }
                    pd2 pd2Var = pd2VarArr[i3];
                    if (pd2Var != null) {
                        pd2Var.invalidate();
                    }
                    i3++;
                }
            case 24:
                zoe zoeVar = (zoe) this.b;
                zoeVar.N = null;
                zoeVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(i63.f).start();
                return;
            case 25:
                ((fqe) this.b).b();
                return;
            case 26:
                jqe jqeVar = (jqe) this.b;
                try {
                    int round = Math.round(((jqeVar.h * jqeVar.g.getInteger("sample-rate")) / jqeVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(jqeVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(jqeVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i9 = -1;
                        boolean z4 = false;
                        int i10 = 0;
                        int i11 = 0;
                        int i12 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = jqeVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    j = 2500;
                                    i = 8;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        bufferInfo = bufferInfo2;
                                        z4 = true;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = true;
                                        ug4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, jqeVar.f.getSampleTime(), 0);
                                    jqeVar.f.advance();
                                    if (i9 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i9).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            ug4.g(e, z2);
                                            return;
                                        }
                                    }
                                    i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                    while (true) {
                                        if (i9 != i2 && !z4) {
                                            if (i9 < 0) {
                                                ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i9);
                                                if (outputBuffer != null && bufferInfo.size > 0) {
                                                    int i13 = i12;
                                                    while (outputBuffer.remaining() > 0) {
                                                        short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                        if (i13 >= round) {
                                                            sArr[i10 - i11] = s2;
                                                            int i14 = i10 + 1;
                                                            int i15 = i14 - i11;
                                                            if (i15 >= sArr.length || i14 >= jqeVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                nm.h3(new n19((Object) jqeVar, (Object) sArr, i15, (byte) 29));
                                                                i11 = i14;
                                                                sArr = sArr2;
                                                            }
                                                            if (i14 >= jqeVar.d.length) {
                                                                i12 = 0;
                                                                s2 = 0;
                                                                i10 = i14;
                                                            } else {
                                                                s = 0;
                                                                i10 = i14;
                                                                i13 = 0;
                                                            }
                                                        } else {
                                                            s = s2;
                                                        }
                                                        s2 = s < s3 ? s3 : s;
                                                        i13++;
                                                        int i16 = i;
                                                        if (outputBuffer.remaining() >= i16) {
                                                            outputBuffer.position(outputBuffer.position() + i16);
                                                            i = 8;
                                                        } else {
                                                            i12 = i13;
                                                        }
                                                    }
                                                    i12 = i13;
                                                }
                                                createDecoderByType.releaseOutputBuffer(i9, false);
                                                if ((bufferInfo.flags & 4) != 0) {
                                                    z4 = z;
                                                }
                                            } else if (i9 == -3) {
                                                createDecoderByType.getOutputBuffers();
                                            }
                                            i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                            i2 = -1;
                                            i = 8;
                                        }
                                    }
                                    int i17 = i10;
                                    synchronized (jqeVar.i) {
                                        if (!jqeVar.j) {
                                            if (!z4 && i17 < jqeVar.b) {
                                                i10 = i17;
                                                i2 = -1;
                                            }
                                        }
                                    }
                                }
                            } else {
                                j = 2500;
                                bufferInfo = bufferInfo2;
                                i = 8;
                            }
                            z = true;
                            if (i9 >= 0) {
                            }
                            i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (true) {
                                if (i9 != i2) {
                                    if (i9 < 0) {
                                    }
                                    i9 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                    i2 = -1;
                                    i = 8;
                                }
                            }
                            int i172 = i10;
                            synchronized (jqeVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        jqeVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 27:
                lqe lqeVar = (lqe) this.b;
                pqe pqeVar = lqeVar.c;
                if (pqeVar != null) {
                    long j2 = pqeVar.a;
                    if (j2 > 0) {
                        lqeVar.e = j2;
                        lqeVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ove oveVar = (ove) this.b;
                ViewPropertyAnimator duration = oveVar.animate().alpha(0.0f).setListener(new eza(oveVar, (byte) 17)).setDuration(300L);
                oveVar.b = duration;
                duration.start();
                return;
            default:
                gwe gweVar = (gwe) this.b;
                ubf ubfVar = gweVar.b;
                if (ubfVar != null) {
                    ubfVar.a(Long.valueOf(gweVar.a.u));
                    return;
                }
                return;
        }
    }
}
