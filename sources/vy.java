// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vy extends x9d {
    public final /* synthetic */ cz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy(cz czVar, zy zyVar) {
        super(zyVar);
        this.g = czVar;
    }

    @Override // x9d
    public final void b(kad kadVar) {
        if ((kadVar.a.c() & 8) != 0) {
            cz czVar = this.g;
            czVar.U = false;
            czVar.b.removeCallbacks(czVar.V);
        }
        super.b(kadVar);
    }

    @Override // x9d
    public final void c(kad kadVar) {
        cz czVar = this.g;
        ty tyVar = czVar.V;
        zy zyVar = czVar.b;
        if (Build.VERSION.SDK_INT < 30 || (kadVar.a.c() & 8) == 0) {
            return;
        }
        czVar.U = true;
        zyVar.removeCallbacks(tyVar);
        zyVar.postDelayed(tyVar, 150L);
    }

    @Override // x9d
    public final cxa e(kad kadVar, cxa cxaVar) {
        if ((kadVar.a.c() & 8) != 0) {
            cz czVar = this.g;
            czVar.U = false;
            czVar.b.removeCallbacks(czVar.V);
        }
        super.e(kadVar, cxaVar);
        return cxaVar;
    }
}
