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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class vzc extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public a61 e;
    public Runnable f;
    public boolean h;

    public vzc() {
        super(null);
        this.a = new ArrayList();
    }

    public final void Z() {
        ArrayList arrayList = this.a;
        if (arrayList.size() == 12 || arrayList.size() == 24) {
            f1d f1dVar = new f1d(arrayList, new iqc(this, (byte) 19));
            f1dVar.setCurrentAccount(this.currentAccount);
            presentFragment(f1dVar);
        }
    }

    public final void a0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(nzc.j0(0, size, this.resourceProvider, context, arrayList), tye.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), tye.o(10, 0));
            this.d.addView(nzc.j0(size, arrayList.size(), this.resourceProvider, context, arrayList), tye.p(0, -2, 1.0f, 48));
            a61 a61Var = this.e;
            if (a61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                a61Var.setEnabled(z);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        vub.h(xtb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, ol.M(96.0f), 0, 0);
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(36.0f), 0, ol.M(36.0f), ol.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i = xtb.G6;
        vub.s(imageView2, i, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(R.drawable.ic_ab_close);
        ImageView imageView3 = this.c;
        int i2 = xtb.i6;
        vub.R(imageView3, xtb.f0(xtb.v0(i2, this.resourceProvider), 3, -1), null, vub.M(i2), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: uzc
            public final /* synthetic */ vzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                vzc vzcVar = this.b;
                switch (b3) {
                    case 0:
                        vzcVar.finishFragment();
                        break;
                    default:
                        vzcVar.Z();
                        break;
                }
            }
        });
        frameLayout.addView(this.c, tye.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        af0 af0Var = new af0(context);
        af0Var.setAspectFit(true);
        af0Var.getImageReceiver().d = ol.u0();
        hw6.d0(ol.u0()).f2(af0Var, "RestrictedEmoji", "📝", "100_100");
        af0Var.getImageReceiver().N(1);
        linearLayout.addView(af0Var, tye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(1);
        vub.X(textView, i, this.resourceProvider);
        textView.setText(pf6.M0(this.h ? 2131742783 : 2131742706, null));
        TextView m = op8.m(linearLayout, textView, tye.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        vub.X(m, xtb.z6, this.resourceProvider);
        m.setText(pf6.M0(this.h ? 2131742782 : 2131742705, null));
        linearLayout.addView(m, tye.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, tye.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), tye.l(1.0f, -1, 0));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.e = a61Var;
        a61Var.f();
        this.e.setText(pf6.M0(2131742791, null));
        this.e.setOnClickListener(new View.OnClickListener(this) { // from class: uzc
            public final /* synthetic */ vzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                vzc vzcVar = this.b;
                switch (b3) {
                    case 0:
                        vzcVar.finishFragment();
                        break;
                    default:
                        vzcVar.Z();
                        break;
                }
            }
        });
        linearLayout.addView(this.e, tye.t(-1, 48, 1, 0, 24, 0, 0));
        a0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, ol.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = ol.M(4.0f) + i;
            layoutParams.topMargin = ol.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
