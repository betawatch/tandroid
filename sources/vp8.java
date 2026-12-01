// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp8 implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vp8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // hb9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                aq8 aq8Var = (aq8) obj;
                if (view instanceof op8) {
                    op8 op8Var = (op8) view;
                    PremiumPreviewFragment.u0(i2, op8Var.f.a);
                    aq8Var.t(new np8(eVar, (int) op8Var.f.a, false));
                    break;
                }
                break;
            default:
                j1a j1aVar = (j1a) obj;
                ArrayList arrayList = j1aVar.r;
                b1a b1aVar = j1aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!bgc.h(i2).p()) {
                        new np8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((g1a) arrayList.get(i)).a.h;
                        if (j1aVar.f(j1aVar.h == j ? null : ((g1a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < b1aVar.getChildCount()) {
                                if (b1aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        b1aVar.A0(-gl.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= b1aVar.getChildCount() - 2) {
                                        b1aVar.A0(gl.M(i3 == b1aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            b1aVar.N(new q52((byte) 3));
                            if (j1aVar.h != j) {
                                j1aVar.h = j;
                                ((i1a) view).a(true, true);
                                break;
                            } else {
                                j1aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
