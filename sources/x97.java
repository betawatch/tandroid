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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x97 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final stb c;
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
    public x97(Context context, int i, t87 t87Var, Runnable runnable, stb stbVar) {
        super(context);
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i2 = t87Var.K1;
        this.a = i2;
        this.c = stbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        TLRPC.Message message = t87Var.k;
        this.E = currentTime - message.date;
        this.n = t87.B0(message);
        this.r = t87Var.e1();
        TLRPC.Message message2 = t87Var.k;
        this.s = message2 == null ? 0 : message2.date;
        this.w = message2 == null ? 0 : message2.edit_date;
        this.x = (message2 == null || (messageFwdHeader = message2.fwd_from) == null) ? 0 : messageFwdHeader.date;
        ImageView imageView = new ImageView(context);
        addView(imageView, tye.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(i == 1 ? zg7.s1(i2).l4.f0.f ? R.drawable.outline_message_time_24 : R.drawable.menu_edited_stamp : i == 2 ? R.drawable.menu_forward_stamp : t87.Q4(t87Var.k) ? R.drawable.msg_played : R.drawable.msg_seen).mutate();
        vub.x(this, mutate, xtb.F8, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new ye6(textView, ol.M(96.0f), ol.M(2.0f), stbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i3 = xtb.j5;
        vub.Y(textView, vub.K(0.7f, i3), stbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, tye.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, tye.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        vub.X(textView2, i3, stbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = op8.m(linearLayout, textView2, tye.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = ol.M(20.0f);
        int i4 = xtb.d7;
        ShapeDrawable b0 = xtb.b0(M, xtb.p1(0.75f, xtb.v0(i4, stbVar)));
        rub K = vub.K(0.75f, i4);
        m.setBackground(b0);
        vub.j(m, b0, K, null, stbVar);
        vub.X(m, i3, stbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(ol.M(5.33f), ol.M(2.0f), ol.M(5.33f), ol.M(2.33f));
        linearLayout.addView(m, tye.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, stb stbVar) {
        byte b = 1;
        o71 o71Var = new o71(b, stbVar, context, false);
        o71Var.H(xtb.v0(xtb.h5, stbVar));
        boolean L3 = zg7.s1(i).L3();
        LinearLayout j2 = dn9.j(context, 1);
        j2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        o79 o79Var = new o79(context);
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        o79Var.f(z ? R.raw.large_lastseen : R.raw.large_readtime, 70, 70, null);
        o79Var.d();
        o79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(80.0f);
        int i2 = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.v0(i2, stbVar));
        rub M2 = vub.M(i2);
        o79Var.setBackground(K);
        vub.j(o79Var, K, M2, null, stbVar);
        j2.addView(o79Var, tye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        int i3 = xtb.j5;
        vub.X(textView, i3, stbVar);
        textView.setTextSize(1, 20.0f);
        textView.setText(pf6.M0(z ? 2131746761 : 2131746671, null));
        j2.addView(textView, tye.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        vub.X(textView2, i3, stbVar);
        textView2.setTextSize(1, 14.0f);
        String k = j > 0 ? mhc.k(zg7.s1(i).X1(Long.valueOf(j)), true) : "";
        dn9.r(null, null, z ? L3 ? 2131746757 : 2131746758 : L3 ? 2131746667 : 2131746668, new Object[]{k}, textView2);
        j2.addView(textView2, tye.t(-1, -2, 1, 32, 9, 32, 19));
        a61 i4 = utb.i(24, stbVar, context, true);
        i4.i(pf6.M0(z ? 2131746763 : 2131746673, null), false, true);
        j2.addView(i4, tye.r(-1, 48, 1));
        i4.setOnClickListener(new xo3(i4, z, i, o71Var, runnable2, context, stbVar));
        if (!L3) {
            w97 w97Var = new w97(context, stbVar);
            w97Var.setGravity(17);
            w97Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            vub.W(w97Var, xtb.z6, stbVar);
            w97Var.l(" " + pf6.M0(2131746745, null) + " ", false);
            w97Var.setTextSize(14);
            j2.addView(w97Var, tye.t(es7.s4, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(ol.o());
            textView3.setGravity(17);
            vub.X(textView3, i3, stbVar);
            textView3.setTextSize(1, 20.0f);
            textView3.setText(pf6.M0(z ? 2131746760 : 2131746670, null));
            j2.addView(textView3, tye.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            vub.X(textView4, i3, stbVar);
            textView4.setTextSize(1, 14.0f);
            dn9.r(null, null, z ? 2131746756 : 2131746666, new Object[]{k}, textView4);
            j2.addView(textView4, tye.t(-1, -2, 1, 32, 9, 32, 19));
            up8 up8Var = new up8(stbVar, context, true);
            up8Var.setOnClickListener(new ey2(z, o71Var, runnable, b));
            up8Var.c(pf6.M0(z ? 2131746762 : 2131746672, null), false, false);
            j2.addView(up8Var, tye.t(-1, 48, 1, 0, 0, 0, 4));
        }
        o71Var.N = j2;
        o71Var.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z == 1) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (zg7.s1(this.a).l4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    str = (i3 == i && i2 == i4) ? pf6.a0(null, null, 2131746904, pf6.D0().o0().format(new Date(j))) : (i3 + 1 == i && i2 == i4) ? pf6.a0(null, null, 2131746903, pf6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? pf6.a0(null, null, 2131746905, pf6.D0().p0().format(new Date(j)), pf6.D0().o0().format(new Date(j))) : pf6.a0(null, null, 2131746905, pf6.D0().B0().format(new Date(j)), pf6.D0().o0().format(new Date(j)));
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            } else {
                str = pf6.L(this.w);
            }
            textView.setText(str);
            return;
        }
        if (z != 2) {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = zg7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new g55(this, (byte) 10));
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
            str = (i7 == i5 && i6 == i8) ? pf6.a0(null, null, 2131746913, pf6.D0().o0().format(new Date(j2))) : (i7 + 1 == i5 && i6 == i8) ? pf6.a0(null, null, 2131746912, pf6.D0().o0().format(new Date(j2))) : Math.abs(System.currentTimeMillis() - j2) < 31536000000L ? pf6.a0(null, null, 2131746914, pf6.D0().p0().format(new Date(j2)), pf6.D0().o0().format(new Date(j2))) : pf6.a0(null, null, 2131746914, pf6.D0().B0().format(new Date(j2)), pf6.D0().o0().format(new Date(j2)));
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
        textView2.setText(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        x21 x21Var;
        super.onDetachedFromWindow();
        t31 t31Var = t31.x;
        if (t31Var == null || (x21Var = t31Var.e) == null || x21Var.getParent() == null || !(t31Var.e.getParent().getParent() instanceof l21)) {
            return;
        }
        t31Var.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.G < 0.0f) {
            this.G = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (z) {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + ol.M(48.0f);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, ol.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(pf6.M0(2131746907, null)) + ol.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(pf6.M0(2131746911, null) + this.f.getPaint().measureText(pf6.M0(2131746909, null))) + ol.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(pf6.a0(null, null, 2131746908, pf6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) ol.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(pf6.a0(null, null, 2131746906, pf6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(pf6.a0(null, null, 2131746910, pf6.D0().p0().format(new Date(currentTimeMillis)), pf6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(pf6.a0(null, null, 2131746910, pf6.D0().B0().format(new Date(currentTimeMillis)), pf6.D0().o0().format(new Date(currentTimeMillis)))) + ol.M(f));
                }
            }
        }
        int i4 = TLObject.FLAG_30;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = size;
        float f3 = this.G;
        if (f2 < f3 || mode == Integer.MIN_VALUE) {
            size = (int) f3;
        } else {
            i4 = mode;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
