// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zrd extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final hqa c;
    public final /* synthetic */ atd d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zrd(atd atdVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = atdVar;
                super(context);
                this.b = new RectF();
                this.c = new hqa(atdVar.a);
                break;
            default:
                this.d = atdVar;
                this.b = new RectF();
                this.c = new hqa(atdVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        hqa hqaVar = this.c;
        atd atdVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                fqd.H1(atdVar.I0, atdVar.C0, hqaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, hqaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                fqd.H1(atdVar.J0, atdVar.C0, hqaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, hqaVar.b(1.0f, 1));
                break;
        }
    }
}
