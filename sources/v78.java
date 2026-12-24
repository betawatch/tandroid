// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.zip.Inflater;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v78 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public nzb D;
    public boolean E;
    public final an0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public hm8 a;
    public rb8 b;
    public coa c;
    public coa d;
    public ml9 f;
    public final jya g;
    public RectF h;
    public b21 i;
    public nzb k;
    public nzb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public oy w;
    public final float[] x;
    public float[] y;
    public nzb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final el9 e = new el9();

    public v78(jya jyaVar, Bitmap bitmap, int i, an0 an0Var) {
        this.F = an0Var;
        this.g = jyaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) jyaVar.a) * ((int) jyaVar.b)) << 2);
        this.x = y1f.b(jyaVar.a, jyaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(jyaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(jyaVar.b);
        this.m.putFloat(jyaVar.a);
        this.m.putFloat(jyaVar.b);
        this.m.rewind();
        if (this.n == null) {
            ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
            this.n = allocateDirect2;
            allocateDirect2.order(ByteOrder.nativeOrder());
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.rewind();
        }
    }

    public final void a(boolean z) {
        int i = this.o;
        int[] iArr = this.t;
        if (i != 0) {
            iArr[0] = i;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.o = 0;
        }
        nzb nzbVar = this.k;
        if (nzbVar != null) {
            nzbVar.a(z);
        }
        nzb nzbVar2 = this.D;
        if (nzbVar2 != null) {
            nzbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (nzb nzbVar3 : hashMap.values()) {
            if (nzbVar3 != null) {
                nzbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        nzb nzbVar4 = this.z;
        if (nzbVar4 != null) {
            nzbVar4.a(true);
        }
        nzb nzbVar5 = this.l;
        if (nzbVar5 != null) {
            nzbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (xna xnaVar : map.values()) {
                if (xnaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    xnaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        dhf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            jya jyaVar = this.g;
            GLES20.glViewport(0, 0, (int) jyaVar.a, (int) jyaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(TLObject.FLAG_14);
        }
        GLES20.glBindFramebuffer(36160, 0);
        hm8 hm8Var = this.a;
        if (hm8Var != null) {
            hm8Var.A2();
        }
        el9 el9Var = this.e;
        el9Var.h = 0;
        el9Var.g = 0.0d;
        ByteBuffer byteBuffer = el9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(rb8 rb8Var, int i, boolean z, uw5 uw5Var) {
        if (this.r == null || this.i == null) {
            return;
        }
        this.f.f(new an3(this, rb8Var, i, z, uw5Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final oy d(rb8 rb8Var, int i, RectF rectF) {
        oy m;
        hm8 hm8Var;
        Object obj;
        boolean z;
        b21 b21Var = this.i;
        if (rb8Var != null) {
            b21Var = rb8Var.e;
        }
        b21 b21Var2 = b21Var;
        if (this.F == null || !(((z = b21Var2 instanceof v11)) || (b21Var2 instanceof x11))) {
            m = m(rectF, false);
        } else {
            boolean z2 = this.E;
            if (rectF == null || !rectF.setIntersect(rectF, f())) {
                m = null;
            } else {
                ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, false, false).c;
                Object obj2 = this.a.b;
                oy oyVar = new oy(byteBuffer, 0, rectF);
                ByteBuffer byteBuffer2 = (ByteBuffer) h(rectF, true, true, false).c;
                Object obj3 = this.a.b;
                ((ml9) this.a.b).b.b(UUID.randomUUID(), new sj7((Object) this, (Object) oyVar, (Object) new oy(byteBuffer2, 1, rectF), z2, (byte) 6));
                m = oyVar;
            }
            this.E = z;
        }
        this.s++;
        int i2 = (this.F == null || !((b21Var2 instanceof v11) || (b21Var2 instanceof x11))) ? 1 : 2;
        for (int i3 = 0; i3 < i2; i3++) {
            GLES20.glBindFramebuffer(36160, i());
            int j = j();
            if (this.F != null && (((b21Var2 instanceof v11) && i3 == 0) || ((b21Var2 instanceof x11) && i3 == 1))) {
                nzb nzbVar = this.D;
                j = nzbVar != null ? nzbVar.c() : 0;
            }
            if (i3 == 1 && (b21Var2 instanceof v11)) {
                b21Var2 = new x11();
            }
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, j, 0);
            jya jyaVar = this.g;
            GLES20.glViewport(0, 0, (int) jyaVar.a, (int) jyaVar.b);
            xna xnaVar = (xna) this.r.get(b21Var2.h(1));
            if (xnaVar == null) {
                return null;
            }
            GLES20.glUseProgram(xnaVar.a);
            GLES20.glUniformMatrix4fv(xnaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
            GLES20.glUniform1i(xnaVar.d("texture"), 0);
            GLES20.glUniform1i(xnaVar.d("mask"), 1);
            xna.a(xnaVar.d("color"), fp2.p(i, (int) (b21Var2.e() * Color.alpha(i))));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, g());
            if (b21Var2 instanceof v11) {
                GLES20.glUniform1i(xnaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                an0 an0Var = this.F;
                if (an0Var != null) {
                    obj = an0Var.h;
                    fn0 fn0Var = an0Var.m;
                    GLES20.glBindTexture(3553, fn0Var != null ? fn0Var.s[2] : -1);
                    GLES20.glBlendFunc(1, 0);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    if (obj == null) {
                        synchronized (obj) {
                            GLES20.glDrawArrays(5, 0, 4);
                        }
                    } else {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                    GLES20.glBindTexture(3553, j());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                } else {
                    GLES20.glBindTexture(3553, this.z.c());
                }
            }
            obj = null;
            GLES20.glBlendFunc(1, 0);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            if (obj == null) {
            }
            GLES20.glBindTexture(3553, j());
            GLES20.glTexParameteri(3553, 10241, 9729);
        }
        GLES20.glBindFramebuffer(36160, 0);
        if (this.s <= 0 && (hm8Var = this.a) != null) {
            hm8Var.A2();
        }
        this.s--;
        el9 el9Var = this.e;
        el9Var.h = 0;
        el9Var.g = 0.0d;
        ByteBuffer byteBuffer3 = el9Var.j;
        if (byteBuffer3 != null) {
            byteBuffer3.position(0);
        }
        this.b = null;
        this.c = null;
        return m;
    }

    public final oy e(coa coaVar, int i, RectF rectF) {
        b21 b21Var = coaVar.a;
        if (b21Var == null) {
            b21Var = this.i;
        }
        oy m = m(rectF, this.F != null && (b21Var instanceof v11));
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        jya jyaVar = this.g;
        GLES20.glViewport(0, 0, (int) jyaVar.a, (int) jyaVar.b);
        xna xnaVar = (xna) this.r.get(b21Var.h(1));
        if (xnaVar == null) {
            return null;
        }
        GLES20.glUseProgram(xnaVar.a);
        GLES20.glUniformMatrix4fv(xnaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(xnaVar.d("texture"), 0);
        GLES20.glUniform1i(xnaVar.d("mask"), 1);
        xna.a(xnaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((b21Var instanceof v11) && this.z != null) {
            GLES20.glUniform1i(xnaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (b21Var instanceof a21) {
            GLES20.glUniform1i(xnaVar.d(TeXSymbolParser.TYPE_ATTR), coaVar.a.n());
            GLES20.glUniform2f(xnaVar.d("resolution"), jyaVar.a, jyaVar.b);
            GLES20.glUniform2f(xnaVar.d("center"), coaVar.b, coaVar.c);
            GLES20.glUniform2f(xnaVar.d("radius"), coaVar.d, coaVar.e);
            GLES20.glUniform1f(xnaVar.d("thickness"), coaVar.f);
            GLES20.glUniform1f(xnaVar.d("rounding"), coaVar.g);
            GLES20.glUniform2f(xnaVar.d("middle"), coaVar.i, coaVar.j);
            GLES20.glUniform1f(xnaVar.d("rotation"), coaVar.h);
            GLES20.glUniform1i(xnaVar.d("fill"), coaVar.l ? 1 : 0);
            GLES20.glUniform1f(xnaVar.d("arrowTriangleLength"), coaVar.k);
            GLES20.glUniform1i(xnaVar.d("composite"), 1);
            GLES20.glUniform1i(xnaVar.d("clear"), 0);
        }
        GLES20.glBlendFunc(1, 0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glBindFramebuffer(36160, 0);
        hm8 hm8Var = this.a;
        if (hm8Var != null && this.s <= 0) {
            hm8Var.A2();
        }
        this.s--;
        el9 el9Var = this.e;
        el9Var.h = 0;
        el9Var.g = 0.0d;
        ByteBuffer byteBuffer = el9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.J = 0.0f;
        this.H = false;
        this.I = 0.0f;
        this.d = null;
        this.b = null;
        this.c = null;
        return m;
    }

    public final RectF f() {
        jya jyaVar = this.g;
        return new RectF(0.0f, 0.0f, jyaVar.a, jyaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i != 0) {
            return i;
        }
        int b = nzb.b(this.g);
        this.p = b;
        return b;
    }

    public final fn4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        nzb nzbVar;
        fn4 fn4Var;
        xna xnaVar;
        nzb nzbVar2;
        int i = (int) rectF.left;
        int i2 = (int) rectF.top;
        int width = (int) rectF.width();
        int height = (int) rectF.height();
        GLES20.glGenFramebuffers(1, this.t, 0);
        int i3 = this.t[0];
        GLES20.glBindFramebuffer(36160, i3);
        GLES20.glGenTextures(1, this.t, 0);
        int i4 = this.t[0];
        GLES20.glBindTexture(3553, i4);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i4, 0);
        jya jyaVar = this.g;
        GLES20.glViewport(0, 0, (int) jyaVar.a, (int) jyaVar.b);
        Map map = this.r;
        Object obj = null;
        if (map != null) {
            xna xnaVar2 = (xna) map.get(z ? "nonPremultipliedBlit" : this.G ? "maskingBlit" : "blit");
            if (xnaVar2 != null) {
                GLES20.glUseProgram(xnaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i, -i2);
                float[] c = y1f.c(this.x, y1f.a(matrix));
                GLES20.glUniformMatrix4fv(xnaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (z || !this.G) {
                    GLES20.glUniform1i(xnaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (nzbVar = this.D) == null) ? j() : nzbVar.c());
                } else {
                    GLES20.glUniform1i(xnaVar2.d("texture"), 1);
                    GLES20.glUniform1i(xnaVar2.d("mask"), 0);
                    GLES20.glUniform1f(xnaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, (!z2 || (nzbVar2 = this.D) == null) ? j() : nzbVar2.c());
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                }
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(TLObject.FLAG_14);
                GLES20.glBlendFunc(1, 0);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glDrawArrays(5, 0, 4);
                if (z3 && !z2 && (xnaVar = (xna) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(xnaVar.a);
                    GLES20.glUniformMatrix4fv(xnaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(xnaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(xnaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(xnaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    fn0 fn0Var = this.F.m;
                    GLES20.glBindTexture(3553, fn0Var != null ? fn0Var.s[2] : -1);
                    GLES20.glUniform1f(xnaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(xnaVar.d("mask"), 2);
                    GLES20.glActiveTexture(33986);
                    GLES20.glBindTexture(3553, j());
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    synchronized (this.F.h) {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
                this.u.limit((width * height) << 2);
                GLES20.glReadPixels(0, 0, width, height, 6408, 5121, this.u);
                byte b = 14;
                if (z) {
                    fn4Var = new fn4(obj, this.u, b);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    fn4Var = new fn4(createBitmap, obj, b);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i3;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i4;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return fn4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            dhf.a();
        }
        return this.o;
    }

    public final int j() {
        nzb nzbVar = this.k;
        if (nzbVar != null) {
            return nzbVar.c();
        }
        return 0;
    }

    public final void k(coa coaVar) {
        if (coaVar == null) {
            return;
        }
        this.f.f(new r78(this, coaVar, (byte) 0));
    }

    public final void l(rb8 rb8Var, boolean z, boolean z2) {
        int i;
        int i2;
        double d;
        ir8[] ir8VarArr;
        double d2;
        double d3;
        float atan2;
        ir8 ir8Var;
        float f;
        double d4;
        boolean z3;
        ir8 ir8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        char c;
        char c2;
        this.b = rb8Var;
        if (rb8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            dhf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                jya jyaVar = this.g;
                GLES20.glViewport(0, 0, (int) jyaVar.a, (int) jyaVar.b);
                float f5 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(TLObject.FLAG_14);
                }
                Map map = this.r;
                if (map == null) {
                    return;
                }
                b21 b21Var = rb8Var.e;
                int i3 = 2;
                xna xnaVar = (xna) map.get(b21Var.h(2));
                if (xnaVar == null) {
                    return;
                }
                GLES20.glUseProgram(xnaVar.a);
                nzb nzbVar = (nzb) this.j.get(Integer.valueOf(b21Var.k()));
                if (nzbVar == null) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = false;
                    nzbVar = new nzb(BitmapFactory.decodeResource(a.b.getResources(), b21Var.k(), options));
                    this.j.put(Integer.valueOf(b21Var.k()), nzbVar);
                }
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, nzbVar.c());
                GLES20.glUniformMatrix4fv(xnaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                GLES20.glUniform1i(xnaVar.d("texture"), 0);
                el9 el9Var = this.e;
                if (z2) {
                    el9Var.f = 1.0f;
                } else {
                    el9Var.f = this.f.getScaleX();
                }
                el9 el9Var2 = this.e;
                el9Var2.a = rb8Var.d;
                el9Var2.b = rb8Var.e.j();
                el9Var2.c = z2 ? 1.0f : rb8Var.e.a();
                rb8Var.e.getClass();
                el9Var2.d = 0.0f;
                el9Var2.e = rb8Var.e.g();
                Vector vector = rb8Var.b;
                int size = vector == null ? 0 : vector.size();
                if (size == 0) {
                    i = 0;
                } else {
                    Vector vector2 = rb8Var.b;
                    if (size == 1) {
                        ir8[] ir8VarArr2 = new ir8[vector2.size()];
                        vector2.toArray(ir8VarArr2);
                        ir8 ir8Var3 = ir8VarArr2[0];
                        float f6 = ((el9Var2.a * el9Var2.e) * 1.0f) / el9Var2.f;
                        ir8Var3.getClass();
                        PointF pointF = new PointF((float) ir8Var3.a, (float) ir8Var3.b);
                        float f7 = Math.abs(el9Var2.d) > 0.0f ? el9Var2.d : 0.0f;
                        float f8 = el9Var2.c;
                        el9Var2.c();
                        el9Var2.b(1);
                        el9Var2.a(pointF, f6, f7, f8, 0);
                    } else {
                        int size2 = vector2.size();
                        ir8[] ir8VarArr3 = new ir8[size2];
                        vector2.toArray(ir8VarArr3);
                        el9Var2.c();
                        int i4 = 0;
                        while (i4 < size2 - 1) {
                            ir8 ir8Var4 = ir8VarArr3[i4];
                            int i5 = i4 + 1;
                            ir8 ir8Var5 = ir8VarArr3[i5];
                            double a = ir8Var4.a(ir8Var5);
                            int i6 = size2;
                            double d6 = ir8Var5.a - ir8Var4.a;
                            int i7 = i3;
                            double d7 = ir8Var5.b - ir8Var4.b;
                            double d8 = ir8Var5.c;
                            float f9 = f5;
                            double d9 = d8 - ir8Var4.c;
                            ir8 ir8Var6 = new ir8(1.0d, 1.0d, 0.0d);
                            if (Math.abs(el9Var2.d) > f9) {
                                ir8[] ir8VarArr4 = ir8VarArr3;
                                atan2 = el9Var2.d;
                                ir8VarArr = ir8VarArr4;
                                d = d9;
                                d2 = d6;
                                d3 = d8;
                            } else {
                                d = d9;
                                ir8VarArr = ir8VarArr3;
                                d2 = d6;
                                d3 = d8;
                                atan2 = (float) Math.atan2(d7, d2);
                            }
                            double d10 = d2;
                            float f10 = (float) ((((el9Var2.a * d3) * el9Var2.e) * 1.0d) / el9Var2.f);
                            double max = Math.max(1.0f, el9Var2.b * f10);
                            if (a > 0.0d) {
                                double d11 = 1.0d / a;
                                ir8Var = new ir8(d10 * d11, d7 * d11, d * d11);
                            } else {
                                ir8Var = ir8Var6;
                            }
                            float min = Math.min(1.0f, el9Var2.c * 1.15f);
                            boolean z4 = ir8Var4.d;
                            boolean z5 = ir8Var5.d;
                            ir8[] ir8VarArr5 = ir8VarArr;
                            int ceil = (int) Math.ceil((a - el9Var2.g) / max);
                            int i8 = el9Var2.h;
                            el9Var2.b(ceil);
                            ByteBuffer byteBuffer = el9Var2.j;
                            if (byteBuffer == null || i8 < 0) {
                                f = f10;
                            } else {
                                f = f10;
                                if (i8 < el9Var2.i) {
                                    byteBuffer.position(i8 * 20);
                                }
                            }
                            double d12 = el9Var2.g;
                            ir8 ir8Var7 = new ir8(ir8Var4.a + (ir8Var.a * d12), ir8Var4.b + (ir8Var.b * d12), ir8Var4.c + (ir8Var.c * d12));
                            double d13 = d12;
                            ir8 ir8Var8 = ir8Var7;
                            boolean z6 = true;
                            while (true) {
                                if (d13 > a) {
                                    d4 = d13;
                                    z3 = z5;
                                    ir8Var2 = ir8Var5;
                                    d5 = a;
                                    f2 = f;
                                    f3 = atan2;
                                    break;
                                }
                                d4 = d13;
                                z3 = z5;
                                ir8Var2 = ir8Var5;
                                f2 = f;
                                double d14 = a;
                                f3 = atan2;
                                ir8 ir8Var9 = ir8Var8;
                                boolean a2 = el9Var2.a(new PointF((float) ir8Var8.a, (float) ir8Var8.b), f2, f3, z4 ? min : el9Var2.c, -1);
                                d5 = d14;
                                if (!a2) {
                                    z6 = a2;
                                    break;
                                }
                                ir8 ir8Var10 = new ir8(ir8Var9.a + (ir8Var.a * max), ir8Var9.b + (ir8Var.b * max), ir8Var9.c + (ir8Var.c * max));
                                z6 = a2;
                                f = f2;
                                atan2 = f3;
                                z5 = z3;
                                a = d5;
                                ir8Var8 = ir8Var10;
                                ir8Var5 = ir8Var2;
                                d13 = d4 + max;
                                z4 = false;
                            }
                            if (z6 && z3) {
                                el9Var2.b(1);
                                el9Var2.a(new PointF((float) ir8Var2.a, (float) ir8Var2.b), f2, f3, min, -1);
                            }
                            el9Var2.g = d4 - d5;
                            size2 = i6;
                            i4 = i5;
                            i3 = i7;
                            f5 = f9;
                            ir8VarArr3 = ir8VarArr5;
                        }
                    }
                    float f11 = f5;
                    int i9 = i3;
                    rb8Var.a = el9Var2.g;
                    rectF = new RectF(f11, f11, f11, f11);
                    int i10 = el9Var2.h;
                    if (i10 <= 0) {
                        i = 0;
                    } else {
                        int i11 = i10 - 1;
                        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                        allocateDirect.order(ByteOrder.nativeOrder());
                        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                        asFloatBuffer.position(0);
                        ByteBuffer byteBuffer2 = el9Var2.j;
                        if (byteBuffer2 != null && el9Var2.i > 0) {
                            byteBuffer2.position(0);
                        }
                        int i12 = 0;
                        for (int i13 = 0; i13 < i10; i13++) {
                            float f12 = el9Var2.j.getFloat();
                            float f13 = el9Var2.j.getFloat();
                            float f14 = el9Var2.j.getFloat();
                            float f15 = el9Var2.j.getFloat();
                            float f16 = el9Var2.j.getFloat();
                            RectF rectF2 = new RectF(f12 - f14, f13 - f14, f12 + f14, f13 + f14);
                            float f17 = rectF2.left;
                            float f18 = rectF2.top;
                            float f19 = rectF2.right;
                            float f20 = rectF2.bottom;
                            float[] fArr = new float[8];
                            fArr[0] = f17;
                            fArr[1] = f18;
                            fArr[i9] = f19;
                            fArr[3] = f18;
                            fArr[4] = f17;
                            fArr[5] = f20;
                            fArr[6] = f19;
                            fArr[7] = f20;
                            float centerX = rectF2.centerX();
                            float centerY = rectF2.centerY();
                            Matrix matrix = new Matrix();
                            matrix.setRotate((float) Math.toDegrees(f15), centerX, centerY);
                            matrix.mapPoints(fArr);
                            matrix.mapRect(rectF2);
                            rectF2.left = (int) Math.floor(rectF2.left);
                            rectF2.top = (int) Math.floor(rectF2.top);
                            rectF2.right = (int) Math.ceil(rectF2.right);
                            rectF2.bottom = (int) Math.ceil(rectF2.bottom);
                            rectF.union(rectF2);
                            if (i12 != 0) {
                                c = 0;
                                asFloatBuffer.put(fArr[0]);
                                c2 = 1;
                                asFloatBuffer.put(fArr[1]);
                                f4 = 0.0f;
                                asFloatBuffer.put(0.0f);
                                asFloatBuffer.put(0.0f);
                                asFloatBuffer.put(f16);
                                i12++;
                            } else {
                                f4 = 0.0f;
                                c = 0;
                                c2 = 1;
                            }
                            asFloatBuffer.put(fArr[c]);
                            asFloatBuffer.put(fArr[c2]);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(f16);
                            asFloatBuffer.put(fArr[i9]);
                            asFloatBuffer.put(fArr[3]);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(f16);
                            asFloatBuffer.put(fArr[4]);
                            asFloatBuffer.put(fArr[5]);
                            asFloatBuffer.put(f4);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(f16);
                            asFloatBuffer.put(fArr[6]);
                            asFloatBuffer.put(fArr[7]);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(1.0f);
                            asFloatBuffer.put(f16);
                            int i14 = i12 + 4;
                            if (i13 != i11) {
                                asFloatBuffer.put(fArr[6]);
                                asFloatBuffer.put(fArr[7]);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f16);
                                i12 += 5;
                            } else {
                                i12 = i14;
                            }
                        }
                        asFloatBuffer.position(0);
                        GLES20.glVertexAttribPointer(0, 2, 5126, false, 20, (Buffer) asFloatBuffer.slice());
                        GLES20.glEnableVertexAttribArray(0);
                        asFloatBuffer.position(i9);
                        GLES20.glVertexAttribPointer(1, 2, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                        GLES20.glEnableVertexAttribArray(1);
                        asFloatBuffer.position(4);
                        GLES20.glVertexAttribPointer(2, 1, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                        GLES20.glEnableVertexAttribArray(2);
                        i = 0;
                        GLES20.glDrawArrays(5, 0, i12);
                    }
                }
                i2 = 36160;
            } else {
                i = 0;
                i2 = 36160;
            }
            GLES20.glBindFramebuffer(i2, i);
            hm8 hm8Var = this.a;
            if (hm8Var != null) {
                hm8Var.A2();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final oy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        ByteBuffer byteBuffer = (ByteBuffer) h(rectF, true, z, false).c;
        Object obj = this.a.b;
        oy oyVar = new oy(byteBuffer, z ? 1 : 0, rectF);
        ((ml9) this.a.b).b.b(UUID.randomUUID(), new t78(this, oyVar, (byte) 1));
        return oyVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(int i, rb8 rb8Var, float f) {
        Object obj;
        if (rb8Var != null) {
            b21 b21Var = rb8Var.e;
            if (b21Var == null) {
                b21Var = this.i;
            }
            boolean z = this.G && ((b21Var instanceof z11) || (b21Var instanceof x11));
            Map map = this.r;
            StringBuilder sb = new StringBuilder();
            sb.append(b21Var.h(0));
            sb.append(z ? "_masking" : "");
            xna xnaVar = (xna) map.get(sb.toString());
            if (xnaVar == null) {
                return;
            }
            GLES20.glUseProgram(xnaVar.a);
            GLES20.glUniformMatrix4fv(xnaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(xnaVar.d("texture"), 0);
            GLES20.glUniform1i(xnaVar.d("mask"), 1);
            xna.a(xnaVar.d("color"), fp2.p(rb8Var.c, (int) (b21Var.e() * Color.alpha(r1) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, j());
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i);
            if (z) {
                GLES20.glUniform1i(xnaVar.d("otexture"), 2);
                GLES20.glUniform1f(xnaVar.d("preview"), 0.4f);
                GLES20.glActiveTexture(33986);
                GLES20.glBindTexture(3553, this.l.c());
            }
            if (b21Var instanceof v11) {
                GLES20.glUniform1i(xnaVar.d("blured"), 2);
                GLES20.glActiveTexture(33986);
                an0 an0Var = this.F;
                if (an0Var != null) {
                    obj = an0Var.h;
                    fn0 fn0Var = an0Var.m;
                    GLES20.glBindTexture(3553, fn0Var != null ? fn0Var.s[2] : -1);
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    if (obj == null) {
                        synchronized (obj) {
                            GLES20.glDrawArrays(5, 0, 4);
                        }
                    } else {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                    dhf.a();
                }
                nzb nzbVar = this.z;
                if (nzbVar != null) {
                    GLES20.glBindTexture(3553, nzbVar.c());
                }
            }
            obj = null;
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            if (obj == null) {
            }
            dhf.a();
        }
    }

    public final void o(int i, int i2, coa coaVar, float f) {
        xna xnaVar;
        if (coaVar != null) {
            b21 b21Var = this.i;
            a21 a21Var = coaVar.a;
            if (a21Var != null && i == this.q) {
                b21Var = a21Var;
            }
            if (b21Var == null || this.f == null || (xnaVar = (xna) this.r.get(b21Var.h(0))) == null) {
                return;
            }
            GLES20.glUseProgram(xnaVar.a);
            GLES20.glUniformMatrix4fv(xnaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
            GLES20.glUniform1i(xnaVar.d("texture"), 0);
            GLES20.glUniform1i(xnaVar.d("mask"), 1);
            xna.a(xnaVar.d("color"), fp2.p(this.f.getCurrentColor(), (int) (Color.alpha(r6) * f)));
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, i2);
            if (b21Var instanceof a21) {
                GLES20.glUniform1i(xnaVar.d(TeXSymbolParser.TYPE_ATTR), ((a21) b21Var).n());
                int d = xnaVar.d("resolution");
                jya jyaVar = this.g;
                GLES20.glUniform2f(d, jyaVar.a, jyaVar.b);
                GLES20.glUniform2f(xnaVar.d("center"), coaVar.b, coaVar.c);
                GLES20.glUniform2f(xnaVar.d("radius"), coaVar.d, coaVar.e);
                GLES20.glUniform1f(xnaVar.d("thickness"), coaVar.f);
                GLES20.glUniform1f(xnaVar.d("rounding"), coaVar.g);
                GLES20.glUniform2f(xnaVar.d("middle"), coaVar.i, coaVar.j);
                GLES20.glUniform1f(xnaVar.d("rotation"), coaVar.h);
                GLES20.glUniform1i(xnaVar.d("fill"), coaVar.l ? 1 : 0);
                GLES20.glUniform1f(xnaVar.d("arrowTriangleLength"), coaVar.k);
                GLES20.glUniform1i(xnaVar.d("composite"), 0);
                GLES20.glUniform1i(xnaVar.d("clear"), coaVar == this.d ? 1 : 0);
            }
            GLES20.glBlendFunc(1, 771);
            GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
            GLES20.glEnableVertexAttribArray(0);
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
            GLES20.glEnableVertexAttribArray(1);
            GLES20.glDrawArrays(5, 0, 4);
            dhf.a();
        }
    }

    public final void p(oy oyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        hm8 hm8Var;
        nzb nzbVar;
        if (oyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) oyVar.d);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Inflater inflater = new Inflater(true);
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        inflater.setInput(bArr, 0, read);
                    }
                    while (true) {
                        int inflate = inflater.inflate(bArr2, 0, 1024);
                        if (inflate == 0) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr2, 0, inflate);
                        }
                    }
                    if (inflater.finished()) {
                        break;
                    } else {
                        inflater.needsInput();
                    }
                }
                inflater.end();
                ByteBuffer wrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                byteArrayOutputStream.close();
                fileInputStream.close();
                byteBuffer = wrap;
            } catch (Exception e) {
                zf4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (oyVar.b && (nzbVar = this.D) != null) {
                j = nzbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) oyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) oyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (hm8Var = this.a) != null) {
                hm8Var.A2();
            }
            if (!z || (file = (File) oyVar.d) == null) {
                return;
            }
            file.delete();
            oyVar.d = null;
        }
    }

    public final void q(b21 b21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = b21Var;
        if ((b21Var instanceof v11) && (bitmap = this.A) != null && this.F == null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = this.B;
            if (i == 90 || i == 270 || i == -90) {
                height = width;
                width = height;
            }
            if (this.C == null) {
                this.C = Bitmap.createBitmap((int) (width / 8.0f), (int) (height / 8.0f), Bitmap.Config.ARGB_8888);
            }
            Canvas canvas = new Canvas(this.C);
            canvas.save();
            canvas.scale(0.125f, 0.125f);
            if (this.M != null) {
                this.M = new Paint(1);
            }
            canvas.save();
            canvas.rotate(i);
            if (i == 90) {
                canvas.translate(0.0f, -width);
            } else if (i == 180) {
                canvas.translate(-width, -height);
            } else if (i == 270) {
                canvas.translate(-height, 0.0f);
            }
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.M);
            canvas.restore();
            ml9 ml9Var = this.f;
            if (ml9Var != null && (c = ml9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            nzb nzbVar = this.z;
            if (nzbVar != null) {
                nzbVar.a(false);
            }
            this.z = new nzb(this.C);
        }
    }
}
