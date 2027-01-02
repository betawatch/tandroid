// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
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
import android.view.ViewGroup;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xy implements ho6, zo5, rm0, ma9 {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public xy(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 11;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            xc4.g(e, true);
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
                xc4.g(e2, true);
            }
        }
    }

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
        n39 n39Var;
        wl0 wl0Var;
        z41 z41Var = (z41) this.c;
        if (this.b) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.b = true;
            if ((drawable instanceof n39) && (wl0Var = (n39Var = (n39) drawable).D0) != null && wl0Var.h()) {
                n39Var.C0 = new nx1(this, z41Var, (byte) 28);
            } else {
                ((b51) this.d).d();
                z41Var.run();
            }
        }
    }

    @Override // rm0
    public final float R0() {
        return Math.max(1.0f, pm.O(0.5f));
    }

    @Override // rm0
    public final int T() {
        int T = ((tq1) this.c).T();
        return Color.alpha(T) != 0 ? T : this.b ? 536870911 : 1308622847;
    }

    @Override // rm0
    public final int a1() {
        return 0;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        g96 g96Var;
        boolean z;
        x0h x0hVar = (x0h) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            g96Var = ((i96) this.c).b;
            z = this.b;
            ((i96) this.c).b = null;
        }
        if (g96Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            cj2.Q5(x0hVar, g96Var, z, taskCompletionSource);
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

    @Override // ho6
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final yy a(sq sqVar) {
        MediaCodec mediaCodec;
        ko6 azVar;
        int i;
        yy yyVar;
        String str = ((mo6) sqVar.a).a;
        yy yyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    azVar = new az(mediaCodec, (HandlerThread) ((wy) this.d).get());
                    i = 0;
                } else {
                    azVar = new cla(mediaCodec, (byte) 5);
                    i = 4;
                }
                yyVar = new yy(mediaCodec, (HandlerThread) ((wy) this.c).get(), azVar, (dk6) sqVar.f);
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
            if (surface == null && ((mo6) sqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            yyVar.b((MediaFormat) sqVar.b, surface, (MediaCrypto) sqVar.e, i);
            return yyVar;
        } catch (Exception e3) {
            e = e3;
            yyVar2 = yyVar;
            if (yyVar2 != null) {
                yyVar2.release();
            } else if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        hk4 hk4Var = (hk4) this.c;
        float f5 = ((un) this.d).c;
        if (f5 <= 0.0f || f2 <= f) {
            return;
        }
        TextPaint textPaint = hk4Var.a;
        TextPaint textPaint2 = hk4Var.a;
        if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
            hk4Var.w(f4);
        }
        hk4Var.u(i);
        float c = hk4Var.c();
        if (c > 0.0f) {
            float min = Math.min(1.0f, (f2 - f) / c);
            int ceil = (int) Math.ceil(f4);
            if (md6.a0) {
                f = f2 - (c * min);
            }
            canvas.save();
            canvas.translate(f, f3);
            canvas.scale(min, min);
            hk4Var.setBounds(0, -ceil, pm.M(4000.0f), ceil);
            hk4Var.C = (int) (i2 * f5);
            Shader shader2 = textPaint2.getShader();
            if (shader != null) {
                textPaint2.setShader(shader);
            }
            hk4Var.draw(canvas);
            if (shader != null) {
                textPaint2.setShader(shader2);
            }
            canvas.restore();
        }
    }

    public final void e() {
        switch (this.a) {
            case 8:
                this.b = false;
                break;
            default:
                this.b = false;
                break;
        }
    }

    public final void f() {
        pt9 pt9Var = (pt9) this.c;
        t46 m = pt9Var.m();
        if (m.b != i46.b) {
            fce.b("Restarter must be created only during owner's initialization stage");
            return;
        }
        m.a(new y69(pt9Var, (byte) 0));
        final cq cqVar = (cq) this.d;
        if (cqVar.c) {
            fce.b("SavedStateRegistry was already attached.");
            return;
        }
        m.a(new o46() { // from class: mt9
            @Override // o46
            public final void b(r46 r46Var, h46 h46Var) {
                h46 h46Var2 = h46.ON_START;
                cq cqVar2 = cq.this;
                if (h46Var == h46Var2) {
                    cqVar2.e = true;
                } else if (h46Var == h46.ON_STOP) {
                    cqVar2.e = false;
                }
            }
        });
        cqVar.c = true;
        this.b = true;
    }

    public final void g(Bundle bundle) {
        if (!this.b) {
            f();
        }
        t46 m = ((pt9) this.c).m();
        if (m.b.compareTo(i46.d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + m.b).toString());
        }
        cq cqVar = (cq) this.d;
        if (!cqVar.c) {
            fce.b("You must call performAttach() before calling performRestore(Bundle).");
        } else if (cqVar.d) {
            fce.b("SavedStateRegistry was already restored.");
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
        es9 es9Var = (es9) cqVar.f;
        cs9 cs9Var = new cs9(es9Var);
        es9Var.c.put(cs9Var, Boolean.FALSE);
        while (cs9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) cs9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((ot9) entry.getValue()).c());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void i(CharSequence charSequence, boolean z) {
        hk4 hk4Var = (hk4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        if (!isEmpty) {
            hk4Var.t(charSequence, z && this.b && !md6.a0, true);
        }
        if (this.b != z2) {
            this.b = z2;
            if (!z) {
                ((un) this.d).g(z2, true);
            }
        }
        hk4Var.invalidateSelf();
    }

    public final synchronized i96 j() {
        return (i96) this.c;
    }

    public final byte[] k() {
        cmg cmgVar;
        vt7 vt7Var;
        ayg aygVar;
        vt7 vt7Var2;
        xvg xvgVar;
        vt7 vt7Var3;
        switch (this.a) {
            case 15:
                qii qiiVar = qii.h;
                m7g m7gVar = (m7g) this.c;
                ((rlf) this.d).i = false;
                rlf rlfVar = (rlf) this.d;
                rlfVar.g = Boolean.FALSE;
                m7gVar.b = new c6i(rlfVar);
                try {
                    kci.k();
                    jvh jvhVar = new jvh(m7gVar);
                    ky8 ky8Var = new ky8((byte) 1);
                    qiiVar.e(ky8Var);
                    HashMap hashMap = new HashMap(ky8Var.b);
                    HashMap hashMap2 = new HashMap(ky8Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        cmgVar = new cmg(byteArrayOutputStream, hashMap, hashMap2);
                        vt7Var = (vt7) hashMap.get(jvh.class);
                    } catch (IOException unused) {
                    }
                    if (vt7Var == null) {
                        throw new h34("No encoder for ".concat(String.valueOf(jvh.class)));
                    }
                    vt7Var.a(jvhVar, cmgVar);
                    return byteArrayOutputStream.toByteArray();
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 16:
                hjh hjhVar = hjh.r;
                sq sqVar = (sq) this.c;
                ((rlf) this.d).i = false;
                rlf rlfVar2 = (rlf) this.d;
                rlfVar2.g = Boolean.FALSE;
                sqVar.a = new fei(rlfVar2);
                try {
                    qii.o();
                    q6i q6iVar = new q6i(sqVar);
                    ky8 ky8Var2 = new ky8((byte) 3);
                    hjhVar.f(ky8Var2);
                    HashMap hashMap3 = new HashMap(ky8Var2.b);
                    HashMap hashMap4 = new HashMap(ky8Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        aygVar = new ayg(byteArrayOutputStream2, hashMap3, hashMap4);
                        vt7Var2 = (vt7) hashMap3.get(q6i.class);
                    } catch (IOException unused2) {
                    }
                    if (vt7Var2 == null) {
                        throw new h34("No encoder for ".concat(String.valueOf(q6i.class)));
                    }
                    vt7Var2.a(q6iVar, aygVar);
                    return byteArrayOutputStream2.toByteArray();
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                fh5 fh5Var = fh5.y;
                s4f s4fVar = (s4f) this.c;
                ((rlf) this.d).i = false;
                rlf rlfVar3 = (rlf) this.d;
                rlfVar3.g = Boolean.FALSE;
                s4fVar.b = new zpi(rlfVar3);
                try {
                    asi.q0();
                    tii tiiVar = new tii(s4fVar);
                    ky8 ky8Var3 = new ky8((byte) 2);
                    fh5Var.k(ky8Var3);
                    HashMap hashMap5 = new HashMap(ky8Var3.b);
                    HashMap hashMap6 = new HashMap(ky8Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        xvgVar = new xvg(byteArrayOutputStream3, hashMap5, hashMap6);
                        vt7Var3 = (vt7) hashMap5.get(tii.class);
                    } catch (IOException unused3) {
                    }
                    if (vt7Var3 == null) {
                        throw new h34("No encoder for ".concat(String.valueOf(tii.class)));
                    }
                    vt7Var3.a(tiiVar, xvgVar);
                    return byteArrayOutputStream3.toByteArray();
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override // rm0
    public final int l0() {
        return this.b ? 620756991 : 385875968;
    }

    @Override // rm0
    public final int m() {
        int m = ((tq1) this.c).m();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        return im2.f(((s) this.d).P2.getAlpha(), im2.p(m, Math.max(Color.alpha(m), z ? jq7.D3 : jq7.I3)), z ? -394624370 : -253104912);
    }

    @Override // rm0
    public final int r0() {
        int r0 = ((tq1) this.c).r0();
        return Color.alpha(r0) != 0 ? r0 : this.b ? 318767103 : 788529151;
    }

    @Override // rm0
    public final int w1() {
        return ((tq1) this.c).w1();
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    public xy(mb4 mb4Var, i96 i96Var) {
        this.a = (byte) 14;
        this.d = mb4Var;
        this.b = true;
        this.c = i96Var;
    }

    public /* synthetic */ xy(ViewGroup viewGroup, Object obj, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.c = obj;
    }

    public /* synthetic */ xy(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xy(sq sqVar, int i) {
        this.a = (byte) 16;
        this.d = new rlf();
        this.c = sqVar;
        qii.o();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xy(s4f s4fVar, int i) {
        this.a = (byte) 18;
        this.d = new rlf();
        this.c = s4fVar;
        asi.q0();
        this.b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xy(m7g m7gVar, int i) {
        this.a = (byte) 15;
        this.d = new rlf();
        this.c = m7gVar;
        kci.k();
        this.b = i;
    }

    public /* synthetic */ xy() {
        this.a = (byte) 6;
    }

    public xy(pt9 pt9Var) {
        this.a = (byte) 10;
        this.c = pt9Var;
        this.d = new cq();
    }

    public xy(View view, float f) {
        this.a = (byte) 3;
        hk4 hk4Var = new hk4(view, (byte) 0);
        this.c = hk4Var;
        hk4Var.w(f);
        q33 q33Var = q33.h;
        hk4Var.m(0.3f, 420L, 6.0f, q33Var);
        hk4Var.B = 0.2f;
        hk4Var.K = true;
        hk4Var.N = pm.M(4000.0f);
        hk4Var.L = true;
        un unVar = new un(view, 0L, 220L, q33Var);
        this.d = unVar;
        unVar.f(true, 0.0f);
    }

    public xy(yp2 yp2Var, rp2 rp2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public xy(String str) {
        this.a = (byte) 13;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public xy(wy wyVar, wy wyVar2) {
        this.a = (byte) 0;
        this.c = wyVar;
        this.d = wyVar2;
        this.b = true;
    }

    public xy(byte[] bArr) {
        this.a = (byte) 13;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public xy(gf5 gf5Var, boolean z, jpd jpdVar) {
        this.a = (byte) 5;
        this.d = gf5Var;
        this.b = z;
        this.c = jpdVar;
    }

    public xy(nu1 nu1Var, wn0 wn0Var) {
        this.a = (byte) 1;
        this.c = nu1Var;
        this.d = wn0Var;
    }

    public xy(jwf jwfVar) {
        this.a = (byte) 12;
        this.d = jwfVar;
        this.c = new int[2];
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
