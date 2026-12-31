// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y86 extends FrameLayout {
    public final ysa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public y86(Context context, wue wueVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        ysa ysaVar = new ysa(context);
        this.a = ysaVar;
        ysaVar.setPadding(pm.M(18.0f), pm.M(13.0f), pm.M(50.0f), pm.M(13.0f));
        final byte b = 1;
        ysaVar.setTextSize(1, 16.0f);
        ysaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        ysaVar.setSingleLine(true);
        bwe.X(ysaVar, ave.A6, wueVar);
        final byte b2 = 0;
        ysaVar.r = false;
        frameLayout.addView(ysaVar, g2i.e(-2, -2, 17));
        int M = pm.M(8.0f);
        int i = ave.Y6;
        int u0 = ave.u0(i, wueVar);
        int i2 = ave.c6;
        int p = en2.p(ave.u0(i2, wueVar), 76);
        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
        xve M2 = bwe.M(i);
        xve g = bwe.g(i2, 76);
        frameLayout.setBackground(h0);
        bwe.j(frameLayout, h0, M2, g, wueVar);
        addView(frameLayout, g2i.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: x86
            public final /* synthetic */ y86 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                y86 y86Var = this.b;
                switch (b3) {
                    case 0:
                        pm.g(y86Var.d);
                        break;
                    default:
                        pm.g(y86Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        bwe.s(imageView, ave.d5, wueVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        int M3 = pm.M(20.0f);
        int p2 = en2.p(ave.u0(i2, wueVar), 76);
        imageView.setBackground(ave.h0(M3, M3, M3, M3, 0, p2, p2));
        addView(imageView, g2i.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: x86
            public final /* synthetic */ y86 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                y86 y86Var = this.b;
                switch (b3) {
                    case 0:
                        pm.g(y86Var.d);
                        break;
                    default:
                        pm.g(y86Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = pm.M(18.0f);
        int M2 = pm.M(14.0f);
        int M3 = pm.M(14.0f);
        int M4 = pm.M(18.0f);
        ysa ysaVar = this.a;
        ysaVar.setPadding(M, M2, M3, M4);
        qte qteVar = new qte();
        qteVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new rte(qteVar, 0), 0, spannableStringBuilder.length(), 33);
        ysaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new sm3(runnable, (byte) 6));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = c50.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
