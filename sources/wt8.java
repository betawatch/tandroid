// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt8 implements of9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // of9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                bu8 bu8Var = (bu8) obj;
                if (view instanceof pt8) {
                    pt8 pt8Var = (pt8) view;
                    PremiumPreviewFragment.w0(i2, pt8Var.f.a);
                    bu8Var.t(new ot8(eVar, (int) pt8Var.f.a, false));
                    break;
                }
                break;
            default:
                i5a i5aVar = (i5a) obj;
                ArrayList arrayList = i5aVar.r;
                tc9 tc9Var = i5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!wkc.h(i2).p()) {
                        new ot8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((f5a) arrayList.get(i)).a.h;
                        if (i5aVar.f(i5aVar.h == j ? null : ((f5a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < tc9Var.getChildCount()) {
                                if (tc9Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        tc9Var.B0(-bm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= tc9Var.getChildCount() - 2) {
                                        tc9Var.B0(bm.M(i3 == tc9Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            tc9Var.O(new j62((byte) 3));
                            if (i5aVar.h != j) {
                                i5aVar.h = j;
                                ((h5a) view).a(true, true);
                                break;
                            } else {
                                i5aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
