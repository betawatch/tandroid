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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xs extends FrameLayout implements nv7 {
    public final int a;
    public final fd6 b;
    public final Runnable c;

    public xs(Context context, int i, yxb yxbVar, Runnable runnable, xf3 xf3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        by2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = bm.M(80.0f);
        int i2 = cyb.E7;
        ShapeDrawable H = cyb.H(M, cyb.u0(i2, yxbVar));
        azb M2 = ezb.M(i2);
        imageView.setBackground(H);
        ezb.j(imageView, H, M2, null, yxbVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, h3f.t(80, 80, 49, 0, xf3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        ezb.X(textView, cyb.d5, yxbVar);
        textView.setTypeface(bm.o());
        textView.setGravity(1);
        textView.setText(hi6.M0(2131754152, null));
        linearLayout.addView(textView, h3f.t(-1, -2, 1, 32, 0, 32, 9));
        fd6 fd6Var = new fd6(context, null);
        this.b = fd6Var;
        fd6Var.setTextSize(1, 14.0f);
        ezb.X(fd6Var, cyb.t6, yxbVar);
        fd6Var.setGravity(1);
        b();
        linearLayout.addView(fd6Var, h3f.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, hi6.N0("ArchiveHintSection1"), hi6.N0("ArchiveHintSection1Info"), yxbVar), h3f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, hi6.N0("ArchiveHintSection2"), hi6.N0("ArchiveHintSection2Info"), yxbVar), h3f.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, hi6.N0("ArchiveHintSection3"), hi6.N0("ArchiveHintSection3Info"), yxbVar), h3f.t(-1, -2, 7, 32, 0, 32, 16));
        if (xf3Var != null) {
            o61 i3 = j4c.i(24, yxbVar, context, true);
            i3.i(hi6.N0("GotIt"), false, true);
            i3.setOnClickListener(new k1(xf3Var, (byte) 10));
            linearLayout.addView(i3, h3f.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, yxb yxbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = cyb.d5;
        ezb.s(imageView, i2, yxbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, h3f.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        ezb.X(textView, i2, yxbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(0, bm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, h3f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        ezb.X(textView2, cyb.t6, yxbVar);
        textView2.setTextSize(0, bm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, h3f.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, h3f.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = by2.r(this.a).Y;
        String N0 = hi6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = cyb.Rc;
        SpannableStringBuilder Q2 = bm.Q2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        ip2 ip2Var = new ip2(0, mutate);
        ip2Var.a(i);
        ip2Var.c(bm.M(18.0f));
        ip2Var.F = bm.M(11.0f);
        ip2Var.r = -bm.M(5.0f);
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
        this.b.setText(bm.J2(Q2, spannableString, ">"));
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.a).b(this, rv7.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.a).n(this, rv7.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
