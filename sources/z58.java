// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z58 extends FrameLayout {
    public final Paint a;
    public float b;
    public eoa c;
    public final /* synthetic */ m d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z58(m mVar, Context context) {
        super(context);
        this.d = mVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        eoa eoaVar = this.c;
        if (eoaVar != null) {
            eoaVar.d();
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2) {
            this.b = f;
            TextView textView = this.d.Y;
            if (textView != null) {
                textView.setAlpha((f * 0.2f) + 0.8f);
            }
            invalidate();
            return;
        }
        float f2 = this.b;
        if (f2 == f) {
            return;
        }
        eoa eoaVar2 = new eoa(new jl4(f2 * 100.0f));
        foa foaVar = new foa(f * 100.0f);
        foaVar.b(z ? 500.0f : 650.0f);
        foaVar.a(1.0f);
        eoaVar2.m = foaVar;
        this.c = eoaVar2;
        eoaVar2.b(new d30(this, (byte) 10));
        this.c.a(new jx0(this, (byte) 7));
        this.c.h();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = eve.I6;
        m mVar = this.d;
        canvas.drawColor(mVar.getThemedColor(i));
        int themedColor = mVar.getThemedColor(eve.Ni);
        Paint paint = this.a;
        paint.setColor(themedColor);
        canvas.drawCircle(md6.a0 ? getWidth() - pm.M(28.0f) : pm.M(28.0f), -pm.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
