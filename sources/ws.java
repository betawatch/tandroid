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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ws extends FrameLayout implements zu7 {
    public final int a;
    public final ic6 b;
    public final Runnable c;

    public ws(Context context, int i, iwb iwbVar, Runnable runnable, ed3 ed3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        sx2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = bm.M(80.0f);
        int i2 = nwb.K7;
        ShapeDrawable K = nwb.K(M, nwb.w0(i2, iwbVar));
        hxb M2 = lxb.M(i2);
        imageView.setBackground(K);
        lxb.j(imageView, K, M2, null, iwbVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, k1f.t(80, 80, 49, 0, ed3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        lxb.X(textView, nwb.j5, iwbVar);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setText(kh6.M0(2131754152, null));
        linearLayout.addView(textView, k1f.t(-1, -2, 1, 32, 0, 32, 9));
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        ic6Var.setGravity(1);
        b();
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, kh6.N0("ArchiveHintSection1"), kh6.N0("ArchiveHintSection1Info"), iwbVar), k1f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, kh6.N0("ArchiveHintSection2"), kh6.N0("ArchiveHintSection2Info"), iwbVar), k1f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, kh6.N0("ArchiveHintSection3"), kh6.N0("ArchiveHintSection3Info"), iwbVar), k1f.t(-1, -2, 7, 32, 0, 32, 16));
        if (ed3Var != null) {
            l61 i3 = kwb.i(24, iwbVar, context, true);
            i3.i(kh6.N0("GotIt"), false, true);
            i3.setOnClickListener(new k1(ed3Var, (byte) 10));
            linearLayout.addView(i3, k1f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, iwb iwbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = nwb.j5;
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, k1f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        lxb.X(textView, i2, iwbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(0, bm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, k1f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        lxb.X(textView2, nwb.z6, iwbVar);
        textView2.setTextSize(0, bm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, k1f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, k1f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = sx2.r(this.a).Y;
        String N0 = kh6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = nwb.Xc;
        SpannableStringBuilder Q2 = bm.Q2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        wo2 wo2Var = new wo2(0, mutate);
        wo2Var.a(i);
        wo2Var.c(bm.M(18.0f));
        wo2Var.F = bm.M(11.0f);
        wo2Var.r = -bm.M(5.0f);
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        this.b.setText(bm.J2(Q2, spannableString, ">"));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.a).n(this, dv7.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
