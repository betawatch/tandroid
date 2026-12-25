// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class vma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epa b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ qh7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ qoa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ qoa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ vma(epa epaVar, TLMethod tLMethod, qh7 qh7Var, String str, qoa qoaVar, boolean z, qoa qoaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = tLMethod;
        this.d = qh7Var;
        this.e = str;
        this.f = qoaVar;
        this.h = z;
        this.n = qoaVar2;
        this.r = obj;
        this.s = hashMap;
        this.w = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                break;
            case 1:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                break;
            default:
                this.b.N(this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w);
                break;
        }
    }
}
