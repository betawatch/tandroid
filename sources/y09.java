// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y09 extends nla {
    public final /* synthetic */ z09 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y09(z09 z09Var, Context context, l09 l09Var) {
        super(context);
        this.h = z09Var;
        this.f = glc.t0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        zu2.r(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ii6.a0 ? 5 : 3) | 16);
        gzb.X(textView, eyb.F6, l09Var);
        addView(textView, j3f.t(-1, -2, (ii6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        gd6 gd6Var = new gd6(context, l09Var);
        this.b = gd6Var;
        gzb.X(gd6Var, eyb.A6, l09Var);
        gd6Var.setTextSize(1, 14.0f);
        gzb.G(gd6Var, eyb.D6, l09Var);
        gzb.C(gd6Var, eyb.E6, l09Var);
        final byte b2 = 0;
        gd6Var.setMovementMethod(new xl((byte) 0));
        gd6Var.setGravity(ii6.a0 ? 5 : 3);
        addView(gd6Var, j3f.t(-2, -2, ii6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, j3f.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(wxb.f(eyb.xi, 8.0f));
            t9f.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            gzb.X(textView2, eyb.Bi, l09Var);
            textView2.setTextSize(1, 14.0f);
            textView2.setTypeface(bm.o());
            linearLayout.addView(textView2, j3f.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: mla
                    public final /* synthetic */ y09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        y09 y09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new ki7(y09Var, y09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = y09Var.e;
                                ProfileActivity profileActivity = y09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new vhc(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: mla
                    public final /* synthetic */ y09 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        y09 y09Var = this.b;
                        switch (b3) {
                            case 0:
                                bm.f3(new ki7(y09Var, y09Var.e, (byte) 13));
                                break;
                            default:
                                int i2 = y09Var.e;
                                ProfileActivity profileActivity = y09Var.h.f;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new vhc(8, null));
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
