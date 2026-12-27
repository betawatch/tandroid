// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zi7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final krd c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final long n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final Runnable y;

    /* JADX WARN: Multi-variable type inference failed */
    public zi7(Context context, int i, vh7 vh7Var, Runnable runnable, krd krdVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i2 = vh7Var.K1;
        this.a = i2;
        this.c = krdVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = vh7Var.k;
        this.H = currentTime - message.date;
        this.n = vh7.E0(message);
        this.r = vh7Var.i1();
        TLRPC.Message message2 = vh7Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, tzg.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? kq7.w1(i2).r4.m0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : vh7.d5(vh7Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        qsd.x(this, mutate, ord.z8, krdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new zn6(textView, an.M(96.0f), an.M(2.0f), krdVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = ord.d5;
        qsd.Y(textView, qsd.K(0.7f, i3), krdVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, tzg.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, tzg.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        qsd.X(textView2, i3, krdVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = de9.l(linearLayout, textView2, tzg.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = an.M(20.0f);
        int i4 = ord.X6;
        ShapeDrawable Z = ord.Z(M, ord.q1(0.75f, ord.u0(i4, krdVar)));
        msd K = qsd.K(0.75f, i4);
        l.setBackground(Z);
        qsd.j(l, Z, K, null, krdVar);
        qsd.X(l, i3, krdVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(an.M(5.33f), an.M(2.0f), an.M(5.33f), an.M(2.33f));
        linearLayout.addView(l, tzg.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, krd krdVar) {
        byte b = 1;
        n91 n91Var = new n91(b, krdVar, context, false);
        n91Var.E(ord.u0(ord.b5, krdVar));
        boolean T3 = kq7.w1(i).T3();
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        tj9 tj9Var = new tj9(context);
        tj9Var.setScaleType(ImageView.ScaleType.CENTER);
        tj9Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        tj9Var.d();
        tj9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(80.0f);
        int i2 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i2, krdVar));
        msd M2 = qsd.M(i2);
        tj9Var.setBackground(I);
        qsd.j(tj9Var, I, M2, null, krdVar);
        j2.addView(tj9Var, tzg.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        int i3 = ord.d5;
        qsd.X(textView, i3, krdVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(qo6.M0(z ? 2131746611 : 2131746521, null));
        j2.addView(textView, tzg.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        qsd.X(textView2, i3, krdVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? zfe.k(kq7.w1(i).b2(Long.valueOf(j)), true) : "";
        de9.q(null, null, z ? T3 ? 2131746607 : 2131746608 : T3 ? 2131746517 : 2131746518, new Object[]{k}, textView2);
        j2.addView(textView2, tzg.t(-1, -2, 1, 32, 9, 32, 19));
        z71 g = ayb.g(24, krdVar, context, true);
        g.i(qo6.M0(z ? 2131746613 : 2131746523, null), false, true);
        j2.addView(g, tzg.r(-1, 48, 1));
        g.setOnClickListener(new jt3(g, z, i, n91Var, runnable2, context, krdVar));
        if (!T3) {
            yi7 yi7Var = new yi7(context, krdVar);
            yi7Var.setGravity(17);
            yi7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            qsd.W(yi7Var, ord.t6, krdVar);
            yi7Var.l(" " + qo6.M0(2131746595, null) + " ", false);
            yi7Var.setTextSize(14);
            j2.addView(yi7Var, tzg.t(e38.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(an.o());
            textView3.setGravity(17);
            qsd.X(textView3, i3, krdVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(qo6.M0(z ? 2131746610 : 2131746520, null));
            j2.addView(textView3, tzg.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            qsd.X(textView4, i3, krdVar);
            textView4.setTextSize(1, 14.0f);
            de9.q(null, null, z ? 2131746606 : 2131746516, new Object[]{k}, textView4);
            j2.addView(textView4, tzg.t(-1, -2, 1, 32, 9, 32, 19));
            n19 n19Var = new n19(krdVar, context, true);
            n19Var.setOnClickListener(new x03(z, n91Var, runnable, b));
            n19Var.c(qo6.M0(z ? 2131746612 : 2131746522, null), false, false);
            j2.addView(n19Var, tzg.t(-1, 48, 1, 0, 0, 0, 4));
        }
        n91Var.Q = j2;
        n91Var.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        byte b = 8;
        if (z == 1) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (kq7.w1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? qo6.a0(null, null, 2131746754, qo6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? qo6.a0(null, null, 2131746753, qo6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? qo6.a0(null, null, 2131746755, qo6.D0().p0().format(new Date(j)), qo6.D0().o0().format(new Date(j))) : qo6.a0(null, null, 2131746755, qo6.D0().B0().format(new Date(j)), qo6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            } else {
                str = qo6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            i7d i7dVar = new i7d();
            i7dVar.peer = kq7.w1(this.a).n1(this.n);
            i7dVar.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(i7dVar, new lk5(this, b));
            return;
        }
        this.d.setAlpha(1.0f);
        this.h.setAlpha(0.0f);
        this.f.setVisibility(8);
        TextView textView2 = this.e;
        long j2 = this.x * 1000;
        try {
            Calendar calendar2 = Calendar.getInstance();
            int i5 = calendar2.get(6);
            int i6 = calendar2.get(1);
            calendar2.setTimeInMillis(j2);
            int i7 = calendar2.get(6);
            int i8 = calendar2.get(1);
            str = (i7 == i5 && i6 == i8) ? qo6.a0(null, null, 2131746763, qo6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? qo6.a0(null, null, 2131746762, qo6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? qo6.a0(null, null, 2131746764, qo6.D0().p0().format(new Date(j2)), qo6.D0().o0().format(new Date(j2))) : qo6.a0(null, null, 2131746764, qo6.D0().B0().format(new Date(j2)), qo6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        u41 u41Var;
        super.onDetachedFromWindow();
        q51 q51Var = q51.x;
        if (q51Var == null || (u41Var = q51Var.e) == null || u41Var.getParent() == null || !(q51Var.e.getParent().getParent() instanceof i41)) {
            return;
        }
        q51Var.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.J < 0.0f) {
            this.J = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (z) {
                this.J = textView.getPaint().measureText(textView.getText().toString()) + an.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.J, an.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(qo6.M0(2131746757, null)) + an.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(qo6.M0(2131746761, null) + this.f.getPaint().measureText(qo6.M0(2131746759, null))) + an.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(qo6.a0(null, null, 2131746758, qo6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) an.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(qo6.a0(null, null, 2131746756, qo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(qo6.a0(null, null, 2131746760, qo6.D0().p0().format(new Date(currentTimeMillis)), qo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(qo6.a0(null, null, 2131746760, qo6.D0().B0().format(new Date(currentTimeMillis)), qo6.D0().o0().format(new Date(currentTimeMillis)))) + an.M(f));
                }
            }
        }
        int i4 = TLObject.FLAG_30;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = size;
        float f3 = this.J;
        if (f2 < f3 || mode == Integer.MIN_VALUE) {
            size = (int) f3;
        } else {
            i4 = mode;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
