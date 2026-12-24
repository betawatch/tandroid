// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ww6 extends yg0 {
    public final /* synthetic */ h8c K;
    public final /* synthetic */ yw6 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww6(yw6 yw6Var, Context context, h8c h8cVar) {
        super(context);
        this.L = yw6Var;
        this.K = h8cVar;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        yw6 yw6Var = this.L;
        hqb hqbVar = yw6Var.R;
        if (yw6Var.r == null) {
            super.onDraw(canvas);
            return;
        }
        float M = cn.M(1.0f);
        hqbVar.F.set(M, M, getMeasuredWidth() - r2, getMeasuredHeight() - r2);
        hqbVar.a = false;
        hqbVar.b = false;
        hqbVar.v = true;
        hqbVar.o = false;
        hqbVar.J = this.K;
        TL_stories.StoryItem storyItem = yw6Var.r;
        hqbVar.d = storyItem;
        kqb.h(storyItem.dialogId, canvas, this.a, hqbVar);
    }
}
