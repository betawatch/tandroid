// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wac extends FrameLayout implements evb {
    private Path a;
    public final Paint b;
    public Boolean c;
    public final /* synthetic */ dbc d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wac(dbc dbcVar, Context context) {
        super(context);
        this.d = dbcVar;
        this.a = new Path();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(lvb.v0(lvb.h5, dbcVar.H0));
        lvb.m(paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dbc dbcVar = this.d;
        float B0 = dbcVar.B0(true);
        float W1 = pl.W1(p1f.a(B0 / pl.O(24.0f), 0.0f, 1.0f), 0, pl.M(12.0f));
        dbcVar.s1.setTranslationY(Math.max(pl.m, B0));
        boolean z = B0 <= ((float) pl.m) / 2.0f;
        Boolean bool = this.c;
        if (bool == null || bool.booleanValue() != z) {
            this.c = Boolean.valueOf(z);
            pl.p3(dbcVar.getWindow(), pl.B(z ? lvb.v0(lvb.h5, dbcVar.H0) : lvb.v(lvb.v0(lvb.s8, dbcVar.H0), 855638016)) > 0.721f);
        }
        dbcVar.E.setTranslationY(Math.max(dbcVar.E.getHeight() + pl.M(56.0f) + pl.m, B0) + getTranslationY() + ((-r1.getTop()) - dbcVar.E.getHeight()));
        this.a.rewind();
        RectF rectF = pl.P;
        rectF.set(0.0f, B0, getWidth(), getHeight() + W1);
        this.a.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.drawPath(this.a, this.b);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dbc dbcVar = this.d;
        xtb xtbVar = dbcVar.F1;
        mtb mtbVar = dbcVar.E1;
        if (mtbVar != null && xtbVar != null) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 1) {
                Log.d("TA2", "container dispatch act=" + motionEvent.getAction() + " inSel=" + mtbVar.w());
            }
            if (mtbVar.w() && xtbVar.onTouchEvent(motionEvent)) {
                Log.d("TA2", "overlay consumed (handle)");
                return true;
            }
            boolean b = xtbVar.b(motionEvent);
            if (motionEvent.getAction() == 1) {
                Log.d("TA2", "checkOnTap=" + b);
            }
            if (b) {
                motionEvent.setAction(3);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new oz((byte) 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        dbc dbcVar = this.d;
        dbcVar.E.setTranslationY(Math.max(dbcVar.E.getHeight() + pl.M(56.0f) + pl.m, dbcVar.B0(true)) + ((-r0.getTop()) - dbcVar.E.getHeight()) + f);
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.b.setColor(lvb.v0(lvb.h5, this.d.H0));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
