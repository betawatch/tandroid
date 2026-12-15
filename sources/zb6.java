// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zb6 extends FrameLayout {
    public final hza a;
    public final FrameLayout b;
    public String c;
    public String d;
    public final ImageView e;

    public zb6(Context context, rxb rxbVar) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        hza hzaVar = new hza(context);
        this.a = hzaVar;
        hzaVar.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(50.0f), bm.M(13.0f));
        final byte b = 1;
        hzaVar.setTextSize(1, 16.0f);
        hzaVar.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        hzaVar.setSingleLine(true);
        xyb.X(hzaVar, vxb.A6, rxbVar);
        final byte b2 = 0;
        hzaVar.r = false;
        frameLayout.addView(hzaVar, x2f.e(-2, -2, 17));
        int M = bm.M(8.0f);
        int i = vxb.Y6;
        int u0 = vxb.u0(i, rxbVar);
        int i2 = vxb.c6;
        int o = hp2.o(vxb.u0(i2, rxbVar), 76);
        tv9 g0 = vxb.g0(M, M, M, M, u0, o, o);
        tyb M2 = xyb.M(i);
        tyb g = xyb.g(i2, 76);
        frameLayout.setBackground(g0);
        xyb.j(frameLayout, g0, M2, g, rxbVar);
        addView(frameLayout, x2f.d(-1, -2.0f, 0, 14.0f, 0.0f, 14.0f, 0.0f));
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: yb6
            public final /* synthetic */ zb6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                zb6 zb6Var = this.b;
                switch (b3) {
                    case 0:
                        bm.g(zb6Var.d);
                        break;
                    default:
                        bm.g(zb6Var.d);
                        break;
                }
            }
        });
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setImageResource(R.drawable.menu_copy_s);
        xyb.s(imageView, vxb.d5, rxbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        int M3 = bm.M(20.0f);
        int o2 = hp2.o(vxb.u0(i2, rxbVar), 76);
        imageView.setBackground(vxb.g0(M3, M3, M3, M3, 0, o2, o2));
        addView(imageView, x2f.d(40, 40.0f, 21, 15.0f, 0.0f, 17.0f, 0.0f));
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yb6
            public final /* synthetic */ zb6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                zb6 zb6Var = this.b;
                switch (b3) {
                    case 0:
                        bm.g(zb6Var.d);
                        break;
                    default:
                        bm.g(zb6Var.d);
                        break;
                }
            }
        });
    }

    public final void a(Runnable runnable) {
        this.e.setVisibility(4);
        int M = bm.M(18.0f);
        int M2 = bm.M(14.0f);
        int M3 = bm.M(14.0f);
        int M4 = bm.M(18.0f);
        hza hzaVar = this.a;
        hzaVar.setPadding(M, M2, M3, M4);
        owb owbVar = new owb();
        owbVar.a |= 256;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("t.me/giftcode/" + this.c);
        if (this.c == null) {
            spannableStringBuilder.append((CharSequence) "1234567891011123654897566536223");
        }
        spannableStringBuilder.setSpan(new pwb(owbVar, 0), 0, spannableStringBuilder.length(), 33);
        hzaVar.setText(spannableStringBuilder);
        this.b.setOnClickListener(new xn3(runnable, (byte) 5));
    }

    public void setSlug(String str) {
        this.c = str;
        this.d = o40.j("https://t.me/giftcode/", str);
        this.a.setText("t.me/giftcode/" + str);
    }
}
