// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wc extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc(uy9 uy9Var, Context context) {
        super(context);
        this.N1 = (byte) 6;
    }

    @Override // kv3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.N1) {
            case 5:
                return false;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.N1) {
            case 1:
                super.onDetachedFromWindow();
                hm.t1(this);
                break;
            case 2:
                super.onDetachedFromWindow();
                hm.t1(this);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.N1) {
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(64.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.N1) {
            case 0:
                if (motionEvent.getAction() == 1 && !hasFocus()) {
                    requestFocus();
                    hm.E3(this);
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
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
            case 8:
                if (motionEvent.getAction() == 0 && !hm.E3(this)) {
                    clearFocus();
                    requestFocus();
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc(Context context, byte b) {
        super(context);
        this.N1 = b;
    }
}
