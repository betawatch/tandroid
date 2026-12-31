// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Deflater;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yy implements nq6, um0, fe9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public yy(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 10;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (((File) this.d) != null) {
            try {
                byte[] array = byteBuffer.array();
                FileOutputStream fileOutputStream = new FileOutputStream((File) this.d);
                Deflater deflater = new Deflater(1, true);
                deflater.setInput(array, byteBuffer.arrayOffset(), byteBuffer.remaining());
                deflater.finish();
                byte[] bArr = new byte[1024];
                while (!deflater.finished()) {
                    fileOutputStream.write(bArr, 0, deflater.deflate(bArr));
                }
                deflater.end();
                fileOutputStream.close();
            } catch (Exception e2) {
                qe4.g(e2, true);
            }
        }
    }

    @Override // um0
    public final int C0() {
        int C0 = ((ar1) this.c).C0();
        return Color.alpha(C0) != 0 ? C0 : this.b ? 318767103 : 788529151;
    }

    @Override // um0
    public final float D0() {
        return -1.0f;
    }

    @Override // um0
    public final float H0() {
        return -1.0f;
    }

    @Override // um0
    public final int a0() {
        int a0 = ((ar1) this.c).a0();
        return Color.alpha(a0) != 0 ? a0 : this.b ? 536870911 : 1308622847;
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        jb6 jb6Var;
        boolean z;
        e1h e1hVar = (e1h) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            jb6Var = ((lb6) this.c).b;
            z = this.b;
            ((lb6) this.c).b = null;
        }
        if (jb6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            yj2.Q5(e1hVar, jb6Var, z, taskCompletionSource);
        }
    }

    public final void b(int i) {
        boolean z = this.b;
        if (i == z) {
            return;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        sb.append(z ? !z ? "Unknown" : "ArrayBuffer" : "String");
        sb.append(" expected, but got ");
        sb.append(i != 0 ? i != 1 ? "Unknown" : "ArrayBuffer" : "String");
        throw new IllegalStateException(sb.toString());
    }

    @Override // nq6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final zy a(sq sqVar) {
        MediaCodec mediaCodec;
        qq6 bzVar;
        int i;
        zy zyVar;
        String str = ((sq6) sqVar.a).a;
        zy zyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    bzVar = new bz(mediaCodec, (HandlerThread) ((xy) this.d).get());
                    i = 0;
                } else {
                    bzVar = new je8(mediaCodec, (byte) 24);
                    i = 4;
                }
                zyVar = new zy(mediaCodec, (HandlerThread) ((xy) this.c).get(), bzVar, (hm6) sqVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) sqVar.d;
            if (surface == null && ((sq6) sqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            zyVar.p((MediaFormat) sqVar.b, surface, (MediaCrypto) sqVar.e, i);
            return zyVar;
        } catch (Exception e3) {
            e = e3;
            zyVar2 = zyVar;
            if (zyVar2 != null) {
                zyVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    @Override // um0
    public final float c1() {
        return Math.max(1.0f, pm.O(0.5f));
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        am4 am4Var = (am4) this.c;
        float f5 = ((un) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = am4Var.a;
        TextPaint textPaint2 = am4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            am4Var.w(f4);
        }
        am4Var.u(i);
        float c = am4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (rf6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            am4Var.setBounds(0, -ceil, pm.M(4000.0f), ceil);
            am4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            am4Var.draw(canvas);
            if (shader != null) {
                textPaint2.setShader(shader2);
            }
            canvas.restore();
        }
    }

    public final void e() {
        switch (this.a) {
            case 7:
                this.b = false;
                break;
            default:
                this.b = false;
                break;
        }
    }

    public final void f() {
        xx9 xx9Var = (xx9) this.c;
        y66 m = xx9Var.m();
        if (m.b != n66.b) {
            une.b("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new oa9(xx9Var, (byte) 0));
        final cq cqVar = (cq) this.d;
        if (cqVar.c) {
            une.b("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new t66() { // from class: ux9
            @Override // t66
            public final void b(w66 w66Var, m66 m66Var) {
                m66 m66Var2 = m66.ON_START;
                cq cqVar2 = cq.this;
                if (m66Var == m66Var2) {
                    cqVar2.e = true;
                } else if (m66Var == m66.ON_STOP) {
                    cqVar2.e = false;
                }
            }
        });
        cqVar.c = true;
        this.b = true;
    }

    @Override // um0
    public final int f1() {
        return 0;
    }

    public final void g(Bundle bundle) {
        if (!this.b) {
            f();
        }
        y66 m = ((xx9) this.c).m();
        if (m.b.compareTo(n66.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        cq cqVar = (cq) this.d;
        if (!cqVar.c) {
            une.b("You must call performAttach() before calling performRestore(Bundle).");
        } else if (cqVar.d) {
            une.b("SavedStateRegistry was already restored.");
        } else {
            cqVar.a = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            cqVar.d = true;
        }
    }

    public final void h(Bundle bundle) {
        cq cqVar = (cq) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) cqVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        mw9 mw9Var = (mw9) cqVar.f;
        kw9 kw9Var = new kw9(mw9Var);
        mw9Var.c.put(kw9Var, Boolean.FALSE);
        while (kw9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) kw9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((wx9) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void i(CharSequence charSequence, boolean z) {
        am4 am4Var = (am4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            am4Var.t(charSequence, z && this.b && !rf6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((un) this.d).g(z2, true);
            }
        }
        am4Var.invalidateSelf();
    }

    @Override // um0
    public final int j() {
        int j = ((ar1) this.c).j();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        return en2.f(((s) this.d).P2.getAlpha(), en2.p(j, Math.max(Color.alpha(j), z ? ws7.D3 : ws7.I3)), z ? -394624370 : -253104912);
    }

    public final synchronized lb6 k() {
        return (lb6) this.c;
    }

    public final byte[] l() {
        hmg hmgVar;
        lw7 lw7Var;
        hyg hygVar;
        lw7 lw7Var2;
        ewg ewgVar;
        lw7 lw7Var3;
        switch (this.a) {
            case 14:
                wii wiiVar = wii.h;
                sca scaVar = (sca) this.c;
                ((rlf) this.d).i = false;
                rlf rlfVar = (rlf) this.d;
                rlfVar.g = Boolean.FALSE;
                scaVar.b = new j6i(rlfVar);
                try {
                    qci.l();
                    qvh qvhVar = new qvh(scaVar);
                    t19 t19Var = new t19((byte) 1);
                    wiiVar.e(t19Var);
                    HashMap hashMap = new HashMap(t19Var.b);
                    HashMap hashMap2 = new HashMap(t19Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        hmgVar = new hmg(byteArrayOutputStream, hashMap, hashMap2);
                        lw7Var = (lw7) hashMap.get(qvh.class);
                    } catch (IOException unused) {
                    }
                    if (lw7Var == null) {
                        throw new z44("No encoder for ".concat(String.valueOf(qvh.class)));
                    }
                    lw7Var.a(qvhVar, hmgVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 15:
                ojh ojhVar = ojh.r;
                sq sqVar = (sq) this.c;
                ((rlf) this.d).i = false;
                rlf rlfVar2 = (rlf) this.d;
                rlfVar2.g = Boolean.FALSE;
                sqVar.a = new lei(rlfVar2);
                try {
                    wii.p();
                    x6i x6iVar = new x6i(sqVar);
                    t19 t19Var2 = new t19((byte) 3);
                    ojhVar.f(t19Var2);
                    HashMap hashMap3 = new HashMap(t19Var2.b);
                    HashMap hashMap4 = new HashMap(t19Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        hygVar = new hyg(byteArrayOutputStream2, hashMap3, hashMap4);
                        lw7Var2 = (lw7) hashMap3.get(x6i.class);
                    } catch (IOException unused2) {
                    }
                    if (lw7Var2 == null) {
                        throw new z44("No encoder for ".concat(String.valueOf(x6i.class)));
                    }
                    lw7Var2.a(x6iVar, hygVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                bj5 bj5Var = bj5.y;
                o4f o4fVar = (o4f) this.c;
                ((rlf) this.d).i = false;
                rlf rlfVar3 = (rlf) this.d;
                rlfVar3.g = Boolean.FALSE;
                o4fVar.b = new gqi(rlfVar3);
                try {
                    hsi.b1();
                    zii ziiVar = new zii(o4fVar);
                    t19 t19Var3 = new t19((byte) 2);
                    bj5Var.C(t19Var3);
                    HashMap hashMap5 = new HashMap(t19Var3.b);
                    HashMap hashMap6 = new HashMap(t19Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        ewgVar = new ewg(byteArrayOutputStream3, hashMap5, hashMap6);
                        lw7Var3 = (lw7) hashMap5.get(zii.class);
                    } catch (IOException unused3) {
                    }
                    if (lw7Var3 == null) {
                        throw new z44("No encoder for ".concat(String.valueOf(zii.class)));
                    }
                    lw7Var3.a(ziiVar, ewgVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // um0
    public final int o1() {
        return ((ar1) this.c).o1();
    }

    @Override // um0
    public final int y0() {
        return this.b ? 620756991 : 385875968;
    }

    public yy(fd4 fd4Var, lb6 lb6Var) {
        this.a = (byte) 13;
        this.d = fd4Var;
        this.b = true;
        this.c = lb6Var;
    }

    public /* synthetic */ yy(dqa dqaVar, Object obj, byte b) {
        this.a = b;
        this.d = dqaVar;
        this.c = obj;
    }

    public /* synthetic */ yy(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yy(sq sqVar, int i) {
        this.a = (byte) 15;
        this.d = new rlf();
        this.c = sqVar;
        wii.p();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yy(sca scaVar, int i) {
        this.a = (byte) 14;
        this.d = new rlf();
        this.c = scaVar;
        qci.l();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yy(o4f o4fVar, int i) {
        this.a = (byte) 17;
        this.d = new rlf();
        this.c = o4fVar;
        hsi.b1();
        this.b = i;
    }

    public /* synthetic */ yy() {
        this.a = (byte) 5;
    }

    public yy(xx9 xx9Var) {
        this.a = (byte) 9;
        this.c = xx9Var;
        this.d = new cq();
    }

    public yy(View view, float f) {
        this.a = (byte) 2;
        am4 am4Var = new am4(view, (byte) 0);
        this.c = am4Var;
        am4Var.w(f);
        t43 t43Var = t43.h;
        am4Var.m(0.3f, 420L, 6.0f, t43Var);
        am4Var.B = 0.2f;
        am4Var.K = true;
        am4Var.N = pm.M(4000.0f);
        am4Var.L = true;
        un unVar = new un(view, 0L, 220L, t43Var);
        this.d = unVar;
        unVar.f(true, 0.0f);
    }

    public yy(uq2 uq2Var, nq2 nq2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public yy(String str) {
        this.a = (byte) 12;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public yy(xy xyVar, xy xyVar2) {
        this.a = (byte) 0;
        this.c = xyVar;
        this.d = xyVar2;
        this.b = true;
    }

    public yy(byte[] bArr) {
        this.a = (byte) 12;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public yy(ch5 ch5Var, boolean z, dpd dpdVar) {
        this.a = (byte) 4;
        this.d = ch5Var;
        this.b = z;
        this.c = dpdVar;
    }

    public yy(zu1 zu1Var, zn0 zn0Var) {
        this.a = (byte) 1;
        this.c = zu1Var;
        this.d = zn0Var;
    }

    public yy(lwf lwfVar) {
        this.a = (byte) 11;
        this.d = lwfVar;
        this.c = new int[2];
    }
}
