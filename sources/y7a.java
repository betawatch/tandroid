// default package

import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class y7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eaa b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ y57 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ p9a f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ p9a n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ y7a(eaa eaaVar, TLObject tLObject, y57 y57Var, String str, p9a p9aVar, boolean z, p9a p9aVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = tLObject;
        this.d = y57Var;
        this.e = str;
        this.f = p9aVar;
        this.h = z;
        this.n = p9aVar2;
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
