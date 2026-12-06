// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y96 extends FrameLayout {
    public final hxa a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public y96(Context context, nvb nvbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        hxa hxaVar = new hxa(context);
        this.a = hxaVar;
        hxaVar.setPadding(ul.M(18.0f), ul.M(13.0f), ul.M(50.0f), ul.M(13.0f));
        final byte b = 1;
        hxaVar.setTextSize(1, 16.0f);
        hxaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        hxaVar.setSingleLine(true);
        qwb.X(hxaVar, svb.G6, nvbVar);
        final byte b2 = 0;
        hxaVar.r = false;
        frameLayout.addView(hxaVar, n0f.e(-2, -2, 17));
        int M = ul.M(8.0f);
        int i = svb.e7;
        int w0 = svb.w0(i, nvbVar);
        int i2 = svb.i6;
        int o = qo2.o(svb.w0(i2, nvbVar), 76);
        kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
        mwb M2 = qwb.M(i);
        mwb g = qwb.g(i2, 76);
        frameLayout.setBackground(i0);
        qwb.j(frameLayout, i0, M2, g, nvbVar);
        addView(frameLayout, n0f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: x96
            public final /* synthetic */ y96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                y96 y96Var = this.b;
                switch (b3) {
                    case 0:
                        ul.g(y96Var.d);
                        break;
                    default:
                        ul.g(y96Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        qwb.s(imageView, svb.j5, nvbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        int M3 = ul.M(20.0f);
        int o2 = qo2.o(svb.w0(i2, nvbVar), 76);
        imageView.setBackground(svb.i0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, n0f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: x96
            public final /* synthetic */ y96 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                y96 y96Var = this.b;
                switch (b3) {
                    case 0:
                        ul.g(y96Var.d);
                        break;
                    default:
                        ul.g(y96Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = ul.M(18.0f);
        int M2 = ul.M(14.0f);
        int M3 = ul.M(14.0f);
        int M4 = ul.M(18.0f);
        hxa hxaVar = this.a;
        hxaVar.setPadding(M, M2, M3, M4);
        jub jubVar = new jub();
        jubVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new kub(jubVar, 0), 0, spannableStringBuilder.length(), 33);
        hxaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new hn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = f10.i("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
