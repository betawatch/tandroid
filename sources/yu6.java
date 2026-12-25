// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yu6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ av6 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu6(av6 av6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = av6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        av6 av6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                da8 da8Var = av6Var.f;
                if (!z && !av6Var.b.isFocused()) {
                    f = 0.0f;
                }
                da8Var.b(f, f, true);
                if (z) {
                    av6Var.m0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                bv6 bv6Var = av6Var.m0;
                da8 da8Var2 = av6Var.f;
                if (!z && !av6Var.a.isFocused()) {
                    f = 0.0f;
                }
                da8Var2.b(f, f, true);
                if (!z) {
                    if (av6Var.I == 2) {
                        av6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    bv6Var.c.setEditText(this);
                    bv6Var.c.setDispatchBackWhenEmpty(true);
                    if (av6Var.I == 2) {
                        av6Var.setCountryButtonText(uo6.M0(2131742205, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                av6 av6Var = this.h2;
                yu6 yu6Var = av6Var.a;
                if (i == 67 && av6Var.b.length() == 0) {
                    yu6Var.requestFocus();
                    yu6Var.setSelection(yu6Var.length());
                    yu6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    bv6 bv6Var = this.h2.m0;
                    short s = bv6.G0;
                    if (!bv6Var.d2(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
