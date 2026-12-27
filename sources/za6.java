// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class za6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb6 b;
    public final /* synthetic */ cb4 c;

    public /* synthetic */ za6(pb6 pb6Var, cb4 cb4Var, byte b) {
        this.a = b;
        this.b = pb6Var;
        this.c = cb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        final byte b2 = 1;
        final cb4 cb4Var = this.c;
        final pb6 pb6Var = this.b;
        switch (b) {
            case 0:
                pb6Var.n0(cb4Var);
                break;
            case 1:
                cb4Var.m();
                pb6Var.o0(cb4Var, true);
                break;
            default:
                LinearLayout linearLayout = new LinearLayout(pb6Var.getContext());
                final byte b3 = 0;
                linearLayout.setOrientation(0);
                TextView textView = new TextView(pb6Var.getContext());
                int i = fqd.y8;
                pa6 pa6Var = pb6Var.v1;
                hrd.X(textView, i, pa6Var);
                textView.setBackground(fqd.L0(false));
                textView.setGravity(16);
                textView.setPadding(an.M(16.0f), 0, an.M(14.0f), 0);
                textView.setTextSize(1, 14.0f);
                textView.setTag(0);
                textView.setText(oo6.M0(2131747237, null));
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                textView.setEllipsize(truncateAt);
                textView.setOnClickListener(new View.OnClickListener() { // from class: ua6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        cb4 cb4Var2 = cb4Var;
                        pb6 pb6Var2 = pb6Var;
                        switch (b4) {
                            case 0:
                                pb6Var2.n0(cb4Var2);
                                o8 o8Var = pb6Var2.w1;
                                if (o8Var != null && o8Var.isShowing()) {
                                    pb6Var2.w1.d(true);
                                    break;
                                }
                                break;
                            default:
                                ((gmb) cb4Var2).r(true);
                                o8 o8Var2 = pb6Var2.w1;
                                if (o8Var2 != null && o8Var2.isShowing()) {
                                    pb6Var2.w1.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                linearLayout.addView(textView, hyg.o(-2, 48));
                if (cb4Var instanceof ynd) {
                    TextView textView2 = new TextView(pb6Var.getContext());
                    hrd.X(textView2, i, pa6Var);
                    textView2.setBackground(fqd.L0(false));
                    textView2.setGravity(16);
                    textView2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setEllipsize(truncateAt);
                    textView2.setTag(1);
                    textView2.setText(oo6.M0(2131747235, null));
                    textView2.setOnClickListener(new oa6(pb6Var, (byte) 2));
                    linearLayout.addView(textView2, hyg.o(-2, 48));
                }
                if (cb4Var instanceof gmb) {
                    TextView textView3 = new TextView(pb6Var.getContext());
                    hrd.X(textView3, i, pa6Var);
                    textView3.setBackgroundDrawable(fqd.L0(false));
                    textView3.setGravity(16);
                    textView3.setEllipsize(truncateAt);
                    textView3.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setTag(2);
                    textView3.setText(oo6.M0(2131750608, null));
                    textView3.setOnClickListener(new View.OnClickListener() { // from class: ua6
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b4 = b2;
                            cb4 cb4Var2 = cb4Var;
                            pb6 pb6Var2 = pb6Var;
                            switch (b4) {
                                case 0:
                                    pb6Var2.n0(cb4Var2);
                                    o8 o8Var = pb6Var2.w1;
                                    if (o8Var != null && o8Var.isShowing()) {
                                        pb6Var2.w1.d(true);
                                        break;
                                    }
                                    break;
                                default:
                                    ((gmb) cb4Var2).r(true);
                                    o8 o8Var2 = pb6Var2.w1;
                                    if (o8Var2 != null && o8Var2.isShowing()) {
                                        pb6Var2.w1.d(true);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.addView(textView3, hyg.o(-2, 48));
                }
                if (!(cb4Var instanceof np8) && !(cb4Var instanceof if1)) {
                    TextView textView4 = new TextView(pb6Var.getContext());
                    hrd.X(textView4, i, pa6Var);
                    textView4.setBackgroundDrawable(fqd.L0(false));
                    textView4.setGravity(16);
                    textView4.setEllipsize(truncateAt);
                    textView4.setPadding(an.M(14.0f), 0, an.M(16.0f), 0);
                    textView4.setTextSize(1, 14.0f);
                    textView4.setTag(2);
                    textView4.setText(oo6.M0(2131747236, null));
                    textView4.setOnClickListener(new oa6(pb6Var, (byte) 3));
                    linearLayout.addView(textView4, hyg.o(-2, 48));
                }
                pb6Var.x1.addView(linearLayout);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
                linearLayout.setLayoutParams(layoutParams);
                break;
        }
    }
}
