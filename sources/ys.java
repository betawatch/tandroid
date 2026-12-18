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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ys extends FrameLayout implements r18 {
    public final int a;
    public final mi6 b;
    public final Runnable c;

    public ys(Context context, int i, f6c f6cVar, Runnable runnable, pi3 pi3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        gz2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = cm.M(80.0f);
        int i2 = j6c.E7;
        ShapeDrawable H = j6c.H(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        imageView.setBackground(H);
        m7c.j(imageView, H, M2, null, f6cVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, zdf.t(80, 80, 49, 0, pi3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        m7c.X(textView, j6c.d5, f6cVar);
        textView.setTypeface(cm.o());
        textView.setGravity(1);
        textView.setText(on6.M0(2131754152, null));
        linearLayout.addView(textView, zdf.t(-1, -2, 1, 32, 0, 32, 9));
        mi6 mi6Var = new mi6(context, null);
        this.b = mi6Var;
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, j6c.t6, f6cVar);
        mi6Var.setGravity(1);
        b();
        linearLayout.addView(mi6Var, zdf.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, on6.N0("ArchiveHintSection1"), on6.N0("ArchiveHintSection1Info"), f6cVar), zdf.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, on6.N0("ArchiveHintSection2"), on6.N0("ArchiveHintSection2Info"), f6cVar), zdf.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, on6.N0("ArchiveHintSection3"), on6.N0("ArchiveHintSection3Info"), f6cVar), zdf.t(-1, -2, 7, 32, 0, 32, 16));
        if (pi3Var != null) {
            f71 f = cyb.f(24, f6cVar, context, true);
            f.i(on6.N0("GotIt"), false, true);
            f.setOnClickListener(new j1(pi3Var, (byte) 10));
            linearLayout.addView(f, zdf.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, f6c f6cVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = j6c.d5;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, zdf.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        m7c.X(textView, i2, f6cVar);
        textView.setTypeface(cm.o());
        textView.setTextSize(0, cm.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, zdf.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        m7c.X(textView2, j6c.t6, f6cVar);
        textView2.setTextSize(0, cm.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, zdf.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, zdf.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = gz2.r(this.a).b0;
        String N0 = on6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = j6c.Rc;
        SpannableStringBuilder Q2 = cm.Q2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        mq2 mq2Var = new mq2(0, mutate);
        mq2Var.a(i);
        mq2Var.c(cm.M(18.0f));
        mq2Var.I = cm.M(11.0f);
        mq2Var.r = -cm.M(5.0f);
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
        this.b.setText(cm.J2(Q2, spannableString, ">"));
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
