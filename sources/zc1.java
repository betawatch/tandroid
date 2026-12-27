// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zc1 extends nj0 {
    public final se3 N;
    public final td8 O;
    public nd4 P;
    public long Q;

    public zc1() {
        super(6);
        this.N = new se3(1, 0);
        this.O = new td8();
    }

    @Override // nj0
    public final void B(long j, long j2) {
        float[] fArr;
        while (!j() && this.Q < 100000 + j) {
            se3 se3Var = this.N;
            se3Var.clear();
            si4 si4Var = this.c;
            si4Var.k();
            if (A(si4Var, se3Var, 0) != -4 || se3Var.isEndOfStream()) {
                return;
            }
            long j3 = se3Var.e;
            this.Q = j3;
            boolean z = j3 < this.x;
            if (this.P != null && !z) {
                se3Var.c();
                ByteBuffer byteBuffer = se3Var.c;
                String str = ufe.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] array = byteBuffer.array();
                    int limit = byteBuffer.limit();
                    td8 td8Var = this.O;
                    td8Var.L(limit, array);
                    td8Var.N(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(td8Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.P.b();
                }
            }
        }
    }

    @Override // nj0
    public final int G(bx4 bx4Var) {
        return "application/x-camera-motion".equals(bx4Var.t) ? dd9.b(4, 0, 0, 0) : dd9.b(0, 0, 0, 0);
    }

    @Override // nj0, hw8
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.P = (nd4) obj;
        }
    }

    @Override // nj0
    public final String i() {
        return "CameraMotionRenderer";
    }

    @Override // nj0
    public final void p() {
        nd4 nd4Var = this.P;
        if (nd4Var != null) {
            nd4Var.c();
        }
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.Q = Long.MIN_VALUE;
        nd4 nd4Var = this.P;
        if (nd4Var != null) {
            nd4Var.c();
        }
    }
}
