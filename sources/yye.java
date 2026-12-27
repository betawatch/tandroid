// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class yye extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public y71 e;
    public Runnable f;
    public boolean h;

    public yye() {
        super(null);
        this.a = new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        hrd.h(fqd.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, an.M(96.0f), 0, 0);
        frameLayout.addView(this.b, hyg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i = fqd.A6;
        hrd.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.c;
        int i2 = fqd.c6;
        hrd.R(imageView3, fqd.d0(fqd.u0(i2, this.resourceProvider), 3, -1), null, hrd.M(i2), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: xye
            public final /* synthetic */ yye b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yye yyeVar = this.b;
                switch (b3) {
                    case 0:
                        yyeVar.finishFragment();
                        break;
                    default:
                        yyeVar.h0();
                        break;
                }
            }
        });
        frameLayout.addView(this.c, hyg.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setAspectFit(true);
        vg0Var.getImageReceiver().d = an.u0();
        c57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "📝", "100_100");
        vg0Var.getImageReceiver().M(1);
        linearLayout.addView(vg0Var, hyg.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        hrd.X(textView, i, this.resourceProvider);
        textView.setText(oo6.M0(this.h ? 2131742589 : 2131742512, null));
        TextView l = dd9.l(linearLayout, textView, hyg.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        hrd.X(l, fqd.t6, this.resourceProvider);
        l.setText(oo6.M0(this.h ? 2131742588 : 2131742511, null));
        linearLayout.addView(l, hyg.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, hyg.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), hyg.l(1.0f, -1, 0));
        y71 y71Var = new y71(this.resourceProvider, context, true);
        this.e = y71Var;
        y71Var.f();
        this.e.setText(oo6.M0(2131742597, null));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: xye
            public final /* synthetic */ yye b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yye yyeVar = this.b;
                switch (b3) {
                    case 0:
                        yyeVar.finishFragment();
                        break;
                    default:
                        yyeVar.h0();
                        break;
                }
            }
        });
        linearLayout.addView(this.e, hyg.t(-1, 48, 1, 0, 24, 0, 0));
        i0();
        return this.fragmentView;
    }

    public final void h0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() == 12 || arrayList.size() == 24) {
            i0f i0fVar = new i0f(arrayList, new xpe(this, (byte) 17));
            i0fVar.setCurrentAccount(this.currentAccount);
            presentFragment(i0fVar);
        }
    }

    public final void i0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(rye.r0(0, size, this.resourceProvider, context, arrayList), hyg.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), hyg.o(10, 0));
            this.d.addView(rye.r0(size, arrayList.size(), this.resourceProvider, context, arrayList), hyg.p(0, -2, 1.0f, 48));
            y71 y71Var = this.e;
            if (y71Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                y71Var.setEnabled(z);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, an.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = an.M(4.0f) + i;
            layoutParams.topMargin = an.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
