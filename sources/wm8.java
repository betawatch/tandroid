// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wm8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final xm8 b;

    public wm8(Context context, ave aveVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        addView(linearLayout, f2i.e(-1, -2, 80));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        fwe.Y(textView, fwe.g(eve.A6, 100), aveVar);
        textView.setTextSize(1, 13.0f);
        s98.o(textView, 17, null, 2131743207);
        linearLayout.addView(textView, f2i.t(-1, -2, 0, 16, 17, 17, 16));
        xm8 xm8Var = new xm8(aveVar, context, false);
        this.b = xm8Var;
        String M0 = md6.M0(2131743208, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "d ").setSpan(new jm2(0, context.getDrawable(R.drawable.msg_premium_normal)), 0, 1, 0);
        spannableStringBuilder.append((CharSequence) M0);
        xm8Var.n.setText(spannableStringBuilder);
        linearLayout.addView(xm8Var, f2i.t(-1, 48, 0, 16, 0, 16, 16));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        vm8 vm8Var;
        vm8 vm8Var2;
        switch (this.a) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName("android.widget.Button");
                xm8 xm8Var = this.b;
                CharSequence text = (!xm8Var.w || (vm8Var2 = xm8Var.r) == null) ? null : vm8Var2.getText();
                if (text == null && (vm8Var = xm8Var.n) != null) {
                    text = vm8Var.getText();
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
    public wm8(xm8 xm8Var, Context context) {
        super(context);
        this.b = xm8Var;
    }
}
