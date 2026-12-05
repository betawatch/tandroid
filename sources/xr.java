// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xr extends ee9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ee9
    public final void d(Rect rect, View view, RecyclerView recyclerView, re9 re9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bs bsVar = (bs) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = pl.M(18.0f);
                }
                if (b2 != bsVar.getAdapter().b() - 1) {
                    int b3 = bsVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = pl.M(24.0f);
                        break;
                    } else {
                        rect.right = ((bsVar.getWidth() - pl.M(36.0f)) - (pl.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = pl.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = pl.M(4.0f);
                    break;
                }
                break;
            case 2:
                dp3 dp3Var = (dp3) obj;
                if (dp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) dp3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((ny3) obj).e.C1(RecyclerView.S(view)) ? 0 : pl.M(4.0f);
                rect.bottom = pl.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof o04;
                uw uwVar = ((p04) obj).m1;
                if (!z) {
                    uwVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = pl.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -uwVar.getPaddingLeft();
                    rect.right = -uwVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                s44 s44Var = (s44) obj;
                f34 f34Var = s44Var.Q;
                if (!(view instanceof bbb)) {
                    if (!(view instanceof td9) && !(view instanceof k34)) {
                        if (view instanceof bf0) {
                            rect.bottom = pl.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -f34Var.getPaddingLeft();
                        rect.right = -f34Var.getPaddingRight();
                        if (view instanceof k34) {
                            rect.top = pl.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = pl.M(5.0f);
                    rect.right = pl.M(5.0f);
                    if (RecyclerView.S(view) + 1 > s44Var.S.F && !nic.h(s44Var.d1).p() && !s44Var.V0) {
                        rect.top = pl.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((oa7) obj).c.size() - 1) {
                    rect.bottom = pl.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, re9Var);
                cn7 cn7Var = (cn7) obj;
                if (RecyclerView.S(view) == cn7Var.T1.size()) {
                    rect.bottom = cn7Var.c2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                ia8 ia8Var = (ia8) obj;
                int i = ia8Var.c0;
                if (S >= i) {
                    int i2 = ia8Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? pl.M(8.0f) : 0;
                        rect.bottom = z3 ? pl.M(8.0f) : 0;
                        rect.left = z4 ? pl.M(10.0f) : 0;
                        rect.right = z5 ? pl.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, re9Var);
                l9a l9aVar = (l9a) obj;
                if (RecyclerView.S(view) == l9aVar.U1.size()) {
                    rect.bottom = l9aVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, re9Var);
                ijc ijcVar = (ijc) obj;
                if (RecyclerView.S(view) == ijcVar.W1.size()) {
                    rect.bottom = ijcVar.g2;
                    break;
                }
                break;
        }
    }
}
