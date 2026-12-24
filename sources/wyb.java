// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wyb extends df3 implements pyb {
    public pyb a;
    public long b;

    @Override // df3, w31
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // pyb
    public final int d(long j) {
        pyb pybVar = this.a;
        pybVar.getClass();
        return pybVar.d(j - this.b);
    }

    @Override // pyb
    public final long j(int i) {
        pyb pybVar = this.a;
        pybVar.getClass();
        return pybVar.j(i) + this.b;
    }

    @Override // pyb
    public final List p(long j) {
        pyb pybVar = this.a;
        pybVar.getClass();
        return pybVar.p(j - this.b);
    }

    @Override // pyb
    public final int q() {
        pyb pybVar = this.a;
        pybVar.getClass();
        return pybVar.q();
    }
}
