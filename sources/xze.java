// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xze implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xze(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yze yzeVar = (yze) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                yzeVar.d.setLoading(false);
                if (str != null) {
                    x51.b0(yzeVar).f0(str, false);
                    break;
                } else {
                    yzeVar.finishFragment();
                    cVar.Z();
                    break;
                }
            case 1:
                f0f f0fVar = (f0f) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    x51.b0(f0fVar).f0(str2, false);
                    break;
                } else {
                    f0fVar.finishFragment();
                    if (eVar instanceof pxe) {
                        an.i3(new k99(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 2:
                k1f k1fVar = (k1f) obj3;
                String str3 = (String) obj;
                k1fVar.getClass();
                ((qhe) obj2).a(str3);
                if (str3 == null && !k1fVar.r) {
                    if (k1fVar.getParentLayout() != null) {
                        for (e eVar2 : k1fVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof pxe) {
                                ((pxe) eVar2).h1();
                            }
                        }
                    }
                    k1fVar.finishFragment();
                    break;
                }
                break;
            case 3:
                ((a2f) obj3).l0((TL_wallet.tonConnectSession) obj2, (qhe) obj);
                break;
            case 4:
                q4f q4fVar = (q4f) obj3;
                h31 h31Var = (h31) obj;
                ((qs5[]) obj2)[0].finishFragment();
                uu uuVar = q4fVar.f;
                if (uuVar != null) {
                    q4fVar.finishFragment();
                    uuVar.a(h31Var);
                    break;
                } else {
                    g31.u(q4fVar.getParentActivity(), h31Var.c);
                    break;
                }
            default:
                z4f z4fVar = (z4f) obj3;
                z4fVar.getClass();
                an.h3(new yle(z4fVar, (y4f) obj2, (Bitmap) obj, (byte) 23));
                break;
        }
    }
}
