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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yr extends FrameLayout implements ap7 {
    public final int a;
    public final s76 b;
    public final Runnable c;

    public yr(Context context, int i, kqb kqbVar, Runnable runnable, ih3 ih3Var) {
        super(context);
        this.a = i;
        this.c = runnable;
        uv2.r(i).B();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, que.e(-1, -2, 17));
        ImageView imageView = new ImageView(context);
        int M = gl.M(80.0f);
        int i2 = pqb.K7;
        ShapeDrawable K = pqb.K(M, pqb.v0(i2, kqbVar));
        jrb M2 = nrb.M(i2);
        imageView.setBackground(K);
        nrb.j(imageView, K, M2, null, kqbVar);
        imageView.setImageResource(R.drawable.large_archive);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        linearLayout.addView(imageView, que.t(80, 80, 49, 0, ih3Var != null ? 14 : 0, 0, 14));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        nrb.X(textView, pqb.j5, kqbVar);
        textView.setTypeface(gl.o());
        textView.setGravity(1);
        textView.setText(sc6.M0(2131754152, null));
        linearLayout.addView(textView, que.t(-1, -2, 1, 32, 0, 32, 9));
        s76 s76Var = new s76(context, null);
        this.b = s76Var;
        s76Var.setTextSize(1, 14.0f);
        nrb.X(s76Var, pqb.z6, kqbVar);
        s76Var.setGravity(1);
        b();
        linearLayout.addView(s76Var, que.t(-1, -2, 1, 32, 0, 32, 25));
        linearLayout.addView(a(R.drawable.msg_archive_archive, sc6.N0("ArchiveHintSection1"), sc6.N0("ArchiveHintSection1Info"), kqbVar), que.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_hide, sc6.N0("ArchiveHintSection2"), sc6.N0("ArchiveHintSection2Info"), kqbVar), que.t(-1, -2, 7, 32, 0, 32, 16));
        linearLayout.addView(a(R.drawable.msg_archive_stories, sc6.N0("ArchiveHintSection3"), sc6.N0("ArchiveHintSection3Info"), kqbVar), que.t(-1, -2, 7, 32, 0, 32, 16));
        if (ih3Var != null) {
            d51 i3 = mqb.i(24, kqbVar, context, true);
            i3.i(sc6.N0("GotIt"), false, true);
            i3.setOnClickListener(new k1(ih3Var, (byte) 9));
            linearLayout.addView(i3, que.k(14.0f, 18.0f, 14.0f, 0.0f, -1, 48));
        }
    }

    public final FrameLayout a(int i, String str, String str2, kqb kqbVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ImageView imageView = new ImageView(getContext());
        int i2 = pqb.j5;
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(i);
        frameLayout.addView(imageView, que.d(24, 24.0f, 51, 0.0f, 8.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        TextView textView = new TextView(getContext());
        nrb.X(textView, i2, kqbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(0, gl.M(14.0f));
        textView.setText(str);
        linearLayout.addView(textView, que.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        TextView textView2 = new TextView(getContext());
        nrb.X(textView2, pqb.z6, kqbVar);
        textView2.setTextSize(0, gl.M(14.0f));
        textView2.setText(str2);
        linearLayout.addView(textView2, que.k(0.0f, 2.6f, 0.0f, 0.0f, -1, -2));
        frameLayout.addView(linearLayout, que.d(-1, -2.0f, 55, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void b() {
        TLRPC.GlobalPrivacySettings globalPrivacySettings = uv2.r(this.a).Y;
        String N0 = sc6.N0(globalPrivacySettings != null ? globalPrivacySettings.keep_archived_unmuted : true ? "ArchiveHintSubtitle" : "ArchiveHintSubtitleUnmutedMove");
        int i = pqb.Xc;
        SpannableStringBuilder O2 = gl.O2(N0, i, 0, this.c, null);
        SpannableString spannableString = new SpannableString(">");
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        fn2 fn2Var = new fn2(0, mutate);
        fn2Var.a(i);
        fn2Var.c(gl.M(18.0f));
        fn2Var.F = gl.M(11.0f);
        fn2Var.r = -gl.M(5.0f);
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        this.b.setText(gl.H2(O2, spannableString, ">"));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.k0) {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.a).b(this, ep7.k0);
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.a).n(this, ep7.k0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(400.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
    }
}
