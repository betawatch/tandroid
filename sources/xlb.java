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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xlb extends TableLayout implements hqb {
    public final kqb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public xlb(Context context, kqb kqbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, gl.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = kqbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public final vlb b(CharSequence charSequence) {
        fsa fsaVar = new fsa(getContext());
        int i = pqb.G6;
        kqb kqbVar = this.a;
        nrb.X(fsaVar, i, kqbVar);
        nrb.G(fsaVar, pqb.Xc, kqbVar);
        fsaVar.setTextSize(1, 14.0f);
        fsaVar.setText(yv3.m(charSequence, fsaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ep7.i(fsaVar);
        fsaVar.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        vlb vlbVar = new vlb(this, fsaVar, true);
        tableRow.addView(vlbVar, layoutParams);
        addView(tableRow);
        return vlbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        fm fmVar = new fm(getContext());
        nrb.X(fmVar, pqb.G6, this.a);
        fmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        y57.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        fmVar.setText(y57.A5(yv3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, fmVar.getPaint().getFontMetricsInt(), false));
        ep7.i(fmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new vlb(this, fmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new wlb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new ulb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        z41 z41Var = new z41(getContext());
        int i = pqb.G6;
        kqb kqbVar = this.a;
        nrb.X(z41Var, i, kqbVar);
        z41Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yv3.m(charSequence, z41Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a51.b(str2, runnable, kqbVar, num));
        }
        z41Var.setText(spannableStringBuilder);
        ep7.i(z41Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new wlb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new ulb(this, z41Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, wlb[] wlbVarArr, z41[] z41VarArr) {
        z41 z41Var = new z41(getContext());
        nrb.X(z41Var, pqb.G6, this.a);
        z41Var.setTextSize(1, 14.0f);
        z41Var.setText(yv3.m(charSequence, z41Var.getPaint().getFontMetricsInt(), false, null, 0));
        ep7.i(z41Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        wlb wlbVar = new wlb(this, str);
        if (wlbVarArr != null) {
            wlbVarArr[0] = wlbVar;
        }
        tableRow.addView(wlbVar, layoutParams);
        tableRow.addView(new ulb(this, z41Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (z41VarArr != null) {
            z41VarArr[0] = z41Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, sc6.a0(null, null, 2131742406, sc6.D0().r0().format(new Date(j)), sc6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, isc iscVar) {
        Context context = getContext();
        kqb kqbVar = this.a;
        z41 z41Var = new z41(context, kqbVar);
        z41Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        z41Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = pqb.Xc;
        nrb.X(z41Var, i, kqbVar);
        nrb.G(z41Var, i, kqbVar);
        z41Var.setTextSize(1, 14.0f);
        z41Var.setSingleLine(true);
        z41Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new vk(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        z41Var.setText(spannableStringBuilder);
        if (str2 != null) {
            z41Var.P = new a51(str2, iscVar, kqbVar);
        }
        return m(z41Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, h0b h0bVar, String str2, hsc hscVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final s76 s76Var = new s76(getContext(), null);
        s76Var.setTypeface(gl.o1("fonts/rmono.ttf"));
        float f = i;
        s76Var.setTextSize(1, f);
        int i2 = pqb.j5;
        kqb kqbVar = this.a;
        nrb.X(s76Var, i2, kqbVar);
        s76Var.setMaxLines(4);
        byte b = 0;
        s76Var.setSingleLine(false);
        s76Var.setText(charSequence);
        s76Var.setDisablePaddingsOffsetY(true);
        s76Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(10.66f), gl.M(9.33f));
        frameLayout.addView(s76Var, que.d(-1, -1.0f, ep7.D1, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            a51 a51Var = new a51(str2, hscVar, kqbVar);
            final z41 z41Var = new z41(getContext(), kqbVar);
            z41Var.setTextSize(1, f);
            z41Var.setPadding(0, gl.M(9.33f), 0, gl.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(a51Var, 0, spannableString.length(), 33);
            z41Var.setText(spannableString);
            float f2 = (h0bVar != null ? 34 : 0) + 12.66f;
            ((FrameLayout.LayoutParams) s76Var.getLayoutParams()).rightMargin = gl.M(f2) + a51Var.a();
            frameLayout.addView(z41Var, que.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: rlb
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    s76 s76Var2 = s76.this;
                    if (s76Var2.getLayout() == null || s76Var2.getLayout().getLineCount() <= 0) {
                        return;
                    }
                    float lineRight = s76Var2.getLayout().getLineRight(0) + s76Var2.getPaddingLeft() + s76Var2.getLeft() + gl.M(6.0f);
                    z41Var.setTranslationX(Math.min(0.0f, lineRight - r0.getLeft()));
                }
            });
        }
        if (h0bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.msg_copy);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = pqb.v6;
            nrb.s(imageView, i3, kqbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new slb(charSequence, h0bVar, b));
            g1f.a(imageView);
            hf0 f0 = pqb.f0(pqb.p1(0.1f, pqb.v0(i3, kqbVar)), 7, -1);
            jrb K = nrb.K(0.1f, i3);
            imageView.setBackground(f0);
            nrb.j(imageView, f0, null, K, kqbVar);
            frameLayout.addView(imageView, que.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, h0b h0bVar) {
        k(str, charSequence, i, h0bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new wlb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new ulb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        kqb kqbVar = this.a;
        z41 z41Var = new z41(context, kqbVar);
        z41Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        z41Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = pqb.Fi;
        nrb.X(z41Var, i2, kqbVar);
        nrb.G(z41Var, i2, kqbVar);
        z41Var.setTextSize(1, 14.0f);
        z41Var.setSingleLine(true);
        z41Var.setDisablePaddingsOffsetY(true);
        gc0 gc0Var = new gc0(24.0f, i, z41Var);
        ImageReceiver imageReceiver = gc0Var.b;
        if (j == 2666000) {
            str4 = sc6.M0(2131744598, null);
            in2 a = w1b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (cec.C(j)) {
            str4 = sc6.M0(2131744574, null);
            in2 a2 = w1b.a(44, "fragment");
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
                z2 = X1 == null;
                String r = cec.r(X1);
                gc0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                gc0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new vk(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            z41Var.P = new a51(str2, runnable2, kqbVar);
        }
        z41Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(z41Var, str);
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
        int i5 = pqb.hi;
        kqb kqbVar = this.a;
        paint.setColor(pqb.v0(i5, kqbVar));
        paint2.setColor(pqb.v0(pqb.gi, kqbVar));
        int childCount = getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                int i7 = 0;
                while (i7 < childCount2) {
                    View childAt = tableRow.getChildAt(i7);
                    if (childAt instanceof wlb) {
                        wlb wlbVar = (wlb) childAt;
                        boolean z3 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (wlbVar.b != z3 || wlbVar.c != z2) {
                            wlbVar.b = z3;
                            wlbVar.c = z2;
                            wlbVar.invalidate();
                        }
                    } else if (childAt instanceof ulb) {
                        ulb ulbVar = (ulb) childAt;
                        boolean z4 = i6 == 0;
                        boolean z5 = i6 == childCount + (-1);
                        if (ulbVar.b != z4 || ulbVar.c != z5) {
                            ulbVar.b = z4;
                            ulbVar.c = z5;
                            ulbVar.invalidate();
                        }
                        boolean z6 = i7 == 0;
                        z2 = i7 == childCount2 + (-1);
                        if (ulbVar.d != z6 || ulbVar.e != z2) {
                            ulbVar.d = z6;
                            ulbVar.e = z2;
                            ulbVar.invalidate();
                        }
                    } else if (childAt instanceof vlb) {
                        vlb vlbVar = (vlb) childAt;
                        boolean z7 = i6 == 0;
                        z2 = i6 == childCount + (-1);
                        if (vlbVar.c != z7 || vlbVar.d != z2) {
                            vlbVar.c = z7;
                            vlbVar.d = z2;
                            vlbVar.invalidate();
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
        kqb kqbVar = this.a;
        final q76 q76Var = new q76(context, kqbVar);
        q76Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        int i2 = pqb.Fi;
        nrb.W(q76Var, i2, kqbVar);
        q76Var.setLinkTextColor(pqb.v0(i2, kqbVar));
        q76Var.setTextSize(14);
        gc0 gc0Var = new gc0(24.0f, i, q76Var);
        ImageReceiver imageReceiver = gc0Var.b;
        if (j == 2666000) {
            str2 = sc6.M0(2131744598, null);
            in2 a = w1b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (cec.C(j)) {
                str2 = sc6.M0(2131744574, null);
                in2 a2 = w1b.a(44, "fragment");
                int M3 = gl.M(16.0f);
                int M4 = gl.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
                String r = cec.r(X1);
                gc0Var.e(X1);
                str2 = r;
            } else {
                TLRPC.Chat M0 = ce7.s1(i).M0(Long.valueOf(-j));
                String str3 = M0 == null ? "" : M0.title;
                gc0Var.b(M0);
                str2 = str3;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str2));
        spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
        if (z) {
            q76Var.setClickable(true);
            spannableStringBuilder.setSpan(new vk(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = pqb.v0(i2, kqbVar);
        final tl tlVar = new tl(gl.M(20.0f), q76Var);
        tlVar.k(Integer.valueOf(v0));
        tlVar.J = gl.M(12.0f);
        tlVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(q76Var);
        this.r.add(tlVar);
        q76Var.addOnAttachStateChangeListener(new hp1(tlVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_liststar).mutate();
        nrb.x(this, mutate, i2, kqbVar, PorterDuff.Mode.SRC_IN);
        gfc gfcVar = new gfc() { // from class: tlb
            /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
            @Override // gfc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void a(Object obj) {
                TLRPC.EmojiStatus emojiStatus;
                boolean z2;
                long f;
                long j2 = j;
                if (j2 == 2666000 || cec.C(j2)) {
                    return;
                }
                int i3 = i;
                if (j2 > 0) {
                    TLRPC.User X12 = ce7.s1(i3).X1(Long.valueOf(j2));
                    emojiStatus = X12 != null ? X12.emoji_status : null;
                    if (X12 != null && X12.premium) {
                        z2 = true;
                        f = fg3.f(emojiStatus);
                        tl tlVar2 = tlVar;
                        q76 q76Var2 = q76Var;
                        if (f == 0) {
                            tlVar2.j(f, true);
                            tlVar2.m(fg3.A(emojiStatus), true);
                            q76Var2.i(tlVar2);
                        } else if (z2) {
                            tlVar2.g(mutate, true);
                            tlVar2.m(false, true);
                            q76Var2.i(tlVar2);
                        } else {
                            q76Var2.i(null);
                        }
                        tlVar2.k(Integer.valueOf(v0));
                    }
                } else {
                    TLRPC.Chat M02 = ce7.s1(i3).M0(Long.valueOf(-j2));
                    emojiStatus = M02 != null ? M02.emoji_status : null;
                }
                z2 = false;
                f = fg3.f(emojiStatus);
                tl tlVar22 = tlVar;
                q76 q76Var22 = q76Var;
                if (f == 0) {
                }
                tlVar22.k(Integer.valueOf(v0));
            }
        };
        gfcVar.a(null);
        q76Var.i(tlVar);
        ep7.f(i).h(q76Var, 2, gfcVar);
        ep7.f(i).h(q76Var, ep7.p5, gfcVar);
        q76Var.l(spannableStringBuilder, false);
        return m(q76Var, str);
    }

    @Override // hqb
    public final void updateColors() {
        int i = pqb.hi;
        kqb kqbVar = this.a;
        this.e.setColor(pqb.v0(i, kqbVar));
        this.d.setColor(pqb.v0(pqb.gi, kqbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = pqb.v0(pqb.Fi, kqbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    q76 q76Var = (q76) this.n.get(i2);
                    if (q76Var != null) {
                        q76Var.setLinkTextColor(v0);
                        q76Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    tl tlVar = (tl) this.r.get(i3);
                    if (tlVar != null) {
                        tlVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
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

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
