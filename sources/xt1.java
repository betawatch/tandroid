// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xt1 extends qua {
    public final /* synthetic */ byte O0;
    public final Object P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt1(Context context, AtomicReference atomicReference) {
        super(context);
        this.O0 = (byte) 1;
        this.P0 = atomicReference;
    }

    @Override // qua
    public final boolean k(CharSequence charSequence) {
        qua quaVar;
        switch (this.O0) {
            case 1:
                AtomicReference atomicReference = (AtomicReference) this.P0;
                if (atomicReference != null && (quaVar = (qua) atomicReference.get()) != null) {
                    quaVar.k(charSequence);
                }
                return l(charSequence, false);
            default:
                return super.k(charSequence);
        }
    }

    @Override // qua, android.view.View
    public final void onAttachedToWindow() {
        switch (this.O0) {
            case 2:
                super.onAttachedToWindow();
                ((zb8) this.P0).s.a();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // qua, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.O0) {
            case 2:
                super.onDetachedFromWindow();
                ((zb8) this.P0).s.b();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // qua, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.O0) {
            case 3:
                int rightDrawableX = getRightDrawableX();
                super.onDraw(canvas);
                if (rightDrawableX != getRightDrawableX()) {
                    ((ProfileActivity) this.P0).U3();
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // qua, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.O0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.P0;
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                if (isFocusable()) {
                    if (profileActivity.h != null || profileActivity.n != null) {
                        StringBuilder sb = new StringBuilder(getText());
                        if (profileActivity.n != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.n);
                        }
                        if (profileActivity.h != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(profileActivity.h);
                        }
                        accessibilityNodeInfo.setText(sb);
                        break;
                    }
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    @Override // qua
    public final void setTextColor(int i) {
        switch (this.O0) {
            case 3:
                ProfileActivity profileActivity = (ProfileActivity) this.P0;
                profileActivity.X5 = i;
                super.setTextColor(vo2.f(profileActivity.U5, i, profileActivity.i2(nwb.G6)));
                break;
            default:
                super.setTextColor(i);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        qua quaVar;
        byte b = this.O0;
        Object obj = this.P0;
        switch (b) {
            case 0:
                super.setTranslationY(f);
                kw1 kw1Var = (kw1) obj;
                if (this == kw1Var.S2[0] && kw1Var.W2[1] != null) {
                    if (kw1Var.c5 && f < 0.0f) {
                        kw1Var.O2.setTranslationY(f / 2.0f);
                        break;
                    } else {
                        kw1Var.O2.setTranslationY(0.0f);
                        break;
                    }
                }
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference != null && (quaVar = (qua) atomicReference.get()) != null) {
                    quaVar.setTranslationY(f);
                }
                super.setTranslationY(f);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xt1(byte b, Context context, Object obj) {
        super(context);
        this.O0 = b;
        this.P0 = obj;
    }
}
