// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class zk3 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ ax7 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zk3(an3 an3Var, ze zeVar, k2d k2dVar, bxb bxbVar, long j, nyd nydVar) {
        this.c = an3Var;
        this.d = zeVar;
        this.e = k2dVar;
        this.f = bxbVar;
        this.b = j;
        this.g = nydVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        ax7 ax7Var = this.c;
        switch (b) {
            case 0:
                nm.h3(new nk3((an3) ax7Var, (ze) obj2, tLObject, (k2d) obj3, (bxb) tLObject2, this.b, tL_error, (nyd) obj));
                break;
            case 1:
                mk7 mk7Var = (mk7) ax7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                pzd pzdVar = (pzd) tLObject2;
                yj7 yj7Var = (yj7) obj;
                if (tL_error != null) {
                    nm.h3(new jg7(mk7Var, tL_error, eVar, pzdVar, (byte) 3));
                    if (yj7Var != null) {
                        nm.h3(new bi7(yj7Var, tL_error, (byte) 1));
                        break;
                    }
                } else {
                    nm.i3(new zh7(mk7Var, this.b, runnable, (byte) 1), 1000L);
                    break;
                }
                break;
            default:
                v4b v4bVar = (v4b) ax7Var;
                v4bVar.getClass();
                nm.h3(new nk3(v4bVar, (e21) obj3, (ze) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ zk3(mk7 mk7Var, long j, Runnable runnable, e eVar, pzd pzdVar, yj7 yj7Var) {
        this.c = mk7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = pzdVar;
        this.g = yj7Var;
    }

    public /* synthetic */ zk3(v4b v4bVar, e21 e21Var, ze zeVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = v4bVar;
        this.e = e21Var;
        this.d = zeVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
