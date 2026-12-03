// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class xaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cda b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ s87 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ oca f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ oca n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ xaa(cda cdaVar, TLObject tLObject, s87 s87Var, String str, oca ocaVar, boolean z, oca ocaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = cdaVar;
        this.c = tLObject;
        this.d = s87Var;
        this.e = str;
        this.f = ocaVar;
        this.h = z;
        this.n = ocaVar2;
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
