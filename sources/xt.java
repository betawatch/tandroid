// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xt extends FrameLayout implements m28 {
    public final int a;
    public final nj6 b;
    public final Runnable c;

    public xt(Context context, int i, bqd bqdVar, Runnable runnable, ag3 ag3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        a03.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = an.M(80.0f);
        int i2 = fqd.E7;
        ShapeDrawable I = fqd.I(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        imageView.setBackground(I);
        hrd.j(imageView, I, M2, null, bqdVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, hyg.t(80, 80, 49, 0, ag3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        hrd.X(textView, fqd.d5, bqdVar);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        textView.setText(oo6.M0(2131754120, null));
        linearLayout.addView(textView, hyg.t(-1, -2, 1, 32, 0, 32, 9));
        nj6 nj6Var = new nj6(context, null);
        this.b = nj6Var;
        nj6Var.setTextSize(1, 14.0f);
        hrd.X(nj6Var, fqd.t6, bqdVar);
        nj6Var.setGravity(1);
        b();
        linearLayout.addView(nj6Var, hyg.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, oo6.N0("ArchiveHintSection1"), oo6.N0("ArchiveHintSection1Info"), bqdVar), hyg.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, oo6.N0("ArchiveHintSection2"), oo6.N0("ArchiveHintSection2Info"), bqdVar), hyg.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, oo6.N0("ArchiveHintSection3"), oo6.N0("ArchiveHintSection3Info"), bqdVar), hyg.t(-1, -2, 7, 32, 0, 32, 16));
        if (ag3Var != null) {
            y71 g = uwb.g(24, bqdVar, context, true);
            g.i(oo6.N0("GotIt"), false, true);
            g.setOnClickListener(new j1(ag3Var, (byte) 11));
            linearLayout.addView(g, hyg.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, bqd bqdVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = fqd.d5;
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, hyg.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        hrd.X(textView, i2, bqdVar);
        textView.setTypeface(an.o());
        textView.setTextSize(0, an.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, hyg.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        hrd.X(textView2, fqd.t6, bqdVar);
        textView2.setTextSize(0, an.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, hyg.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, hyg.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = a03.r(this.a).b0;
        String N0 = oo6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = fqd.Rc;
        SpannableStringBuilder S2 = an.S2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        gr2 gr2Var = new gr2(0, mutate);
        gr2Var.a(i);
        gr2Var.c(an.M(18.0f));
        gr2Var.I = an.M(11.0f);
        gr2Var.r = -an.M(5.0f);
        spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
        this.b.setText(an.L2(S2, spannableString, ">"));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.a).b(this, q28.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.a).n(this, q28.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
