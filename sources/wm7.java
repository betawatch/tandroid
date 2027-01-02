// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wm7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ xm7 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wm7(xm7 xm7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = xm7Var;
    }

    @Override // th5, org.telegram.ui.Components.EditTextBoldCursor, su3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(eve.v0(null, eve.B6, false));
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        xm7 xm7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                wx7 wx7Var = xm7Var.r1;
                if (!z && !xm7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                wx7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                wx7 wx7Var2 = xm7Var.r1;
                if (!z && !xm7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                wx7Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    xm7 xm7Var = this.h2;
                    if (xm7Var.I1.length() == 0) {
                        xm7Var.G1.requestFocus();
                        wm7 wm7Var = xm7Var.G1;
                        wm7Var.setSelection(wm7Var.length());
                        xm7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}
