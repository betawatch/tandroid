// default package

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yk9 extends ei0 {
    public final fg0 h;
    public final ype[] i;
    public int j;

    public yk9(Context context, boolean z) {
        super(2, z);
        try {
            fg0 fg0Var = new fg0(context, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_transformation_es2);
            this.h = fg0Var;
            float[] g = agg.g();
            fg0Var.h("uTexTransformationMatrix", g);
            fg0Var.h("uTransformationMatrix", g);
            fg0Var.h("uRgbMatrix", g);
            fg0Var.f("aFramePosition", agg.r());
            this.i = new ype[2];
        } catch (IOException | p55 e) {
            throw hef.a(e, -9223372036854775807L);
        }
    }

    @Override // ei0, m55
    public final void c(g55 g55Var, n55 n55Var, long j) {
        wyh.q(this.j < 2);
        super.c(g55Var, n55Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        n55 n55Var2 = arrayDeque.isEmpty() ? null : (n55) arrayDeque.getLast();
        n55Var2.getClass();
        this.i[i] = new ype(n55Var2, j);
    }

    @Override // ei0, m55
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override // ei0
    public final void h(int i, long j) {
        fg0 fg0Var = this.h;
        try {
            GLES20.glUseProgram(fg0Var.a);
            agg.d();
            fg0Var.j(i, 0, "uTexSampler");
            fg0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (p55 e) {
            throw hef.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            ype[] ypeVarArr = this.i;
            ype ypeVar = ypeVarArr[1];
            if (j >= ypeVar.b) {
                ype ypeVar2 = ypeVarArr[0];
                ypeVarArr[0] = ypeVar;
                this.j = i - 1;
                super.d(ypeVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override // m55
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (p55 e) {
                throw new hef(e);
            }
        } catch (p55 e2) {
            throw new hef(e2);
        }
    }

    @Override // ei0, m55
    public final void d(n55 n55Var) {
    }
}
