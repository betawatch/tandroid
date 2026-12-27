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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xt extends FrameLayout implements a38 {
    public final int a;
    public final pj6 b;
    public final Runnable c;

    public xt(Context context, int i, krd krdVar, Runnable runnable, bg3 bg3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        b03.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = an.M(80.0f);
        int i2 = ord.E7;
        ShapeDrawable I = ord.I(M, ord.u0(i2, krdVar));
        msd M2 = qsd.M(i2);
        imageView.setBackground(I);
        qsd.j(imageView, I, M2, null, krdVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, tzg.t(80, 80, 49, 0, bg3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        qsd.X(textView, ord.d5, krdVar);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        textView.setText(qo6.M0(2131754120, null));
        linearLayout.addView(textView, tzg.t(-1, -2, 1, 32, 0, 32, 9));
        pj6 pj6Var = new pj6(context, null);
        this.b = pj6Var;
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, ord.t6, krdVar);
        pj6Var.setGravity(1);
        b();
        linearLayout.addView(pj6Var, tzg.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, qo6.N0("ArchiveHintSection1"), qo6.N0("ArchiveHintSection1Info"), krdVar), tzg.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, qo6.N0("ArchiveHintSection2"), qo6.N0("ArchiveHintSection2Info"), krdVar), tzg.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, qo6.N0("ArchiveHintSection3"), qo6.N0("ArchiveHintSection3Info"), krdVar), tzg.t(-1, -2, 7, 32, 0, 32, 16));
        if (bg3Var != null) {
            z71 g = ayb.g(24, krdVar, context, true);
            g.i(qo6.N0("GotIt"), false, true);
            g.setOnClickListener(new j1(bg3Var, (byte) 11));
            linearLayout.addView(g, tzg.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, krd krdVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = ord.d5;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, tzg.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        qsd.X(textView, i2, krdVar);
        textView.setTypeface(an.o());
        textView.setTextSize(0, an.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, tzg.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        qsd.X(textView2, ord.t6, krdVar);
        textView2.setTextSize(0, an.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, tzg.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, tzg.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = b03.r(this.a).b0;
        String N0 = qo6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = ord.Rc;
        SpannableStringBuilder S2 = an.S2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        hr2 hr2Var = new hr2(0, mutate);
        hr2Var.a(i);
        hr2Var.c(an.M(18.0f));
        hr2Var.I = an.M(11.0f);
        hr2Var.r = -an.M(5.0f);
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        this.b.setText(an.L2(S2, spannableString, ">"));
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.f(this.a).b(this, e38.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.a).n(this, e38.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
