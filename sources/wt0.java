// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wt0 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt0(n1a n1aVar, Context context) {
        super(context);
        this.N1 = (byte) 5;
    }

    @Override // ew3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.N1) {
            case 4:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, ew3, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.N1) {
            case 0:
                super.onDetachedFromWindow();
                pl.v1(this);
                break;
            case 1:
                super.onDetachedFromWindow();
                pl.v1(this);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(64.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.N1) {
            case 2:
                if (isEnabled()) {
                    break;
                }
                break;
            case 5:
                if (isEnabled()) {
                    motionEvent.getAction();
                    break;
                }
                break;
            case 6:
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
            case 7:
                if (motionEvent.getAction() == 0 && !pl.G3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wt0(Context context, byte b) {
        super(context);
        this.N1 = b;
    }
}
