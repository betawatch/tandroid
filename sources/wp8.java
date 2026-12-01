// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp8 implements ib9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wp8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // ib9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                bq8 bq8Var = (bq8) obj;
                if (view instanceof pp8) {
                    pp8 pp8Var = (pp8) view;
                    PremiumPreviewFragment.v0(i2, pp8Var.f.a);
                    bq8Var.t(new op8(eVar, (int) pp8Var.f.a, false));
                    break;
                }
                break;
            default:
                k1a k1aVar = (k1a) obj;
                ArrayList arrayList = k1aVar.r;
                c1a c1aVar = k1aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!dgc.h(i2).p()) {
                        new op8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((h1a) arrayList.get(i)).a.h;
                        if (k1aVar.f(k1aVar.h == j ? null : ((h1a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < c1aVar.getChildCount()) {
                                if (c1aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        c1aVar.A0(-gl.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= c1aVar.getChildCount() - 2) {
                                        c1aVar.A0(gl.M(i3 == c1aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            c1aVar.N(new q52((byte) 3));
                            if (k1aVar.h != j) {
                                k1aVar.h = j;
                                ((j1a) view).a(true, true);
                                break;
                            } else {
                                k1aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
