// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yc extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc(d0a d0aVar, Context context) {
        super(context);
        this.Q1 = (byte) 6;
    }

    @Override // bw3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.Q1) {
            case 5:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.Q1) {
            case 1:
                super.onDetachedFromWindow();
                pm.x1(this);
                break;
            case 2:
                super.onDetachedFromWindow();
                pm.x1(this);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Q1) {
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(64.0f), TLObject.FLAG_30));
                break;
            case 8:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.Q1) {
            case 0:
                if (motionEvent.getAction() == 1 && !hasFocus()) {
                    requestFocus();
                    pm.J3(this);
                }
                break;
            case 3:
                if (isEnabled()) {
                    break;
                }
                break;
            case 6:
                if (isEnabled()) {
                    motionEvent.getAction();
                    break;
                }
                break;
            case 7:
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
            case 9:
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
            case 10:
                if (motionEvent.getAction() == 0 && !pm.J3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yc(Context context, byte b) {
        super(context);
        this.Q1 = b;
    }
}
