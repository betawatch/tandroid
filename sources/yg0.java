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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yg0 implements ake {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [i95[], java.io.Serializable] */
    public yg0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        qkf.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        qkf.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new h95[iArr2[0]];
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
            h95 h95Var = new h95(str3, GLES20.glGetAttribLocation(i2, str3));
            ((h95[]) this.c)[i] = h95Var;
            ((HashMap) this.e).put(str3, h95Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new i95[iArr4[0]];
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
            i95 i95Var = new i95(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((i95[]) this.d)[i5] = i95Var;
            ((HashMap) this.f).put(str4, i95Var);
        }
        qkf.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        qkf.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        qkf.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (h95 h95Var : (h95[]) this.c) {
            FloatBuffer floatBuffer = h95Var.b;
            v2h.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(h95Var.a, (int) h95Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(h95Var.a);
            qkf.d();
        }
        for (i95 i95Var : (i95[]) this.d) {
            boolean z = this.b;
            int[] iArr = i95Var.d;
            float[] fArr = i95Var.c;
            int i2 = i95Var.a;
            int i3 = i95Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                qkf.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            qkf.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            qkf.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            qkf.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            qkf.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            qkf.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            qkf.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    qkf.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    qkf.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            ujd.b(uwb.i(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (i95Var.e == 0) {
                    ujd.b("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((i95Var.f ? 1 : 0) + 33984);
                qkf.d();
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
                        ujd.b(uwb.i(i3, "Unexpected sampler type: "));
                        return;
                }
                qkf.b(i, i95Var.e, r7);
                if (i3 == 35678) {
                    if (i95Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        qkf.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, i95Var.g);
                    qkf.d();
                }
                GLES20.glUniform1i(i2, i95Var.f ? 1 : 0);
                qkf.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                qkf.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        qkf.d();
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
        klg klgVar;
        in2 in2Var = (in2) this.f;
        if (this.b) {
            ujd.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        ilh ilhVar = new ilh(in2Var.b, in2Var.c, this.a, (String) this.c, (mhg) this.d);
        ymg ymgVar = (ymg) this.e;
        u3g u3gVar = new u3g(ilhVar, ymgVar);
        Context context = in2Var.i.a;
        byte b = 0;
        int i2 = ymgVar != null ? ymgVar.c : 0;
        boolean booleanValue = ((Boolean) shh.i.a()).booleanValue();
        icf icfVar = null;
        String str3 = ilhVar.h;
        int i3 = ilhVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = shh.e;
                    tgf tgfVar = (tgf) concurrentHashMap.get(str3);
                    if (tgfVar == null) {
                        sg8 sg8Var = shh.c;
                        llg f = llg.f();
                        sg8Var.getClass();
                        nif nifVar = new nif(sg8Var, str3, f);
                        tgfVar = (tgf) concurrentHashMap.putIfAbsent(str3, nifVar);
                        if (tgfVar == null) {
                            tgfVar = nifVar;
                        }
                    }
                    e = ((llg) tgfVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    klg klgVar2 = (klg) it.next();
                    if (!klgVar2.f() || klgVar2.e() == 0 || klgVar2.e() == i2) {
                        if (!shh.b(shh.a(shh.d(context), klgVar2.g()), klgVar2.h(), klgVar2.i())) {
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
                if (context == null || !shh.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = shh.f;
                    tgf tgfVar2 = (tgf) hashMap.get(str3);
                    if (tgfVar2 == null) {
                        sg8 sg8Var2 = shh.d;
                        sg8Var2.getClass();
                        cif cifVar = new cif(sg8Var2, str3, icfVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, cifVar);
                        tgfVar2 = cifVar;
                    }
                    str = (String) tgfVar2.a();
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
                            jlg j = klg.j();
                            j.b();
                            ((klg) j.b).k(str2);
                            j.b();
                            ((klg) j.b).l(parseLong);
                            j.b();
                            ((klg) j.b).m(parseLong2);
                            ftf c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                b4g b4gVar = b4g.c;
                                b4gVar.getClass();
                                g = b4gVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new ju2();
                            }
                            klgVar = (klg) c;
                            if (klgVar != null) {
                                z = shh.b(shh.a(shh.d(context), klgVar.g()), klgVar.h(), klgVar.i());
                            }
                        }
                    }
                }
                klgVar = null;
                if (klgVar != null) {
                }
            }
        }
        if (!z) {
            new okb(icfVar, b).a(Status.e);
            return;
        }
        zi4 zi4Var = in2Var.g;
        zi4Var.getClass();
        zi4Var.d(2, new gmg(u3gVar, zi4Var.i));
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
        h95 h95Var = (h95) ((HashMap) this.e).get(str);
        h95Var.getClass();
        h95Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        h95Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        i95 i95Var = (i95) ((HashMap) this.f).get(str);
        i95Var.getClass();
        i95Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        i95 i95Var = (i95) ((HashMap) this.f).get(str);
        i95Var.getClass();
        System.arraycopy(fArr, 0, i95Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        i95 i95Var = (i95) ((HashMap) this.f).get(str);
        i95Var.getClass();
        i95Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        i95 i95Var = (i95) ((HashMap) this.f).get(str);
        i95Var.getClass();
        i95Var.e = i;
        i95Var.f = i2;
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
        lk4.g(exc, true);
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
        MediaController mediaController = (MediaController) this.f;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        mediaController.E();
        gz gzVar = mediaController.P0;
        if (gzVar != null && !gzVar.d) {
            mediaController.Q0 = true;
            gzVar.setDrawingReady(true);
            mediaController.R0.setTag(1);
        }
        if (mediaController.I0 == null || !fq.w()) {
            return;
        }
        mediaController.I0.s0(true);
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((hh7) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.s0().V2 == null) {
            return false;
        }
        PhotoViewer.s0().W2 = surfaceTexture;
        return true;
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((e4a) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        gz gzVar = mediaController.P0;
        if (gzVar != null) {
            gzVar.a(f2, 0);
        }
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    public yg0(ArrayList arrayList) {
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

    public yg0(Context context, int i, int i2) {
        this(ufe.U(context, i), ufe.U(context, i2));
    }

    public yg0(in2 in2Var, byte[] bArr) {
        this.f = in2Var;
        this.a = in2Var.e;
        this.c = in2Var.d;
        this.d = in2Var.f;
        ymg ymgVar = new ymg();
        ymgVar.a = 0L;
        ymgVar.b = 0L;
        ymgVar.c = 0;
        if (dng.a == null) {
            synchronized (qfg.a) {
                if (dng.a == null) {
                    dng.a = new dng[0];
                }
            }
        }
        ymgVar.d = dng.a;
        byte[] bArr2 = vuf.b;
        ymgVar.e = bArr2;
        ymgVar.f = bArr2;
        ymgVar.h = "";
        ymgVar.n = "";
        ymgVar.r = "";
        ymgVar.s = 180000L;
        ymgVar.w = bArr2;
        ymgVar.x = "";
        ymgVar.y = vuf.a;
        ymgVar.H = false;
        this.e = ymgVar;
        this.b = false;
        ymgVar.H = wff.a(in2Var.a);
        in2Var.h.getClass();
        ymgVar.a = System.currentTimeMillis();
        in2Var.h.getClass();
        ymgVar.b = SystemClock.elapsedRealtime();
        ymgVar.s = TimeZone.getDefault().getOffset(ymgVar.a) / 1000;
        ymgVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yg0(MediaController mediaController, int i, hh7 hh7Var, int[] iArr, boolean z, e4a e4aVar) {
        this.f = mediaController;
        this.a = i;
        this.c = hh7Var;
        this.d = iArr;
        this.b = z;
        this.e = e4aVar;
    }
}
