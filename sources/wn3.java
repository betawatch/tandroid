// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn3 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ a38 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wn3(zp3 zp3Var, df dfVar, TLRPC.User user, TLRPC.Chat chat, long j, q3d q3dVar) {
        this.c = zp3Var;
        this.d = dfVar;
        this.e = user;
        this.f = chat;
        this.b = j;
        this.g = q3dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                an.h3(new in3((zp3) a38Var, (df) obj2, tLObject, (TLRPC.User) obj3, (TLRPC.Chat) tLObject2, this.b, tL_error, (q3d) obj));
                break;
            case 1:
                kq7 kq7Var = (kq7) a38Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                s4d s4dVar = (s4d) tLObject2;
                wp7 wp7Var = (wp7) obj;
                if (tL_error != null) {
                    an.h3(new dm7(kq7Var, tL_error, eVar, s4dVar, (byte) 3));
                    if (wp7Var != null) {
                        an.h3(new ao7(wp7Var, tL_error, (byte) 0));
                        break;
                    }
                } else {
                    an.i3(new zn7(kq7Var, this.b, runnable, (byte) 0), 1000L);
                    break;
                }
                break;
            default:
                geb gebVar = (geb) a38Var;
                gebVar.getClass();
                an.h3(new in3(gebVar, (f31) obj3, (df) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                break;
        }
    }

    public /* synthetic */ wn3(kq7 kq7Var, long j, Runnable runnable, e eVar, s4d s4dVar, wp7 wp7Var) {
        this.c = kq7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = s4dVar;
        this.g = wp7Var;
    }

    public /* synthetic */ wn3(geb gebVar, f31 f31Var, df dfVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = gebVar;
        this.e = f31Var;
        this.d = dfVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
