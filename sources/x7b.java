// default package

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x7b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013f A[Catch: Exception -> 0x01f5, TryCatch #5 {Exception -> 0x01f5, blocks: (B:119:0x012d, B:45:0x0134, B:50:0x013f, B:52:0x0145, B:55:0x014b, B:57:0x0151, B:59:0x0163, B:61:0x016e, B:63:0x0182, B:68:0x019c, B:70:0x01a6, B:76:0x0172, B:79:0x01b3, B:110:0x01c7, B:113:0x01c4, B:84:0x01d1, B:85:0x01d3, B:95:0x01e5, B:91:0x01dd, B:104:0x01f2, B:126:0x011d, B:87:0x01d4, B:99:0x01d8, B:89:0x01da), top: B:118:0x012d, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
                d9b d9bVar = (d9b) this.b;
                d9bVar.b0.onTouchEvent(pm.S());
                d9bVar.a0.e0(pm.S());
                return;
            case 1:
                e9b e9bVar = (e9b) ((av4) this.b).r0;
                e9bVar.u(true);
                e9bVar.E0.setCameraThumb(e9bVar.z());
                return;
            case 2:
                k8b k8bVar = (k8b) this.b;
                e9b e9bVar2 = k8bVar.f0;
                if (e9bVar2.U1 || e9bVar2.T1 || e9bVar2.F0 == null || e9bVar2.j0 != 0 || e9bVar2.q1 == null) {
                    return;
                }
                String M0 = md6.M0(k8bVar.isFrontface() ? 2131744093 : 2131744092, null);
                yh5 yh5Var = e9bVar2.q1;
                yh5Var.h = yh5.a(M0, yh5Var.getTextPaint());
                e9bVar2.q1.v(M0);
                e9bVar2.q1.y();
                rd7.g1().edit().putInt("storysvddualhint", rd7.g1().getInt("storysvddualhint", 0) + 1).apply();
                return;
            case 3:
                ((vf0) this.b).setVisibility(8);
                return;
            case 4:
                v9b v9bVar = ((g9b) this.b).b;
                try {
                    k9b k9bVar = v9bVar.s;
                    if (k9bVar != null) {
                        if (v9bVar.b) {
                            pm.F2(k9bVar);
                        } else {
                            v9bVar.n.removeView(k9bVar);
                        }
                        v9bVar.s = null;
                        v9bVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                ((k9b) this.b).m0.O(true);
                return;
            case 6:
                tcb tcbVar = (tcb) this.b;
                int i4 = tcbVar.a;
                tcbVar.L = null;
                rcb rcbVar = tcbVar.c;
                if (rcbVar == null || rcbVar.getEditField() == null || tcbVar.c.getFieldText() == null) {
                    tcbVar.s = false;
                    tcbVar.w = true;
                    nia niaVar = tcbVar.d;
                    if (niaVar != null) {
                        niaVar.invalidate();
                        return;
                    }
                    return;
                }
                if (tcbVar.c.a()) {
                    tcbVar.s = false;
                    nia niaVar2 = tcbVar.d;
                    if (niaVar2 != null) {
                        niaVar2.invalidate();
                        return;
                    }
                    return;
                }
                int selectionStart = tcbVar.c.getEditField().getSelectionStart();
                int selectionEnd = tcbVar.c.getEditField().getSelectionEnd();
                if (selectionStart != selectionEnd) {
                    tcbVar.s = false;
                    nia niaVar3 = tcbVar.d;
                    if (niaVar3 != null) {
                        niaVar3.invalidate();
                        return;
                    }
                    return;
                }
                CharSequence fieldText = tcbVar.c.getFieldText();
                boolean z3 = fieldText instanceof Spanned;
                iw3[] iw3VarArr = z3 ? (iw3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, iw3.class) : null;
                if (iw3VarArr == null || iw3VarArr.length <= 0 || !yda.D || !yhf.h(i4).p()) {
                    pn[] pnVarArr = z3 ? (pn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, pn.class) : null;
                    if ((pnVarArr == null || pnVarArr.length == 0) && selectionEnd < 52) {
                        tcbVar.s = true;
                        tcbVar.b();
                        tcbVar.c0 = null;
                        String substring = fieldText.toString().substring(0, selectionEnd);
                        String str = tcbVar.N;
                        if (str == null || tcbVar.M != 1 || !str.equals(substring) || tcbVar.y || (arrayList = tcbVar.x) == null || arrayList.isEmpty()) {
                            int i5 = tcbVar.O + 1;
                            tcbVar.O = i5;
                            long currentTimeMillis = System.currentTimeMillis();
                            if (tcbVar.P == null || Math.abs(currentTimeMillis - tcbVar.R) > 360) {
                                tcbVar.R = currentTimeMillis;
                                H0 = pm.H0();
                            } else {
                                tcbVar.R = currentTimeMillis;
                                H0 = tcbVar.P;
                            }
                            String[] strArr = H0;
                            String[] strArr2 = tcbVar.P;
                            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                ut6.e0(i4).P(strArr, false);
                            }
                            tcbVar.P = strArr;
                            Runnable runnable = tcbVar.Q;
                            if (runnable != null) {
                                pm.r(runnable);
                                tcbVar.Q = null;
                            }
                            tcbVar.Q = new yba((Object) tcbVar, (Object) strArr, (Object) substring, i5, (byte) 11);
                            ArrayList arrayList3 = tcbVar.x;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                pm.i3(tcbVar.Q, 600L);
                            } else {
                                tcbVar.Q.run();
                            }
                        } else {
                            tcbVar.w = false;
                            tcbVar.b();
                            tcbVar.d.setVisibility(0);
                            tcbVar.d0 = pm.M(10.0f);
                            tcbVar.d.invalidate();
                        }
                        nia niaVar4 = tcbVar.d;
                        if (niaVar4 != null) {
                            niaVar4.invalidate();
                            return;
                        }
                        return;
                    }
                } else {
                    iw3 iw3Var = iw3VarArr[iw3VarArr.length - 1];
                    if (iw3Var != null) {
                        Spanned spanned = (Spanned) fieldText;
                        int spanStart = spanned.getSpanStart(iw3Var);
                        int spanEnd = spanned.getSpanEnd(iw3Var);
                        if (selectionStart == spanEnd) {
                            String substring2 = fieldText.toString().substring(spanStart, spanEnd);
                            tcbVar.s = true;
                            tcbVar.b();
                            tcbVar.c0 = iw3Var;
                            tcbVar.f0 = null;
                            tcbVar.e0 = null;
                            String str2 = tcbVar.N;
                            if (str2 == null || tcbVar.M != 2 || !str2.equals(substring2) || tcbVar.y || (arrayList2 = tcbVar.x) == null || arrayList2.isEmpty()) {
                                int i6 = tcbVar.O + 1;
                                tcbVar.O = i6;
                                Runnable runnable2 = tcbVar.Q;
                                if (runnable2 != null) {
                                    pm.r(runnable2);
                                }
                                tcbVar.Q = new ft8((Object) tcbVar, (Object) substring2, i6, (byte) 25);
                                ArrayList arrayList4 = tcbVar.x;
                                if (arrayList4 == null || arrayList4.isEmpty()) {
                                    pm.i3(tcbVar.Q, 600L);
                                } else {
                                    tcbVar.Q.run();
                                }
                            } else {
                                tcbVar.w = false;
                                tcbVar.b();
                                nia niaVar5 = tcbVar.d;
                                if (niaVar5 != null) {
                                    niaVar5.setVisibility(0);
                                    tcbVar.d.invalidate();
                                }
                            }
                            nia niaVar6 = tcbVar.d;
                            if (niaVar6 != null) {
                                niaVar6.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                }
                Runnable runnable3 = tcbVar.Q;
                if (runnable3 != null) {
                    pm.r(runnable3);
                    tcbVar.Q = null;
                }
                tcbVar.s = false;
                nia niaVar7 = tcbVar.d;
                if (niaVar7 != null) {
                    niaVar7.invalidate();
                    return;
                }
                return;
            case 7:
                feb febVar = (feb) this.b;
                febVar.O = null;
                febVar.b();
                return;
            case 8:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 9:
                epe epeVar = (epe) this.b;
                ria riaVar = epeVar.Y;
                if (riaVar == null || epeVar.e0 == -1) {
                    return;
                }
                riaVar.a();
                return;
            case 10:
                gre greVar = (gre) this.b;
                yy6 yy6Var = greVar.b;
                int i7 = yhf.w0;
                greVar.c = i7;
                greVar.d = pm.e1(rd7.w1(i7).c4, "auto_lastSelectedDialog", 0L);
                greVar.e = false;
                greVar.f = false;
                greVar.g.clear();
                greVar.h.b();
                greVar.i.b();
                greVar.j.b();
                greVar.k.b();
                greVar.l.b();
                try {
                    yy6Var.s0(null);
                    ((ly6) yy6Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 11:
                jq7.f(((gre) ((pk7) this.b).h).c).k(jq7.i2, 0);
                return;
            case 12:
                pm.J3(((wse) this.b).v0);
                return;
            case 13:
                qte qteVar = (qte) this.b;
                qteVar.C.invalidate();
                qteVar.R();
                return;
            case 14:
                ((qte) ((lu3) this.b).c).R();
                return;
            case 15:
                ((ste) this.b).a();
                return;
            case 16:
                gue gueVar = (gue) this.b;
                gueVar.S = true;
                gueVar.P.onFirstFrameRendered();
                return;
            case 17:
                ArrayList arrayList5 = ((kue) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof nb2) {
                        ((nb2) arrayList5.get(i8)).B3(false, false);
                        ((nb2) arrayList5.get(i8)).D3(false, false, false);
                    }
                }
                return;
            case 18:
                Drawable drawable = (Drawable) this.b;
                eve.d = null;
                eve.M();
                if (!eve.b) {
                    eve.i(drawable);
                    eve.g(drawable);
                }
                jq7.e().k(jq7.I4, new Object[0]);
                return;
            case 19:
                txe txeVar = (txe) this.b;
                txeVar.H = -1;
                while (true) {
                    nb2[] nb2VarArr = txeVar.r;
                    if (i3 >= nb2VarArr.length) {
                        return;
                    }
                    nb2 nb2Var = nb2VarArr[i3];
                    if (nb2Var != null) {
                        nb2Var.invalidate();
                    }
                    i3++;
                }
            case 20:
                zxe zxeVar = (zxe) this.b;
                zxeVar.N = null;
                zxeVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(q33.f).start();
                return;
            case 21:
                ((fze) this.b).b();
                return;
            case 22:
                kze kzeVar = (kze) this.b;
                try {
                    int round = Math.round(((kzeVar.h * kzeVar.g.getInteger("sample-rate")) / kzeVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(kzeVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(kzeVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                                int readSampleData = kzeVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                        xc4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    j = 2500;
                                    i2 = 8;
                                    bufferInfo = bufferInfo2;
                                    z = true;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, kzeVar.f.getSampleTime(), 0);
                                    kzeVar.f.advance();
                                    if (i11 >= 0) {
                                        try {
                                            createDecoderByType.getOutputBuffer(i11).position(0);
                                        } catch (Exception e2) {
                                            e = e2;
                                            z2 = z;
                                            xc4.g(e, z2);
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
                                                            if (i14 >= sArr.length || i13 >= kzeVar.b) {
                                                                short[] sArr2 = new short[sArr.length];
                                                                pm.h3(new ft8((Object) kzeVar, (Object) sArr, i14, (byte) 29));
                                                                i9 = i13;
                                                                sArr = sArr2;
                                                            }
                                                            if (i13 >= kzeVar.d.length) {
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
                                    synchronized (kzeVar.i) {
                                        if (!kzeVar.j) {
                                            i = (!z4 && i16 < kzeVar.b) ? i16 : 0;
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
                            synchronized (kzeVar.i) {
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        kzeVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 23:
                mze mzeVar = (mze) this.b;
                qze qzeVar = mzeVar.c;
                if (qzeVar != null) {
                    long j2 = qzeVar.a;
                    if (j2 > 0) {
                        mzeVar.e = j2;
                        mzeVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                o4f o4fVar = (o4f) this.b;
                ViewPropertyAnimator duration = o4fVar.animate().alpha(0.0f).setListener(new qna(o4fVar, (byte) 17)).setDuration(300L);
                o4fVar.b = duration;
                duration.start();
                return;
            case 25:
                e5f e5fVar = (e5f) this.b;
                xjf xjfVar = e5fVar.b;
                if (xjfVar != null) {
                    xjfVar.a(Long.valueOf(e5fVar.a.u));
                    return;
                }
                return;
            case 26:
                ((x5f) this.b).J.r.f();
                return;
            case 27:
                ((n6f) ((wq1) this.b).c).L0();
                return;
            case 28:
                c8f c8fVar = (c8f) ((qfa) this.b).c;
                if (c8fVar.i()) {
                    c8fVar.j();
                    return;
                }
                return;
            default:
                ((c9f) this.b).i();
                return;
        }
    }
}
