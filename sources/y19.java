// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y19 extends hma {
    public final /* synthetic */ z19 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y19(z19 z19Var, Context context, ule uleVar) {
        super(context);
        this.h = z19Var;
        this.f = t9f.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        eu2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fj6.a0 ? 5 : 3) | 16);
        ane.X(textView, yle.F6, uleVar);
        addView(textView, euh.t(-1, -2, (fj6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        od6 od6Var = new od6(context, uleVar);
        this.b = od6Var;
        ane.X(od6Var, yle.A6, uleVar);
        od6Var.setTextSize(1, 14.0f);
        ane.G(od6Var, yle.D6, uleVar);
        ane.C(od6Var, yle.E6, uleVar);
        final byte b2 = 0;
        od6Var.setMovementMethod(new jm((byte) 0));
        od6Var.setGravity(fj6.a0 ? 5 : 3);
        addView(od6Var, euh.t(-2, -2, fj6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, euh.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(qle.f(yle.xi, 8.0f));
            u0i.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            sh4.w(textView2, yle.Bi, uleVar, 1, 14.0f);
            linearLayout.addView(textView2, euh.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: gma
                    public final /* synthetic */ y19 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        y19 y19Var = this.b;
                        switch (b3) {
                            case 0:
                                nm.h3(new yl7(y19Var, y19Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = y19Var.e;
                                ProfileActivity profileActivity = y19Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new i6f(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new v8(3));
                                    break;
                                }
                        }
                    }
                });
            } else {
                this.d = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: gma
                    public final /* synthetic */ y19 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        y19 y19Var = this.b;
                        switch (b3) {
                            case 0:
                                nm.h3(new yl7(y19Var, y19Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = y19Var.e;
                                ProfileActivity profileActivity = y19Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new i6f(8, null));
                                    break;
                                } else {
                                    profileActivity.presentFragment(new v8(3));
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
