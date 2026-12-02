// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wr extends zc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                as asVar = (as) obj;
                int b2 = recyclerView.U(view).b();
                if (b2 == 0) {
                    rect.left = ol.M(18.0f);
                }
                if (b2 != asVar.getAdapter().b() - 1) {
                    int b3 = asVar.getAdapter().b();
                    if (b3 != 4) {
                        rect.right = ol.M(24.0f);
                        break;
                    } else {
                        rect.right = ((asVar.getWidth() - ol.M(36.0f)) - (ol.M(58.0f) * b3)) / (b3 - 1);
                        break;
                    }
                } else {
                    rect.right = ol.M(18.0f);
                    break;
                }
            case 1:
                if (RecyclerView.S(view) == ((ArrayList) obj).size() - 1) {
                    rect.bottom = ol.M(4.0f);
                    break;
                }
                break;
            case 2:
                cp3 cp3Var = (cp3) obj;
                if (cp3Var.G0 > 0.0f && RecyclerView.S(view) == 0) {
                    rect.bottom += (int) cp3Var.G0;
                    break;
                }
                break;
            case 3:
                rect.right = ((ly3) obj).e.C1(RecyclerView.S(view)) ? 0 : ol.M(4.0f);
                rect.bottom = ol.M(4.0f);
                break;
            case 4:
                boolean z = view instanceof n04;
                tw twVar = ((o04) obj).m1;
                if (!z) {
                    twVar.getClass();
                    if (RecyclerView.S(view) == 1) {
                        rect.top = ol.M(14.0f);
                        break;
                    }
                } else {
                    rect.left = -twVar.getPaddingLeft();
                    rect.right = -twVar.getPaddingRight();
                    break;
                }
                break;
            case 5:
                r44 r44Var = (r44) obj;
                e34 e34Var = r44Var.Q;
                if (!(view instanceof o9b)) {
                    if (!(view instanceof mc9) && !(view instanceof j34)) {
                        if (view instanceof af0) {
                            rect.bottom = ol.M(12.0f);
                            break;
                        }
                    } else {
                        rect.left = -e34Var.getPaddingLeft();
                        rect.right = -e34Var.getPaddingRight();
                        if (view instanceof j34) {
                            rect.top = ol.M(8.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = ol.M(5.0f);
                    rect.right = ol.M(5.0f);
                    if (RecyclerView.S(view) + 1 > r44Var.S.F && !ygc.h(r44Var.d1).p() && !r44Var.V0) {
                        rect.top = ol.M(10.0f);
                        break;
                    }
                }
                break;
            case 6:
                if (RecyclerView.S(view) == ((da7) obj).c.size() - 1) {
                    rect.bottom = ol.M(4.0f);
                    break;
                }
                break;
            case 7:
                super.d(rect, view, recyclerView, md9Var);
                rm7 rm7Var = (rm7) obj;
                if (RecyclerView.S(view) == rm7Var.T1.size()) {
                    rect.bottom = rm7Var.c2;
                    break;
                }
                break;
            case 8:
                int S = RecyclerView.S(view);
                a98 a98Var = (a98) obj;
                int i = a98Var.c0;
                if (S >= i) {
                    int i2 = a98Var.g0;
                    if (S < i + i2) {
                        int i3 = S - i;
                        int i4 = i3 / 3;
                        boolean z2 = i4 == 0;
                        boolean z3 = i4 == (i2 - 1) / 3;
                        int i5 = i3 % 3;
                        boolean z4 = i5 == 0;
                        boolean z5 = i5 == 2;
                        rect.top = z2 ? ol.M(8.0f) : 0;
                        rect.bottom = z3 ? ol.M(8.0f) : 0;
                        rect.left = z4 ? ol.M(10.0f) : 0;
                        rect.right = z5 ? ol.M(10.0f) : 0;
                        break;
                    }
                }
                break;
            case 9:
                super.d(rect, view, recyclerView, md9Var);
                e8a e8aVar = (e8a) obj;
                if (RecyclerView.S(view) == e8aVar.U1.size()) {
                    rect.bottom = e8aVar.g2;
                    break;
                }
                break;
            default:
                super.d(rect, view, recyclerView, md9Var);
                thc thcVar = (thc) obj;
                if (RecyclerView.S(view) == thcVar.W1.size()) {
                    rect.bottom = thcVar.g2;
                    break;
                }
                break;
        }
    }
}
