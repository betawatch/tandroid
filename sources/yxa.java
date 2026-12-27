// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yxa extends ub9 {
    public final /* synthetic */ t0b y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxa(t0b t0bVar, Context context, cob cobVar, xxa xxaVar, bqd bqdVar) {
        super(context, cobVar, xxaVar, bqdVar);
        this.y = t0bVar;
    }

    @Override // ub9
    public final void c() {
        cya cyaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.w;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        t0b t0bVar = this.y;
        pza[] pzaVarArr = t0bVar.b0;
        if (pzaVarArr != null) {
            for (pza pzaVar : pzaVarArr) {
                if (pzaVar != null && (cyaVar = pzaVar.h) != null) {
                    int paddingTop = cyaVar.getPaddingTop();
                    cya cyaVar2 = pzaVar.h;
                    int paddingLeft = cyaVar2.getPaddingLeft();
                    int U = t0bVar.U(pzaVar.y);
                    int paddingRight = pzaVar.h.getPaddingRight();
                    cya cyaVar3 = pzaVar.h;
                    int T = t0bVar.T(t0bVar.y0());
                    cyaVar3.l3 = T;
                    cyaVar2.setPadding(paddingLeft, U, paddingRight, T);
                    int paddingTop2 = paddingTop - pzaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        an.K(pzaVar.h, new bxa(pzaVar, paddingTop2, (byte) 2));
                    }
                }
                if (pzaVar != null && pzaVar.n != null) {
                    t0bVar.N1(pzaVar);
                }
            }
        }
        bq3 bq3Var = t0bVar.G0;
        if (bq3Var != null) {
            bq3Var.setTranslationY(t0bVar.B1);
        }
    }
}
