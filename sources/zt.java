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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zt extends FrameLayout implements r28 {
    public final int a;
    public final tj6 b;
    public final Runnable c;

    public zt(Context context, int i, z6c z6cVar, Runnable runnable, hg3 hg3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        h03.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = cn.M(80.0f);
        int i2 = d7c.E7;
        ShapeDrawable I = d7c.I(M, d7c.u0(i2, z6cVar));
        b8c M2 = f8c.M(i2);
        imageView.setBackground(I);
        f8c.j(imageView, I, M2, null, z6cVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, eff.t(80, 80, 49, 0, hg3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        textView.setText(uo6.M0(2131754120, null));
        linearLayout.addView(textView, eff.t(-1, -2, 1, 32, 0, 32, 9));
        tj6 tj6Var = new tj6(context, null);
        this.b = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        f8c.X(tj6Var, d7c.t6, z6cVar);
        tj6Var.setGravity(1);
        b();
        linearLayout.addView(tj6Var, eff.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, uo6.N0("ArchiveHintSection1"), uo6.N0("ArchiveHintSection1Info"), z6cVar), eff.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, uo6.N0("ArchiveHintSection2"), uo6.N0("ArchiveHintSection2Info"), z6cVar), eff.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, uo6.N0("ArchiveHintSection3"), uo6.N0("ArchiveHintSection3Info"), z6cVar), eff.t(-1, -2, 7, 32, 0, 32, 16));
        if (hg3Var != null) {
            d81 g = bxb.g(24, z6cVar, context, true);
            g.i(uo6.N0("GotIt"), false, true);
            g.setOnClickListener(new j1(hg3Var, (byte) 11));
            linearLayout.addView(g, eff.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, z6c z6cVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = d7c.d5;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, eff.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        f8c.X(textView, i2, z6cVar);
        textView.setTypeface(cn.o());
        textView.setTextSize(0, cn.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, eff.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        f8c.X(textView2, d7c.t6, z6cVar);
        textView2.setTextSize(0, cn.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, eff.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, eff.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = h03.r(this.a).b0;
        String N0 = uo6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = d7c.Rc;
        SpannableStringBuilder R2 = cn.R2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        nr2 nr2Var = new nr2(0, mutate);
        nr2Var.a(i);
        nr2Var.c(cn.M(18.0f));
        nr2Var.I = cn.M(11.0f);
        nr2Var.r = -cn.M(5.0f);
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
        this.b.setText(cn.K2(R2, spannableString, ">"));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.a).b(this, v28.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.a).n(this, v28.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
