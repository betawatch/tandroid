// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zqb extends TableLayout implements kvb {
    public final nvb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public zqb(Context context, nvb nvbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, ul.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = nvbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final xqb b(CharSequence charSequence) {
        hxa hxaVar = new hxa(getContext());
        int i = svb.G6;
        nvb nvbVar = this.a;
        qwb.X(hxaVar, i, nvbVar);
        qwb.G(hxaVar, svb.Xc, nvbVar);
        hxaVar.setTextSize(1, 14.0f);
        hxaVar.setText(yx3.m(charSequence, hxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        yt7.i(hxaVar);
        hxaVar.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        xqb xqbVar = new xqb(this, hxaVar, true);
        tableRow.addView(xqbVar, layoutParams);
        addView(tableRow);
        return xqbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        tm tmVar = new tm(getContext());
        qwb.X(tmVar, svb.G6, this.a);
        tmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        k97.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        tmVar.setText(k97.C5(yx3.m(spannableStringBuilder, tmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, tmVar.getPaint().getFontMetricsInt(), false));
        yt7.i(tmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new xqb(this, tmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new yqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new wqb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        c61 c61Var = new c61(getContext());
        int i = svb.G6;
        nvb nvbVar = this.a;
        qwb.X(c61Var, i, nvbVar);
        c61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yx3.m(charSequence, c61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) d61.b(str2, runnable, nvbVar, num));
        }
        c61Var.setText(spannableStringBuilder);
        yt7.i(c61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new yqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new wqb(this, c61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, yqb[] yqbVarArr, c61[] c61VarArr) {
        c61 c61Var = new c61(getContext());
        qwb.X(c61Var, svb.G6, this.a);
        c61Var.setTextSize(1, 14.0f);
        c61Var.setText(yx3.m(charSequence, c61Var.getPaint().getFontMetricsInt(), false, null, 0));
        yt7.i(c61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        yqb yqbVar = new yqb(this, str);
        if (yqbVarArr != null) {
            yqbVarArr[0] = yqbVar;
        }
        tableRow.addView(yqbVar, layoutParams);
        tableRow.addView(new wqb(this, c61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (c61VarArr != null) {
            c61VarArr[0] = c61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date(j)), fg6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, qxc qxcVar) {
        Context context = getContext();
        nvb nvbVar = this.a;
        c61 c61Var = new c61(context, nvbVar);
        c61Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        c61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = svb.Xc;
        qwb.X(c61Var, i, nvbVar);
        qwb.G(c61Var, i, nvbVar);
        c61Var.setTextSize(1, 14.0f);
        c61Var.setSingleLine(true);
        c61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new jl(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        c61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            c61Var.P = new d61(str2, qxcVar, nvbVar);
        }
        return m(c61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, yza yzaVar, String str2, oxc oxcVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final db6 db6Var = new db6(getContext(), null);
        db6Var.setTypeface(ul.p1("fonts/rmono.ttf"));
        float f = i;
        db6Var.setTextSize(1, f);
        int i2 = svb.j5;
        nvb nvbVar = this.a;
        qwb.X(db6Var, i2, nvbVar);
        db6Var.setMaxLines(4);
        db6Var.setSingleLine(false);
        db6Var.setText(charSequence);
        db6Var.setDisablePaddingsOffsetY(true);
        db6Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(10.66f), ul.M(9.33f));
        frameLayout.addView(db6Var, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            d61 d61Var = new d61(str2, oxcVar, nvbVar);
            final c61 c61Var = new c61(getContext(), nvbVar);
            c61Var.setTextSize(1, f);
            c61Var.setPadding(0, ul.M(9.33f), 0, ul.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(d61Var, 0, spannableString.length(), 33);
            c61Var.setText(spannableString);
            float f2 = (yzaVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) db6Var.getLayoutParams()).rightMargin = ul.M(f2) + d61Var.a();
            frameLayout.addView(c61Var, n0f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: uqb
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    db6 db6Var2 = db6.this;
                    if (db6Var2.getLayout() == null || db6Var2.getLayout().getLineCount() <= 0) {
                        return;
                    }
                    float lineRight = db6Var2.getLayout().getLineRight(0) + db6Var2.getPaddingLeft() + db6Var2.getLeft() + ul.M(6.0f);
                    c61Var.setTranslationX(Math.min(0.0f, lineRight - r0.getLeft()));
                }
            });
        }
        if (yzaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = svb.v6;
            qwb.s(imageView, i3, nvbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new vpb(charSequence, yzaVar, (byte) 2));
            b7f.a(imageView);
            kg0 f0 = svb.f0(svb.r1(0.1f, svb.w0(i3, nvbVar)), 7, -1);
            mwb K = qwb.K(0.1f, i3);
            imageView.setBackground(f0);
            qwb.j(imageView, f0, null, K, nvbVar);
            frameLayout.addView(imageView, n0f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, yza yzaVar) {
        k(str, charSequence, i, yzaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new yqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new wqb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow n(String str, int i, long j, Runnable runnable, String str2, Runnable runnable2) {
        String str3;
        boolean z;
        String str4;
        boolean z2;
        boolean z3;
        Context context = getContext();
        nvb nvbVar = this.a;
        c61 c61Var = new c61(context, nvbVar);
        c61Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        c61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = svb.Di;
        qwb.X(c61Var, i2, nvbVar);
        qwb.G(c61Var, i2, nvbVar);
        c61Var.setTextSize(1, 14.0f);
        c61Var.setSingleLine(true);
        c61Var.setDisablePaddingsOffsetY(true);
        jd0 jd0Var = new jd0(24.0f, i, c61Var);
        ImageReceiver imageReceiver = jd0Var.b;
        if (j == 2666000) {
            str4 = fg6.M0(2131744548, null);
            uo2 a = v6b.a(44, "anonymous");
            int M = ul.M(16.0f);
            int M2 = ul.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (ijc.C(j)) {
            str4 = fg6.M0(2131744524, null);
            uo2 a2 = v6b.a(44, "fragment");
            int M3 = ul.M(16.0f);
            int M4 = ul.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = ijc.r(X1);
                jd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                jd0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(jd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new jl(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            c61Var.P = new d61(str2, runnable2, nvbVar);
        }
        c61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(c61Var, str);
    }

    public final void o(String str, int i, long j, Runnable runnable) {
        n(str, i, j, runnable, null, null);
    }

    @Override // android.widget.TableLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.e;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint2 = this.d;
        paint2.setStyle(style2);
        int i5 = svb.fi;
        nvb nvbVar = this.a;
        paint.setColor(svb.w0(i5, nvbVar));
        paint2.setColor(svb.w0(svb.ei, nvbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof yqb) {
                        yqb yqbVar = (yqb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (yqbVar.b != z3 || yqbVar.c != z2) {
                            yqbVar.b = z3;
                            yqbVar.c = z2;
                            yqbVar.invalidate();
                        }
                    } else if (childAt instanceof wqb) {
                        wqb wqbVar = (wqb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (wqbVar.b != z4 || wqbVar.c != z5) {
                            wqbVar.b = z4;
                            wqbVar.c = z5;
                            wqbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (wqbVar.d != z6 || wqbVar.e != z2) {
                            wqbVar.d = z6;
                            wqbVar.e = z2;
                            wqbVar.invalidate();
                        }
                    } else if (childAt instanceof xqb) {
                        xqb xqbVar = (xqb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (xqbVar.c != z7 || xqbVar.d != z2) {
                            xqbVar.c = z7;
                            xqbVar.d = z2;
                            xqbVar.invalidate();
                        }
                    }
                    i7++;
                }
            }
            i6++;
        }
    }

    public final TableRow p(String str, final int i, final long j, Runnable runnable) {
        String str2;
        boolean z;
        Context context = getContext();
        nvb nvbVar = this.a;
        final bb6 bb6Var = new bb6(context, nvbVar);
        bb6Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        int i2 = svb.Di;
        qwb.W(bb6Var, i2, nvbVar);
        bb6Var.setLinkTextColor(svb.w0(i2, nvbVar));
        bb6Var.setTextSize(14);
        jd0 jd0Var = new jd0(24.0f, i, bb6Var);
        ImageReceiver imageReceiver = jd0Var.b;
        if (j == 2666000) {
            str2 = fg6.M0(2131744548, null);
            uo2 a = v6b.a(44, "anonymous");
            int M = ul.M(16.0f);
            int M2 = ul.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (ijc.C(j)) {
                str2 = fg6.M0(2131744524, null);
                uo2 a2 = v6b.a(44, "fragment");
                int M3 = ul.M(16.0f);
                int M4 = ul.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                String r = ijc.r(X1);
                jd0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                jd0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(jd0Var, 0, 1, 33);
        if (z) {
            bb6Var.setClickable(true);
            spannableStringBuilder.setSpan(new jl(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int w0 = svb.w0(i2, nvbVar);
        final hm hmVar = new hm(ul.M(20.0f), bb6Var);
        hmVar.k(Integer.valueOf(w0));
        hmVar.J = ul.M(12.0f);
        hmVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(bb6Var);
        this.r.add(hmVar);
        bb6Var.addOnAttachStateChangeListener(new mq1(hmVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        qwb.x(this, mutate, i2, nvbVar, PorterDuff.Mode.SRC_IN);
        mkc mkcVar = new mkc() { // from class: vqb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // mkc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || ijc.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = qh7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = ai3.f(emojiStatus);
                        hm hmVar2 = hmVar;
                        bb6 bb6Var2 = bb6Var;
                        if (f == 0) {
                            hmVar2.j(f, true);
                            hmVar2.m(ai3.A(emojiStatus), true);
                            bb6Var2.i(hmVar2);
                        } else if (z2) {
                            hmVar2.g(mutate, true);
                            hmVar2.m(false, true);
                            bb6Var2.i(hmVar2);
                        } else {
                            bb6Var2.i(null);
                        }
                        hmVar2.k(Integer.valueOf(w0));
                    }
                } else {
                    TLRPC.Chat M02 = qh7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = ai3.f(emojiStatus);
                hm hmVar22 = hmVar;
                bb6 bb6Var22 = bb6Var;
                if (f == 0) {
                }
                hmVar22.k(Integer.valueOf(w0));
            }
        };
        mkcVar.a(null);
        bb6Var.i(hmVar);
        yt7.f(i).h(bb6Var, 2, mkcVar);
        yt7.f(i).h(bb6Var, yt7.r5, mkcVar);
        bb6Var.l(spannableStringBuilder, false);
        return m(bb6Var, str);
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.fi;
        nvb nvbVar = this.a;
        this.e.setColor(svb.w0(i, nvbVar));
        this.d.setColor(svb.w0(svb.ei, nvbVar));
        try {
            if (this.n != null && this.r != null) {
                int w0 = svb.w0(svb.Di, nvbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    bb6 bb6Var = (bb6) this.n.get(i2);
                    if (bb6Var != null) {
                        bb6Var.setLinkTextColor(w0);
                        bb6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    hm hmVar = (hm) this.r.get(i3);
                    if (hmVar != null) {
                        hmVar.k(Integer.valueOf(w0));
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.invalidate();
            if (childAt instanceof ViewGroup) {
                int i5 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (i5 < viewGroup.getChildCount()) {
                        viewGroup.getChildAt(i5).invalidate();
                        i5++;
                    }
                }
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
