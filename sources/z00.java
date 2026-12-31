// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z00 extends e6 {
    public final /* synthetic */ fwc a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wue c;

    public z00(fwc fwcVar, wue wueVar, Context context) {
        this.a = fwcVar;
        this.b = context;
        this.c = wueVar;
    }

    @Override // e6
    public final void b(int i) {
        Context context = this.b;
        fwc fwcVar = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                a10.X0(fwcVar, this.c, context);
                return;
            }
            return;
        }
        String str = gg7.w1(zhf.w0).S2 + "/auction/" + fwcVar.auction_slug;
        if (i == 3) {
            pm.g(str);
        } else {
            bia.B0(context, null, str, false, str).show();
        }
    }
}
