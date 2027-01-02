// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ya1 extends ni0 {
    public final d93 N;
    public final r18 O;
    public h64 P;
    public long Q;

    public ya1() {
        super(6);
        this.N = new d93(1, 0);
        this.O = new r18();
    }

    @Override // ni0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!k() && this.Q < 100000 + j) {
            d93 d93Var = this.N;
            d93Var.clear();
            nf3 nf3Var = this.c;
            nf3Var.t();
            if (A(nf3Var, d93Var, 0) != -4 || d93Var.isEndOfStream()) {
                return;
            }
            long j3 = d93Var.e;
            this.Q = j3;
            boolean z = j3 < this.x;
            if (this.P != null && !z) {
                d93Var.d();
                ByteBuffer byteBuffer = d93Var.c;
                String str = ojf.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    r18 r18Var = this.O;
                    r18Var.L(limit, array);
                    r18Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(r18Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.P.a();
                }
            }
        }
    }

    @Override // ni0
    public final int G(wo4 wo4Var) {
        return "application/x-camera-motion".equals(wo4Var.t) ? s98.b(4, 0, 0, 0) : s98.b(0, 0, 0, 0);
    }

    @Override // ni0, bj8
    public final void c(int i, Object obj) {
        if (i == 8) {
            this.P = (h64) obj;
        }
    }

    @Override // ni0
    public final String j() {
        return "CameraMotionRenderer";
    }

    @Override // ni0
    public final void o() {
        h64 h64Var = this.P;
        if (h64Var != null) {
            h64Var.d();
        }
    }

    @Override // ni0
    public final void q(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        h64 h64Var = this.P;
        if (h64Var != null) {
            h64Var.d();
        }
    }
}
