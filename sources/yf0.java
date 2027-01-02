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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yf0 implements ynf {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, s05[]] */
    public yf0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        kng.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        kng.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new r05[iArr2[0]];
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
            r05 r05Var = new r05(str3, GLES20.glGetAttribLocation(i2, str3));
            ((r05[]) this.c)[i] = r05Var;
            ((HashMap) this.e).put(str3, r05Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new s05[iArr4[0]];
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
            s05 s05Var = new s05(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((s05[]) this.d)[i5] = s05Var;
            ((HashMap) this.f).put(str4, s05Var);
        }
        kng.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        kng.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        kng.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (r05 r05Var : (r05[]) this.c) {
            FloatBuffer floatBuffer = r05Var.b;
            d7i.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(r05Var.a, (int) r05Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(r05Var.a);
            kng.d();
        }
        for (s05 s05Var : (s05[]) this.d) {
            boolean z = this.b;
            int[] iArr = s05Var.d;
            float[] fArr = s05Var.c;
            int i2 = s05Var.a;
            int i3 = s05Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                kng.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            kng.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            kng.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            kng.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            kng.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            kng.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            kng.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    kng.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    kng.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            fce.b(dja.j(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (s05Var.e == 0) {
                    fce.b("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((s05Var.f ? 1 : 0) + 33984);
                kng.d();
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
                        fce.b(dja.j(i3, "Unexpected sampler type: "));
                        return;
                }
                kng.b(i, s05Var.e, r7);
                if (i3 == 35678) {
                    if (s05Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        kng.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, s05Var.g);
                    kng.d();
                }
                GLES20.glUniform1i(i2, s05Var.f ? 1 : 0);
                kng.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                kng.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        kng.d();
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
        hoh hohVar;
        mi2 mi2Var = (mi2) this.f;
        if (this.b) {
            fce.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        doi doiVar = new doi(mi2Var.b, mi2Var.c, this.a, (String) this.c, (kkh) this.d);
        vph vphVar = (vph) this.e;
        r6h r6hVar = new r6h(doiVar, vphVar);
        Context context = mi2Var.i.a;
        byte b = 0;
        int i2 = vphVar != null ? vphVar.c : 0;
        boolean booleanValue = ((Boolean) pki.i.a()).booleanValue();
        nfg nfgVar = null;
        String str3 = doiVar.h;
        int i3 = doiVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = pki.e;
                    sjg sjgVar = (sjg) concurrentHashMap.get(str3);
                    if (sjgVar == null) {
                        mlf mlfVar = pki.c;
                        ioh f = ioh.f();
                        mlfVar.getClass();
                        mlg mlgVar = new mlg(mlfVar, str3, f);
                        sjgVar = (sjg) concurrentHashMap.putIfAbsent(str3, mlgVar);
                        if (sjgVar == null) {
                            sjgVar = mlgVar;
                        }
                    }
                    e = ((ioh) sjgVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    hoh hohVar2 = (hoh) it.next();
                    if (!hohVar2.f() || hohVar2.e() == 0 || hohVar2.e() == i2) {
                        if (!pki.b(pki.a(pki.d(context), hohVar2.g()), hohVar2.h(), hohVar2.i())) {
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
                if (context == null || !pki.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = pki.f;
                    sjg sjgVar2 = (sjg) hashMap.get(str3);
                    if (sjgVar2 == null) {
                        mlf mlfVar2 = pki.d;
                        mlfVar2.getClass();
                        blg blgVar = new blg(mlfVar2, str3, nfgVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, blgVar);
                        sjgVar2 = blgVar;
                    }
                    str = (String) sjgVar2.a();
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
                            goh j = hoh.j();
                            j.b();
                            ((hoh) j.b).k(str2);
                            j.b();
                            ((hoh) j.b).l(parseLong);
                            j.b();
                            ((hoh) j.b).m(parseLong2);
                            dwg c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                y6h y6hVar = y6h.c;
                                y6hVar.getClass();
                                g = y6hVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new kp2();
                            }
                            hohVar = (hoh) c;
                            if (hohVar != null) {
                                z = pki.b(pki.a(pki.d(context), hohVar.g()), hohVar.h(), hohVar.i());
                            }
                        }
                    }
                }
                hohVar = null;
                if (hohVar != null) {
                }
            }
        }
        if (!z) {
            new yza(nfgVar, b).a(Status.e);
            return;
        }
        mb4 mb4Var = mi2Var.g;
        mb4Var.getClass();
        mb4Var.d(2, new dph(r6hVar, mb4Var.i));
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
        r05 r05Var = (r05) ((HashMap) this.e).get(str);
        r05Var.getClass();
        r05Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        r05Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        s05 s05Var = (s05) ((HashMap) this.f).get(str);
        s05Var.getClass();
        s05Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        s05 s05Var = (s05) ((HashMap) this.f).get(str);
        s05Var.getClass();
        System.arraycopy(fArr, 0, s05Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        s05 s05Var = (s05) ((HashMap) this.f).get(str);
        s05Var.getClass();
        s05Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        s05 s05Var = (s05) ((HashMap) this.f).get(str);
        s05Var.getClass();
        s05Var.e = i;
        s05Var.f = i2;
    }

    @Override // ynf
    public final void onError(aof aofVar, Exception exc) {
        xc4.g(exc, true);
    }

    @Override // ynf
    public final void onRenderedFirstFrame() {
        MediaController mediaController = (MediaController) this.f;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        mediaController.E();
        my myVar = mediaController.P0;
        if (myVar != null && !myVar.d) {
            mediaController.Q0 = true;
            myVar.setDrawingReady(true);
            mediaController.R0.setTag(1);
        }
        if (mediaController.I0 == null || !up.x()) {
            return;
        }
        mediaController.I0.s0(true);
    }

    @Override // ynf
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((n57) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // ynf
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.s0().V2 == null) {
            return false;
        }
        PhotoViewer.s0().W2 = surfaceTexture;
        return true;
    }

    @Override // ynf
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((jn9) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        my myVar = mediaController.P0;
        if (myVar != null) {
            myVar.a(f2, 0);
        }
    }

    @Override // ynf
    public final void onSeekFinished(cl clVar) {
    }

    @Override // ynf
    public final void onSeekStarted(cl clVar) {
    }

    @Override // ynf
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ynf
    public final void onRenderedFirstFrame(cl clVar) {
    }

    public yf0(ArrayList arrayList) {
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

    public yf0(Context context, int i, int i2) {
        this(ojf.U(context, i), ojf.U(context, i2));
    }

    public yf0(mi2 mi2Var, byte[] bArr) {
        this.f = mi2Var;
        this.a = mi2Var.e;
        this.c = mi2Var.d;
        this.d = mi2Var.f;
        vph vphVar = new vph();
        vphVar.a = 0L;
        vphVar.b = 0L;
        vphVar.c = 0;
        if (aqh.a == null) {
            synchronized (oih.a) {
                if (aqh.a == null) {
                    aqh.a = new aqh[0];
                }
            }
        }
        vphVar.d = aqh.a;
        byte[] bArr2 = sxg.b;
        vphVar.e = bArr2;
        vphVar.f = bArr2;
        vphVar.h = "";
        vphVar.n = "";
        vphVar.r = "";
        vphVar.s = 180000L;
        vphVar.w = bArr2;
        vphVar.x = "";
        vphVar.y = sxg.a;
        vphVar.H = false;
        this.e = vphVar;
        this.b = false;
        vphVar.H = vig.a(mi2Var.a);
        mi2Var.h.getClass();
        vphVar.a = System.currentTimeMillis();
        mi2Var.h.getClass();
        vphVar.b = SystemClock.elapsedRealtime();
        vphVar.s = TimeZone.getDefault().getOffset(vphVar.a) / 1000;
        vphVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yf0(MediaController mediaController, int i, n57 n57Var, int[] iArr, boolean z, jn9 jn9Var) {
        this.f = mediaController;
        this.a = i;
        this.c = n57Var;
        this.d = iArr;
        this.b = z;
        this.e = jn9Var;
    }
}
