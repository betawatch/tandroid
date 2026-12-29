// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wne extends FrameLayout {
    public final /* synthetic */ int a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ ooe c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wne(ooe ooeVar, Context context, int i, Rect rect) {
        super(context);
        this.c = ooeVar;
        this.a = i;
        this.b = rect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ooe ooeVar = this.c;
        Drawable drawable = ooeVar.r;
        Rect rect = this.b;
        if (this.a == 0) {
            drawable.setBounds(ooeVar.a0.getLeft() - rect.left, 0, ooeVar.a0.getRight() + rect.right, getMeasuredHeight());
        } else {
            drawable.setBounds(-rect.left, 0, getMeasuredWidth() + rect.right, getMeasuredHeight());
        }
        ooeVar.r.draw(canvas);
    }
}
