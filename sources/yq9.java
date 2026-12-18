// default package

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yq9 extends ai0 {
    public final ag0 h;
    public final pac[] i;
    public int j;

    public yq9(Context context, boolean z) {
        super(2, z);
        try {
            ag0 ag0Var = new ag0(context, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_transformation_es2);
            this.h = ag0Var;
            float[] g = c0e.g();
            ag0Var.h("uTexTransformationMatrix", g);
            ag0Var.h("uTransformationMatrix", g);
            ag0Var.h("uRgbMatrix", g);
            ag0Var.f("aFramePosition", c0e.r());
            this.i = new pac[2];
        } catch (IOException | n85 e) {
            throw kyc.a(e, -9223372036854775807L);
        }
    }

    @Override // ai0, k85
    public final void c(e85 e85Var, l85 l85Var, long j) {
        nif.q(this.j < 2);
        super.c(e85Var, l85Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        l85 l85Var2 = arrayDeque.isEmpty() ? null : (l85) arrayDeque.getLast();
        l85Var2.getClass();
        this.i[i] = new pac(l85Var2, j);
    }

    @Override // ai0, k85
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override // ai0
    public final void h(int i, long j) {
        ag0 ag0Var = this.h;
        try {
            GLES20.glUseProgram(ag0Var.a);
            c0e.d();
            ag0Var.j(i, 0, "uTexSampler");
            ag0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (n85 e) {
            throw kyc.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            pac[] pacVarArr = this.i;
            pac pacVar = pacVarArr[1];
            if (j >= pacVar.b) {
                pac pacVar2 = pacVarArr[0];
                pacVarArr[0] = pacVar;
                this.j = i - 1;
                super.d(pacVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override // k85
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (n85 e) {
                throw new kyc(e);
            }
        } catch (n85 e2) {
            throw new kyc(e2);
        }
    }

    @Override // ai0, k85
    public final void d(l85 l85Var) {
    }
}
