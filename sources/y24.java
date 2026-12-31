// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y24 implements Runnable {
    public final /* synthetic */ z24 a;

    public y24(z24 z24Var) {
        this.a = z24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        ly3 ly3Var = new ly3(this, str, (byte) 6);
        if (wx3.d(str)) {
            l5b.J3.c(zhf.w0, str, new mw1(linkedHashSet, ly3Var, (byte) 19));
        } else {
            ly3Var.run();
        }
    }
}
