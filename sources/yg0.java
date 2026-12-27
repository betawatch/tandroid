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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yg0 implements ple {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    /* JADX WARN: Type inference failed for: r0v6, types: [j95[], java.io.Serializable] */
    public yg0(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        ylf.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        ylf.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new i95[iArr2[0]];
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
            i95 i95Var = new i95(str3, GLES20.glGetAttribLocation(i2, str3));
            ((i95[]) this.c)[i] = i95Var;
            ((HashMap) this.e).put(str3, i95Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new j95[iArr4[0]];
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
            j95 j95Var = new j95(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((j95[]) this.d)[i5] = j95Var;
            ((HashMap) this.f).put(str4, j95Var);
        }
        ylf.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        ylf.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        ylf.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        int i;
        for (i95 i95Var : (i95[]) this.c) {
            FloatBuffer floatBuffer = i95Var.b;
            i4h.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(i95Var.a, (int) i95Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(i95Var.a);
            ylf.d();
        }
        for (j95 j95Var : (j95[]) this.d) {
            boolean z = this.b;
            int[] iArr = j95Var.d;
            float[] fArr = j95Var.c;
            int i2 = j95Var.a;
            int i3 = j95Var.b;
            if (i3 == 5124) {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                ylf.d();
            } else if (i3 != 5126) {
                if (i3 != 35815 && i3 != 36198) {
                    switch (i3) {
                        case 35664:
                            GLES20.glUniform2fv(i2, 1, fArr, 0);
                            ylf.d();
                            continue;
                        case 35665:
                            GLES20.glUniform3fv(i2, 1, fArr, 0);
                            ylf.d();
                            continue;
                        case 35666:
                            GLES20.glUniform4fv(i2, 1, fArr, 0);
                            ylf.d();
                            continue;
                        case 35667:
                            GLES20.glUniform2iv(i2, 1, iArr, 0);
                            ylf.d();
                            continue;
                        case 35668:
                            GLES20.glUniform3iv(i2, 1, iArr, 0);
                            ylf.d();
                            continue;
                        case 35669:
                            GLES20.glUniform4iv(i2, 1, iArr, 0);
                            ylf.d();
                            continue;
                        default:
                            switch (i3) {
                                case 35675:
                                    GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                    ylf.d();
                                    continue;
                                case 35676:
                                    GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                    ylf.d();
                                    continue;
                                default:
                                    switch (i3) {
                                        case 35678:
                                        case 35679:
                                            break;
                                        default:
                                            dld.b(ayb.i(i3, "Unexpected uniform type: "));
                                            return;
                                    }
                            }
                    }
                }
                if (j95Var.e == 0) {
                    dld.b("No call to setSamplerTexId() before bind.");
                    return;
                }
                GLES20.glActiveTexture((j95Var.f ? 1 : 0) + 33984);
                ylf.d();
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
                        dld.b(ayb.i(i3, "Unexpected sampler type: "));
                        return;
                }
                ylf.b(i, j95Var.e, r7);
                if (i3 == 35678) {
                    if (j95Var.g == 9987) {
                        GLES20.glGenerateMipmap(3553);
                        ylf.d();
                    }
                    GLES20.glTexParameteri(3553, 10241, j95Var.g);
                    ylf.d();
                }
                GLES20.glUniform1i(i2, j95Var.f ? 1 : 0);
                ylf.d();
            } else {
                GLES20.glUniform1fv(i2, 1, fArr, 0);
                ylf.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        ylf.d();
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
        zmg zmgVar;
        jn2 jn2Var = (jn2) this.f;
        if (this.b) {
            dld.b("do not reuse LogEventBuilder");
            return;
        }
        boolean z = true;
        z = true;
        z = true;
        z = true;
        this.b = true;
        xmh xmhVar = new xmh(jn2Var.b, jn2Var.c, this.a, (String) this.c, (bjg) this.d);
        nog nogVar = (nog) this.e;
        j5g j5gVar = new j5g(xmhVar, nogVar);
        Context context = jn2Var.i.a;
        byte b = 0;
        int i2 = nogVar != null ? nogVar.c : 0;
        boolean booleanValue = ((Boolean) hjh.i.a()).booleanValue();
        xdf xdfVar = null;
        String str3 = xmhVar.h;
        int i3 = xmhVar.c;
        if (booleanValue) {
            if (str3 == null || str3.isEmpty()) {
                str3 = i3 >= 0 ? String.valueOf(i3) : null;
            }
            if (str3 != null) {
                if (context == null) {
                    e = Collections.EMPTY_LIST;
                } else {
                    ConcurrentHashMap concurrentHashMap = hjh.e;
                    iif iifVar = (iif) concurrentHashMap.get(str3);
                    if (iifVar == null) {
                        sh8 sh8Var = hjh.c;
                        ang f = ang.f();
                        sh8Var.getClass();
                        ckf ckfVar = new ckf(sh8Var, str3, f);
                        iifVar = (iif) concurrentHashMap.putIfAbsent(str3, ckfVar);
                        if (iifVar == null) {
                            iifVar = ckfVar;
                        }
                    }
                    e = ((ang) iifVar.a()).e();
                }
                Iterator it = e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    zmg zmgVar2 = (zmg) it.next();
                    if (!zmgVar2.f() || zmgVar2.e() == 0 || zmgVar2.e() == i2) {
                        if (!hjh.b(hjh.a(hjh.d(context), zmgVar2.g()), zmgVar2.h(), zmgVar2.i())) {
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
                if (context == null || !hjh.c(context)) {
                    str = null;
                } else {
                    HashMap hashMap = hjh.f;
                    iif iifVar2 = (iif) hashMap.get(str3);
                    if (iifVar2 == null) {
                        sh8 sh8Var2 = hjh.d;
                        sh8Var2.getClass();
                        rjf rjfVar = new rjf(sh8Var2, str3, xdfVar, z ? (byte) 1 : (byte) 0);
                        hashMap.put(str3, rjfVar);
                        iifVar2 = rjfVar;
                    }
                    str = (String) iifVar2.a();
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
                            ymg j = zmg.j();
                            j.b();
                            ((zmg) j.b).k(str2);
                            j.b();
                            ((zmg) j.b).l(parseLong);
                            j.b();
                            ((zmg) j.b).m(parseLong2);
                            uuf c = j.c();
                            byte byteValue = ((Byte) c.a(1)).byteValue();
                            if (byteValue == 1) {
                                g = true;
                            } else if (byteValue == 0) {
                                g = false;
                            } else {
                                q5g q5gVar = q5g.c;
                                q5gVar.getClass();
                                g = q5gVar.a(c.getClass()).g(c);
                                c.a(2);
                            }
                            if (!g) {
                                throw new ku2();
                            }
                            zmgVar = (zmg) c;
                            if (zmgVar != null) {
                                z = hjh.b(hjh.a(hjh.d(context), zmgVar.g()), zmgVar.h(), zmgVar.i());
                            }
                        }
                    }
                }
                zmgVar = null;
                if (zmgVar != null) {
                }
            }
        }
        if (!z) {
            new nlb(xdfVar, b).a(Status.e);
            return;
        }
        aj4 aj4Var = jn2Var.g;
        aj4Var.getClass();
        aj4Var.d(2, new vng(j5gVar, aj4Var.i));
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
        i95 i95Var = (i95) ((HashMap) this.e).get(str);
        i95Var.getClass();
        i95Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        i95Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        j95 j95Var = (j95) ((HashMap) this.f).get(str);
        j95Var.getClass();
        j95Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        j95 j95Var = (j95) ((HashMap) this.f).get(str);
        j95Var.getClass();
        System.arraycopy(fArr, 0, j95Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        j95 j95Var = (j95) ((HashMap) this.f).get(str);
        j95Var.getClass();
        j95Var.d[0] = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, int i2, String str) {
        j95 j95Var = (j95) ((HashMap) this.f).get(str);
        j95Var.getClass();
        j95Var.e = i;
        j95Var.f = i2;
    }

    @Override // ple
    public final void onError(rle rleVar, Exception exc) {
        mk4.g(exc, true);
    }

    @Override // ple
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

    @Override // ple
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((vh7) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override // ple
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.s0().V2 == null) {
            return false;
        }
        PhotoViewer.s0().W2 = surfaceTexture;
        return true;
    }

    @Override // ple
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        MediaController mediaController = (MediaController) this.f;
        float f2 = (((d5a) this.e) != null || i2 == 0) ? 1.0f : (i * f) / i2;
        mediaController.S0 = f2;
        gz gzVar = mediaController.P0;
        if (gzVar != null) {
            gzVar.a(f2, 0);
        }
    }

    @Override // ple
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ple
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // ple
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ple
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
        this(ghe.U(context, i), ghe.U(context, i2));
    }

    public yg0(jn2 jn2Var, byte[] bArr) {
        this.f = jn2Var;
        this.a = jn2Var.e;
        this.c = jn2Var.d;
        this.d = jn2Var.f;
        nog nogVar = new nog();
        nogVar.a = 0L;
        nogVar.b = 0L;
        nogVar.c = 0;
        if (sog.a == null) {
            synchronized (fhg.a) {
                if (sog.a == null) {
                    sog.a = new sog[0];
                }
            }
        }
        nogVar.d = sog.a;
        byte[] bArr2 = ewf.b;
        nogVar.e = bArr2;
        nogVar.f = bArr2;
        nogVar.h = "";
        nogVar.n = "";
        nogVar.r = "";
        nogVar.s = 180000L;
        nogVar.w = bArr2;
        nogVar.x = "";
        nogVar.y = ewf.a;
        nogVar.H = false;
        this.e = nogVar;
        this.b = false;
        nogVar.H = lhf.a(jn2Var.a);
        jn2Var.h.getClass();
        nogVar.a = System.currentTimeMillis();
        jn2Var.h.getClass();
        nogVar.b = SystemClock.elapsedRealtime();
        nogVar.s = TimeZone.getDefault().getOffset(nogVar.a) / 1000;
        nogVar.f = bArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yg0(MediaController mediaController, int i, vh7 vh7Var, int[] iArr, boolean z, d5a d5aVar) {
        this.f = mediaController;
        this.a = i;
        this.c = vh7Var;
        this.d = iArr;
        this.b = z;
        this.e = d5aVar;
    }
}
