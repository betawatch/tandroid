// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vq6 extends mf0 {
    public final /* synthetic */ k0c H;
    public final /* synthetic */ xq6 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq6(xq6 xq6Var, Context context, k0c k0cVar) {
        super(context);
        this.I = xq6Var;
        this.H = k0cVar;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        xq6 xq6Var = this.I;
        lib libVar = xq6Var.O;
        if (xq6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = bm.M(1.0f);
        libVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        libVar.a = false;
        libVar.b = false;
        libVar.v = true;
        libVar.o = false;
        libVar.J = this.H;
        TL_stories.StoryItem storyItem = xq6Var.r;
        libVar.d = storyItem;
        oib.h(storyItem.dialogId, canvas, this.a, libVar);
    }
}
