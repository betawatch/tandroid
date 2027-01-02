// default package

import android.graphics.Bitmap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class x1g implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x1g(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                y1g y1gVar = (y1g) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                y1gVar.d.setLoading(false);
                if (str != null) {
                    d41.b0(y1gVar).g0(str, false);
                    break;
                } else {
                    y1gVar.finishFragment();
                    cVar.Z();
                    break;
                }
            case 1:
                f2g f2gVar = (f2g) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    d41.b0(f2gVar).g0(str2, false);
                    break;
                } else {
                    f2gVar.finishFragment();
                    if (eVar instanceof szf) {
                        pm.i3(new yt8(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 2:
                j3g j3gVar = (j3g) obj3;
                String str3 = (String) obj;
                j3gVar.getClass();
                ((xjf) obj2).a(str3);
                if (str3 == null && !j3gVar.r) {
                    if (j3gVar.getParentLayout() != null) {
                        for (e eVar2 : j3gVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof szf) {
                                ((szf) eVar2).h1();
                            }
                        }
                    }
                    j3gVar.finishFragment();
                    break;
                }
                break;
            case 3:
                ((n51) obj3).k0((y1d) obj2, (xjf) obj);
                break;
            case 4:
                j6g j6gVar = (j6g) obj3;
                p11 p11Var = (p11) obj;
                ((bi5[]) obj2)[0].finishFragment();
                hu huVar = j6gVar.f;
                if (huVar != null) {
                    j6gVar.finishFragment();
                    huVar.a(p11Var);
                    break;
                } else {
                    i4h.u(j6gVar.getParentActivity(), p11Var.c);
                    break;
                }
            default:
                t6g t6gVar = (t6g) obj3;
                t6gVar.getClass();
                pm.h3(new gmf(t6gVar, (s6g) obj2, (Bitmap) obj, (byte) 24));
                break;
        }
    }
}
