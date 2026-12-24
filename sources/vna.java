// default package

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ TLMethod c;
    public final /* synthetic */ fi7 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ qpa f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ qpa n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ HashMap s;
    public final /* synthetic */ boolean w;

    public /* synthetic */ vna(eqa eqaVar, TLMethod tLMethod, fi7 fi7Var, String str, qpa qpaVar, boolean z, qpa qpaVar2, Object obj, HashMap hashMap, boolean z2, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = tLMethod;
        this.d = fi7Var;
        this.e = str;
        this.f = qpaVar;
        this.h = z;
        this.n = qpaVar2;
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
