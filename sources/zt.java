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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zt extends FrameLayout implements f38 {
    public final int a;
    public final vj6 b;
    public final Runnable c;

    public zt(Context context, int i, h8c h8cVar, Runnable runnable, kg3 kg3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        j03.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = cn.M(80.0f);
        int i2 = l8c.E7;
        ShapeDrawable I = l8c.I(M, l8c.u0(i2, h8cVar));
        j9c M2 = n9c.M(i2);
        imageView.setBackground(I);
        n9c.j(imageView, I, M2, null, h8cVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, mgf.t(80, 80, 49, 0, kg3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        n9c.X(textView, l8c.d5, h8cVar);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        textView.setText(xo6.M0(2131754120, null));
        linearLayout.addView(textView, mgf.t(-1, -2, 1, 32, 0, 32, 9));
        vj6 vj6Var = new vj6(context, null);
        this.b = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        n9c.X(vj6Var, l8c.t6, h8cVar);
        vj6Var.setGravity(1);
        b();
        linearLayout.addView(vj6Var, mgf.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, xo6.N0("ArchiveHintSection1"), xo6.N0("ArchiveHintSection1Info"), h8cVar), mgf.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, xo6.N0("ArchiveHintSection2"), xo6.N0("ArchiveHintSection2Info"), h8cVar), mgf.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, xo6.N0("ArchiveHintSection3"), xo6.N0("ArchiveHintSection3Info"), h8cVar), mgf.t(-1, -2, 7, 32, 0, 32, 16));
        if (kg3Var != null) {
            f81 g = xyb.g(24, h8cVar, context, true);
            g.i(xo6.N0("GotIt"), false, true);
            g.setOnClickListener(new j1(kg3Var, (byte) 11));
            linearLayout.addView(g, mgf.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, h8c h8cVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = l8c.d5;
        n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, mgf.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        n9c.X(textView, i2, h8cVar);
        textView.setTypeface(cn.o());
        textView.setTextSize(0, cn.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, mgf.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        n9c.X(textView2, l8c.t6, h8cVar);
        textView2.setTextSize(0, cn.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, mgf.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, mgf.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = j03.r(this.a).b0;
        String N0 = xo6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = l8c.Rc;
        SpannableStringBuilder R2 = cn.R2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        pr2 pr2Var = new pr2(0, mutate);
        pr2Var.a(i);
        pr2Var.c(cn.M(18.0f));
        pr2Var.I = cn.M(11.0f);
        pr2Var.r = -cn.M(5.0f);
        spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
        this.b.setText(cn.K2(R2, spannableString, ">"));
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.m0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.m0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.m0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
