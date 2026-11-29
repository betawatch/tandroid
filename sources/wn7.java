// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wn7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ xn7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wn7(xn7 xn7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = xn7Var;
    }

    @Override // zh5, org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(brb.w0(null, brb.H6, false));
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        xn7 xn7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                qw7 qw7Var = xn7Var.s1;
                if (!z && !xn7Var.J1.isFocused()) {
                    f = 0.0f;
                }
                qw7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                qw7 qw7Var2 = xn7Var.s1;
                if (!z && !xn7Var.H1.isFocused()) {
                    f = 0.0f;
                }
                qw7Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    xn7 xn7Var = this.e2;
                    if (xn7Var.J1.length() == 0) {
                        xn7Var.H1.requestFocus();
                        wn7 wn7Var = xn7Var.H1;
                        wn7Var.setSelection(wn7Var.length());
                        xn7Var.H1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
