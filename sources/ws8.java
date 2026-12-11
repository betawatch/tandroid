// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws8 implements me9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ws8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // me9
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                bt8 bt8Var = (bt8) obj;
                if (view instanceof ps8) {
                    ps8 ps8Var = (ps8) view;
                    PremiumPreviewFragment.w0(i2, ps8Var.f.a);
                    bt8Var.u(new os8(eVar, (int) ps8Var.f.a, false));
                    break;
                }
                break;
            default:
                d4a d4aVar = (d4a) obj;
                ArrayList arrayList = d4aVar.r;
                k3a k3aVar = d4aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!djc.h(i2).p()) {
                        new os8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((a4a) arrayList.get(i)).a.h;
                        if (d4aVar.f(d4aVar.h == j ? null : ((a4a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < k3aVar.getChildCount()) {
                                if (k3aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        k3aVar.A0(-am.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= k3aVar.getChildCount() - 2) {
                                        k3aVar.A0(am.M(i3 == k3aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            k3aVar.N(new j62((byte) 3));
                            if (d4aVar.h != j) {
                                d4aVar.h = j;
                                ((c4a) view).a(true, true);
                                break;
                            } else {
                                d4aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
