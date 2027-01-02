// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ze7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ ze7(hg7 hg7Var, long j, boolean z, r2c r2cVar, long j2) {
        this.e = hg7Var;
        this.b = j;
        this.d = z;
        this.f = r2cVar;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kmc kmcVar;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((hg7) obj).getMessagesController().P3(this.b, this.d, (r2c) tLObject, this.c);
                break;
            default:
                nva nvaVar = (nva) obj;
                int i = nvaVar.a;
                if (dja.b(xfb.b, tLObject)) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        x8d c2 = rd7.w1(i).c2(j2);
                        if (c2 != null && (kmcVar = c2.settings) != null) {
                            kmcVar.flags &= -16385;
                            kmcVar.charge_paid_message_stars = 0L;
                        }
                        rd7.w1(i).c4.edit().putLong(tm6.o(j2, "dialog_bar_paying_"), 0L).apply();
                        rd7.w1(i).l3(rd7.w1(i).b2(Long.valueOf(j2)), rd7.w1(i).O0(Long.valueOf(-j2)), true);
                        wu2.r(i).D(true);
                        jq7.f(i).k(jq7.U3, Long.valueOf(j2));
                        break;
                    } else {
                        nvaVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ze7(nva nvaVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = nvaVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
