// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn3 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ m28 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vn3(yp3 yp3Var, df dfVar, TLRPC.User user, TLRPC.Chat chat, long j, i2d i2dVar) {
        this.c = yp3Var;
        this.d = dfVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = i2dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                an.h3(new hn3((yp3) m28Var, (df) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (i2d) obj));
                break;
            case 1:
                wp7 wp7Var = (wp7) m28Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                k3d k3dVar = (k3d) tLObject2;
                ip7 ip7Var = (ip7) obj;
                if (tL_error != null) {
                    an.h3(new ol7(wp7Var, tL_error, eVar, k3dVar, (byte) 3));
                    if (ip7Var != null) {
                        an.h3(new ln7(ip7Var, tL_error, (byte) 0));
                        break;
                    }
                } else {
                    an.i3(new kn7(wp7Var, this.b, runnable, (byte) 0), 1000L);
                    break;
                }
                break;
            default:
                hdb hdbVar = (hdb) m28Var;
                hdbVar.getClass();
                an.h3(new hn3(hdbVar, (e31) obj3, (df) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ vn3(wp7 wp7Var, long j, Runnable runnable, e eVar, k3d k3dVar, ip7 ip7Var) {
        this.c = wp7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = k3dVar;
        this.g = ip7Var;
    }

    public /* synthetic */ vn3(hdb hdbVar, e31 e31Var, df dfVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = hdbVar;
        this.e = e31Var;
        this.d = dfVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
