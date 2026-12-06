// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wna extends oe9 {
    public final /* synthetic */ qna a;

    public wna(qna qnaVar) {
        this.a = qnaVar;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        if (!(view instanceof sqa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        sqa sqaVar = (sqa) view;
        qna qnaVar = this.a;
        qnaVar.n.getClass();
        int S = RecyclerView.S(sqaVar);
        int i = qnaVar.r.J;
        sqaVar.b0 = S < i;
        int i2 = S % i;
        sqaVar.W = i2 == 0;
        sqaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
