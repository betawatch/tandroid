// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vka implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yka b;

    public /* synthetic */ vka(yka ykaVar, byte b) {
        this.a = b;
        this.b = ykaVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = ykaVar.a2;
                ak7 ak7Var = ykaVar.p2;
                ykaVar.h2 = str;
                byte b2 = ykaVar.l2;
                if (b2 == 1) {
                    an.r(ak7Var);
                    an.i3(ak7Var, 350L);
                    break;
                } else if (b2 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        an.r(ak7Var);
                        an.i3(ak7Var, 350L);
                        break;
                    } else {
                        an.r(ak7Var);
                        arrayList.clear();
                        arrayList.addAll(jq0.f(ykaVar.k2.id));
                        ykaVar.d1(false, true);
                        ykaVar.a1(true);
                        break;
                    }
                } else if (b2 == 3) {
                    ykaVar.d1(false, true);
                    ykaVar.a1(true);
                    break;
                }
                break;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = ykaVar.a2;
                if (!TextUtils.isEmpty(ykaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    ykaVar.e1(true, true);
                    ykaVar.a1(true);
                    break;
                }
                break;
        }
    }
}
