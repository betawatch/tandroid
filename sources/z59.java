// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z59 extends y59 {
    public final /* synthetic */ b69 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z59(b69 b69Var, y59 y59Var, aqc aqcVar, boolean z) {
        super(y59Var, b69Var.l, b69Var.w, aqcVar, z, b69Var.y);
        this.g0 = b69Var;
    }

    @Override // y59
    public final float j() {
        return this.g0.a;
    }

    @Override // y59
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override // y59
    public final d8a l() {
        return this.g0.K;
    }

    @Override // y59
    public final boolean m() {
        return this.g0.x.c4();
    }

    @Override // y59
    public final boolean n() {
        b69 b69Var = this.g0;
        int j1 = b69Var.x.j1();
        long h1 = b69Var.x.h1();
        w59 w59Var = w59.B;
        if (w59Var == null) {
            return false;
        }
        int i = w59Var.a;
        if (i != 2 && i != 0) {
            return false;
        }
        long j = w59Var.o;
        return ((j != 0 && h1 == j) || j1 == w59Var.n) && w59Var.p.equals(this.r);
    }

    @Override // y59
    public final void o() {
        this.g0.E.remove(this.r);
    }
}
