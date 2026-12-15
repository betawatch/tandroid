// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x09 extends mla {
    public final /* synthetic */ y09 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x09(y09 y09Var, Context context, k09 k09Var) {
        super(context);
        this.h = y09Var;
        this.f = dlc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((hi6.a0 ? 5 : 3) | 16);
        ezb.X(textView, cyb.F6, k09Var);
        addView(textView, h3f.t(-1, -2, (hi6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        fd6 fd6Var = new fd6(context, k09Var);
        this.b = fd6Var;
        ezb.X(fd6Var, cyb.A6, k09Var);
        fd6Var.setTextSize(1, 14.0f);
        ezb.G(fd6Var, cyb.D6, k09Var);
        ezb.C(fd6Var, cyb.E6, k09Var);
        final byte b2 = 0;
        fd6Var.setMovementMethod(new xl((byte) 0));
        fd6Var.setGravity(hi6.a0 ? 5 : 3);
        addView(fd6Var, h3f.t(-2, -2, hi6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, h3f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(uxb.f(cyb.xi, 8.0f));
            r9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            ezb.X(textView2, cyb.Bi, k09Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(bm.o());
            linearLayout.addView(textView2, h3f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: lla
                    public final /* synthetic */ x09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        x09 x09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new ji7(x09Var, x09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = x09Var.e;
                                ProfileActivity profileActivity = x09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new thc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new x8(3));
                                    break;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: lla
                    public final /* synthetic */ x09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        x09 x09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new ji7(x09Var, x09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = x09Var.e;
                                ProfileActivity profileActivity = x09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new thc(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new x8(3));
                                    break;
                                }
                        }
                    }
                });
            }
            i++;
        }
    }
}
