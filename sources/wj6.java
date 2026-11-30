// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wj6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ zj6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wj6(zj6 zj6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = zj6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        zj6 zj6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                nx7 nx7Var = zj6Var.f;
                if (!z && !zj6Var.b.isFocused()) {
                    f = 0.0f;
                }
                nx7Var.b(f, f, true);
                if (z) {
                    zj6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                ak6 ak6Var = zj6Var.h0;
                nx7 nx7Var2 = zj6Var.f;
                if (!z && !zj6Var.a.isFocused()) {
                    f = 0.0f;
                }
                nx7Var2.b(f, f, true);
                if (!z) {
                    if (zj6Var.F == 2) {
                        zj6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    ak6Var.c.setEditText(this);
                    ak6Var.c.setDispatchBackWhenEmpty(true);
                    if (zj6Var.F == 2) {
                        zj6Var.setCountryButtonText(xd6.M0(2131742409, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                zj6 zj6Var = this.e2;
                wj6 wj6Var = zj6Var.a;
                if (i == 67 && zj6Var.b.length() == 0) {
                    wj6Var.requestFocus();
                    wj6Var.setSelection(wj6Var.length());
                    wj6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.d2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    ak6 ak6Var = this.e2.h0;
                    short s = ak6.A0;
                    if (!ak6Var.L1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
