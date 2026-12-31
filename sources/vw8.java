// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vw8 extends wfa {
    public final /* synthetic */ ww8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw8(ww8 ww8Var, Context context, wue wueVar) {
        super(context);
        this.h = ww8Var;
        this.f = zhf.w0;
        final byte b = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.a = textView;
        os2.t(textView, 1, 15.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        bwe.X(textView, ave.F6, wueVar);
        addView(textView, g2i.t(-1, -2, (rf6.a0 ? 5 : 3) | 48, 21, 15, 21, 0));
        aa6 aa6Var = new aa6(context, wueVar);
        this.b = aa6Var;
        bwe.X(aa6Var, ave.A6, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        bwe.G(aa6Var, ave.D6, wueVar);
        bwe.C(aa6Var, ave.E6, wueVar);
        final byte b2 = 0;
        aa6Var.setMovementMethod(new lm((byte) 0));
        aa6Var.setGravity(rf6.a0 ? 5 : 3);
        addView(aa6Var, g2i.t(-2, -2, rf6.a0 ? 5 : 3, 21, 14, 21, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        addView(linearLayout, g2i.k(21.0f, 16.0f, 21.0f, 15.0f, -1, 44));
        int i = 0;
        while (i < 2) {
            TextView textView2 = new TextView(context);
            textView2.setBackground(sue.f(ave.xi, 8.0f));
            u8i.b(textView2, 0.02f, 1.5f);
            textView2.setLines(1);
            textView2.setSingleLine(true);
            textView2.setGravity(1);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setGravity(17);
            of4.x(textView2, ave.Bi, wueVar, 1, 14.0f);
            linearLayout.addView(textView2, g2i.m(0.5f, 0, 44, i == 0 ? 0 : 4, i == 0 ? 4 : 0, 0));
            if (i == 0) {
                this.c = textView2;
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: vfa
                    public final /* synthetic */ vw8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        vw8 vw8Var = this.b;
                        switch (b3) {
                            case 0:
                                pm.h3(new uh7(vw8Var, vw8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = vw8Var.e;
                                ProfileActivity profileActivity = vw8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new nef(8, null));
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
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: vfa
                    public final /* synthetic */ vw8 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        vw8 vw8Var = this.b;
                        switch (b3) {
                            case 0:
                                pm.h3(new uh7(vw8Var, vw8Var.e, (byte) 12));
                                break;
                            default:
                                int i2 = vw8Var.e;
                                ProfileActivity profileActivity = vw8Var.h.e;
                                if (i2 != 0) {
                                    profileActivity.presentFragment(new nef(8, null));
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
