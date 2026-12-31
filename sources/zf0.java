// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zf0 implements znf {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, o25[]] */
    public zf0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        wng.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        wng.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new n25[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            int i2 = this.a;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i2, 35722, iArr3, 0);
            int i3 = iArr3[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i2, i, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    break;
                }
                if (bArr[i4] == 0) {
                    i3 = i4;
                    break;
                }
                i4++;
            }
            String str3 = new String(bArr, 0, i3);
            n25 n25Var = new n25(str3, GLES20.glGetAttribLocation(i2, str3));
            ((n25[]) this.c)[i] = n25Var;
            ((HashMap) this.e).put(str3, n25Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new o25[iArr4[0]];
        for (int i5 = 0; i5 < iArr4[0]; i5++) {
            int i6 = this.a;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr5, 0);
            int[] iArr6 = new int[1];
            int i7 = iArr5[0];
            byte[] bArr2 = new byte[i7];
            GLES20.glGetActiveUniform(i6, i5, i7, new int[1], 0, new int[1], 0, iArr6, 0, bArr2, 0);
            int i8 = 0;
            while (true) {
                if (i8 >= i7) {
                    break;
                }
                if (bArr2[i8] == 0) {
                    i7 = i8;
                    break;
                }
                i8++;
            }
            String str4 = new String(bArr2, 0, i7);
            o25 o25Var = new o25(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((o25[]) this.d)[i5] = o25Var;
            ((HashMap) this.f).put(str4, o25Var);
        }
        wng.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        wng.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        wng.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (n25 n25Var : (n25[]) this.c) {
            FloatBuffer floatBuffer = n25Var.b;
            a7i.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(n25Var.a, (int) n25Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(n25Var.a);
            wng.d();
        }
        for (o25 o25Var : (o25[]) this.d) {
            boolean z = this.b;
            int[] iArr = o25Var.d;
            float[] fArr = o25Var.c;
            int i2 = o25Var.a;
            int i3 = o25Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                wng.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            wng.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            wng.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            wng.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            wng.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            wng.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            wng.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    wng.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    wng.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            une.b(loa.k(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (o25Var.e == 0) {
                    une.b("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((o25Var.f ? 1 : 0) + 33984);
                wng.d();
                switch (i3) {
                    case 35678:
                        i = 3553;
                        break;
                    case 35679:
                        i = 32879;
                        break;
                    case 35815:
                    case 36198:
                        r7 = z ? 9728 : 9729;
                        i = 36197;
                        break;
                    default:
                        une.b(loa.k(i3, "Unexpected sampler type: "));
                        return;
                }
                wng.b(i, o25Var.e, r7);
                if (i3 == 35678) {
                    if (o25Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        wng.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, o25Var.g);
                    wng.d();
                }
                GLES20.glUniform1i(i2, o25Var.f ? 1 : 0);
                wng.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                wng.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        wng.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        List e;
        String str;
        String str2;
        int i;
        long parseLong;
        long parseLong2;
        boolean g;
        ooh oohVar;
        ij2 ij2Var = (ij2) this.f;
        if (this.b) {
            une.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        koi koiVar = new koi(ij2Var.b, ij2Var.c, this.a, (String) this.c, (rkh) this.d);
        cqh cqhVar = (cqh) this.e;
        y6h y6hVar = new y6h(koiVar, cqhVar);
        Context context = ij2Var.i.a;
        byte b = 0;
        int i2 = cqhVar != null ? cqhVar.c : 0;
        boolean booleanValue = ((Boolean) vki.i.a()).booleanValue();
        rfg rfgVar = null;
        String str3 = koiVar.h;
        int i3 = koiVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = vki.e;
                    yjg yjgVar = (yjg) concurrentHashMap.get(str3);
                    if (yjgVar == null) {
                        qqf qqfVar = vki.c;
                        poh f = poh.f();
                        qqfVar.getClass();
                        slg slgVar = new slg(qqfVar, str3, f);
                        yjgVar = (yjg) concurrentHashMap.putIfAbsent(str3, slgVar);
                        if (yjgVar == null) {
                            yjgVar = slgVar;
                        }
                    }
                    e = ((poh) yjgVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ooh oohVar2 = (ooh) it.next();
                    if (!oohVar2.f() || oohVar2.e() == 0 || oohVar2.e() == i2) {
                        if (!vki.b(vki.a(vki.d(context), oohVar2.g()), oohVar2.h(), oohVar2.i())) {
                            z = false;
                            break;
                        }
                    }
                }
            }
        } else {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null || !vki.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = vki.f;
                    yjg yjgVar2 = (yjg) hashMap.get(str3);
                    if (yjgVar2 == null) {
                        qqf qqfVar2 = vki.d;
                        qqfVar2.getClass();
                        hlg hlgVar = new hlg(qqfVar2, str3, rfgVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, hlgVar);
                        yjgVar2 = hlgVar;
                    }
                    str = (String) yjgVar2.a();
                }
                if (str != null) {
                    int indexOf = str.indexOf(44);
                    if (indexOf >= 0) {
                        str2 = str.substring(0, indexOf);
                        i = indexOf + 1;
                    } else {
                        str2 = "";
                        i = 0;
                    }
                    int indexOf2 = str.indexOf(47, i);
                    if (indexOf2 <= 0) {
                        Log.e("LogSamplerImpl", str.length() != 0 ? "Failed to parse the rule: ".concat(str) : new String("Failed to parse the rule: "));
                    } else {
                        try {
                            parseLong = Long.parseLong(str.substring(i, indexOf2));
                            parseLong2 = Long.parseLong(str.substring(indexOf2 + 1));
                        } catch (NumberFormatException e2) {
                            Log.e("LogSamplerImpl", str.length() != 0 ? "parseLong() failed while parsing: ".concat(str) : new String("parseLong() failed while parsing: "), e2);
                        }
                        if (parseLong < 0 || parseLong2 < 0) {
                            StringBuilder sb = new StringBuilder(72);
                            sb.append("negative values not supported: ");
                            sb.append(parseLong);
                            sb.append("/");
                            sb.append(parseLong2);
                            Log.e("LogSamplerImpl", sb.toString());
                        } else {
                            noh j = ooh.j();
                            j.b();
                            ((ooh) j.b).k(str2);
                            j.b();
                            ((ooh) j.b).l(parseLong);
                            j.b();
                            ((ooh) j.b).m(parseLong2);
                            kwg c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                f7h f7hVar = f7h.c;
                                f7hVar.getClass();
                                g = f7hVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new gq2();
                            }
                            oohVar = (ooh) c;
                            if (oohVar != null) {
                                z = vki.b(vki.a(vki.d(context), oohVar.g()), oohVar.h(), oohVar.i());
                            }
                        }
                    }
                }
                oohVar = null;
                if (oohVar != null) {
                }
            }
        }
        if (!z) {
            new y4b(rfgVar, b).a(Status.e);
            return;
        }
        fd4 fd4Var = ij2Var.g;
        fd4Var.getClass();
        fd4Var.d(2, new kph(y6hVar, fd4Var.i));
    }

    public final Object e() {
        ArrayList arrayList = (ArrayList) this.d;
        if (((ArrayList) this.c).isEmpty()) {
            return null;
        }
        Object obj = this.f;
        if (this.a >= arrayList.size()) {
            if (this.b) {
                Collections.shuffle(arrayList, (Random) this.e);
                this.a = 0;
            } else {
                this.a = 0;
            }
        }
        int i = this.a;
        this.a = i + 1;
        this.f = arrayList.get(i);
        return obj;
    }

    public final void f(String str, float[] fArr) {
        n25 n25Var = (n25) ((HashMap) this.e).get(str);
        n25Var.getClass();
        n25Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        n25Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        o25 o25Var = (o25) ((HashMap) this.f).get(str);
        o25Var.getClass();
        o25Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        o25 o25Var = (o25) ((HashMap) this.f).get(str);
        o25Var.getClass();
        System.arraycopy(fArr, 0, o25Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        o25 o25Var = (o25) ((HashMap) this.f).get(str);
        o25Var.getClass();
        o25Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        o25 o25Var = (o25) ((HashMap) this.f).get(str);
        o25Var.getClass();
        o25Var.e = i;
        o25Var.f = i2;
    }

    @Override // znf
    public final void onError(bof bofVar, Exception exc) {
        qe4.g(exc, true);
    }

    @Override // znf
    public final void onRenderedFirstFrame() {
        MediaController mediaController = (MediaController) this.f;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        mediaController.E();
        ny nyVar = mediaController.P0;
        if (nyVar != null && !nyVar.d) {
            mediaController.Q0 = true;
            nyVar.setDrawingReady(true);
            mediaController.R0.setTag(1);
        }
        if (mediaController.I0 == null || !up.x()) {
            return;
        }
        mediaController.I0.s0(true);
    }

    @Override // znf
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((z77) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // znf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.B0() || PhotoViewer.q0().V2 == null) {
            return false;
        }
        PhotoViewer.q0().W2 = surfaceTexture;
        return true;
    }

    @Override // znf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((qr9) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        ny nyVar = mediaController.P0;
        if (nyVar != null) {
            nyVar.a(f2, 0);
        }
    }

    @Override // znf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // znf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // znf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // znf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    public zf0(ArrayList arrayList) {
        this.b = true;
        ArrayList arrayList2 = new ArrayList(arrayList == null ? new ArrayList() : arrayList);
        this.c = arrayList2;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.d = arrayList3;
        this.a = 0;
        Random random = new Random();
        this.e = random;
        Collections.shuffle(arrayList3, random);
        this.a = 0;
        e();
    }

    public zf0(Context context, int i, int i2) {
        this(pjf.U(context, i), pjf.U(context, i2));
    }

    public zf0(ij2 ij2Var, byte[] bArr) {
        this.f = ij2Var;
        this.a = ij2Var.e;
        this.c = ij2Var.d;
        this.d = ij2Var.f;
        cqh cqhVar = new cqh();
        cqhVar.a = 0L;
        cqhVar.b = 0L;
        cqhVar.c = 0;
        if (hqh.a == null) {
            synchronized (vih.a) {
                if (hqh.a == null) {
                    hqh.a = new hqh[0];
                }
            }
        }
        cqhVar.d = hqh.a;
        byte[] bArr2 = zxg.b;
        cqhVar.e = bArr2;
        cqhVar.f = bArr2;
        cqhVar.h = "";
        cqhVar.n = "";
        cqhVar.r = "";
        cqhVar.s = 180000L;
        cqhVar.w = bArr2;
        cqhVar.x = "";
        cqhVar.y = zxg.a;
        cqhVar.H = false;
        this.e = cqhVar;
        this.b = false;
        cqhVar.H = bjg.a(ij2Var.a);
        ij2Var.h.getClass();
        cqhVar.a = System.currentTimeMillis();
        ij2Var.h.getClass();
        cqhVar.b = SystemClock.elapsedRealtime();
        cqhVar.s = TimeZone.getDefault().getOffset(cqhVar.a) / 1000;
        cqhVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zf0(MediaController mediaController, int i, z77 z77Var, int[] iArr, boolean z, qr9 qr9Var) {
        this.f = mediaController;
        this.a = i;
        this.c = z77Var;
        this.d = iArr;
        this.b = z;
        this.e = qr9Var;
    }
}
