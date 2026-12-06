// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn0 implements td, by7, q25 {
    public final /* synthetic */ qy0 a;

    public /* synthetic */ wn0(qy0 qy0Var) {
        this.a = qy0Var;
    }

    @Override // q25
    public final int i() {
        return svb.w0(svb.h5, this.a.H0);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        this.a.dismiss();
        z05.a1(false, null);
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        return this.a.V(zadVar);
    }
}
