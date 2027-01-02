// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y00 extends e6 {
    public final /* synthetic */ cwc a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ave c;

    public y00(cwc cwcVar, ave aveVar, Context context) {
        this.a = cwcVar;
        this.b = context;
        this.c = aveVar;
    }

    @Override // e6
    public final void b(int i) {
        Context context = this.b;
        cwc cwcVar = this.a;
        if (i != 3 && i != 2) {
            if (i == 4) {
                z00.X0(cwcVar, this.c, context);
                return;
            }
            return;
        }
        String str = rd7.w1(yhf.w0).S2 + "/auction/" + cwcVar.auction_slug;
        if (i == 3) {
            pm.g(str);
        } else {
            lda.C0(context, null, str, false, str).show();
        }
    }
}
