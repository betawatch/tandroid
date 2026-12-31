// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xwe extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ kxe c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xwe(kxe kxeVar, Context context, int i, Rect rect) {
        super(context);
        this.c = kxeVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kxe kxeVar = this.c;
        Drawable drawable = kxeVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(kxeVar.a0.getLeft() - rect.left, 0, kxeVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        kxeVar.r.draw(canvas);
    }
}
