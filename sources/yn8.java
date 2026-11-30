// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yn8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final zn8 b;

    public yn8(Context context, trb trbVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, rwe.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        vsb.Y(textView, vsb.g(xrb.G6, 100), trbVar);
        textView.setTextSize(1, 13.0f);
        jl9.p(textView, 17, null, 2131743503);
        linearLayout.addView(textView, rwe.t(-1, -2, 0, 16, 17, 17, 16));
        zn8 zn8Var = new zn8(trbVar, context, false);
        this.b = zn8Var;
        String M0 = xd6.M0(2131743504, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new gn2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        zn8Var.f.setText(spannableStringBuilder);
        linearLayout.addView(zn8Var, rwe.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        xn8 xn8Var;
        xn8 xn8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                zn8 zn8Var = this.b;
                CharSequence text = (!zn8Var.r || (xn8Var2 = zn8Var.h) == null) ? null : xn8Var2.getText();
                if (text == null && (xn8Var = zn8Var.f) != null) {
                    text = xn8Var.getText();
                }
                if (text != null) {
                    accessibilityNodeInfo.setText(text);
                    if (getContentDescription() == null) {
                        accessibilityNodeInfo.setContentDescription(text);
                        break;
                    }
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn8(zn8 zn8Var, Context context) {
        super(context);
        this.b = zn8Var;
    }
}
