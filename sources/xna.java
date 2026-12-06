// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xna extends oe9 {
    public final /* synthetic */ qna a;
    public final /* synthetic */ oqa b;

    public xna(oqa oqaVar, qna qnaVar) {
        this.b = oqaVar;
        this.a = qnaVar;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        qna qnaVar = this.a;
        if (qnaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            rna rnaVar = qnaVar.x;
            rnaVar.z1();
            if (S <= rnaVar.U) {
                rect.top = 0;
            } else {
                rect.top = ul.M(2.0f);
            }
            rect.right = qnaVar.x.C1(S) ? 0 : ul.M(2.0f);
            return;
        }
        if (!(view instanceof sqa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        sqa sqaVar = (sqa) view;
        qnaVar.h.getClass();
        int S2 = RecyclerView.S(sqaVar);
        int i = qnaVar.x.J;
        sqaVar.b0 = S2 < i;
        int i2 = S2 % i;
        sqaVar.W = i2 == 0;
        sqaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
