// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.p;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vn2 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ int O1;
    public final /* synthetic */ p P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vn2(p pVar, Context context, int i, byte b) {
        super(context);
        this.N1 = b;
        this.P1 = pVar;
        this.O1 = i;
    }

    @Override // android.view.View
    public final boolean getGlobalVisibleRect(Rect rect, Point point) {
        switch (this.N1) {
            case 1:
                boolean globalVisibleRect = super.getGlobalVisibleRect(rect, point);
                rect.bottom = ol.M(40.0f) + rect.bottom;
                return globalVisibleRect;
            default:
                return super.getGlobalVisibleRect(rect, point);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.N1) {
            case 1:
                super.invalidate();
                this.P1.F[this.O1 - 1].invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.N1) {
            case 0:
                EditTextBoldCursor[] editTextBoldCursorArr = this.P1.F;
                if (getAlpha() == 1.0f && motionEvent.getAction() == 0) {
                    int i = this.O1 + 1;
                    if (editTextBoldCursorArr[i].isFocused()) {
                        ol.F3(editTextBoldCursorArr[i]);
                    } else {
                        editTextBoldCursorArr[i].requestFocus();
                    }
                }
                return false;
            default:
                if (getAlpha() != 1.0f) {
                    return false;
                }
                if (isFocused()) {
                    ol.F3(this);
                    return super.onTouchEvent(motionEvent);
                }
                requestFocus();
                return false;
        }
    }
}
