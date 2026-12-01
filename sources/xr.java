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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xr extends FrameLayout implements jr7 {
    public final int a;
    public final t96 b;
    public final Runnable c;

    public xr(Context context, int i, ysb ysbVar, Runnable runnable, ie3 ie3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        pw2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, uxe.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = gl.M(80.0f);
        int i2 = ctb.K7;
        ShapeDrawable K = ctb.K(M, ctb.v0(i2, ysbVar));
        wtb M2 = aub.M(i2);
        imageView.setBackground(K);
        aub.j(imageView, K, M2, null, ysbVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, uxe.t(80, 80, 49, 0, ie3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        aub.X(textView, ctb.j5, ysbVar);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setText(ve6.M0(2131754152, null));
        linearLayout.addView(textView, uxe.t(-1, -2, 1, 32, 0, 32, 9));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setTextSize(1, 14.0f);
        aub.X(t96Var, ctb.z6, ysbVar);
        t96Var.setGravity(1);
        b();
        linearLayout.addView(t96Var, uxe.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, ve6.N0("ArchiveHintSection1"), ve6.N0("ArchiveHintSection1Info"), ysbVar), uxe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, ve6.N0("ArchiveHintSection2"), ve6.N0("ArchiveHintSection2Info"), ysbVar), uxe.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, ve6.N0("ArchiveHintSection3"), ve6.N0("ArchiveHintSection3Info"), ysbVar), uxe.t(-1, -2, 7, 32, 0, 32, 16));
        if (ie3Var != null) {
            o51 i3 = nsb.i(24, ysbVar, context, true);
            i3.i(ve6.N0("GotIt"), false, true);
            i3.setOnClickListener(new k1(ie3Var, (byte) 9));
            linearLayout.addView(i3, uxe.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, ysb ysbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = ctb.j5;
        aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, uxe.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        aub.X(textView, i2, ysbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(0, gl.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, uxe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        aub.X(textView2, ctb.z6, ysbVar);
        textView2.setTextSize(0, gl.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, uxe.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, uxe.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = pw2.r(this.a).Y;
        String N0 = ve6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = ctb.Xc;
        SpannableStringBuilder O2 = gl.O2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        zn2 zn2Var = new zn2(0, mutate);
        zn2Var.a(i);
        zn2Var.c(gl.M(18.0f));
        zn2Var.F = gl.M(11.0f);
        zn2Var.r = -gl.M(5.0f);
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        this.b.setText(gl.H2(O2, spannableString, ">"));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.k0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.a).b(this, nr7.k0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.a).n(this, nr7.k0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
