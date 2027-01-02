// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ywe extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final d8a c;
    public final /* synthetic */ oxe d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywe(oxe oxeVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = oxeVar;
                super(context);
                this.b = new RectF();
                this.c = new d8a(oxeVar.a);
                break;
            default:
                this.d = oxeVar;
                this.b = new RectF();
                this.c = new d8a(oxeVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        d8a d8aVar = this.c;
        oxe oxeVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                eve.H1(oxeVar.I0, oxeVar.C0, d8aVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, d8aVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                eve.H1(oxeVar.J0, oxeVar.C0, d8aVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, d8aVar.b(1.0f, 1));
                break;
        }
    }
}
