// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt8 implements rf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // rf9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                eu8 eu8Var = (eu8) obj;
                if (view instanceof st8) {
                    st8 st8Var = (st8) view;
                    PremiumPreviewFragment.w0(i2, st8Var.f.a);
                    eu8Var.t(new rt8(eVar, (int) st8Var.f.a, false));
                    break;
                }
                break;
            default:
                l5a l5aVar = (l5a) obj;
                ArrayList arrayList = l5aVar.r;
                wc9 wc9Var = l5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!dlc.h(i2).p()) {
                        new rt8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((i5a) arrayList.get(i)).a.h;
                        if (l5aVar.f(l5aVar.h == j ? null : ((i5a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < wc9Var.getChildCount()) {
                                if (wc9Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        wc9Var.B0(-bm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= wc9Var.getChildCount() - 2) {
                                        wc9Var.B0(bm.M(i3 == wc9Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            wc9Var.O(new j62((byte) 3));
                            if (l5aVar.h != j) {
                                l5aVar.h = j;
                                ((k5a) view).a(true, true);
                                break;
                            } else {
                                l5aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
