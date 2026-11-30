// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zja extends vy8 {
    public final /* synthetic */ yma x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zja(yma ymaVar, Context context, o9b o9bVar, yja yjaVar) {
        super(context, o9bVar, yjaVar);
        this.x = ymaVar;
    }

    @Override // vy8
    public final void b() {
        dka dkaVar;
        int measuredWidth = getMeasuredWidth();
        int visualHeight = (int) getVisualHeight();
        Rect rect = this.s;
        rect.set(0, 0, measuredWidth, visualHeight);
        setClipBounds(rect);
        invalidate();
        yma ymaVar = this.x;
        tla[] tlaVarArr = ymaVar.n0;
        if (tlaVarArr != null) {
            for (tla tlaVar : tlaVarArr) {
                if (tlaVar != null && (dkaVar = tlaVar.h) != null) {
                    int paddingTop = dkaVar.getPaddingTop();
                    dka dkaVar2 = tlaVar.h;
                    int paddingLeft = dkaVar2.getPaddingLeft();
                    int T = ymaVar.T(tlaVar.F);
                    int paddingRight = tlaVar.h.getPaddingRight();
                    dka dkaVar3 = tlaVar.h;
                    int S = ymaVar.S(ymaVar.s0());
                    dkaVar3.i3 = S;
                    dkaVar2.setPadding(paddingLeft, T, paddingRight, S);
                    int paddingTop2 = paddingTop - tlaVar.h.getPaddingTop();
                    if (paddingTop2 != 0) {
                        hl.K(tlaVar.h, new bja(tlaVar, paddingTop2, (byte) 2));
                    }
                }
                if (tlaVar != null && tlaVar.s != null) {
                    ymaVar.I1(tlaVar);
                }
            }
        }
        jk3 jk3Var = ymaVar.S0;
        if (jk3Var != null) {
            jk3Var.setTranslationY(ymaVar.O1);
        }
    }
}
