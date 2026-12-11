// default package

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z7a extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final /* synthetic */ Integer b;
    public final /* synthetic */ e9a c;

    public z7a(e9a e9aVar, Integer num) {
        this.c = e9aVar;
        this.b = num;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        e9a e9aVar = this.c;
        byte b = e9aVar.e1;
        float width = (this.b == null ? view.getWidth() / 2.0f : r2.intValue()) + am.M(20.0f);
        float width2 = (view.getWidth() - view.getPaddingLeft()) - view.getPaddingRight();
        float height = (view.getHeight() - view.getPaddingBottom()) - view.getPaddingTop();
        boolean m = e9aVar.m();
        Rect rect = this.a;
        if (m) {
            rect.set((int) ((width - (e9aVar.b1 * width)) + view.getPaddingLeft()), (int) ah4.A(1.0f, e9aVar.c1, am.M(b), ah4.A(1.0f, e9aVar.c1, height, view.getPaddingTop())), (int) (((width2 - width) * e9aVar.b1) + view.getPaddingLeft() + width), (int) ah4.A(1.0f, e9aVar.c1, am.M(b), view.getPaddingTop() + height));
        } else {
            rect.set((int) ((width - (e9aVar.b1 * width)) + view.getPaddingLeft()), view.getPaddingTop(), (int) (((width2 - width) * e9aVar.b1) + view.getPaddingLeft() + width), (int) ((height * e9aVar.c1) + view.getPaddingTop()));
        }
        outline.setRoundRect(rect, am.M(12.0f));
    }
}
