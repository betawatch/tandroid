// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class vwb extends zd3 implements owb {
    public owb a;
    public long b;

    @Override // owb
    public final int a(long j) {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.a(j - this.b);
    }

    @Override // zd3, w21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // owb
    public final long d(int i) {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.d(i) + this.b;
    }

    @Override // owb
    public final List h(long j) {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.h(j - this.b);
    }

    @Override // owb
    public final int l() {
        owb owbVar = this.a;
        owbVar.getClass();
        return owbVar.l();
    }
}
